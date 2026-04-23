
public class KnowledgeCheckerService {

	
	private KnowledgeCheckerManager knowledgdeCheckerManager;
	
	
	public KnowledgeCheckerService(KnowledgeCheckerManager knowledgeCheckerManager){
		this.knowledgdeCheckerManager = knowledgeCheckerManager;
	}
	
	
	
	public void addKnowledgeChecker(String titleName, String question, String answer)
	{
		KnowledgeChecker kc = new KnowledgeChecker(titleName, question, answer);
		knowledgdeCheckerManager.addKnowledgeChecker(kc);
	}
	
	
	
}
