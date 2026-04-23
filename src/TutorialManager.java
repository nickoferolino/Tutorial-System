import java.util.ArrayList;
import java.util.List;

// Data only
public class TutorialManager {

    private List<Tutorial> tutorialList = new ArrayList<>();
    


    public void addTutorial(Tutorial tutorial) {
        tutorialList.add(tutorial);
        System.out.println("Loading data from tutorial... " + "ID: "+ tutorial.getId() + " " + tutorial.getTitleName());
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
    
    public boolean markAsCompleted(int id){
    	Tutorial tutorial = getById(id);
    	
        if (tutorial != null) {
        	tutorial.setCompleted(true);
            return true;
        }
        
        return false;
            
    }
    
    public Tutorial getById(int id) {
        for (Tutorial t : tutorialList) {
            if (t.getId() == id) {
            	
                return t;
            }
        }
        return null;
    }




}
