package h3;
public class H3_main {
    public static void main(String[] args) {
        int max=10;
        int fix=8;
        int wartende=2;
        boolean istVoll=false;
        if(wartende>0){
            int frei=max-fix;
            if(frei>0){
                if(wartende>frei){
                    wartende-=frei;
                    fix=max;
                    istVoll=true;
                }else if(wartende<frei){
                    fix+=wartende;
                    wartende=0;
                    istVoll=false;
                }else{
                    wartende = 0;
                    fix=max;
                    istVoll=true;
                }
            }else{
                istVoll=true;
            }
        }else if(max==fix){
            istVoll=true;
        }else{
            istVoll=false;
        }
        System.out.println("Maximale Plätze: "+max);
        System.out.println("Vergebene Plätze: "+fix);
        System.out.println("Personen auf der Warteliste: "+wartende);
        if(istVoll){
            System.out.println("Die Veranstaltung ist voll.");
        }else{
            System.out.println("Die Veranstaltung ist nicht voll.");
        }
    }
}
