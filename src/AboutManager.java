import java.util.ArrayList;
import java.util.List;
public class AboutManager {
	
	private List<About> aboutList = new ArrayList<>();
	
	public void addAbout(About about){
		aboutList.add(about);
	}
	
	public List<About> getList(){
		return aboutList;
	}
	
	//update method
	
}
