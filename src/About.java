
public class About implements Identifiable {
	private static int idCounter;
	private int id;
	private String aboutText;
	
	
	public About(String aboutText){
		this.aboutText = aboutText;
		this.id = ++idCounter;
		
	}
	
	public void setAbout(String about){
		
		this.aboutText = about;
	}
	
	public String getAbout(){
		return this.aboutText;
	}

	@Override
	public int getID() {
		// TODO Auto-generated method stub
		return this.id;
	}
}
