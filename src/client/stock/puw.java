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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class puw
extends nzd {
    private nvt bwdk = null;
    private Dimension cacw = new Dimension(350, 768);
    private final String cbox = SFDarkfallConfig.bprh + "xml-files/server/resourcecontainers/shop inventory/";
    private JPanel cboy = new JPanel(new GridLayout(1, 1));
    onv cboz = new onv();
    private JPanel cbpa = new JPanel(new BorderLayout());
    JTree bzqv;
    private DefaultMutableTreeNode cbpb;
    private JPanel cbpc = new JPanel(new GridLayout(2, 1));
    private JScrollPane cbpd = new JScrollPane();
    private JTaskPane cbpe = new JTaskPane();
    JTaskPaneGroup cbpf = new JTaskPaneGroup();
    private List atog = ner.rzj();
    private Cursor cady = new Cursor(0);
    private Cursor cadz = new Cursor(3);
    private lwe cbpg = new lwe();
    private lux cbph = new lux();

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentY();
    }

    public puw() {
        super(false);
        this.setTitle("Shop Inventory Table");
        this.setPreferredSize(this.cacw);
        this.setSize(this.cacw);
        this.setDefaultCloseOperation(2);
        this.setClosable(true);
        this.setResizable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.bwhv.setLayout(new GridLayout(2, 1));
        this.tge();
    }

    private void tge() {
        this.cboy.add(this.cboz);
        this.cboz.ecx(2000);
        this.cboz.toe().bre(false);
        this.cboz.toe().bwf("Shop Inventory Tables");
        this.cboz.toe().getFileChooser().setCurrentDirectory(new lqo(this.cbox));
        this.cboz.aab(new pux(this));
        this.cboz.aab(new puy(this));
        this.cboz.toe().aag(new puz(this));
        this.cboz.toe().aaf(new pva(this));
        this.bwhv.add(this.cboy);
        this.ufb();
        this.cbpc.add(this.cbpa);
        this.cbpc.add(this.cbpd);
        this.cbpc.setBorder(BorderFactory.createTitledBorder(""));
        this.cbpd.getViewport().add((Component)this.cbpe);
        this.cbpe.add(this.cbpf);
        this.cbpf.setTitle("Items In List");
        this.bwhv.add(this.cbpc);
    }

    private void ufb() {
        JScrollPane jScrollPane = new JScrollPane();
        this.trq();
        jScrollPane.getViewport().add(this.bzqv);
        this.bzqv.addMouseListener(new pvb(this));
        this.cbpa.add((Component)jScrollPane, "Center");
        this.cbpa.setBorder(BorderFactory.createTitledBorder(""));
    }

    private void trq() {
        this.cbpb = new DefaultMutableTreeNode("Items");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aac(this.cbpb, sFListItemTree, ngx3);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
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
                    this.aac(var4_6, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bzqv = new JTree(defaultMutableTreeNode);
        this.bzqv.getSelectionModel().setSelectionMode(1);
    }

    void byf(String string) {
        if (string != null && !string.equals("")) {
            this.cboz.setCursor(this.cadz);
            this.cbpg.bjk(String.valueOf(this.cboz.getCurrentDirectory()) + "/" + string);
            this.cboz.setCursor(this.cady);
        }
    }

    void ufc() {
        String string;
        int n;
        if (this.cboz.tfa() != null && this.cboz.tfa().exists() && (n = JOptionPane.showConfirmDialog(this.cboz, "Overriding SFFile ? " + (string = this.cboz.tfa().getAbsolutePath()))) == 0) {
            this.setCursor(this.cadz);
            this.cbpg.aad(string, this.atog);
            this.setCursor(this.cady);
        }
    }

    void aaa(onv onv2, JList jList, Object object) {
        this.byg(String.valueOf(onv2.getCurrentDirectory()) + "/" + object.toString());
    }

    public void byg(String string) {
        nhv.aav(2, "SFShopInventory", "openShopInventoryXMLFile() Opening Shop SFFile :" + string);
        this.atog.clear();
        this.cbpf.removeAll();
        this.cbpf.revalidate();
        List list = this.cbph.bip(string);
        for (int i = 0; i < list.size(); ++i) {
            this.byh((String)list.get(i));
        }
    }

    public void byh(String string) {
        if (this.atog.contains(string)) {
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
        jButton.addActionListener(new pvc(this, string, jPanel));
        jPanel.add((Component)jButton, "East");
        this.cbpf.add((Component)jPanel);
        this.cbpf.revalidate();
        this.cbpf.repaint();
        this.atog.add(string);
    }

    void byi(String string) {
        this.atog.remove(string);
    }

    public void aac(lqo lqo2, lqo lqo3) {
        this.cboz.setCurrentDirectory(lqo2);
        this.cboz.setSelectedFile(lqo3);
    }
}

