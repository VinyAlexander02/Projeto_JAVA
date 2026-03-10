public class ArCondicionado {
    private String marca, modelo;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(){

    }
    public ArCondicionado(String marca, String modelo, int temperatura, boolean ligado){
        this.setMarca(marca);
        this.setModelo(modelo);
        this.setTemperatura(temperatura);
        this.setLigado(ligado);
    }
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    public void setLigado(boolean ligado){
        this.ligado = ligado;
    }
    public void setTemperatura(int t){
        if(t >= 16 && t <= 30){
            this.temperatura = t;
        }else{
            System.out.println("Temperatura fora da faixa");
        }
    }
    public void setMarca(String m){
        if(m.length() >= 3){
            this.marca = m;
        }else{
            System.out.println("Quantidade de caracteres não aceita.");
        }
    }
    private boolean verificarCompressor(){
        double compressor = Math.random() * 10;
        if(compressor > 2){
            return true;
        }else{
            return false;
        }
    }
    public void ativarModoTurbo(){
        boolean compre = verificarCompressor();
        if(compre == true){
         this.setTemperatura(16);
        }else{
            System.out.println("Compressor desligado!");
        }
    }
    public String toString() {
        String status = this.ligado ? "Ligado" : "Desligado";
        return "Ar-Condicionado " + this.marca + " " + this.modelo +
                " | Temperatura: " + this.temperatura + "°C" +
                " | Status: " + status;
    }
}
