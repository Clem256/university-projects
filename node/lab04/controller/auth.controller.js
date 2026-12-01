import { createUser, findUserByEmail } from "../services/auth.service.js";
import { User } from "../models/user.models.js";
import bcrypt from "bcrypt";
import jwt from "jsonwebtoken";

export const signup = async (req, res) => {
    try {
        const name = req.body.name;
        const email = req.body.email;
        const password = req.body.password;
        const role = req.body.role;
        const existingUser = await findUserByEmail(email);
        if (existingUser) {
            return res.status(400).json({
                status: "error",
                message: "User already exists"
            });
        }

        let finalRole = "user";
        if (role && role !== "user") {
            if (req.user && req.user.role === "admin") {
                finalRole = role;
            } else {
                return res.status(403).json({
                    status: "error",
                    message: "Only administrators can create users with admin role"
                });
            }
        }

        const hashedPassword = await bcrypt.hash(password, 10);
        
        const newUser = await createUser({
            name,
            email,
            password: hashedPassword,
            role: finalRole
        });

        res.status(201).json({
            status: "success",
            message: "User created successfully",
            data: {
                user: {
                    id: newUser._id,
                    name: newUser.name,
                    email: newUser.email,
                    role: newUser.role
                }
            }
        });
    } catch (err) {
        res.status(500).json({
            status: "error",
            message: err.message
        });
    }
};

export const login = async (req, res) => {
    try {
        const { email, password } = req.body;

        if (!email || !password) {
            return res.status(400).json({
                status: "error",
                message: "Please provide email and password"
            });
        }

        const user = await findUserByEmail(email);

        if (!user || !(await bcrypt.compare(password, user.password))) {
            return res.status(401).json({
                status: "error",
                message: "Incorrect email or password"
            });
        }

        const token = jwt.sign(
            { userId: user._id, role: user.role },
            process.env.JWT_SECRET,
            { expiresIn: '24h' }
        );

        res.status(200).json({
            status: "success",
            data: {
                userId: user._id,
                role: user.role,
                token
            }
        });
    } catch (err) {
        res.status(500).json({
            status: "error",
            message: err.message
        });
    }
};
