import java.awt.Frame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.WindowAdapter; // Window Event
import java.awt.event.WindowEvent; // Window Event

import java.net.Socket;
import java.util.Timer;
import java.util.TimerTask;


import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.BufferedReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * @author Alain BOUJU
 *
 */
public class TPClient extends Frame {
        
	byte [] etat = new byte [2*10*10];
	int team;
	int x;
	int y;
	int port = 3008;
	Socket socket = null;
        BufferedReader in;
        PrintWriter out;
	TPPanel tpPanel;
	TPCanvas tpCanvas;
	Timer timer;
        int compteur =0;
        final Scanner sc = new Scanner(System.in);//pour lire à partir du clavier
        private int number;
        public static ArrayList<TPClient> clients = new ArrayList<>();
        private String jouer;
        private int elimine = 0;
        
	/** Constructeur */
	public TPClient(int number,int team, int x, int y) throws IOException
	{
            this.socket = new Socket("localhost", port);
            
            this.out = new PrintWriter(this.socket.getOutputStream());
            this.in = new BufferedReader(new InputStreamReader(this.socket.getInputStream())); 
            
            setLayout(new BorderLayout());
            tpPanel = new TPPanel(this);
	    add("North", tpPanel);
	    tpCanvas = new TPCanvas(this.etat);
	    add("Center", tpCanvas);
            this.number = number;
            this.team = team;
	    timer = new Timer();               
	    //timer.schedule ( new MyTimerTask (  ) , 500,500) ;
            this.setTitle("Joueur " + this.number);
            this.jouer = "true";
	}
	/** Pour rafraichir la situation */
	public synchronized void refresh ()
	{

		tpCanvas.repaint();
	}
        
        
        public synchronized void placer(String p) {
            
        String retour ="Vous n'êtes pas autorisé à jouer"; //message délivré en l'absence de réponse du serveur
        int i = this.rechercherNumber(this.etat,this.number); //indice de la position actuelle du joueur de ce TPClient dans le panel
        int newIndice =1;//initialisation de l'indice de la position souhaitée par le joueur
        int team = this.team;
        int number = this.number;
            
        switch(p){
            case "g":   //bouton gauche
                for (byte by : this.etat) {//envoie de toutes les données de etat au serveur
                    out.println(by);
                    out.flush();
                }
                out.println("fin etat");
                out.flush();
                //envoie des informations sur la position du joueur et la position demandé par le joueur, soumis pour évaluation
                out.println(i);//envoi de la position  actuelle du joueur
                out.flush();
                newIndice = i-2;
                out.println(i-2);//envoi de la position souhaitée (i-2 s'il veut aller à gauche)
                out.flush();
                out.println(this.team);//evoi de la team du joueur 
                out.flush();
                out.println(this.number);//enoi du number du joueur
                out.flush();
                out.println(this.jouer);//envoi du statut de jouer au serveur
                out.flush();
                out.println("fin");
                out.flush();    
                
                try {
                    retour = in.readLine();
                }catch (IOException e) {
                }              
                break;
                
            case "d"://bouton droit
                for (byte by : this.etat) {
                    out.println(by);
                    out.flush();
                }
                out.println("fin etat");
                out.flush();
                out.println(i);
                out.flush();
                newIndice = i+2;
                out.println(i+2);
                out.flush();                 
                out.println(this.team);
                out.flush();
                out.println(this.number);
                out.flush();
                out.println(this.jouer);
                out.flush();
                out.println("fin");
                out.flush();  
                
                try {
                    retour = in.readLine();
                } catch (IOException e) {
                }
                break;
                
            case "h"://bouton haut
                for (byte by : this.etat) {
                    out.println(by);
                    out.flush();
                }
                out.println("fin etat");
                out.flush();
                out.println(i);
                out.flush();
                newIndice = i-20;
                out.println(i - 20);
                out.flush();
                out.println(this.team);
                out.flush();
                out.println(this.number);
                out.flush();
                out.println(this.jouer);
                out.flush();
                out.println("fin");
                out.flush();
                
                try {
                    retour = in.readLine();
                } catch (IOException e) {
                }
                break;
            case "b"://bouton bas
                for (byte by : this.etat) {
                    out.println(by);
                    out.flush();
                }
                out.println("fin etat");
                out.flush();
                out.println(i);
                out.flush();
                newIndice = i+20;
                out.println(i + 20);
                out.flush();
                out.println(this.team);
                out.flush();
                out.println(this.number);
                out.flush();
                out.println(this.jouer);
                out.flush();
                out.println("fin");
                out.flush();
                
                try {
                    retour = in.readLine();// on réceptionne le retour du serveur 
                } catch (IOException e) {
                }

                break;
            case "q"://bouton quitter
                  out.println("QUIT");
                  out.flush();
                  System.exit(0);
                  break;
                  
            case "a":       //bouton actualiser        
               refresh();
               break;
           
        }
                int numberSuppr; //indice du number à supprimer du panel en cas de valeur différnete de 0 renvoyée par le serveur
                switch(retour){ 
                    case "0"://aucune valeur à supprimer, on change juste pour chaque joueur l'etat du panel car le mouvement a été accepté
                        for (TPClient tpc : clients) {
                            tpc.changeEtat(i, newIndice, this.team, this.number);
                            tpc.refresh();
                        }
                        break;
                    case "1":
                        numberSuppr = rechercherNumber(this.etat, 1);//indice de la boule du joueur de number 1
                        for (TPClient tpc : clients) {//pour chaque joueur:   
                            //On supprime la boule 1 car le serveur a renvoyé 1
                            tpc.etat[numberSuppr] = 0;
                            tpc.etat[numberSuppr+1] = 0;
                            if(tpc.getNumber()==1){
                                tpc.setJouer("false");
                                }
                            tpc.changeEtat(i, newIndice, this.team, this.number);//on change l'état du panel
                            tpc.refresh();
                            
                        }
                        this.elimine++;
                        if (this.elimine == 2) {
                            JOptionPane.showMessageDialog(null,
                                    "Fin de la partie, vous avez gagné"
                                    + ""
                                    + "", "Message",
                                    JOptionPane.PLAIN_MESSAGE);
                            System.exit(0);
                        }
                        break;
                    case "2":
                        numberSuppr = rechercherNumber(this.etat, 2);
                        for (TPClient tpc : clients) {
                            tpc.etat[numberSuppr] = 0;
                            tpc.etat[numberSuppr + 1] = 0;
                            if (tpc.getNumber() == 2) {
                                tpc.setJouer("false");
                            }
                            tpc.changeEtat(i, newIndice, this.team, this.number);
                            tpc.refresh();
                        }
                        this.elimine++;
                        if (this.elimine == 2) {
                            JOptionPane.showMessageDialog(null,
                                    "Fin de la partie, vous avez gagné"
                                    + ""
                                    + "", "Message",
                                    JOptionPane.PLAIN_MESSAGE);
                            System.exit(0);
                        }
                        break;
                    case "3":
                        numberSuppr = rechercherNumber(this.etat, 3);
                        for (TPClient tpc : clients) {
                            tpc.etat[numberSuppr] = 0;
                            tpc.etat[numberSuppr + 1] = 0;
                            if (tpc.getNumber() == 3) {
                                tpc.setJouer("false");
                            }
                            tpc.changeEtat(i, newIndice, this.team, this.number);
                            tpc.refresh();
                        }
                        this.elimine++;
                        if (this.elimine == 2) {
                            JOptionPane.showMessageDialog(null,
                                    "Fin de la partie, vous avez gagné"
                                    + ""
                                    + "", "Message",
                                    JOptionPane.PLAIN_MESSAGE);
                            System.exit(0);
                        }
                        break;
                    case "4":
                        numberSuppr = rechercherNumber(this.etat, 4);
                        for (TPClient tpc : clients) {  
                            tpc.etat[numberSuppr] = 0;
                            tpc.etat[numberSuppr + 1] = 0;
                            if (tpc.getNumber() == 4) {
                                tpc.setJouer("false");
                            }
                            tpc.changeEtat(i, newIndice, this.team, this.number);
                            tpc.refresh();
                        }
                        this.elimine++;
                        if (elimine == 2) {
                            JOptionPane.showMessageDialog(null,
                                    "Fin de la partie, vous avez gagné"
                                    + ""
                                    + "", "Message",
                                    JOptionPane.PLAIN_MESSAGE);
                            System.exit(0);
                        }
                        break;
                          
                    default: //le message renvoyé par l'utilisateur est alors un message d'erreur le mouvement  n'a pas été accepté
                            
                        JOptionPane.showMessageDialog(null,
                                retour
                                + ""
                                + "", "Message",
                                JOptionPane.PLAIN_MESSAGE);
                }    
        }
              
