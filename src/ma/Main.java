package ma;

import ma.project.entities.Camion;
import ma.project.entities.Moto;
import ma.project.entities.Vehicule;
import ma.project.entities.Voiture;

public class Main {
 public static void main(String[] args) {
	 
	Vehicule [] vehicules = {
			new Moto(0, "Yamaha", 200.0, false,125),
			new Voiture(1,"Dacia ", 300.0, true,5),
			new Camion(2, "volvo", 800.0, false, 8)
	};
			
	}
}

