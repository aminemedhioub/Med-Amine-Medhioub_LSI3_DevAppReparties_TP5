package corbaServer;
import org.omg.CORBA.ORB;
import org.omg.PortableServer.POA;
import org.omg.PortableServer.POAHelper;
import org.omg.CosNaming.*;
import server.BanqueImpl;
import corbaBanque.IBanqueRemote;
import corbaBanque.IBanqueRemoteHelper;
public class BanqueServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();
            BanqueImpl banqueServant = new BanqueImpl();
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueServant);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            String name = "Banque";
            NameComponent path[] = ncRef.to_name(name);
            ncRef.rebind(path, href);
            System.out.println("BanqueServer prêt et enregistré dans le NameService sous le nom '" + name + "'.");
            System.out.println("En attente de requêtes client");
            orb.run();
        } catch (Exception e) {
            System.err.println("Erreur dans BanqueServer: " + e.getMessage());
            e.printStackTrace();}
    }
}
