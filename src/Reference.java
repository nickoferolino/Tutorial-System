
public class Reference implements Identifiable{
	
	private static int idCounter;
	private int id;
	private String refName;
	private String title;
	private String url;
	
	
	
	public Reference(String refName, String title, String url){
		this.refName = refName;
		this.title = title;
		this.url = url;
		this.id = ++idCounter;
	}
	
	public void setRefName(String refName){
		this.refName = refName;
	}
	
	public String getRefName(){
		return this.refName;
	}
	
	
	public void showAllDetails(){
		System.out.println("Website: " + this.refName);
		System.out.println("Title: " + this.title);
		System.out.println("Link: " + this.url);
		
	}

	@Override
	public int getID() {
		// TODO Auto-generated method stub
		return this.id;
	}
	
	
	
	
	
	

}
