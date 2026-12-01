import {User} from '../models/user.models.js'

const createUser = async (userData) => {
    try {
        return await User.create(userData);
    } catch (err) {
        console.error(err);
        throw err;
    }
}

const findUserByEmail = async (email) => {
    try {
        return await User.findOne({ email });
    } catch (err) {
        console.error(err);
        throw err;
    }
}

const findUserById = async (id) => {
    try {
        return await User.findById(id);
    } catch (err) {
        console.error(err);
        throw err;
    }
}

export {createUser, findUserByEmail, findUserById}
