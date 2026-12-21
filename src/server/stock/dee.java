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
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;

public class dee
extends dqj {
    private frh fx = null;
    private Dimension epl = new Dimension(350, 768);
    private final String epm = hip.igT + "xml-files/server/resourcecontainers/shop inventory/";
    private JPanel epn = new JPanel(new GridLayout(1, 1));
    private pp epo = new pp();
    private JPanel epp = new JPanel(new BorderLayout());
    private JTree epq;
    private DefaultMutableTreeNode epr;
    private JPanel eps = new JPanel(new GridLayout(2, 1));
    private JScrollPane ept = new JScrollPane();
    private JTaskPane epu = new JTaskPane();
    private JTaskPaneGroup epv = new JTaskPaneGroup();
    private List epw = kvs.cgy();
    private Cursor bBn = new Cursor(0);
    private Cursor epx = new Cursor(3);
    private jpf epy = new jpf();
    private dgd epz = new dgd();

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentY();
    }

    public dee() {
        super(false);
        this.setTitle("Shop Inventory Table");
        this.setPreferredSize(this.epl);
        this.setSize(this.epl);
        this.setDefaultCloseOperation(2);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.ezQ.setLayout(new GridLayout(2, 1));
        this.bX();
    }

    private void bX() {
        this.epn.add(this.epo);
        this.epo.bJ(2000);
        this.epo.lQ().cI(false);
        this.epo.lQ().dP("Shop Inventory Tables");
        this.epo.lQ().getFileChooser().setCurrentDirectory(new jtz(this.epm));
        this.epo.a(new jbr(this));
        this.epo.a(new jbt(this));
        this.epo.lQ().d(new jbu(this));
        this.epo.lQ().c(new jbw(this));
        this.ezQ.add(this.epn);
        this.aoV();
        this.eps.add(this.epp);
        this.eps.add(this.ept);
        this.eps.setBorder(BorderFactory.createTitledBorder(""));
        this.ept.getViewport().add((Component)this.epu);
        this.epu.add(this.epv);
        this.epv.setTitle("Items In List");
        this.ezQ.add(this.eps);
    }

    private void aoV() {
        JScrollPane jScrollPane = new JScrollPane();
        this.ue();
        jScrollPane.getViewport().add(this.epq);
        this.epq.addMouseListener(new jby(this));
        this.epp.add((Component)jScrollPane, "Center");
        this.epp.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void ue() {
        this.epr = new DefaultMutableTreeNode("Items");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.b(this.epr, dux2, fcv3);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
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
                    this.b(defaultMutableTreeNode2, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
        this.epq = new JTree(defaultMutableTreeNode);
        this.epq.getSelectionModel().setSelectionMode(1);
    }

    private void gu(String string) {
        if (string != null && !string.equals("")) {
            this.epo.setCursor(this.epx);
            this.epy.pH(this.epo.getCurrentDirectory() + "/" + string);
            this.epo.setCursor(this.bBn);
        }
    }

    private void aoW() {
        if (this.epo.lR() != null && this.epo.lR().exists()) {
            String string = this.epo.lR().getAbsolutePath();
            int n2 = JOptionPane.showConfirmDialog(this.epo, "Overriding SFFile ? " + string);
            if (n2 == 0) {
                this.setCursor(this.epx);
                this.epy.b(string, this.epw);
                this.setCursor(this.bBn);
            }
        }
    }

    private void a(pp pp2, JList jList, Object object) {
        this.gv(pp2.getCurrentDirectory() + "/" + object.toString());
    }

    public void gv(String string) {
        dkh.c(2, "SFShopInventory", "openShopInventoryXMLFile() Opening Shop SFFile :" + string);
        this.epw.clear();
        this.epv.removeAll();
        this.epv.revalidate();
        List list = this.epz.gx(string);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            this.addItem((String)list.get(i2));
        }
    }

    public void addItem(String string) {
        if (this.epw.contains(string)) {
            return;
        }
        JPanel jPanel = new JPanel(new BorderLayout());
        jPanel.setOpaque(false);
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        jPanel2.setOpaque(false);
        JPanel jPanel3 = new JPanel(new BorderLayout());
        jPanel3.setOpaque(false);
        JTextField jTextField = new JTextField();
        jTextField.setText(string);
        jPanel3.add((Component)jTextField, "Center");
        jPanel2.add(jPanel3);
        jPanel.add((Component)jPanel2, "Center");
        JButton jButton = new JButton("Remove");
        jButton.addActionListener(new jca(this, string, jPanel));
        jPanel.add((Component)jButton, "East");
        this.epv.add((Component)jPanel);
        this.epv.revalidate();
        this.epv.repaint();
        this.epw.add(string);
    }

    private void gw(String string) {
        this.epw.remove(string);
    }

    public void b(jtz jtz2, jtz jtz3) {
        this.epo.setCurrentDirectory(jtz2);
        this.epo.setSelectedFile(jtz3);
    }

    static /* synthetic */ pp a(dee dee2) {
        return dee2.epo;
    }

    static /* synthetic */ void a(dee dee2, pp pp2, JList jList, Object object) {
        dee2.a(pp2, jList, object);
    }

    static /* synthetic */ void a(dee dee2, String string) {
        dee2.gu(string);
    }

    static /* synthetic */ void b(dee dee2) {
        dee2.aoW();
    }

    static /* synthetic */ JTree c(dee dee2) {
        return dee2.epq;
    }

    static /* synthetic */ void b(dee dee2, String string) {
        dee2.gw(string);
    }

    static /* synthetic */ JTaskPaneGroup d(dee dee2) {
        return dee2.epv;
    }
}

