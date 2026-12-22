package view;

import database.dao.ReplicacaoDirecaoDAO;
import database.dao.ReplicacaoProcesoDAO;
import database.model.TB_REPLICACAO_DIRECAO;
import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TelaReplicacaoDirecaoView extends JFrame {

    private enum ModoTela {NENHUM, INSERT, UPDATE}
    private TelaReplicacaoDirecaoView.ModoTela modoTela = TelaReplicacaoDirecaoView.ModoTela.NENHUM;

    private Connection connection;
    private ReplicacaoDirecaoDAO replicacaoDirecaoDAO;
    private ReplicacaoProcesoDAO replicacaoProcesoDAO;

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


    public TelaReplicacaoDirecaoView(Connection conn) throws SQLException {

        this.connection = conn;
        this.replicacaoDirecaoDAO = new ReplicacaoDirecaoDAO(conn);
        this.replicacaoProcesoDAO = new ReplicacaoProcesoDAO(conn);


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

        cbProcesso.removeAll();
        List<TB_REPLICACAO_PROCESSO> tbReplicacaoDirecaoList = replicacaoProcesoDAO .selectAll();
        for (TB_REPLICACAO_PROCESSO tb : tbReplicacaoDirecaoList){
            cbProcesso.addItem(tb);
        }


        txfId.setText("");
        txDirecao_origem.setText("");
        txDirecaoDestino.setText("");
        txUsuarioOrigem.setText("");
        txUsuarioDestino.setText("");
        txSenhaOriem.setText("");
        txSenhaDestino.setText("");

        txfId.setEnabled(false);
        txDirecao_origem.setEnabled(false);
        txDirecaoDestino.setEnabled(false);
        txUsuarioOrigem.setEnabled(false);
        txUsuarioDestino.setEnabled(false);
        txSenhaOriem.setEnabled(false);
        txSenhaDestino.setEnabled(false);
        habilitado.setEnabled(false);
        btnSalvar.setEnabled(false);
        btnExcluir.setEnabled(false);

        btnBuscar.addActionListener(e -> {

            try {
                ConsultaDirecaoDialog dialog = new ConsultaDirecaoDialog(this, replicacaoDirecaoDAO);
                dialog.setVisible(true);

                TB_REPLICACAO_DIRECAO selecionado = dialog.getSelecionado();
                if (selecionado == null) return;

                txfId.setText(String.valueOf(selecionado.getId()));
                txDirecao_origem.setText(selecionado.getDirecao_origem());
                txDirecaoDestino.setText(selecionado.getDirecao_destino());
                txUsuarioOrigem.setText(selecionado.getUsuario_origem());
                txUsuarioDestino.setText(selecionado.getUsuario_destino());
                txSenhaOriem.setText(selecionado.getSenha_origem());
                txSenhaDestino.setText(selecionado.getSenha_destino());
                habilitado.setSelected(selecionado.isHabilitado());

                long id = selecionado.getProcessoId();
                for (int i = 0; i < cbProcesso.getItemCount(); i++){
                    TB_REPLICACAO_PROCESSO item = cbProcesso.getItemAt(i);
                    if (item.getId() == id){
                        cbProcesso.setSelectedIndex(i);
                    }
                }

                modoTela = ModoTela.UPDATE;

                txfId.setEnabled(true);
                txDirecao_origem.setEnabled(true);
                txDirecaoDestino.setEnabled(true);
                txUsuarioOrigem.setEnabled(true);
                txUsuarioDestino.setEnabled(true);
                txSenhaOriem.setEnabled(true);
                txSenhaDestino.setEnabled(true);
                habilitado.setEnabled(true);
                btnSalvar.setEnabled(true);
                btnExcluir.setEnabled(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao consultar registro: " + ex.getMessage());
            }
        });

        btnAdicionar.addActionListener(actionEvent -> { //quando acionar limpa e habilita campos
            modoTela =ModoTela.INSERT;
            txfId.setText("");

            if (cbProcesso.getItemCount() > 0) {
                cbProcesso.setSelectedIndex(0);
            }
            habilitado.setSelected(true);

            txDirecao_origem.setText("");
            txUsuarioOrigem.setText("");
            txSenhaOriem.setText("");

            txUsuarioDestino.setText("");
            txDirecaoDestino.setText("");
            txSenhaDestino.setText("");

            cbProcesso.setEnabled(true);
            habilitado.setEnabled(true);


            txfId.setEnabled(true);
            txDirecao_origem.setEnabled(true);
            txDirecaoDestino.setEnabled(true);
            txUsuarioOrigem.setEnabled(true);
            txUsuarioDestino.setEnabled(true);
            txSenhaOriem.setEnabled(true);
            txSenhaDestino.setEnabled(true);

            btnExcluir.setEnabled(true);
            btnSalvar.setEnabled(true);
        });

        btnSalvar.addActionListener(actionEvent -> {
            try {

                if (cbProcesso.getSelectedItem() == null){
                    JOptionPane.showMessageDialog(this, "Informe o PROCESSO");
                }

                if (txDirecao_origem.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe a ORIGEM");
                    return;
                }

                if (txDirecaoDestino.getText().trim().isEmpty()){
                    JOptionPane.showMessageDialog(this, "Informe a DESTINO");
                }

                if (txUsuarioOrigem.getText().trim().isBlank()){
                    JOptionPane.showMessageDialog(this, "Informe o USUARO ORIGEM");
                }

                if (txUsuarioDestino.getText().trim().isBlank()){
                    JOptionPane.showMessageDialog(this, "Informe o USUARO DESTINO");
                }

                if (txSenhaOriem.getText().trim().isBlank()){
                    JOptionPane.showMessageDialog(this, "Informe  a SENHA ORIGEM");
                }

                if (txSenhaDestino.getText().trim().isBlank()){
                    JOptionPane.showMessageDialog(this, "Informe a SENHA DESTINO");
                }

                TB_REPLICACAO_PROCESSO psel = (TB_REPLICACAO_PROCESSO) cbProcesso.getSelectedItem();

                TB_REPLICACAO_DIRECAO tb = new TB_REPLICACAO_DIRECAO();

                tb.setProcessoId(Long.parseLong(psel.getProcesso()));
                tb.setHabilitado(habilitado.isSelected());
                tb.setDirecao_origem(txDirecao_origem.getText().trim());
                tb.setDirecao_destino(txDirecaoDestino.getText().trim());
                tb.setUsuario_origem(txUsuarioOrigem.getText().trim());
                tb.setUsuario_destino(txUsuarioDestino.getText().trim());
                tb.setSenha_destino(txSenhaDestino.getText().trim());
                tb.setSenha_origem(txSenhaOriem.getText().trim());
                tb.setDs_where(txWhere.getText());


                if (modoTela == ModoTela.INSERT){
                    replicacaoDirecaoDAO.insert(tb);
                    JOptionPane.showMessageDialog(this, "Direcao Cadastrada");
                } else if (modoTela == ModoTela.UPDATE){
                    if (txfId == null){
                        JOptionPane.showMessageDialog(this, "Infomre um ID");
                        return;
                    }
                    replicacaoDirecaoDAO.update(tb);
                    JOptionPane.showMessageDialog(this, "ID Atualizado com sucesso");
                }else {
                    JOptionPane.showMessageDialog(this, "Clique em ADICIONAR ou BUSCAR antes de salvar");
                }

                modoTela = ModoTela.NENHUM;
                txfId.setEnabled(false);
                txDirecao_origem.setEnabled(false);
                txDirecaoDestino.setEnabled(false);
                txUsuarioOrigem.setEnabled(false);
                txUsuarioDestino.setEnabled(false);
                txSenhaOriem.setEnabled(false);
                txSenhaDestino.setEnabled(false);
                habilitado.setEnabled(false);
                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao salvar: " + e.getMessage());
            }
        });

        btnExcluir.addActionListener(actionEvent -> {

            try {
                if (txfId.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this, "ID não carregado para a exclusão");
                    return;
                }

                int op = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir o registro", "Ecluir", JOptionPane.YES_NO_OPTION);
                if (op != JOptionPane.YES_OPTION) return;

                int id = Integer.parseInt(txfId.getText());
                replicacaoDirecaoDAO.delete(id);
                JOptionPane.showMessageDialog(this, "Direção Excluido com sucesso");

                txfId.setText("");
                txDirecao_origem.setText("");
                txDirecaoDestino.setText("");
                txUsuarioOrigem.setText("");
                txUsuarioDestino.setText("");
                txSenhaOriem.setText("");
                txSenhaDestino.setText("");

                txfId.setEnabled(false);
                txDirecao_origem.setEnabled(false);
                txDirecaoDestino.setEnabled(false);
                txUsuarioOrigem.setEnabled(false);
                txUsuarioDestino.setEnabled(false);
                txSenhaOriem.setEnabled(false);
                txSenhaDestino.setEnabled(false);
                habilitado.setEnabled(false);
                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);


            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ");
            }

        });

    }


}
