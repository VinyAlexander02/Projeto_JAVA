public class Drone {
    private String codigo;
    private float altura;
    private int bateria;
    private boolean emVoo;

    public Drone() {

    }

    ;

    public Drone(String codigo, float altura, int bateria, boolean emVoo) {
        this.codigo = codigo;
        this.setAltura(altura);
        this.setBateria(bateria);
        this.emVoo = emVoo;
    }

    public void setAltura(float a) {
        if (a < 0 || a > 120) {
            System.out.println("O drone não pode voar nessa altura");
        } else {
            this.altura = a;
        }
    }

    public void setBateria(int b) {
        if (b >= 0 && b <= 100) {
            this.bateria = b;
        } else {
            System.out.println("ALERT! Verifique a bateria");
        }
    }

    private boolean testarMotores() {
        System.out.println("Testanto hélices...");
        System.out.println("Calibrando GPS...");
        double motor = Math.random() * 10;
        if (motor < 8) {
            return true;
        }
        else{
            return false;
        }
    }
    public void decolar(){
        if(this.bateria > 20){
            boolean motor = testarMotores();
            if(motor == true){
                this.emVoo = true;
                this.altura = 2;
                System.out.println("Drone decolado com sucesso!");
            }else {
                System.out.println("Falha na decolagem.");
            }
        }else{
            System.out.println("Bateria insuficiente para decolar (" + this.bateria + "%).");
        }
    }
    public void subir(float x){
        float novaALtura = this.altura + x;
        this.setAltura(novaALtura);
        System.out.println("Subindo... Altura atual: " + this.altura + "m");
    }
    public void descer(float x) {
        float novaAltura = this.altura - x;
        this.setAltura(novaAltura);
        System.out.println("Descendo... Altura atual: " + this.altura + "m");
    }
}




