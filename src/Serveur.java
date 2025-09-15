/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author alexi
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import static java.time.zone.ZoneRulesProvider.refresh;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author alexi
 */
public class Serveur {
    public static boolean msg = true; //variable passant à false lorsque un certain type de données a été envoyé et que les données qui vont suivre sont à traiter différement
    public static int nbClient = 1;
    public static int number =0;
    public static ArrayList<Integer> numbers = new ArrayList<Integer>(){{add(1);add(2);add(3);add(4);}};//valeur de number possible pour afficher le joueur devant jouer
    public static int modulo = 4;//permet de cycler pour afficher le joueur qui doit jouer
    
    
    public static String verifMouvement(ArrayList<Integer> etat, ArrayList<String> datas){//return un message correspondant à la possibilité ou non du déplacement souhaité par le joueur en fonction de l'etat du panel

        int oldIndice = Integer.valueOf(datas.get(0));
        int newIndice = Integer.valueOf(datas.get(1));
        
        if (newIndice == -2 && oldIndice == 0) {
            return "Mouvement vers la gauche impossible";
        }
        
        if (newIndice < 0) {// boule déjà au bord haut de la grille
            return "Mouvement vers le haut impossible";
        }
        if(newIndice==200 && oldIndice ==198){
            return "Mouvement vers la droite impossible";
        }

        if(newIndice>198){
            return "Mouvement vers le bas impossible";
        }
        if(!etat.get(newIndice).equals(0)){//une boule est déjà placée ici
            return "Un joueur est déjà placé ici";
        }

        return "mouvement possible";
    }
    
