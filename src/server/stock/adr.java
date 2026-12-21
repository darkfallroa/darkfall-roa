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

public class adr
extends dqj {
    private frh fx = null;
    private final Dimension aks = new Dimension(650, 600);
    private JPanel akt = new JPanel(new BorderLayout());
    private JPanel aku = new JPanel(new BorderLayout());
    private JScrollPane akv = new JScrollPane();
    private Vector akw = new Vector();
    private JList akx = new JList(this.akw);
    private JPanel aky = new JPanel(new FlowLayout());
    private JButton akz = new JButton("Add");
    private JButton akA = new JButton("Remove");
    private JScrollPane akB = new JScrollPane();
    private JTaskPane akC = new JTaskPane();
    private JTaskPaneGroup akD = new JTaskPaneGroup();
    private JPanel akE = new JPanel(new BorderLayout());
    private JLabel akF = new JLabel("Missile Type");
    private Vector akG = new Vector();
    private JComboBox akH = new JComboBox(this.akG);
    private JPanel akI = new JPanel(new BorderLayout());
    private JLabel akJ = new JLabel("Radius");
    private JSlider akK = new JSlider(0, 1000);
    private JFormattedTextField akL = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel akM = new JPanel(new BorderLayout());
    private JLabel akN = new JLabel("Damage Type");
    private JTextField akO = new JTextField();
    private JButton akP = new JButton("Effect");
    private JPanel akQ = new JPanel(new BorderLayout());
    private JLabel akR = new JLabel("Damage Type 2");
    private JTextField akS = new JTextField();
    private JButton akT = new JButton("Effect");
    private JPanel akU = new JPanel(new BorderLayout());
    private JLabel akV = new JLabel("Damage");
    private JSlider akW = new JSlider(-1000, 1000);
    private JFormattedTextField akX = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel akY = new JPanel(new BorderLayout());
    private JLabel akZ = new JLabel("Ammo");
    private JSlider ala = new JSlider(-1, 1000);
    private JFormattedTextField alb = new JFormattedTextField(new DecimalFormat("#"));
    private JPanel alc = new JPanel(new BorderLayout());
    private JLabel ald = new JLabel("Max Speed");
    private JSlider ale = new JSlider(0, 40);
    private JFormattedTextField alf = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel alg = new JPanel(new BorderLayout());
    private JLabel alh = new JLabel("Yaw Turn Angle");
    private JSlider ali = new JSlider(0, 31);
    private JFormattedTextField alj = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel alk = new JPanel(new BorderLayout());
    private JLabel all = new JLabel("Pitch Turn Angle");
    private JSlider alm = new JSlider(0, 31);
    private JFormattedTextField aln = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel alo = new JPanel(new BorderLayout());
    private JLabel alp = new JLabel("Reload Timer");
    private JSlider alq = new JSlider(0, 1000);
    private JFormattedTextField alr = new JFormattedTextField(new DecimalFormat("#.0"));
    private JPanel als = new JPanel(new BorderLayout());
    private JLabel alt = new JLabel("Acceleration Time");
    private JSlider alu = new JSlider(0, 50);
    private JFormattedTextField alv = new JFormattedTextField(new DecimalFormat("#.0"));
    private Map alw = hsj.bvM();
    private Vector alx = new Vector();
    private static final String aly = "NONE";
    private JPanel alz = new JPanel(new BorderLayout());
    private JLabel alA = new JLabel("Spawn Effect");
    private JComboBox alB = new JComboBox(this.alx);
    private JPanel alC = new JPanel(new BorderLayout());
    private JLabel alD = new JLabel("Damage Effect");
    private JComboBox alE = new JComboBox(this.alx);
    private JPanel alF = new JPanel(new BorderLayout());
    private JLabel alG = new JLabel("Kill Effect");
    private JComboBox alH = new JComboBox(this.alx);
    private JPanel alI = new JPanel(new BorderLayout());
    private JLabel alJ = new JLabel("No Ammo Effect");
    private JComboBox alK = new JComboBox(this.alx);
    private JPanel alL = new JPanel(new FlowLayout(2));
    private JButton alM = new JButton("Save Cannon Info List SFFile");
    private JTree alN;
    private DefaultMutableTreeNode alO;
    private JTree alP;
    private DefaultMutableTreeNode alQ;
    private ity alR = new ity();
    private Map alS = hsj.bvV();
    private cvt alT = null;

    public adr() {
        super(false);
        this.setTitle("Gun Cannon Tool");
        this.setClosable(true);
        this.setSize(this.aks);
        this.tX();
        this.bX();
        this.tY();
        this.ug();
    }

    public void a(frh frh2) {
        this.fx = frh2;
        this.fx.getAlignmentY();
    }

    private void tX() {
        for (Object k2 : this.alw.keySet()) {
            String string;
            if (!(k2 instanceof String) || (string = (String)k2).startsWith(aly)) continue;
            this.alx.add(k2);
        }
    }

    private void bX() {
        this.ub();
        if (this.akw.size() == 0) {
            this.aI(false);
        }
        Dimension dimension = new Dimension(80, 25);
        this.akB.getViewport().add((Component)this.akC);
        this.akC.add(this.akD);
        this.akD.setTitle("Cannon Attributes");
        this.akt.add((Component)this.aku, "West");
        this.akt.add((Component)this.akB, "Center");
        this.akt.add((Component)this.alL, "South");
        this.aku.add((Component)this.akv, "Center");
        this.aku.add((Component)this.aky, "South");
        this.akv.getViewport().add(this.akx);
        this.aku.setBorder(BorderFactory.createTitledBorder("Cannon Guns"));
        this.aky.add(this.akz);
        this.aky.add(this.akA);
        this.alL.add(this.alM);
        this.akD.add((Component)this.akE);
        this.akD.add((Component)this.akI);
        this.akD.add((Component)this.akM);
        this.akD.add((Component)this.akQ);
        this.akD.add((Component)this.akU);
        this.akD.add((Component)this.akY);
        this.akD.add((Component)this.alc);
        this.akD.add((Component)this.alg);
        this.akD.add((Component)this.alk);
        this.akD.add((Component)this.als);
        this.akD.add((Component)this.alo);
        this.akD.add((Component)this.alz);
        this.akD.add((Component)this.alC);
        this.akD.add((Component)this.alF);
        this.akD.add((Component)this.alI);
        this.akE.add((Component)this.akF, "West");
        this.akE.setOpaque(false);
        this.akE.add((Component)this.akH, "Center");
        this.akF.setPreferredSize(dimension);
        this.akF.setOpaque(false);
        this.akI.add((Component)this.akJ, "West");
        this.akI.setOpaque(false);
        this.akI.add((Component)this.akK, "Center");
        this.akK.setOpaque(false);
        this.akK.setValue(0);
        this.akI.add((Component)this.akL, "East");
        this.akL.setPreferredSize(new Dimension(40, 25));
        this.akL.setText("0.0");
        this.akJ.setPreferredSize(dimension);
        this.akJ.setOpaque(false);
        this.akM.add((Component)this.akN, "West");
        this.akM.setOpaque(false);
        this.akM.add((Component)this.akO, "Center");
        this.akO.setEditable(false);
        this.akM.add((Component)this.akP, "East");
        this.akN.setPreferredSize(dimension);
        this.akN.setOpaque(false);
        this.akQ.add((Component)this.akR, "West");
        this.akQ.setOpaque(false);
        this.akQ.add((Component)this.akS, "Center");
        this.akS.setEditable(false);
        this.akQ.add((Component)this.akT, "East");
        this.akR.setPreferredSize(dimension);
        this.akR.setOpaque(false);
        this.akU.add((Component)this.akV, "West");
        this.akU.setOpaque(false);
        this.akU.add((Component)this.akW, "Center");
        this.akW.setOpaque(false);
        this.akW.setValue(0);
        this.akX.setText("0.0");
        this.akU.add((Component)this.akX, "East");
        this.akX.setPreferredSize(new Dimension(40, 25));
        this.akV.setPreferredSize(dimension);
        this.akV.setOpaque(false);
        this.akY.add((Component)this.akZ, "West");
        this.akY.setOpaque(false);
        this.akY.add((Component)this.ala, "Center");
        this.ala.setOpaque(false);
        this.ala.setValue(0);
        this.alb.setText("0");
        this.akY.add((Component)this.alb, "East");
        this.alb.setPreferredSize(new Dimension(40, 25));
        this.akZ.setPreferredSize(dimension);
        this.akZ.setOpaque(false);
        this.alc.add((Component)this.ald, "West");
        this.alc.setOpaque(false);
        this.alc.add((Component)this.ale, "Center");
        this.ale.setOpaque(false);
        this.ale.setValue(0);
        this.alf.setText("0.0");
        this.alc.add((Component)this.alf, "East");
        this.alf.setPreferredSize(new Dimension(40, 25));
        this.ald.setPreferredSize(dimension);
        this.ald.setOpaque(false);
        this.alg.add((Component)this.alh, "West");
        this.alg.setOpaque(false);
        this.alg.add((Component)this.ali, "Center");
        this.ali.setOpaque(false);
        this.ali.setValue(0);
        this.alj.setText("0.0");
        this.alg.add((Component)this.alj, "East");
        this.alj.setPreferredSize(new Dimension(40, 25));
        this.alh.setPreferredSize(dimension);
        this.alh.setOpaque(false);
        this.alk.add((Component)this.all, "West");
        this.alk.setOpaque(false);
        this.alk.add((Component)this.alm, "Center");
        this.alm.setOpaque(false);
        this.alm.setValue(0);
        this.aln.setText("0.0");
        this.alk.add((Component)this.aln, "East");
        this.aln.setPreferredSize(new Dimension(40, 25));
        this.all.setPreferredSize(dimension);
        this.all.setOpaque(false);
        this.als.add((Component)this.alt, "West");
        this.als.setOpaque(false);
        this.als.add((Component)this.alu, "Center");
        this.alu.setOpaque(false);
        this.alu.setValue(0);
        this.alv.setText("0.0");
        this.als.add((Component)this.alv, "East");
        this.alv.setPreferredSize(new Dimension(40, 25));
        this.alt.setPreferredSize(dimension);
        this.alt.setOpaque(false);
        this.alo.add((Component)this.alp, "West");
        this.alo.setOpaque(false);
        this.alo.add((Component)this.alq, "Center");
        this.alq.setOpaque(false);
        this.alq.setValue(0);
        this.alr.setText("0.0");
        this.alo.add((Component)this.alr, "East");
        this.alr.setPreferredSize(new Dimension(40, 25));
        this.alp.setPreferredSize(dimension);
        this.alp.setOpaque(false);
        this.alz.add((Component)this.alA, "West");
        this.alz.setOpaque(false);
        this.alz.add((Component)this.alB, "Center");
        this.alA.setPreferredSize(dimension);
        this.alA.setOpaque(false);
        this.alC.add((Component)this.alD, "West");
        this.alC.setOpaque(false);
        this.alC.add((Component)this.alE, "Center");
        this.alD.setPreferredSize(dimension);
        this.alD.setOpaque(false);
        this.alF.add((Component)this.alG, "West");
        this.alF.setOpaque(false);
        this.alF.add((Component)this.alH, "Center");
        this.alG.setPreferredSize(dimension);
        this.alG.setOpaque(false);
        this.alI.add((Component)this.alJ, "West");
        this.alI.setOpaque(false);
        this.alI.add((Component)this.alK, "Center");
        this.alJ.setPreferredSize(dimension);
        this.alJ.setOpaque(false);
        this.ezQ.add(this.akt);
    }

    private void tY() {
        this.akx.addMouseListener(new bfn(this));
        this.akx.addKeyListener(new bfo(this));
        this.akz.addActionListener(new bfl(this));
        this.akA.addActionListener(new bfm(this));
        this.alM.addActionListener(new bfi(this));
        this.akP.addActionListener(new bfj(this));
        this.akT.addActionListener(new bff(this));
        this.akK.addChangeListener(new bfh(this));
        this.akL.addFocusListener(new bfe(this));
        this.akW.addChangeListener(new aqv(this));
        this.akX.addFocusListener(new aqu(this));
        this.ala.addChangeListener(new aqx(this));
        this.alb.addFocusListener(new aqw(this));
        this.ale.addChangeListener(new ari(this));
        this.alf.addFocusListener(new ark(this));
        this.ali.addChangeListener(new arl(this));
        this.alj.addFocusListener(new arm(this));
        this.alm.addChangeListener(new arn(this));
        this.aln.addFocusListener(new arp(this));
        this.alu.addChangeListener(new ana(this));
        this.alv.addFocusListener(new amu(this));
        this.alq.addChangeListener(new amx(this));
        this.alr.addFocusListener(new amr(this));
    }

    private void tZ() {
        if (this.alT != null) {
            int n2;
            String string = (String)this.akH.getSelectedItem();
            if (string != null) {
                n2 = this.bE(string);
                if (n2 != -1) {
                    this.alT.mA(n2);
                    this.alT.fT(string);
                } else {
                    dkh.c(5, "SFGunCannonTool", "createListeners() Missile [" + string + "] Doesn't Exist");
                }
            }
            n2 = this.akK.getValue();
            float f2 = (float)n2 / 10.0f;
            this.alT.ee(f2);
            String string2 = this.akO.getText();
            this.alT.mz(hsj.bvG().getType(string2));
            String string3 = this.akS.getText();
            this.alT.mC(hsj.bvG().getType(string3));
            n2 = this.akW.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.ed(f2);
            n2 = this.ala.getValue();
            this.alT.mB(n2);
            n2 = this.ale.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.eg(f2);
            n2 = this.ali.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.ei(f2);
            n2 = this.alm.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.eh(f2);
            n2 = this.alu.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.ef(f2);
            n2 = this.alq.getValue();
            f2 = (float)n2 / 10.0f;
            this.alT.ej(f2);
            String string4 = (String)this.alB.getSelectedItem();
            this.alT.fW(string4);
            String string5 = (String)this.alE.getSelectedItem();
            this.alT.fU(string5);
            String string6 = (String)this.alH.getSelectedItem();
            this.alT.fV(string6);
            String string7 = (String)this.alK.getSelectedItem();
            this.alT.fX(string7);
        }
    }

    private void ua() {
        int n2 = this.akx.getSelectedIndex();
        if (n2 != -1) {
            String string = (String)this.akx.getSelectedValue();
            int n3 = hsj.bvJ().getType(string);
            if (n3 != -1) {
                this.alT = (cvt)this.alS.get(new Integer(n3));
                float f2 = this.alT.akj();
                int n4 = this.alT.aki();
                int n5 = this.alT.aks();
                float f3 = this.alT.akh();
                int n6 = this.alT.akn();
                float f4 = this.alT.ako();
                float f5 = this.alT.akq();
                float f6 = this.alT.akp();
                float f7 = this.alT.akm();
                float f8 = this.alT.akr();
                String string2 = this.alT.akv();
                String string3 = this.alT.akt();
                String string4 = this.alT.aku();
                String string5 = this.alT.akw();
                this.aI(true);
                this.akH.setSelectedItem(this.alT.akl());
                this.akK.setValue((int)(f2 * 10.0f));
                this.akL.setText(String.valueOf(f2));
                this.akO.setText(hsj.bvG().getName(n4));
                if (n5 != -1) {
                    this.akS.setText(hsj.bvG().getName(n5));
                } else {
                    this.akS.setText("");
                }
                this.akW.setValue((int)(f3 * 10.0f));
                this.akX.setText(String.valueOf(f3));
                this.ala.setValue(n6);
                this.alb.setText(String.valueOf(n6));
                this.ale.setValue((int)(f4 * 10.0f));
                this.alf.setText(String.valueOf(f4));
                this.ali.setValue((int)(f5 * 10.0f));
                this.alj.setText(String.valueOf(f5));
                this.alm.setValue((int)(f6 * 10.0f));
                this.aln.setText(String.valueOf(f6));
                this.alu.setValue((int)(f7 * 10.0f));
                this.alv.setText(String.valueOf(f7));
                this.alq.setValue((int)(f8 * 10.0f));
                this.alr.setText(String.valueOf(f8));
                this.alB.setSelectedItem(string2);
                this.alE.setSelectedItem(string3);
                this.alH.setSelectedItem(string4);
                this.alK.setSelectedItem(string5);
            }
        }
    }

    private void ub() {
        Map map2 = hsj.bvU();
        for (Object k2 : map2.keySet()) {
            if (!(k2 instanceof String)) continue;
            String string = (String)k2;
            this.akG.add(string);
        }
        this.akH.revalidate();
    }

    private int bE(String string) {
        aod aod2 = (aod)hsj.bvU().get(string);
        if (aod2 != null) {
            return aod2.getType();
        }
        return -1;
    }

    private void a(JButton jButton) {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Effects");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton2 = new JButton("Select Effect");
        JButton jButton3 = new JButton("Close");
        jButton3.addActionListener(new ams(this, jDialog));
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        JScrollPane jScrollPane = new JScrollPane();
        this.uc();
        jScrollPane.getViewport().add(this.alP);
        jButton2.addActionListener(new anf(this, jButton, jDialog));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void uc() {
        fcv fcv2;
        this.alQ = new DefaultMutableTreeNode("Effects");
        dux dux2 = hsj.bvG();
        fcv fcv3 = dux2.d(fcv2 = dux2.awh());
        if (fcv3 != null) {
            this.a(this.alQ, dux2, fcv3);
        }
    }

    private void a(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            DefaultMutableTreeNode defaultMutableTreeNode2;
            dkh.c(2, "SFCunCannonTool", "parseEffectTree() Type :" + fcv3.getType());
            if (dux2.d(fcv3) == null) {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
            } else {
                defaultMutableTreeNode2 = new DefaultMutableTreeNode(fcv3.getName());
                defaultMutableTreeNode.add(defaultMutableTreeNode2);
                this.a(defaultMutableTreeNode2, dux2, fcv3);
            }
            fcv3 = dux2.e(fcv3);
        }
        this.alP = new JTree(defaultMutableTreeNode);
        this.alP.getSelectionModel().setSelectionMode(1);
    }

    private void ud() {
        JDialog jDialog = new JDialog();
        jDialog.setTitle("Artillery");
        JPanel jPanel = new JPanel(new BorderLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JButton jButton = new JButton("Add Artillery");
        JButton jButton2 = new JButton("Close");
        jButton2.addActionListener(new ane(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        JScrollPane jScrollPane = new JScrollPane();
        this.ue();
        jScrollPane.getViewport().add(this.alN);
        jButton.addActionListener(new and(this));
        jPanel.add((Component)jScrollPane, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        jDialog.setModal(true);
        jDialog.setSize(250, 500);
        jDialog.setLocation((int)this.aks.getWidth() / 2, (int)this.aks.getHeight() / 2);
        jDialog.setVisible(true);
    }

    private void ue() {
        this.alO = new DefaultMutableTreeNode("Artillery");
        dux dux2 = hsj.bvJ();
        fcv fcv2 = dux2.awh();
        fcv fcv3 = dux2.d(fcv2);
        while (fcv3 != null) {
            this.b(this.alO, dux2, fcv3);
            fcv3 = dux2.e(fcv3);
        }
    }

    private void b(DefaultMutableTreeNode defaultMutableTreeNode, dux dux2, fcv fcv2) {
        int n2 = lft.lcS;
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

    private void bF(String string) {
        int n2 = hsj.bvJ().getType(string);
        if (n2 != -1) {
            cvt cvt2 = new cvt();
            cvt2.S(n2);
            this.alS.put(new Integer(n2), cvt2);
            this.akw.add(string);
            this.akx.setListData(this.akw);
            this.akx.revalidate();
        } else {
            JOptionPane.showInternalMessageDialog(this.akt, "Resource [" + string + "] Doesn't Exist In Resource Tree");
        }
    }

    private void aI(boolean bl2) {
        this.akH.setEnabled(bl2);
        this.akK.setEnabled(bl2);
        this.akL.setEnabled(bl2);
        this.akW.setEnabled(bl2);
        this.akX.setEnabled(bl2);
        this.akO.setEnabled(bl2);
        this.akS.setEnabled(bl2);
        this.akP.setEnabled(bl2);
        this.akT.setEnabled(bl2);
        this.ala.setEnabled(bl2);
        this.alb.setEnabled(bl2);
        this.ala.setEnabled(bl2);
        this.alb.setEnabled(bl2);
        this.ale.setEnabled(bl2);
        this.alf.setEnabled(bl2);
        this.ali.setEnabled(bl2);
        this.alj.setEnabled(bl2);
        this.alm.setEnabled(bl2);
        this.aln.setEnabled(bl2);
        this.alu.setEnabled(bl2);
        this.alv.setEnabled(bl2);
        this.alq.setEnabled(bl2);
        this.alr.setEnabled(bl2);
        this.alB.setEnabled(bl2);
        this.alE.setEnabled(bl2);
        this.alH.setEnabled(bl2);
        this.alK.setEnabled(bl2);
    }

    private void uf() {
        int n2;
        String string = (String)this.akx.getSelectedValue();
        if (this.alT != null && (n2 = this.alT.br()) != -1) {
            if (this.alS.remove(new Integer(n2)) != null) {
                this.akw.remove(string);
                this.akx.setListData(this.akw);
                this.akx.revalidate();
                if (this.akw.size() > 0) {
                    this.akx.setSelectedIndex(0);
                    this.ua();
                }
            } else {
                dkh.c(5, "SFGunCannonTool", "removeCannonInfoEntry() Entry [" + string + "] Not Exist In CannonMap");
            }
        }
    }

    private void ug() {
        for (Integer n2 : this.alS.keySet()) {
            String string = hsj.bvJ().getName(n2);
            if (string == null || string.trim().equals("")) continue;
            this.akw.add(string);
        }
        this.akx.setListData(this.akw);
        this.akx.revalidate();
    }

    private void uh() {
        if (this.alT != null) {
            this.tZ();
        }
        this.alR.bKg();
        JOptionPane.showInternalMessageDialog(this, "Cannon Info SFFile Saved");
    }

    static /* synthetic */ void a(adr adr2) {
        adr2.tZ();
    }

    static /* synthetic */ void b(adr adr2) {
        adr2.ua();
    }

    static /* synthetic */ void c(adr adr2) {
        adr2.ud();
    }

    static /* synthetic */ void d(adr adr2) {
        adr2.uf();
    }

    static /* synthetic */ void e(adr adr2) {
        adr2.uh();
    }

    static /* synthetic */ JButton f(adr adr2) {
        return adr2.akP;
    }

    static /* synthetic */ void a(adr adr2, JButton jButton) {
        adr2.a(jButton);
    }

    static /* synthetic */ JButton g(adr adr2) {
        return adr2.akT;
    }

    static /* synthetic */ JSlider h(adr adr2) {
        return adr2.akK;
    }

    static /* synthetic */ JFormattedTextField i(adr adr2) {
        return adr2.akL;
    }

    static /* synthetic */ JSlider j(adr adr2) {
        return adr2.akW;
    }

    static /* synthetic */ JFormattedTextField k(adr adr2) {
        return adr2.akX;
    }

    static /* synthetic */ JSlider l(adr adr2) {
        return adr2.ala;
    }

    static /* synthetic */ JFormattedTextField m(adr adr2) {
        return adr2.alb;
    }

    static /* synthetic */ JSlider n(adr adr2) {
        return adr2.ale;
    }

    static /* synthetic */ JFormattedTextField o(adr adr2) {
        return adr2.alf;
    }

    static /* synthetic */ JSlider p(adr adr2) {
        return adr2.ali;
    }

    static /* synthetic */ JFormattedTextField q(adr adr2) {
        return adr2.alj;
    }

    static /* synthetic */ JSlider r(adr adr2) {
        return adr2.alm;
    }

    static /* synthetic */ JFormattedTextField s(adr adr2) {
        return adr2.aln;
    }

    static /* synthetic */ JSlider t(adr adr2) {
        return adr2.alu;
    }

    static /* synthetic */ JFormattedTextField u(adr adr2) {
        return adr2.alv;
    }

    static /* synthetic */ JSlider v(adr adr2) {
        return adr2.alq;
    }

    static /* synthetic */ JFormattedTextField w(adr adr2) {
        return adr2.alr;
    }

    static /* synthetic */ JTree x(adr adr2) {
        return adr2.alP;
    }

    static /* synthetic */ JTextField y(adr adr2) {
        return adr2.akO;
    }

    static /* synthetic */ JTextField z(adr adr2) {
        return adr2.akS;
    }

    static /* synthetic */ cvt A(adr adr2) {
        return adr2.alT;
    }

    static /* synthetic */ JTree B(adr adr2) {
        return adr2.alN;
    }

    static /* synthetic */ Vector C(adr adr2) {
        return adr2.akw;
    }

    static /* synthetic */ void a(adr adr2, String string) {
        adr2.bF(string);
    }
}

