import express from "express"
import { login, signup } from "../controller/auth.controller.js";
import { getAllUsers, getUser, updateUser, deleteUser } from "../controller/users.controller.js";
import { verifyToken, checkRole, optionalVerifyToken } from "../middlewares/auth.middleware.js";

const userRouter = express.Router()

/**
 * @swagger
 * tags:
 *   name: Users
 *   description: Gestion des utilisateurs et authentification
 */

/**
 * @swagger
 * /api/v1/signup:
 *   post:
 *     summary: Inscription d'un nouvel utilisateur
 *     tags: [Users]
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             $ref: '#/components/schemas/User'
 *     responses:
 *       201:
 *         description: Utilisateur créé avec succès
 */
userRouter.post('/signup', optionalVerifyToken, signup);

/**
 * @swagger
 * /api/v1/login:
 *   post:
 *     summary: Connexion utilisateur
 *     tags: [Users]
 *     requestBody:
 *       required: true
 *       content:
 *         application/json:
 *           schema:
 *             type: object
 *             properties:
 *               email:
 *                 type: string
 *               password:
 *                 type: string
 *     responses:
 *       200:
 *         description: Connexion réussie, retourne le token
 */
userRouter.post('/login', login);

/**
 * @swagger
 * /api/v1/users:
 *   get:
 *     summary: Liste tous les utilisateurs (Admin)
 *     tags: [Users]
 *     security:
 *       - bearerAuth: []
 *     responses:
 *       200:
 *         description: Succès
 */
userRouter.route('/users')
    .get(verifyToken, checkRole('admin'), getAllUsers);

/**
 * @swagger
 * /api/v1/users/{id}:
 *   get:
 *     summary: Obtenir un utilisateur par ID (Admin)
 *     tags: [Users]
 *     security:
 *       - bearerAuth: []
 *     parameters:
 *       - in: path
 *         name: id
 *         required: true
 *         schema:
 *           type: string
 *     responses:
 *       200:
 *         description: Succès
 *   patch:
 *     summary: Mettre à jour un utilisateur (Admin)
 *     tags: [Users]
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
 *             $ref: '#/components/schemas/User'
 *     responses:
 *       200:
 *         description: Mis à jour
 *   delete:
 *     summary: Supprimer un utilisateur (Admin)
 *     tags: [Users]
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
userRouter.route('/users/:id')
    .get(verifyToken, checkRole('admin'), getUser)
    .patch(verifyToken, checkRole('admin'), updateUser)
    .delete(verifyToken, checkRole('admin'), deleteUser);

export { userRouter }
