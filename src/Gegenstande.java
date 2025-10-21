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

    public int teuresteUSB(int [] USB , int budget) {
        int teuerste = -1;
        for (int preis : USB) {
            if (preis <= budget && preis > teuerste) {
                teuerste = preis;
            }
        }
        return teuerste;
    }

    public int maxGeldAusgeben(int [] t, int [] USB , int budget) {
        int maxAusgeben = -1;
        for (int tastaturPreis : t) {
            for (int usbPreis : USB) {
                int gesamtPreis = tastaturPreis + usbPreis;
                if (gesamtPreis <= budget && gesamtPreis > maxAusgeben) {
                    maxAusgeben = gesamtPreis;
                }
            }
        }
        return maxAusgeben;
    }

}
