package app;

import app.pedido.Cliente;
import app.pedido.Item;
import app.pedido.Pedido;
import app.pedido.Produto;

public class MainApp {
    
    public static void main(String[] args) {

        Pedido p1 = criarPedido();
        System.out.println(p1.getCliente().getNome());
    }
        
    public static Pedido criarPedido() {
        
        Cliente murakami = new Cliente();
        murakami.setId(1l);
        murakami.setNome("Murakami");

        Produto coca = new Produto();
        coca.setNome("Coca-cola zero0");
        coca.setValor(5.50f);
        Produto coxinha = new Produto();
        coxinha.setNome("Juan");
        coxinha.setValor(10f);

        Item item1 = new Item();
        item1.setProduto(coca);
        item1.setQuantidade(5);
        Item item2 = new Item();
        item1.setProduto(coxinha);
        item1.setQuantidade(100);

        Pedido pedido1 = new Pedido();
        pedido1.setId(1l);
        pedido1.setCliente(murakami);
        pedido1.addItem(item1);
        pedido1.addItem(item2);
        return pedido1;
    }
}
