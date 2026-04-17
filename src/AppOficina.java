import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

/**
 * MIT License
 *
 * Copyright(c) 2022-25 João Caram <caram@pucminas.br>
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in
 * all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */

public class AppOficina {

    static final int MAX_PEDIDOS = 100;
    static Produto[] produtos;
    
    // TAREFA 2: Arrays para manter cópias ordenadas
    static Produto[] produtosPorCodigo;
    static Produto[] produtosPorDescricao;
    
    static int quantProdutos = 0;
    static String nomeArquivoDados = "src/produtos.txt";
    static IOrdenador<Produto> ordenador;

    // #region utilidades
    static Scanner teclado;

    static <T extends Number> T lerNumero(String mensagem, Class<T> classe) {
        System.out.print(mensagem + ": ");
        T valor;
        try {
            valor = classe.getConstructor(String.class).newInstance(teclado.nextLine());
        } catch (InstantiationException | IllegalAccessException | IllegalArgumentException | InvocationTargetException
                | NoSuchMethodException | SecurityException e) {
            return null;
        }
        return valor;
    }

    static void limparTela() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void pausa() {
        System.out.println("Tecle Enter para continuar.");
        teclado.nextLine();
    }

    static void cabecalho() {
        limparTela();
        System.out.println("XULAMBS COMÉRCIO DE COISINHAS v0.2\n================");
    }
    

    static int exibirMenuPrincipal() {
        cabecalho();
        System.out.println("1 - Procurar produto");
        System.out.println("2 - Filtrar produtos por preço máximo");
        System.out.println("3 - Ordenar produtos");
        System.out.println("4 - Embaralhar produtos");
        System.out.println("5 - Listar produtos");
        System.out.println("0 - Finalizar");
       
        return lerNumero("Digite sua opção", Integer.class);
    }

    static int exibirMenuOrdenadores() {
        cabecalho();
        System.out.println("1 - Bolha");
        System.out.println("2 - Inserção");
        System.out.println("3 - Seleção");
        System.out.println("4 - Mergesort");
        System.out.println("0 - Finalizar");
       
        return lerNumero("Digite sua opção", Integer.class);
    }

    static int exibirMenuComparadores() {
        cabecalho();
        System.out.println("1 - Padrão (Por Descrição)");
        System.out.println("2 - Por código");
        
        return lerNumero("Digite sua opção", Integer.class);
    }

    // #endregion
    static Produto[] carregarProdutos(String nomeArquivo){
        Scanner dados;
        Produto[] dadosCarregados;
        try{
            dados = new Scanner(new File(nomeArquivo));
            int tamanho = Integer.parseInt(dados.nextLine());
            
            dadosCarregados = new Produto[tamanho];
            while (dados.hasNextLine()) {
                Produto novoProduto = Produto.criarDoTexto(dados.nextLine());
                dadosCarregados[quantProdutos] = novoProduto;
                quantProdutos++;
            }
            dados.close();
        }catch (FileNotFoundException fex){
            System.out.println("Arquivo não encontrado. Produtos não carregados");
            dadosCarregados = null;
        }
        return dadosCarregados;
    }


    // TAREFA 2: Atualização do localizador para utilizar busca binária nos arrays já ordenados
    static Produto localizarProduto() {
        cabecalho();
        System.out.println("Localizando um produto");
        System.out.println("1 - Buscar por Identificador (Código)");
        System.out.println("2 - Buscar por Descrição");
        
        int opcao = lerNumero("Escolha o critério de busca", Integer.class);
        Produto localizado = null;
        
        if (opcao == 1) {
            int numero = lerNumero("Digite o identificador do produto", Integer.class);
            localizado = buscaBinariaPorCodigo(produtosPorCodigo, numero);
        } else if (opcao == 2) {
            System.out.print("Digite a descrição do produto: ");
            String descricao = teclado.nextLine();
            localizado = buscaBinariaPorDescricao(produtosPorDescricao, descricao);
        } else {
            System.out.println("Opção inválida.");
        }
        
        return localizado;
    }

    // Método auxiliar Tarefa 2: Busca Binária por Código (ID)
    static Produto buscaBinariaPorCodigo(Produto[] array, int id) {
        if (array == null) return null;
        int inicio = 0;
        int fim = quantProdutos - 1;
        
        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;
            int hashMeio = array[meio].hashCode();
            
            if (hashMeio == id) {
                return array[meio];
            } else if (hashMeio < id) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return null; // Não encontrou
    }

