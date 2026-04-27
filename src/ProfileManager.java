
public class ProfileManager extends BaseManager<Profile>{
	
	
	
	public void addUser(Profile profile){
		add(profile);
		
		System.out.println("Created new profile: " + profile.getUserName());
	}
	
	


	
	
}
