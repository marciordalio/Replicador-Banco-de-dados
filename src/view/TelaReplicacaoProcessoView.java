package view;

import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;

public class TelaReplicacaoProcessoView extends JFrame{
    private JTextField txfId;
    private JComboBox<TB_REPLICACAO_PROCESSO> cbProcesso;
    private JTextField txProcesso;
    private JTextField txfDescricao;
    private JCheckBox chkHabilitado;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    public TelaReplicacaoProcessoView() {
        setTitle("Cadastro de Processo");
        setSize(640, 270);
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

        btnBuscar.setBounds(10,190,145,30);
        btnAdicionar.setBounds(165,190,145,30);
        btnSalvar.setBounds(320,190,145,30);
        btnExcluir.setBounds(475,190,145,30);

        penel.add(btnSalvar);
        penel.add(btnAdicionar);
        penel.add(btnBuscar);
        penel.add(btnExcluir);

        JLabel lblId = new JLabel("ID");
        lblId.setBounds(10,20,90,25);
        txfId = new JTextField();
        txfId.setEditable(true);
        txfId.setBounds(100,20,490,25);
        penel.add(lblId);
        penel.add(txfId);

        JLabel lblCbProcesso = new JLabel("PROCESSO");
        lblCbProcesso.setBounds(10,20,120,25);
        cbProcesso = new JComboBox<>();
        cbProcesso.setEditable(true);
        cbProcesso.setBounds(140,20,460,25);
        penel.add(lblCbProcesso);
        penel.add(cbProcesso);

        JLabel lblProcesso = new JLabel("PROCESSO");
        lblProcesso.setBounds(10,60,90,25);
        txProcesso = new JTextField();
        txProcesso.setEditable(true);
        txProcesso.setBounds(100,60,490,25);
        penel.add(lblProcesso);
        penel.add(txProcesso);

        JLabel lblDescricao = new JLabel("DESCRICAO");
        lblDescricao.setBounds(10,100,90,25);
        txfDescricao = new JTextField();
        txfDescricao.setEditable(true);
        txfDescricao.setBounds(100,100,490,25);
        penel.add(lblDescricao);
        penel.add(txfDescricao);


        chkHabilitado = new JCheckBox("HABILITADO");
        chkHabilitado.setBounds(140,250,160,25);
        penel.add(chkHabilitado);


    }

        public static void main (String[] args){
            SwingUtilities.invokeLater(() -> new
                    TelaReplicacaoProcessoView().setVisible(true));

    }
}
