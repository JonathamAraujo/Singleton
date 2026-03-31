public class BotaoFisicoVolume {
    public void pressionarMais(){
        ControleVolume.getInstance().aumentarVolume(5);
    }
    public void pressionarMenos(){
        ControleVolume.getInstance().diminuirVolume(5);
    }
}
