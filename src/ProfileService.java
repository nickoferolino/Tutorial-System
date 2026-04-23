
public class ProfileService {
	
	
	private ProfileManager profileManager;
	
	public ProfileService(ProfileManager profileManager){
		this.profileManager = profileManager;
	}
	
	
	public void createUser(String userName){
		Profile profile = new Profile(userName);
		profileManager.addUser(profile);
	}

}
