
import java.util.ArrayList;
import java.util.List;

public class KnowledgeCheckerManager {

	private List<KnowledgeChecker> knowledgeCheckerList = new ArrayList<>();
	
	
	
	
	public void addKnowledgeChecker(KnowledgeChecker knowledgeChecker){
		knowledgeCheckerList.add(knowledgeChecker);
		
		System.out.println("Loading data from Knowledge Checker... " + "ID: "+ knowledgeChecker.getID() + " " + knowledgeChecker.getTitleName());
		
	}
	
	
	public KnowledgeChecker getByID(int index)
	{
		
		for(KnowledgeChecker kc : knowledgeCheckerList )
		{
			if(kc.getID() == index)
			{
				return kc;
			}
			
		}
		
		return null;
	}
	
	
	public List<KnowledgeChecker> getList(){
		return knowledgeCheckerList;
		
	}
	public void removeKnowledgeChecker(int index)
	{
		
		for(KnowledgeChecker kc : knowledgeCheckerList )
		{
			if(kc.getID() == index)
			{
				knowledgeCheckerList.remove(kc);
				System.out.println("Removed: " + kc.getTitleName());
			}
			
		}
	}
	
	public void markAsCorrect(KnowledgeChecker kc){
	    kc.setCorrect(true);
	}
	    
	
	
	
	
}
