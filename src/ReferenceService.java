
public class ReferenceService {
	
	private ReferenceManager refManager = new ReferenceManager();
	
	public ReferenceService(ReferenceManager refManager){
		
		this.refManager = refManager;
	}
	
	
	public void addReference(String refName,  String title,String url){
		
		Reference reference = new Reference(refName, title, url);
		refManager.addReference(reference);
		
		

		
	}
	
	public void showAllReference(){
		for (Reference r : refManager.getList()){
			r.showAllDetails();
		}
		
	}
	
	
	
	

}
