package view;

import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;

public class TelaReplicacaoDirecaoView extends JFrame {

    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_PROCESSO> cbProcesso;
    private JTextField txDirecao_origem;
    private JTextField txDirecaoDestino;
    private JTextField txUsuarioOrigem;
    private JTextField txUsuarioDestino;
    private JTextField txSenhaOriem;
    private JTextField txSenhaDestino;
    private JCheckBox habilitado;
    private JTextArea txWhere;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;


    public TelaReplicacaoDirecaoView() {

        setTitle("Cadastro de Direcao");
        setSize(640, 470);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);

        JPanel penel = new JPanel();
        penel.setLayout(null);
        setContentPane(penel);

        btnSalvar = new JButton("SALVAR");
        btnAdicionar = new JButton("ADICIONAR");
        btnBuscar = new JButton("BUSCAR");
        btnExcluir = new JButton("EXCLUIR");

        btnBuscar.setBounds(10,390,145,30);
        btnAdicionar.setBounds(165,390,145,30);
        btnSalvar.setBounds(320,390,145,30);
        btnExcluir.setBounds(475,390,145,30);

        penel.add(btnSalvar);
        penel.add(btnAdicionar);
        penel.add(btnBuscar);
        penel.add(btnExcluir);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(10,20,140,25);
        txfId = new JTextField();
        txfId.setEditable(true);
        txfId.setBounds(160,20,450,25);
        penel.add(lblId);
        penel.add(txfId);

        JLabel lblCbProcesso = new JLabel("PROCESSO");
        lblCbProcesso.setBounds(10,60,140,25);
        cbProcesso = new JComboBox<>();
        cbProcesso.setBounds(160,60,450,25);
        penel.add(lblCbProcesso);
        penel.add(cbProcesso);

        JLabel lblDirecaoOrigem = new JLabel("DIRECAO_ORIGEM");
        lblDirecaoOrigem.setBounds(10,100,140,25);
        txDirecao_origem = new JTextField();
        txDirecao_origem.setEditable(true);
        txDirecao_origem.setBounds(160,100,450,25);
        penel.add(lblDirecaoOrigem);
        penel.add(txDirecao_origem);

        JLabel lblDirecaoDestino = new JLabel("DIRECAO_DESTINO");
        lblDirecaoDestino.setBounds(10,140,140,25);
        txDirecaoDestino = new JTextField();
        txDirecaoDestino.setEditable(true);
        txDirecaoDestino.setBounds(160,140,450,25);
        penel.add(lblDirecaoDestino);
        penel.add(txDirecaoDestino);

        JLabel lblUsuarioOrigem = new JLabel("USUARIO_ORIGEM");
        lblUsuarioOrigem.setBounds(10,180,140,25);
        txUsuarioOrigem = new JTextField();
        txUsuarioOrigem.setEditable(true);
        txUsuarioOrigem.setBounds(160,180,450,25);
        penel.add(lblUsuarioOrigem);
        penel.add(txUsuarioOrigem);

        JLabel lblUsuarioDestino = new JLabel("USUARIO_DESTINO");
        lblUsuarioDestino.setBounds(10,220,140,25);
        txUsuarioDestino = new JTextField();
        txUsuarioDestino.setEditable(true);
        txUsuarioDestino.setBounds(160,220,450,25);
        penel.add(lblUsuarioDestino);
        penel.add(txUsuarioDestino);

        JLabel lblTxSenhaOrigem = new JLabel("SENHA_ORIGEM");
        lblTxSenhaOrigem.setBounds(10,260,140,25);
        txSenhaOriem = new JTextField();
        txSenhaOriem.setEditable(true);
        txSenhaOriem.setBounds(160,260,450,25);
        penel.add(lblTxSenhaOrigem);
        penel.add(txSenhaOriem);

        JLabel lblTxSenhaDestino = new JLabel("SENHA_DESTINO");
        lblTxSenhaDestino.setBounds(10,300,140,25);
        txSenhaDestino = new JTextField();
        txSenhaDestino.setEditable(true);
        txSenhaDestino.setBounds(160,300,450,25);
        penel.add(lblTxSenhaDestino);
        penel.add(txSenhaDestino);

        habilitado = new JCheckBox("HABILITADO");
        habilitado.setBounds(160,345,160,25);
        penel.add(habilitado);

    }

    public static void main (String[] args){
        SwingUtilities.invokeLater(() -> new
                TelaReplicacaoDirecaoView().setVisible(true));

    }

}
