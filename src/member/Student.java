package member;

public class Student extends Member {

   private int grade;
   

   public Student(int memberId,String name,int grade){
    super(memberId, name, "Student",3);
    setGrade(grade);
   }

   @Override
   public String getExtraDetails(){
    return " Grade :"+grade;
   }
   
    


   public void setGrade(int grade) {
    if(grade>0&&grade<=12){
    this.grade = grade;}
   }
}
