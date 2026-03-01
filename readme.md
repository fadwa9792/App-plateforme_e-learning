

# Plateforme E-Learning – Application Desktop Java
## Description

La Plateforme E-Learning est une application desktop développée en Java Swing permettant de gérer une plateforme d’apprentissage académique.

Elle permet :

- la gestion des utilisateurs

- la gestion des apprenants

- la gestion des cours

- le suivi de progression

- l’authentification sécurisée

- l’affichage de statistiques

L’application est connectée à une base de données MySQL via JDBC.

## Architecture du projet

L’application suit une architecture en couches :

DAO → accès aux données

Model → entités métier

Service → logique métier

UI → interface graphique

Util → sécurité (hash des mots de passe)

Structure :

![alt text](screens/img2.jpeg)

- Authentification (login / inscription)
- Gestion des utilisateurs
- Gestion des apprenants
- Gestion des cours
- Gestion de la progression
- Statistiques
- Interface graphique Swing

## Sécurité

### Les mots de passe sont :

hashés

non stockés en clair

Implémentation dans :

util/PasswordUtil.java


## Diagramme de classe 
![alt text](screens/img1.jpeg)
## Diagramme de cas d'utilisation
![alt text](screens/img.jpeg)

## Base de données

Créer la base :

CREATE DATABASE plateforme_elearning;

Configurer :

src/db/DbConnection.java

## Installation (Recommandée)

L’application est fournie avec un installateur :

Plateforme_E-learning_Setup.exe

### Étapes :

Lancer le setup

Installer

Lancer l’application depuis le raccourci

 MySQL doit être démarré.

## Technologies

Java Swing

JDBC

MySQL

JFreeChart

NetBeans

## Entités principales

User

Apprenant

Cours

Progression

## Statistiques

L’application fournit :

agrégations des données

visualisation graphique

## Objectif

Ce projet a été réalisé dans le cadre d’un projet académique visant à :

appliquer l’architecture en couches

implémenter un CRUD complet

sécuriser les mots de passe

concevoir une interface graphique

déployer une application installable
##  Démonstration de l'application

### Cliquez sur l'image pour voir la vidéo de test :

[![Voir la démo](screens/video-demo.jpeg)](https://media.githubusercontent.com/media/fadwa9792/App-plateforme_e-learning/main/demo/test-application.mp4)

