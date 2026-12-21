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
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class ozc
extends JInternalFrame {
    private static final String bzec = SFDarkfallConfig.bprh + "worldbuilder/icons/ai/";
    private static final SFChatEntryConfigTextTemplate[] bzed = new SFChatEntryConfigTextTemplate[0];
    private static final String bzee = SFDarkfallConfig.bprh + "xml-files/object/spawnpoint/";
    private SFChatEntryConfigTextTemplate[] bzef = new SFChatEntryConfigTextTemplate[0];
    private boolean bzeg;
    private SFChatEntryConfigTextTemplate[] bzeh = new SFChatEntryConfigTextTemplate[0];
    private boolean bzei;
    private SFChatEntryConfigTextTemplate[] bzej = new SFChatEntryConfigTextTemplate[0];
    private boolean bzek;
    private final ozi bzel;
    JTable bzem;
    JMenuItem bzen;
    JMenuItem bzeo;
    JTextField bzep;
    JList bzeq;
    JMenuItem bzer;
    JMenuItem bzes;
    JMenuItem bzet;
    JComboBox bzeu;
    JMenuItem bzev;
    JButton iaf;
    JTable bzew;
    JPopupMenu bzex;
    JTable bzey;
    JMenuItem bzez;

    public static void main(String[] stringArray) {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        EventQueue.invokeLater(new ozd());
    }

    public ozc() {
        try {
            lsd.qnp();
        }
        catch (acf acf2) {
            SFAIConstants.jaj.bro("Cannot load chatentryconfig.xml");
            System.exit(1);
        }
        this.cpz();
        this.bzel = new ozi();
        this.bzel.setLocationRelativeTo(this);
        this.bzeu.setSelectedItem((Object)SFChatConstants$ChatNotificationType.NOTIFICATION_AI_TALK_COMBAT_WINNING);
    }

    private void cpz() {
        this.bzex = new JPopupMenu();
        this.bzen = new JMenuItem();
        this.bzev = new JMenuItem();
        this.bzeo = new JMenuItem();
        JScrollPane jScrollPane = new JScrollPane();
        this.bzeq = new JList();
        this.bzeu = new JComboBox();
        JSplitPane jSplitPane = new JSplitPane();
        JScrollPane jScrollPane2 = new JScrollPane();
        this.bzey = new JTable();
        JScrollPane jScrollPane3 = new JScrollPane();
        this.bzew = new JTable();
        this.iaf = new JButton();
        this.bzep = new JTextField();
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu();
        this.bzes = new JMenuItem();
        this.bzer = new JMenuItem();
        this.bzet = new JMenuItem();
        JMenu jMenu2 = new JMenu();
        this.bzez = new JMenuItem();
        ozh ozh2 = new ozh(this);
        this.bzen.setText("Add Utterance");
        this.bzex.add(this.bzen);
        this.bzen.addActionListener(ozh2);
        this.bzev.setText("Remove Selected Utterance(s)");
        this.bzex.add(this.bzev);
        this.bzev.addActionListener(ozh2);
        this.bzex.addSeparator();
        this.bzeo.setText("Close");
        this.bzex.add(this.bzeo);
        this.setClosable(true);
        this.setIconifiable(true);
        this.setResizable(true);
        this.setDefaultCloseOperation(1);
        this.setTitle("AI Notification Tool - God Edition");
        this.bzeq.addListSelectionListener(ozh2);
        jScrollPane.setViewportView(this.bzeq);
        for (SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType : SFChatConstants$ChatNotificationType.values()) {
            if (!sFChatConstants$ChatNotificationType.name().contains("_AI_") || sFChatConstants$ChatNotificationType.name().contains("_SYSTEM")) continue;
            this.bzeu.addItem(sFChatConstants$ChatNotificationType);
        }
        this.bzeu.addItemListener(ozh2);
        jSplitPane.setDividerLocation(190);
        jSplitPane.setOrientation(0);
        this.bzey.setModel(new oze(this, new String[][]{null}, new String[]{"Utterances"}));
        this.bzey.setColumnSelectionAllowed(true);
        this.bzey.getTableHeader().setReorderingAllowed(false);
        this.bzey.addMouseListener(ozh2);
        this.bzey.addPropertyChangeListener(ozh2);
        this.bzey.setEnabled(false);
        jScrollPane2.setViewportView(this.bzey);
        this.bzey.getColumnModel().getSelectionModel().setSelectionMode(0);
        jSplitPane.setTopComponent(jScrollPane2);
        this.bzew.setModel(new ozf(this, new String[][]{null}, new String[]{"Utterances - Default"}));
        this.bzew.setColumnSelectionAllowed(true);
        this.bzew.getTableHeader().setReorderingAllowed(false);
        this.bzew.addMouseListener(ozh2);
        this.bzew.addPropertyChangeListener(ozh2);
        jScrollPane3.setViewportView(this.bzew);
        this.bzew.getColumnModel().getSelectionModel().setSelectionMode(0);
        jSplitPane.setRightComponent(jScrollPane3);
        this.iaf.setText("SAVE!");
        this.iaf.addActionListener(ozh2);
        this.bzep.addActionListener(ozh2);
        jMenu.setText("Load");
        this.bzes.setAccelerator(KeyStroke.getKeyStroke(77, 3));
        this.bzes.setIcon(new ImageIcon(bzec + "monster.png"));
        this.bzes.setText("Monsters");
        this.bzes.addActionListener(ozh2);
        jMenu.add(this.bzes);
        this.bzer.setAccelerator(KeyStroke.getKeyStroke(77, 10));
        this.bzer.setIcon(new ImageIcon(bzec + "mothership.png"));
        this.bzer.setText("Monsters' Families");
        this.bzer.addActionListener(ozh2);
        jMenu.add(this.bzer);
        this.bzet.setAccelerator(KeyStroke.getKeyStroke(83, 3));
        this.bzet.setIcon(new ImageIcon(bzec + "spawnpoint.png"));
        this.bzet.setText("Spawnpoints");
        this.bzet.addActionListener(ozh2);
        jMenu.add(this.bzet);
        jMenuBar.add(jMenu);
        jMenu2.setText("Help");
        this.bzez.setAccelerator(KeyStroke.getKeyStroke(86, 3));
        this.bzez.setIcon(new ImageIcon(bzec + "variable.png"));
        this.bzez.setText("Variables List");
        this.bzez.addActionListener(ozh2);
        jMenu2.add(this.bzez);
        jMenuBar.add(jMenu2);
        this.setJMenuBar(jMenuBar);
        GroupLayout groupLayout = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.iaf).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(jScrollPane, -1, 157, Short.MAX_VALUE).addComponent(this.bzep, GroupLayout.Alignment.TRAILING, -1, 157, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(jSplitPane, 0, 0, Short.MAX_VALUE).addComponent(this.bzeu, 0, 344, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(jScrollPane, -1, 287, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bzep, -2, -1, -2)).addGroup(groupLayout.createSequentialGroup().addComponent(this.bzeu, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(jSplitPane, -1, 287, Short.MAX_VALUE))).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.iaf).addContainerGap()));
        this.pack();
    }

    private void aaa(SFListItemTree sFListItemTree, ngx ngx2, Set set2, boolean bl) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            if (sFListItemTree.aag(ngx3) == null) {
                if (bl) {
                    var6_6 = new SFChatEntryConfigTextTemplate(sFListItemTree.aai(ngx3).getName().toLowerCase());
                    set2.add(var6_6);
                } else {
                    var6_6 = new SFChatEntryConfigTextTemplate(ngx3.getName().toLowerCase());
                    set2.add(var6_6);
                }
            } else {
                this.aaa(sFListItemTree, ngx3, set2, bl);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    void afe(ActionEvent actionEvent) {
        ((DefaultTableModel)this.bzem.getModel()).addRow(new Object[]{null});
        ((DefaultTableModel)this.bzem.getModel()).fireTableDataChanged();
    }

    void aff(ActionEvent actionEvent) {
        if (actionEvent.getID() == 1001) {
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray;
            String string = this.bzep.getText();
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray2 = new SFChatEntryConfigTextTemplate[]{};
            if (this.bzei) {
                sFChatEntryConfigTextTemplateArray = this.bzeh;
            } else if (this.bzek) {
                sFChatEntryConfigTextTemplateArray = this.bzej;
            } else if (this.bzeg) {
                sFChatEntryConfigTextTemplateArray = this.bzef;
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
            this.bzeq.setListData(sFChatEntryConfigTextTemplateArray2);
        }
    }

    void tuw() {
        Object[] objectArray = this.bzeq.getSelectedValues();
        Set set2 = ner.rzl();
        for (Object vector2 : objectArray) {
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray = biy.aab(this.bzeu.getSelectedItem(), vector2);
            if (sFChatEntryConfigTextTemplateArray == null) continue;
            set2.addAll(Arrays.asList(sFChatEntryConfigTextTemplateArray));
        }
        Vector vector = ((DefaultTableModel)this.bzey.getModel()).getDataVector();
        for (SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate : set2) {
            Vector<String> vector2 = new Vector<String>(1);
            vector2.add(sFChatEntryConfigTextTemplate.Value);
            vector.add(vector2);
        }
        if (vector.size() == 0) {
            Vector vector3 = new Vector(1);
            vector3.add(null);
            vector.add(vector3);
        }
        ((DefaultTableModel)this.bzey.getModel()).fireTableDataChanged();
    }

    void afg(ActionEvent actionEvent) {
        if (this.bzef.length <= 0) {
            Object object;
            int n = SFResourceConstants.ucn;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (n == 0) {
                object = new lsm();
                ((lsm)object).aaa("xml-files/gamelogicinfo/resourcetree.xml", sFListItemTree);
                SFResourceConstants.igi();
                n = SFResourceConstants.ucn;
            }
            object = sFListItemTree.dxj(n);
            Set set2 = ner.rzl();
            this.aaa(sFListItemTree, (ngx)object, set2, true);
            this.bzef = set2.toArray(new SFChatEntryConfigTextTemplate[set2.size()]);
            Arrays.sort(this.bzef);
        }
        this.bzeq.setListData(bzed);
        this.bzeq.setListData(this.bzef);
        this.bzeg = true;
        this.bzei = false;
        this.bzek = false;
        this.bzes.setEnabled(true);
        this.bzer.setEnabled(false);
        this.bzet.setEnabled(true);
        if (!this.bzey.isEnabled()) {
            this.bzey.setEnabled(true);
        }
    }

    void afh(ActionEvent actionEvent) {
        if (this.bzeh.length <= 0) {
            Object object;
            int n = SFResourceConstants.ucn;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (n == 0) {
                object = new lsm();
                ((lsm)object).aaa("xml-files/gamelogicinfo/resourcetree.xml", sFListItemTree);
                SFResourceConstants.igi();
                n = SFResourceConstants.ucn;
            }
            object = sFListItemTree.dxj(n);
            Set set2 = ner.rzl();
            this.aaa(sFListItemTree, (ngx)object, set2, false);
            this.bzeh = set2.toArray(new SFChatEntryConfigTextTemplate[set2.size()]);
            Arrays.sort(this.bzeh);
        }
        this.bzeq.setListData(bzed);
        this.bzeq.setListData(this.bzeh);
        this.bzeg = false;
        this.bzei = true;
        this.bzek = false;
        this.bzes.setEnabled(false);
        this.bzer.setEnabled(true);
        this.bzet.setEnabled(true);
        if (!this.bzey.isEnabled()) {
            this.bzey.setEnabled(true);
        }
    }

    void afi(ActionEvent actionEvent) {
        if (this.bzej.length <= 0) {
            File[] fileArray;
            File file = new File(bzee);
            for (File file2 : fileArray = file.listFiles(new ozg(this, file))) {
                if (!file2.isFile()) continue;
                String string = file2.getName();
                SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate = new SFChatEntryConfigTextTemplate(string.substring(0, string.lastIndexOf(46)));
                SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray = new SFChatEntryConfigTextTemplate[this.bzej.length + 1];
                System.arraycopy(this.bzej, 0, sFChatEntryConfigTextTemplateArray, 0, this.bzej.length);
                this.bzej = sFChatEntryConfigTextTemplateArray;
                this.bzej[this.bzej.length - 1] = sFChatEntryConfigTextTemplate;
            }
            Arrays.sort(this.bzej);
        }
        this.bzeq.setListData(bzed);
        this.bzeq.setListData(this.bzej);
        this.bzeg = false;
        this.bzei = false;
        this.bzek = true;
        this.bzes.setEnabled(true);
        this.bzer.setEnabled(true);
        this.bzet.setEnabled(false);
        if (!this.bzey.isEnabled()) {
            this.bzey.setEnabled(true);
        }
    }

    void aab(ItemEvent itemEvent) {
        if (itemEvent.getStateChange() == 2) {
            Vector vector = ((DefaultTableModel)this.bzew.getModel()).getDataVector();
            vector.clear();
            ((DefaultTableModel)this.bzew.getModel()).fireTableDataChanged();
            vector = ((DefaultTableModel)this.bzey.getModel()).getDataVector();
            vector.clear();
            ((DefaultTableModel)this.bzey.getModel()).fireTableDataChanged();
        } else if (itemEvent.getStateChange() == 1) {
            Object object;
            SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray;
            Vector<Object> vector = ((DefaultTableModel)this.bzew.getModel()).getDataVector();
            if (vector == null) {
                vector = new Vector<Object>();
            }
            if ((sFChatEntryConfigTextTemplateArray = biy.aai(this.bzeu.getSelectedItem())) != null) {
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
            ((DefaultTableModel)this.bzew.getModel()).fireTableDataChanged();
            vector = ((DefaultTableModel)this.bzey.getModel()).getDataVector();
            if (vector == null) {
                vector = new Vector<Object>();
            }
            object = this.bzeq.getSelectedValues();
            for (Object object2 : object) {
                sFChatEntryConfigTextTemplateArray = biy.aab(this.bzeu.getSelectedItem(), object2);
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
            ((DefaultTableModel)this.bzey.getModel()).fireTableDataChanged();
        }
    }

    void afj(ActionEvent actionEvent) {
        int[] nArray = this.bzem.getSelectedRows();
        if (nArray.length < 0) {
            return;
        }
        boolean bl = false;
        if (this.bzem.equals(this.bzew)) {
            bl = true;
        }
        DefaultTableModel defaultTableModel = (DefaultTableModel)this.bzem.getModel();
        Vector vector = defaultTableModel.getDataVector();
        for (int i = nArray.length - 1; i >= 0; --i) {
            String string = (String)defaultTableModel.getValueAt(nArray[i], 0);
            if (vector.size() > 1) {
                defaultTableModel.removeRow(nArray[i]);
            } else {
                defaultTableModel.setValueAt(null, nArray[i], 0);
            }
            if (string == null || string.equalsIgnoreCase("")) continue;
            if (bl) {
                biy.aac(this.bzeu.getSelectedItem(), string);
                continue;
            }
            for (Object object : this.bzeq.getSelectedValues()) {
                biy.aab(this.bzeu.getSelectedItem(), object, string);
            }
        }
        defaultTableModel.fireTableDataChanged();
    }

    void aaa(ActionEvent actionEvent) {
        Vector vector;
        if (this.bzey.isEditing()) {
            this.bzey.getCellEditor().stopCellEditing();
        }
        if (this.bzew.isEditing()) {
            this.bzew.getCellEditor().stopCellEditing();
        }
        if (((Vector)(vector = ((DefaultTableModel)this.bzew.getModel()).getDataVector()).get(0)).get(0) == null) {
            Vector<String> vector2 = new Vector<String>();
            vector2.add("");
            vector.set(0, vector2);
            biy.aab(this.bzeu.getSelectedItem(), "");
        }
        lsd.qno();
    }

    void afk(ActionEvent actionEvent) {
        this.bzel.setVisible(!this.bzel.isVisible());
    }
}

