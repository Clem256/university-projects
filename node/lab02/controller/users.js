import express from "express"
import fs from 'fs';

const app = express()

app.use(express.json())

const users = JSON.parse(fs.readFileSync("C:/Users/User/WebstormProjects/nodejs/tp2-nodejs/dev-data/data/users.json"))
export function getAllUsers(req, res){
    res.status(200).json({
        status: "success",
        results: users.length,
        data: {users}
    })
}

export function postUsers(req, res) {
    const firstName = req.body.firstName;
    const lastName = req.body.lastName;
    const age = req.body.age;
    res.status(201).json({
        status: "success",
        message: "firstName:" + firstName + "; lastName:" + lastName + "; age: " + age
    });
}

export function getUserById(req, res){
    const id = req.params.id
    const user = users.find(u => u._id === id)
    if(user){
        res.status(200).json({
            status: "success",
            message: { user }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export function updateUserById(req, res){
    const id = req.params.id
    const user = users.find(u => u._id === id)
    if(user){
        user.firstName = req.body.firstName
        user.lastName = req.body.lastName
        user.age = req.body.age
        res.status(200).json({
            status: "success",
            message: { user }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "User with id not found"
        })
    }
}

export function deleteUserById(req, res){
    const id = req.params.id
    const user = users.find(u => u._id === id)

    if(user){
        const deleteUser = users.splice(id, 1);
        res.status(200).json({
            status: "success",
            message: { deleteUser }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}