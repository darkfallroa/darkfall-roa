// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import java.awt.event.MouseListener;
import java.util.Collections;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import org.jdesktop.layout.GroupLayout;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class otl
extends JDialog {
    private JPanel bwcf;
    private JScrollPane hzy;
    otk byqu;
    private Vector byqv = new Vector();
    JTree byqw;
    private DefaultMutableTreeNode byqx;
    private SFListItemTree xdk = SFGamelogicInfo.sbz();
    private ngx byqy = this.xdk.sgl();
    boolean byor = false;

    public otl(Frame frame, boolean bl, otk otk2) {
        this(frame, bl);
        this.byqu = otk2;
    }

    public otl(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.hzy = new JScrollPane();
        this.setDefaultCloseOperation(2);
        this.bwcf.setBorder(BorderFactory.createTitledBorder("Skills"));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 334, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hzy, -1, 540, Short.MAX_VALUE));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.bwcf, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new otm());
    }

    private void tes() {
        this.trj();
        this.hzy.getViewport().add(this.byqw);
    }

    private void trj() {
        this.byqx = new DefaultMutableTreeNode(this.byqy.getName());
        this.aaa(this.byqx, this.byqy, this.xdk);
        Collections.sort(this.byqv);
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, ngx ngx2, SFListItemTree sFListItemTree) {
        Object object = sFListItemTree.aag(ngx2);
        while (object != null) {
            if (sFListItemTree.aag((ngx)object) == null) {
                var4_5 = new DefaultMutableTreeNode(((ngx)object).getName());
                defaultMutableTreeNode.add(var4_5);
                this.byqv.add(((ngx)object).getName());
            } else {
                var4_5 = new DefaultMutableTreeNode(((ngx)object).getName());
                defaultMutableTreeNode.add(var4_5);
                this.aaa(var4_5, (ngx)object, sFListItemTree);
            }
            object = sFListItemTree.aah((ngx)object);
        }
        this.byqw = new JTree(defaultMutableTreeNode);
        this.byqw.getSelectionModel().setSelectionMode(1);
        object = new otn(this);
        this.byqw.addMouseListener((MouseListener)object);
    }

    public boolean tqz() {
        return this.byor;
    }

    public void brj(boolean bl) {
        this.byor = bl;
    }
}

