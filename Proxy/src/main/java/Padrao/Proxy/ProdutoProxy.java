package Padrao.Proxy;

import java.util.List;

public class ProdutoProxy implements IProduto {

    private Produto produto;

    private Integer codigo;

    public ProdutoProxy(Integer codigo) {
        this.codigo = codigo;
    }

    @Override
    public List<String> obterDadosProduto() {

        if (this.produto == null) {
            this.produto = new Produto(this.codigo);
        }

        return this.produto.obterDadosProduto();
    }

    @Override
    public List<Double> obterCustos(Funcionario funcionario) {

        if (!funcionario.isGerente()) {
            throw new IllegalArgumentException(
                    "Funcionário não autorizado"
            );
        }

        if (this.produto == null) {
            this.produto = new Produto(this.codigo);
        }

        return this.produto.obterCustos(funcionario);
    }
}
