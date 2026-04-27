public class TutorialManager extends BaseManager<Tutorial> {

    public void addTutorial(Tutorial tutorial) {
        add(tutorial);

        System.out.println(
            "Loading data from tutorial... ID: " +
            tutorial.getID() + " " +
            tutorial.getTitleName()
        );
    }

    public boolean markAsCompleted(int id) {
        Tutorial tutorial = getByID(id);

        if (tutorial != null) {
            tutorial.setCompleted(true);
            return true;
        }

        return false;
    }
}