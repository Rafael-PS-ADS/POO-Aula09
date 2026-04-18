import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto(100.0, "Vestido");
        p1.adicionaDescontoAbsoluto(10.0);
        p1.adicionaDescontoRelativo(20.0);
        System.out.println(p1);

        Produto p2 = new Produto(2.0, "Agua");
        p2.adicionaDescontoAbsoluto(0.15);

        Produto p3 = new Produto(80000.0, "carro");
        p3.adicionaDescontoAbsoluto(10000.0);

        Produto p4 = new Produto(700, "Jogo");
        p4.adicionaDescontoAbsoluto(100);

        List<Produto> produtos = new ArrayList();
        produtos.add(p1);
        produtos.add(p2);
        produtos.add(p3);
        produtos.add(p4);
        System.out.println(produtos);

        produtos.sort(Comparator.comparing(Produto::getPreco));
        System.out.println(produtos);
        System.out.println(produtos.get(1));
    }
}