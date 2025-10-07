import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        Gestore_date g = null;
        int scelta, d = 0,m = 0,y = 0,v=0, v2=0;
        int[] durate = new int[]{31,28,31,30,31,30,31,31,30,31,30,31};
        Scanner sc = new Scanner(System.in);
        do{
            System.out.println("\nInserire una opzione di gestione delle date:\n1-Aggiungi data\n2-Rimuovi data\n3-Calcola la distanza in giorni tra 2 date\n4-Stampa data\n5-Stampa tutte le date");
            do{
                scelta = sc.nextInt();
                sc.nextLine();
            }while (scelta<0||scelta>5);
            switch(scelta){
                case 1:
                    try{
                        do{
                            System.out.println("Inserire l'anno");
                            y=sc.nextInt();
                            sc.nextLine();
                        }while(y<0);
                    }catch(Exception e){
                        System.out.println("Valore non valido");
                    }
                    try{
                        do{
                            System.out.println("Inserire il mese");
                            m=sc.nextInt();
                            sc.nextLine();
                        }while(m<1||m>12);
                    }catch(Exception e){
                        System.out.println("Valore non valido");
                    }

                    try{
                        do{
                            System.out.println("Inserire il giorno");
                            d=sc.nextInt();
                            sc.nextLine();
                        }while(d<1||d>durate[m]);
                    }catch(Exception e){
                        System.out.println("Valore non valido");
                    }

                    if(g==null)
                        g = new Gestore_date(d,m,y);
                    else
                        g.Add_data(d,m,y);
                    break;
                    case 2:
                        if(g==null)
                            System.out.println("Nessuna data ancora inserita");
                        else{
                            try{
                                do{
                                    System.out.println("Inserire indice");
                                    v=sc.nextInt();
                                    sc.nextLine();
                                }while(v<1||v>g.Date_length());
                            }catch(Exception e){
                                System.out.println("Valore non valido");
                            }
                            g.Remove_data(d-1);
                        }

                        break;
                        case 3:
                            if(g==null||g.Date_length()<2)
                                System.out.println("Numero di date inserite non sufficente");
                            else{
                                try{
                                    do{
                                        System.out.println("Inserire indice della prima data");
                                        v=sc.nextInt();
                                        sc.nextLine();
                                    }while(v<1||v>g.Date_length());
                                }catch(Exception e){
                                    System.out.println("Valore non valido");
                                }
                                try{
                                    do{
                                        System.out.println("Inserire indice della seconda data");
                                        v2=sc.nextInt();
                                        sc.nextLine();
                                    }while(v2<1||v2>g.Date_length());
                                }catch(Exception e){
                                    System.out.println("Valore non valido");
                                }
                                System.out.println("Le seguenti date hanno "+g.Distanza_date(v-1,v2-1)+" giorni di differenza");
                            }
                            break;
                            case 4:
                                if(g==null)
                                    System.out.println("Nessuna data ancora inserita");
                                else{
                                    try{
                                        do{
                                            System.out.println("Inserire indice");
                                            v=sc.nextInt();
                                            sc.nextLine();
                                        }while(v<0||v>g.Date_length());
                                    }catch(Exception e){
                                        System.out.println("Valore non valido");
                                    }
                                    System.out.println(g.Get_data(v-1));
                                }
                                break;
                                case 5:
                                    if(g==null)
                                        System.out.println("Nessuna data ancora inserita");
                                    else
                                        System.out.println(g.Print_all_data());
                                    break;
            }
        }while(true);
    }
}