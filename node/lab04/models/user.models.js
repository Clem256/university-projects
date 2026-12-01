import mongoose from 'mongoose'

const userSchema = new mongoose.Schema({
    name: { type: String, required: [true, 'A user must have a name'], unique: true, trim: true },
    email: { type: String, required: [true, 'A user must have a email'], unique: true, trim: true },
    password: { type: String, required: [true, 'A user must have a password'], minLength:8},
    role: { 
        type: String, 
        required: [true, 'A user must have a role'], 
        default: "user" , 
        enum: ["user", "admin", "moderator", "guide", "lead-guide"] // présent dans les données mais pas dans les consignes
    },
    active: {  // présent dans les données mais pas dans les consignes
        type: Boolean,
        default: true
    },
    photo: String  // présent dans les données mais pas dans les consignes
})

const User = mongoose.model("User", userSchema)

export { User }
