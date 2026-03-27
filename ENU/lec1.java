package ENU;

enum WeekDay{
    SUNADY,MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY,SATURDAY
}
public class lec1 {
    public static void main(String[] args){
       WeekDay day[] = WeekDay.values();
       for(int i=0;i<day.length;i++){
        System.out.println(day[i].toString().toLowerCase());
       }
    }
}
