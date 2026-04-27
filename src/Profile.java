

public class Profile implements Identifiable{

	private static int idCounter;
	private int uniqueId;
	private String userName;
	private String aboutMe;
	
	
	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
		
	}


	public Profile(String userName, String aboutMe){
		
		this.uniqueId = ++idCounter;
		this.userName = userName;
		this.aboutMe = aboutMe;
	}
	
	public void showAllDetails(){
		System.out.println("ID: " + this.uniqueId);
		System.out.println("Username: " + this.userName);
		System.out.println("About Me: " + this.aboutMe);
		
	}


	@Override
	public int getID() {
		// TODO Auto-generated method stub
		return this.uniqueId;
	}
	
	
	
}
