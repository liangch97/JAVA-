public class DateTest {
    public static void main(String[] args) {
        String dateString = "2022-10-28";
        
        String[] parts = dateString.split("-");
        
        int year = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);
        
        System.out.println(year + " 年 " + month + " 月 " + day + " 日");
    }
}
