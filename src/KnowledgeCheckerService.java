import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KnowledgeCheckerService {


	
	private KnowledgeCheckerManager knowledgeCheckerManager;
	Scanner scan = new Scanner(System.in);
	
	public KnowledgeCheckerService(KnowledgeCheckerManager knowledgeCheckerManager){
		this.knowledgeCheckerManager = knowledgeCheckerManager;
	}
	
	
	
	public void addKnowledgeChecker(String titleName, String question, String answer)
	{
		KnowledgeChecker kc = new KnowledgeChecker(titleName, question, answer);
		knowledgeCheckerManager.addKnowledgeChecker(kc);
	}
	
	
	public void showKnowledgeChecker()
	{
		
	}
	
	
	public void showAllKnowledgeChecker()
	{
		for(KnowledgeChecker kc : knowledgeCheckerManager.getList()){
			kc.showAllDetails();
		}
			
		
		
	}
	public void showAllKnowledgeChecker(int index)
	{
		int i = 1;
		//Create a list for object with same TitleName
		List<KnowledgeChecker> questions = new ArrayList<>();
		
		for(KnowledgeChecker kc : knowledgeCheckerManager.getList())
		{
			if(index == 1){
				if(kc.getTitleName().equals("What is OOP")){
					questions.add(kc);
				}
			}
			if(index == 2){
				if(kc.getTitleName().equals("What is Abstraction")){
					questions.add(kc);
				}
			}
			if(index == 3){
				if(kc.getTitleName().equals("What is Encapsulation")){
					questions.add(kc);
				}
			}
			if(index == 4){
				if(kc.getTitleName().equals("What is Inheritance")){
					questions.add(kc);
				}
			}
			if(index == 5){
				if(kc.getTitleName().equals("What is Polymorphism")){
					questions.add(kc);
				}
			}
			if(index == 6){
				if(kc.getTitleName().equals("What is Refactor")){
					questions.add(kc);
				}
			}

		}
		
		for(KnowledgeChecker kc : questions)
		{
			
			
			System.out.println(i+". "+ kc.getQuestion());
			String userAnswer = getAnswer();
			i++;
			
			if(userAnswer.equals(kc.getAnswer())){
				kc.setCorrect(true);
				System.out.println("Correct Answer!");
			}
			else{
				
				System.out.println("Wrong Answer!");
			}
			
			
			

			
			
			
			
		}
		
		}
	
	
	public String getAnswer(){
		
		System.out.print("Type your answer: ");
		String answer = scan.nextLine();
		
		return answer;
	}
	
	
	}
	
	
	
