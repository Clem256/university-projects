import express from "express"
import fs from 'fs';
import {
    createTour,
    getTours,
    getTour,
    deleteAllTour,
    deleteTour,
    updateTour,
    getToursStatsService, getToursMonthlyPlanService
} from "../services/tours.service.js";
import APIfeatures from "../class/APIfeatures.js";
import {Tour} from "../models/tour.models.js";

const app = express()

app.use(express.json())


export async function getAllTours(req, res) {
    const tours = await getTours(req.query);

    res.status(200).json({
        status: "success",
        results: tours,
        data: { tours }
    });
}

export const getToursStats = async (req, res) => {
    try {
        const stats = await getToursStatsService();
        res.status(200).json({
            status: "success",
            data: stats
        });
    } catch (err) {
        res.status(404).json({
            status: "fail",
            message: err.message
        });
    }
};

export const getMonthlyPlan = async (req, res) => {
    try {
        const plan = await getToursMonthlyPlanService(req.params.year);
        res.status(200).json({
            status: "success",
            data: plan
        });
    } catch (err) {
        res.status(404).json({
            status: "fail",
            message: err.message
        });
    }
};

export async function postTours(req, res) {
    await createTour(req.body)
    res.status(201).json({
        status: "success",
        message: "data OK"
    })
}

export async function postTour(req, res) {
    await createTour()
    res.status(201).json({
        status: "success",
        message: "data OK"
    })
}

export async function getTourById(req, res) {
    const tour = await getTour(req.params.id)
    if (tour) {
        res.status(200).json({
            status: "success",
            data: { tour }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export async function updateTourById(req, res) {
    const tour = await updateTour(req.params.id, req.body)
    if (tour) {
        res.status(200).json({
            status: "success",
            data: { tour }
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export async function deleteTourById(req, res) {
    const tour = await getTour(req.params.id)
    if (tour) {
        await deleteTour(req.params.id)
        res.status(200).json({
            status: "success",
            message: "Tour deleted"
        })
    } else {
        res.status(404).json({
            status: "Not Found",
            message: "Item with id not found"
        })
    }
}

export async function deleteAllTours(req, res){
    try {
        await deleteAllTour()
        res.status(200).json({
            status: "success",
        })
    } catch (err) {
        console.log(err)
    }
}