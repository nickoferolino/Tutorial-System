import java.util.Scanner;

//Responsible for Input and Output only but not directly editing any data
public class UIManager {

    private Scanner scanner = new Scanner(System.in);
    
    private TutorialService tutorialService;
    private KnowledgeCheckerService kCService;
    private ProfileService profileService;
    private ReferenceService refService;
    private AboutService aboutService;
    public UIManager(TutorialService tutorialService, KnowledgeCheckerService kCService, ProfileService profileService, ReferenceService refService, AboutService aboutService) {
        this.tutorialService = tutorialService;
        this.kCService = kCService;
        this.profileService = profileService;
        this.refService = refService;
        this.aboutService = aboutService;
    }
    	
    

    public void start() {
        int choice;

        do {
        	showMainOptions();
            choice = getIntInput(0,5);
            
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
    // Input checker, make sure user only inputs number
    public int getIntInput(int min, int max) {
        int input;

        while (true) {
            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }

            input = scanner.nextInt();

            if (input >= min && input <= max) {
                return input;
            } else {
                System.out.print("Please enter a number between " + min + " and " + max + ": ");
            }
        }
    }
    
    public void clearConsole() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
    public void showMainOptions() {
//    	System.out.println("Welcome " + profileService.showUser(0));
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
            choice = getIntInput(0,6);
            //choice only between 1-6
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
            choice = getIntInput(0,6);

            if (choice != 0) {
            	if(choice == 1){
            		System.out.println("---Object Oriented Programming---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            		
            	}
            	if(choice ==2){
            		System.out.println("---Abstraction---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            	}
            	if(choice ==3){
            		System.out.println("---Encapsulation---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            	}
            	if(choice ==4){
            		System.out.println("---Inheritance---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            	}
            	if(choice ==5){
            		System.out.println("---Polymorphism---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            	}
            	if(choice ==6){
            		System.out.println("---Refactor---");
            		System.out.println("Reminder: Java is Key Sensitive, Watchout your caps. \n");
            		kCService.showAllKnowledgeChecker(choice);
            	}
            	
            }

        } while (choice != 0);
    	
    }
    public void showKnowledgeOption(){
    	System.out.println("\n--- Knowledge Checker ---");
    	System.out.println("1. Object Oriented Programming");
    	System.out.println("2. Abstraction");
    	System.out.println("3. Encapsulation");
    	System.out.println("4. Inheritance");
    	System.out.println("5. Polymorphism");
    	System.out.println("6. Refactor");
        System.out.println("0. Back to Main Menu");
        System.out.print("Select an option: ");
    }
    
    
    // Profile UI
    public void profileMenu(){
    	int choice;

        do {
            showProfileOption();
            choice = getIntInput(0,1);

            if (choice == 1) {
            	profileService.showUserDetails(0);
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
            choice = getIntInput(0,1);

            if (choice == 1) {
            	refService.showAllReference();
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
            choice = getIntInput(0,1);

            if (choice == 1) {
            	aboutService.showAllAbout();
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