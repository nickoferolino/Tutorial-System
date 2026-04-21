import java.util.ArrayList;
import java.util.List;

// Data only
public class TutorialManager {

    private List<Tutorial> tutorialList = new ArrayList<>();
    


    public void addTutorial(Tutorial tutorial) {
        tutorialList.add(tutorial);
    }

    public void removeTutorial(int id) {
       for (int i = 0; i > tutorialList.size(); i ++)
       {
    	   if(tutorialList.get(i).getId() == id)
    	   {
    		   tutorialList.remove(i);
    	   }
       }
    }
    public List<Tutorial> getList(){
    	return tutorialList;
    }




}
