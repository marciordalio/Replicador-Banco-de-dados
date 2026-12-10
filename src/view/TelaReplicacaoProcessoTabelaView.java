package view;

import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;

public class TelaReplicacaoProcessoTabelaView extends JFrame {

    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_PROCESSO> cbProcesso;
    private JTextField txTAbelaOrigem;
    private JTextField txTabelaDestino;
    private JTextField txOrdem;
    private JCheckBox habilitado;
    private JTextArea txWhere;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;


    public TelaReplicacaoProcessoTabelaView() {

        setTitle("Cadastro de Tabela Processo");
        setSize(640, 420);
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

        btnBuscar.setBounds(10,340,145,30);
        btnAdicionar.setBounds(165,340,145,30);
        btnSalvar.setBounds(320,340,145,30);
        btnExcluir.setBounds(475,340,145,30);

        penel.add(btnSalvar);
        penel.add(btnAdicionar);
        penel.add(btnBuscar);
        penel.add(btnExcluir);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(10,20,120,25);
        txfId = new JTextField();
        txfId.setEditable(true);
        txfId.setBounds(140,20,460,25);
        penel.add(lblId);
        penel.add(txfId);

        JLabel lblCbProcesso = new JLabel("PROCESSO");
        lblCbProcesso.setBounds(10,60,120,25);
        cbProcesso = new JComboBox<>();
        cbProcesso.setEditable(true);
        cbProcesso.setBounds(140,60,460,25);
        penel.add(lblCbProcesso);
        penel.add(cbProcesso);

        JLabel lblTabelaOrigem = new JLabel("TABELA_ORIGEM");
        lblTabelaOrigem.setBounds(10,100,120,25);
        txTAbelaOrigem = new JTextField();
        txTAbelaOrigem.setEditable(true);
        txTAbelaOrigem.setBounds(140,100,460,25);
        penel.add(lblTabelaOrigem);
        penel.add(txTAbelaOrigem);

        JLabel lblDescricao = new JLabel("TABELA_DESTINO");
        lblDescricao.setBounds(10,140,120,25);
        txTabelaDestino = new JTextField();
        txTabelaDestino.setEditable(true);
        txTabelaDestino.setBounds(140,140,460,25);
        penel.add(lblDescricao);
        penel.add(txTabelaDestino);

        JLabel lblOrdem = new JLabel("ORDEM");
        lblOrdem.setBounds(10,180,120,25);
        txOrdem = new JTextField();
        txOrdem.setEditable(true);
        txOrdem.setBounds(140,180,460,25);
        penel.add(lblOrdem);
        penel.add(txOrdem);

        JLabel lblWhere = new JLabel("DS_WHERE");
        lblWhere.setBounds(10,220,120,25);
        txWhere = new JTextArea();
        txWhere.setEditable(true);
        txWhere.setBounds(140,220,460,60);
        penel.add(lblWhere);
        penel.add(txWhere);

        habilitado = new JCheckBox("HABILITADO");
        habilitado.setBounds(140,290,160,25);
        penel.add(habilitado);


    }

    public static void main (String[] args){
        SwingUtilities.invokeLater(() -> new
                TelaReplicacaoProcessoTabelaView().setVisible(true));

    }

}
