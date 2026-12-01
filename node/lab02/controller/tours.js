import express from "express"
import fs from 'fs';

const app = express()

app.use(express.json())

const tours = JSON.parse(fs.readFileSync("C:/Users/User/WebstormProjects/nodejs/tp2-nodejs/dev-data/data/tours-simple.json"))
export function getAllTours(req, res){
    res.status(200).json({
        status: "success",
        results: tours.length,
        data: {tours}
    })
}

export function postTours(req, res) {
    const name = req.body.name;
    const duration = req.body.duration;
    const description = req.body.description;
    const difficulty = req.body.difficulty;
    const maxGroupSize = req.body.maxGroupSize;
    console.log("name:" + name + "; duration:" + duration + "; description: " + description + "; difficulty:" + difficulty + "; max size:" + maxGroupSize);
    res.status(201).json({
        status: "success",
        message: "data OK"
    });
}

export function getTourById(req, res){
    const id = req.params.id
    const tour = tours.find(i => i.id === Number.parseInt(id))
    if(tour){
        res.status(200).json({
            status: "success",
            message: { tour }
        })
        console.log("tour:" + tour)
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export function updateTourById(req, res){
    const id = req.params.id
    const tour = tours.find(i => i.id === Number.parseInt(id))
    if(tour){
        tour.name = req.body.name
        tour.duration = req.body.duration
        tour.description = req.body.description
        tour.difficulty = req.body.difficulty
        tour.maxGroupSize = req.body.maxGroupSize
        res.status(200).json({
            status: "success",
            message: { tour }
        })
        console.log("tour:" + tour)
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export function deleteTourById(req, res){
    const id = req.params.id
    const tour = tours.find(i => i.id === Number.parseInt(id))

    if(tour){
        const deleteTour = tours.splice(id, 1);
        res.status(200).json({
            status: "success",
            message: { deleteTour }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}