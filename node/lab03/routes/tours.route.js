import express from "express"
import {
    deleteAllTours,
    deleteTourById,
    getAllTours, getMonthlyPlan,
    getTourById, getToursStats, postTour,
    postTours,
    updateTourById
} from '../controller/tours.js';
import {cheapTours} from "../middleware.js";
import {aliasTopTours} from "../middlewares/aliasTopTours.middleware.js";
import {getToursStatsService} from "../services/tours.service.js";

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
 *     summary: Créer une tour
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
 * /api/v1/tours/top-5-cheap:
 *   get:
 *     summary: Obtenir les 5 tours les moins chers
 *     tags: [Tours]
 *     responses:
 *       200:
 *         description: Succès
 */
tourRouter.route('/top-5-cheap') // a mettre au dessus des dynamiques (donc :id) car sinon ça marche pas
    .get(aliasTopTours, getAllTours);

/**
 * @swagger
 * /api/v1/tours/tours-stats:
 *   get:
 *     summary: Obtenir les stats
 *     tags: [Tours]
 *     responses:
 *       200:
 *         description: Succès
 */
tourRouter.route('/tours-stats')
    .get(getToursStats);

/**
 * @swagger
 * /api/v1/tours/monthly-plan/{year}:
 *   get:
 *     summary: Obtenir le plan mensuel pour une année donnée
 *     tags: [Tours]
 *     parameters:
 *       - in: path
 *         name: year
 *         required: true
 *         schema:
 *           type: integer
 *     responses:
 *       200:
 *         description: Plan mensuel récupéré avec succès
 */
tourRouter.route('/monthly-plan/:year')
    .get(getMonthlyPlan);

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
 *           type: string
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
 *           type: string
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
 *           type: string
 *     responses:
 *       200:
 *         description: Supprimé
 */
tourRouter.route('/:id')
    .get(getTourById)
    .put(updateTourById)
    .delete(deleteTourById);





export {tourRouter}