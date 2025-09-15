# Jeu multijoueur en grille - Client/Serveur en Java

##  Présentation
Ce projet est un **jeu multijoueur en grille** développé en **Java**, utilisant une architecture **client-serveur** basée sur les **sockets**.  
Chaque joueur contrôle un pion placé sur une grille de **10x10 cases** et doit se déplacer tour par tour.  
Le serveur gère la logique du jeu (validation des déplacements, gestion des tours, élimination des joueurs) tandis que les clients affichent la grille et permettent aux joueurs d’interagir via une interface graphique **AWT**.

---

## Fonctionnalités principales
- Architecture **client/serveur** avec sockets TCP.  
- Affichage graphique de la grille et des pions (AWT / Canvas).  
- Déplacements possibles : **haut, bas, gauche, droite**.  
- Gestion des tours (chaque joueur joue à son tour).  
- Élimination automatique des joueurs bloqués.  
- Victoire lorsqu’il ne reste plus qu’une équipe.  
- Possibilité de quitter la partie en cours.  

---

## Structure du projet
- `Serveur.java` → gère les connexions, la logique du jeu et la communication.  
- `TPClient.java` → représente un joueur (interface graphique + communication).  
- `TPCanvas.java` → affiche la grille et les pions.  
- `TPPanel.java` → contient les boutons pour déplacer son pion.  

---

## Règles du jeu
1. Chaque joueur commence à une position initiale sur la grille.  
2. Les joueurs se déplacent à tour de rôle (haut, bas, gauche, droite).  
3. Si un joueur tente un mouvement impossible (mur ou case occupée), le serveur refuse l’action.  
4. Un joueur est **éliminé** s’il est bloqué par les adversaires.  
5. La partie se termine lorsqu’une équipe a éliminé les autres.  

---

## Installation & Lancement

### 1. Cloner le dépôt
```bash
git clone https://github.com/aalexis40/jeu-grille-client-serveur.git
cd jeu-grille-client-serveur
