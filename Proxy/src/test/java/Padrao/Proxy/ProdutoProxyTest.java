package Padrao.Proxy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class ProdutoProxyTest {

    @BeforeEach
    void setUp() {

        BD.addProduto(
                new Produto(
                        1,
                        "Notebook",
                        "Eletrônicos",
                        4500.0,
                        3200.0
                )
        );
    }

    @Test
    void deveRetornarDadosProduto() {

        ProdutoProxy produto =
                new ProdutoProxy(1);

        assertEquals(
                Arrays.asList(
                        "Notebook",
                        "Eletrônicos"
                ),
                produto.obterDadosProduto()
        );
    }

    @Test
    void devePermitirGerenteVisualizarCustos() {

        Funcionario gerente =
                new Funcionario(
                        "Carlos",
                        true
                );

        ProdutoProxy produto =
                new ProdutoProxy(1);

        assertEquals(
                Arrays.asList(
                        4500.0,
                        3200.0
                ),
                produto.obterCustos(gerente)
        );
    }

    @Test
    void deveNegarAcessoCustosFuncionario() {

        try {

            Funcionario funcionario =
                    new Funcionario(
                            "João",
                            false
                    );

            ProdutoProxy produto =
                    new ProdutoProxy(1);

            produto.obterCustos(funcionario);

            fail();

        } catch (IllegalArgumentException e) {

            assertEquals(
                    "Funcionário não autorizado",
                    e.getMessage()
            );
        }
    }
}