    public static String bloque(ArrayList<Integer> etat, ArrayList<String> datas){//return le number d'un joueur bloqué s'il existe
        //On récupère les données du ouvement souhaité par le joueur
        int oldIndice = Integer.valueOf(datas.get(0));
        int newIndice = Integer.valueOf(datas.get(1));
        int team = Integer.valueOf(datas.get(2));
        int number = Integer.valueOf(datas.get(3));
        //On construit le nouvelle état à partir du mouvement souhaité par la joueur. La méthode est appelée à un moment où l'on sait que  ce mouvement est faisable, donc il n'y a pas de contraintes à vérifier.
        etat.set(oldIndice,0);
        etat.set(oldIndice+1,0);
        etat.set(newIndice,number);
        etat.set(newIndice+1,team);
        String position = "";
        for(int i =0;i<etat.size();i+=2){//On boucle sur chaque indice pair
            if(etat.get(i)!=0){//on a trouvé une boule joueur dans etat, vérifions si elle esr entourée:
                if(i!=0 && i!=18 && i!=180 && i!=198){// on vérifie qu'elle n'est pas dans un coin, sinon elle ne peut pas être entourée
                    
                    if(0<i && i<18){//1er cas: la boule est sur la ligne du haut
                        position = "haut";
                        if(etat.get(i-2)!=0 && etat.get(i+2)!=0){//la boule est entourée de deux boules
                            if(etat.get(i-1)!=etat.get(i+1) && etat.get(i+3)!=etat.get(i+1)){//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }
                    }
                    
                    if (180 < i && i < 198) {//2eme cas: la boule est sur la ligne du bas
                        position = "bas";
                        if (etat.get(i - 2) != 0 && etat.get(i + 2) != 0) {//la boule est entourée de deux boules
                            if (etat.get(i - 1) != etat.get(i + 1) && etat.get(i + 3) != etat.get(i + 1)) {//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }
                    }
                    
                    if(i%20==0){//3eme cas =: la ligne est sur la colone de gauche
                        position = "gauche";
                        if (etat.get(i - 20) != 0 && etat.get(i + 20) != 0) {//la boule est entourée de deux boules
                            if (etat.get(i - 19) != etat.get(i + 1) && etat.get(i + 21) != etat.get(i + 1)) {//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }
                    }
                    
                    if ((i+2) % 20 == 0) {//3eme cas =: la ligne est sur la colone de droite
                        position = "droite";
                        if (etat.get(i - 20) != 0 && etat.get(i + 20) != 0) {//la boule est entourée de deux boules
                            if (etat.get(i - 19) != etat.get(i + 1) && etat.get(i + 21) != etat.get(i + 1)) {//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }
                    }
                    //on doit maintenant tester le cas général où la boule n'est pas sur un bord ou sur dans un coin
                    if(position.equals("")){
                        if (etat.get(i - 20) != 0 && etat.get(i + 20) != 0) {//la boule est entourée de deux boules
                            if (etat.get(i - 19) != etat.get(i + 1) && etat.get(i + 21) != etat.get(i + 1)) {//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }
                        if (etat.get(i - 2) != 0 && etat.get(i + 2) != 0) {//la boule est entourée de deux boules
                            if (etat.get(i - 1) != etat.get(i + 1) && etat.get(i + 3) != etat.get(i + 1)) {//ces deux boules sont de team opposée à la boule trouvée
                                return Integer.toString(etat.get(i));
                            }
                        }                                  
                    }
                }    
            }
            }
          return"0";//on a trouvé aucune boule entourée, on return autre chose que les numbers existants
    }
    
    public static int supprimeJoueur(String bloque){//métohde qui supprime dans le numbers des valeurs possibles de number le number s'il existe à supprimer. Return 0 si rien n'a été fait et 1 sinon
        ArrayList<Integer> a = new ArrayList<Integer>(); //On construit un nouvel arraylist dans lequel on ajoute les valeurs de numbers si elles ne correspondent pas à l'éventuelle valeur à supprimer trouvée par bloque()
        int result = 0;
        int bloqueInt = Integer.valueOf(bloque);
            for ( Integer num : numbers){
                if (num != bloqueInt){
                    a.add(num);                        
                }
                else{
                    result =1; 
                }
            }  
            numbers = a;//java.util.ConcurrentModificationException  si on modifie numbers avec remove() 
            return result;
    }
       
    public static void main(String[] args) throws IOException {
        final int port = 3008;
        ServerSocket serverSocket = new ServerSocket(port);
        
        ArrayList<String> datas = new ArrayList<String>();//arraylist des données correspondant au déplacement souhaité par le joueur
        ArrayList<Integer> etat = new ArrayList<Integer>();//etat actuelle du panel envoyé par le joueur souhaitant bouger pour analyser si le mouvement souhaité est possible

        System.out.println("Serveur démarré...");
        System.out.println("En attente de Joueurs...");

        while (true) {
            
            Socket clientSocket = serverSocket.accept();
            System.out.println("Joueur" + nbClient+ " conecté");
            nbClient++;
            Thread t = new Thread() {
                public void run() {
                    try (
                            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                            Scanner in = new Scanner(clientSocket.getInputStream());) {
                        while (in.hasNextLine()) {
                            String input = in.nextLine();//message envoyé par le joueur TPClient

                            if (input.equalsIgnoreCase("QUIT")) {//reception du message mettant fin à la connexion
                                break;
                            }
                            if(input.equalsIgnoreCase("fin etat")){// transition entre la récupération des données d'un etat et des valeurs suivantes
                                msg = false; //passage de msg à false pour entrer dans le else décrit en bas et repérer la transition entre les données de etat et de datas
                            }
                            if (input.equalsIgnoreCase("false")) {//on rentre ici lorsque le joueur ne peut pas jouer en réalité                               
                                out.println("Vous n'êtes pas autorisé à jouer");

                                msg = true;//On repasse msg à true pour être prêt à recevoir de nouvelles données
                                //On supprime les valeurs envoyées par l'utilisateur ne pouvant pas jouer en réalité
                                datas.clear();
                                etat.clear();
                            }
                            if (input.equalsIgnoreCase("fin")) {//on rentre ici lorsque les deux tableaux sont bien remplis   
                                

                                if(Integer.valueOf(datas.get(3))!=(numbers.get(number%modulo))){//Si un joueur "Integer.valueOf(datas.get(3))" a essayé de jouer alors que ce n'était pas son tour "numbers.get(number%modulo"
                                    out.println("C'est le tour du joueur "+(numbers.get(number%modulo)));
                                    msg = true;
                                    datas.clear();
                                    etat.clear();
                                } 
                                else{//si c'est bien son tour:
                                    
                                String mouv = verifMouvement(etat,datas);//on vérifie si le mouvement est possible
                                if(mouv.equals("mouvement possible")){//s'il est possible:
                                    String b = bloque(etat,datas);//on vérifie si ce mouvement conduit à une situation de blocage
                                    int result = supprimeJoueur(b);
                                    if(result == 1){//s'il y a blocage:
                                        modulo--;//on cycle désormais sur une valeur plus petite de 1 car un joueur a été supprimé dans numbers

                                    }
                                    out.println(bloque(etat,datas));//on renvoie au joueur la situation corrspondant à la réalisation de son mouvement
                                    /*if (elimine == 2) {//deux joueurs ont été éliminés
                                        out.println("Fin de la partie, l'equipe " + teamPerdue + " a gagné");
                                    }*/
                                    number++;
                                }
                                    else{out.println(mouv);}//le mouvement n'a pas été accepté, on renvoie au joueur le message d'erreur à afficher
                                    msg = true;
                                    datas.clear();
                                    etat.clear();                                    
                                }
                            }
                            refresh();

                            
                            if(msg && !input.equals("fin etat") ){//ajoute des données de etat tant que msg=true
                                if(!input.equals("fin") && !input.equals("false")){
                            etat.add(Integer.valueOf(input));}
                            }
                            else if(!input.equals("fin etat") &&!input.equals("fin")){//passage des données relatives au déplacement souhaité par le joueur
                                datas.add(input);
                            }                       
                            
                        }
                        System.out.println("Joueurs déconectés");
                        //fermer le flux et la session socket
                        out.close();
                        clientSocket.close();
                        serverSocket.close();
                        System.exit(0);
                    } catch (IOException e) {
                    }
                }
            };
            t.start();
        }
    }
}
