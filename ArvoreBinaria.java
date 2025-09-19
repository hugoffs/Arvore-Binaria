public class ArvoreBinaria
{
    private Node raiz;

    public ArvoreBinaria()
    {
        this.raiz = null;
    }

    private boolean vazia()
    {
        if (raiz == null) return true;
        else return false;
    }

    public void adicionar(int dado)
    {
        Node novoNo = new Node(dado);
        if(vazia())
        {
            raiz = novoNo;
        }else {
            addrecursividade(raiz,novoNo);
            System.out.println(dado + " foi adcionado com sucesso");
        }
    }

    private void addrecursividade(Node atual, Node novoNo)
    {
        if (novoNo.getInfo() < atual.getInfo()) {
            if (atual.getEsquerda() == null) {
                atual.setEsquerda(novoNo);
            } else {
                addrecursividade(atual.getEsquerda(), novoNo);
            }
        } else {
            if (atual.getDireita() == null) {
                atual.setDireita(novoNo);
            } else {
                addrecursividade(atual.getDireita(), novoNo);
            }
        }
    }
    public void imprimirPreOrdem()
    {
        if(!vazia())
        {
            System.out.print("Impreçao pré Ordem: ");
            controlerimprimirPreOrdem(raiz);
        }
    }

    private void controlerimprimirPreOrdem(Node atual)
    {
        if (atual == null) return;
        System.out.print(atual.getInfo() +  " ,");
        controlerimprimirPreOrdem(atual.getEsquerda());
        controlerimprimirPreOrdem(atual.getDireita());
    }

    public void imprimirInOrdem()
    {
        if (vazia())
        {
            System.out.println("Essa arvore está vaizia");
        }else{
            System.out.print("Impreção Ordenado : ");
            controllerImprimirOrdenado(raiz);
        }
    }

    private void controllerImprimirOrdenado(Node atual)
    {
        if(atual == null) return;
        controllerImprimirOrdenado(atual.getEsquerda());
        System.out.print(atual.getInfo() + " ,");
        controllerImprimirOrdenado(atual.getDireita());
    }

    public void imprimirPosOrdem()
    {
        if(!vazia())
        {
            System.out.print("Impreção Pos-Ordem: ");
            controleimpresaoPosOrdem(raiz);
        }else System.out.println("Vazio");
    }

    public void controleimpresaoPosOrdem(Node atual)
    {
        if (atual == null) return;
        controleimpresaoPosOrdem(atual.getEsquerda());
        controleimpresaoPosOrdem(atual.getDireita());
        System.out.print(atual.getInfo() + " ,");
    }

    public void removerMaiorElemento()
    {
        System.out.println("\n");
        if (!vazia())
        {
            controleRemoverMaiorElemento(raiz, raiz.getDireita());
            imprimirInOrdem();
        }else System.out.println("A arvo Está vazia");
    }

    private void controleRemoverMaiorElemento(Node anterior, Node atual)
    {
        if(atual.getDireita() == null)
        {
            if (atual.getEsquerda() == null) anterior.setDireita(null);
            else anterior.setDireita(atual.getEsquerda());
        }else {
            anterior = atual;
            controleRemoverMaiorElemento(anterior, atual.getDireita());
        }
    }

    public void removerMenorElemento()
    {
        System.out.println("\n");
        if (!vazia())
        {
            controleMenorElemento(raiz, raiz.getEsquerda());
            imprimirInOrdem();
        }else System.out.println("A arvo Está vazia");
    }
    private void controleMenorElemento(Node anterior, Node atual)
    {
        if (atual.getEsquerda() == null){
            if (atual.getDireita() == null) anterior.setEsquerda(null);
            else  anterior.setEsquerda(atual.getDireita());
        }else{
            anterior = atual;
            controleMenorElemento(anterior, atual.getEsquerda());
        }
    }

// ---------------------------------------------------------------

    public void remover_Elemento_Determinado(int dado)
    {
        if (!vazia())
        {
            controller_Remover_Elemento_Determinado(dado,  raiz);
        }
    }

    private Node controller_Remover_Elemento_Determinado(int dado,  Node atual)
    {
        if (atual == null) {return null;}
        if (dado < atual.getInfo()) {
            atual.setEsquerda(controller_Remover_Elemento_Determinado(dado, atual.getEsquerda()));
        } else if (dado > atual.getInfo()) {
            atual.setDireita(controller_Remover_Elemento_Determinado(dado, atual.getDireita()));
        } else{
            // Primeiro caso: sem Filhos
            if (atual.getEsquerda() == null && atual.getDireita() == null)
            {
                return null;
            }
            // segundo caso: Com 1 filho
            if (atual.getEsquerda() == null) return atual.getDireita();
            if (atual.getDireita() == null) return atual.getEsquerda();

            // terceiro caso: 2 filhos
            Node sucessor = menorElemento(atual.getDireita());
            atual.setInfo(sucessor.getInfo());
            atual.setDireita(controller_Remover_Elemento_Determinado(sucessor.getInfo(), atual.getDireita()));
        }
        return atual;
    }


    private Node menorElemento( Node atual) // returne noide
    {
        if (atual.getEsquerda() == null) {
            return atual;
        }
        return menorElemento(atual.getEsquerda());
    }
}