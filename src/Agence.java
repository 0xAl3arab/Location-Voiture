import java.util.Arrays;
import java.util.Date;
public class Agence {

    private String nomAgence;
    private Client[] listClt;
    private int nbClt;
    private Voiture[] listVoiture;
    private int nbVoiture;
    private Location[] listLocation;
    private int nbLocation;

    public Agence(String nomAgence) {
        this.nomAgence = nomAgence;
        this.listClt = new Client[100];
        this.listVoiture = new Voiture[100];
        this.listLocation = new Location[100];
        this.nbClt = 0;
        this.nbVoiture = 0;
        this.nbLocation = 0;
    }

    
    public String getNomAgence() { return nomAgence; }
    public void setNomAgence(String nomAgence) { this.nomAgence = nomAgence; }

    public Client[] getListClt() { return listClt; }
    public int getNbClt() { return nbClt; }

    public Voiture[] getListVoiture() { return listVoiture; }
    public int getNbVoiture() { return nbVoiture; }

    public Location[] getListLocation() { return listLocation; }
    public int getNbLocation() { return nbLocation; }

    // ==== CLIENT ====
    public Client getClient(int numClt) {
        for(int i = 0; i < nbClt; i++) {
            if(listClt[i].getNumClt() == numClt)
                return listClt[i];
        }
        return null;
    }

    public void addClient(Client clt) {
        if(nbClt < 100) {
            listClt[nbClt++] = clt;
        }
    }

    public boolean deleteClient(int numClt) {
        for(int i = 0; i < nbClt; i++) {
            if(listClt[i].getNumClt() == numClt) {
                listClt[i] = listClt[nbClt-1];
                listClt[nbClt-1] = null;
                nbClt--;
                return true;
            }
        }
        return false;
    }


    public Voiture getVoiture(String immat) {
        for(int i = 0; i < nbVoiture; i++) {
            if(listVoiture[i].getImmat().equalsIgnoreCase(immat))
                return listVoiture[i];
        }
        return null;
    }

    public boolean addVoiture(Voiture voiture) {
        if(nbVoiture < 100) {
            listVoiture[nbVoiture++] = voiture;
            return true;
        }
        return false;
    }

    public boolean deleteVoiture(String immat) {
        for(int i = 0; i < nbVoiture; i++) {
            if(listVoiture[i].getImmat().equalsIgnoreCase(immat)) {
                listVoiture[i] = listVoiture[nbVoiture-1];
                listVoiture[nbVoiture-1] = null;
                nbVoiture--;
                return true;
            }
        }
        return false;
    }

    public Voiture[] getListVoitureByMarq(String marque) {
        Voiture[] list = new Voiture[100];
        int j = 0;
        for(int i = 0; i < nbVoiture; i++) {
            if(listVoiture[i].getMarque().equalsIgnoreCase(marque)) {
                list[j++] = listVoiture[i];
            }
        }
        return list;
    }

    public Voiture[] getListVoitureByPrix(float minPrix, float maxPrix) {
        Voiture[] list = new Voiture[100];
        int j = 0;
        for(int i = 0; i < nbVoiture; i++) {
            float prix = listVoiture[i].getPrixLocation();
            if(prix >= minPrix && prix <= maxPrix) {
                list[j++] = listVoiture[i];
            }
        }
        return list;
    }

   
    public boolean addLocation(int numClt, String immat,Date date) {
        Client clt = getClient(numClt);
        Voiture voiture = getVoiture(immat);

        if (clt == null || voiture == null)
            return false;

        listLocation[nbLocation++] = new Location(clt, voiture,date);
        return true;
    }

    public boolean deleteLocation(int numClt, String immat) {
        for(int i = 0; i < nbLocation; i++) {
            if(listLocation[i].getClt().getNumClt() == numClt &&
               listLocation[i].getVoiture().getImmat().equalsIgnoreCase(immat)) {
                listLocation[i] = listLocation[nbLocation-1];
                listLocation[nbLocation-1] = null;
                nbLocation--;
                return true;
            }
        }
        return false;
    }

    public Location[] getLocationClient(int numClt) {
        Location[] list = new Location[100];
        int j = 0;
        for(int i = 0; i < nbLocation; i++) {
            if(listLocation[i].getClt().getNumClt() == numClt) {
                list[j++] = listLocation[i];
            }
        }
        return list;
    }

    @Override
    public String toString() {
        return "Agence{" +
                "nomAgence='" + nomAgence + '\'' +
                ", nbClt=" + nbClt +
                ", nbVoiture=" + nbVoiture +
                ", nbLocation=" + nbLocation +
                '}';
    }
}
