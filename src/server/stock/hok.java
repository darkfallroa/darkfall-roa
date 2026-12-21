// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.LayoutManager;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultTreeModel;
import org.jdesktop.layout.GroupLayout;

public class hok
extends JDialog {
    private JButton ith;
    private JTextField iti;
    private JTextField itj;
    private JTextField dxC;
    private JPanel fky;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JPanel tW;
    private dux ResourceTree = hsj.bvJ();
    private JTree ftS = null;
    private fih itk = null;
    cba itl;
    private boolean itm = true;
    private boolean cIq = false;
    private String itn = "Resource";
    private boolean ito = true;

    public hok(Frame frame, boolean bl2, cba cba2) {
        this(frame, bl2);
        this.itl = cba2;
    }

    public hok(Frame frame, boolean bl2, String string, cba cba2) {
        super(frame, bl2);
        this.itl = cba2;
        this.itn = string;
        this.hf();
        this.it();
    }

    public hok(Frame frame, boolean bl2) {
        super(frame, bl2);
        this.hf();
        this.it();
    }

    private void hf() {
        this.fky = new JPanel();
        this.tW = new JPanel();
        this.dv = new JLabel();
        this.ajJ = new JLabel();
        this.dxC = new JTextField();
        this.iti = new JTextField();
        this.Nx = new JLabel();
        this.itj = new JTextField();
        this.ith = new JButton();
        this.setDefaultCloseOperation(2);
        this.fky.setBorder(BorderFactory.createTitledBorder("Resources"));
        this.fky.setLayout(new BorderLayout());
        this.tW.setBorder(BorderFactory.createTitledBorder("Resource information"));
        this.dv.setText("Name:");
        this.ajJ.setText("Has file:");
        this.Nx.setText("Mesh file:");
        GroupLayout groupLayout = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dv).add((Component)this.ajJ).add((Component)this.Nx)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.dxC, -1, 290, Short.MAX_VALUE).add((Component)this.iti, -1, 290, Short.MAX_VALUE).add((Component)this.itj, -1, 290, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.dxC, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.iti, -2, -1, -2).add((Component)this.ajJ)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.Nx).add((Component)this.itj, -2, -1, -2)).addContainerGap(13, Short.MAX_VALUE)));
        this.ith.setText("Add");
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.fky, -1, 372, Short.MAX_VALUE).add((Component)this.tW, -1, -1, Short.MAX_VALUE).add(2, (Component)this.ith)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.fky, -2, 536, -2).addPreferredGap(0).add((Component)this.ith).addPreferredGap(0, 8, Short.MAX_VALUE).add((Component)this.tW, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new lcz());
    }

    private void it() {
        this.ftS = new JTree(this.Mb());
        this.ftS.setCellRenderer(new eco(this));
        this.ftS.getSelectionModel().setSelectionMode(1);
        this.ftS.putClientProperty("JTree.lineStyle", "Angled");
        this.itk = new fih(this, this.ftS, this);
        this.ftS.addMouseListener(this.itk);
        JScrollPane jScrollPane = new JScrollPane(this.ftS);
        this.fky.add(jScrollPane);
        if (this.itn != null && (this.itn.contains("Items") || this.itn.contains("Resource"))) {
            this.ith.setVisible(true);
            this.ith.addActionListener(new lcx(this));
        } else {
            this.ith.setVisible(false);
        }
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
        int n2 = dux2.getType(this.itn);
        int n3 = lft.kXQ;
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            boolean bl3 = dux2.isDescendant(fcv3.getType(), n3);
            if (bl2 || bl3) {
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

    private void b(fcv fcv2, og og2) {
        fcv fcv3 = this.ResourceTree.d(fcv2);
        og og3 = null;
        while (fcv3 != null) {
            og3 = new og(15, fcv3.getType(), fcv3.getName());
            og2.add(og3);
            this.b(fcv3, og3);
            fcv3 = this.ResourceTree.e(fcv3);
        }
    }

    public void ls(boolean bl2) {
        this.ito = bl2;
    }

    public boolean btF() {
        return this.itm;
    }

    public void lt(boolean bl2) {
        this.itm = bl2;
    }

    public boolean TY() {
        return this.cIq;
    }

    public void dq(boolean bl2) {
        this.cIq = bl2;
    }

    static /* synthetic */ JTree a(hok hok2) {
        return hok2.ftS;
    }

    static /* synthetic */ boolean b(hok hok2) {
        return hok2.cIq;
    }

    static /* synthetic */ boolean c(hok hok2) {
        return hok2.itm;
    }

    static /* synthetic */ boolean d(hok hok2) {
        return hok2.ito;
    }

    static /* synthetic */ JTextField e(hok hok2) {
        return hok2.dxC;
    }

    static /* synthetic */ JTextField f(hok hok2) {
        return hok2.iti;
    }

    static /* synthetic */ JTextField g(hok hok2) {
        return hok2.itj;
    }
}

