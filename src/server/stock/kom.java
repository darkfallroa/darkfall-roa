// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Frame;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.LayoutStyle;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

public class kom
extends JDialog {
    protected JPanel hfO;
    protected JList jUG;
    protected JScrollPane kFo;
    protected JTree alN;
    protected JPanel kFp;
    protected JTextField jtt;
    protected JButton kFq;
    protected JButton kFr;
    protected JLabel Nx;
    protected JPanel tX;
    protected JScrollPane ua;
    private Vector kFs = new Vector();
    private DefaultMutableTreeNode alO;

    public kom(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.cdp();
    }

    private void hf() {
        this.hfO = new JPanel();
        this.kFo = new JScrollPane();
        this.jUG = new JList();
        this.tX = new JPanel();
        this.kFp = new JPanel();
        this.Nx = new JLabel();
        this.jtt = new JTextField();
        this.kFr = new JButton();
        this.ua = new JScrollPane();
        this.kFq = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Double click to add and remove actions");
        this.setResizable(false);
        this.kFo.setBorder(BorderFactory.createTitledBorder("Search For Monsters"));
        this.kFo.setViewportView(this.jUG);
        GroupLayout groupLayout = new GroupLayout(this.hfO);
        this.hfO.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.kFo, -1, 335, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addGap(11, 11, 11).addComponent(this.kFo, -1, 537, Short.MAX_VALUE)));
        this.Nx.setText("Monster Type");
        this.kFr.setText("Search Tree");
        GroupLayout groupLayout2 = new GroupLayout(this.kFp);
        this.kFp.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.Nx, -2, 72, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.jtt, -2, 108, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.kFr, -1, 115, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.Nx, -2, 18, -2).addComponent(this.jtt, -2, -1, -2).addComponent(this.kFr)));
        this.ua.setBorder(BorderFactory.createTitledBorder("All Monsters "));
        GroupLayout groupLayout3 = new GroupLayout(this.tX);
        this.tX.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.ua, GroupLayout.Alignment.TRAILING, -1, 325, Short.MAX_VALUE).addGroup(groupLayout3.createSequentialGroup().addComponent(this.kFp, -1, -1, Short.MAX_VALUE).addContainerGap()))));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.kFp, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.ua, -2, 497, -2).addGap(62, 62, 62)));
        this.kFq.setText("Search");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.tX, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hfO, -2, -1, -2).addContainerGap()).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap(620, Short.MAX_VALUE).addComponent(this.kFq).addGap(21, 21, 21)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.tX, 0, 537, Short.MAX_VALUE)).addComponent(this.hfO, -1, -1, Short.MAX_VALUE)).addGap(11, 11, 11).addComponent(this.kFq).addContainerGap()));
        this.pack();
    }

    private void cdp() {
        this.ue();
        this.cdq();
    }

    private void ue() {
        this.alO = new DefaultMutableTreeNode("Monster Types");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            int n2 = dux2.getType(hsj.bvJ().getName(lft.kXW));
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                fcv fcv4 = dux2.d(fcv3);
                while (fcv4 != null) {
                    this.b(this.alO, dux2, fcv4);
                    fcv4 = dux2.e(fcv4);
                }
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = dux2.getType(hsj.bvJ().getName(lft.kYb));
        int n3 = dux2.getType(hsj.bvJ().getName(lft.kYd));
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            boolean bl3 = dux2.isDescendant(fcv3.getType(), n3);
            if (bl2 && bl3) {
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
        this.alN = new JTree(defaultMutableTreeNode);
        this.alN.getSelectionModel().setSelectionMode(1);
        this.ua.setViewportView(this.alN);
    }

    private void cdq() {
        this.jUG.addMouseListener(new fgo(this));
        this.jUG.addKeyListener(new fgn(this));
        this.alN.addMouseListener(new fgt(this));
        this.kFq.addActionListener(new fgq(this));
        this.kFr.addActionListener(new fhb(this));
    }

    public TreePath a(JTree jTree, String[] stringArray) {
        TreeNode treeNode = (TreeNode)jTree.getModel().getRoot();
        return this.a(jTree, new TreePath(treeNode), stringArray, 0, true);
    }

    private TreePath a(JTree jTree, TreePath treePath, Object[] objectArray, int n2, boolean bl2) {
        TreeNode treeNode = (TreeNode)treePath.getLastPathComponent();
        Object object = treeNode;
        if (bl2) {
            object = object.toString();
        }
        if (object.equals(objectArray[n2])) {
            if (n2 == objectArray.length - 1) {
                return treePath;
            }
            if (treeNode.getChildCount() >= 0) {
                Enumeration enumeration = treeNode.children();
                while (enumeration.hasMoreElements()) {
                    TreeNode treeNode2 = (TreeNode)enumeration.nextElement();
                    TreePath treePath2 = treePath.pathByAddingChild(treeNode2);
                    TreePath treePath3 = this.a(jTree, treePath2, objectArray, n2 + 1, bl2);
                    if (treePath3 == null) continue;
                    return treePath3;
                }
            }
        }
        return null;
    }

    private void cdr() {
        Object e2 = this.jUG.getSelectedValue();
        if (e2 != null) {
            this.kFs.remove(e2);
            this.jUG.setListData(this.kFs);
            this.jUG.repaint();
        }
    }

    private void qx(String string) {
        if (!this.kFs.contains(string)) {
            this.kFs.add(string);
            this.jUG.setListData(this.kFs);
        }
    }

    private void cds() {
        this.setVisible(false);
    }

    public ArrayList cdt() {
        ArrayList arrayList = kvs.cgy();
        for (String string : this.kFs) {
            arrayList.add(hsj.bvJ().getType(string));
        }
        return arrayList;
    }

    static /* synthetic */ void a(kom kom2) {
        kom2.cdr();
    }

    static /* synthetic */ Vector b(kom kom2) {
        return kom2.kFs;
    }

    static /* synthetic */ void a(kom kom2, String string) {
        kom2.qx(string);
    }

    static /* synthetic */ void c(kom kom2) {
        kom2.cds();
    }
}

