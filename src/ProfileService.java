
public class ProfileService {
	
	
	private ProfileManager profileManager;
	
	public ProfileService(ProfileManager profileManager){
		this.profileManager = profileManager;
	}
	
	
	public void createUser(String userName, String aboutMe){
		Profile profile = new Profile(userName, aboutMe);
		profileManager.addUser(profile);
	}
	
	public void showUserDetails(int i){
		for(Profile profile : profileManager.getUserList()){
			profile.showAllDetails();
			
		}
		
		
	}

}
