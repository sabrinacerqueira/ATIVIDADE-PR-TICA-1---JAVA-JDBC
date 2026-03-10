package br.edu.fatecpg.projdbc.view;

import br.edu.fatecpg.projdbc.db.DB;
import br.edu.fatecpg.projdbc.model.Aluno;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int op = 3;
        do {
            System.out.println("Digite a instrução desejada:\n" + "1. Inserir \n" +
                    "2. Visualizar \n" +
                    "3. Sair");
            op = scan.nextInt();
            scan.nextLine();
            switch (op) {
                case 1:
                    System.out.println("Digite o nome: ");
                    String nome = scan.nextLine();
                    System.out.println("Digite o CPF: ");
                    String cpf = scan.nextLine();

                    try (var conn = DB.connection()) {

                        var query = "INSERT INTO tb_aluno(cpf, nome) VALUES(?,?)";
                        PreparedStatement stmt = conn.prepareStatement(query);
                        stmt.setString(1, cpf);
                        stmt.setString(2, nome);
                        stmt.execute();

                    } catch (SQLException e) {
                        System.err.println(e.getMessage());
                    }
                    break;

                case 2:
                    try (var conn = DB.connection()) {

                        List<Aluno> alunos = new ArrayList<>();
                        var consulta = "SELECT * FROM tb_aluno";
                        PreparedStatement stmtConsulta = conn.prepareStatement(consulta);
                        ResultSet rs = stmtConsulta.executeQuery();
                        while (rs.next()) {
                            alunos.add(new Aluno(
                                    rs.getInt("id"),
                                    rs.getString("cpf"),
                                    rs.getString("nome")));
                        }
                        alunos.forEach(System.out::println);

                    } catch (SQLException e) {
                        System.err.println(e.getMessage());
                    }
                    break;
            }

        }while (op != 3) ;
    }
}