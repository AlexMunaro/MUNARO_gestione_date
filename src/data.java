public class data {
    public int day;
    public int month;
    public int year;
    private int[] durate = new int[]{31,28,31,30,31,30,31,31,30,31,30,31};
    public data() {
        this.day = 1;
        this.month = 1;
        this.year = 2000;
    }
    public data(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
    public int ConvertToDay(){
        int total = day;
        for(int i = 0; i < month; i++){
            total += durate[i];
        }
        total += year*365;
        return total;
    }

}
