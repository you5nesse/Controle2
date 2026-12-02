package ma.project.entities;

public class Camion extends Vehicule{
    double charge;

	public Camion(int id, String marque, Double tarifJournalier, boolean disponible, double charge) {
		super(id, marque, tarifJournalier, disponible);
		this.charge = charge;
	}

	@Override
	public double calculerCout(int jours) {
		if (charge > 5)
			return (jours * 1.0) * tarifJournalier;
		else
			return jours * tarifJournalier;		
	}

	@Override
	public void afficherDetails() {
		// TODO Auto-generated method stub
		super.afficherDetails();
	}
 
}
