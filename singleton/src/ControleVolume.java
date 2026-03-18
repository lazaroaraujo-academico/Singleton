public class ControleVolume {

    private static final ControleVolume INSTANCE = new ControleVolume();
    private int volume;

    private ControleVolume(){}
    public static ControleVolume getInstance() {
        int volume = 50;
        return INSTANCE;
    }
    public int getVolume(){
        return volume;
    }
    public void aumentar(int passo){
        if ((volume+passo)>100){
            this.volume = 100;
        }
        else {
            volume += passo;
        }
    }
    public void diminuir(int passo){
        if (passo < 0){
            throw new IllegalArgumentException("Passo deve ser > 0");
        }
        volume -= passo;
    }
    public void mutar(){
        volume = 0;
    }
    public void setVolume(int novoVolume){
        if (novoVolume >= 0 && novoVolume <=100){
            this.volume = novoVolume;
        }
        else if (novoVolume > 100) {
            this.volume = 100;
        }
        else {
            this.volume = 0;
        }

    }
}
