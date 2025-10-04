/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exerciciodao.main;

import exerciciodao.classes.carro;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author cesar
 */
public class ExercicioDAO {
    public static void main(String[] args) {

        ArrayList<carro> Agenda = new ArrayList<carro>();

        char op = ' ';

        do {
            op = (JOptionPane.showInputDialog(null, "Digite L para listar \nI para inserir \nE para excluir \nA para atualizar \nP para procurar\nS para sair").charAt(0));

            switch (op) {
                case 'L':
                case 'l':
                    controle.listarpessoas(Agenda);
                    break;
                case 'I':
                case 'i':
                    controle.Inserir();
                    break;
                case 'P':
                case 'p':
                    controle.procurar();
                    break;
                case 'E':
                case 'e':
                    controle.Excluirpessoa();
                    break;
                case 'A':
                case 'a':
                    controle.Atualizarpessoa();
                    break;

            }
        } while (op != 's' && op != 'S');

    }
}