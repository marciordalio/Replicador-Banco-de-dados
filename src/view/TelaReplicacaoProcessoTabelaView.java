package view;

import database.dao.ReplicaProcessoTabelaDAO;
import database.dao.ReplicacaoProcesoDAO;
import database.model.TB_REPLICACAO_PROCESSO;
import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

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

    private enum ModoTela {NENHUM, INSERT, UPDATE};
    private TelaReplicacaoProcessoTabelaView.ModoTela modoTela = ModoTela.NENHUM;
    private ReplicacaoProcesoDAO replicacaoProcesoDAO;
    private ReplicaProcessoTabelaDAO replicaProcessoTabelaDAO;

    public TelaReplicacaoProcessoTabelaView(ReplicaProcessoTabelaDAO dao) throws SQLException {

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

        cbProcesso.removeAll();
        List<TB_REPLICACAO_PROCESSO> replicacaoProcessos = replicacaoProcesoDAO.selectAll();
        for (TB_REPLICACAO_PROCESSO tb : replicacaoProcessos){
            cbProcesso.addItem(tb);
        }

        btnAdicionar.addActionListener(actionEvent -> {

            modoTela = ModoTela.INSERT;

            if (cbProcesso.getItemCount() > 0){
                cbProcesso.setSelectedIndex(0);
            }

            txfId.setText("");
            txOrdem.setText("");
            txWhere.setText("");
            txTabelaDestino.setText("");
            txTAbelaOrigem.setText("");

            txfId.setEnabled(true);
            txOrdem.setEnabled(true);
            txWhere.setEnabled(true);
            txTabelaDestino.setEnabled(true);
            txTAbelaOrigem.setEnabled(true);


            btnSalvar.setEnabled(true);
            btnExcluir.setEnabled(false);

        });

        btnSalvar.addActionListener(actionEvent -> {

            if (cbProcesso.getSelectedItem() == null){
                JOptionPane.showMessageDialog(this, "Selecione um PROCESSO");
                return;
            }

            if (txTAbelaOrigem.getText().trim().isEmpty() || txTabelaDestino.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "Informe a TABELA_ORIGEM e TABELA_DESTINO");
                return;
            }

            if (txOrdem.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "Informe a ORDEM");
                return;
            }

            int ordem;

            try {
                ordem = Integer.parseInt(txOrdem.getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,"ORDEM deve ser um numero");
                return;
            }

            TB_REPLICACAO_PROCESSO_TABELA tb = (TB_REPLICACAO_PROCESSO_TABELA) cbProcesso.getSelectedItem();

            TB_REPLICACAO_PROCESSO_TABELA tb_replicacao_processo_tabela = new TB_REPLICACAO_PROCESSO_TABELA();
            tb_replicacao_processo_tabela.setProcesso(tb.getProcesso());
            tb_replicacao_processo_tabela.setTabela_origem(txTAbelaOrigem.getText().trim());
            tb_replicacao_processo_tabela.setTabela_destino(txTabelaDestino.getText().trim());
            tb_replicacao_processo_tabela.setOrdem(ordem);
            tb_replicacao_processo_tabela.setDs_where(txWhere.getText());
            tb_replicacao_processo_tabela.setHablitado(habilitado.isSelected());

            if (modoTela == ModoTela.INSERT){
                try {
                    replicaProcessoTabelaDAO.insert(tb_replicacao_processo_tabela);
                    JOptionPane.showMessageDialog(this, "Inserido com sucesso");
                } catch (SQLException e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Erro ao inserir: " + e.getMessage());                }
            } else if (modoTela ==ModoTela.UPDATE) {

                if (txfId.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "ID não carreado para update");
                    return;
                }

                try {
                    tb_replicacao_processo_tabela.setId(Integer.parseInt(txfId.getText().trim()));
                    dao.update(tb_replicacao_processo_tabela);
                } catch (Exception e) {
                    e.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Erro ao inserir: " + e.getMessage());
                }

            }else {
                JOptionPane.showMessageDialog(this, "Clique em ADICIONAR ou BUSCAR antes de salvar");
            }
        });


        btnBuscar.addActionListener(e -> {
                try {
                    ConsultaProcessoTabelaDialog dialog = new ConsultaProcessoTabelaDialog(this, dao);
                    dialog.setVisible(true);

                    TB_REPLICACAO_PROCESSO_TABELA selecionado = dialog.getSelecionado();
                    if (selecionado == null) return;

                    TelaReplicacaoProcessoTabelaView.ModoTela modoTela = TelaReplicacaoProcessoTabelaView.ModoTela.UPDATE;
                    txfId.setText(String.valueOf(selecionado.getId()));
                    if (selecionado.getProcesso() != null) {
                        cbProcesso.setSelectedItem(selecionado.getProcesso());
                    }
                    txTAbelaOrigem.setText(String.valueOf(selecionado.getTabela_origem()));
                    txTabelaDestino.setText(String.valueOf(selecionado.getTabela_destino()));
                    txOrdem.setText(String.valueOf(selecionado.getOrdem()));
                    habilitado.setSelected((selecionado.isHablitado()));
                    txWhere.setText(selecionado.getDs_where());


                    txfId.setEnabled(true);
                    cbProcesso.setEnabled(true);
                    txTAbelaOrigem.setEnabled(true);
                    txTabelaDestino.setEnabled(true);
                    txOrdem.setEnabled(true);
                    habilitado.setEnabled(true);
                    txWhere.setEnabled(true);
                    btnSalvar.setEnabled(true);
                    btnExcluir.setEnabled(true);

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Erro ao consultaar registro" + ex.getMessage());
                }

            });

        btnExcluir.addActionListener(actionEvent -> {
            if (txfId.getText().trim().isEmpty()){
                JOptionPane.showMessageDialog(this, "ID não carreado para update");
                return;
            }

            int op = JOptionPane.showConfirmDialog(this, "Confirmar exclusão?", "Excluir", JOptionPane.YES_NO_OPTION);

            if (op != JOptionPane.YES_OPTION){
                return;
            }

            try {
                dao.delete(Integer.parseInt(txfId.getText().trim()));
            } catch (SQLException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao consultaar registro" + e.getMessage());
            }

        });
        }
    }
