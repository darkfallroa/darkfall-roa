// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class phh
extends nzd {
    private nvt bwdk = null;
    private Dimension cacw = new Dimension(800, 600);
    private String cacx = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/loot inventory/";
    private String cacy = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/skinning inventory/";
    private JPanel cacz = new JPanel(new GridLayout(1, 2));
    Vector cada = new Vector();
    Vector cadb = new Vector();
    List cadc = ner.rzj();
    private JPanel cadd = new JPanel(new GridLayout(2, 1));
    onv cade;
    private JPanel cadf = new JPanel(new GridLayout(2, 1));
    private JPanel cadg = new JPanel(new GridLayout(1, 1));
    JTree cadh;
    private DefaultMutableTreeNode cadi;
    private JScrollPane cadj = new JScrollPane();
    private JTaskPane cadk = new JTaskPane();
    JTaskPaneGroup cadl = new JTaskPaneGroup();
    List cadm = ner.rzj();
    List cadn = ner.rzj();
    private JPanel cado = new JPanel(new GridLayout(2, 1));
    onv cadp;
    private JPanel cadq = new JPanel(new GridLayout(2, 1));
    private JPanel cadr = new JPanel(new GridLayout(1, 1));
    JTree cads;
    private DefaultMutableTreeNode cadt;
    private JScrollPane cadu = new JScrollPane();
    private JTaskPane cadv = new JTaskPane();
    JTaskPaneGroup cadw = new JTaskPaneGroup();
    List cadx = ner.rzj();
    private Cursor cady = new Cursor(0);
    private Cursor cadz = new Cursor(3);
    private lvx caea = new lvx();
    private luj caeb = new luj();

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentY();
    }

    public phh() {
        super(false);
        try {
            this.setTitle("Loot & Skinning Drop Tables");
            this.setPreferredSize(this.cacw);
            this.setSize(this.cacw);
            this.setDefaultCloseOperation(2);
            this.setClosable(true);
            this.setResizable(true);
            this.setIconifiable(true);
            this.setMaximizable(true);
            this.setLayout(new GridLayout());
            this.tyn();
            this.tge();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.exit(1);
        }
    }

    private void tyn() {
        this.cade = new onv();
        this.cade.toe().getFileChooser().setCurrentDirectory(new lqo(this.cacx));
        this.cade.aab(new phi(this));
        this.cade.aab(new phm(this));
        this.cade.ecx(2000);
        this.cadd.add(this.cade);
        this.cadd.add(this.cadf);
        this.tyo();
        this.cadf.add(this.cadg);
        this.cadf.add(this.cadj);
        this.cadf.setBorder(BorderFactory.createTitledBorder(""));
        this.cadj.getViewport().add((Component)this.cadk);
        this.cadk.add(this.cadl);
        this.cadl.setTitle("Items In List");
        this.cadp = new onv();
        this.cadp.toe().getFileChooser().setCurrentDirectory(new lqo(this.cacy));
        this.cadp.aab(new phn(this));
        this.cadp.aab(new pho(this));
        this.cado.add(this.cadp);
        this.cado.add(this.cadp);
        this.cado.add(this.cadq);
        this.tyq();
        this.cadq.add(this.cadr);
        this.cadq.add(this.cadu);
        this.cadq.setBorder(BorderFactory.createTitledBorder(""));
        this.cadu.getViewport().add((Component)this.cadv);
        this.cadv.add(this.cadw);
        this.cadw.setTitle("Items In List");
        this.cacz.add(this.cadd);
        this.cacz.add(this.cado);
    }

    void aaa(onv onv2, JList jList, Object object) {
        if (onv2 == this.cade) {
            String string = String.valueOf(onv2.getCurrentDirectory()) + "/" + object.toString();
            this.adl(string, "SFLootInventory");
            return;
        }
        if (onv2 == this.cadp) {
            String string = String.valueOf(onv2.getCurrentDirectory()) + "/" + object.toString();
            this.adl(string, "SFSkinningInventory");
            return;
        }
    }

    private void tyo() {
        JScrollPane jScrollPane = new JScrollPane();
        this.typ();
        jScrollPane.getViewport().add(this.cadh);
        this.cadh.addMouseListener(new php(this));
        this.cadg.add((Component)jScrollPane, "Center");
        this.cadg.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void typ() {
        this.cadi = new DefaultMutableTreeNode("Loot Items");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aaf(this.cadi, sFListItemTree, ngx3);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aaf(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.uky;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                } else {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                    this.aaf(var4_6, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cadh = new JTree(defaultMutableTreeNode);
        this.cadh.getSelectionModel().setSelectionMode(1);
    }

    void aaq(String string, int n, int n2) {
        if (this.cadm.contains(string)) {
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        jPanel2.setOpaque(false);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.setOpaque(false);
        JLabel jLabel = new JLabel(" Amount ");
        jLabel.setOpaque(false);
        JComboBox jComboBox = new JComboBox(this.cada);
        jPanel3.add((Component)jLabel, "West");
        jPanel3.add(jComboBox, "Center");
        jComboBox.setSelectedItem(n);
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setOpaque(false);
        JLabel jLabel2 = new JLabel(" Drop ");
        jLabel2.setOpaque(false);
        JComboBox jComboBox2 = new JComboBox(this.cadb);
        jPanel4.add((Component)jLabel2, "West");
        jPanel4.add(jComboBox2, "Center");
        jComboBox2.setSelectedItem(n2);
        jPanel2.add(jPanel3);
        jPanel2.add(jPanel4);
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new phq(this, string, jPanel));
        JPanel jPanel5 = new JPanel(new BorderLayout());
        jPanel5.setOpaque(false);
        jPanel5.add((Component)jPanel2, "Center");
        jPanel5.add((Component)jButton, "East");
        JPanel jPanel6 = new JPanel(new GridLayout(1, 1));
        jPanel6.setOpaque(false);
        JPanel jPanel7 = new JPanel(new BorderLayout());
        jPanel7.setOpaque(false);
        JTextField jTextField = new JTextField();
        jTextField.setOpaque(false);
        jTextField.setText(string);
        jPanel7.add((Component)jTextField, "Center");
        jPanel6.add(jPanel7);
        jPanel.add((Component)jPanel6, "Center");
        jPanel.add((Component)jPanel5, "East");
        this.cadl.add((Component)jPanel);
        this.cadl.revalidate();
        this.cadl.repaint();
        this.cadm.add(string);
        this.cadc.add(new nlc(jTextField, jComboBox, jComboBox2));
    }

    private void tyq() {
        JScrollPane jScrollPane = new JScrollPane();
        this.tyr();
        jScrollPane.getViewport().add(this.cads);
        this.cads.addMouseListener(new phr(this));
        this.cadr.add((Component)jScrollPane, "Center");
        this.cadr.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void tyr() {
        this.cadt = new DefaultMutableTreeNode("Skinning Items");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aag(this.cadt, sFListItemTree, ngx3);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aag(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.uky;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                } else {
                    var4_6 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_6);
                    this.aag(var4_6, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.cads = new JTree(defaultMutableTreeNode);
        this.cads.getSelectionModel().setSelectionMode(1);
    }

    void aar(String string, int n, int n2) {
        if (this.cadx.contains(string)) {
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        jPanel2.setOpaque(false);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.setOpaque(false);
        JLabel jLabel = new JLabel(" Amount ");
        JComboBox jComboBox = new JComboBox(this.cada);
        jPanel3.add((Component)jLabel, "West");
        jPanel3.add(jComboBox, "Center");
        jComboBox.setSelectedItem(n);
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setOpaque(false);
        JLabel jLabel2 = new JLabel(" Drop ");
        JComboBox jComboBox2 = new JComboBox(this.cadb);
        jPanel4.add((Component)jLabel2, "West");
        jPanel4.add(jComboBox2, "Center");
        jComboBox2.setSelectedItem(n2);
        jPanel2.add(jPanel3);
        jPanel2.add(jPanel4);
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new phs(this, string, jPanel));
        JPanel jPanel5 = new JPanel(new BorderLayout());
        jPanel5.setOpaque(false);
        jPanel5.add((Component)jPanel2, "Center");
        jPanel5.add((Component)jButton, "East");
        JPanel jPanel6 = new JPanel(new GridLayout(1, 1));
        jPanel6.setOpaque(false);
        JPanel jPanel7 = new JPanel(new BorderLayout());
        jPanel7.setOpaque(false);
        JTextField jTextField = new JTextField();
        jTextField.setEditable(false);
        jTextField.setText(string);
        jPanel7.add((Component)jTextField, "Center");
        jPanel6.add(jPanel7);
        jPanel.add((Component)jPanel6, "Center");
        jPanel.add((Component)jPanel5, "East");
        this.cadw.add((Component)jPanel);
        this.cadw.revalidate();
        this.cadw.repaint();
        this.cadx.add(string);
        this.cadn.add(new nlc(jTextField, jComboBox, jComboBox2));
    }

    private void tge() {
        for (int i = 0; i < 1000; ++i) {
            this.cada.add(new Integer(i));
            if (i > 100) continue;
            this.cadb.add(new Integer(i));
        }
        this.cade.toe().bre(false);
        this.cade.toe().bwf("Loot Drop Tables");
        this.cade.toe().aag(new pht(this));
        this.cade.toe().aaf(new phj(this));
        this.cadp.toe().bre(false);
        this.cadp.toe().bwf("Skinning Drop Table");
        this.cadp.toe().aag(new phk(this));
        this.cadp.toe().aaf(new phl(this));
        this.bwhv.add(this.cacz);
    }

    void adk(String object, String string) {
        if (object == null || ((String)object).trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please Give A SFFile Name");
            return;
        }
        ArrayList arrayList = ner.rzj();
        if (string.equals("SFLootInventory")) {
            object = String.valueOf(this.cade.getCurrentDirectory()) + "/" + (String)object;
            this.setCursor(this.cadz);
            for (int i = 0; i < this.cadc.size(); ++i) {
                nlc nlc2 = (nlc)this.cadc.get(i);
                String string2 = ((JTextField)nlc2.getFirst()).getText();
                int n = (Integer)((JComboBox)nlc2.shb()).getSelectedItem();
                int n2 = (Integer)((JComboBox)nlc2.slw()).getSelectedItem();
                arrayList.add(new nlc(string2, new Integer(n), new Integer(n2)));
            }
            this.caea.aaa((String)object, string, arrayList);
            this.setCursor(this.cady);
            return;
        }
        if (string.equals("SFSkinningInventory")) {
            object = String.valueOf(this.cadp.getCurrentDirectory()) + "/" + (String)object;
            this.setCursor(this.cadz);
            for (int i = 0; i < this.cadn.size(); ++i) {
                nlc nlc3 = (nlc)this.cadn.get(i);
                String string3 = ((JTextField)nlc3.getFirst()).getText();
                int n = (Integer)((JComboBox)nlc3.shb()).getSelectedItem();
                int n3 = (Integer)((JComboBox)nlc3.slw()).getSelectedItem();
                arrayList.add(new nlc(string3, new Integer(n), new Integer(n3)));
            }
            this.caea.aaa((String)object, string, arrayList);
            this.setCursor(this.cady);
            return;
        }
    }

    public void adl(String string, String string2) {
        Vector vector = this.caeb.acg(string, string2);
        if (vector == null) {
            return;
        }
        if (string2.equals("SFLootInventory")) {
            this.cadl.removeAll();
            this.cadm.clear();
            this.cadc.clear();
            for (int i = 0; i < vector.size(); ++i) {
                nlc nlc2 = (nlc)vector.get(i);
                String string3 = (String)nlc2.getFirst();
                int n = (Integer)nlc2.shb();
                int n2 = (Integer)nlc2.slw();
                this.aaq(string3, n, n2);
            }
            return;
        }
        this.cadw.removeAll();
        this.cadx.clear();
        this.cadn.clear();
        for (int i = 0; i < vector.size(); ++i) {
            nlc nlc3 = (nlc)vector.get(i);
            String string4 = (String)nlc3.getFirst();
            int n = (Integer)nlc3.shb();
            int n3 = (Integer)nlc3.slw();
            this.aar(string4, n, n3);
        }
    }
}

