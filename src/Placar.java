public class Placar {
    public String nomeTimeCasa;
    public String nomeTimeVisitante;
    public int pontosCasa;
    public int pontosVisitante;
    public int periodoQuarto;

    public Placar(String nomeTimeCasa, String nomeTimeVisitante){
        this.nomeTimeCasa = nomeTimeCasa;
        this.nomeTimeVisitante = nomeTimeVisitante;
        this.pontosCasa = 0;
        this.pontosVisitante = 0;
        this.periodoQuarto = 1;
    }
    public void registrarPonto(String time, int tipo){
       if (tipo >= 1 && tipo <= 3){
           if(time == "casa"){
               this.pontosCasa += tipo;
           } else if (time == "visitante") {
               this.pontosVisitante += tipo;
           }else{
               System.out.println("Time inválido!");
           }
       }else {
           System.out.println("Pontuação inválida! (Apenas 1, 2 ou 3)");
       }
    }
    public void proximmoQuarto(){
        if(this.periodoQuarto > 1 && this.periodoQuarto < 4){
            this.periodoQuarto += 1;
        }else{
            System.out.println("O jogo terminou!");
        }
    }
    public String toString(){
        return this.nomeTimeCasa + " [" + this.pontosCasa + "] x ["
                + this.pontosVisitante + "] " + this.nomeTimeVisitante
                + " - Período: " + this.periodoQuarto;
    }
}

