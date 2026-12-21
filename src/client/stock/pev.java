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
import java.awt.GridLayout;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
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
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class pev
extends nzd {
    private static final String bzuu = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/missileinfolist.xml";
    private nvt bwdk = null;
    private final Dimension bzuv = new Dimension(800, 600);
    JPanel bzma = new JPanel(new BorderLayout());
    private JPanel bzmb = new JPanel(new BorderLayout());
    private JScrollPane bzmc = new JScrollPane();
    Vector bzuw = new Vector();
    JList bzux = new JList(this.bzuw);
    private JPanel bzmf = new JPanel(new FlowLayout());
    private JButton bwhl = new JButton("Add");
    private JButton bwhm = new JButton("Remove");
    private JPanel bzuy = new JPanel(new GridLayout(2, 1));
    private JScrollPane bzmg = new JScrollPane();
    private JTaskPane bzmh = new JTaskPane();
    private JTaskPaneGroup bzuz = new JTaskPaneGroup();
    private JPanel byon = new JPanel(new BorderLayout());
    private JLabel bzva = new JLabel("Resource Name");
    JTextField bzvb = new JTextField();
    private JButton bzvc = new JButton("Change Resource Name");
    private JPanel bzvd = new JPanel(new BorderLayout());
    private JLabel bzve = new JLabel("Skill Type");
    JTextField bzvf = new JTextField();
    private JButton bzvg = new JButton("Add Skill");
    private JPanel bzvh = new JPanel(new BorderLayout());
    private JLabel bzvi = new JLabel("Line Length");
    JSlider bzvj = new JSlider(1, 1000);
    JFormattedTextField bzvk = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzvl = new JPanel(new GridLayout(1, 2));
    private JPanel bzvm = new JPanel(new BorderLayout());
    private JCheckBox bzvn = new JCheckBox("Rotate Object", false);
    private JPanel bzvo = new JPanel(new BorderLayout());
    private JCheckBox bzvp = new JCheckBox("Use Auto Timer", false);
    private JPanel bzvq = new JPanel(new BorderLayout());
    private JLabel bzvr = new JLabel("Per Second");
    JSlider bzvs = new JSlider(0, 1000);
    JFormattedTextField bzvt = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzvu = new JPanel(new BorderLayout());
    private JLabel bzvv = new JLabel("Mass");
    JSlider bzvw = new JSlider(0, 1000);
    JFormattedTextField bzvx = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzvy = new JPanel(new BorderLayout());
    private JLabel bzvz = new JLabel("Start Velocity");
    JSlider bzwa = new JSlider(0, 5000);
    JFormattedTextField bzwb = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzwc = new JPanel(new BorderLayout());
    private JLabel bzwd = new JLabel("Max Velocity");
    JSlider bzwe = new JSlider(0, 10000);
    JFormattedTextField bzwf = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzwg = new JPanel(new BorderLayout());
    private JLabel bzwh = new JLabel("Max Distance Travel");
    JSlider bzwi = new JSlider(0, 10000);
    JFormattedTextField bzwj = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel bzwk = new JPanel(new BorderLayout());
    private JScrollPane bzwl = new JScrollPane();
    private JTaskPane bzwm = new JTaskPane();
    JTaskPaneGroup bzwn = new JTaskPaneGroup();
    private JPanel bzwo = new JPanel(new FlowLayout());
    private JButton bzwp = new JButton("Add Special Effect");
    private Map yii = SFGamelogicInfo.scb();
    private Vector bzob = new Vector();
    private JPanel bzop = new JPanel(new FlowLayout(2));
    private JButton bxfs = new JButton("Save Missile Info List SFFile");
    JTree bysa;
    private DefaultMutableTreeNode bysg;
    JTree bzwq;
    private DefaultMutableTreeNode bzwr;
    Map bzws = SFGamelogicInfo.sci();
    cku bzwt = null;
    private List bzwu = ner.rzj();
    private List bzwv = ner.rzj();
    private lze bzww = new lze();

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        this.bwdk.getAlignmentY();
    }

    public pev() {
        super(false);
        this.txy();
        this.twq();
        this.setTitle("Missile Info Editor");
        this.setClosable(true);
        this.setSize(this.bzuv);
        this.tge();
        this.twr();
    }

    private void tge() {
        Dimension dimension = new Dimension(70, 30);
        Dimension dimension2 = new Dimension(60, 30);
        this.bzma.setOpaque(false);
        this.bzma.add((Component)this.bzmb, "West");
        this.bzmb.setOpaque(false);
        this.bzmb.setBorder(BorderFactory.createTitledBorder("Missile Info"));
        this.bzmb.add((Component)this.bzmc, "Center");
        this.bzmb.add((Component)this.bzmf, "South");
        this.bzmc.getViewport().add(this.bzux);
        this.bzmc.setOpaque(false);
        this.bzux.setListData(this.bzuw);
        this.bzmf.setOpaque(false);
        this.bzmf.add(this.bwhl);
        this.bzmf.add(this.bwhm);
        this.bzma.add((Component)this.bzuy, "Center");
        this.bzuy.setOpaque(false);
        this.bzuy.add(this.bzmg);
        this.bzuy.add(this.bzwk);
        this.bzuy.setBorder(BorderFactory.createTitledBorder(""));
        this.bzmg.setOpaque(false);
        this.bzmg.getViewport().add((Component)this.bzmh);
        this.bzmh.add(this.bzuz);
        this.bzuz.setTitle("Missile Attributes");
        this.bzuz.add((Component)this.byon);
        this.byon.setOpaque(false);
        this.byon.add((Component)this.bzva, "West");
        this.bzva.setOpaque(false);
        this.bzva.setPreferredSize(dimension);
        this.byon.add((Component)this.bzvb, "Center");
        this.byon.add((Component)this.bzvc, "East");
        this.bzuz.add((Component)this.bzvd);
        this.bzvd.setOpaque(false);
        this.bzvd.add((Component)this.bzve, "West");
        this.bzve.setOpaque(false);
        this.bzve.setPreferredSize(dimension);
        this.bzvd.add((Component)this.bzvf, "Center");
        this.bzvd.add((Component)this.bzvg, "East");
        this.bzuz.add((Component)this.bzvl);
        this.bzvl.setOpaque(false);
        this.bzvl.add(this.bzvm);
        this.bzvm.setOpaque(false);
        this.bzvm.add((Component)this.bzvn, "Center");
        this.bzvn.setOpaque(false);
        this.bzvn.setHorizontalTextPosition(2);
        this.bzvl.add(this.bzvo);
        this.bzvo.add((Component)this.bzvp, "Center");
        this.bzvo.setOpaque(false);
        this.bzvp.setOpaque(false);
        this.bzvp.setHorizontalTextPosition(2);
        this.bzuz.add((Component)this.bzvh);
        this.bzvh.setOpaque(false);
        this.bzvh.add((Component)this.bzvi, "West");
        this.bzvi.setOpaque(false);
        this.bzvi.setPreferredSize(dimension);
        this.bzvh.add((Component)this.bzvj, "Center");
        this.bzvj.setOpaque(false);
        this.bzvj.setValue(1);
        this.bzvh.add((Component)this.bzvk, "East");
        this.bzvk.setText("0.0");
        this.bzvk.setPreferredSize(dimension2);
        this.bzuz.add((Component)this.bzvq);
        this.bzvq.setOpaque(false);
        this.bzvq.add((Component)this.bzvr, "West");
        this.bzvr.setOpaque(false);
        this.bzvr.setPreferredSize(dimension);
        this.bzvq.add((Component)this.bzvs, "Center");
        this.bzvs.setOpaque(false);
        this.bzvs.setValue(0);
        this.bzvq.add((Component)this.bzvt, "East");
        this.bzvt.setPreferredSize(dimension2);
        this.bzvt.setText("0.0");
        this.bzuz.add((Component)this.bzvu);
        this.bzvu.setOpaque(false);
        this.bzvu.add((Component)this.bzvv, "West");
        this.bzvv.setOpaque(false);
        this.bzvv.setPreferredSize(dimension);
        this.bzvu.add((Component)this.bzvw, "Center");
        this.bzvw.setOpaque(false);
        this.bzvw.setValue(0);
        this.bzvu.add((Component)this.bzvx, "East");
        this.bzvx.setPreferredSize(dimension2);
        this.bzvx.setText("0.0");
        this.bzuz.add((Component)this.bzvy);
        this.bzvy.setOpaque(false);
        this.bzvy.add((Component)this.bzvz, "West");
        this.bzvz.setOpaque(false);
        this.bzvz.setPreferredSize(dimension);
        this.bzvy.add((Component)this.bzwa, "Center");
        this.bzwa.setOpaque(false);
        this.bzwa.setValue(0);
        this.bzvy.add((Component)this.bzwb, "East");
        this.bzwb.setPreferredSize(dimension2);
        this.bzwb.setText("0.0");
        this.bzuz.add((Component)this.bzwc);
        this.bzwc.setOpaque(false);
        this.bzwc.add((Component)this.bzwd, "West");
        this.bzwd.setOpaque(false);
        this.bzwd.setPreferredSize(dimension);
        this.bzwc.add((Component)this.bzwe, "Center");
        this.bzwe.setOpaque(false);
        this.bzwe.setValue(0);
        this.bzwc.add((Component)this.bzwf, "East");
        this.bzwf.setPreferredSize(dimension2);
        this.bzwf.setText("0.0");
        this.bzuz.add((Component)this.bzwg);
        this.bzwg.setOpaque(false);
        this.bzwg.add((Component)this.bzwh, "West");
        this.bzwh.setOpaque(false);
        this.bzwh.setPreferredSize(dimension);
        this.bzwg.add((Component)this.bzwi, "Center");
        this.bzwi.setOpaque(false);
        this.bzwi.setValue(0);
        this.bzwg.add((Component)this.bzwj, "East");
        this.bzwj.setPreferredSize(dimension2);
        this.bzwj.setText("0.0");
        this.bzwk.setOpaque(false);
        this.bzwk.add((Component)this.bzwl, "Center");
        this.bzwl.setOpaque(false);
        this.bzwl.getViewport().add((Component)this.bzwm);
        this.bzwm.add(this.bzwn);
        this.bzwn.setTitle("Special Effects");
        this.bzwk.add((Component)this.bzwo, "South");
        this.bzwo.add(this.bzwp);
        this.bzwo.setBackground(this.bzwn.getBackground());
        this.bzma.add((Component)this.bzop, "South");
        this.bzop.setOpaque(false);
        this.bzop.add(this.bxfs);
        this.bwhv.add(this.bzma);
    }

    private void twr() {
        this.bzvj.addChangeListener(new pew(this));
        this.bzvk.addFocusListener(new pfh(this));
        this.bzvs.addChangeListener(new pfn(this));
        this.bzvt.addFocusListener(new pfo(this));
        this.bzvw.addChangeListener(new pfp(this));
        this.bzvx.addFocusListener(new pfq(this));
        this.bzwa.addChangeListener(new pfr(this));
        this.bzwb.addFocusListener(new pfs(this));
        this.bzwe.addChangeListener(new pft(this));
        this.bzwf.addFocusListener(new pex(this));
        this.bzwi.addChangeListener(new pey(this));
        this.bzwj.addFocusListener(new pez(this));
        this.bzvg.addActionListener(new pfa(this));
        this.bzvc.addActionListener(new pfb(this));
        this.bzwp.addActionListener(new pfc(this));
        this.bzux.addMouseListener(new pfd(this));
        this.bxfs.addActionListener(new pfe(this));
        this.bwhl.addActionListener(new pff(this));
        this.bwhm.addActionListener(new pfg(this));
    }

    int txs() {
        int n = 0;
        for (Object k : this.bzws.keySet()) {
            int n2;
            if (!(k instanceof Integer) || (n2 = ((Integer)k).intValue()) <= n) continue;
            n = n2;
        }
        return n;
    }

    boolean txt() {
        int n;
        int n2 = this.bzvj.getValue();
        float f = (float)n2 / 10.0f;
        this.bzwt.aik(f);
        n2 = this.bzvs.getValue();
        f = (float)n2 / 10.0f;
        this.bzwt.aio(f);
        n2 = this.bzvw.getValue();
        f = (float)n2 / 10.0f;
        this.bzwt.aip(f);
        n2 = this.bzwa.getValue();
        f = (float)n2 / 10.0f;
        this.bzwt.abv(f);
        n2 = this.bzwe.getValue();
        f = (float)n2 / 10.0f;
        this.bzwt.setMaxVelocity(f);
        n2 = this.bzwi.getValue();
        f = (float)n2 / 10.0f;
        this.bzwt.abt(f);
        String string = this.bzvf.getText();
        int n3 = SFGamelogicInfo.sbz().arm(string);
        this.bzwt.aep(n3);
        this.bzwt.ani(this.bzvn.isSelected());
        this.bzwt.anj(this.bzvp.isSelected());
        int n4 = 3;
        boolean bl = false;
        ckz[] ckzArray = new ckz[this.bzwu.size()];
        for (n = 0; n < this.bzwu.size(); ++n) {
            ckz ckz2;
            String string2 = (String)((JComboBox)this.bzwu.get(n)).getSelectedItem();
            String string3 = (String)((JComboBox)this.bzwv.get(n)).getSelectedItem();
            int n5 = ckt.anf(string3);
            int n6 = SFSpecialEffectConstants.ago(string2);
            if (n5 == n4) {
                bl = true;
            }
            ckzArray[n] = ckz2 = new ckz(n6, n5);
        }
        this.bzwt.aaa(ckzArray);
        n = SFGamelogicInfo.sby().arm(this.bzvb.getText());
        this.bzwt.aai(n);
        return bl;
    }

    void txu() {
        this.abp("None", 0);
        this.bzwn.revalidate();
    }

    void twz() {
        if (this.txt()) {
            this.bzww.blb(bzuu);
            JOptionPane.showInternalMessageDialog(this.bzma, "Missile Info SFFile Saved");
        } else {
            JOptionPane.showInternalMessageDialog(this.bzma, "You have To Specify A Missile Special Effect With Fired Type");
        }
    }

    void txv() {
        if (this.bzwt != null) {
            this.txx();
            String string = this.bzwt.ghs();
            String string2 = this.bzwt.ghr();
            boolean bl = this.bzwt.ghh();
            boolean bl2 = this.bzwt.ghi();
            float f = this.bzwt.ghj();
            float f2 = this.bzwt.ghk();
            float f3 = this.bzwt.ggz();
            float f4 = this.bzwt.ghm();
            float f5 = this.bzwt.getMaxVelocity();
            float f6 = this.bzwt.ghl();
            this.bzvb.setText(string);
            this.bzvf.setText(string2);
            this.bzvn.setSelected(bl);
            this.bzvp.setSelected(bl2);
            this.bzvj.setValue((int)f3 * 10);
            this.bzvk.setText(String.valueOf(f3));
            this.bzvs.setValue((int)f * 10);
            this.bzvt.setText(String.valueOf(f));
            this.bzvw.setValue((int)f2 * 10);
            this.bzvx.setText(String.valueOf(f2));
            this.bzvw.setValue((int)f2 * 10);
            this.bzvx.setText(String.valueOf(f2));
            this.bzwa.setValue((int)f4 * 10);
            this.bzwb.setText(String.valueOf(f4));
            this.bzwe.setValue((int)f5 * 10);
            this.bzwf.setText(String.valueOf(f5));
            this.bzwi.setValue((int)f6 * 10);
            this.bzwj.setText(String.valueOf(f6));
            this.txw();
        }
    }

    private void txw() {
        this.bzwn.removeAll();
        this.bzwn.revalidate();
        ckz[] ckzArray = this.bzwt.ghn();
        for (int i = 0; i < ckzArray.length; ++i) {
            ckz ckz2 = ckzArray[i];
            String string = ckz2.cja();
            int n = ckz2.pwt;
            this.abp(string, n);
        }
    }

    private void twq() {
        for (Object k : this.yii.keySet()) {
            if (!(k instanceof String)) continue;
            this.bzob.add(k);
        }
    }

    private void abp(String string, int n) {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        JComboBox jComboBox = new JComboBox(this.bzob);
        jComboBox.setSelectedItem(string);
        Vector<String> vector = new Vector<String>();
        vector.add(ckt.bes(1));
        vector.add(ckt.bes(2));
        vector.add(ckt.bes(3));
        JComboBox jComboBox2 = new JComboBox(vector);
        jPanel2.add(jComboBox);
        jPanel2.add(jComboBox2);
        jComboBox2.setSelectedIndex(n - 1);
        JPanel jPanel3 = new JPanel(new GridLayout(1, 2));
        JButton jButton = new JButton("Remove");
        jPanel.setOpaque(false);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "East");
        jPanel3.add(jButton);
        jButton.addActionListener(new pfi(this, jPanel));
        this.bzwn.add((Component)jPanel);
        this.bzwu.add(jComboBox);
        this.bzwv.add(jComboBox2);
    }

    void txx() {
        this.bzvf.setText("");
        this.bzvn.setSelected(false);
        this.bzvp.setSelected(false);
        this.bzvj.setValue(0);
        this.bzvk.setText("0.0");
        this.bzvj.setValue(0);
        this.bzvk.setText("0.0");
        this.bzvs.setValue(0);
        this.bzvt.setText("0.0");
        this.bzvw.setValue(0);
        this.bzvx.setText("0.0");
        this.bzwa.setValue(0);
        this.bzwb.setText("0.0");
        this.bzwe.setValue(0);
        this.bzwf.setText("0.0");
        this.bzwi.setValue(0);
        this.bzwj.setText("0.0");
        this.bzwu.clear();
        this.bzwv.clear();
    }

    private void txy() {
        Map map2 = SFGamelogicInfo.sci();
        for (Object k : map2.keySet()) {
            nhv.aav(0, "SFMissileInfoEditor", "loadMissileInfoItems() Key " + String.valueOf(k));
            if (!(k instanceof String)) continue;
            String string = (String)k;
            this.bzuw.add(string);
        }
        this.bzux.setListData(this.bzuw);
        this.bzux.revalidate();
    }

    void tww() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Weapon");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pfj(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.trq();
        jScrollPane.getViewport().add(this.bysa);
        jButton.addActionListener(new pfk(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.bzuv.getWidth() / 2, (int)this.bzuv.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void trq() {
        this.bysg = new DefaultMutableTreeNode("Weapons");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx2 = sFListItemTree.sgl();
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            int n = sFListItemTree.arm("r_Items");
            boolean bl = sFListItemTree.adz(ngx3.getType(), n);
            if (bl) {
                this.aac(this.bysg, sFListItemTree, ngx3);
                break;
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
    }

    private void aac(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        int n = sFListItemTree.arm("r_Weapons");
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

    void txz() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Skill");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new pfl(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.trj();
        jScrollPane.getViewport().add(this.bzwq);
        jButton.addActionListener(new pfm(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.bzuv.getWidth() / 2, (int)this.bzuv.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void trj() {
        ngx ngx2;
        this.bzwr = new DefaultMutableTreeNode("Skills");
        SFListItemTree sFListItemTree = SFGamelogicInfo.sbz();
        ngx ngx3 = sFListItemTree.aag(ngx2 = sFListItemTree.sgl());
        if (ngx3 != null) {
            this.aae(this.bzwr, sFListItemTree, ngx3);
        }
    }

    private void aae(DefaultMutableTreeNode defaultMutableTreeNode, SFListItemTree sFListItemTree, ngx ngx2) {
        ngx ngx3 = sFListItemTree.aag(ngx2);
        while (ngx3 != null) {
            nhv.aav(2, "SFMissileInfoEditor", "parseSkillTree() Type :" + ngx3.getType());
            if (sFListItemTree.aag(ngx3) == null) {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
            } else {
                var4_5 = new DefaultMutableTreeNode(ngx3.getName());
                defaultMutableTreeNode.add(var4_5);
                this.aae(var4_5, sFListItemTree, ngx3);
            }
            ngx3 = sFListItemTree.aah(ngx3);
        }
        this.bzwq = new JTree(defaultMutableTreeNode);
        this.bzwq.getSelectionModel().setSelectionMode(1);
    }
}

