

public class Profile {

	private int idCounter;
	private int uniqueId;
	private String userName;
	
	
	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public Profile(String userName){
		
		this.uniqueId = ++idCounter;
		this.userName = userName;
	}
	
	public void showAllDetails(){
		System.out.println("ID: " + uniqueId);
		System.out.println("Username: " + userName);
		
	}
	
	
	
}
