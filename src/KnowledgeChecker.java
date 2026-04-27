
public class KnowledgeChecker implements Identifiable{
	
	private static int idCounter = 0;
	private int id;
	private String titleName;
	private String question;
	private String answer;
	private boolean isCorrect;
	
	
	public KnowledgeChecker(String titleName, String question, String answer) {
		
		this.id = ++idCounter;
		this.titleName = titleName;
		this.question = question;
		this.answer = answer;
		this.isCorrect = false;
	}
	
	public String getTitleName() {
		return titleName;
	}
	public void setTitleName(String titleName) {
		this.titleName = titleName;
	}
	public String getQuestion() {
		return question;
	}
	public void setQuestion(String question) {
		this.question = question;
	}
	public String getAnswer() {
		return answer;
	}
	public void setAnswer(String answer) {
		this.answer = answer;
	}
	public boolean isCorrect() {
		return isCorrect;
	}
	public void setCorrect(boolean isCorrect) {
		this.isCorrect = isCorrect;
	}
	
	public int getID()
	{
		return this.id;
	}
	public void showAllDetails()
	{
		System.out.println("ID: " + id);
		System.out.println("Topic: " + this.titleName);
		System.out.println("Question: \n" + this.question);
		System.out.println("Answer: " + this.answer);
		System.out.println("User answer is correct?"  + this.isCorrect);
		
	}


	
	
	
	
	
	
}
