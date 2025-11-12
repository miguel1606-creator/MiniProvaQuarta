public class Item {
    
    private Integer quantidade;
    private Produto produto;

    public Float getValorTotal() {
        return quantidade * produto.getValor();
    }

    public Integer getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }
}