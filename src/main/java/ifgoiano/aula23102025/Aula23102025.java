// Aula23102025.java
package ifgoiano.aula23102025;

/**
 * Classe principal para testar a Lista Encadeada de Pedidos.
 * Todas as classes de suporte estão neste mesmo arquivo.
 * @author Mario Henrique
 */
public class Aula23102025 {

    public static void main(String[] args) {
        
        System.out.println("Iniciando lanchonete (versão resumida)...");
        ListaPedidos fila = new ListaPedidos();
        
        // 1. Adicionando pedidos NORMAIS (fim da fila)
        System.out.println("\n[AÇÃO] Adicionando pedidos NORMAIS (101, 102)...");
        fila.inserir(new Pedido(101, "Cliente A", "X-Burger", 1, 20.00, TipoPedido.NORMAL));
        fila.inserir(new Pedido(102, "Cliente B", "Pizza", 1, 50.00, TipoPedido.NORMAL));
        fila.imprimirLista();
        // Fila esperada: 101, 102

        // 2. Adicionando pedido URGENTE (início da fila)
        System.out.println("\n[AÇÃO] Adicionando pedido URGENTE (103)...");
        fila.inserir(new Pedido(103, "Cliente C", "Suco", 2, 10.00, TipoPedido.URGENTE)); // Valor final: 12.00
        fila.imprimirLista();
        // Fila esperada: 103, 101, 102 (Tamanho 3)

        // 3. Adicionando pedido PRIORITÁRIO (meio da fila)
        System.out.println("\n[AÇÃO] Adicionando pedido PRIORITÁRIO (104)...");
        // Tamanho atual = 3. Posição média = 3 / 2 = 1. Insere na pos 1.
        fila.inserir(new Pedido(104, "Cliente D", "Açai", 1, 15.00, TipoPedido.PRIORITARIO)); // Valor final: 16.50
        fila.imprimirLista();
        // Fila esperada: 103, 104, 101, 102 (Tamanho 4)

        // 4. Adicionando outro PRIORITÁRIO
        System.out.println("\n[AÇÃO] Adicionando pedido PRIORITÁRIO (105)...");
        // Tamanho atual = 4. Posição média = 4 / 2 = 2. Insere na pos 2.
        fila.inserir(new Pedido(105, "Cliente E", "Água", 1, 5.00, TipoPedido.PRIORITARIO)); // Valor final: 5.50
        fila.imprimirLista();
        // Fila esperada: 103, 104, 105, 101, 102 (Tamanho 5)

        // 5. Tentando adicionar ID duplicado
        System.out.println("\n[AÇÃO] Tentando adicionar ID duplicado (101)...");
        fila.inserir(new Pedido(101, "Cliente F", "Teste Dup", 1, 1.0, TipoPedido.NORMAL));
        fila.imprimirLista();
        // Fila esperada: (mesma de antes)

        // 6. Atendendo um pedido (Remover do Início)
        System.out.println("\n[AÇÃO] Atendendo pedido (remover início)...");
        Pedido atendido = fila.removerInicio();
        System.out.println("Atendido: " + atendido.getNome_cliente() + " (ID: " + atendido.getId_pedido() + ")");
        fila.imprimirLista();
        // Fila esperada: 104, 105, 101, 102 (Tamanho 4)

        // 7. Cancelamento de última hora (Remover do Fim)
        System.out.println("\n[AÇÃO] Cancelamento (remover fim)...");
        Pedido canceladoFim = fila.removerFim();
        System.out.println("Cancelado: " + canceladoFim.getNome_cliente() + " (ID: " + canceladoFim.getId_pedido() + ")");
        fila.imprimirLista();
        // Fila esperada: 104, 105, 101 (Tamanho 3)

        // 8. Cancelamento específico (Remover da Posição k=1)
        System.out.println("\n[AÇÃO] Cancelamento específico (remover posição 1)...");
        Pedido canceladoK = fila.removerPorPosicao(1); // Remove o pedido 105
        System.out.println("Cancelado (k=1): " + canceladoK.getNome_cliente() + " (ID: " + canceladoK.getId_pedido() + ")");
        fila.imprimirLista();
        // Fila esperada: 104, 101 (Tamanho 2)

        // 9. Buscas
        System.out.println("\n[AÇÃO] Buscando por ID e Posição...");
        Pedido buscaId = fila.buscarPorId(101);
        System.out.println("Busca por ID 101: " + buscaId.getItem());
        
        Pedido buscaPos = fila.buscarPorPosicao(0); // Próximo a ser feito
        System.out.println("Busca por Posição 0: " + buscaPos.getItem());

        // 10. Esvaziando a lista
        System.out.println("\n[AÇÃO] Esvaziando a fila...");
        fila.removerInicio();
        fila.removerInicio();
        fila.imprimirLista();
    }
}


