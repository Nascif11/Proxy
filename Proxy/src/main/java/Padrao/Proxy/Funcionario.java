package Padrao.Proxy;
public class Funcionario {

    private String nome;
    private boolean gerente;

    public Funcionario(String nome, boolean gerente) {
        this.nome = nome;
        this.gerente = gerente;
    }

    public String getNome() {
        return nome;
    }

    public boolean isGerente() {
        return gerente;
    }
}
