import express from "express"
import {deleteTourById, getAllTours, getTourById, postTours, updateTourById} from '../controller/tours.js';

const tourRouter = express.Router()
/**
* @swagger
* /api/v1/tours:
*   get:
*     summary: Liste tous les tours
*     tags: [Tours]
*     responses:
*       200:
*         description: Succès
*   post:
*     summary: Créer un tour
*     tags: [Tours]
*     requestBody:
*       required: true
*       content:
*         application/json:
*           schema:
*             $ref: '#/components/schemas/Tour'
*     responses:
*       201:
*         description: Créé
*/
tourRouter.route('/')
    .get(getAllTours)
    .post(postTours);

/**
* @swagger
* /api/v1/tours/{id}:
*   get:
*     summary: Trouver un tour par ID
*     tags: [Tours]
*     parameters:
*       - in: path
*         name: id
*         required: true
*         schema:
*           type: integer
*     responses:
*       200:
*         description: Détails du tour
*   put:
*     summary: Mettre à jour un tour
*     tags: [Tours]
*     parameters:
*       - in: path
*         name: id
*         required: true
*         schema:
*           type: integer
*     requestBody:
*       content:
*         application/json:
*           schema:
*             $ref: '#/components/schemas/Tour'
*     responses:
*       200:
*         description: Mis à jour
*   delete:
*     summary: Supprimer un tour
*     tags: [Tours]
*     parameters:
*       - in: path
*         name: id
*         required: true
*         schema:
*           type: integer
*     responses:
*       200:
*         description: Supprimé
*/
tourRouter.route('/:id')
    .get(getTourById)
    .put(updateTourById)
    .delete(deleteTourById);

export {tourRouter}