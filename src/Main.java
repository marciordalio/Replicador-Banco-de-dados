import javax.swing.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Main extends JFrame {

    public Main(){
        setTitle("SISTEMA DE REPLICACAO DE DADOS");
        setSize(1000,700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        desktopPane = new JDesktopPane();
        setContentPane(desktopPane);


        //menu sistema
        JMenu menuSistema = new JMenu("Sistema");

        JMenuItem itemExec = new JMenuItem("Executar replicação");
        itemExec.addActionListener(e-> {


        });
        menuSistema.add(itemExec);

        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e-> {
            if (conn != null) {
                try {
                    conn.close();
                    System.exit(0);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });
        menuSistema.add(itemSair);


        //menu cadastro
        JMenu menuCadastro = new JMenu("Cadastro");

        JMenuItem itemProcesso = new JMenuItem("Processos");
        itemProcesso.addActionListener(e-> {


        });
        menuCadastro.add(itemProcesso);


        JMenuItem itemProcessoTabela = new JMenuItem("Processos x Tabela");
        itemProcessoTabela.addActionListener(e-> {


        });
        menuCadastro.add(itemProcessoTabela);

        JMenuItem itemdirecao = new JMenuItem("Direção");
        itemdirecao.addActionListener(e-> {


        });
        menuCadastro.add(itemdirecao);


        JMenuBar menuBar = new JMenuBar();
        menuBar.add(menuSistema);
        menuBar.add(menuCadastro);
        setJMenuBar(menuBar);

    }

    private JDesktopPane desktopPane;
    private static Connection conn;

    public static void main (String[] args){

        //conecta ao banco
        try {
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5430/postgres", "postgres", "admin");
            SwingUtilities.invokeLater(
                    ()-> new Main().setVisible(true));

            if (conn != null){
                JOptionPane.showMessageDialog(null, "Conctado");
            }
            //SwingUtilities.invokeLater(() -> new Main());
        }catch (Exception e){
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Não foi possivel conectar ao banco de dados. ");
            System.exit(0);
        }

        //se conn nao for null conectado com sucesso

    }
}
