package dic15;

public class Rettangolo {

    public int base;
    public int altezza;

    public Rettangolo() {
    }

    public Rettangolo(int base, int altezza) {
        this.base = base;
        this.altezza = altezza;
    }

    public void impostaDimensioni(int base, int altezza) {
        this.base = base;
        this.altezza = altezza;
    }

    public int calcolaArea() {
        return base * altezza;
    }

    public void stampaArea() {
        System.out.println("L'area del rettangolo (" + base + " x " + altezza + ") e': " + calcolaArea());
    }

    public void disegna() {
        for (int contaRighe = 0; contaRighe < altezza; contaRighe++) {
            for (int contaColonne = 0; contaColonne < base; contaColonne++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}