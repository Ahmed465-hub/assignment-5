package items;
public abstract class LibraryItem {
    
    private int catalogueId;
    private String title;
    private String type;
    private int borrowerId=0;
    
    public LibraryItem(int catalogueId, String title, String type) {
        if(catalogueId>0){
        this.catalogueId = catalogueId;
        }else{
            System.out.println("catalogue ID cant be less then zero");
        }
        this.title = title;
        this.type = type;
        
    }
    
    public abstract double calculateLateFee(int daysLate);
    public abstract String getExtraDetail();

    public boolean isAvailable() {
        if (borrowerId == 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean borrowBy(int memberId) {
        if (memberId >0 && isAvailable()) {
            
            borrowerId=memberId;
            return true;
        } else {
            return false;
        }
    }

    public boolean returnBy(int memberId) {
        if (memberId >0 && memberId == borrowerId) {
            borrowerId = 0;
            return true;
        } else {
            return false;
        }
    }

    public String getSummary(){
        return "type:"+type+" ID:"+catalogueId+" title:"+title+getExtraDetail()+" availablitiy:"+isAvailable();
    }

    public int getCatalogueId() {
        return catalogueId;
    }

    public String getTitle() {
        return title;
    }

    public String getType() {
        return type;
    }

    public int getBorrowerId() {
        return borrowerId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setType(String type) {
        this.type = type;
    }
}