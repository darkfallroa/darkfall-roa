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

public class boe
extends JDialog {
    private JPanel tV;
    private JScrollPane tZ;
    private hof cIk;
    private Vector cIl = new Vector();
    private JTree cIm;
    private DefaultMutableTreeNode cIn;
    private dux cIo = hsj.bvK();
    private fcv cIp = this.cIo.awh();
    private boolean cIq = false;

    public boe(Frame frame, boolean bl2, hof hof2) {
        this(frame, bl2);
        this.cIk = hof2;
    }

    public boe(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.tZ = new JScrollPane();
        this.setDefaultCloseOperation(2);
        this.tV.setBorder(BorderFactory.createTitledBorder("Skills"));
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 334, Short.MAX_VALUE));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.tZ, -1, 540, Short.MAX_VALUE));
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.tV, -1, -1, Short.MAX_VALUE));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new st());
    }

    private void it() {
        this.TX();
        this.tZ.getViewport().add(this.cIm);
    }

    private void TX() {
        this.cIn = new DefaultMutableTreeNode(this.cIp.getName());
        this.a(this.cIn, this.cIp, this.cIo);
        Collections.sort(this.cIl);
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, fcv fcv2, dux dux2) {
        Object object = dux2.d(fcv2);
        while (object != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            if (dux2.d((fcv)object) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(((fcv)object).getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.cIl.add(((fcv)object).getName());
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(((fcv)object).getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.a(defaultMutableTreeNode2, (fcv)object, dux2);
            }
            object = dux2.e((fcv)object);
        }
        this.cIm = new JTree(defaultMutableTreeNode);
        this.cIm.getSelectionModel().setSelectionMode(1);
        object = new hix(this);
        this.cIm.addMouseListener((MouseListener)object);
    }

    public boolean TY() {
        return this.cIq;
    }

    public void dq(boolean bl2) {
        this.cIq = bl2;
    }

    static /* synthetic */ JTree a(boe boe2) {
        return boe2.cIm;
    }

    static /* synthetic */ boolean b(boe boe2) {
        return boe2.cIq;
    }

    static /* synthetic */ hof c(boe boe2) {
        return boe2.cIk;
    }
}

