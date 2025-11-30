
import java.util.Date;
public class Location {
	private Client clt;
	private Voiture voiture;
	private Date DateLocation;
	
	
	public Location(Client clt, Voiture voiture, Date dateLocation) {
		this.clt = clt;
		this.voiture = voiture;
		DateLocation = dateLocation;
	}


	public Client getClt() {
		return clt;
	}


	public Voiture getVoiture() {
		return voiture;
	}


	public Date getDateLocation() {
		return DateLocation;
	}


	public void setClt(Client clt) {
		this.clt = clt;
	}


	public void setVoiture(Voiture voiture) {
		this.voiture = voiture;
	}


	public void setDateLocation(Date dateLocation) {
		DateLocation = dateLocation;
	}


	@Override
	public String toString() {
		return "Location [clt=" + clt + ", voiture=" + voiture + ", DateLocation=" + DateLocation + "]";
	}
	
	
	
}
