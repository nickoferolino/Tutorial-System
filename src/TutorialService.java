public class TutorialService {

	
	// Ask as the brain or the logic 
    private TutorialManager tutorialManager;

    public TutorialService(TutorialManager tutorialManager) {
        this.tutorialManager = tutorialManager;
    }

    public void addTutorial(String title, String intro, String content, String example) {
        Tutorial tutorial = new Tutorial(title, intro, content, example);
        tutorialManager.addTutorial(tutorial);
    }

    public void displayAllTutorials() {
        for (Tutorial t : tutorialManager.getList()) {
            t.showAllInfo();
            System.out.println("-------------------");
        }
    }
}