// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.io.File;
import java.util.Arrays;
import java.util.Set;
import java.util.Vector;
import javax.swing.GroupLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.LayoutStyle;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;

public class gmt
extends JInternalFrame {
    private static final String htc = hip.igT + "worldbuilder/" + "icons" + "/" + "ai" + "/";
    private static final SFChatEntryConfigTextTemplate[] htd = new SFChatEntryConfigTextTemplate[0];
    private static final String hte = hip.igT + "xml-files/object/spawnpoint/";
    private SFChatEntryConfigTextTemplate[] htf = new SFChatEntryConfigTextTemplate[0];
    private boolean htg;
    private SFChatEntryConfigTextTemplate[] hth = new SFChatEntryConfigTextTemplate[0];
    private boolean hti;
    private SFChatEntryConfigTextTemplate[] htj = new SFChatEntryConfigTextTemplate[0];
    private boolean htk;
    private final exu htl;
    JTable htm;
    JMenuItem htn;
    JMenuItem hto;
    JTextField htp;
    JList htq;
    JMenuItem htr;
    JMenuItem hts;
    JMenuItem htt;
    JComboBox htu;
    JMenuItem htv;
    JButton cuy;
    JTable htw;
    JPopupMenu htx;
    JTable hty;
    JMenuItem htz;

    public static void main(String[] stringArray) {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        EventQueue.invokeLater(new erx());
    }

    public gmt() {
        try {
            ilh.bFV();
        }
        catch (iyg iyg2) {
            hpf.aP.error("Cannot load chatentryconfig.xml");
            System.exit(1);
        }
        this.hf();
        this.htl = new exu();
        this.htl.setLocationRelativeTo(this);
        this.htu.setSelectedItem((Object)SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING);
    }

    private void hf() {
        this.htx = new JPopupMenu();
        this.htn = new JMenuItem();
        this.htv = new JMenuItem();
        this.hto = new JMenuItem();
        JScrollPane jScrollPane = new JScrollPane();
        this.htq = new JList();
        this.htu = new JComboBox();
        JSplitPane jSplitPane = new JSplitPane();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.hty = new JTable();
        JScrollPane jScrollPane3 = new JScrollPane();
        this.htw = new JTable();
        this.cuy = new JButton();
        this.htp = new JTextField();
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu();
        this.hts = new JMenuItem();
        this.htr = new JMenuItem();
        this.htt = new JMenuItem();
        JMenu jMenu2 = new JMenu();
        this.htz = new JMenuItem();
        fcy fcy2 = new fcy(this);
        this.htn.setText("Add Utterance");
        this.htx.add(this.htn);
        this.htn.addActionListener(fcy2);
        this.htv.setText("Remove Selected Utterance(s)");
        this.htx.add(this.htv);
        this.htv.addActionListener(fcy2);
        this.htx.addSeparator();
        this.hto.setText("Close");
        this.htx.add(this.hto);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setDefaultCloseOperation(1);
        this.setTitle("AI Notification Tool - God Edition");
        this.htq.addListSelectionListener(fcy2);
        jScrollPane.setViewportView(this.htq);
        for (SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType : SFChatConstants$ChatNotificationType.values()) {
            if (!sFChatConstants$ChatNotificationType.name().contains("_AI_") || sFChatConstants$ChatNotificationType.name().contains("_SYSTEM")) continue;
            this.htu.addItem(sFChatConstants$ChatNotificationType);
        }
        this.htu.addItemListener(fcy2);
        jSplitPane.setDividerLocation(190);
        jSplitPane.setOrientation(0);
        this.hty.setModel(new erw(this, new String[][]{null}, new String[]{"Utterances"}));
        this.hty.setColumnSelectionAllowed(true);
        this.hty.getTableHeader().setReorderingAllowed(false);
        this.hty.addMouseListener(fcy2);
        this.hty.addPropertyChangeListener(fcy2);
        this.hty.setEnabled(false);
        jScrollPane2.setViewportView(this.hty);
        this.hty.getColumnModel().getSelectionModel().setSelectionMode(0);
        jSplitPane.setTopComponent(jScrollPane2);
        this.htw.setModel(new eru(this, new String[][]{null}, new String[]{"Utterances - Default"}));
        this.htw.setColumnSelectionAllowed(true);
        this.htw.getTableHeader().setReorderingAllowed(false);
        this.htw.addMouseListener(fcy2);
        this.htw.addPropertyChangeListener(fcy2);
        jScrollPane3.setViewportView(this.htw);
        this.htw.getColumnModel().getSelectionModel().setSelectionMode(0);
        jSplitPane.setRightComponent(jScrollPane3);
        this.cuy.setText("SAVE!");
        this.cuy.addActionListener(fcy2);
        this.htp.addActionListener(fcy2);
        jMenu.setText("Load");
        this.hts.setAccelerator(KeyStroke.getKeyStroke(77, 3));
        this.hts.setIcon(new ImageIcon(htc + "monster.png"));
        this.hts.setText("Monsters");
        this.hts.addActionListener(fcy2);
        jMenu.add(this.hts);
        this.htr.setAccelerator(KeyStroke.getKeyStroke(77, 10));
        this.htr.setIcon(new ImageIcon(htc + "mothership.png"));
        this.htr.setText("Monsters' Families");
        this.htr.addActionListener(fcy2);
        jMenu.add(this.htr);
        this.htt.setAccelerator(KeyStroke.getKeyStroke(83, 3));
        this.htt.setIcon(new ImageIcon(htc + "spawnpoint.png"));
        this.htt.setText("Spawnpoints");
        this.htt.addActionListener(fcy2);
        jMenu.add(this.htt);
        jMenuBar.add(jMenu);
        jMenu2.setText("Help");
        this.htz.setAccelerator(KeyStroke.getKeyStroke(86, 3));
        this.htz.setIcon(new ImageIcon(htc + "variable.png"));
        this.htz.setText("Variables List");
        this.htz.addActionListener(fcy2);
        jMenu2.add(this.htz);
        jMenuBar.add(jMenu2);
        this.setJMenuBar(jMenuBar);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cuy).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jScrollPane, -1, 157, Short.MAX_VALUE).addComponent(this.htp, GroupLayout.Alignment.TRAILING, -1, 157, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jSplitPane, 0, 0, Short.MAX_VALUE).addComponent(this.htu, 0, 344, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(jScrollPane, -1, 287, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.htp, -2, -1, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.htu, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jSplitPane, -1, 287, Short.MAX_VALUE))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cuy).addContainerGap()));
        this.pack();
    }

    private void a(dux dux2, fcv fcv2, Set set, boolean bl2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            if (dux2.d(fcv3) == null) {
                SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate;
                if (bl2) {
                    sFChatEntryConfigTextTemplate = new SFChatEntryConfigTextTemplate(dux2.f(fcv3).getName().toLowerCase());
                    set.add(sFChatEntryConfigTextTemplate);
                } else {
                    sFChatEntryConfigTextTemplate = new SFChatEntryConfigTextTemplate(fcv3.getName().toLowerCase());
                    set.add(sFChatEntryConfigTextTemplate);
                }
            } else {
                this.a(dux2, fcv3, set, bl2);
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    void cd(ActionEvent actionEvent) {
        ((DefaultTableModel)this.htm.getModel()).addRow(new Object[]{null});
        ((DefaultTableModel)this.htm.getModel()).fireTableDataChanged();
    }

    void ce(ActionEvent actionEvent) {
        if (actionEvent.getID() == 1001) {
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray;
            String string = this.htp.getText();
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray2 = new SFChatEntryConfigTextTemplate[]{};
            if (this.hti) {
                sFChatEntryConfigTextTemplateArray = this.hth;
            } else if (this.htk) {
                sFChatEntryConfigTextTemplateArray = this.htj;
            } else if (this.htg) {
                sFChatEntryConfigTextTemplateArray = this.htf;
            } else {
                return;
            }
            for (SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate : sFChatEntryConfigTextTemplateArray) {
                if (!sFChatEntryConfigTextTemplate.Value.contains(string)) continue;
                SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray3 = new SFChatEntryConfigTextTemplate[sFChatEntryConfigTextTemplateArray2.length + 1];
                System.arraycopy(sFChatEntryConfigTextTemplateArray2, 0, sFChatEntryConfigTextTemplateArray3, 0, sFChatEntryConfigTextTemplateArray2.length);
                sFChatEntryConfigTextTemplateArray2 = sFChatEntryConfigTextTemplateArray3;
                sFChatEntryConfigTextTemplateArray2[sFChatEntryConfigTextTemplateArray2.length - 1] = sFChatEntryConfigTextTemplate;
            }
            this.htq.setListData(sFChatEntryConfigTextTemplateArray2);
        }
    }

    void bfT() {
        Object[] objectArray = this.htq.getSelectedValues();
        Set set = kvs.cgA();
        for (Object vector2 : objectArray) {
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray = lqv.h(this.htu.getSelectedItem(), vector2);
            if (sFChatEntryConfigTextTemplateArray == null) continue;
            set.addAll(Arrays.asList(sFChatEntryConfigTextTemplateArray));
        }
        Vector vector = ((DefaultTableModel)this.hty.getModel()).getDataVector();
        for (SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate : set) {
            Vector<String> vector2 = new Vector<String>(1);
            vector2.add(sFChatEntryConfigTextTemplate.Value);
            vector.add(vector2);
        }
        if (vector.size() == 0) {
            Vector vector3 = new Vector(1);
            vector3.add(null);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.hty.getModel()).fireTableDataChanged();
    }

    void cf(ActionEvent actionEvent) {
        if (this.htf.length <= 0) {
            Object object;
            int n2 = lft.kYd;
            dux dux2 = hsj.bvJ();
            if (n2 == 0) {
                object = new gwt();
                ((gwt)object).a("xml-files/gamelogicinfo/resourcetree.xml", dux2);
                lft.iu();
                n2 = lft.kYd;
            }
            object = dux2.pi(n2);
            Set set = kvs.cgA();
            this.a(dux2, (fcv)object, set, true);
            this.htf = set.toArray(new SFChatEntryConfigTextTemplate[set.size()]);
            Arrays.sort(this.htf);
        }
        this.htq.setListData(htd);
        this.htq.setListData(this.htf);
        this.htg = true;
        this.hti = false;
        this.htk = false;
        this.hts.setEnabled(true);
        this.htr.setEnabled(false);
        this.htt.setEnabled(true);
        if (!this.hty.isEnabled()) {
            this.hty.setEnabled(true);
        }
    }

    void cg(ActionEvent actionEvent) {
        if (this.hth.length <= 0) {
            Object object;
            int n2 = lft.kYd;
            dux dux2 = hsj.bvJ();
            if (n2 == 0) {
                object = new gwt();
                ((gwt)object).a("xml-files/gamelogicinfo/resourcetree.xml", dux2);
                lft.iu();
                n2 = lft.kYd;
            }
            object = dux2.pi(n2);
            Set set = kvs.cgA();
            this.a(dux2, (fcv)object, set, false);
            this.hth = set.toArray(new SFChatEntryConfigTextTemplate[set.size()]);
            Arrays.sort(this.hth);
        }
        this.htq.setListData(htd);
        this.htq.setListData(this.hth);
        this.htg = false;
        this.hti = true;
        this.htk = false;
        this.hts.setEnabled(false);
        this.htr.setEnabled(true);
        this.htt.setEnabled(true);
        if (!this.hty.isEnabled()) {
            this.hty.setEnabled(true);
        }
    }

    void ch(ActionEvent actionEvent) {
        if (this.htj.length <= 0) {
            File[] fileArray;
            File file = new File(hte);
            for (File file2 : fileArray = file.listFiles(new ert(this, file))) {
                if (!file2.isFile()) continue;
                String string = file2.getName();
                SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate = new SFChatEntryConfigTextTemplate(string.substring(0, string.lastIndexOf(46)));
                SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray = new SFChatEntryConfigTextTemplate[this.htj.length + 1];
                System.arraycopy(this.htj, 0, sFChatEntryConfigTextTemplateArray, 0, this.htj.length);
                this.htj = sFChatEntryConfigTextTemplateArray;
                this.htj[this.htj.length - 1] = sFChatEntryConfigTextTemplate;
            }
            Arrays.sort(this.htj);
        }
        this.htq.setListData(htd);
        this.htq.setListData(this.htj);
        this.htg = false;
        this.hti = false;
        this.htk = true;
        this.hts.setEnabled(true);
        this.htr.setEnabled(true);
        this.htt.setEnabled(false);
        if (!this.hty.isEnabled()) {
            this.hty.setEnabled(true);
        }
    }

    void b(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() == 2) {
            Vector vector = ((DefaultTableModel)this.htw.getModel()).getDataVector();
            vector.clear();
            ((DefaultTableModel)this.htw.getModel()).fireTableDataChanged();
            vector = ((DefaultTableModel)this.hty.getModel()).getDataVector();
            vector.clear();
            ((DefaultTableModel)this.hty.getModel()).fireTableDataChanged();
        } else if (itemEvent.getStateChange() == 1) {
            Object object;
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray;
            Vector<Object> vector = ((DefaultTableModel)this.htw.getModel()).getDataVector();
            if (vector == null) {
                vector = new Vector<Object>();
            }
            if ((sFChatEntryConfigTextTemplateArray = lqv.aw(this.htu.getSelectedItem())) != null) {
                for (SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate : sFChatEntryConfigTextTemplateArray) {
                    Object object2 = new Vector<String>(1);
                    ((Vector)object2).add(sFChatEntryConfigTextTemplate.Value);
                    vector.add(object2);
                }
            }
            if (vector.size() == 0) {
                object = new Vector();
                ((Vector)object).add(null);
                vector.add(object);
            }
            ((DefaultTableModel)this.htw.getModel()).fireTableDataChanged();
            vector = ((DefaultTableModel)this.hty.getModel()).getDataVector();
            if (vector == null) {
                vector = new Vector<Object>();
            }
            object = this.htq.getSelectedValues();
            for (Object object2 : object) {
                sFChatEntryConfigTextTemplateArray = lqv.h(this.htu.getSelectedItem(), object2);
                if (sFChatEntryConfigTextTemplateArray == null) continue;
                for (SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate : sFChatEntryConfigTextTemplateArray) {
                    Vector<String> vector2 = new Vector<String>(1);
                    vector2.add(sFChatEntryConfigTextTemplate.Value);
                    vector.add(vector2);
                }
            }
            if (vector.size() == 0) {
                Vector<Object> vector3 = new Vector<Object>();
                vector3.add(null);
                vector.add(vector3);
            }
            ((DefaultTableModel)this.hty.getModel()).fireTableDataChanged();
        }
    }

    void ci(ActionEvent actionEvent) {
        int[] nArray = this.htm.getSelectedRows();
        if (nArray.length < 0) {
            return;
        }
        boolean bl2 = false;
        if (this.htm.equals(this.htw)) {
            bl2 = true;
        }
        DefaultTableModel defaultTableModel = (DefaultTableModel)this.htm.getModel();
        Vector vector = defaultTableModel.getDataVector();
        for (int i2 = nArray.length - 1; i2 >= 0; --i2) {
            String string = (String)defaultTableModel.getValueAt(nArray[i2], 0);
            if (vector.size() > 1) {
                defaultTableModel.removeRow(nArray[i2]);
            } else {
                defaultTableModel.setValueAt(null, nArray[i2], 0);
            }
            if (string == null || string.equalsIgnoreCase("")) continue;
            if (bl2) {
                lqv.e(this.htu.getSelectedItem(), string);
                continue;
            }
            for (Object object : this.htq.getSelectedValues()) {
                lqv.b(this.htu.getSelectedItem(), object, string);
            }
        }
        defaultTableModel.fireTableDataChanged();
    }

    void bA(ActionEvent actionEvent) {
        Vector vector;
        if (this.hty.isEditing()) {
            this.hty.getCellEditor().stopCellEditing();
        }
        if (this.htw.isEditing()) {
            this.htw.getCellEditor().stopCellEditing();
        }
        if (((Vector)(vector = ((DefaultTableModel)this.htw.getModel()).getDataVector()).get(0)).get(0) == null) {
            Vector<String> vector2 = new Vector<String>();
            vector2.add("");
            vector.set(0, vector2);
            lqv.d(this.htu.getSelectedItem(), "");
        }
        ilh.bFU();
    }

    void cj(ActionEvent actionEvent) {
        this.htl.setVisible(!this.htl.isVisible());
    }
}

