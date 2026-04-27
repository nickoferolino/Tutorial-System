public class TutorialService {

	
	// Act as the brain or the logic 
    private TutorialManager tutorialManager;

    public TutorialService(TutorialManager tutorialManager) {
        this.tutorialManager = tutorialManager;
    }

    public void addTutorial(String title, String intro, String content, String example) {
        Tutorial tutorial = new Tutorial(title, intro, content, example);
        tutorialManager.addTutorial(tutorial);
    }

    public void showAllTutorials(){
        for (Tutorial t : tutorialManager.getList()) {
            String status = t.isCompleted() ? "[DONE]" : "[ ]";
            System.out.println(t.getId() + ". " + t.getTitleName() + " " + status);
        }
    }
    
    public void showTutorial(int index)
    {
    	tutorialManager.getByID(index).showAllInfo();
    	tutorialManager.markAsCompleted(index);
//    	System.out.print(tutorialManager.getById(index).isCompleted());
    }
}