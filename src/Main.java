import java.util.List;
import java.util.Scanner;

import dao.UsuarioDAO;
import model.Usuario;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UsuarioDAO dao = new UsuarioDAO();

        int opc;
        do {
            System.out.println("\n===== GERENCIADOR DE USUÁRIOS =====");
            System.out.println("1 - Adicionar Usuário");
            System.out.println("2 - Remover Usuário (pelo id)");
            System.out.println("3 - Listar todos os Usuários");
            System.out.println("4 - Buscar Por id");
            System.out.println("5 - Atualizar Por id");
            System.out.println("0 - Sair ");
            opc = sc.nextInt();
            sc.nextLine();

            switch (opc) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Idade: ");
                    int idade = sc.nextInt();

                    Usuario novo = new Usuario(nome, email, idade);
                    dao.inserir(novo);
                    break;

                case 2:
                    System.out.print("ID para excluir: ");
                    int idExcluir = sc.nextInt();
                    dao.excluir(idExcluir);
                    break;

                case 3:
                    System.out.println("\n=== Lista de Usuários ===");
                    List<Usuario> lista = dao.listar();
                    for (Usuario u : lista) {
                        System.out.println(u);
                    }
                    break;

                case 4:
                    System.out.print("ID para buscar: ");
                    int idBuscar = sc.nextInt();

                    Usuario buscado = dao.buscarPorId(idBuscar);

                    if (buscado != null) {
                        System.out.println("Encontrado: " + buscado);
                    } else {
                        System.out.println("Usuário não encontrado.");
                    }
                    break;

                case 5:
                    System.out.print("ID do usuário para atualizar: ");
                    int idAtt = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();

                    System.out.print("Novo email: ");
                    String novoEmail = sc.nextLine();

                    System.out.print("Nova idade: ");
                    int novaIdade = sc.nextInt();

                    Usuario atualizado = new Usuario(idAtt ,novoNome, novoEmail, novaIdade);
                    dao.atualizar(atualizado);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opc != 0);

        sc.close();
    }
}
