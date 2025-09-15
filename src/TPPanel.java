/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author alexi
 */
import java.awt.Panel;
import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * @author Alain BOUJU
 *
 */
public class TPPanel extends Panel {
	TPClient main=null;
	Button bDroit, bGauche, bHaut, bBas, bQuitter,bActualiser;

	public TPPanel(TPClient pTPClient)
	{
		this.main = pTPClient;
		// Button Droit
		bDroit=new Button("Droit");
		bDroit.addActionListener( new ListenBoutonDroit());
		this.add(bDroit);
		// Button Gauche
		bGauche =new Button("Gauche");
		bGauche.addActionListener( new ListenBoutonGauche());
		this.add(bGauche);
		// Button Haut
		bHaut =new Button("Haut");
		bHaut.addActionListener( new ListenBoutonHaut());
		this.add(bHaut);
		// Button Gauche
		bBas =new Button("Bas");
		bBas.addActionListener( new ListenBoutonBas());
		this.add(bBas);
                //Bouton Quitter
		bQuitter =new Button("Quitter");
		bQuitter.addActionListener( new ListenBoutonQuitter());
		this.add(bQuitter);
	}

	class ListenBoutonDroit implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{
			main.placer("d");
		}
	}
	class ListenBoutonGauche implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{	
			main.placer("g");
		}
	}
	class ListenBoutonHaut implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{

			main.placer("h");
		}
	}
	class ListenBoutonBas implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{

			main.placer("b");
		}
	}
        class ListenBoutonQuitter implements ActionListener
	{
		public void actionPerformed(ActionEvent e)
		{

			main.placer("q");
		}
	}
}
