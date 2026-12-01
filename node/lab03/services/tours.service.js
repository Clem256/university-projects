// await important, possiblement async
import mongoose from 'mongoose';
import {Tour} from '../models/tour.models.js'
import APIFeatures from '../class/APIfeatures.js';

const connectString="mongodb://localhost:27017/natours"

mongoose.connect(connectString)
    .then(() => {
        console.log("Connection to mongoDB has succeeded")
    })
    .catch((error) => {
        console.error("Connection to mongoDB has failed:", error);
    })

const getTours = async (queryString) => {
    try {
        const features = new APIFeatures(Tour.find(), queryString)
            .filter().sort().limitFields().paginate()
        return await features.query;
    } catch (error) {
        console.log(error);
        return null;
    }
};

const getTour = async(id) => {
    try {
        return await Tour.findOne({ '_id': id });
    } catch (error) {
        console.log(error)
        return null
    }
}


const getToursStatsService = async () => {
    const stats = await Tour.aggregate([
        {
            $group: {
                _id: '$difficulty',
                count: { $sum: 1 },
                avgPrice: { $avg: '$price' }
            }
        },
        { $project: { _id: 1, count: 1, avgPrice: 1 } }
    ]);
    return stats;
};

const getToursMonthlyPlanService = async (year) => {
    const plan = await Tour.aggregate([
        {
            $unwind: '$startDates'
        },
        {
            $match: {
                startDates: {
                    $gte: new Date(`${year}-01-01`),
                    $lte: new Date(`${year}-12-31`)
                }
            }
        },
        {
            $group: {
                _id: { $month: '$startDates' },
                numTourStarts: { $sum: 1 },
                tours: { $push: '$name' }
            }
        },
        {
            $addFields: { month: '$_id' }
        },
        {
            $project: { _id: 0, month: 1, numTourStarts: 1, tours: 1 }
        },
        {
            $sort: { numTourStarts: -1 }
        }
    ]);
    return plan;
};

const createTour = async (tours) => {
    try {
        const newTour = await Tour.create(tours)
        console.log(newTour)
    } catch (err) {
        console.log(err)
    }
}

const updateTour = async(id, body) => {
    try {
        return await Tour.findOneAndUpdate({ _id: id }, body, { new: true });
    } catch (err) {
        console.log(err)

    }
}

const deleteTour = async (id) => {
    try {
        return await Tour.findByIdAndDelete(id)
    } catch (err) {
        console.log(err)
    }
}


const deleteAllTour = async () => {
    try {
        return await Tour.deleteMany()
    } catch (err) {
        console.log(err)
    }
}
export {getTours, getTour, createTour, deleteAllTour, deleteTour, updateTour,getToursStatsService, getToursMonthlyPlanService}