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

public class inj
extends JFrame
implements ActionListener {
    private Dimension dP = new Dimension(400, 650);
    private final String ftO = "n/a";
    cj ftP = new cj("Resource Name", "n/a", false);
    cj ftQ = new cj("Resource Type", "n/a", false);
    cj ftR = new cj("Has resource file", "n/a", false);
    private dux ResourceTree = hsj.bvJ();
    private JTree ftS = null;
    private jho iZd = null;
    cba itl;

    public inj(cba cba2) {
        this.itl = cba2;
        this.setTitle("Selected Resource Type");
        this.setPreferredSize(this.dP);
        this.bX();
        this.pack();
    }

    private void bX() {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new BoxLayout(jPanel2, 1));
        jPanel2.setBorder(BorderFactory.createTitledBorder("Resource Info"));
        JLabel jLabel = new JLabel("List of Resources");
        jPanel.add((Component)jLabel, "North");
        this.ftS = new JTree(this.Mb());
        this.ftS.setCellRenderer(new aqq(this));
        this.ftS.getSelectionModel().setSelectionMode(1);
        this.ftS.putClientProperty("JTree.lineStyle", "Angled");
        this.iZd = new jho(this, this.ftS, this);
        this.ftS.addMouseListener(this.iZd);
        JScrollPane jScrollPane = new JScrollPane(this.ftS);
        jPanel.add(jScrollPane);
        this.setLayout(new BorderLayout());
        jPanel2.add(this.ftP);
        jPanel2.add(this.ftQ);
        jPanel2.add(this.ftR);
        this.add((Component)jPanel, "Center");
        this.add((Component)jPanel2, "South");
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
    }

    public void Gw() {
        this.ftS.setModel(this.Mb());
        this.ftS.revalidate();
    }

    protected DefaultTreeModel Mb() {
        fcv fcv2 = this.ResourceTree.awh();
        if (fcv2 == null) {
            dkh.c(5, "SFXMLResourceTreeView", "createTreeModel() RootNode is null.");
            return new DefaultTreeModel(new og(16, 0, "RootNode"));
        }
        og og2 = new og(16, 0, "Items");
        DefaultTreeModel defaultTreeModel = new DefaultTreeModel(og2);
        dux dux2 = hsj.bvJ();
        fcv2 = dux2.awh();
        this.a(og2, dux2, fcv2);
        return defaultTreeModel;
    }

    private void a(og og2, dux dux2, fcv fcv2) {
        int n2 = dux2.getType("Resource");
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                og og3;
                if (dux2.d(fcv3) == null) {
                    og3 = new og(15, fcv3.getType(), fcv3.getName());
                    og2.add(og3);
                } else {
                    og3 = new og(15, fcv3.getType(), fcv3.getName());
                    og2.add(og3);
                    this.a(og3, dux2, fcv3);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void a(fcv fcv2, og og2) {
        fcv fcv3 = this.ResourceTree.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(15, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.a(fcv3, og3);
            fcv3 = this.ResourceTree.e(fcv3);
        }
    }

    public void nZ(String string) {
        dkh.c(0, "SFResourceTypeChooser", "setSelectedNode() Searching For Node :" + string);
        DefaultMutableTreeNode defaultMutableTreeNode = (DefaultMutableTreeNode)this.ftS.getModel().getRoot();
        TreePath treePath = new TreePath(defaultMutableTreeNode);
        this.ftS.setSelectionPath(treePath);
        this.ftS.setExpandsSelectedPaths(false);
        Enumeration enumeration = defaultMutableTreeNode.breadthFirstEnumeration();
        while (enumeration.hasMoreElements()) {
            og og2 = (og)enumeration.nextElement();
            if (og2.getName().toLowerCase().contains(string.toLowerCase())) {
                Object[] objectArray = ((DefaultTreeModel)this.ftS.getModel()).getPathToRoot(og2);
                treePath = new TreePath(objectArray);
                this.ftS.scrollPathToVisible(treePath);
                this.ftS.setSelectionPath(treePath);
                continue;
            }
            dkh.c(0, "SFResourceTypeChooser", "setSelectedNode() Tree Node Name :" + og2.getName());
        }
    }
}

