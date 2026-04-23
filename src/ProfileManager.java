import java.util.ArrayList;
import java.util.List;
public class ProfileManager {
	
	private List<Profile> userList = new ArrayList<>();
	
	public void addUser(Profile profile){
		userList.add(profile);
		
		System.out.println("Created new profile: " + profile.getUserName());
	}
	
	
	public List<Profile> getUserList(){
		return userList;
	}

	
	
}
