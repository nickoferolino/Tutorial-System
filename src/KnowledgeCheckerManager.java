

public class KnowledgeCheckerManager  extends BaseManager<KnowledgeChecker> {

	public void addKnowledgeChecker(KnowledgeChecker knowledgeChecker){
		add(knowledgeChecker);
		
		System.out.println("Loading data from Knowledge Checker... " + "ID: "+ knowledgeChecker.getID() + " " + knowledgeChecker.getTitleName());
		
	}
	
	

	
	public boolean markAsCorrect(int id) {
	    KnowledgeChecker kc = getByID(id);

	    if (kc != null) {
	        kc.setCorrect(true);
	        return true;
	    }

	    return false;
	}
}
	    
	
	
	
	

