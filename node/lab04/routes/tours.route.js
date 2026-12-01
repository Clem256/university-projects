import express from "express"
import {
    deleteTourById,
    getAllTours, getMonthlyPlan,
    getTourById, getToursStats,
    postTours,
    updateTourById
} from '../controller/tours.controller.js';
import {aliasTopTours} from "../middlewares/aliasTopTours.middleware.js";
import { verifyToken, checkRole } from "../middlewares/auth.middleware.js";

const tourRouter = express.Router()

/**
 * @swagger
 * tags:
 *   name: Tours
 *   description: Gestion des tours
 */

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
 *     security:
 *       - bearerAuth: []
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             $ref: '#/components/schemas/Tour'
 *     responses:
 *       201:
 *         description: Créé
 *       401:
 *         description: Non authentifié
 *       403:
 *         description: Non autorisé
 */
tourRouter.route('/')
    .get(getAllTours)
    .post(verifyToken, checkRole('admin', 'moderator'), postTours);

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
tourRouter.route('/top-5-cheap')
    .get(aliasTopTours, getAllTours);

/**
 * @swagger
 * /api/v1/tours/tours-stats:
 *   get:
 *     summary: Obtenir les statistiques des tours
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
 *     security:
 *       - bearerAuth: []
 *     parameters:
 *       - in: path
 *         name: year
 *         required: true
 *         schema:
 *           type: integer
 *     responses:
 *       200:
 *         description: Succès
 */
tourRouter.route('/monthly-plan/:year')
    .get(verifyToken, checkRole('admin', 'moderator'), getMonthlyPlan);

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
 *     security:
 *       - bearerAuth: []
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
 *     security:
 *       - bearerAuth: []
 *     parameters:
 *       - in: path
 *         name: id
 *         required: true
 *         schema:
 *           type: string
 *     responses:
 *       204:
 *         description: Supprimé
 */
tourRouter.route('/:id')
    .get(getTourById)
    .put(verifyToken, checkRole('admin', 'moderator'), updateTourById)
    .delete(verifyToken, checkRole('admin', 'moderator'), deleteTourById);

export {tourRouter}