/**
 * Enum para representar os tipos de pedido e suas sobretaxas.
 * (Declarado no mesmo arquivo, sem 'public')
 */
enum TipoPedido {
    URGENTE(1.20),      // 20% de acréscimo
    PRIORITARIO(1.10),  // 10% de acréscimo
    NORMAL(1.00);       // Sem acréscimo

    private final double multiplicadorValor;

    TipoPedido(double multiplicador) {
        this.multiplicadorValor = multiplicador;
    }

    public double getMultiplicadorValor() {
        return multiplicadorValor;
    }
}


/**
 * Classe para modelar a entidade Pedido.
 * (Declarado no mesmo arquivo, sem 'public')
 */
class Pedido {

    private int id_pedido;
    private String nome_cliente;
    private String item;
    private int quantidade;
    private double valor_original;
    private double valor_final;
    private TipoPedido tipo;

    public Pedido(int id_pedido, String nome_cliente, String item, int quantidade, double valor_original, TipoPedido tipo) {
        this.id_pedido = id_pedido;
        this.nome_cliente = nome_cliente;
        this.item = item;
        this.quantidade = quantidade;
        this.valor_original = valor_original;
        this.tipo = tipo;
        this.valor_final = this.valor_original * this.tipo.getMultiplicadorValor();
    }

    // --- Getters ---
    public int getId_pedido() { return id_pedido; }
    public String getNome_cliente() { return nome_cliente; }
    public String getItem() { return item; }
    public int getQuantidade() { return quantidade; }
    public double getValor_original() { return valor_original; }
    public double getValor_final() { return valor_final; }
    public TipoPedido getTipo() { return tipo; }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id_pedido +
                ", cliente='" + nome_cliente + '\'' +
                ", item='" + item + '\'' +
                ", qtd=" + quantidade +
                ", valor_final=R$" + String.format("%.2f", valor_final) +
                ", tipo=" + tipo +
                '}';
    }
}


/**
 * Classe que representa o Nó da Lista Encadeada.
 * (Declarado no mesmo arquivo, sem 'public')
 */
class No {
    
    private Pedido pedido;
    private No proximo;

    public No(Pedido pedido) {
        this.pedido = pedido;
        this.proximo = null;
    }

    // --- Getters e Setters ---
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public No getProximo() { return proximo; }
    public void setProximo(No proximo) { this.proximo = proximo; }
}


/**
 * Implementação da Lista Simplesmente Encadeada para gerenciar Pedidos.
 * (Declarado no mesmo arquivo, sem 'public')
 */
class ListaPedidos {

    private No cabeca; // Início da lista
    private No cauda;  // Fim da lista
    private int tamanho;

    public ListaPedidos() {
        this.cabeca = null;
        this.cauda = null;
        this.tamanho = 0;
    }

    // 5. Funções utilitárias
    public int getTamanho() { return tamanho; }
    public boolean estaVazia() { return this.tamanho == 0; }
    public No getCabeca() { return cabeca; }
    public No getCauda() { return cauda; }

    // Função auxiliar para checar ID duplicado
    private boolean existeId(int id) {
        No atual = this.cabeca;
        while (atual != null) {
            if (atual.getPedido().getId_pedido() == id) {
                return true;
            }
            atual = atual.getProximo();
        }
        return false;
    }

