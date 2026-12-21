// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pnn
extends JFrame
implements ActionListener {
    private Dimension bwny = new Dimension(400, 650);
    private final String catp = "n/a";
    nyf bxti = new nyf("Resource Name", "n/a", false);
    nyf bxtj = new nyf("Resource Type", "n/a", false);
    nyf bxtk = new nyf("Has resource file", "n/a", false);
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    private JTree bxte = null;
    private pno catq = null;
    pnk catr;

    public pnn(pnk pnk2) {
        this.catr = pnk2;
        this.setTitle("Selected Resource Type");
        this.setPreferredSize(this.bwny);
        this.tge();
        this.pack();
    }

    private void tge() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BoxLayout(jPanel2, 1));
        jPanel2.setBorder(BorderFactory.createTitledBorder("Resource Info"));
        JLabel jLabel = new JLabel("List of Resources");
        jPanel.add((Component)jLabel, "North");
        this.bxte = new JTree(this.rul());
        this.bxte.setCellRenderer(new pnp(this));
        this.bxte.getSelectionModel().setSelectionMode(1);
        this.bxte.putClientProperty("JTree.lineStyle", "Angled");
        this.catq = new pno(this, this.bxte, this);
        this.bxte.addMouseListener(this.catq);
        JScrollPane jScrollPane = new JScrollPane(this.bxte);
        jPanel.add(jScrollPane);
        this.setLayout(new BorderLayout());
        jPanel2.add(this.bxti);
        jPanel2.add(this.bxtj);
        jPanel2.add(this.bxtk);
        this.add((Component)jPanel, "Center");
        this.add((Component)jPanel2, "South");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    public void nco() {
        this.bxte.setModel(this.rul());
        this.bxte.revalidate();
    }

    protected DefaultTreeModel rul() {
        ngx ngx2 = this.ResourceTree.sgl();
        if (ngx2 == null) {
            return new DefaultTreeModel(new mys(16, 0, "RootNode"));
        }
        mys mys2 = new mys(16, 0, "Items");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(mys2);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx2 = sFListItemTree.sgl();
        this.aaa(mys2, sFListItemTree, ngx2);
        return defaultTreeModel;
    }

    private void aaa(mys mys2, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = sFListItemTree.arm("Resource");
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_6 = new mys(15, ngx3.getType(), ngx3.getName());
                    mys2.add(var4_6);
                } else {
                    var4_6 = new mys(15, ngx3.getType(), ngx3.getName());
                    mys2.add(var4_6);
                    this.aaa(var4_6, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aaa(ngx ngx2, mys mys2) {
        ngx ngx3 = this.ResourceTree.aag(ngx2);
        mys mys3 = null;
        while (ngx3 != null) {
            mys3 = new mys(15, ngx3.getType(), ngx3.getName());
            mys2.add(mys3);
            this.aaa(ngx3, mys3);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
    }

    public void bxn(String string) {
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.bxte.getModel().getRoot();
        TreePath treePath = new TreePath(defaultMutableTreeNode);
        this.bxte.setSelectionPath(treePath);
        this.bxte.setExpandsSelectedPaths(false);
        Enumeration enumeration = defaultMutableTreeNode.breadthFirstEnumeration();
        while (enumeration.hasMoreElements()) {
            mys mys2 = (mys)enumeration.nextElement();
            if (!mys2.getName().toLowerCase().contains(string.toLowerCase())) continue;
            Object[] objectArray = ((DefaultTreeModel)this.bxte.getModel()).getPathToRoot(mys2);
            treePath = new TreePath(objectArray);
            this.bxte.scrollPathToVisible(treePath);
            this.bxte.setSelectionPath(treePath);
        }
    }
}

