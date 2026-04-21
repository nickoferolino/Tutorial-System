
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//
        TutorialManager tutorialManager = new TutorialManager();
        TutorialService tutorialService = new TutorialService(tutorialManager);
        UIManager uiManager = new UIManager(tutorialService);
		
		
		tutorialService.addTutorial("What is OOP" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		tutorialService.addTutorial("What is Abstraction" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		tutorialService.addTutorial("What is Encapsulation" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		tutorialService.addTutorial("What is Inheratance" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		tutorialService.addTutorial("What is Polymorphysm" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		tutorialService.addTutorial("What is Refractor" , "Object Oriented Programming", "Lorem Ipsum", "Example: Lorem Ipsum");
		
		
		
		

		
		uiManager.start();
	}

}
