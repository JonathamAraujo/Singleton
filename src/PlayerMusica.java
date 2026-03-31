public class PlayerMusica {
    public void aumentarVolume(){
        ControleVolume.getInstance().aumentarVolume(12);
    }
    public void diminuirVolume(){
        ControleVolume.getInstance().diminuirVolume(6);
    }
    public void mostrarVolume(){
        System.out.println("Volume: " + ControleVolume.getInstance().getVolume());
    }
}
