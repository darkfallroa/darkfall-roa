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

public class lif
extends dqj {
    private frh fx = null;
    private Dimension epl = new Dimension(800, 600);
    private String ljO = hip.igT + "xml-files/server/resourcecontainers/loot inventory/";
    private String ljP = hip.igT + "xml-files/server/resourcecontainers/skinning inventory/";
    private JPanel ljQ = new JPanel(new GridLayout(1, 2));
    Vector ljR = new Vector();
    Vector ljS = new Vector();
    private List ljT = kvs.cgy();
    private JPanel ljU = new JPanel(new GridLayout(2, 1));
    private pp ljV;
    private JPanel ljW = new JPanel(new GridLayout(2, 1));
    private JPanel ljX = new JPanel(new GridLayout(1, 1));
    private JTree ljY;
    private DefaultMutableTreeNode ljZ;
    private JScrollPane lka = new JScrollPane();
    private JTaskPane lkb = new JTaskPane();
    private JTaskPaneGroup lkc = new JTaskPaneGroup();
    private List lkd = kvs.cgy();
    private List lke = kvs.cgy();
    private JPanel lkf = new JPanel(new GridLayout(2, 1));
    private pp lkg;
    private JPanel lkh = new JPanel(new GridLayout(2, 1));
    private JPanel lki = new JPanel(new GridLayout(1, 1));
    private JTree lkj;
    private DefaultMutableTreeNode lkk;
    private JScrollPane lkl = new JScrollPane();
    private JTaskPane lkm = new JTaskPane();
    private JTaskPaneGroup lkn = new JTaskPaneGroup();
    private List lko = kvs.cgy();
    private Cursor bBn = new Cursor(0);
    private Cursor epx = new Cursor(3);
    private hcx lkp = new hcx();
    private ezq lkq = new ezq();

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentY();
    }

    public lif() {
        super(false);
        try {
            this.setTitle("Loot & Skinning Drop Tables");
            this.setPreferredSize(this.epl);
            this.setSize(this.epl);
            this.setDefaultCloseOperation(2);
            this.setClosable(true);
            this.setResizable(true);
            this.setIconifiable(true);
            this.setMaximizable(true);
            this.setLayout(new GridLayout());
            this.clU();
            this.bX();
        }
        catch (Exception exception) {
            exception.printStackTrace();
            System.exit(1);
        }
    }

    private void clU() {
        this.ljV = new pp();
        this.ljV.lQ().getFileChooser().setCurrentDirectory(new jtz(this.ljO));
        this.ljV.a(new gvg(this));
        this.ljV.a(new gvf(this));
        this.ljV.bJ(2000);
        this.ljU.add(this.ljV);
        this.ljU.add(this.ljW);
        this.clV();
        this.ljW.add(this.ljX);
        this.ljW.add(this.lka);
        this.ljW.setBorder(BorderFactory.createTitledBorder(""));
        this.lka.getViewport().add((Component)this.lkb);
        this.lkb.add(this.lkc);
        this.lkc.setTitle("Items In List");
        this.lkg = new pp();
        this.lkg.lQ().getFileChooser().setCurrentDirectory(new jtz(this.ljP));
        this.lkg.a(new guz(this));
        this.lkg.a(new gux(this));
        this.lkf.add(this.lkg);
        this.lkf.add(this.lkg);
        this.lkf.add(this.lkh);
        this.clX();
        this.lkh.add(this.lki);
        this.lkh.add(this.lkl);
        this.lkh.setBorder(BorderFactory.createTitledBorder(""));
        this.lkl.getViewport().add((Component)this.lkm);
        this.lkm.add(this.lkn);
        this.lkn.setTitle("Items In List");
        this.ljQ.add(this.ljU);
        this.ljQ.add(this.lkf);
    }

    private void a(pp pp2, JList jList, Object object) {
        if (pp2 == this.ljV) {
            String string = pp2.getCurrentDirectory() + "/" + object.toString();
            this.ai(string, "SFLootInventory");
            return;
        }
        if (pp2 == this.lkg) {
            String string = pp2.getCurrentDirectory() + "/" + object.toString();
            this.ai(string, "SFSkinningInventory");
            return;
        }
    }

    private void clV() {
        JScrollPane jScrollPane = new JScrollPane();
        this.clW();
        jScrollPane.getViewport().add(this.ljY);
        this.ljY.addMouseListener(new gvc(this));
        this.ljX.add((Component)jScrollPane, "Center");
        this.ljX.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void clW() {
        this.ljZ = new DefaultMutableTreeNode("Loot Items");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.f(this.ljZ, dux2, fcv3);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void f(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = lft.lau;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.f(defaultMutableTreeNode2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.ljY = new JTree(defaultMutableTreeNode);
        this.ljY.getSelectionModel().setSelectionMode(1);
    }

    private void n(String string, int n2, int n3) {
        if (this.lkd.contains(string)) {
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
        JComboBox jComboBox = new JComboBox(this.ljR);
        jPanel3.add((Component)jLabel, "West");
        jPanel3.add(jComboBox, "Center");
        jComboBox.setSelectedItem(n2);
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setOpaque(false);
        JLabel jLabel2 = new JLabel(" Drop ");
        jLabel2.setOpaque(false);
        JComboBox jComboBox2 = new JComboBox(this.ljS);
        jPanel4.add((Component)jLabel2, "West");
        jPanel4.add(jComboBox2, "Center");
        jComboBox2.setSelectedItem(n3);
        jPanel2.add(jPanel3);
        jPanel2.add(jPanel4);
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new gvb(this, string, jPanel));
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
        this.lkc.add((Component)jPanel);
        this.lkc.revalidate();
        this.lkc.repaint();
        this.lkd.add(string);
        this.ljT.add(new hir(jTextField, jComboBox, jComboBox2));
    }

    private void clX() {
        JScrollPane jScrollPane = new JScrollPane();
        this.clY();
        jScrollPane.getViewport().add(this.lkj);
        this.lkj.addMouseListener(new gvs(this));
        this.lki.add((Component)jScrollPane, "Center");
        this.lki.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void clY() {
        this.lkk = new DefaultMutableTreeNode("Skinning Items");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.g(this.lkk, dux2, fcv3);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void g(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = lft.lau;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                DefaultMutableTreeNode defaultMutableTreeNode2;
                if (dux2.d(fcv3) == null) {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                } else {
                    defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                    defaultMutableTreeNode.add(defaultMutableTreeNode2);
                    this.g(defaultMutableTreeNode2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.lkj = new JTree(defaultMutableTreeNode);
        this.lkj.getSelectionModel().setSelectionMode(1);
    }

    private void o(String string, int n2, int n3) {
        if (this.lko.contains(string)) {
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        jPanel2.setOpaque(false);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.setOpaque(false);
        JLabel jLabel = new JLabel(" Amount ");
        JComboBox jComboBox = new JComboBox(this.ljR);
        jPanel3.add((Component)jLabel, "West");
        jPanel3.add(jComboBox, "Center");
        jComboBox.setSelectedItem(n2);
        JPanel jPanel4 = new JPanel(new BorderLayout());
        jPanel4.setOpaque(false);
        JLabel jLabel2 = new JLabel(" Drop ");
        JComboBox jComboBox2 = new JComboBox(this.ljS);
        jPanel4.add((Component)jLabel2, "West");
        jPanel4.add(jComboBox2, "Center");
        jComboBox2.setSelectedItem(n3);
        jPanel2.add(jPanel3);
        jPanel2.add(jPanel4);
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new gvu(this, string, jPanel));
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
        this.lkn.add((Component)jPanel);
        this.lkn.revalidate();
        this.lkn.repaint();
        this.lko.add(string);
        this.lke.add(new hir(jTextField, jComboBox, jComboBox2));
    }

    private void bX() {
        for (int i2 = 0; i2 < 1000; ++i2) {
            this.ljR.add(new Integer(i2));
            if (i2 > 100) continue;
            this.ljS.add(new Integer(i2));
        }
        this.ljV.lQ().cI(false);
        this.ljV.lQ().dP("Loot Drop Tables");
        this.ljV.lQ().d(new gvp(this));
        this.ljV.lQ().c(new ftf(this));
        this.lkg.lQ().cI(false);
        this.lkg.lQ().dP("Skinning Drop Table");
        this.lkg.lQ().d(new ftd(this));
        this.lkg.lQ().c(new fsw(this));
        this.ezQ.add(this.ljQ);
    }

    private void ah(String string, String string2) {
        if (string == null || string.trim().equals("")) {
            JOptionPane.showMessageDialog(this, "Please Give A SFFile Name");
            return;
        }
        ArrayList arrayList = kvs.cgy();
        if (string2.equals("SFLootInventory")) {
            string = this.ljV.getCurrentDirectory() + "/" + string;
            this.setCursor(this.epx);
            for (int i2 = 0; i2 < this.ljT.size(); ++i2) {
                hir hir2 = (hir)this.ljT.get(i2);
                String string3 = ((JTextField)hir2.getFirst()).getText();
                int n2 = (Integer)((JComboBox)hir2.bfS()).getSelectedItem();
                int n3 = (Integer)((JComboBox)hir2.bqK()).getSelectedItem();
                arrayList.add(new hir(string3, new Integer(n2), new Integer(n3)));
            }
            this.lkp.a(string, string2, arrayList);
            this.setCursor(this.bBn);
            return;
        }
        if (string2.equals("SFSkinningInventory")) {
            string = this.lkg.getCurrentDirectory() + "/" + string;
            this.setCursor(this.epx);
            for (int i3 = 0; i3 < this.lke.size(); ++i3) {
                hir hir3 = (hir)this.lke.get(i3);
                String string4 = ((JTextField)hir3.getFirst()).getText();
                int n4 = (Integer)((JComboBox)hir3.bfS()).getSelectedItem();
                int n5 = (Integer)((JComboBox)hir3.bqK()).getSelectedItem();
                arrayList.add(new hir(string4, new Integer(n4), new Integer(n5)));
            }
            this.lkp.a(string, string2, arrayList);
            this.setCursor(this.bBn);
            return;
        }
    }

    public void ai(String string, String string2) {
        Vector vector = this.lkq.x(string, string2);
        if (vector == null) {
            return;
        }
        if (string2.equals("SFLootInventory")) {
            this.lkc.removeAll();
            this.lkd.clear();
            this.ljT.clear();
            for (int i2 = 0; i2 < vector.size(); ++i2) {
                hir hir2 = (hir)vector.get(i2);
                String string3 = (String)hir2.getFirst();
                int n2 = (Integer)hir2.bfS();
                int n3 = (Integer)hir2.bqK();
                this.n(string3, n2, n3);
            }
            return;
        }
        this.lkn.removeAll();
        this.lko.clear();
        this.lke.clear();
        for (int i3 = 0; i3 < vector.size(); ++i3) {
            hir hir3 = (hir)vector.get(i3);
            String string4 = (String)hir3.getFirst();
            int n4 = (Integer)hir3.bfS();
            int n5 = (Integer)hir3.bqK();
            this.o(string4, n4, n5);
        }
    }

    static /* synthetic */ pp a(lif lif2) {
        return lif2.ljV;
    }

    static /* synthetic */ void a(lif lif2, pp pp2, JList jList, Object object) {
        lif2.a(pp2, jList, object);
    }

    static /* synthetic */ pp b(lif lif2) {
        return lif2.lkg;
    }

    static /* synthetic */ JTree c(lif lif2) {
        return lif2.ljY;
    }

    static /* synthetic */ void a(lif lif2, String string, int n2, int n3) {
        lif2.n(string, n2, n3);
    }

    static /* synthetic */ List d(lif lif2) {
        return lif2.lkd;
    }

    static /* synthetic */ JTaskPaneGroup e(lif lif2) {
        return lif2.lkc;
    }

    static /* synthetic */ List f(lif lif2) {
        return lif2.ljT;
    }

    static /* synthetic */ JTree g(lif lif2) {
        return lif2.lkj;
    }

    static /* synthetic */ void b(lif lif2, String string, int n2, int n3) {
        lif2.o(string, n2, n3);
    }

    static /* synthetic */ List h(lif lif2) {
        return lif2.lko;
    }

    static /* synthetic */ JTaskPaneGroup i(lif lif2) {
        return lif2.lkn;
    }

    static /* synthetic */ List j(lif lif2) {
        return lif2.lke;
    }

    static /* synthetic */ void a(lif lif2, String string, String string2) {
        lif2.ah(string, string2);
    }
}

