public class Node
{
    private int info;
    private Node direita;
    private Node esquerda;

    public Node (int info)
    {
        this.info = info;
        this.direita = null;
        this.esquerda = null;
    }

    public Node getDireita()
    {
        return this.direita;
    }
    public Node getEsquerda()
    {
        return this.esquerda;
    }
    public int getInfo()
    {
        return this.info;
    }

    public void setDireita(Node direita)
    {
        this.direita = direita;
    }
    public  void setEsquerda(Node esquerda)
    {
        this.esquerda = esquerda;
    }
    public void setInfo(int info){this.info = info;}
}
