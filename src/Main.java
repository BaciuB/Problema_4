class Main {
    public static void main(String[] args) {
        int [] Tastatur = {4, 23, 60};
        int [] USB = {8, 36};
        int buget = 35;

        Gegenstande g = new Gegenstande();
        System.out.println("Billigste Tastatur: " + g.billigsteTastatur(Tastatur));
        System.out.println("Teuerste Gegenstand: " + g.teuersteGegenstand(Tastatur, USB));


    }
}
