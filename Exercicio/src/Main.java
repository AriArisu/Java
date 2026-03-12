import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

Cliente cliente = new Cliente();

estoque material = new estoque();

        Scanner entrada = new Scanner(System.in);
        System.out.println("Cadastrando cliente");
        cliente.cadastrarCliente(entrada);

        System.out.println("Cadastrar Roupa");
        material.roupa.cadastrarRoupa(entrada);

        System.out.println("Altualizar no estoque");
        material.atualizarEstoque(entrada);

        }
    }