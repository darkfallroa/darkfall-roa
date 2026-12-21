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

public class hbz
extends dqj {
    private static final String hRR = hip.igT + "xml-files/gamelogicinfo/" + "missileinfolist.xml";
    private frh fx = null;
    private final Dimension aks = new Dimension(800, 600);
    private JPanel akt = new JPanel(new BorderLayout());
    private JPanel aku = new JPanel(new BorderLayout());
    private JScrollPane akv = new JScrollPane();
    private Vector hRS = new Vector();
    private JList hRT = new JList(this.hRS);
    private JPanel aky = new JPanel(new FlowLayout());
    private JButton akz = new JButton("Add");
    private JButton akA = new JButton("Remove");
    private JPanel hRU = new JPanel(new GridLayout(2, 1));
    private JScrollPane akB = new JScrollPane();
    private JTaskPane akC = new JTaskPane();
    private JTaskPaneGroup hRV = new JTaskPaneGroup();
    private JPanel fky = new JPanel(new BorderLayout());
    private JLabel fkz = new JLabel("Resource Name");
    private JTextField hRW = new JTextField();
    private JButton hfT = new JButton("Change Resource Name");
    private JPanel hRX = new JPanel(new BorderLayout());
    private JLabel hRY = new JLabel("Skill Type");
    private JTextField hRZ = new JTextField();
    private JButton hSa = new JButton("Add Skill");
    private JPanel hSb = new JPanel(new BorderLayout());
    private JLabel hSc = new JLabel("Line Length");
    private JSlider hSd = new JSlider(1, 1000);
    private JFormattedTextField hSe = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSf = new JPanel(new GridLayout(1, 2));
    private JPanel hSg = new JPanel(new BorderLayout());
    private JCheckBox hSh = new JCheckBox("Rotate Object", false);
    private JPanel hSi = new JPanel(new BorderLayout());
    private JCheckBox hSj = new JCheckBox("Use Auto Timer", false);
    private JPanel hSk = new JPanel(new BorderLayout());
    private JLabel hSl = new JLabel("Per Second");
    private JSlider hSm = new JSlider(0, 1000);
    private JFormattedTextField hSn = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSo = new JPanel(new BorderLayout());
    private JLabel hSp = new JLabel("Mass");
    private JSlider hSq = new JSlider(0, 1000);
    private JFormattedTextField hSr = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSs = new JPanel(new BorderLayout());
    private JLabel hSt = new JLabel("Start Velocity");
    private JSlider hSu = new JSlider(0, 5000);
    private JFormattedTextField hSv = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSw = new JPanel(new BorderLayout());
    private JLabel hSx = new JLabel("Max Velocity");
    private JSlider hSy = new JSlider(0, 10000);
    private JFormattedTextField hSz = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSA = new JPanel(new BorderLayout());
    private JLabel hSB = new JLabel("Max Distance Travel");
    private JSlider hSC = new JSlider(0, 10000);
    private JFormattedTextField hSD = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel hSE = new JPanel(new BorderLayout());
    private JScrollPane hSF = new JScrollPane();
    private JTaskPane hSG = new JTaskPane();
    private JTaskPaneGroup hSH = new JTaskPaneGroup();
    private JPanel hSI = new JPanel(new FlowLayout());
    private JButton hSJ = new JButton("Add Special Effect");
    private Map alw = hsj.bvM();
    private Vector alx = new Vector();
    private JPanel alL = new JPanel(new FlowLayout(2));
    private JButton alM = new JButton("Save Missile Info List SFFile");
    private JTree alN;
    private DefaultMutableTreeNode alO;
    private JTree hSK;
    private DefaultMutableTreeNode hSL;
    private Map hSM = hsj.bvU();
    private aod hSN = null;
    private List hSO = kvs.cgy();
    private List hSP = kvs.cgy();
    private bpo hSQ = new bpo();

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentY();
    }

    public hbz() {
        super(false);
        this.boa();
        this.tX();
        this.setTitle("Missile Info Editor");
        this.setClosable(true);
        this.setSize(this.aks);
        this.bX();
        this.tY();
    }

    private void bX() {
        Dimension dimension = new Dimension(70, 30);
        Dimension dimension2 = new Dimension(60, 30);
        this.akt.setOpaque(false);
        this.akt.add((Component)this.aku, "West");
        this.aku.setOpaque(false);
        this.aku.setBorder(BorderFactory.createTitledBorder("Missile Info"));
        this.aku.add((Component)this.akv, "Center");
        this.aku.add((Component)this.aky, "South");
        this.akv.getViewport().add(this.hRT);
        this.akv.setOpaque(false);
        this.hRT.setListData(this.hRS);
        this.aky.setOpaque(false);
        this.aky.add(this.akz);
        this.aky.add(this.akA);
        this.akt.add((Component)this.hRU, "Center");
        this.hRU.setOpaque(false);
        this.hRU.add(this.akB);
        this.hRU.add(this.hSE);
        this.hRU.setBorder(BorderFactory.createTitledBorder(""));
        this.akB.setOpaque(false);
        this.akB.getViewport().add((Component)this.akC);
        this.akC.add(this.hRV);
        this.hRV.setTitle("Missile Attributes");
        this.hRV.add((Component)this.fky);
        this.fky.setOpaque(false);
        this.fky.add((Component)this.fkz, "West");
        this.fkz.setOpaque(false);
        this.fkz.setPreferredSize(dimension);
        this.fky.add((Component)this.hRW, "Center");
        this.fky.add((Component)this.hfT, "East");
        this.hRV.add((Component)this.hRX);
        this.hRX.setOpaque(false);
        this.hRX.add((Component)this.hRY, "West");
        this.hRY.setOpaque(false);
        this.hRY.setPreferredSize(dimension);
        this.hRX.add((Component)this.hRZ, "Center");
        this.hRX.add((Component)this.hSa, "East");
        this.hRV.add((Component)this.hSf);
        this.hSf.setOpaque(false);
        this.hSf.add(this.hSg);
        this.hSg.setOpaque(false);
        this.hSg.add((Component)this.hSh, "Center");
        this.hSh.setOpaque(false);
        this.hSh.setHorizontalTextPosition(2);
        this.hSf.add(this.hSi);
        this.hSi.add((Component)this.hSj, "Center");
        this.hSi.setOpaque(false);
        this.hSj.setOpaque(false);
        this.hSj.setHorizontalTextPosition(2);
        this.hRV.add((Component)this.hSb);
        this.hSb.setOpaque(false);
        this.hSb.add((Component)this.hSc, "West");
        this.hSc.setOpaque(false);
        this.hSc.setPreferredSize(dimension);
        this.hSb.add((Component)this.hSd, "Center");
        this.hSd.setOpaque(false);
        this.hSd.setValue(1);
        this.hSb.add((Component)this.hSe, "East");
        this.hSe.setText("0.0");
        this.hSe.setPreferredSize(dimension2);
        this.hRV.add((Component)this.hSk);
        this.hSk.setOpaque(false);
        this.hSk.add((Component)this.hSl, "West");
        this.hSl.setOpaque(false);
        this.hSl.setPreferredSize(dimension);
        this.hSk.add((Component)this.hSm, "Center");
        this.hSm.setOpaque(false);
        this.hSm.setValue(0);
        this.hSk.add((Component)this.hSn, "East");
        this.hSn.setPreferredSize(dimension2);
        this.hSn.setText("0.0");
        this.hRV.add((Component)this.hSo);
        this.hSo.setOpaque(false);
        this.hSo.add((Component)this.hSp, "West");
        this.hSp.setOpaque(false);
        this.hSp.setPreferredSize(dimension);
        this.hSo.add((Component)this.hSq, "Center");
        this.hSq.setOpaque(false);
        this.hSq.setValue(0);
        this.hSo.add((Component)this.hSr, "East");
        this.hSr.setPreferredSize(dimension2);
        this.hSr.setText("0.0");
        this.hRV.add((Component)this.hSs);
        this.hSs.setOpaque(false);
        this.hSs.add((Component)this.hSt, "West");
        this.hSt.setOpaque(false);
        this.hSt.setPreferredSize(dimension);
        this.hSs.add((Component)this.hSu, "Center");
        this.hSu.setOpaque(false);
        this.hSu.setValue(0);
        this.hSs.add((Component)this.hSv, "East");
        this.hSv.setPreferredSize(dimension2);
        this.hSv.setText("0.0");
        this.hRV.add((Component)this.hSw);
        this.hSw.setOpaque(false);
        this.hSw.add((Component)this.hSx, "West");
        this.hSx.setOpaque(false);
        this.hSx.setPreferredSize(dimension);
        this.hSw.add((Component)this.hSy, "Center");
        this.hSy.setOpaque(false);
        this.hSy.setValue(0);
        this.hSw.add((Component)this.hSz, "East");
        this.hSz.setPreferredSize(dimension2);
        this.hSz.setText("0.0");
        this.hRV.add((Component)this.hSA);
        this.hSA.setOpaque(false);
        this.hSA.add((Component)this.hSB, "West");
        this.hSB.setOpaque(false);
        this.hSB.setPreferredSize(dimension);
        this.hSA.add((Component)this.hSC, "Center");
        this.hSC.setOpaque(false);
        this.hSC.setValue(0);
        this.hSA.add((Component)this.hSD, "East");
        this.hSD.setPreferredSize(dimension2);
        this.hSD.setText("0.0");
        this.hSE.setOpaque(false);
        this.hSE.add((Component)this.hSF, "Center");
        this.hSF.setOpaque(false);
        this.hSF.getViewport().add((Component)this.hSG);
        this.hSG.add(this.hSH);
        this.hSH.setTitle("Special Effects");
        this.hSE.add((Component)this.hSI, "South");
        this.hSI.add(this.hSJ);
        this.hSI.setBackground(this.hSH.getBackground());
        this.akt.add((Component)this.alL, "South");
        this.alL.setOpaque(false);
        this.alL.add(this.alM);
        this.ezQ.add(this.akt);
    }

    private void tY() {
        this.hSd.addChangeListener(new cpa(this));
        this.hSe.addFocusListener(new coy(this));
        this.hSm.addChangeListener(new cpd(this));
        this.hSn.addFocusListener(new cpb(this));
        this.hSq.addChangeListener(new cpf(this));
        this.hSr.addFocusListener(new cpe(this));
        this.hSu.addChangeListener(new cph(this));
        this.hSv.addFocusListener(new cpg(this));
        this.hSy.addChangeListener(new cpk(this));
        this.hSz.addFocusListener(new lvu(this));
        this.hSC.addChangeListener(new lvw(this));
        this.hSD.addFocusListener(new lvs(this));
        this.hSa.addActionListener(new lvt(this));
        this.hfT.addActionListener(new lwa(this));
        this.hSJ.addActionListener(new lwb(this));
        this.hRT.addMouseListener(new lvy(this));
        this.alM.addActionListener(new lvz(this));
        this.akz.addActionListener(new lvn(this));
        this.akA.addActionListener(new lvp(this));
    }

    private int bnU() {
        int n2 = 0;
        for (Object k2 : this.hSM.keySet()) {
            int n3;
            if (!(k2 instanceof Integer) || (n3 = ((Integer)k2).intValue()) <= n2) continue;
            n2 = n3;
        }
        return n2;
    }

    private boolean bnV() {
        int n2;
        int n3 = this.hSd.getValue();
        float f2 = (float)n3 / 10.0f;
        this.hSN.q(f2);
        n3 = this.hSm.getValue();
        f2 = (float)n3 / 10.0f;
        this.hSN.bt(f2);
        n3 = this.hSq.getValue();
        f2 = (float)n3 / 10.0f;
        this.hSN.s(f2);
        n3 = this.hSu.getValue();
        f2 = (float)n3 / 10.0f;
        this.hSN.t(f2);
        n3 = this.hSy.getValue();
        f2 = (float)n3 / 10.0f;
        this.hSN.setMaxVelocity(f2);
        n3 = this.hSC.getValue();
        f2 = (float)n3 / 10.0f;
        this.hSN.p(f2);
        String string = this.hRZ.getText();
        int n4 = hsj.bvK().getType(string);
        this.hSN.au(n4);
        this.hSN.h(this.hSh.isSelected());
        this.hSN.bp(this.hSj.isSelected());
        int n5 = 3;
        boolean bl2 = false;
        md[] mdArray = new md[this.hSO.size()];
        for (n2 = 0; n2 < this.hSO.size(); ++n2) {
            md md2;
            String string2 = (String)((JComboBox)this.hSO.get(n2)).getSelectedItem();
            String string3 = (String)((JComboBox)this.hSP.get(n2)).getSelectedItem();
            int n6 = iuh.op(string3);
            int n7 = lut.Q(string2);
            if (n6 == n5) {
                bl2 = true;
            }
            mdArray[n2] = md2 = new md(n7, n6);
        }
        this.hSN.a(mdArray);
        n2 = hsj.bvJ().getType(this.hRW.getText());
        this.hSN.S(n2);
        return bl2;
    }

    private void bnW() {
        this.x("None", 0);
        this.hSH.revalidate();
    }

    private void uh() {
        if (this.bnV()) {
            this.hSQ.ek(hRR);
            JOptionPane.showInternalMessageDialog(this.akt, "Missile Info SFFile Saved");
        } else {
            JOptionPane.showInternalMessageDialog(this.akt, "You have To Specify A Missile Special Effect With Fired Type");
        }
    }

    private void bnX() {
        if (this.hSN != null) {
            this.bnZ();
            String string = this.hSN.getResourceName();
            String string2 = this.hSN.getSkillName();
            boolean bl2 = this.hSN.bO();
            boolean bl3 = this.hSN.At();
            float f2 = this.hSN.Au();
            float f3 = this.hSN.bJ();
            float f4 = this.hSN.bH();
            float f5 = this.hSN.bK();
            float f6 = this.hSN.getMaxVelocity();
            float f7 = this.hSN.bG();
            this.hRW.setText(string);
            this.hRZ.setText(string2);
            this.hSh.setSelected(bl2);
            this.hSj.setSelected(bl3);
            this.hSd.setValue((int)f4 * 10);
            this.hSe.setText(String.valueOf(f4));
            this.hSm.setValue((int)f2 * 10);
            this.hSn.setText(String.valueOf(f2));
            this.hSq.setValue((int)f3 * 10);
            this.hSr.setText(String.valueOf(f3));
            this.hSq.setValue((int)f3 * 10);
            this.hSr.setText(String.valueOf(f3));
            this.hSu.setValue((int)f5 * 10);
            this.hSv.setText(String.valueOf(f5));
            this.hSy.setValue((int)f6 * 10);
            this.hSz.setText(String.valueOf(f6));
            this.hSC.setValue((int)f7 * 10);
            this.hSD.setText(String.valueOf(f7));
            this.bnY();
        }
    }

    private void bnY() {
        this.hSH.removeAll();
        this.hSH.revalidate();
        md[] mdArray = this.hSN.Av();
        for (int i2 = 0; i2 < mdArray.length; ++i2) {
            md md2 = mdArray[i2];
            String string = md2.getSpecialEffectName();
            int n2 = md2.tC;
            this.x(string, n2);
        }
    }

    private void tX() {
        for (Object k2 : this.alw.keySet()) {
            if (!(k2 instanceof String)) continue;
            this.alx.add(k2);
        }
    }

    private void x(String string, int n2) {
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new GridLayout(1, 2));
        JComboBox jComboBox = new JComboBox(this.alx);
        jComboBox.setSelectedItem(string);
        Vector<String> vector = new Vector<String>();
        vector.add(iuh.DT(1));
        vector.add(iuh.DT(2));
        vector.add(iuh.DT(3));
        JComboBox jComboBox2 = new JComboBox(vector);
        jPanel2.add(jComboBox);
        jPanel2.add(jComboBox2);
        jComboBox2.setSelectedIndex(n2 - 1);
        JPanel jPanel3 = new JPanel(new GridLayout(1, 2));
        JButton jButton = new JButton("Remove");
        jPanel.setOpaque(false);
        jPanel.add((Component)jPanel2, "Center");
        jPanel.add((Component)jPanel3, "East");
        jPanel3.add(jButton);
        jButton.addActionListener(new lvb(this, jPanel));
        this.hSH.add((Component)jPanel);
        this.hSO.add(jComboBox);
        this.hSP.add(jComboBox2);
    }

    private void bnZ() {
        this.hRZ.setText("");
        this.hSh.setSelected(false);
        this.hSj.setSelected(false);
        this.hSd.setValue(0);
        this.hSe.setText("0.0");
        this.hSd.setValue(0);
        this.hSe.setText("0.0");
        this.hSm.setValue(0);
        this.hSn.setText("0.0");
        this.hSq.setValue(0);
        this.hSr.setText("0.0");
        this.hSu.setValue(0);
        this.hSv.setText("0.0");
        this.hSy.setValue(0);
        this.hSz.setText("0.0");
        this.hSC.setValue(0);
        this.hSD.setText("0.0");
        this.hSO.clear();
        this.hSP.clear();
    }

    private void boa() {
        Map map2 = hsj.bvU();
        for (Object k2 : map2.keySet()) {
            dkh.c(0, "SFMissileInfoEditor", "loadMissileInfoItems() Key " + k2);
            if (!(k2 instanceof String)) continue;
            String string = (String)k2;
            this.hRS.add(string);
        }
        this.hRT.setListData(this.hRS);
        this.hRT.revalidate();
    }

    private void ud() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Weapon");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new lup(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.ue();
        jScrollPane.getViewport().add(this.alN);
        jButton.addActionListener(new lur(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void ue() {
        this.alO = new DefaultMutableTreeNode("Weapons");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            int n2 = dux2.getType("r_Items");
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
                this.b(this.alO, dux2, fcv3);
                break;
            }
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = dux2.getType("r_Weapons");
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            boolean bl2 = dux2.isDescendant(fcv3.getType(), n2);
            if (bl2) {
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
    }

    private void bob() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Weapons");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Skill");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new lus(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.TX();
        jScrollPane.getViewport().add(this.hSK);
        jButton.addActionListener(new luu(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void TX() {
        fcv fcv2;
        this.hSL = new DefaultMutableTreeNode("Skills");
        dux dux2 = hsj.bvK();
        fcv fcv3 = dux2.d(fcv2 = dux2.awh());
        if (fcv3 != null) {
            this.d(this.hSL, dux2, fcv3);
        }
    }

    private void d(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            dkh.c(2, "SFMissileInfoEditor", "parseSkillTree() Type :" + fcv3.getType());
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.d(defaultMutableTreeNode2, dux2, fcv3);
            }
            fcv3 = dux2.e(fcv3);
        }
        this.hSK = new JTree(defaultMutableTreeNode);
        this.hSK.getSelectionModel().setSelectionMode(1);
    }

    static /* synthetic */ JSlider a(hbz hbz2) {
        return hbz2.hSd;
    }

    static /* synthetic */ JFormattedTextField b(hbz hbz2) {
        return hbz2.hSe;
    }

    static /* synthetic */ aod c(hbz hbz2) {
        return hbz2.hSN;
    }

    static /* synthetic */ JPanel d(hbz hbz2) {
        return hbz2.akt;
    }

    static /* synthetic */ JSlider e(hbz hbz2) {
        return hbz2.hSm;
    }

    static /* synthetic */ JFormattedTextField f(hbz hbz2) {
        return hbz2.hSn;
    }

    static /* synthetic */ JSlider g(hbz hbz2) {
        return hbz2.hSq;
    }

    static /* synthetic */ JFormattedTextField h(hbz hbz2) {
        return hbz2.hSr;
    }

    static /* synthetic */ JSlider i(hbz hbz2) {
        return hbz2.hSu;
    }

    static /* synthetic */ JFormattedTextField j(hbz hbz2) {
        return hbz2.hSv;
    }

    static /* synthetic */ JSlider k(hbz hbz2) {
        return hbz2.hSy;
    }

    static /* synthetic */ JFormattedTextField l(hbz hbz2) {
        return hbz2.hSz;
    }

    static /* synthetic */ JSlider m(hbz hbz2) {
        return hbz2.hSC;
    }

    static /* synthetic */ JFormattedTextField n(hbz hbz2) {
        return hbz2.hSD;
    }

    static /* synthetic */ void o(hbz hbz2) {
        hbz2.bob();
    }

    static /* synthetic */ void p(hbz hbz2) {
        hbz2.ud();
    }

    static /* synthetic */ void q(hbz hbz2) {
        hbz2.bnW();
    }

    static /* synthetic */ boolean r(hbz hbz2) {
        return hbz2.bnV();
    }

    static /* synthetic */ JList s(hbz hbz2) {
        return hbz2.hRT;
    }

    static /* synthetic */ Map t(hbz hbz2) {
        return hbz2.hSM;
    }

    static /* synthetic */ aod a(hbz hbz2, aod aod2) {
        hbz2.hSN = aod2;
        return hbz2.hSN;
    }

    static /* synthetic */ void u(hbz hbz2) {
        hbz2.bnX();
    }

    static /* synthetic */ void v(hbz hbz2) {
        hbz2.uh();
    }

    static /* synthetic */ int w(hbz hbz2) {
        return hbz2.bnU();
    }

    static /* synthetic */ Vector x(hbz hbz2) {
        return hbz2.hRS;
    }

    static /* synthetic */ void y(hbz hbz2) {
        hbz2.bnZ();
    }

    static /* synthetic */ JTaskPaneGroup z(hbz hbz2) {
        return hbz2.hSH;
    }

    static /* synthetic */ JTree A(hbz hbz2) {
        return hbz2.alN;
    }

    static /* synthetic */ JTextField B(hbz hbz2) {
        return hbz2.hRW;
    }

    static /* synthetic */ JTree C(hbz hbz2) {
        return hbz2.hSK;
    }

    static /* synthetic */ JTextField D(hbz hbz2) {
        return hbz2.hRZ;
    }
}

