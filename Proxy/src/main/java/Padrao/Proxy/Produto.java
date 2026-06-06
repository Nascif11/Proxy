package Padrao.Proxy;


import java.util.Arrays;
import java.util.List;

public class Produto implements IProduto {

    private Integer codigo;
    private String nome;
    private String categoria;
    private Double precoVenda;
    private Double custoCompra;

    public Produto(Integer codigo) {

        this.codigo = codigo;

        Produto objeto = BD.getProduto(codigo);

        this.nome = objeto.nome;
        this.categoria = objeto.categoria;
        this.precoVenda = objeto.precoVenda;
        this.custoCompra = objeto.custoCompra;
    }

    public Produto(Integer codigo,
                   String nome,
                   String categoria,
                   Double precoVenda,
                   Double custoCompra) {

        this.codigo = codigo;
        this.nome = nome;
        this.categoria = categoria;
        this.precoVenda = precoVenda;
        this.custoCompra = custoCompra;
    }

    public Integer getCodigo() {
        return codigo;
    }

    @Override
    public List<String> obterDadosProduto() {
        return Arrays.asList(nome, categoria);
    }

    @Override
    public List<Double> obterCustos(Funcionario funcionario) {
        return Arrays.asList(precoVenda, custoCompra);
    }
}