    // 1. Inserir (Método principal que delega)
    public void inserir(Pedido pedido) {
        if (existeId(pedido.getId_pedido())) {
            System.err.println("Erro: Pedido com ID " + pedido.getId_pedido() + " já existe. Pedido rejeitado.");
            return;
        }

        No novoNo = new No(pedido);
        
        switch (pedido.getTipo()) {
            case URGENTE:
                // 1.1 Inserir no início
                if (estaVazia()) {
                    this.cabeca = novoNo;
                    this.cauda = novoNo;
                } else {
                    novoNo.setProximo(this.cabeca);
                    this.cabeca = novoNo;
                }
                break;
                
            case PRIORITARIO:
                // 1.3 Inserir na Posição Mediana m
                if (this.tamanho <= 1) { // Trata como urgente/normal se a lista for pequena
                    inserirInicio(novoNo);
                } else {
                    int posicaoMedia = this.tamanho / 2;
                    No atual = this.cabeca;
                    for (int i = 0; i < posicaoMedia - 1; i++) {
                        atual = atual.getProximo();
                    }
                    novoNo.setProximo(atual.getProximo());
                    atual.setProximo(novoNo);
                }
                break;
                
            case NORMAL:
                // 1.2 Inserir no fim
                if (estaVazia()) {
                    this.cabeca = novoNo;
                    this.cauda = novoNo;
                } else {
                    this.cauda.setProximo(novoNo);
                    this.cauda = novoNo;
                }
                break;
        }
        this.tamanho++;
    }

    // Método auxiliar privado para inserirInício (usado pelo Prioritário)
    private void inserirInicio(No novoNo) {
        if (estaVazia()) {
            this.cabeca = novoNo;
            this.cauda = novoNo;
        } else {
            novoNo.setProximo(this.cabeca);
            this.cabeca = novoNo;
        }
    }

    // 2.1 Remover do início (Pedido atendido)
    public Pedido removerInicio() {
        if (estaVazia()) {
            System.err.println("Não é possível remover: Lista vazia.");
            return null;
        }

        No noRemovido = this.cabeca;
        this.cabeca = this.cabeca.getProximo();
        
        if (this.cabeca == null) {
            this.cauda = null; // A lista ficou vazia
        }

        this.tamanho--;
        return noRemovido.getPedido();
    }

    // 2.2 Remover do fim (Cancelamento)
    public Pedido removerFim() {
        if (estaVazia()) { return null; }
        if (this.tamanho == 1) { return removerInicio(); } // Reutiliza lógica

        No atual = this.cabeca;
        while (atual.getProximo() != this.cauda) { // Navega até o PENÚLTIMO
            atual = atual.getProximo();
        }

        No noRemovido = this.cauda;
        this.cauda = atual;
        this.cauda.setProximo(null);
        this.tamanho--;
        return noRemovido.getPedido();
    }

    // 2.3 Remover da posição k (Cancelamento específico)
    public Pedido removerPorPosicao(int k) {
        if (k < 0 || k >= this.tamanho) {
            System.err.println("Erro: Posição " + k + " é inválida.");
            return null;
        }
        if (k == 0) { return removerInicio(); }
        if (k == this.tamanho - 1) { return removerFim(); }

        No anterior = this.cabeca;
        for (int i = 0; i < k - 1; i++) { // Navega até o anterior de K
            anterior = anterior.getProximo();
        }

        No noRemovido = anterior.getProximo();
        anterior.setProximo(noRemovido.getProximo());
        this.tamanho--;
        return noRemovido.getPedido();
    }

    // 3.1 Buscar por id_pedido
    public Pedido buscarPorId(int id) {
        No atual = this.cabeca;
        while (atual != null) {
            if (atual.getPedido().getId_pedido() == id) {
                return atual.getPedido();
            }
            atual = atual.getProximo();
        }
        System.out.println("Pedido com ID " + id + " não encontrado.");
        return null;
    }

    // 3.2 Buscar por posição (para "próximos N pedidos")
    public Pedido buscarPorPosicao(int k) {
        if (k < 0 || k >= this.tamanho) {
            System.err.println("Erro: Posição " + k + " é inválida.");
            return null;
        }
        No atual = this.cabeca;
        for (int i = 0; i < k; i++) {
            atual = atual.getProximo();
        }
        return atual.getPedido();
    }

    // 4. Imprimir a lista de pedidos em ordem de atendimento
    public void imprimirLista() {
        if (estaVazia()) {
            System.out.println("FILA DE PEDIDOS VAZIA.");
            return;
        }
        System.out.println("--- FILA DE ATENDIMENTO (Tamanho: " + this.tamanho + ") ---");
        No atual = this.cabeca;
        int i = 0;
        while (atual != null) {
            System.out.println(i + ": " + atual.getPedido().toString());
            atual = atual.getProximo();
            i++;
        }
        System.out.println("----------------------------------------------");
    }
}