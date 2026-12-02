package ma.project.entities;

public class Voiture extends Vehicule {
	int nbPlaces;

	

	public Voiture(int id, String marque, Double tarifJournalier, boolean disponible, int nbPlaces) {
		super(id, marque, tarifJournalier, disponible);
		this.nbPlaces = nbPlaces;
	}

	@Override
	public double calculerCout(int jours) {
		if(nbPlaces > 5) return tarifJournalier * (jours*0.5);
		else return tarifJournalier * jours;
	}

	@Override
	public void afficherDetails() {
		// TODO Auto-generated method stub
		super.afficherDetails();
	}
    
}
