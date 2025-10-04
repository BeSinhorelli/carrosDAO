package exerciciodao.main;

import exerciciodao.DAO.carroDAO;
import exerciciodao.classes.carro;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 *
 * @author cesar
 */
public class controle {

    public static void listarpessoas(ArrayList<carro> Agenda) {
        try {
            carroDAO x = new carroDAO();
            Agenda = x.listar();
        } catch (Exception ex) {
            System.out.println("problema");
        }
        StringBuilder msg = new StringBuilder("Lista de carros:\n");
        int tamanho = Agenda.size();

        if (tamanho == 0) {
            JOptionPane.showMessageDialog(null, "Agenda Vazia !!");
        } else {
            for (int i = 0; i < tamanho; i++) {

                msg.append("\n//------------------------------//\n");
                msg.append("ID: ").append(Agenda.get(i).getId()).append("\n");
                msg.append("Marca: ").append(Agenda.get(i).getMarca()).append("\n");
                msg.append("Modelo: ").append(Agenda.get(i).getModelo()).append("\n");
                msg.append("Cor: ").append(Agenda.get(i).getCor()).append("\n");
                msg.append("Tipo: ").append(Agenda.get(i).getTipo()).append("\n");
                msg.append("Placa: ").append(Agenda.get(i).getPlaca()).append("\n");
                msg.append("Ano: ").append(Agenda.get(i).getAno()).append("\n");
                msg.append("Preço: ").append(Agenda.get(i).getPreco()).append("\n");
                msg.append("Quilometragem: ").append(Agenda.get(i).getQuilometragem()).append("\n");
                msg.append("\n//------------------------------//\n");
            }
            JOptionPane.showMessageDialog(null, msg);
        }
    }

    public static void Inserir() {

        carro car = new carro();
        try {
            car.setMarca(JOptionPane.showInputDialog("digite a marca do carro"));
            car.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro:"));
            car.setCor(JOptionPane.showInputDialog("Digite a cor do carro:"));

            do {
                car.setTipo(JOptionPane.showInputDialog("Digite o tipo do carro (u/p)").charAt(0));
            } while (car.getTipo() != 'u' && car.getTipo() != 'p');
            car.setPlaca(JOptionPane.showInputDialog("Digite a placa do carro:"));
            car.setAno(Integer.parseInt(JOptionPane.showInputDialog("Digite o ano do carro:")));
            car.setPreco(Float.parseFloat(JOptionPane.showInputDialog("Digite o preço do carro:")));
            car.setQuilometragem(Integer.parseInt(JOptionPane.showInputDialog("Digite a quilometragem do carro:")));

            carroDAO fdao = new carroDAO();

            fdao.inserir(car);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }

    public static void procurar() {

        int codigo = 0;
        carro car = new carro();
        try {
            codigo = Integer.parseInt(JOptionPane.showInputDialog(null, "Digite o ID do carro para localizar"));

            try {
                carroDAO x = new carroDAO();
                car = x.procurar(codigo);
            } catch (Exception ex) {
                System.out.println("problema");
            }
            StringBuilder msg = new StringBuilder("dados do carro:\n");

            if (car == null) {
                JOptionPane.showMessageDialog(null, "Não encontrado !!");
            } else {
                msg.append("\n//------------------------------//\n");
                msg.append("ID: ").append(car.getId()).append("\n");
                msg.append("Marca: ").append(car.getMarca()).append("\n");
                msg.append("Modelo: ").append(car.getModelo()).append("\n");
                msg.append("Cor: ").append(car.getCor()).append("\n");
                msg.append("Tipo: ").append(car.getTipo()).append("\n");
                msg.append("Placa: ").append(car.getPlaca()).append("\n");
                msg.append("Ano: ").append(car.getAno()).append("\n");
                msg.append("Preço: ").append(car.getPreco()).append("\n");
                msg.append("Quilometragem: ").append(car.getQuilometragem()).append("\n");
                msg.append("\n//------------------------------//\n");
                JOptionPane.showMessageDialog(null, msg);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }

    public static void Excluirpessoa() {

        carro pessoa = new carro();
        carroDAO pdao = new carroDAO();
        int codigo;
        try {
            codigo = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do carro a excluir"));
            pessoa = pdao.procurar(codigo);
            if (pessoa != null) {
                pdao.excluir(pessoa);
                JOptionPane.showMessageDialog(null, "o carro com o codigo " + codigo + " foi excluido com sucesso.");
            } else {
                JOptionPane.showMessageDialog(null, "o carro com o codigo " + codigo + " não foi localizado.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }

    public static void Atualizarpessoa() {
        carro car = new carro();
        carroDAO fdao = new carroDAO();
        int c;
        try {
            c = Integer.parseInt(JOptionPane.showInputDialog("Digite o ID do carro a atualizar"));
            car = fdao.procurar(c);
            if (car != null) {
                car.setId(c);
                car.setMarca(JOptionPane.showInputDialog("digite a marca do carro", car.getMarca()));
                car.setModelo(JOptionPane.showInputDialog("Digite o modelo do carro:", car.getModelo()));
                car.setCor(JOptionPane.showInputDialog("Digite a cor do carro:", car.getCor()));
                do {
                    car.setTipo(JOptionPane.showInputDialog("Digite o tipo do carro (u/p)", car.getTipo()).charAt(0));
                } while (car.getTipo() != 'u' && car.getTipo() != 'p');
                car.setPlaca(JOptionPane.showInputDialog("Digite a placa do carro:", car.getPlaca()));
                car.setAno(Integer.parseInt(JOptionPane.showInputDialog("Digite o ano do carro:", car.getAno())));
                car.setPreco(Float.parseFloat(JOptionPane.showInputDialog("Digite o preço do carro:", car.getPreco())));
                car.setQuilometragem(Integer.parseInt(JOptionPane.showInputDialog("Digite a quilometragem do carro:", car.getQuilometragem())));

                fdao.atualizar(car);

            } else {
                JOptionPane.showMessageDialog(null, "o carro com o ID " + c + " não foi localizado.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "erro de conversão");
        }
    }
}
