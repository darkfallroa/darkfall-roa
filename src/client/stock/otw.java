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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class otw
extends JDialog {
    protected JPanel bwhb;
    protected JList bwld;
    protected JScrollPane byrz;
    protected JTree bysa;
    protected JPanel bysb;
    protected JTextField bysc;
    protected JButton bysd;
    protected JButton byse;
    protected JLabel ick;
    protected JPanel bwih;
    protected JScrollPane hzz;
    Vector bysf = new Vector();
    private DefaultMutableTreeNode bysg;

    public otw(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.trp();
    }

    private void cpz() {
        this.bwhb = new JPanel();
        this.byrz = new JScrollPane();
        this.bwld = new JList();
        this.bwih = new JPanel();
        this.bysb = new JPanel();
        this.ick = new JLabel();
        this.bysc = new JTextField();
        this.byse = new JButton();
        this.hzz = new JScrollPane();
        this.bysd = new JButton();
        this.setDefaultCloseOperation(2);
        this.setTitle("Double click to add and remove actions");
        this.setResizable(false);
        this.byrz.setBorder(BorderFactory.createTitledBorder("Search For Monsters"));
        this.byrz.setViewportView(this.bwld);
        GroupLayout groupLayout = new GroupLayout(this.bwhb);
        this.bwhb.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addComponent(this.byrz, -1, 335, Short.MAX_VALUE).addContainerGap()));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout.createSequentialGroup().addGap(11, 11, 11).addComponent(this.byrz, -1, 537, Short.MAX_VALUE)));
        this.ick.setText("Monster Type");
        this.byse.setText("Search Tree");
        GroupLayout groupLayout2 = new GroupLayout(this.bysb);
        this.bysb.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addComponent(this.ick, -2, 72, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bysc, -2, 108, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.byse, -1, 115, Short.MAX_VALUE).addContainerGap()));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ick, -2, 18, -2).addComponent(this.bysc, -2, -1, -2).addComponent(this.byse)));
        this.hzz.setBorder(BorderFactory.createTitledBorder("All Monsters "));
        GroupLayout groupLayout3 = new GroupLayout(this.bwih);
        this.bwih.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.hzz, GroupLayout.Alignment.TRAILING, -1, 325, Short.MAX_VALUE).addGroup(groupLayout3.createSequentialGroup().addComponent(this.bysb, -1, -1, Short.MAX_VALUE).addContainerGap()))));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout3.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addComponent(this.bysb, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.hzz, -2, 497, -2).addGap(62, 62, 62)));
        this.bysd.setText("Search");
        GroupLayout groupLayout4 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bwih, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.bwhb, -2, -1, -2).addContainerGap()).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addContainerGap(620, Short.MAX_VALUE).addComponent(this.bysd).addGap(21, 21, 21)));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addGroup(groupLayout4.createSequentialGroup().addContainerGap().addComponent(this.bwih, 0, 537, Short.MAX_VALUE)).addComponent(this.bwhb, -1, -1, Short.MAX_VALUE)).addGap(11, 11, 11).addComponent(this.bysd).addContainerGap()));
        this.pack();
    }

    private void trp() {
        this.trq();
        this.trr();
    }

    private void trq() {
        this.bysg = new DefaultMutableTreeNode("Monster Types");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            int n = sFListItemTree.arm(SFGamelogicInfo.sby().dww(SFResourceConstants.ucg));
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                ngx ngx4 = sFListItemTree.aag(ngx3);
                while (ngx4 != null) {
                    this.aac(this.bysg, sFListItemTree, ngx4);
                    ngx4 = sFListItemTree.aah(ngx4);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = sFListItemTree.arm(SFGamelogicInfo.sby().dww(SFResourceConstants.ucl));
        int n2 = sFListItemTree.arm(SFGamelogicInfo.sby().dww(SFResourceConstants.ucn));
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            boolean bl2 = sFListItemTree.adz(ngx3.getType(), n2);
            if (bl && bl2) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_7 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_7);
                } else {
                    var4_7 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var4_7);
                    this.aac(var4_7, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bysa = new JTree(defaultMutableTreeNode);
        this.bysa.getSelectionModel().setSelectionMode(1);
        this.hzz.setViewportView(this.bysa);
    }

    private void trr() {
        this.bwld.addMouseListener(new otx(this));
        this.bwld.addKeyListener(new oty(this));
        this.bysa.addMouseListener(new otz(this));
        this.bysd.addActionListener(new oua(this));
        this.byse.addActionListener(new oub(this));
    }

    public TreePath aaa(JTree jTree, String[] stringArray) {
        TreeNode treeNode = (TreeNode)jTree.getModel().getRoot();
        return this.aaa(jTree, new TreePath(treeNode), stringArray, 0, true);
    }

    private TreePath aaa(JTree jTree, TreePath treePath, Object[] objectArray, int n, boolean bl) {
        TreeNode treeNode = (TreeNode)treePath.getLastPathComponent();
        Object object = treeNode;
        if (bl) {
            object = object.toString();
        }
        if (object.equals(objectArray[n])) {
            if (n == objectArray.length - 1) {
                return treePath;
            }
            if (treeNode.getChildCount() >= 0) {
                Enumeration enumeration = treeNode.children();
                while (enumeration.hasMoreElements()) {
                    TreeNode treeNode2 = (TreeNode)enumeration.nextElement();
                    TreePath treePath2 = treePath.pathByAddingChild(treeNode2);
                    TreePath treePath3 = this.aaa(jTree, treePath2, objectArray, n + 1, bl);
                    if (treePath3 == null) continue;
                    return treePath3;
                }
            }
        }
        return null;
    }

    void trs() {
        Object e = this.bwld.getSelectedValue();
        if (e != null) {
            this.bysf.remove(e);
            this.bwld.setListData(this.bysf);
            this.bwld.repaint();
        }
    }

    void bwq(String string) {
        if (!this.bysf.contains(string)) {
            this.bysf.add(string);
            this.bwld.setListData(this.bysf);
        }
    }

    void trt() {
        this.setVisible(false);
    }

    public ArrayList tru() {
        ArrayList arrayList = ner.rzj();
        for (String string : this.bysf) {
            arrayList.add(SFGamelogicInfo.sby().arm(string));
        }
        return arrayList;
    }
}

