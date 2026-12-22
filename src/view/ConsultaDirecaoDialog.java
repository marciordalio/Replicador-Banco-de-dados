package view;

import database.dao.ReplicacaoDirecaoDAO;
import database.model.TB_REPLICACAO_DIRECAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;

public class ConsultaDirecaoDialog extends JDialog {

    private JTable table;
    private JButton btSelecionar;
    private JButton btCancelar;

    private TB_REPLICACAO_DIRECAO selecionado;

    public ConsultaDirecaoDialog(JFrame parent, ReplicacaoDirecaoDAO dao) throws SQLException {
        super(parent, "Consulta de Direção", true);
        setSize(700, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(null);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("PROCESSO_ID");
        model.addColumn("DIRECAO_ORIGEM");
        model.addColumn("DIRECAO_DESTINO");
        model.addColumn("USUARIO_ORIGEM");
        model.addColumn("USUARIO_DESTINO");
        model.addColumn("HABILITADO");

        for (TB_REPLICACAO_DIRECAO d : dao.selectAll()) {
            model.addRow(new Object[]{
                d.getId(),
                d.getProcessoId(),
                d.getDirecao_origem(),
                d.getDirecao_destino(),
                d.getUsuario_origem(),
                d.getUsuario_destino(),
                d.isHabilitado()
            });
        }

        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 10, 680, 300);
        add(scrollPane);

        btSelecionar = new JButton("SELECIONAR");
        btSelecionar.setBounds(10, 320, 140, 30);
        add(btSelecionar);

        btCancelar = new JButton("CANCELAR");
        btCancelar.setBounds(170, 320, 140, 30);
        add(btCancelar);

        btCancelar.addActionListener(e -> {
            selecionado = null;
            dispose();
        });

        btSelecionar.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Selecione um registro");
                return;
            }

            TB_REPLICACAO_DIRECAO d = new TB_REPLICACAO_DIRECAO();
            d.setId(Long.parseLong(table.getValueAt(row, 0).toString()));
            d.setProcessoId(Long.parseLong(table.getValueAt(row, 1).toString()));
            d.setDirecao_origem(table.getValueAt(row, 2).toString());
            d.setDirecao_destino(table.getValueAt(row, 3).toString());
            d.setUsuario_origem(table.getValueAt(row, 4).toString());
            d.setUsuario_destino(table.getValueAt(row, 5).toString());
            d.setHabilitado(Boolean.parseBoolean(table.getValueAt(row, 6).toString()));
            selecionado = d;
            dispose();
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    btSelecionar.doClick();
                }
            }
        });
    }

    public TB_REPLICACAO_DIRECAO getSelecionado() {
        return selecionado;
    }
}
