package kanbanJAVA;
import javax.swing.*;
import java.awt.*;

public class Main {

    static String[] titulos = {"A Fazer", "Fazendo", "Feito"};
    static JPanel[] areas = new JPanel[3];


    static JPanel criarColuna(int indice) {
        Color cinza = new Color(235, 236, 240);

        JPanel coluna = new JPanel(new BorderLayout());
        coluna.setBackground(cinza);
        coluna.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JLabel rotulo = new JLabel(titulos[indice], SwingConstants.CENTER);
        rotulo.setFont(new Font("Arial", Font.BOLD, 18));
        rotulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        coluna.add(rotulo, BorderLayout.NORTH);

        JPanel areaCartoes = new JPanel();
        areaCartoes.setLayout(new BoxLayout(areaCartoes, BoxLayout.Y_AXIS));
        areaCartoes.setBackground(cinza);
        areaCartoes.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        areas[indice] = areaCartoes; 

        coluna.add(new JScrollPane(areaCartoes), BorderLayout.CENTER);

       
        if (indice == 0) {
            JButton botaoAdicionar = new JButton("+ Adicionar tarefa");
            botaoAdicionar.addActionListener(e -> adicionarTarefa());
            coluna.add(botaoAdicionar, BorderLayout.SOUTH);
        }

        return coluna;
    }

   
    static void adicionarTarefa() {
        String texto = JOptionPane.showInputDialog(null, "Nome da tarefa:");
        if (texto != null && !texto.trim().isEmpty()) {
            areas[0].add(criarCartao(texto.trim(), 0));
            atualizar(0);
        }
    }


    static JPanel criarCartao(String texto, int coluna) {
        JPanel cartao = new JPanel(new BorderLayout());
        cartao.setBackground(Color.WHITE);
        cartao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(8, 8, 8, 8)));

        cartao.add(new JLabel(texto), BorderLayout.CENTER);


        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));
        botoes.setOpaque(false);

        JButton esquerda = new JButton("<");
        JButton direita = new JButton(">");
        JButton excluir = new JButton("X");

        esquerda.setEnabled(coluna > 0);  
        direita.setEnabled(coluna < 2);   

        esquerda.addActionListener(e -> mover(cartao, texto, coluna, coluna - 1));
        direita.addActionListener(e -> mover(cartao, texto, coluna, coluna + 1));
        excluir.addActionListener(e -> {
            areas[coluna].remove(cartao);
            atualizar(coluna);
        });

        botoes.add(esquerda);
        botoes.add(direita);
        botoes.add(excluir);
        cartao.add(botoes, BorderLayout.SOUTH);

   
        cartao.setMaximumSize(new Dimension(Integer.MAX_VALUE, cartao.getPreferredSize().height));

        return cartao;
    }

    
    static void mover(JPanel cartao, String texto, int de, int para) {
        areas[de].remove(cartao);
        areas[para].add(criarCartao(texto, para));
        atualizar(de);
        atualizar(para);
    }

  
    static void atualizar(int indice) {
        areas[indice].revalidate();
        areas[indice].repaint();
    }

    public static void main(String[] args) {
        JFrame janela = new JFrame("Meu Kanban");
        janela.setSize(900, 500);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel quadro = new JPanel(new GridLayout(1, 3, 10, 10));
        quadro.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        for (int i = 0; i < 3; i++) {
            quadro.add(criarColuna(i));
        }

        janela.add(quadro);
        janela.setVisible(true);
    }
}