public class Alarme {
    public void tocar(){
        ControleVolume.getInstance().setVolume(80);
        System.out.printf("Alarme tocando no ", ControleVolume.getInstance().getVolume());
    }
    public void parar(){
        System.out.println("Alarme parado");
    }
}
