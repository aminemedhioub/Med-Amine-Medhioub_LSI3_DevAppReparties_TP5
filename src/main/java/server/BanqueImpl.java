package server;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Collection;
import java.util.Map;
import corbaBanque.Compte;
import corbaBanque.IBanqueRemotePOA;
public class BanqueImpl extends IBanqueRemotePOA {
    private final Map<Integer, Compte> comptes = new ConcurrentHashMap<>();
    private static final double TAUX_EUR_TO_DT = 3.4;
    @Override
    public void creerCompte(Compte cpte) {
        if (cpte == null) return;
        comptes.put(cpte.code, new Compte(cpte.code, cpte.solde));
        System.out.println("Compte créé : code=" + cpte.code + " solde=" + cpte.solde);
    }
    @Override
    public boolean verser(float mt, int code) {
        Compte c = comptes.get(code);
        if (c == null) {
            System.out.println("Verser échoué : compte introuvable code=" + code);
            return false;
        }
        c.solde += mt;
        System.out.println("Versé " + mt + " sur compte " + code + " -> solde=" + c.solde);
        return true;
    }
    @Override
    public boolean retirer(float mt, int code) {
        Compte c = comptes.get(code);
        if (c == null) {
            System.out.println("Retirer échoué : compte introuvable code=" + code);
            return false;
        }
        if (c.solde < mt) {
            System.out.println("Retirer échoué : fonds insuffisants pour compte " + code);
            return false;
        }
        c.solde -= mt;
        System.out.println("Retiré " + mt + " du compte " + code + " -> solde=" + c.solde);
        return true;
    }
    @Override
    public Compte getCompte(int code) {
        Compte c = comptes.get(code);
        if (c == null) {
            System.out.println("getCompte : introuvable code=" + code);
            return new Compte(-1, 0.0f);
        }
        return new Compte(c.code, c.solde);
    }
    @Override
    public Compte[] getComptes() {
        Collection<Compte> vals = comptes.values();
        Compte[] seq = new Compte[vals.size()];
        int i = 0;
        for (Compte c : vals) {
            seq[i++] = new Compte(c.code, c.solde);
        }
        return seq;
    }
    @Override
    public double conversion(float mt) {
        double dt = mt * TAUX_EUR_TO_DT;
        System.out.println("Conversion: " + mt + " EUR -> " + dt + " DT");
        return dt;
    }
}