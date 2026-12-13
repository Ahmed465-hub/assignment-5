package member;

public class Member {
    private int memberId;
    private String name;
    private String role;
    private int borrowLimit;
    private int borrCount=0;

    public Member(int memberId,String name,String role,int borrowLimit){
        if(memberId>0){this.memberId = memberId;} 
        if(!name.isBlank()){this.name = name;} 
        setRole(role);
        setBorrowLimit(borrowLimit);
    }

    public boolean canBorrow(){
        if(borrCount<borrowLimit){
            return true;
        }else{
            return false;
        }
    }

    public void addBorrow(){
        if(canBorrow()){
            borrCount++;
        }else{
            System.out.println("sorry u cant borrow");
        }
    }
    public void removeBorrow(){
        if(borrCount>0){
            borrCount--;
        }else{
        System.out.println("you are not borrow any thing.");
    }}

    public String getExtraDetails(){
        return " ";
    };
    public String getSummary(){
        return "memberID: "+memberId+" Role: "+role+" Name: "+name +getExtraDetails()+" Borrow count="+ borrCount+"/"+borrowLimit;
    }

   
    public void setRole(String role) {
        this.role = role;
    }
    public void setBorrowLimit(int borrowLimit) {
        this.borrowLimit = borrowLimit;
    }
    public int getBorrCount() {
        return borrCount;
    }
    
    public int getMemberId() {
        return memberId;
    }
}
