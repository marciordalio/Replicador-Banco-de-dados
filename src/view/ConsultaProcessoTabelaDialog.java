package view;

import database.dao.ReplicaProcessoTabelaDAO;
import database.model.TB_REPLICACAO_PROCESSO_TABELA;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.sql.SQLException;
import java.util.List;

public class ConsultaProcessoTabelaDialog extends JDialog {

    private JTable table;
    private JButton btSelecionar;
    private JButton btCancelar;

    private TB_REPLICACAO_PROCESSO_TABELA selecionado;

    public ConsultaProcessoTabelaDialog(JFrame parent, ReplicaProcessoTabelaDAO dao) throws SQLException {
        super(parent, "Consulta de Processo Tabela", true);
        setSize(700, 400);
        setLocationRelativeTo(parent);
        setResizable(false);
        setLayout(null);

        List<TB_REPLICACAO_PROCESSO_TABELA> lista = dao.selectAll();

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("PROCESSO_ID");
        model.addColumn("TABELA_ORIGEM");
        model.addColumn("TABELA_DESTINO");
        model.addColumn("ORDEM");
        model.addColumn("DS_WHERE");
        model.addColumn("HABILITADO");

        for (TB_REPLICACAO_PROCESSO_TABELA tb : lista) {
            model.addRow(new Object[]{
                tb.getId(),
                tb.getProcesso(),
                tb.getTabela_origem(),
                tb.getTabela_destino(),
                tb.getOrdem(),
                tb.getDs_where(),
                tb.isHablitado()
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

            selecionado = lista.get(row);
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

    public TB_REPLICACAO_PROCESSO_TABELA getSelecionado() {
        return selecionado;
    }
}
