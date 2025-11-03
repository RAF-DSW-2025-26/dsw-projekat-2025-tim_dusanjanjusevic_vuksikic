package raf.graffito.dsw.core;

public class Project extends GraffNodeComposite{
    private String title;
    private String author;
    private int number;

    public Project(String name, String title, String author) {
        super(name);
        this.title = title;
        this.author = author;
        this.number = this.getChildren().size();
    }

    @Override
    public void addNode(GraffNode node) {
        if(node instanceof Slide || node instanceof Presentation){
            super.getChildren().add(node);
            number++;
        }
        else System.out.println("Projekat moze sadrzati samo slajdove ili prezentacije!");
    }

    @Override
    public void removeNode(GraffNode node) {
        getChildren().remove(node);
    }

    public boolean isValid(){
        for(GraffNode child: this.getChildren()){
            if(child instanceof Presentation || child instanceof Slide)
                return true;
        }
        return false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getNumber() {
        return number;
    }
}
