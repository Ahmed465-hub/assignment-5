package member;

public class Teacher extends Member {

    private String department;

    public Teacher(int memberId, String name,String department) {
        super(memberId, name, "teacher",5);
        setDepartment(department);
    }

     @Override
   public String getExtraDetails(){
    return " Department :"+department;
   }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if(!department.isBlank()){
        this.department = department;
    }}
}

