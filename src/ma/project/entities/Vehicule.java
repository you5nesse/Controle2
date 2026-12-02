package ma.project.entities;

public abstract class Vehicule implements Identifiable  {
   protected int id;
   protected String marque ;
   protected Double tarifJournalier ;
   protected boolean disponible;
   public double calculerCout(int jours) {
	   return jours*tarifJournalier;
   }
   public Vehicule(int id, String marque, Double tarifJournalier, boolean disponible) {
	super();
	this.id = id;
	this.marque = marque;
	this.tarifJournalier = tarifJournalier;
	this.disponible = disponible;
   }
   public void afficherDetails() {
	   System.out.println("marque "+marque);
	   System.out.println("tarifJournalier "+tarifJournalier);
	   System.out.println("disponibilite "+disponible);
   }
}
