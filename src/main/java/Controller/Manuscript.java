package Controller;

public class Manuscript {

    private int id;
    private String title;
    private String author;
    private String year;
    private String category;
    private String concept;
    private String location;
    private String description;

    public Manuscript(int id, String title, String author, String year,
                      String category, String concept,
                      String location, String description) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.category = category;
        this.concept = concept;
        this.location = location;
        this.description = description;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getYear() { return year; }
    public String getCategory() { return category; }
    public String getConcept() { return concept; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
}