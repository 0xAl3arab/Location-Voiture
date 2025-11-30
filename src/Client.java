
public class Client {
	private static int numClt=0;
	private String nomPrenom;
	private String telephone;
	private String email;
	
	
	public Client(String nomPrenom,String telephone,String email) {
		this.numClt = numClt++;
		this.nomPrenom = nomPrenom;
		this.telephone = telephone;
		this.email =  email;
	}


	public  int getNumClt() {
		return numClt;
	}


	public String getNomPrenom() {
		return nomPrenom;
	}


	public String getTelephone() {
		return telephone;
	}


	public String getEmail() {
		return email;
	}


	public static void setNumClt(int numClt) {
		Client.numClt = numClt;
	}


	public void setNomPrenom(String nomPrenom) {
		this.nomPrenom = nomPrenom;
	}


	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	@Override
	public String toString() {
		return "Client [nomPrenom=" + nomPrenom + ", telephone=" + telephone + ", email=" + email + "]";
	}
	
	
	
	
	
}