        public void addBoule(int indice, int team, int number) {//méthode permettant d'ajouter une boule de team "team" et de number "number" à la position "indice" dans etat
            this.etat[indice] = (byte) number;
            this.etat[indice+1] = (byte) team;   
    }
        public static int rechercherNumber(byte[] etat, int number){// méthode permettant de retrouver l'indice de la boule du joueur de ce TPClient dans etat
            for(int i =0;i<etat.length;i++){
                if(etat[i] == (byte)(number)&& i%2==0){
                    return i;
                }
            }
            return 0;
        }
            
        public byte[] getEtat(){// renvoie l'etat de ce TPClient
            return this.etat;
        }
        
        public int getNumber(){//renvoie le number de ce TPClient
            return this.number;
        
        }
        public int getTeam() {//renvoie la team de ce TPClient
        return this.team;
    }

    public TPCanvas getTpCanvas() {//eenvoie le TPCanvas de ce TPClient
        return tpCanvas;
    }           
        
        public void changeEtat(int oldIndice,int newIndice,int team,int number){//supprime la boule d'indice oldIndice dans etat pour mettre une boule en newInidice de team "team" et de number "number"
            this.etat[oldIndice] = 0;
            this.etat[oldIndice+1] = 0;
            this.etat[newIndice] = (byte) number;
            this.etat[newIndice+1] = (byte)team;
        }
	/** Initialisations */
	public void minit(int number, int pteam, int px, int py)//initialise le TPCanvas avec la boule de ce TPClient
	{
            this.x = px;
            this.y = py;
            this.etat[2*px+20*py] = (byte)number; //convertion des coordonnées px et py en un indice dans etat : => 2x+20y=indice
            this.etat[2*px+20*py+1] =(byte)pteam;
	}
        
        public void setSocket(Socket socket2){
            this.socket = socket2;
        }
        
        public void setJouer(String a){
            this.jouer = a;
        }
        public String getTeamByNumber(int number){
            for(TPClient tpc : clients){
                if(tpc.number==number){
                    return Integer.toString(tpc.team);
                }
            }
            return "";
        }
	/**
	 * @param args
	 */
	
	/** Pour rafraichir */
	class MyTimerTask extends TimerTask{
		
		public void run ()
		{
			System.out.println("refresh");
          		refresh();
		}
	}
	
}
