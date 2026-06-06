package Padrao.Proxy;

import java.util.List;

public interface IProduto {

    List<String> obterDadosProduto();

    List<Double> obterCustos(Funcionario funcionario);

}