import java.util.Scanner;

//Responsible for Input and Output only but not directly editing any data
public class UIManager {

    private Scanner scanner = new Scanner(System.in);
    
    private TutorialService tutorialService;
    private KnowledgeCheckerService kCService;
    public UIManager(TutorialService tutorialService, KnowledgeCheckerService kCService) {
        this.tutorialService = tutorialService;
        this.kCService = kCService;
    }
    	
    

    public void start() {
        int choice;

        do {
        	showMainOptions();
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                	
                    tutorialMenu();
               
                    break;
                case 2:
                	knowledgeMenu();
                    break;
                case 3:
                	profileMenu();
                    
                    break;
                case 4:
                	referencesMenu();
                    
                    break;
                case 5:
                	aboutMenu();
                    break;
                case 0:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid input.");
            }

        } while (choice != 0);
    }

    
    // Main Options and extra features
    public void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    public void clearConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    public void showMainOptions() {
        System.out.println("\n--- Menu Options ---");
        System.out.println("1. Tutorials");
        System.out.println("2. Knowledge Checker");
        System.out.println("3. Profile");
        System.out.println("4. References");
        System.out.println("5. About");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }
    
    
    // Tutorial Menu and stuff related to it
    public void tutorialMenu() {
        int choice;

        do {
            showTutorialOptions();
            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice != 0) {
                tutorialService.showTutorial(choice);
                
                pause();
            }

        } while (choice != 0);
    }
    
    

    public void showTutorialOptions(){
    	System.out.println("\n--- Tutorial Options ---");
//      System.out.println("1. View Tutorials");
    	tutorialService.showAllTutorials();
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    	
    	
    }
    
    
    // Knowledge Checker UI
    public void knowledgeMenu(){
    	int choice;

        do {
            showKnowledgeOption();
            choice = scanner.nextInt();

            if (choice == 1) {
                //Do something
            }

        } while (choice != 0);
    	
    }
    public void showKnowledgeOption(){
    	System.out.println("\n--- Knowledge Checker ---");
        System.out.println("1. Test Your Self");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    }
    
    
    // Profile UI
    public void profileMenu(){
    	int choice;

        do {
            showProfileOption();
            choice = scanner.nextInt();

            if (choice == 1) {
            	//Do something
            }

        } while (choice != 0);
    	
    }
    public void showProfileOption(){
    	System.out.println("\n--- Profile Options ---");
        System.out.println("1. About me");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    	
    }
    
    // References UI
    
    public void referencesMenu(){
    	int choice;

        do {
            showReferencesOption();
            choice = scanner.nextInt();

            if (choice == 1) {
            	//Do something
            }

        } while (choice != 0);
    	
    }
    
    public void showReferencesOption(){
    	System.out.println("\n--- References Options ---");
        System.out.println("1. View References");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    }
    
    
    // About UI :P
    public void aboutMenu(){
    	int choice;

        do {
            showAboutOption();
            choice = scanner.nextInt();

            if (choice == 1) {
            	//Do something
            }

        } while (choice != 0);
    	
    }
    
    public void showAboutOption(){
    	System.out.println("\n--- About ---");
        System.out.println("1. View About");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    	
    }
}