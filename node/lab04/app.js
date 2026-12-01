import express from "express";
import mongoose from "mongoose";
import dotenv from "dotenv";
import swaggerJsdoc from "swagger-jsdoc";
import swaggerUi from "swagger-ui-express";
import { tourRouter } from "./routes/tours.route.js";
import { userRouter } from "./routes/users.route.js";
import { importAllData } from "./utils/initializeDb.js";

dotenv.config();

const app = express();
app.use(express.json());

const connectString = process.env.LOCAL_DATABASE || "mongodb://localhost:27017/natours";

mongoose.connect(connectString)
    .then(async () => {
        console.log("Connection to mongoDB has succeeded");
        await importAllData();
    })
    .catch((error) => {
        console.error("Connection to mongoDB has failed:", error);
    });

const swaggerOptions = {
    definition: {
        openapi: "3.0.0",
        info: {
            title: "API de Tours",
            version: "1.0.0",
        },
        components: {
            securitySchemes: {
                bearerAuth: {
                    type: "http",
                    scheme: "bearer",
                    bearerFormat: "JWT",
                },
            },
            schemas: {
                Tour: {
                    type: "object",
                    properties: {
                        id: { type: "string" },
                        name: { type: "string" },
                        duration: { type: "integer" },
                        difficulty: { type: "string" },
                        maxGroupSize: { type: "integer" },
                        description: { type: "string" }
                    }
                },
                User: {
                    type: "object",
                    properties: {
                        name: { type: "string" },
                        email: { type: "string" },
                        password: { type: "string", minLength: 8 },
                        role: { type: "string", enum: ["user", "admin", "moderator", "guide", "lead-guide"] }
                    }
                }
            }
        },
        security: [{
            bearerAuth: []
        }]
    },
    apis: ["./routes/*.js"],
};
const specs = swaggerJsdoc(swaggerOptions);
app.use("/api-docs", swaggerUi.serve, swaggerUi.setup(specs));

app.use('/api/v1/tours', tourRouter);
app.use('/api/v1', userRouter);

const port = process.env.PORT || 3000;
app.listen(port, () => {
    console.log(`App is running on port ${port}`);
    console.log(`Documentation disponible sur http://localhost:${port}/api-docs`);
});
