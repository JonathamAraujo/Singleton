public class ControleVolume {
    private static final ControleVolume INSTANCE = new ControleVolume();
    private ControleVolume(){}
    public static ControleVolume getInstance(){
        return INSTANCE;
    }
    private int volume= 50;
    public int getVolume() {
        return volume;
    }
    public void aumentarVolume(int passo){
        if (this.volume + passo > 100){
            this.volume = 100;
            return;
        }
        setVolume(this.volume + passo);
    }

    public void diminuirVolume(int passo){
        if (this.volume-passo<0){
            this.volume=passo;
            return;
        }
        setVolume(this.volume - passo);

    }

    public void mutarVolume(){
        System.out.println("Mutando Volume");
        this.volume = 0;
    }
    public void setVolume(int novoVolume){
        this.volume= novoVolume;
        }
    }


