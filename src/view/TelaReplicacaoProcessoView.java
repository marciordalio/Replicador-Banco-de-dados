package view;

import database.dao.ReplicacaoProcesoDAO;
import database.model.TB_REPLICACAO_PROCESSO;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;

public class TelaReplicacaoProcessoView extends JFrame{

    private enum ModoTela {NENHUM, INSERT, UPDATE}
    private TelaReplicacaoProcessoView.ModoTela modoTela = ModoTela.NENHUM;

    private Connection connection;
    private final ReplicacaoProcesoDAO dao;

    private JTextField txfId;
    private JTextField txProcesso;
    private JTextField txfDescricao;
    private JCheckBox chkHabilitado;

    private JButton btnSalvar;
    private JButton btnAdicionar;
    private JButton btnBuscar;
    private JButton btnExcluir;

    public TelaReplicacaoProcessoView(ReplicacaoProcesoDAO dao, Connection connection) throws SQLException {
        this.dao = new ReplicacaoProcesoDAO(connection);
        this.connection = connection;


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

        txfId.setEnabled(false);
        txProcesso.setEnabled(false);
        txProcesso.setEnabled(false);
        chkHabilitado.setEnabled(false);
        btnSalvar.setEnabled(false);
        btnExcluir.setEnabled(false);

        btnAdicionar.addActionListener(e -> {
            modoTela = ModoTela.INSERT;

            txfId.setText("");
            txProcesso.setText("");
            txfDescricao.setText("");
            chkHabilitado.setSelected(true);

            txfId.setEnabled(true);
            txProcesso.setEnabled(true);
            txProcesso.setEnabled(true);
            chkHabilitado.setEnabled(true);
            btnSalvar.setEnabled(true);
            btnExcluir.setEnabled(true);

        });

        btnSalvar.addActionListener(e-> {
            try {
                if (txProcesso.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Informe o PROCESSO");
                    return;
                }

                TB_REPLICACAO_PROCESSO tbReplicacaoProcesso = new TB_REPLICACAO_PROCESSO();
                tbReplicacaoProcesso.setProcesso(txProcesso.getText().trim());
                tbReplicacaoProcesso.setDescricao(txfDescricao.getText().trim());
                tbReplicacaoProcesso.setHabilitado(chkHabilitado.isSelected());

                if (modoTela == ModoTela.INSERT) {
                    dao.insert(tbReplicacaoProcesso);
                    JOptionPane.showMessageDialog(null,"Processo Cadastrado");

                } else if (modoTela == ModoTela.UPDATE){
                    if (txfId.getText().isEmpty()){
                        JOptionPane.showMessageDialog(this, "ID não cadastrado");
                        return;
                    }
                    tbReplicacaoProcesso.setId(Long.parseLong(txfId.getText()));
                    dao.update(tbReplicacaoProcesso);
                    JOptionPane.showMessageDialog(null, "Processo atualizado");

                }else {
                    JOptionPane.showMessageDialog(null, "Clique em adiconar ou buscar antes"); // here
                }

                txfId.setEnabled(false);
                txProcesso.setEnabled(false);
                txProcesso.setEnabled(false);
                chkHabilitado.setEnabled(false);
                btnSalvar.setEnabled(false);


            }catch (Exception ex){
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null,"Erro ao Salvar" + ex.getMessage());
            }

        });

        btnExcluir.addActionListener(e -> {
            try {
                if (txfId.getText().isEmpty()){
                    JOptionPane.showMessageDialog(this, "ID não carregado para exclusão");
                    return;
                }

                int op = JOptionPane.showConfirmDialog(this, "Deseja realmente excluir o registro", "Ecluir", JOptionPane.YES_OPTION);
                if (op != JOptionPane.YES_OPTION) return;

                int id = Integer.parseInt(txfId.getText());
                dao.delete(id);
                JOptionPane.showMessageDialog(this, "Excluido com sucesso");

                txfId.setText("");
                txProcesso.setText("");
                txfDescricao.setText("");
                chkHabilitado.setSelected(false);

                txfId.setEnabled(false);
                txProcesso.setEnabled(false);
                txProcesso.setEnabled(false);
                chkHabilitado.setEnabled(false);
                btnSalvar.setEnabled(false);
                btnExcluir.setEnabled(false);


            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro ao excluir");
            }
        });

        btnBuscar.addActionListener(e-> {

            try {
                ConsultaProcessoDialog dialog = new ConsultaProcessoDialog(this, dao);
                dialog.setVisible(true);

                TB_REPLICACAO_PROCESSO selecionado = dialog.getSelecionado();
                if (selecionado == null) return;

                ModoTela modoTela = ModoTela.UPDATE;
                txfId.setText(String.valueOf(selecionado.getId()));
                txProcesso.setText(String.valueOf(selecionado.getProcesso()));
                txfDescricao.setText(String.valueOf(selecionado.getDescricao()));
                chkHabilitado.setSelected((selecionado.isHabilitado()));


                txfId.setEnabled(true);
                txProcesso.setEnabled(true);
                chkHabilitado.setEnabled(true);
                btnSalvar.setEnabled(true);
                btnExcluir.setEnabled(true);

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Erro ao consultaar registro" + ex.getMessage());
            }


        });

    }

}
