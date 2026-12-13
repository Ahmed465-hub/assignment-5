package items;
public class DVD extends LibraryItem {
    private int duration;

    public DVD(int catalogueId, String title, int duration) {
        super(catalogueId, title, "DVD");
        setDuration(duration);
    }

     @Override
    public String getExtraDetail(){
        return "DVD duration: "+duration;

    }
    @Override
    public double calculateLateFee(int daysLate){
        return 1*daysLate;
    }
    
    public void setDuration(int duration) {
        if (duration > 0) {
            this.duration = duration;
        } else {
            System.out.println("duration cant be less than 0");
        }
    }
    public int getDuration() {
        return duration;
    }

}
