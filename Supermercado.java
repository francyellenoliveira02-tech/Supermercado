import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Classe principal: SupermercadoOO
public class SupermercadoOO {
    // Classe Abstrata: Produto (Abstração, Encapsulamento, Polimorfismo)
    public static abstract class Produto {
        private int id;
        private String nome;
        private double preco;
        private int quantidadeEstoque;
        private LocalDate dataValidade;

        // Construtores sobrecarregados
        public Produto(int id, String nome, double preco, int quantidadeEstoque) {
            this.id = id;
            this.nome = nome;
            this.preco = preco;
            this.quantidadeEstoque = quantidadeEstoque;
        }

        public Produto(int id, String nome, double preco, int quantidadeEstoque, LocalDate dataValidade) {
            this(id, nome, preco, quantidadeEstoque);
            this.dataValidade = dataValidade;
        }

        // Método abstrato (polimorfismo)
        public abstract double calcularPreco();

        // Encapsulamento: Regra de negócio interna
        public boolean isVencido() {
            return dataValidade != null && dataValidade.isBefore(LocalDate.now());
        }

        // Getters e Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public double getPreco() { return preco; }
        public void setPreco(double preco) { this.preco = preco; }
        public int getQuantidadeEstoque() { return quantidadeEstoque; }
        public void setQuantidadeEstoque(int quantidadeEstoque) { this.quantidadeEstoque = quantidadeEstoque; }
        public LocalDate getDataValidade() { return dataValidade; }
        public void setDataValidade(LocalDate dataValidade) { this.dataValidade = dataValidade; }
    }

    // Subclasse: Alimento (Herança e Polimorfismo)
    public static class Alimento extends Produto {
        public Alimento(int id, String nome, double preco, int quantidadeEstoque, LocalDate dataValidade) {
            super(id, nome, preco, quantidadeEstoque, dataValidade);
        }

        @Override
        public double calcularPreco() {
            double precoBase = getPreco();
            long diasParaVencer = ChronoUnit.DAYS.between(LocalDate.now(), getDataValidade());
            if (diasParaVencer <= 3) {
                return precoBase * 0.8; // Desconto de 20% se próximo do vencimento
            }
            return precoBase;
        }
    }

    // Subclasse: Bebida (Herança e Polimorfismo)
    public static class Bebida extends Produto {
        public Bebida(int id, String nome, double preco, int quantidadeEstoque) {
            super(id, nome, preco, quantidadeEstoque);
        }

        @Override
        public double calcularPreco() {
            return getPreco(); // Sem desconto especial
        }
    }

    // Interface: Pagamento (Polimorfismo e Interfaces)
    public interface Pagamento {
        boolean processarPagamento(double valor);
        boolean validarPagamento();
    }

    // Implementação: PagamentoCartao
    public static class PagamentoCartao implements Pagamento {
        private String numeroCartao;

        public PagamentoCartao(String numeroCartao) {
            this.numeroCartao = numeroCartao;
        }

        @Override
        public boolean validarPagamento() {
            return numeroCartao.length() == 16; // Simulação simples
        }

        @Override
        public boolean processarPagamento(double valor) {
            if (validarPagamento()) {
                System.out.println("Pagamento de R$" + valor + " processado via cartão.");
                return true;
            }
            return false;
        }
    }

    // Implementação: PagamentoDinheiro
    public static class PagamentoDinheiro implements Pagamento {
        private double valorPago;

        public PagamentoDinheiro(double valorPago) {
            this.valorPago = valorPago;
        }

        @Override
        public boolean validarPagamento() {
            return valorPago > 0;
        }

        @Override
        public boolean processarPagamento(double valor) {
            if (validarPagamento() && valorPago >= valor) {
                double troco = valorPago - valor;
                System.out.println("Pagamento de R$" + valor + " processado em dinheiro. Troco: R$" + troco);
                return true;
            }
            return false;
        }
    }

    // Classe: Cliente (Encapsulamento e Composição)
    public static class Cliente {
        private int id;
        private String nome;
        private List<Venda> historicoCompras;

