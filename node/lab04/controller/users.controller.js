import { User } from "../models/user.models.js";

export const getAllUsers = async (req, res) => {
    try {
        const users = await User.find();
        res.status(200).json({
            status: "success",
            results: users.length,
            data: { users }
        });
    } catch (err) {
        res.status(500).json({ status: "error", message: err.message });
    }
};

export const getUser = async (req, res) => {
    try {
        const user = await User.findById(req.params.id);
        if (!user) return res.status(404).json({ status: "error", message: "User not found" });
        res.status(200).json({ status: "success", data: { user } });
    } catch (err) {
        res.status(500).json({ status: "error", message: err.message });
    }
};

export const updateUser = async (req, res) => {
    try {
        const user = await User.findByIdAndUpdate(req.params.id, req.body, {
            new: true,
            runValidators: true
        });
        if (!user) return res.status(404).json({ status: "error", message: "User not found" });
        res.status(200).json({ status: "success", data: { user } });
    } catch (err) {
        res.status(500).json({ status: "error", message: err.message });
    }
};

export const deleteUser = async (req, res) => {
    try {
        const user = await User.findByIdAndDelete(req.params.id);
        if (!user) return res.status(404).json({ status: "error", message: "User not found" });
        res.status(204).json({ status: "success", data: null });
    } catch (err) {
        res.status(500).json({ status: "error", message: err.message });
    }
};
