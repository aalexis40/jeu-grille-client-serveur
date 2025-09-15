
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import static java.time.zone.ZoneRulesProvider.refresh;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author alexi
 */
public class Client {
    
    
    public static void initEtat(ArrayList<TPClient> clients){       
       ArrayList<Integer> indices = new ArrayList<Integer>();
       ArrayList<Integer> numbers = new ArrayList<Integer>();
       ArrayList<Integer> teams = new ArrayList<Integer>();
       
       for(TPClient tpc : TPClient.clients){
           int i = tpc.rechercherNumber(tpc.getEtat(),tpc.getNumber());
           indices.add(i);
           numbers.add(tpc.getNumber()); 
           teams.add(tpc.getTeam());         
       }
       for(TPClient tpc :TPClient.clients){
           int i = tpc.rechercherNumber(tpc.getEtat(),tpc.getNumber());
           for(int j=0; j<indices.size();j++ ){
               if((int)indices.get(j)!=i){
                  tpc.addBoule((int)indices.get(j),(int)teams.get(j),(int)numbers.get(j));
               }
           } 
       }
    }
    
    public static void main(String[] args) throws IOException{
        Integer [] tab = {0,1,3,2,4};
        Scanner scanner = new Scanner(System.in);

        // Affiche "Ecrire un nombre: "
        System.out.println("4 joueurs :");
        int nbJoueurs = 4;
        int number;
        int team;
        int x;
        int y;
        TPClient tPClient;
        
        for(int i = 1;i<nbJoueurs+1;i++){
                    int compteur;
                    if(i<=2){
                        compteur = 1;
                        System.out.println("Equipe "+compteur);
                    }
                    else{compteur = 2;
                        System.out.println("Equipe "+compteur);}
                    System.out.println("Donner x, y : ");
                    number = tab[i];
                    team = compteur;
                    System.out.println("x :");
                    x = scanner.nextInt();
                    System.out.println("y : ");
                    y = scanner.nextInt();
                    
                    tPClient = new TPClient(number, team, x, y);
                    tPClient.minit(number, team, x, y);
                    TPClient.clients.add(tPClient);                     
        }
        Client.initEtat(TPClient.clients);
              
        for(TPClient tpc : TPClient.clients){
            tpc.pack();
            tpc.setSize(1000, 1000 + 200);
            tpc.setVisible(true);
        }
     
        // Affiche le nombre saisit par l'utilisateur
    
    }
    
    
}
