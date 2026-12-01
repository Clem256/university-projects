import fs from 'fs';
import path from 'path';
import { fileURLToPath } from 'url';
import { Tour } from '../models/tour.models.js';
import { User } from '../models/user.models.js';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const tours = JSON.parse(fs.readFileSync(path.join(__dirname, '../dev-data/data/tours.json'), 'utf-8'));
const users = JSON.parse(fs.readFileSync(path.join(__dirname, '../dev-data/data/users.json'), 'utf-8'));

export const initializeTours = async () => {
    try {
        const count = await Tour.countDocuments();

        if (count === 0){
            console.log("Inserting Tours...");
            await Tour.create(tours);
            console.log("All tours created");
        }
    } catch (err) {
        console.error('Error create all tours:', err.message);
    }
};

export const initializeUsers = async () => {
    try {
        const count = await User.countDocuments();

        if (count === 0){
            console.log("Inserting Users...");
            await User.create(users, { validateBeforeSave: false });
            console.log("All users created");
        }
    } catch (err) {
        console.error('Error create all users:', err.message);
    }
};

export const importAllData = async () => {
    await initializeTours();
    await initializeUsers();
};