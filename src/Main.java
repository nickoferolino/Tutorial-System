public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//
		TutorialManager tutorialManager = new TutorialManager();
		TutorialService tutorialService = new TutorialService(tutorialManager);
		
		KnowledgeCheckerManager kCManager = new KnowledgeCheckerManager();
		KnowledgeCheckerService kCService = new KnowledgeCheckerService(kCManager);
		
		ProfileManager profileManager = new ProfileManager();
		ProfileService profileService= new ProfileService(profileManager);
		
		ReferenceManager refManager = new ReferenceManager();
		ReferenceService refService = new ReferenceService(refManager);

		AboutManager aboutManager = new AboutManager();
		AboutService aboutService = new AboutService(aboutManager);
		
		
		UIManager uiManager = new UIManager(tutorialService, kCService, profileService, refService, aboutService);
		
		
		
		profileService.createUser("Nicko", "Junior Programmer");
		
		// Tutorial Initializationism :D
		// 
		tutorialService
				.addTutorial(
						"What is OOP",
						"Object-Oriented Programming (OOP) is a way of structuring programs using classes and objects.",
						"OOP organizes code into reusable objects. Each object represents something and contains data (fields) and behavior (methods). The four main principles are Encapsulation, Abstraction, Inheritance, and Polymorphism.",
						"Example:\n\nclass Car {\n    String color;\n\n    void drive() {\n        System.out.println(\"Car is driving\");\n    }\n}\n\nCar myCar = new Car();\nmyCar.drive();");

		tutorialService
				.addTutorial(
						"What is Abstraction",
						"Abstraction hides complex implementation and shows only essential features.",
						"It is achieved using abstract classes or interfaces. You define what should happen, not how it happens.",
						"Example:\n\nabstract class Animal {\n    abstract void makeSound();\n}\n\nclass Dog extends Animal {\n    void makeSound() {\n        System.out.println(\"Bark\");\n    }\n}");

		tutorialService
				.addTutorial(
						"What is Encapsulation",
						"Encapsulation protects data by making fields private and using getters/setters.",
						"It ensures controlled access to data and prevents direct modification.",
						"Example:\n\nclass Person {\n    private String name;\n\n    public void setName(String name) {\n        this.name = name;\n    }\n\n    public String getName() {\n        return name;\n    }\n}");

		tutorialService
				.addTutorial(
						"What is Inheritance",
						"Inheritance allows one class to inherit properties and methods from another class.",
						"It promotes code reuse and hierarchy.",
						"Example:\n\nclass Animal {\n    void eat() {\n        System.out.println(\"Eating...\");\n    }\n}\n\nclass Dog extends Animal {\n    void bark() {\n        System.out.println(\"Barking...\");\n    }\n}");

		tutorialService
				.addTutorial(
						"What is Polymorphism",
						"Polymorphism allows the same method to behave differently depending on the object.",
						"It is commonly achieved through method overriding.",
						"Example:\n\nclass Animal {\n    void sound() {\n        System.out.println(\"Animal sound\");\n    }\n}\n\nclass Dog extends Animal {\n    void sound() {\n        System.out.println(\"Bark\");\n    }\n}");

		tutorialService
				.addTutorial(
						"What is Refactor",
						"Refactoring improves code structure without changing behavior.",
						"It makes code cleaner, easier to read, and maintainable.",
						"Example (Before):\n\nvoid printName() {\n    System.out.println(\"John\");\n}\n\nExample (After):\n\nvoid printName(String name) {\n    System.out.println(name);\n}");

		// Create Knowledge Checker objects/ Q and A
		// OOP Topic
		kCService.addKnowledgeChecker(
				"What is OOP",
				"What keyword is used to create an object?\n\nCar car = new _____();\n",
				"Car");

		kCService.addKnowledgeChecker("What is OOP",
				"What keyword is used to define a class?\n\n_____ Car { \n public void drive(){\n System.out.print(\"Car is Driving\" }\n",
				"class");

		kCService.addKnowledgeChecker(
				"What is OOP",
				"Fill the missing method call:\n\nCar c = new Car();\nc._____();\n",
				"drive");

		// Abstraction
		kCService.addKnowledgeChecker("What is Abstraction",
				"Complete the keyword:\n\n_____ class Animal { }", "abstract");

		kCService.addKnowledgeChecker("What is Abstraction",
				"Fill missing method:\n\nabstract void _____();", "makeSound");

		kCService.addKnowledgeChecker("What is Abstraction",
				"What keyword is used to inherit?\n\nclass Dog _____ Animal",
				"extends");

		kCService.addKnowledgeChecker("What is Encapsulation",
				"Fill the access modifier:\n\n_____ String name;", "private");

		kCService.addKnowledgeChecker(
				"What is Encapsulation",
				"Fill method name:\n\npublic void _____(String name) { this.name = name; }",
				"setName");

		kCService.addKnowledgeChecker("What is Encapsulation",
				"Fill getter:\n\npublic String _____() { return name; }",
				"getName");

		kCService.addKnowledgeChecker("What is Inheritance",
				"Fill keyword:\n\nclass Dog _____ Animal", "extends");

		kCService.addKnowledgeChecker("What is Inheritance",
				"What is the parent class called?", "superclass");

		kCService.addKnowledgeChecker("What is Inheritance",
				"What is the child class called?", "subclass");

		kCService.addKnowledgeChecker("What is Polymorphism",
				"Fill method override:\n\n@Override\nvoid _____() { }", "sound");

		kCService.addKnowledgeChecker("What is Polymorphism",
				"What allows same method different behavior?", "polymorphism");

		kCService.addKnowledgeChecker("What is Polymorphism",
				"What keyword indicates override?", "@Override");

		kCService.addKnowledgeChecker("What is Refactor",
				"What should NOT change during refactoring?", "behavior");

		kCService.addKnowledgeChecker("What is Refactor",
				"Fill improved method:\n\nvoid printName(_____ name)", "String");

		kCService.addKnowledgeChecker("What is Refactor",
				"What is one goal of refactoring?", "clean code");
		
		
		refService.addReference("W3School","Learn Java", "w3school.com");
		refService.addReference("Youtube","What is OOP", "Youtube.com");
		refService.addReference("ChatGPT", "Prompt: What is OOP", "openai.com");
		
		
		aboutService.addAbout("This is console program was made to teach user basic fundamentals about Object Oriented Programming");
		aboutService.addAbout("For my Final Project");
		

		uiManager.start();

	}

}
