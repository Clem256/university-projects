import express from "express";
import swaggerJsdoc from "swagger-jsdoc";
import swaggerUi from "swagger-ui-express";
import { tourRouter } from "./routes/tours.route.js";
import { userRouter } from "./routes/users.route.js";
import mongoose from "mongoose";

const app = express();
app.use(express.json());


const swaggerOptions = {
    definition: {
        openapi: "3.0.0",
        info: {
            title: "API du tp2",
            version: "1.0.0",
        },
        components: {
            schemas: {
                Tour: {
                    required: ["name", "duration", "description"],
                    type: "object",
                    properties: {
                        id: { type: "integer" },
                        name: { type: "string" },
                        duration: { type: "integer" },
                        difficulty: { type: "string" },
                        maxGroupSize: { type: "integer" },
                        description: { type: "string" }
                    }
                },
                User: {
                    required: ["firstName", "lastName", "age"],
                    type: "object",
                    properties: {
                        _id: { type: "string", example: "641a1b..." },
                        firstName: { type: "string" },
                        lastName: { type: "string" },
                        age: { type: "integer" }
                    }
                }
            }
        }
    },
    apis: ["./routes/*.js"],
};
const specs = swaggerJsdoc(swaggerOptions);
app.use("/api-docs", swaggerUi.serve, swaggerUi.setup(specs));

app.use('/api/v1/tours', tourRouter);
app.use('/api/v1/users', userRouter);

const port = 3000;
app.listen(port, () => {
    console.log(`App is running on port ${port}`);
    console.log(`Documentation disponible sur http://localhost:${port}/api-docs`);
});

const connectString = "mongodb://localhost:27017/natours";

mongoose.connect(connectString)
    .then(() => {
        console.log("Connection to MongoDB has succeeded !!");
        app.listen(port, () => {
            console.log(`App is running on port ${port}`);
            console.log(`Documentation: http://localhost:${port}/api-docs`);
        });
    })
    .catch((err) => {
        console.error("Connection to MongoDB has failed:", err.message);
    });