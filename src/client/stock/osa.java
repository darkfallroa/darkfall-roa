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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class osa
extends JDialog {
    private JButton byok;
    JTextField byol;
    JTextField byom;
    JTextField bwre;
    private JPanel byon;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JPanel bwcg;
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();
    JTree bxte = null;
    private osd byoo = null;
    njc byop;
    boolean byoq = true;
    boolean byor = false;
    private String byos = "Resource";
    boolean byot = true;

    public osa(Frame frame, boolean bl, njc njc2) {
        this(frame, bl);
        this.byop = njc2;
    }

    public osa(Frame frame, boolean bl, String string, njc njc2) {
        super(frame, bl);
        this.byop = njc2;
        this.byos = string;
        this.cpz();
        this.tes();
    }

    public osa(Frame frame, boolean bl) {
        super(frame, bl);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.byon = new JPanel();
        this.bwcg = new JPanel();
        this.icj = new JLabel();
        this.bwce = new JLabel();
        this.bwre = new JTextField();
        this.byol = new JTextField();
        this.ick = new JLabel();
        this.byom = new JTextField();
        this.byok = new JButton();
        this.setDefaultCloseOperation(2);
        this.byon.setBorder(BorderFactory.createTitledBorder("Resources"));
        this.byon.setLayout(new BorderLayout());
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Resource information"));
        this.icj.setText("Name:");
        this.bwce.setText("Has file:");
        this.ick.setText("Mesh file:");
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.icj).add((Component)this.bwce).add((Component)this.ick)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bwre, -1, 290, Short.MAX_VALUE).add((Component)this.byol, -1, 290, Short.MAX_VALUE).add((Component)this.byom, -1, 290, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwre, -2, -1, -2)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.byol, -2, -1, -2).add((Component)this.bwce)).addPreferredGap(0).add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.ick).add((Component)this.byom, -2, -1, -2)).addContainerGap(13, Short.MAX_VALUE)));
        this.byok.setText("Add");
        GroupLayout groupLayout2 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((Component)this.byon, -1, 372, Short.MAX_VALUE).add((Component)this.bwcg, -1, -1, Short.MAX_VALUE).add(2, (Component)this.byok)).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((Component)this.byon, -2, 536, -2).addPreferredGap(0).add((Component)this.byok).addPreferredGap(0, 8, Short.MAX_VALUE).add((Component)this.bwcg, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    public static void main(String[] stringArray) {
        EventQueue.invokeLater(new osb());
    }

    private void tes() {
        this.bxte = new JTree(this.rul());
        this.bxte.setCellRenderer(new ose(this));
        this.bxte.getSelectionModel().setSelectionMode(1);
        this.bxte.putClientProperty("JTree.lineStyle", "Angled");
        this.byoo = new osd(this, this.bxte, this);
        this.bxte.addMouseListener(this.byoo);
        JScrollPane jScrollPane = new JScrollPane(this.bxte);
        this.byon.add(jScrollPane);
        if (this.byos != null && (this.byos.contains("Items") || this.byos.contains("Resource"))) {
            this.byok.setVisible(true);
            this.byok.addActionListener(new osc(this));
        } else {
            this.byok.setVisible(false);
        }
    }

    protected DefaultTreeModel rul() {
        ngx ngx2 = this.ResourceTree.sgl();
        if (ngx2 == null) {
            nhv.aav(5, "SFXMLResourceTreeView", "createTreeModel() RootNode is null.");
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
        int n = sFListItemTree.arm(this.byos);
        int n2 = SFResourceConstants.uca;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            boolean bl2 = sFListItemTree.adz(ngx3.getType(), n2);
            if (bl || bl2) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var4_7 = new mys(15, ngx3.getType(), ngx3.getName());
                    mys2.add(var4_7);
                } else {
                    var4_7 = new mys(15, ngx3.getType(), ngx3.getName());
                    mys2.add(var4_7);
                    this.aaa(var4_7, sFListItemTree, ngx3);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aab(ngx ngx2, mys mys2) {
        ngx ngx3 = this.ResourceTree.aag(ngx2);
        mys mys3 = null;
        while (ngx3 != null) {
            mys3 = new mys(15, ngx3.getType(), ngx3.getName());
            mys2.add(mys3);
            this.aab(ngx3, mys3);
            ngx3 = this.ResourceTree.aah(ngx3);
        }
    }

    public void brh(boolean bl) {
        this.byot = bl;
    }

    public boolean tqy() {
        return this.byoq;
    }

    public void bri(boolean bl) {
        this.byoq = bl;
    }

    public boolean tqz() {
        return this.byor;
    }

    public void brj(boolean bl) {
        this.byor = bl;
    }
}

