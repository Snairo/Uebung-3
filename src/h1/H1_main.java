package h1;
public class H1_main {
    public static void main (String[] args){
        double guthaben=-10;
        double monEingang=1;
        int rating=0;
        boolean warnhinweis=false;
        boolean negativ=false;
        if(guthaben<0){
            warnhinweis=false;
            if(monEingang>=-guthaben){
                rating+=1;
            }else{
                rating-=1;
                if(rating<0){
                    warnhinweis=true;
                }
            }
            negativ=true;
        }else if(guthaben>0){
            warnhinweis=false;
            rating+=3;
            negativ=false;
        }else{
            warnhinweis=false;
            rating+=2;
            negativ=false;
        }
        System.out.println("Guthaben: "+guthaben);
        System.out.println("Eingang pro Monat: "+monEingang);
        System.out.println("Rating: "+rating);
        if(negativ){
            System.out.println("Der Account ist negativ.");
        }
        if(warnhinweis){
            System.out.println("Warnung!");
        }
    }
}
