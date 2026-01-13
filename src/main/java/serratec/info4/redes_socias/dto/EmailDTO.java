package serratec.info4.redes_socias.dto; // Ajuste o pacote conforme seu projeto

public class EmailDTO {
    private String para;
    private String assunto;
    private String mensagem;

    // Getters e Setters
    public String getPara() { return para; }
    public void setPara(String para) { this.para = para; }
    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }
    public String getMensagem() { return mensagem; }
    public void setMensagem(String mensagem) { this.mensagem = mensagem; }
}