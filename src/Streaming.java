public class Streaming {
    public String usuario;
    public String plano;
    public float mensalidade;
    public boolean ativo;
    public String ultimoFilmeAssistido;

    public Streaming(String usuario, String plano){
        this.usuario = usuario;
        this.plano = plano;
        if(plano == "Básico"){
            this.mensalidade = 25.90f;
        } else if (plano == "Premium") {
            this.mensalidade = 45.90f;
        } else if (plano == "Familia") {
            this.mensalidade = 60.90f;
        }
        this.ativo = true;
        this.ultimoFilmeAssistido = " ";
    }
    public void assistirFilme(String nomeFilme){
        if (!this.ativo){
            System.out.println("Pagamento em atraso! Por favor pague a fatura.");
        }
        else{
            this.ultimoFilmeAssistido = nomeFilme;
            System.out.println("Assistindo: " + nomeFilme);
        }

    }
    public void cancelarAssinatura(){
        this.ativo = false;
    }
    public String toString(){
        String statusTexto;
        if (this.ativo) {
            statusTexto = "Ativo";
        } else {
            statusTexto = "Suspenso";
        }

        return "Usuário: " + this.usuario +
                " | Plano: " + this.plano +
                " | Mensalidade: R$" + this.mensalidade +
                " | Status: " + statusTexto +
                " | Último Filme: " + this.ultimoFilmeAssistido;
    }
}