        public Cliente(int id, String nome) {
            this.id = id;
            this.nome = nome;
            this.historicoCompras = new ArrayList<>();
        }

        public double aplicarDesconto(double total) {
            if (historicoCompras.size() > 5) {
                return total * 0.1; // 10% desconto
            }
            return 0;
        }

        // Getters e Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public List<Venda> getHistoricoCompras() { return historicoCompras; }
        public void setHistoricoCompras(List<Venda> historicoCompras) { this.historicoCompras = historicoCompras; }
    }

    // Classe: Funcionario (Herança e Polimorfismo)
    public static class Funcionario {
        private int id;
        private String nome;
        private int horasTrabalhadas;
        private double salarioBase;

        public Funcionario(int id, String nome, int horasTrabalhadas, double salarioBase) {
            this.id = id;
            this.nome = nome;
            this.horasTrabalhadas = horasTrabalhadas;
            this.salarioBase = salarioBase;
        }

        public double calcularSalario() {
            return horasTrabalhadas * salarioBase;
        }

        // Getters e Setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }
        public String getNome() { return nome; }
        public void setNome(String nome) { this.nome = nome; }
        public int getHorasTrabalhadas() { return horasTrabalhadas; }
        public void setHorasTrabalhadas(int horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }
        public double getSalarioBase() { return salarioBase; }
        public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    }

    // Subclasse: Gerente (Herança e Polimorfismo)
    public static class Gerente extends Funcionario {
        public Gerente(int id, String nome, int horasTrabalhadas, double salarioBase) {
            super(id, nome, horasTrabalhadas, salarioBase);
        }

        @Override
        public double calcularSalario() {
            return super.calcularSalario() * 1.2; // Bônus de 20%
        }
    }

    // Subclasse: Caixa (Herança)
    public static class Caixa extends Funcionario {
        public Caixa(int id, String nome, int horasTrabalhadas, double salarioBase) {
            super(id, nome, horasTrabalhadas, salarioBase);
        }
        // Sem sobrescrição, usa calcularSalario() da superclasse
    }

    // Classe: ItemVenda (Composição)
    public static class ItemVenda {
        private Produto produto;
        private int quantidade;

        public ItemVenda(Produto produto, int quantidade) {
            this.produto = produto;
            this.quantidade = quantidade;
        }

        // Getters
        public Produto getProduto() { return produto; }
        public int getQuantidade() { return quantidade; }
    }

    // Classe: Venda (Composição, Encapsulamento, Estáticos)
    public static class Venda {
        private int id;
        private Cliente cliente;
        private List<ItemVenda> itens;
        private double total;
        private static int contadorVendas = 0; // Atributo estático

        public Venda(int id, Cliente cliente) {
            this.id = id;
            this.cliente = cliente;
            this.itens = new ArrayList<>();
            contadorVendas++; // Incrementa contador
        }

        public void adicionarItem(Produto produto, int quantidade) {
            if (produto.getQuantidadeEstoque() >= quantidade && !produto.isVencido()) {
                itens.add(new ItemVenda(produto, quantidade));
                produto.setQuantidadeEstoque(produto.getQuantidadeEstoque() - quantidade);
            } else {
                throw new IllegalArgumentException("Estoque insuficiente ou produto vencido.");
            }
        }

        public double calcularTotal() {
            total = 0;
            for (ItemVenda item : itens) {
                total += item.getProduto().calcularPreco() * item.getQuantidade();
            }
            total -= cliente.aplicarDesconto(total); // Aplica desconto do cliente
            return total;
        }

        public boolean processarPagamento(Pagamento pagamento) {
            return pagamento.processarPagamento(total);
        }

        // Método estático
        public static double calcularImpostoTotal(List<Venda> vendas) {
            double totalImposto = 0;
            for (Venda v : vendas) {
                totalImposto += v.total * 0.1; // 10% imposto
            }
            return totalImposto;
        }

        // Getters
        public int getId() { return id; }
        public Cliente getCliente() { return cliente; }
        public List<ItemVenda> getItens() { return itens; }
        public double getTotal() { return total; }
        public static int getContadorVendas() { return contadorVendas; }
    }

