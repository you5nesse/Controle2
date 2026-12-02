package ma.project.entities;

public class Moto extends Vehicule {
	int cylindree;

	

	public Moto(int id, String marque, Double tarifJournalier, boolean disponible, int cylindree) {
		super(id, marque, tarifJournalier, disponible);
		this.cylindree = cylindree;
	}



	@Override
	public double calculerCout(int jours) {
		if (cylindree > 500)
			return (jours * 0.3) * tarifJournalier;
		else
			return jours * tarifJournalier;
	}

}
