import express from "express";
import {deleteUserById, getAllUsers, getUserById, postUsers, updateUserById} from '../controller/users.js';

const userRouter = express.Router();

/**
* @swagger
* /api/v1/users:
*     get:
*         summary: Liste tous les utilisateurs
*         tags: [Users]
*         responses:
*             200:
*                 description: Succès
*     post:
*         summary: Créer un utilisateur
*         tags: [Users]
*         requestBody:
*             required: true
*             content:
*                 application/json:
*                     schema:
*                         $ref: '#/components/schemas/User'
*         responses:
*             201:
*                 description: Créé
*/
userRouter.route('/')
    .get(getAllUsers)
    .post(postUsers);

/**
* @swagger
* /api/v1/users/{id}:
*     get:
*         summary: Trouver un utilisateur par ID
*         tags: [Users]
*         parameters:
*             - in: path
*               name: id
*               required: true
*               schema:
*                 type: string
*         responses:
*             200:
*                 description: Utilisateur trouvé
*     put:
*         summary: Modifier un utilisateur
*         tags: [Users]
*         parameters:
*             - in: path
*               name: id
*               required: true
*               schema:
*                 type: string
*         requestBody:
*             content:
*                 application/json:
*                     schema:
*                         $ref: '#/components/schemas/User'
*         responses:
*             200:
*                 description: Mis à jour
*     delete:
*         summary: Supprimer un utilisateur
*         tags: [Users]
*         parameters:
*             - in: path
*               name: id
*               required: true
*               schema:
*                 type: string
*         responses:
*             200:
*                 description: Supprimé
*/
userRouter.route('/:id')
    .get(getUserById)
    .put(updateUserById)
    .delete(deleteUserById);

export {userRouter};