
public class AboutService {

	private AboutManager aboutManager = new AboutManager();
	
	public AboutService(AboutManager aboutManager){
		this.aboutManager = aboutManager;
	}
	
	public void addAbout(String content){
		About about = new About(content);
		aboutManager.addA(about);
		
	}
	
	public void showAllAbout(){
		
		for(About a : aboutManager.getList()){
			System.out.println(a.getAbout());
		}
	}
	
	
	
	
}
