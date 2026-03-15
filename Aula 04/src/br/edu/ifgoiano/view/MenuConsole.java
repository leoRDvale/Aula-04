package br.edu.ifgoiano.view;

import br.edu.ifgoiano.controller.BibliotecaController;
import br.edu.ifgoiano.model.Livro;

import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BibliotecaController controller = new BibliotecaController();

        int opcao;

        do {

            System.out.println("\n===== BIBLIOTECA =====");
            System.out.println("1 - Cadastrar Livro");
            System.out.println("2 - Listar Livros");
            System.out.println("3 - Realizar Empréstimo");
            System.out.println("4 - Devolver Livro");
            System.out.println("5 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Autor: ");
                    String autor = sc.nextLine();

                    System.out.println(controller.cadastrarLivro(titulo, autor));

                    break;

                case 2:

                    List<Livro> livros = controller.listarLivros();

                    for (Livro l : livros) {
                        System.out.println(
                                l.getId() + " - " +
                                        l.getTitulo() +
                                        " (" + (l.isDisponivel() ? "Disponível" : "Emprestado") + ")"
                        );
                    }

                    break;

                case 3:

                    System.out.print("ID do Livro: ");
                    int idLivro = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome do leitor: ");
                    String leitor = sc.nextLine();

                    System.out.println(controller.realizarEmprestimo(idLivro, leitor));

                    break;

                case 4:

                    System.out.print("ID do Livro: ");
                    int idDevolver = sc.nextInt();

                    System.out.println(controller.devolverLivro(idDevolver));

                    break;

            }

        } while (opcao != 5);

        sc.close();
    }
}