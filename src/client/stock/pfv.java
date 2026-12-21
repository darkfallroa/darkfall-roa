// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.l2fprod.common.swing.JTaskPane;
import com.l2fprod.common.swing.JTaskPaneGroup;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.Map;
import java.util.Vector;
import javax.swing.Action;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pfv
extends nzd {
    private nvt bwdk = null;
    private final Dimension bzxw = new Dimension(650, 600);
    int bzxx = 0;
    private JScrollPane bzmg = new JScrollPane();
    private JTaskPane bzmh = new JTaskPane();
    private JTaskPaneGroup bzxy = new JTaskPaneGroup();
    private Action bzxz;
    private Action bzya;
    JPanel bzma = new JPanel(new BorderLayout());
    JPanel bzyb = new JPanel(new BorderLayout());
    private JPanel bzyc = new JPanel(new FlowLayout());
    JButton bzyd = new JButton("Start");
    private static final String bzye = "NONE";
    JPanel bzyf = new JPanel(new BorderLayout());
    private JPanel bzyg = new JPanel(new BorderLayout());
    private JScrollPane bzyh = new JScrollPane();
    private Vector bzyi = new Vector();
    private JList bzyj = new JList(this.bzyi);
    private JPanel bzyk = new JPanel(new BorderLayout());
    private JScrollPane bzyl = new JScrollPane();
    private JTaskPane bzym = new JTaskPane();
    private JTaskPaneGroup bzyn = new JTaskPaneGroup();
    private JPanel bzyo = new JPanel(new FlowLayout());
    private JButton bzyp = new JButton("Add");
    private JButton bzyq = new JButton("Remove");
    private JPanel bzyr = new JPanel(new FlowLayout());
    private JButton bzys = new JButton("Save Land Vehicle SFFile");
    private JButton bzyt = new JButton("<--");
    JPanel bzyu = new JPanel(new BorderLayout());
    private JPanel bzyv = new JPanel(new BorderLayout());
    private JScrollPane bzyw = new JScrollPane();
    Vector bzyx = new Vector();
    private JList bzyy = new JList(this.bzyx);
    private JPanel bzyz = new JPanel(new BorderLayout());
    private JScrollPane bzza = new JScrollPane();
    private JTaskPane bzzb = new JTaskPane();
    private JTaskPaneGroup bzzc = new JTaskPaneGroup();
    private Map yii = SFGamelogicInfo.scb();
    private Vector bzob = new Vector();
    private JPanel bzzd = new JPanel(new BorderLayout());
    private JLabel bzze = new JLabel("Start Spawning Special Effect");
    private JComboBox bzzf = new JComboBox(this.bzob);
    private JPanel bzzg = new JPanel(new BorderLayout());
    private JLabel bzzh = new JLabel("Damage Special Effect");
    private JComboBox bzzi = new JComboBox(this.bzob);
    private JPanel bzzj = new JPanel(new BorderLayout());
    private JLabel bzzk = new JLabel("Kill Special Effect");
    private JComboBox bzzl = new JComboBox(this.bzob);
    private JPanel bzzm = new JPanel(new BorderLayout());
    private JLabel bzzn = new JLabel("Unspawn Special Effect");
    private JComboBox bzzo = new JComboBox(this.bzob);
    private JPanel bzzp = new JPanel(new FlowLayout());
    private JButton bzzq = new JButton("Add");
    private JButton bzzr = new JButton("Remove");
    private JPanel bzzs = new JPanel(new FlowLayout());
    private JButton bzzt = new JButton("Save Water Vessel SFFile");
    private JButton bzzu = new JButton("<--");
    private Map btcf = SFGamelogicInfo.sdu();
    private bbm bzzv = null;
    JTree bysa;
    private DefaultMutableTreeNode bysg;
    private lzh bzzw = new lzh();
    boolean bzzx = true;

    public pfv(boolean bl) {
        super(bl);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentY();
    }

    public pfv() {
        super(false);
        this.setTitle("Vehicles Tool");
        this.setClosable(true);
        this.setSize(this.bzxw);
        this.tge();
    }

    private void tge() {
        this.bzmg.getViewport().add((Component)this.bzmh);
        this.bzmh.add(this.bzxy);
        this.bzxy.setTitle("Vehicles Types");
        this.tya();
        this.bzyb.add((Component)this.bzmg, "Center");
        this.bzyb.add((Component)this.bzyc, "South");
        this.bzyc.add(this.bzyd);
        this.twq();
        this.tyf();
        this.tyg();
        this.bzma.add((Component)this.bzyb, "West");
        this.bwhv.add(this.bzma);
    }

    private void twq() {
        for (Object k : this.yii.keySet()) {
            String string;
            if (!(k instanceof String) || (string = (String)k).startsWith(bzye)) continue;
            this.bzob.add(k);
        }
    }

    private void tya() {
        this.bzyj.addMouseListener(new pfw(this));
        this.bzyj.addKeyListener(new pgh(this));
        this.bzyy.addMouseListener(new pgk(this));
        this.bzyy.addKeyListener(new pgl(this));
        this.bzxz = new pgm(this, "Create Water Vehicle");
        this.bzya = new pgn(this, "Create Land Vehicle");
        this.bzxy.add(this.bzxz);
        this.bzxy.add(this.bzya);
        this.bzyd.addActionListener(new pgo(this));
    }

    void tyb() {
        if (this.bzzv != null) {
            String string = (String)this.bzzf.getSelectedItem();
            this.bzzv.afn(string);
            String string2 = (String)this.bzzi.getSelectedItem();
            this.bzzv.afl(string2);
            String string3 = (String)this.bzzl.getSelectedItem();
            this.bzzv.afm(string3);
            String string4 = (String)this.bzzo.getSelectedItem();
            this.bzzv.afx(string4);
        }
    }

    void tyc() {
        int n = this.bzyy.getSelectedIndex();
        if (n != -1) {
            String string = (String)this.bzyy.getSelectedValue();
            int n2 = SFGamelogicInfo.sby().arm(string);
            if (n2 != -1) {
                this.bzzv = (bbm)this.btcf.get(new Integer(n2));
                String string2 = this.bzzv.ckw();
                String string3 = this.bzzv.cku();
                String string4 = this.bzzv.ckv();
                String string5 = this.bzzv.clg();
                this.bsb(true);
                this.bzzf.setSelectedItem(string2);
                this.bzzi.setSelectedItem(string3);
                this.bzzl.setSelectedItem(string4);
                this.bzzo.setSelectedItem(string5);
            }
        }
    }

    void tyd() {
    }

    void tye() {
        int n = this.bzyj.getSelectedIndex();
        if (n != -1) {
            String string = (String)this.bzyj.getSelectedValue();
            int n2 = SFGamelogicInfo.sby().arm(string);
            if (n2 != -1) {
                // empty if block
            }
        }
    }

    void edl(int n) {
        switch (n) {
            case 1: {
                this.bzyx.removeAllElements();
                for (Integer n2 : this.btcf.keySet()) {
                    String string = SFGamelogicInfo.sby().dww(n2);
                    if (this.bzyx.contains(string) || string == null || string.trim().equals("")) continue;
                    this.bzyx.add(string);
                }
                this.bzyy.setListData(this.bzyx);
                this.bzyy.revalidate();
                if (this.bzyx.size() != 0) break;
                this.bsb(false);
                break;
            }
            case 2: {
                this.bzyi.removeAllElements();
            }
        }
    }

    private void bsb(boolean bl) {
        this.bzzf.setEnabled(bl);
        this.bzzi.setEnabled(bl);
        this.bzzl.setEnabled(bl);
        this.bzzo.setEnabled(bl);
    }

    private void tyf() {
        Dimension dimension = new Dimension(180, 25);
        this.bzyv.add((Component)this.bzyw, "Center");
        this.bzyv.add((Component)this.bzzp, "South");
        this.bzyw.getViewport().add(this.bzyy);
        this.bzyv.setBorder(BorderFactory.createTitledBorder("Water Vehicles"));
        this.bzza.getViewport().add((Component)this.bzzb);
        this.bzzb.add(this.bzzc);
        this.bzzc.setTitle("Water Vehicle Attributes");
        this.bzzc.add((Component)this.bzzd);
        this.bzzc.add((Component)this.bzzg);
        this.bzzc.add((Component)this.bzzj);
        this.bzzc.add((Component)this.bzzm);
        this.bzzd.add((Component)this.bzze, "West");
        this.bzzd.setOpaque(false);
        this.bzzd.add((Component)this.bzzf, "Center");
        this.bzze.setPreferredSize(dimension);
        this.bzze.setOpaque(false);
        this.bzzf.addItemListener(new pgp(this));
        this.bzzg.add((Component)this.bzzh, "West");
        this.bzzg.setOpaque(false);
        this.bzzg.add((Component)this.bzzi, "Center");
        this.bzzh.setPreferredSize(dimension);
        this.bzzh.setOpaque(false);
        this.bzzi.addItemListener(new pgq(this));
        this.bzzj.add((Component)this.bzzk, "West");
        this.bzzj.setOpaque(false);
        this.bzzj.add((Component)this.bzzl, "Center");
        this.bzzl.addItemListener(new pfx(this));
        this.bzzk.setPreferredSize(dimension);
        this.bzzk.setOpaque(false);
        this.bzzm.add((Component)this.bzzn, "West");
        this.bzzm.setOpaque(false);
        this.bzzm.add((Component)this.bzzo, "Center");
        this.bzzo.addItemListener(new pfy(this));
        this.bzzn.setPreferredSize(dimension);
        this.bzzn.setOpaque(false);
        this.bzzp.add(this.bzzq);
        this.bzzq.addActionListener(new pfz(this));
        this.bzzp.add(this.bzzr);
        this.bzzr.addActionListener(new pga(this));
        this.bzzt.addActionListener(new pgb(this));
        this.bzyz.add((Component)this.bzza, "Center");
        this.bzyz.setBorder(BorderFactory.createTitledBorder(""));
        this.bzyz.add((Component)this.bzzs, "South");
        this.bzyu.add((Component)this.bzyv, "West");
        this.bzyu.add((Component)this.bzyz, "Center");
        this.bzzs.add(this.bzzt);
        this.bzzs.add(this.bzzu);
        this.bzzu.addActionListener(new pgc(this));
    }

    void edm(int n) {
        switch (n) {
            case 1: {
                this.tyi();
                break;
            }
            case 2: {
                this.tyk();
            }
        }
    }

    private void tyg() {
        this.bzyg.add((Component)this.bzyh, "West");
        this.bzyg.add((Component)this.bzyo, "South");
        this.bzyh.getViewport().add(this.bzyj);
        this.bzyg.setBorder(BorderFactory.createTitledBorder("Land Vehicles"));
        this.bzyl.getViewport().add((Component)this.bzym);
        this.bzym.add(this.bzyn);
        this.bzyn.setTitle("Land Vehicle Attributes");
        this.bzyo.add(this.bzyp);
        this.bzyp.addActionListener(new pgd(this));
        this.bzyo.add(this.bzyq);
        this.bzyq.addActionListener(new pge(this));
        this.bzys.addActionListener(new pgf(this));
        this.bzyk.add((Component)this.bzyl, "Center");
        this.bzyk.add((Component)this.bzyr, "South");
        this.bzyk.setBorder(BorderFactory.createTitledBorder(""));
        this.bzyf.add((Component)this.bzyg, "West");
        this.bzyf.add((Component)this.bzyk, "Center");
        this.bzyr.add(this.bzys);
        this.bzyr.add(this.bzyt);
        this.bzyt.addActionListener(new pgg(this));
    }

    void abq(String string, int n) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle(string);
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add " + string);
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pgi(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.abr(string, n);
        jScrollPane.getViewport().add(this.bysa);
        jButton.addActionListener(new pgj(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.bzxw.getWidth() / 2, (int)this.bzxw.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void abr(String string, int n) {
        this.bysg = new DefaultMutableTreeNode(string);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aaa(this.bysg, sFListItemTree, ngx3, n);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aaa(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2, int n) {
        int n2 = SFResourceConstants.ulv;
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            boolean bl = sFListItemTree.adz(ngx3.getType(), n2);
            if (bl) {
                if (sFListItemTree.aag(ngx3) == null) {
                    var5_7 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_7);
                } else {
                    var5_7 = new DefaultMutableTreeNode(ngx3.getName());
                    defaultMutableTreeNode.add(var5_7);
                    this.aaa(var5_7, sFListItemTree, ngx3, n);
                }
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bysa = new JTree(defaultMutableTreeNode);
        this.bysa.getSelectionModel().setSelectionMode(1);
    }

    void bwz(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n != -1) {
            bbm bbm2 = new bbm();
            bbm2.are(n);
            this.btcf.put(new Integer(n), bbm2);
            this.bzyx.add(string);
            this.bzyy.setListData(this.bzyx);
            this.bzyy.revalidate();
        } else {
            JOptionPane.showInternalMessageDialog(this.bzma, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    void bxa(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n == -1) {
            JOptionPane.showInternalMessageDialog(this.bzma, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    void tyh() {
        String string = (String)this.bzyy.getSelectedValue();
        if (string != null && JOptionPane.showInternalConfirmDialog(this, "Are you sure that you\n want to remove " + string) == 0) {
            int n = SFGamelogicInfo.sby().arm(string);
            this.btcf.remove(new Integer(n));
            this.bzyx.remove(string);
            this.bzyy.revalidate();
            this.bzzv = null;
            this.bsb(false);
        }
    }

    private void tyi() {
        if (this.bzzv != null) {
            this.tyb();
        }
        this.bzzw.qqd();
        JOptionPane.showInternalMessageDialog(this, "Water Vessel Info SFFile Saved");
    }

    void tyj() {
    }

    private void tyk() {
    }
}

