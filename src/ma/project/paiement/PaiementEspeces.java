package ma.project.paiement;

public class PaiementEspeces implements IPaiement {

	@Override
	public boolean payer(double montant) {
		   if(montant <= 0)
				return false;
		   else {
			   System.out.println("paiement par espece effectue");
			   return true;
		   }
	}
}
