package corbaClient;
import corbaBanque.*;
import org.omg.CORBA.ORB;
import org.omg.CORBA.Object;
import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;
public class BanqueClient {
    public static void main(String[] args) {
        try {

            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.cosnaming.CNCtxFactory");
            env.put(Context.PROVIDER_URL, "iiop://localhost:900");

            Context ctx = new InitialContext(env);
            System.out.println("Connexion à l’annuaire CORBA réussie...");
            Object objRef = (Object) ctx.lookup("Banque");
            System.out.println("Référence de l'objet distant trouvée...");
            IBanqueRemote banque = IBanqueRemoteHelper.narrow((org.omg.CORBA.Object) objRef);
            System.out.println("Stub du service Banque obtenu avec succès.");
            Compte c1 = new Compte(101, 500.0f);
            Compte c2 = new Compte(102, 1200.0f);
            banque.creerCompte(c1);
            banque.creerCompte(c2);
            banque.verser(300.0f, 101);
            banque.retirer(100.0f, 102);
            Compte compte101 = banque.getCompte(101);
            System.out.println("Compte 101 -> solde = " + compte101.solde);
            Compte[] tous = banque.getComptes();
            System.out.println("Liste de tous les comptes :");
            for (Compte cp : tous) {
                System.out.println(" - Compte " + cp.code + " | Solde = " + cp.solde);
            }

            double montantDT = banque.conversion(50.0f);
            System.out.println("50 EUR = " + montantDT + " DT");
            System.out.println("Test du client CORBA terminé avec succès.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
