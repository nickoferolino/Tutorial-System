public class Tutorial implements Identifiable {

	
	
    private static int idCounter = 0; // Static counter to generate unique IDs
    private int id;
    private String titleName;
    private String intro;
    private String content;
    private String example;
    private boolean isCompleted;


    
	public Tutorial(String titleName, String intro, String content, String example) {
        this.id = ++idCounter; // Assign a unique ID
        this.titleName = titleName;
        this.intro = intro;
        this.content = content;
        this.example = example;
        this.isCompleted = false;
        
    }
	
    public boolean isCompleted() {
		return isCompleted;
	}

	public void setCompleted(boolean isCompleted) {
		this.isCompleted = isCompleted;
	}


    public int getId() {
        return id;
    }

    public String getIntro() {
        return intro;
    }

    public void setIntro(String intro) {
        this.intro = intro;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getExample() {
        return example;
    }

    public void setExample(String example) {
        this.example = example;
    }

    public String getTitleName() {
        return titleName;
    }

    public void setTitleName(String titleName) {
        this.titleName = titleName;
    }
    
    public void showAllInfo(){
    	System.out.println("ID: " + this.id);
    	System.out.println("Title: " + getTitleName());
    	System.out.println("Introduction: " + getIntro());
    	System.out.println("Contents: " + getContent());
    	System.out.println(getExample());
//    	System.out.println("Status: " + (isCompleted ? "COMPLETED" : "NOT COMPLETED"));
    }

	@Override
	public int getID() {
		// TODO Auto-generated method stub
		return this.id;
	}

}
