import java.util.ArrayList;
import java.lang.Math;

public class Gestore_date {
    private ArrayList<data> date = null;


    public Gestore_date() {
        date = new ArrayList<data>();
        date.add(new data());
    }

    public Gestore_date(int day, int month, int year) {
        date = new ArrayList<data>();
        date.add(new data(day, month, year));
    }

    public void Add_data(int day, int month, int year){
        date.add(new data(day, month, year));
    }
    public String Get_data(int index){
        return date.get(index).day + "/" + date.get(index).month + "/" + date.get(index).year;
    }
    public String Print_all_data(){
        String msg = "";
        for(data a : date){
            msg += a.day + "/" + a.month + "/" + a.year + "\n";
        }
        return msg;
    }

    public int Date_length(){
        return date.size();
    }

    public void Remove_data(int index){
        date.remove(index);
    }
    public int Distanza_date(int index1, int index2){
        return Math.abs(date.get(index1).ConvertToDay() - date.get(index2).ConvertToDay());
    }
}