    // Método auxiliar Tarefa 2: Busca Binária por Descrição
    static Produto buscaBinariaPorDescricao(Produto[] array, String descricaoBusca) {
        if (array == null) return null;
        int inicio = 0;
        int fim = quantProdutos - 1;
        
        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2;
            int comparacao = array[meio].descricao.compareToIgnoreCase(descricaoBusca);
            
            if (comparacao == 0) {
                return array[meio];
            } else if (comparacao < 0) {
                inicio = meio + 1;
            } else {
                fim = meio - 1;
            }
        }
        return null; // Não encontrou
    }

    private static void mostrarProduto(Produto produto) {
        cabecalho();
        String mensagem = "Produto não encontrado ou dados inválidos.";
        
        if(produto!=null){
            mensagem = String.format("Dados do produto:\n%s", produto);            
        }
        
        System.out.println(mensagem);
    }

    private static void filtrarPorPrecoMaximo(){
        cabecalho();
        System.out.println("Filtrando por valor máximo:");
        double valor = lerNumero("valor", Double.class);
        StringBuilder relatorio = new StringBuilder();
        for (int i = 0; i < quantProdutos; i++) {
            if(produtos[i].valorDeVenda() < valor)
            relatorio.append(produtos[i]+"\n");
        }
        System.out.println(relatorio.toString());
    }

    // TAREFA 1: Lógica do menu de ordenação completada
    static void ordenarProdutos(){
        cabecalho();
        
        int opcao = exibirMenuOrdenadores();
        if (opcao == 0) return;
        
        switch (opcao) {
            case 1 -> ordenador = new BubbleSort<>();
            case 2 -> ordenador = new InsertSort<>();
            case 3 -> ordenador = new SelectionSort<>();
            case 4 -> ordenador = new MergeSort<>();
            default -> {
                System.out.println("Opção inválida.");
                return;
            }
        }

        int opcaoComparador = exibirMenuComparadores();
        Produto[] copiaDados = Arrays.copyOf(produtos, quantProdutos);
        
        if (opcaoComparador == 1) {
            // Padrão: por descrição
            copiaDados = ordenador.ordenar(copiaDados);
        } else if (opcaoComparador == 2) {
            // Por código
            copiaDados = ordenador.ordenar(copiaDados, new ComparadorPorCodigo());
        } else {
            System.out.println("Opção de comparador inválida.");
            return;
        }

        // Exibe os dados recém ordenados
        System.out.println("\n--- Produtos Ordenados ---");
        for (int i = 0; i < quantProdutos; i++) {
            System.out.println(copiaDados[i]);
        }
        
        verificarSubstituicao(produtos, copiaDados);
    }

    static void embaralharProdutos(){
        Collections.shuffle(Arrays.asList(produtos));
    }

    static void verificarSubstituicao(Produto[] dadosOriginais, Produto[] copiaDados){
        System.out.println();
        System.out.print("Deseja sobrescrever os dados originais pelos ordenados (S/N)? ");
        String resposta = teclado.nextLine().toUpperCase();
        if(resposta.equals("S")) {
            for(int i = 0; i < quantProdutos; i++){
                dadosOriginais[i] = copiaDados[i];
            }
            System.out.println("Dados substituídos com sucesso!");
        }
    }

    static void listarProdutos(){
        cabecalho();
        for (int i = 0; i < quantProdutos; i++) {
            System.out.println(produtos[i]);
        }
    }

    public static void main(String[] args) {
        teclado = new Scanner(System.in);
            System.out.println(new File(nomeArquivoDados).getAbsolutePath());

        produtos = carregarProdutos(nomeArquivoDados);
        
        // TAREFA 2: Criação automática das cópias ordenadas no carregamento
        if (produtos != null && quantProdutos > 0) {
            IOrdenador<Produto> ordenadorGeral = new MergeSort<>();
            
            // Cópia 1: Ordenada por Descrição (Padrão)
            produtosPorDescricao = ordenadorGeral.ordenar(Arrays.copyOf(produtos, quantProdutos));
            
            // Cópia 2: Ordenada por Código (ID)
            produtosPorCodigo = ordenadorGeral.ordenar(Arrays.copyOf(produtos, quantProdutos), new ComparadorPorCodigo());
        }

        embaralharProdutos();

        int opcao = -1;
        
        do {
            opcao = exibirMenuPrincipal();
            switch (opcao) {
                case 1 -> mostrarProduto(localizarProduto());
                case 2 -> filtrarPorPrecoMaximo();
                case 3 -> ordenarProdutos();
                case 4 -> embaralharProdutos();
                case 5 -> listarProdutos();
                case 0 -> System.out.println("FLW VLW OBG VLT SMP.");
            }
            if(opcao != 0) pausa();
        }while (opcao != 0);
        teclado.close();
    }                        
}