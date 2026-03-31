//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ControleVolume teste1= ControleVolume.getInstance();
        ControleVolume teste2= ControleVolume.getInstance();
        System.out.println("Mesma instancia? " + (teste1==teste2));


        BotaoFisicoVolume botao = new BotaoFisicoVolume();
        PlayerMusica player = new PlayerMusica();
        Alarme alarme = new Alarme();

        player.mostrarVolume();

        botao.pressionarMais();
        botao.pressionarMais();

        player.mostrarVolume();

        alarme.tocar();
        player.mostrarVolume();
        alarme.parar();

        ControleVolume.getInstance().mutarVolume();
        player.mostrarVolume();
        ControleVolume.getInstance().setVolume(95);
        botao.pressionarMais();
        botao.pressionarMais();
        player.mostrarVolume();
    }

}