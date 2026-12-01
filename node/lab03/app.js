import express from "express";
import swaggerJsdoc from "swagger-jsdoc";
import swaggerUi from "swagger-ui-express";
import { tourRouter } from "./routes/tours.route.js";

const app = express();
app.use(express.json());

const swaggerOptions = {
    definition: {
        openapi: "3.0.0",
        info: {
            title: "API de Tours",
            version: "1.0.0",
        },
        components: {
            schemas: {
                Tour: {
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

const port = 3000;
app.listen(port, () => {
    console.log(`App is running on port ${port}`);
    console.log(`Documentation disponible sur http://localhost:${port}/api-docs`);
});