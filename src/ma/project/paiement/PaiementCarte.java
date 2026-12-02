package ma.project.paiement;

public class PaiementCarte implements IPaiement {

	@Override
	public boolean payer(double montant) {
   if(montant <= 0)
		return false;
   else {
	   System.out.println("paiement par carte effectue");
	   return true;
   }
	}

}
