// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$AttachedMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$DummyMeshPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$MaterialPriorityLevels;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$SubsetMeshPriorityLevels;

public class etb
extends JPanel {
    private final String fAq = "MaterialShaderPairPane";
    private final String fAr = "MeshPane";
    private JTextField fAs;
    private JTextField fAt;
    private JPanel ckU;
    private CardLayout ckV;
    private JComboBox fAu;
    private JTextField fAv;
    private JTextField fAw;
    private JTextField fAx;
    private JButton fAy;
    private JTextField fAz;
    private JTextField fAA;
    private JComboBox fAB;
    private JComboBox fAC;
    private JComboBox fAD;
    private JButton fAE;
    private String[] fAF;
    private String[] fAG;
    private String[] fAH;
    private String[] fAI;
    private fwq Wu = null;
    private Color fAJ = Color.red;
    private Color ckW = Color.white;
    private String fAK = "";
    private sd fAL = null;
    private jie fAM = null;
    private kzt fAN = null;
    private dux ResourceTree = hsj.bvJ();

    public etb(fwq fwq2) {
        this.Wu = fwq2;
        this.init();
    }

    public void a(sd sd2) {
        this.fAL = sd2;
        if (this.fAL != null) {
            this.fAu.setSelectedItem(this.fAL.mY().name());
            this.fAv.setText("" + this.fAL.aQ());
            this.fAw.setText(this.fAL.mZ().aR()[0]);
            this.fAx.setText(this.fAL.na().kG());
        } else {
            this.fAu.setSelectedItem(null);
            this.fAv.setText(null);
            this.fAw.setText(null);
            this.fAx.setText(null);
        }
        this.ckV.show(this.ckU, "MaterialShaderPairPane");
    }

    public void b(jie jie2) {
        this.fAM = jie2;
        if (this.fAM != null) {
            String string = this.fAM.bQk().name();
            this.fAz.setText(string);
            String string2 = this.fAM.bQn();
            this.fAB.setSelectedItem(string2);
            switch (this.fAM.bQk()) {
                case ATTACHED_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.fAC.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n2 = this.fAF.length;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        defaultComboBoxModel.addElement(this.fAF[i2]);
                    }
                    gxi gxi2 = (gxi)this.fAM;
                    this.fAC.setSelectedItem(gxi2.aKc().name());
                    this.fAD.setSelectedItem(gxi2.getAttachPointName());
                    this.fAD.setEnabled(true);
                    this.fAA.setText(gxi2.getFileName());
                    this.fAA.setEnabled(true);
                    break;
                }
                case DUMMY_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.fAC.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n3 = this.fAG.length;
                    for (int i3 = 0; i3 < n3; ++i3) {
                        defaultComboBoxModel.addElement(this.fAG[i3]);
                    }
                    hdh hdh2 = (hdh)this.fAM;
                    this.fAC.setSelectedItem(hdh2.boL().name());
                    this.fAD.setSelectedItem(null);
                    this.fAD.setEnabled(false);
                    this.fAA.setText(null);
                    this.fAA.setEnabled(false);
                    break;
                }
                case SUBSET_MESHITEM: {
                    DefaultComboBoxModel defaultComboBoxModel = (DefaultComboBoxModel)this.fAC.getModel();
                    defaultComboBoxModel.removeAllElements();
                    int n4 = this.fAI.length;
                    for (int i4 = 0; i4 < n4; ++i4) {
                        defaultComboBoxModel.addElement(this.fAI[i4]);
                    }
                    cca cca2 = (cca)this.fAM;
                    this.fAC.setSelectedItem(cca2.abu().name());
                    this.fAD.setSelectedItem(null);
                    this.fAD.setEnabled(false);
                    this.fAA.setText(cca2.getFileName());
                    this.fAA.setEnabled(true);
                    break;
                }
                default: {
                    dkh.c(5, "SFXMLPaperDollPropertyView", "notifyMeshItemSelected() Invalid meshitemtype provided: " + (Object)((Object)this.fAM.bQk()));
                    assert (false);
                    return;
                }
            }
        } else {
            this.fAz.setText(null);
            this.fAB.setSelectedItem(null);
            this.fAC.setSelectedItem(null);
            this.fAD.setSelectedItem(null);
            this.fAA.setText(null);
        }
        this.ckV.show(this.ckU, "MeshPane");
    }

    public void a(kzt kzt2) {
        this.fAN = kzt2;
        if (this.fAN != null) {
            this.fAs.setText(this.fAN.getResourceName());
            if (this.fAN instanceof foz) {
                foz foz2 = (foz)this.fAN;
                this.fAt.setText(foz2.mN());
            } else {
                this.fAt.setText(null);
            }
        } else {
            this.fAs.setText(null);
            this.fAt.setText(null);
        }
        this.ckV.show(this.ckU, "MeshPane");
    }

    private void init() {
        this.fAF = SFPaperdollConstants$AttachedMeshPriorityLevels.getPriorityLevelNames();
        this.fAG = SFPaperdollConstants$DummyMeshPriorityLevels.getPriorityLevelNames();
        this.fAH = SFPaperdollConstants$MaterialPriorityLevels.getPriorityLevelNames();
        this.fAI = SFPaperdollConstants$SubsetMeshPriorityLevels.getPriorityLevelNames();
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        this.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        this.add((Component)this.aIb(), gridBagConstraints);
        this.ckV = new CardLayout();
        this.ckU = new JPanel();
        this.ckU.setLayout(this.ckV);
        this.ckU.add((Component)this.aIc(), "MaterialShaderPairPane");
        this.ckU.add((Component)this.aId(), "MeshPane");
        this.ckV.show(this.ckU, "MaterialShaderPairPane");
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 2;
        this.add((Component)this.ckU, gridBagConstraints);
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weighty = 1.0;
        gridBagConstraints.fill = 1;
        this.add(Box.createVerticalGlue(), gridBagConstraints);
    }

    private JPanel aIb() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("PaperdollItem Properties"));
        JLabel jLabel = new JLabel("ResourceName");
        this.fAs = new JTextField(20);
        this.fAs.setBackground(this.ckW);
        this.fAs.setEditable(false);
        JLabel jLabel2 = new JLabel("NPCName");
        this.fAt = new JTextField(20);
        this.fAt.setBackground(this.ckW);
        this.fAt.setEditable(false);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.fAs, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.fAt, gridBagConstraints);
        return jPanel;
    }

    private JPanel aIc() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("MaterialShaderPair Properties"));
        JLabel jLabel = new JLabel("PriorityLevel");
        this.fAu = new JComboBox<String>(this.fAH);
        this.fAu.setBackground(this.ckW);
        this.fAu.setEditable(false);
        JLabel jLabel2 = new JLabel("MaterialID");
        this.fAv = new JTextField(5);
        this.fAv.setBackground(this.ckW);
        this.fAv.setEditable(true);
        JLabel jLabel3 = new JLabel("TextureName");
        this.fAw = new JTextField(25);
        this.fAw.setBackground(this.ckW);
        this.fAw.setEditable(true);
        JLabel jLabel4 = new JLabel("ShaderName");
        this.fAx = new JTextField(25);
        this.fAx.setBackground(this.ckW);
        this.fAx.setEditable(true);
        this.fAy = new JButton("Change MaterialShaderPair");
        this.fAy.addActionListener(new aob(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.fAy);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.fAu, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.fAv, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.fAw, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)this.fAx, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.insets = new Insets(10, 0, 10, 10);
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    private JPanel aId() {
        JPanel jPanel = new JPanel();
        jPanel.setBorder(BorderFactory.createTitledBorder("MeshItem Properties"));
        JLabel jLabel = new JLabel("MeshItemType");
        this.fAz = new JTextField(25);
        this.fAz.setBackground(this.ckW);
        this.fAz.setEditable(false);
        JLabel jLabel2 = new JLabel("SubsetID");
        this.fAB = new JComboBox<String>(ctf.ajz());
        this.fAB.setBackground(this.ckW);
        this.fAB.setEditable(false);
        JLabel jLabel3 = new JLabel("PriorityLevel");
        this.fAC = new JComboBox();
        this.fAC.setBackground(this.ckW);
        this.fAC.setEditable(false);
        JLabel jLabel4 = new JLabel("AttachPointName");
        this.fAD = new JComboBox<String>(ezk.aLa());
        this.fAD.setBackground(this.ckW);
        this.fAD.setEditable(false);
        JLabel jLabel5 = new JLabel("FileName");
        this.fAA = new JTextField(25);
        this.fAA.setBackground(this.ckW);
        this.fAA.setEditable(true);
        this.fAE = new JButton("Change MeshItem");
        this.fAE.addActionListener(new aoa(this));
        JPanel jPanel2 = new JPanel();
        jPanel2.setLayout(new FlowLayout());
        jPanel2.add(this.fAE);
        GridBagLayout gridBagLayout = new GridBagLayout();
        GridBagConstraints gridBagConstraints = new GridBagConstraints();
        jPanel.setLayout(gridBagLayout);
        gridBagConstraints.anchor = 18;
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 1;
        gridBagConstraints.gridheight = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.weighty = 0.0;
        gridBagConstraints.fill = 2;
        gridBagConstraints.insets = new Insets(10, 10, 10, 10);
        jPanel.add((Component)jLabel, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.fAz, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel2, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.fAB, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.weightx = 0.0;
        gridBagConstraints.fill = 2;
        jPanel.add((Component)jLabel3, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.fill = 0;
        jPanel.add((Component)this.fAC, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel5, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.fAA, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.weightx = 0.0;
        jPanel.add((Component)jLabel4, gridBagConstraints);
        gridBagConstraints.gridx = 1;
        gridBagConstraints.weightx = 1.0;
        jPanel.add((Component)this.fAD, gridBagConstraints);
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.gridwidth = 2;
        jPanel.add((Component)jPanel2, gridBagConstraints);
        return jPanel;
    }

    static /* synthetic */ JComboBox a(etb etb2) {
        return etb2.fAu;
    }

    static /* synthetic */ JTextField b(etb etb2) {
        return etb2.fAv;
    }

    static /* synthetic */ JTextField c(etb etb2) {
        return etb2.fAw;
    }

    static /* synthetic */ JTextField d(etb etb2) {
        return etb2.fAx;
    }

    static /* synthetic */ sd e(etb etb2) {
        return etb2.fAL;
    }

    static /* synthetic */ fwq f(etb etb2) {
        return etb2.Wu;
    }

    static /* synthetic */ JComboBox g(etb etb2) {
        return etb2.fAB;
    }

    static /* synthetic */ JComboBox h(etb etb2) {
        return etb2.fAC;
    }

    static /* synthetic */ jie i(etb etb2) {
        return etb2.fAM;
    }

    static /* synthetic */ JComboBox j(etb etb2) {
        return etb2.fAD;
    }

    static /* synthetic */ JTextField k(etb etb2) {
        return etb2.fAA;
    }
}

