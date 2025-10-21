public class Gegenstande {
    public int billigsteTastatur(int [] t) {
        int billigste = t[0];
        for (int preis : t) {
            if (preis < billigste) {
                billigste = preis;
            }
        }
        return billigste;
    }

    public int teuersteGegenstand(int [] t, int [] USB) {
        int teuerste = t[0];
        for (int preis : t) {
            if (preis > teuerste) {
                teuerste = preis;
            }
        }
        for (int preis : USB) {
            if (preis > teuerste) {
                teuerste = preis;
            }
        }
        return teuerste;
    }

}
