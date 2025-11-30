
public class Voiture {
	private String immat;
	private String marque;
	private float prixLocation;
	
	
	public Voiture(String immat, String marque, float prixLocation) {
		this.immat = immat;
		this.marque = marque;
		this.prixLocation = prixLocation;
	}


	public String getImmat() {
		return immat;
	}


	public String getMarque() {
		return marque;
	}


	public float getPrixLocation() {
		return prixLocation;
	}


	public void setImmat(String immat) {
		this.immat = immat;
	}


	public void setMarque(String marque) {
		this.marque = marque;
	}


	public void setPrixLocation(float prixLocation) {
		this.prixLocation = prixLocation;
	}


	@Override
	public String toString() {
		return "Voiture [immat=" + immat + ", marque=" + marque + ", prixLocation=" + prixLocation + "]";
	}
	
	
	
}
