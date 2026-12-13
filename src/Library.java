import items.*;
import member.*;

public class Library {

    private int itemCount = 0;
    private int memberCount = 0;

    private Member[] members = new Member[10];
    private LibraryItem[] items = new LibraryItem[10];

    public boolean registerMember(Member member) {

        if (memberCount >= members.length) {
            System.out.println("Members array is full");
            return false;
        }

        for (int i = 0; i < memberCount; i++) {

            if (members[i].getMemberId() == member.getMemberId()) {
                System.out.println("Member with this ID already exists");
                return false;
            }
        }

        members[memberCount] = member;
        memberCount++;

        return true;
    }

    public boolean addItem(LibraryItem item) {


        if (itemCount >= items.length) {
            System.out.println("Library items array is full");
            return false;
        }

        for (int i = 0; i < itemCount; i++) {

            if (items[i].getCatalogueId() == item.getCatalogueId()) {
                System.out.println("Item with this catalogue ID already exists");
                return false;
            }
        }

        items[itemCount] = item;
        itemCount++;

        return true;
    }

    public LibraryItem findItem(int catalogueId) {
        
        for (int i = 0; i < itemCount; i++) {
            if (items[i].getCatalogueId() == catalogueId) {
                return items[i];
            }
        }

        return null;
    }

    public Member findMember(int memberId) {
        
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getMemberId() == memberId) {
                return members[i];
            }
        }

        return null;
    }
    public boolean borrowItem( int memberId, int catalogueId) {
        LibraryItem item = findItem(catalogueId);
        Member member = findMember(memberId);

        if (item == null) {
            System.out.println("Item not found");
            return false;
        }

        if (member == null) {
            System.out.println("Member not found");
            return false;
        }

        if (!item.isAvailable()) {
            System.out.println("Item is not available for borrowing");
            return false;
        }
        if(!member.canBorrow()){
            System.out.println("Member can not borrow at time.");
            return false;
        }

        member.addBorrow();
        return item.borrowBy(memberId);
    }
    public double returnItem(int catalogueId, int memberId,int daysLate){

        LibraryItem item=findItem(catalogueId);
        Member member=findMember(memberId);

        
        if (item == null) {
            System.out.println("Item not found");
             return -1.0;
        }

        else if (member == null) {
            System.out.println("Member not found");
           return -1.0;
        }

        else if (daysLate<0){
            System.out.println("days late can not be less then zero");
            return -1.0;
        }
        else if (!item.returnBy(memberId)) {
            System.out.println("Item is not borrowed by this member");
            return -1.0;
        }
        
        if(daysLate==0){
            member.removeBorrow();
            return 0.0;
        }else{
                member.removeBorrow();
            return item.calculateLateFee(daysLate);
        }

        
    
    
    
}


public void displayItems() {
    if (itemCount == 0) {
        System.out.println("No items in the library.");
        return;
    }
    for (int i = 0; i < itemCount; i++) {
        System.out.println(items[i].getSummary());
    }
}
public void displayMembers() {
    if (memberCount == 0) {
        System.out.println("No members in the library.");
        return;
    }
    for (int i = 0; i < memberCount; i++) {
        System.out.println(members[i].getSummary());
    }
}


}
