import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        ArvoreBinaria arvore = new ArvoreBinaria();

        int[] arrey = {14, 15, 4, 9, 7, 18, 3,  16, 20, 17,  5};

        for (int i = 0; i < 11; i++)
        {
            arvore.adicionar(arrey[i]);
        }

        for(;;)
        {
            System.out.print("\n");
            System.out.println("1 - Inserir o novo Elemento. ");
            System.out.println("2 - Imprimir Elemento Pre-ordem. ");
            System.out.println("3 - Imprimir Elemento In-ordem. ");
            System.out.println("4 - Imprimir Elemento Post-ordem. ");
            System.out.println("5 - Remover o maior elemento  ");
            System.out.println("6 - Remover o menor elemento  ");
            System.out.println("7 - Remover elemento expecifico. ");
            System.out.println("0 - Sair.");

            System.out.print("Selecione sua opção: ");
            Scanner teclado = new Scanner(System.in);
            int opcao =  teclado.nextInt();

            switch(opcao){
                case 0: {
                    System.out.println("Saindo do Sistema.");
                    return;
                }
                case 1:{
                    System.out.print("Digite o numero do novo Elemento: ");
                    int dado = teclado.nextInt();
                    arvore.adicionar(dado);
                    break;
                }
                case 2:arvore.imprimirPreOrdem(); break;
                case 3: arvore.imprimirInOrdem(); break;
                case 4: arvore.imprimirPosOrdem(); break;
                case 5: arvore.removerMaiorElemento(); break;
                case 6: arvore.removerMenorElemento(); break;
                case 7:
                {
                    System.out.print("Digite o numero  que deja remover: ");
                    int dado = teclado.nextInt();
                    arvore.remover_Elemento_Determinado(dado);
                    break;
                }
            }
        }


    }
}