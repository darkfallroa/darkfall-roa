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
import java.text.DecimalFormat;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pcr
extends nzd {
    private nvt bwdk = null;
    private final Dimension bzlz = new Dimension(650, 600);
    private JPanel bzma = new JPanel(new BorderLayout());
    private JPanel bzmb = new JPanel(new BorderLayout());
    private JScrollPane bzmc = new JScrollPane();
    Vector bzmd = new Vector();
    private JList bzme = new JList(this.bzmd);
    private JPanel bzmf = new JPanel(new FlowLayout());
    private JButton bwhl = new JButton("Add");
    private JButton bwhm = new JButton("Remove");
    private JScrollPane bzmg = new JScrollPane();
    private JTaskPane bzmh = new JTaskPane();
    private JTaskPaneGroup bzmi = new JTaskPaneGroup();
    private JPanel bzmj = new JPanel(new BorderLayout());
    private JLabel bzmk = new JLabel("Missile Type");
    private Vector bzml = new Vector();
    private JComboBox bzmm = new JComboBox(this.bzml);
    private JPanel bzmn = new JPanel(new BorderLayout());
    private JLabel bzmo = new JLabel("Radius");
    JSlider bzmp = new JSlider(0, 1000);
    JFormattedTextField bzmq = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzmr = new JPanel(new BorderLayout());
    private JLabel bzms = new JLabel("Damage Type");
    JTextField bzmt = new JTextField();
    JButton bzmu = new JButton("Effect");
    private JPanel bzmv = new JPanel(new BorderLayout());
    private JLabel bzmw = new JLabel("Damage Type 2");
    JTextField bzmx = new JTextField();
    JButton bzmy = new JButton("Effect");
    private JPanel bzmz = new JPanel(new BorderLayout());
    private JLabel bzna = new JLabel("Damage");
    JSlider bznb = new JSlider(-1000, 1000);
    JFormattedTextField bznc = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bznd = new JPanel(new BorderLayout());
    private JLabel bzne = new JLabel("Ammo");
    JSlider bznf = new JSlider(-1, 1000);
    JFormattedTextField bzng = new JFormattedTextField(new DecimalFormat("#"));
    private JPanel bznh = new JPanel(new BorderLayout());
    private JLabel bzni = new JLabel("Max Speed");
    JSlider bznj = new JSlider(0, 40);
    JFormattedTextField bznk = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bznl = new JPanel(new BorderLayout());
    private JLabel bznm = new JLabel("Yaw Turn Angle");
    JSlider bznn = new JSlider(0, 31);
    JFormattedTextField bzno = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bznp = new JPanel(new BorderLayout());
    private JLabel bznq = new JLabel("Pitch Turn Angle");
    JSlider bznr = new JSlider(0, 31);
    JFormattedTextField bzns = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bznt = new JPanel(new BorderLayout());
    private JLabel bznu = new JLabel("Reload Timer");
    JSlider bznv = new JSlider(0, 1000);
    JFormattedTextField bznw = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bznx = new JPanel(new BorderLayout());
    private JLabel bzny = new JLabel("Acceleration Time");
    JSlider bznz = new JSlider(0, 50);
    JFormattedTextField bzoa = new JFormattedTextField(new DecimalFormat("#.0"));
    private Map yii = SFGamelogicInfo.scb();
    private Vector bzob = new Vector();
    private static final String bzoc = "NONE";
    private JPanel bzod = new JPanel(new BorderLayout());
    private JLabel bzoe = new JLabel("Spawn Effect");
    private JComboBox bzof = new JComboBox(this.bzob);
    private JPanel bzog = new JPanel(new BorderLayout());
    private JLabel bzoh = new JLabel("Damage Effect");
    private JComboBox bzoi = new JComboBox(this.bzob);
    private JPanel bzoj = new JPanel(new BorderLayout());
    private JLabel bzok = new JLabel("Kill Effect");
    private JComboBox bzol = new JComboBox(this.bzob);
    private JPanel bzom = new JPanel(new BorderLayout());
    private JLabel bzon = new JLabel("No Ammo Effect");
    private JComboBox bzoo = new JComboBox(this.bzob);
    private JPanel bzop = new JPanel(new FlowLayout(2));
    private JButton bxfs = new JButton("Save Cannon Info List SFFile");
    JTree bysa;
    private DefaultMutableTreeNode bysg;
    JTree bzoq;
    private DefaultMutableTreeNode bzor;
    private lza bzos = new lza();
    private Map btco = SFGamelogicInfo.scj();
    cks bzot = null;

    public pcr() {
        super(false);
        this.setTitle("Gun Cannon Tool");
        this.setClosable(true);
        this.setSize(this.bzlz);
        this.twq();
        this.tge();
        this.twr();
        this.twy();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentY();
    }

    private void twq() {
        for (Object k : this.yii.keySet()) {
            String string;
            if (!(k instanceof String) || (string = (String)k).startsWith(bzoc)) continue;
            this.bzob.add(k);
        }
    }

    private void tge() {
        this.twu();
        if (this.bzmd.size() == 0) {
            this.bsb(false);
        }
        Dimension dimension = new Dimension(80, 25);
        this.bzmg.getViewport().add((Component)this.bzmh);
        this.bzmh.add(this.bzmi);
        this.bzmi.setTitle("Cannon Attributes");
        this.bzma.add((Component)this.bzmb, "West");
        this.bzma.add((Component)this.bzmg, "Center");
        this.bzma.add((Component)this.bzop, "South");
        this.bzmb.add((Component)this.bzmc, "Center");
        this.bzmb.add((Component)this.bzmf, "South");
        this.bzmc.getViewport().add(this.bzme);
        this.bzmb.setBorder(BorderFactory.createTitledBorder("Cannon Guns"));
        this.bzmf.add(this.bwhl);
        this.bzmf.add(this.bwhm);
        this.bzop.add(this.bxfs);
        this.bzmi.add((Component)this.bzmj);
        this.bzmi.add((Component)this.bzmn);
        this.bzmi.add((Component)this.bzmr);
        this.bzmi.add((Component)this.bzmv);
        this.bzmi.add((Component)this.bzmz);
        this.bzmi.add((Component)this.bznd);
        this.bzmi.add((Component)this.bznh);
        this.bzmi.add((Component)this.bznl);
        this.bzmi.add((Component)this.bznp);
        this.bzmi.add((Component)this.bznx);
        this.bzmi.add((Component)this.bznt);
        this.bzmi.add((Component)this.bzod);
        this.bzmi.add((Component)this.bzog);
        this.bzmi.add((Component)this.bzoj);
        this.bzmi.add((Component)this.bzom);
        this.bzmj.add((Component)this.bzmk, "West");
        this.bzmj.setOpaque(false);
        this.bzmj.add((Component)this.bzmm, "Center");
        this.bzmk.setPreferredSize(dimension);
        this.bzmk.setOpaque(false);
        this.bzmn.add((Component)this.bzmo, "West");
        this.bzmn.setOpaque(false);
        this.bzmn.add((Component)this.bzmp, "Center");
        this.bzmp.setOpaque(false);
        this.bzmp.setValue(0);
        this.bzmn.add((Component)this.bzmq, "East");
        this.bzmq.setPreferredSize(new Dimension(40, 25));
        this.bzmq.setText("0.0");
        this.bzmo.setPreferredSize(dimension);
        this.bzmo.setOpaque(false);
        this.bzmr.add((Component)this.bzms, "West");
        this.bzmr.setOpaque(false);
        this.bzmr.add((Component)this.bzmt, "Center");
        this.bzmt.setEditable(false);
        this.bzmr.add((Component)this.bzmu, "East");
        this.bzms.setPreferredSize(dimension);
        this.bzms.setOpaque(false);
        this.bzmv.add((Component)this.bzmw, "West");
        this.bzmv.setOpaque(false);
        this.bzmv.add((Component)this.bzmx, "Center");
        this.bzmx.setEditable(false);
        this.bzmv.add((Component)this.bzmy, "East");
        this.bzmw.setPreferredSize(dimension);
        this.bzmw.setOpaque(false);
        this.bzmz.add((Component)this.bzna, "West");
        this.bzmz.setOpaque(false);
        this.bzmz.add((Component)this.bznb, "Center");
        this.bznb.setOpaque(false);
        this.bznb.setValue(0);
        this.bznc.setText("0.0");
        this.bzmz.add((Component)this.bznc, "East");
        this.bznc.setPreferredSize(new Dimension(40, 25));
        this.bzna.setPreferredSize(dimension);
        this.bzna.setOpaque(false);
        this.bznd.add((Component)this.bzne, "West");
        this.bznd.setOpaque(false);
        this.bznd.add((Component)this.bznf, "Center");
        this.bznf.setOpaque(false);
        this.bznf.setValue(0);
        this.bzng.setText("0");
        this.bznd.add((Component)this.bzng, "East");
        this.bzng.setPreferredSize(new Dimension(40, 25));
        this.bzne.setPreferredSize(dimension);
        this.bzne.setOpaque(false);
        this.bznh.add((Component)this.bzni, "West");
        this.bznh.setOpaque(false);
        this.bznh.add((Component)this.bznj, "Center");
        this.bznj.setOpaque(false);
        this.bznj.setValue(0);
        this.bznk.setText("0.0");
        this.bznh.add((Component)this.bznk, "East");
        this.bznk.setPreferredSize(new Dimension(40, 25));
        this.bzni.setPreferredSize(dimension);
        this.bzni.setOpaque(false);
        this.bznl.add((Component)this.bznm, "West");
        this.bznl.setOpaque(false);
        this.bznl.add((Component)this.bznn, "Center");
        this.bznn.setOpaque(false);
        this.bznn.setValue(0);
        this.bzno.setText("0.0");
        this.bznl.add((Component)this.bzno, "East");
        this.bzno.setPreferredSize(new Dimension(40, 25));
        this.bznm.setPreferredSize(dimension);
        this.bznm.setOpaque(false);
        this.bznp.add((Component)this.bznq, "West");
        this.bznp.setOpaque(false);
        this.bznp.add((Component)this.bznr, "Center");
        this.bznr.setOpaque(false);
        this.bznr.setValue(0);
        this.bzns.setText("0.0");
        this.bznp.add((Component)this.bzns, "East");
        this.bzns.setPreferredSize(new Dimension(40, 25));
        this.bznq.setPreferredSize(dimension);
        this.bznq.setOpaque(false);
        this.bznx.add((Component)this.bzny, "West");
        this.bznx.setOpaque(false);
        this.bznx.add((Component)this.bznz, "Center");
        this.bznz.setOpaque(false);
        this.bznz.setValue(0);
        this.bzoa.setText("0.0");
        this.bznx.add((Component)this.bzoa, "East");
        this.bzoa.setPreferredSize(new Dimension(40, 25));
        this.bzny.setPreferredSize(dimension);
        this.bzny.setOpaque(false);
        this.bznt.add((Component)this.bznu, "West");
        this.bznt.setOpaque(false);
        this.bznt.add((Component)this.bznv, "Center");
        this.bznv.setOpaque(false);
        this.bznv.setValue(0);
        this.bznw.setText("0.0");
        this.bznt.add((Component)this.bznw, "East");
        this.bznw.setPreferredSize(new Dimension(40, 25));
        this.bznu.setPreferredSize(dimension);
        this.bznu.setOpaque(false);
        this.bzod.add((Component)this.bzoe, "West");
        this.bzod.setOpaque(false);
        this.bzod.add((Component)this.bzof, "Center");
        this.bzoe.setPreferredSize(dimension);
        this.bzoe.setOpaque(false);
        this.bzog.add((Component)this.bzoh, "West");
        this.bzog.setOpaque(false);
        this.bzog.add((Component)this.bzoi, "Center");
        this.bzoh.setPreferredSize(dimension);
        this.bzoh.setOpaque(false);
        this.bzoj.add((Component)this.bzok, "West");
        this.bzoj.setOpaque(false);
        this.bzoj.add((Component)this.bzol, "Center");
        this.bzok.setPreferredSize(dimension);
        this.bzok.setOpaque(false);
        this.bzom.add((Component)this.bzon, "West");
        this.bzom.setOpaque(false);
        this.bzom.add((Component)this.bzoo, "Center");
        this.bzon.setPreferredSize(dimension);
        this.bzon.setOpaque(false);
        this.bwhv.add(this.bzma);
    }

    private void twr() {
        this.bzme.addMouseListener(new pcs(this));
        this.bzme.addKeyListener(new pdd(this));
        this.bwhl.addActionListener(new pdm(this));
        this.bwhm.addActionListener(new pdn(this));
        this.bxfs.addActionListener(new pdo(this));
        this.bzmu.addActionListener(new pdp(this));
        this.bzmy.addActionListener(new pdq(this));
        this.bzmp.addChangeListener(new pdr(this));
        this.bzmq.addFocusListener(new pds(this));
        this.bznb.addChangeListener(new pct(this));
        this.bznc.addFocusListener(new pcu(this));
        this.bznf.addChangeListener(new pcv(this));
        this.bzng.addFocusListener(new pcw(this));
        this.bznj.addChangeListener(new pcx(this));
        this.bznk.addFocusListener(new pcy(this));
        this.bznn.addChangeListener(new pcz(this));
        this.bzno.addFocusListener(new pda(this));
        this.bznr.addChangeListener(new pdb(this));
        this.bzns.addFocusListener(new pdc(this));
        this.bznz.addChangeListener(new pde(this));
        this.bzoa.addFocusListener(new pdf(this));
        this.bznv.addChangeListener(new pdg(this));
        this.bznw.addFocusListener(new pdh(this));
    }

    void tws() {
        if (this.bzot != null) {
            int n;
            String string = (String)this.bzmm.getSelectedItem();
            if (string != null) {
                n = this.bwx(string);
                if (n != -1) {
                    this.bzot.beo(n);
                    this.bzot.amu(string);
                } else {
                    nhv.aav(5, "SFGunCannonTool", "createListeners() Missile [" + string + "] Doesn't Exist");
                }
            }
            n = this.bzmp.getValue();
            float f = (float)n / 10.0f;
            this.bzot.aie(f);
            String string2 = this.bzmt.getText();
            this.bzot.ben(SFGamelogicInfo.sbv().arm(string2));
            String string3 = this.bzmx.getText();
            this.bzot.beq(SFGamelogicInfo.sbv().arm(string3));
            n = this.bznb.getValue();
            f = (float)n / 10.0f;
            this.bzot.agq(f);
            n = this.bznf.getValue();
            this.bzot.bep(n);
            n = this.bznj.getValue();
            f = (float)n / 10.0f;
            this.bzot.aig(f);
            n = this.bznn.getValue();
            f = (float)n / 10.0f;
            this.bzot.aii(f);
            n = this.bznr.getValue();
            f = (float)n / 10.0f;
            this.bzot.aih(f);
            n = this.bznz.getValue();
            f = (float)n / 10.0f;
            this.bzot.aif(f);
            n = this.bznv.getValue();
            f = (float)n / 10.0f;
            this.bzot.aij(f);
            String string4 = (String)this.bzof.getSelectedItem();
            this.bzot.amx(string4);
            String string5 = (String)this.bzoi.getSelectedItem();
            this.bzot.amv(string5);
            String string6 = (String)this.bzol.getSelectedItem();
            this.bzot.amw(string6);
            String string7 = (String)this.bzoo.getSelectedItem();
            this.bzot.amy(string7);
        }
    }

    void twt() {
        int n = this.bzme.getSelectedIndex();
        if (n != -1) {
            String string = (String)this.bzme.getSelectedValue();
            int n2 = SFGamelogicInfo.sby().arm(string);
            if (n2 != -1) {
                this.bzot = (cks)this.btco.get(new Integer(n2));
                float f = this.bzot.gfy();
                int n3 = this.bzot.gfx();
                int n4 = this.bzot.ggh();
                float f2 = this.bzot.eyh();
                int n5 = this.bzot.ggc();
                float f3 = this.bzot.ggd();
                float f4 = this.bzot.ggf();
                float f5 = this.bzot.gge();
                float f6 = this.bzot.ggb();
                float f7 = this.bzot.ggg();
                String string2 = this.bzot.ggk();
                String string3 = this.bzot.ggi();
                String string4 = this.bzot.ggj();
                String string5 = this.bzot.ggl();
                this.bsb(true);
                this.bzmm.setSelectedItem(this.bzot.gga());
                this.bzmp.setValue((int)(f * 10.0f));
                this.bzmq.setText(String.valueOf(f));
                this.bzmt.setText(SFGamelogicInfo.sbv().dww(n3));
                if (n4 != -1) {
                    this.bzmx.setText(SFGamelogicInfo.sbv().dww(n4));
                } else {
                    this.bzmx.setText("");
                }
                this.bznb.setValue((int)(f2 * 10.0f));
                this.bznc.setText(String.valueOf(f2));
                this.bznf.setValue(n5);
                this.bzng.setText(String.valueOf(n5));
                this.bznj.setValue((int)(f3 * 10.0f));
                this.bznk.setText(String.valueOf(f3));
                this.bznn.setValue((int)(f4 * 10.0f));
                this.bzno.setText(String.valueOf(f4));
                this.bznr.setValue((int)(f5 * 10.0f));
                this.bzns.setText(String.valueOf(f5));
                this.bznz.setValue((int)(f6 * 10.0f));
                this.bzoa.setText(String.valueOf(f6));
                this.bznv.setValue((int)(f7 * 10.0f));
                this.bznw.setText(String.valueOf(f7));
                this.bzof.setSelectedItem(string2);
                this.bzoi.setSelectedItem(string3);
                this.bzol.setSelectedItem(string4);
                this.bzoo.setSelectedItem(string5);
            }
        }
    }

    private void twu() {
        Map map2 = SFGamelogicInfo.sci();
        for (Object k : map2.keySet()) {
            if (!(k instanceof String)) continue;
            String string = (String)k;
            this.bzml.add(string);
        }
        this.bzmm.revalidate();
    }

    private int bwx(String string) {
        cku cku2 = (cku)SFGamelogicInfo.sci().get(string);
        if (cku2 != null) {
            return cku2.getType();
        }
        return -1;
    }

    void aaa(JButton jButton) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Effects");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton2 = new JButton("Select Effect");
        JButton jButton3 = new JButton("Close");
        jButton3.addActionListener(new pdi(this, jDialog));
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        JScrollPane jScrollPane = new JScrollPane();
        this.twv();
        jScrollPane.getViewport().add(this.bzoq);
        jButton2.addActionListener(new pdj(this, jButton, jDialog));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.bzlz.getWidth() / 2, (int)this.bzlz.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void twv() {
        ngx ngx2;
        this.bzor = new DefaultMutableTreeNode("Effects");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbv();
        ngx ngx3 = sFListItemTree.aag(ngx2 = sFListItemTree.sgl());
        if (ngx3 != null) {
            this.aad(this.bzor, sFListItemTree, ngx3);
        }
    }

    private void aad(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            nhv.aav(2, "SFCunCannonTool", "parseEffectTree() Type :" + ngx3.getType());
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aad(var4_5, sFListItemTree, ngx3);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bzoq = new JTree(defaultMutableTreeNode);
        this.bzoq.getSelectionModel().setSelectionMode(1);
    }

    void tww() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Artillery");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Artillery");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pdk(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.trq();
        jScrollPane.getViewport().add(this.bysa);
        jButton.addActionListener(new pdl(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.bzlz.getWidth() / 2, (int)this.bzlz.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void trq() {
        this.bysg = new DefaultMutableTreeNode("Artillery");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            this.aac(this.bysg, sFListItemTree, ngx3);
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = SFResourceConstants.uti;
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
        this.bysa = new JTree(defaultMutableTreeNode);
        this.bysa.getSelectionModel().setSelectionMode(1);
    }

    void bwy(String string) {
        int n = SFGamelogicInfo.sby().arm(string);
        if (n != -1) {
            cks cks2 = new cks();
            cks2.aai(n);
            this.btco.put(new Integer(n), cks2);
            this.bzmd.add(string);
            this.bzme.setListData(this.bzmd);
            this.bzme.revalidate();
        } else {
            JOptionPane.showInternalMessageDialog(this.bzma, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    private void bsb(boolean bl) {
        this.bzmm.setEnabled(bl);
        this.bzmp.setEnabled(bl);
        this.bzmq.setEnabled(bl);
        this.bznb.setEnabled(bl);
        this.bznc.setEnabled(bl);
        this.bzmt.setEnabled(bl);
        this.bzmx.setEnabled(bl);
        this.bzmu.setEnabled(bl);
        this.bzmy.setEnabled(bl);
        this.bznf.setEnabled(bl);
        this.bzng.setEnabled(bl);
        this.bznf.setEnabled(bl);
        this.bzng.setEnabled(bl);
        this.bznj.setEnabled(bl);
        this.bznk.setEnabled(bl);
        this.bznn.setEnabled(bl);
        this.bzno.setEnabled(bl);
        this.bznr.setEnabled(bl);
        this.bzns.setEnabled(bl);
        this.bznz.setEnabled(bl);
        this.bzoa.setEnabled(bl);
        this.bznv.setEnabled(bl);
        this.bznw.setEnabled(bl);
        this.bzof.setEnabled(bl);
        this.bzoi.setEnabled(bl);
        this.bzol.setEnabled(bl);
        this.bzoo.setEnabled(bl);
    }

    void twx() {
        int n;
        String string = (String)this.bzme.getSelectedValue();
        if (this.bzot != null && (n = this.bzot.getResourceType()) != -1) {
            if (this.btco.remove(new Integer(n)) != null) {
                this.bzmd.remove(string);
                this.bzme.setListData(this.bzmd);
                this.bzme.revalidate();
                if (this.bzmd.size() > 0) {
                    this.bzme.setSelectedIndex(0);
                    this.twt();
                }
            } else {
                nhv.aav(5, "SFGunCannonTool", "removeCannonInfoEntry() Entry [" + string + "] Not Exist In CannonMap");
            }
        }
    }

    private void twy() {
        for (Integer n : this.btco.keySet()) {
            String string = SFGamelogicInfo.sby().dww(n);
            if (string == null || string.trim().equals("")) continue;
            this.bzmd.add(string);
        }
        this.bzme.setListData(this.bzmd);
        this.bzme.revalidate();
    }

    void twz() {
        if (this.bzot != null) {
            this.tws();
        }
        this.bzos.qqc();
        JOptionPane.showInternalMessageDialog(this, "Cannon Info SFFile Saved");
    }
}

