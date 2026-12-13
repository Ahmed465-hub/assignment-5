package items;
public class Magazine extends LibraryItem {
private int issueNum;


public Magazine(int catalogueId, String title,int issueNum){
    super(catalogueId, title, "Magazine");
    setIssueNum(issueNum);
}

 @Override
    public String getExtraDetail(){
        return "Issue: "+issueNum;

    }
    @Override
    public double calculateLateFee(int daysLate){
        return 0.25*daysLate;
    }

public void setIssueNum(int issueNum) {
    if(issueNum>0){
    this.issueNum = issueNum;
}else{
    System.out.println("the issue number cant be less then 0");
}
}
public int getIssueNum() {
    return issueNum;
}
}
