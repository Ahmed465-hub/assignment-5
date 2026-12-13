package items;
public class Book extends LibraryItem {

    private String author;

    public Book(int catalogueId, String title, String author) {
        super(catalogueId, title, "book");
        setAuthor(author);
    }

    @Override
    public String getExtraDetail(){
        return " Author: "+author;

    }
    @Override
    public double calculateLateFee(int daysLate){
        if(daysLate==0){
            return 0.0;
        }else{
            return 0.5*daysLate;
        }
    }
    public String getAuthor() {
    return author;
    }

    public void setAuthor(String author) {
        if (!author.isBlank()) {
            this.author = author;
        } else {
            System.out.println("the author field cant be blank");
        }
    }

}
