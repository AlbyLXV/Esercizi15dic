package dic15;

public class RegistrazioneTV {

   
    private final int CANALE_MIN = 1;
    private final int CANALE_MAX = 999;
    private final int ANNO_MAX = 2027;
    private final int ANNO_MIN = 2026;
    private final int DURATA_MIN = 1;
    private final int DURATA_MAX = 480; 

    
    private int canale;
    private int anno;
    private int mese;
    private int giorno;
    private int ora;
    private int minuto;
    private int durata;

    

   
    public int getCanale() {
        return canale;
    }

    public boolean setCanale(int canale) {
        if (canale >= CANALE_MIN && canale <= CANALE_MAX) {
            this.canale = canale;
            return true;
        } else {
            System.out.println("Errore: il canale deve essere compreso tra " + CANALE_MIN + " e " + CANALE_MAX + ".");
            return false;
        }
    }

   
    public int getAnno() {
        return anno;
    }

    public boolean setAnno(int anno) {
    	if (anno >= ANNO_MIN && anno <= ANNO_MAX) {
            this.anno = anno;
            return true;
        } else {
            System.out.println("Errore: l'anno deve essere compreso tra " + ANNO_MIN + " e " + ANNO_MAX + ".");
            return false;
        }
    }

   
    public int getMese() {
        return mese;
    }

    public boolean setMese(int mese) {
        if (mese >= 1 && mese <= 12) {
            this.mese = mese;
            return true;
        } else {
            System.out.println("Errore: il mese deve essere compreso tra 1 e 12.");
            return false;
        }
    }

    
    public int getGiorno() {
        return giorno;
    }

    public boolean setGiorno(int giorno) {
        int giorniMax;

        switch (this.mese) {
            case 4, 6, 9, 11:
                giorniMax = 30;
                break;
            case 2:
                
                if ((this.anno % 4 == 0 && this.anno % 100 != 0) || (this.anno % 400 == 0)) {
                    giorniMax = 29;
                } else {
                    giorniMax = 28;
                }
                break;
            default:
                giorniMax = 31;
                break;
        }

        if (giorno >= 1 && giorno <= giorniMax) {
            this.giorno = giorno;
            return true;
        } else {
            System.out.println("Errore: per il mese " + this.mese + " dell'anno " + this.anno
                    + " il giorno deve essere compreso tra 1 e " + giorniMax + ".");
            return false;
        }
    }

    
    public int getOra() {
        return ora;
    }

    public boolean setOra(int ora) {
        if (ora >= 0 && ora <= 23) {
            this.ora = ora;
            return true;
        } else {
            System.out.println("Errore: l'ora deve essere compresa tra 0 e 23.");
            return false;
        }
    }

    
    public int getMinuto() {
        return minuto;
    }

    public boolean setMinuto(int minuto) {
        if (minuto >= 0 && minuto <= 59) {
            this.minuto = minuto;
            return true;
        } else {
            System.out.println("Errore: il minuto deve essere compreso tra 0 e 59.");
            return false;
        }
    }

    
    public int getDurata() {
        return durata;
    }

    public boolean setDurata(int durata) {
        if (durata >= DURATA_MIN && durata <= DURATA_MAX) {
            this.durata = durata;
            return true;
        } else {
            System.out.println("Errore: la durata deve essere compresa tra " + DURATA_MIN + " e " + DURATA_MAX + " minuti.");
            return false;
        }
    }

    
    public void mostraRiepilogo() {
        System.out.println("\n--- REGISTRAZIONE PIANIFICATA ---");
        System.out.println("Canale: " + getCanale());
        System.out.println("Data inizio: " + getGiorno() + "/" + getMese() + "/" + getAnno());
        System.out.println("Ora inizio: " + getOra() + ":" + (getMinuto() < 10 ? "0" + getMinuto() : getMinuto()));
        System.out.println("Durata: " + getDurata() + " minuti");
    }
}