    // Classe: Estoque (Membros Estáticos e Encapsulamento)
    public static class Estoque {
        private Map<Produto, Integer> produtos;

        public Estoque() {
            this.produtos = new HashMap<>();
        }

        public void adicionarProduto(Produto produto, int quantidade) {
            produtos.put(produto, produtos.getOrDefault(produto, 0) + quantidade);
        }

        public void removerProduto(Produto produto, int quantidade) {
            int atual = produtos.getOrDefault(produto, 0);
            if (atual >= quantidade) {
                produtos.put(produto, atual - quantidade);
            }
        }

        public boolean verificarEstoqueBaixo(Produto produto) {
            return produtos.getOrDefault(produto, 0) < 5; // Baixo se < 5
        }

        // Método estático
        public static int getTotalProdutos(Map<Produto, Integer> produtosGlobais) {
            return produtosGlobais.values().stream().mapToInt(Integer::intValue).sum();
        }

        // Getters
        public Map<Produto, Integer> getProdutos() { return produtos; }
    }

    // Classe: Relatorio (Reutilização via Composição)
    public static class Relatorio {
        private List<Venda> vendas;

        public Relatorio(List<Venda> vendas) {
            this.vendas = vendas;
        }

        public void gerarRelatorioDiario() {
            double totalVendas = vendas.stream().mapToDouble(Venda::getTotal).sum();
            System.out.println("Relatório Diário: Total de vendas R$" + totalVendas);
        }

        public double calcularLucro() {
            double custo = vendas.stream().mapToDouble(v -> v.getItens().stream().mapToDouble(i -> i.getProduto().getPreco() * i.getQuantidade()).sum()).sum();
            double receita = vendas.stream().mapToDouble(Venda::getTotal).sum();
            return receita - custo;
        }

        // Getters
        public List<Venda> getVendas() { return vendas; }
    }

    // Método main para demonstração
    public static void main(String[] args) {
        // Criar produtos
        Alimento leite = new Alimento(1, "Leite", 5.0, 10, LocalDate.now().plusDays(2));
        Bebida agua = new Bebida(2, "Água", 2.0, 20);

        // Criar cliente
        Cliente cliente = new Cliente(1, "João");
        // Simular compras anteriores para desconto
        for (int i = 0; i < 6; i++) {
            cliente.getHistoricoCompras().add(new Venda(i, cliente));
        }

        // Criar funcionários
        Gerente gerente = new Gerente(1, "Maria", 40, 50.0);
        Caixa caixa = new Caixa(2, "Pedro", 40, 30.0);
        System.out.println("Salário Gerente: R$" + gerente.calcularSalario());
        System.out.println("Salário Caixa: R$" + caixa.calcularSalario());

        // Criar venda
        Venda venda = new Venda(7, cliente);
        venda.adicionarItem(leite, 2);
        venda.adicionarItem(agua, 1);
        double total = venda.calcularTotal();
        System.out.println("Total da venda: R$" + total);

        // Processar pagamento
        PagamentoCartao cartao = new PagamentoCartao("1234567890123456");
        venda.processarPagamento(cartao);

        // Estoque
        Estoque estoque = new Estoque();
        estoque.adicionarProduto(leite, 10);
        estoque.adicionarProduto(agua, 20);
        System.out.println("Estoque baixo para leite? " + estoque.verificarEstoqueBaixo(leite));
        System.out.println("Total de produtos no estoque: " + Estoque.getTotalProdutos(estoque.getProdutos()));

        // Relatório
        List<Venda> vendas = new ArrayList<>();
        vendas.add(venda);
        Relatorio relatorio = new Relatorio(vendas);
        relatorio.gerarRelatorioDiario();
        System.out.println("Lucro: R$" + relatorio.calcularLucro());

        // Exemplo estático
        System.out.println("Imposto total: R$" + Venda.calcularImpostoTotal(vendas));
        System.out.println("Total de vendas: " + Venda.getContadorVendas());
    }
}