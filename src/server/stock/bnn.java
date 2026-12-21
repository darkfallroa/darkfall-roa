// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.JToggleButton;
import javax.swing.JToolBar;
import javax.swing.LayoutStyle;
import javax.swing.border.SoftBevelBorder;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.request.terraineditorrequest.SFTerrainEditorSetBrushRequest$SFTerrainEditorMode;
import spenefett.util.SFGUID;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class bnn
extends JInternalFrame {
    private JButton cFN;
    private JButton cFO;
    private JButton cFP;
    private JButton cFQ;
    private JButton cFR;
    private ButtonGroup cFS;
    private JButton cFT;
    private JButton cFU;
    private JButton cFV;
    private JButton cFW;
    private JToggleButton cFX;
    private JToggleButton cFY;
    private JToggleButton cFZ;
    private JToggleButton cGa;
    private JToggleButton cGb;
    private JCheckBox cGc;
    private JCheckBox cGd;
    private JCheckBox cGe;
    private JCheckBox cGf;
    private JCheckBox cGg;
    private JCheckBox cGh;
    private JComboBox cGi;
    private JButton cGj;
    private JLabel cGk;
    private JList cGl;
    private JList cGm;
    private JList cGn;
    private JPanel cGo;
    private JPanel cGp;
    private JPanel cGq;
    private JPanel cGr;
    private JSlider cGs;
    private JSlider cGt;
    private JSlider cGu;
    private JTabbedPane cGv;
    private JTextField cGw;
    private JTextField cGx;
    private JTextPane cGy;
    private JToolBar cGz;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JLabel cGA;
    private JLabel cGB;
    private JPanel tW;
    private JPanel avD;
    private JPanel cGC;
    private JPanel cGD;
    private JPanel cGE;
    private JPanel cGF;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JScrollPane cGG;
    private JScrollPane cGH;
    private frh fx = null;
    private Map cGI = kvs.cgz();
    private SFGUID[] cGJ = null;
    private int[] aHq = null;
    private Set cGK = kvs.cgA();
    private List cGL = null;
    private String cGM = null;
    private Vector cGN = new Vector();
    private int cGO = 1;
    private static bnn cGP = null;
    int cGQ = -1;
    int cGR = 0;

    public bnn() {
        cGP = this;
        this.hf();
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH;
    }

    private void hf() {
        this.cFS = new ButtonGroup();
        this.cGr = new JPanel();
        this.tW = new JPanel();
        this.cGg = new JCheckBox();
        this.cGf = new JCheckBox();
        this.cGh = new JCheckBox();
        this.avD = new JPanel();
        this.cGE = new JPanel();
        this.cGs = new JSlider();
        this.dv = new JLabel();
        this.cGF = new JPanel();
        this.cGt = new JSlider();
        this.Nx = new JLabel();
        this.cGC = new JPanel();
        this.cGj = new jpk(this, null);
        this.cGi = new JComboBox();
        this.cGD = new JPanel();
        this.ajJ = new JLabel();
        this.cGx = new JTextField();
        this.cGc = new JCheckBox();
        this.cFN = new JButton();
        this.cGd = new JCheckBox();
        this.cGz = new JToolBar();
        this.cFX = new JToggleButton();
        this.cFY = new JToggleButton();
        this.cGb = new JToggleButton();
        this.cFZ = new JToggleButton();
        this.cGa = new JToggleButton();
        this.cGv = new JTabbedPane();
        this.cGp = new JPanel();
        this.cFR = new JButton();
        this.cFT = new JButton();
        this.cGq = new JPanel();
        this.tZ = new JScrollPane();
        this.cGm = new JList();
        this.cFP = new JButton();
        this.cGo = new JPanel();
        this.ua = new JScrollPane();
        this.cGn = new JList();
        this.cGu = new JSlider();
        this.ajK = new JLabel();
        this.cGw = new JTextField();
        this.cFO = new JButton();
        this.cGA = new JLabel();
        this.cFQ = new JButton();
        this.cGe = new JCheckBox();
        this.cGG = new JScrollPane();
        this.cGl = new JList();
        this.cGB = new JLabel();
        this.cFU = new JButton();
        this.cGk = new JLabel();
        this.cGH = new JScrollPane();
        this.cGy = new JTextPane();
        this.cFV = new JButton();
        this.cFW = new JButton();
        this.setClosable(true);
        this.cGr.setBorder(BorderFactory.createTitledBorder("Tool Parameters..."));
        this.tW.setBorder(BorderFactory.createBevelBorder(0));
        this.cGg.setText(" Surface Normal");
        this.cGf.setText("Show Light");
        this.cGh.setText("Wireframe(W)");
        GroupLayout groupLayout = new GroupLayout(this.tW);
        this.tW.setLayout(groupLayout);
        groupLayout.setHorizontalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addContainerGap().addComponent(this.cGg).addGap(2, 2, 2).addComponent(this.cGf).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGh).addContainerGap(49, Short.MAX_VALUE)));
        groupLayout.setVerticalGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout.createSequentialGroup().addGroup(groupLayout.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGf, -2, 20, -2).addComponent(this.cGh).addComponent(this.cGg)).addContainerGap(8, Short.MAX_VALUE)));
        this.avD.setBorder(BorderFactory.createBevelBorder(0));
        this.dv.setText("Brush Radius(R)");
        GroupLayout groupLayout2 = new GroupLayout(this.cGE);
        this.cGE.setLayout(groupLayout2);
        groupLayout2.setHorizontalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addComponent(this.dv).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE).addComponent(this.cGs, -2, -1, -2)));
        groupLayout2.setVerticalGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout2.createSequentialGroup().addContainerGap().addGroup(groupLayout2.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cGs, -2, -1, -2).addComponent(this.dv)).addContainerGap()));
        this.Nx.setText("Brush Strength(T)");
        GroupLayout groupLayout3 = new GroupLayout(this.cGF);
        this.cGF.setLayout(groupLayout3);
        groupLayout3.setHorizontalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addComponent(this.Nx).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cGt, -1, 212, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout3.createSequentialGroup().addContainerGap().addGroup(groupLayout3.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cGt, -2, -1, -2).addComponent(this.Nx)).addContainerGap()));
        GroupLayout groupLayout4 = new GroupLayout(this.avD);
        this.avD.setLayout(groupLayout4);
        groupLayout4.setHorizontalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(GroupLayout.Alignment.TRAILING, groupLayout4.createSequentialGroup().addGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cGF, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.cGE, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout4.setVerticalGroup(groupLayout4.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout4.createSequentialGroup().addComponent(this.cGE, -2, 32, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cGF, -2, 32, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.cGC.setBorder(BorderFactory.createBevelBorder(0));
        this.cGj.setText("jButton1");
        this.cGi.setModel(new DefaultComboBoxModel<String>(new String[]{"Linear", "Squared", "InvSquared", "Constant"}));
        GroupLayout groupLayout5 = new GroupLayout(this.cGC);
        this.cGC.setLayout(groupLayout5);
        groupLayout5.setHorizontalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cGi, 0, 95, Short.MAX_VALUE).addComponent(this.cGj, -1, 95, Short.MAX_VALUE));
        groupLayout5.setVerticalGroup(groupLayout5.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout5.createSequentialGroup().addComponent(this.cGj, -2, 80, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGi, -2, -1, -2)));
        this.cGD.setBorder(BorderFactory.createBevelBorder(0));
        this.ajJ.setText("Height(ALT)");
        this.cGx.setText("0");
        this.cGc.setText("Absolute Height");
        this.cFN.setText("BakeMaps");
        this.cGd.setText("Hide Water");
        GroupLayout groupLayout6 = new GroupLayout(this.cGD);
        this.cGD.setLayout(groupLayout6);
        groupLayout6.setHorizontalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.cGc).addGroup(groupLayout6.createSequentialGroup().addComponent(this.ajJ).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGx))).addGroup(groupLayout6.createSequentialGroup().addComponent(this.cFN).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGd))).addContainerGap(47, Short.MAX_VALUE)));
        groupLayout6.setVerticalGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout6.createSequentialGroup().addContainerGap().addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.ajJ).addComponent(this.cGx, -2, -1, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cGc).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout6.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cFN).addComponent(this.cGd)).addContainerGap(17, Short.MAX_VALUE)));
        GroupLayout groupLayout7 = new GroupLayout(this.cGr);
        this.cGr.setLayout(groupLayout7);
        groupLayout7.setHorizontalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING, false).addGroup(groupLayout7.createSequentialGroup().addComponent(this.cGC, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addComponent(this.cGD, -1, -1, Short.MAX_VALUE)).addComponent(this.tW, -1, -1, Short.MAX_VALUE).addComponent(this.avD, -1, -1, Short.MAX_VALUE))));
        groupLayout7.setVerticalGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout7.createSequentialGroup().addContainerGap().addComponent(this.avD, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.tW, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout7.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cGD, -1, -1, Short.MAX_VALUE).addComponent(this.cGC, -2, -1, -2))));
        this.cGz.setBorder(new SoftBevelBorder(0));
        this.cGz.setFloatable(false);
        this.cGz.setRollover(true);
        this.cFS.add(this.cFX);
        this.cFX.setSelected(true);
        this.cFX.setText("Add(A)");
        this.cGz.add(this.cFX);
        this.cFS.add(this.cFY);
        this.cFY.setText("Flatten(F)");
        this.cGz.add(this.cFY);
        this.cFS.add(this.cGb);
        this.cGb.setText("Smooth(S)");
        this.cGz.add(this.cGb);
        this.cFS.add(this.cFZ);
        this.cFZ.setText("Move(M)");
        this.cGz.add(this.cFZ);
        this.cFS.add(this.cGa);
        this.cGa.setText("Set(D)");
        this.cGz.add(this.cGa);
        this.cFR.setText("Fit To Road");
        this.cFT.setText("Recreate Physics");
        GroupLayout groupLayout8 = new GroupLayout(this.cGp);
        this.cGp.setLayout(groupLayout8);
        groupLayout8.setHorizontalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.cFR, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE).addComponent(this.cFT, GroupLayout.Alignment.LEADING, -1, 126, Short.MAX_VALUE)).addContainerGap(223, Short.MAX_VALUE)));
        groupLayout8.setVerticalGroup(groupLayout8.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout8.createSequentialGroup().addComponent(this.cFR).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cFT).addContainerGap(213, Short.MAX_VALUE)));
        this.cGv.addTab("Geometry", this.cGp);
        this.cGm.setModel(new jmw(this));
        this.tZ.setViewportView(this.cGm);
        this.cFP.setText("Change Material");
        GroupLayout groupLayout9 = new GroupLayout(this.cGq);
        this.cGq.setLayout(groupLayout9);
        groupLayout9.setHorizontalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addComponent(this.tZ, -2, 154, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cFP).addContainerGap(68, Short.MAX_VALUE)));
        groupLayout9.setVerticalGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout9.createSequentialGroup().addContainerGap().addGroup(groupLayout9.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cFP).addComponent(this.tZ, -1, 243, Short.MAX_VALUE)).addContainerGap()));
        this.cGv.addTab("Materials", this.cGq);
        this.cGn.setModel(new jmy(this));
        this.ua.setViewportView(this.cGn);
        this.ajK.setText("Volume:");
        this.cGw.setText("jTextField1");
        this.cFO.setText("Calc");
        this.cGA.setText("Dissip:");
        this.cFQ.setText("Clear");
        this.cGe.setText("Paint Override");
        this.cGl.setModel(new jmx(this));
        this.cGG.setViewportView(this.cGl);
        this.cGB.setText("Used Audio Channels:");
        this.cFU.setText("Refresh");
        this.cGk.setText("SelectedAudio");
        this.cGy.setEditable(false);
        this.cGy.setText("Audio Description");
        this.cGH.setViewportView(this.cGy);
        this.cFV.setText("Reload");
        GroupLayout groupLayout10 = new GroupLayout(this.cGo);
        this.cGo.setLayout(groupLayout10);
        groupLayout10.setHorizontalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addContainerGap().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cGH, -1, 112, Short.MAX_VALUE).addComponent(this.cGk, GroupLayout.Alignment.LEADING).addComponent(this.cGG, GroupLayout.Alignment.LEADING, -2, 112, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.ua, -1, 213, Short.MAX_VALUE).addGroup(groupLayout10.createSequentialGroup().addComponent(this.ajK).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGu, -1, 171, Short.MAX_VALUE)).addGroup(groupLayout10.createSequentialGroup().addComponent(this.cGB, -2, 107, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cFU, -1, 102, Short.MAX_VALUE)).addGroup(GroupLayout.Alignment.TRAILING, groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addComponent(this.cGA, -1, 32, Short.MAX_VALUE).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGw, -2, 45, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cFO).addGap(2, 2, 2)).addGroup(groupLayout10.createSequentialGroup().addComponent(this.cGe, -2, 101, -2).addGap(41, 41, 41))).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING).addComponent(this.cFQ, -1, 71, Short.MAX_VALUE).addComponent(this.cFV, -1, 71, Short.MAX_VALUE)))).addContainerGap()));
        groupLayout10.setVerticalGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING, false).addComponent(this.cGu, 0, 0, Short.MAX_VALUE).addComponent(this.ajK, -1, -1, Short.MAX_VALUE).addComponent(this.cGk, -1, -1, Short.MAX_VALUE)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED, -1, Short.MAX_VALUE).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addGroup(groupLayout10.createSequentialGroup().addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGe, 0, 0, Short.MAX_VALUE).addComponent(this.cFV, -2, 19, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cFQ, -2, 19, -2).addComponent(this.cFO, -2, 19, -2).addComponent(this.cGw, -2, 18, -2).addComponent(this.cGA)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.BASELINE).addComponent(this.cGB).addComponent(this.cFU, -2, 19, -2))).addComponent(this.cGH, -2, 67, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addGroup(groupLayout10.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cGG, -1, 158, Short.MAX_VALUE).addComponent(this.ua, -1, 158, Short.MAX_VALUE)).addContainerGap()));
        this.cGv.addTab("Audio", this.cGo);
        this.cFW.setText("Save");
        GroupLayout groupLayout11 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout(groupLayout11);
        groupLayout11.setHorizontalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addGap(12, 12, 12).addComponent(this.cGz, -2, 255, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cFW)).addGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.TRAILING, false).addComponent(this.cGv, GroupLayout.Alignment.LEADING, 0, 354, Short.MAX_VALUE).addComponent(this.cGr, GroupLayout.Alignment.LEADING, -1, -1, Short.MAX_VALUE)));
        groupLayout11.setVerticalGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addGroup(groupLayout11.createSequentialGroup().addContainerGap().addGroup(groupLayout11.createParallelGroup(GroupLayout.Alignment.LEADING).addComponent(this.cFW).addComponent(this.cGz, -2, 25, -2)).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGr, -2, -1, -2).addPreferredGap(LayoutStyle.ComponentPlacement.RELATED).addComponent(this.cGv, -2, 293, -2)));
        this.pack();
    }

    public static bnn Tr() {
        return cGP;
    }

    public void b(frh frh2) {
        this.fx = frh2;
    }

    public void it() {
        this.Tz();
        this.cGL = kvs.cgy();
        for (guf guf2 : bmy.SP().values()) {
            this.cGL.add(guf2);
        }
        Collections.sort(this.cGL);
        this.cFP.addActionListener(new jms(this));
        this.cGl.setModel(new jmr(this));
        this.cGn.setModel(new jmu(this));
        this.cGl.addListSelectionListener(new jmt(this));
        this.cGm.setModel(new jmq(this));
        this.cGm.addListSelectionListener(new jmo(this));
        this.cGn.addListSelectionListener(new ghi(this));
        this.iH(1);
        this.cGu.addChangeListener(new ghg(this));
        ghf ghf2 = new ghf(this);
        this.cGc.addActionListener(ghf2);
        this.cGf.addActionListener(ghf2);
        this.cGg.addActionListener(ghf2);
        this.cGh.addActionListener(ghf2);
        this.cFX.addActionListener(ghf2);
        this.cFY.addActionListener(ghf2);
        this.cFZ.addActionListener(ghf2);
        this.cGa.addActionListener(ghf2);
        this.cGb.addActionListener(ghf2);
        this.cGs.setMinimum(1);
        this.cGs.setMaximum(50000);
        this.cGs.setValue(5000);
        this.cGs.addChangeListener(new ghe(this));
        this.cGt.setMinimum(1);
        this.cGt.setMaximum(50);
        this.cGt.setValue(10);
        this.cGt.addChangeListener(new ghd(this));
        this.cGi.addActionListener(new ghp(this));
        this.cGi.setSelectedIndex(1);
        ((jpk)this.cGj).dI(1);
        this.addInternalFrameListener(new ghq(this));
        this.cGv.addChangeListener(new ghn(this));
        this.cFT.addActionListener(new gho(this));
        this.cFR.addActionListener(new ghl(this));
        this.Ty();
        this.cGu.setMinimum(0);
        this.cGu.setMaximum(255);
        this.cGu.setValue(255);
        this.cFW.addActionListener(new gim(this));
        this.cFN.addActionListener(new gil(this));
        this.cGd.addActionListener(new gig(this));
        this.cFO.addActionListener(new gie(this));
        this.cFQ.addActionListener(new gii(this));
        this.cGw.setText("4.0");
        this.cGe.addActionListener(new gih(this));
        this.cFU.addActionListener(new gio(this));
        this.cFV.addActionListener(new gip(this));
    }

    private void Ts() {
        bmy.SO();
    }

    private void dn(boolean bl2) {
        nb nb2 = (nb)this.fx.uk(4112);
        nb2.aY(this.cGO);
        float f2 = Float.valueOf(this.cGw.getText()).floatValue();
        if (f2 <= 0.0f) {
            return;
        }
        nb2.E(f2);
        nb2.M(bl2);
        this.fx.a(nb2, null, null);
    }

    private void Tt() {
        boolean bl2 = this.cGd.isSelected();
        for (Map.Entry entry : this.fx.yw().entrySet()) {
            guv guv2 = (guv)entry.getValue();
            for (kof kof2 : guv2.bky()) {
                izh izh2;
                String string;
                if (!(kof2 instanceof izh) || !(string = (izh2 = (izh)kof2).getObjectDescriptionFilename().toLowerCase()).contains("waterplain") && !string.contains("surf") && !string.contains("river") && !string.contains("lake") && !string.contains("waterfall")) continue;
                izh2.setVisible(!bl2);
            }
        }
    }

    private void Tu() {
        iai iai2 = (iai)this.fx.uk(4101);
        this.fx.a(iai2, null, null);
        String string = hip.igT + "worldbuilder/" + "vegetation/vegetation.xml";
        String string2 = hip.igT + "veg/";
        for (int i2 = 0; i2 < this.cGJ.length; ++i2) {
            imy imy2 = (imy)this.fx.uk(4108);
            imy2.c(this.cGJ[i2]);
            imy2.nU(string2);
            imy2.nV(string);
            imy2.nM("");
            this.fx.a(imy2, null, null);
        }
        try {
            Thread.sleep(2000L);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void Tv() {
        String[] stringArray;
        String string = hip.igT + "xml/terrain/";
        File file = new File(string);
        for (String string2 : stringArray = file.list()) {
            if (!string2.endsWith("_edit.xml")) continue;
            Document document = null;
            try {
                document = jqv.pK("xml/terrain/" + string2);
            }
            catch (Exception exception) {
                dkh.c(5, this.getClass().getName(), "scriptChangeEditXmlFiles() :failed to parse " + string2);
                continue;
            }
            Node node = jqv.c("SFObject", document);
            Node node2 = jqv.f("CollisionInformation", node);
            Node node3 = jqv.f("CollisionModelInformation", node2);
            Node node4 = jqv.f("StaticScheme", node3);
            Node node5 = jqv.f("Type", node4);
            Node node6 = node5.getAttributes().getNamedItem("Value");
            node6.setNodeValue("SFDUMMYCOLLISIONSCHEME");
            Node node7 = jqv.f("FileName", node4);
            node6 = node7.getAttributes().getNamedItem("Value");
            node6.setNodeValue("dummy.sfc");
            String string3 = hip.igT + "mesh/";
            gbw.p(document, hip.igT + "xml/terrain/" + string2);
            String string4 = hip.igT + "worldbuilder/" + "vegetation/vegetation.xml";
            String string5 = hip.igT + "veg/";
            imy imy2 = (imy)this.fx.uk(4108);
            String string6 = string2.replace(".xml", ".sftm");
            String string7 = string2.replace(".xml", ".sfv");
            imy2.nM(string3 + string6);
            File file2 = new File(string3 + string6);
            if (!file2.exists()) continue;
            imy2.nV(string4);
            imy2.nU(string5 + string7);
            imy2.c(this.cGJ[0]);
            gir gir2 = new gir(this);
            this.fx.a(imy2, gir2, string + string2);
        }
    }

    private void Tw() {
        String string = hip.igT + "xml-files/objectspace/built_tiles/";
        File file = new File(string);
        String[] stringArray = file.list();
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            String string2 = stringArray[i2];
            if (string2.contains(".")) continue;
            File file2 = new File(string + string2);
            jtz jtz2 = new jtz(string + string2 + "/" + string2 + ".xml");
            Document document = null;
            try {
                document = jqv.al(jtz2);
            }
            catch (Exception exception) {
                dkh.c(5, this.getClass().getName(), "scriptChangeObjectSpaces() :file" + jtz2.getAbsolutePath() + " could not be parsed!!");
                continue;
            }
            Node node = jqv.c("SFObjectSpace", document);
            List list = jqv.h("SFWorldMeshObject", node);
            int n2 = 0;
            for (Node node2 : list) {
                Node node3 = jqv.f("DescriptionFilename", node2);
                Node node4 = jqv.f("SFString", node3);
                Node node5 = node4.getAttributes().getNamedItem("Value");
                String string3 = node5.getNodeValue();
                if (!string3.equals("terrain/terrain_" + string2 + ".xml")) continue;
                string3 = string3.replace(".xml", "_edit.xml");
                node5.setNodeValue(string3);
                ++n2;
                Node node6 = jqv.f("ResourceType", node2);
                Node node7 = jqv.f("SFInteger", node6);
                Node node8 = node7.getAttributes().getNamedItem("Value");
                node8.setNodeValue("24");
            }
            if (n2 > 0) {
                gbw.b(document, jtz2);
                continue;
            }
            dkh.c(5, this.getClass().getName(), "scriptChangeObjectSpaces() :" + string2 + " no occurences were replaced!");
        }
    }

    private void Tx() {
        JFileChooser jFileChooser = new JFileChooser();
        jFileChooser.setFileFilter(new ixr("sftm", "SFTM files "));
        jFileChooser.setMultiSelectionEnabled(true);
        jFileChooser.setCurrentDirectory(new File("./darkfall/data/dev/dfdata/mesh"));
        if (jFileChooser.showOpenDialog(this) == 0) {
            File[] fileArray;
            for (File file : fileArray = jFileChooser.getSelectedFiles()) {
                ise ise2 = (ise)this.fx.uk(4109);
                ise2.ok("./terrainbmps/");
                ise2.oj(file.getAbsolutePath());
                ise2.ol("");
                this.fx.a(ise2, null, null);
            }
        }
    }

    private void Ty() {
        if (this.cGJ == null || this.cGJ.length == 0 || this.cGJ[0] == null) {
            dkh.c(5, this.getClass().getName(), "setBrushPropertiesInEngine() : Engine guid is invalid or null. can not send set brush properties request");
            return;
        }
        izi izi2 = (izi)this.fx.uk(4097);
        izi2.Radius = this.getRadius();
        izi2.UR = (float)this.cGt.getValue() / 10.0f;
        izi2.jqi = this.cGJ;
        izi2.jqj = this.TA();
        Float f2 = Float.valueOf(this.cGx.getText());
        izi2.bqB = f2 == null ? 0.0f : f2.floatValue();
        izi2.jqk = this.cGc.isSelected();
        izi2.avk = this.cGi.getSelectedIndex();
        izi2.jql = this.cGg.isSelected();
        izi2.jqm = this.cGf.isSelected();
        izi2.sd = this.cGh.isSelected();
        izi2.jqn = this.cGm.getSelectedIndex();
        int n2 = this.cGv.getSelectedIndex();
        if (n2 == 0) {
            izi2.jqo = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_GEOMETRY.ordinal();
        } else if (n2 == 1) {
            izi2.jqo = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_MATERIALS.ordinal();
        } else if (n2 == 2) {
            izi2.jqo = SFTerrainEditorSetBrushRequest$SFTerrainEditorMode.MODE_AUDIO.ordinal();
        }
        if (izi2.jqn < 0 || izi2.jqn > 7) {
            izi2.jqn = 0;
        }
        izi2.eae = this.cGu.getValue();
        if (this.cGe.isSelected()) {
            izi2.cGO = this.cGO + 2000;
            if (izi2.eae == 0) {
                izi2.eae = 1;
            }
        } else {
            izi2.cGO = this.cGO + 1000;
        }
        this.fx.a(izi2, null, null);
    }

    private void Tz() {
        String string = "xml/terrain/TerrainMaterials.xml";
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "parseGlobalMaterials() : error parsing global materials" + exception);
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFMaterial");
        if (nodeList.getLength() == 0) {
            dkh.c(5, this.getClass().getName(), "parseGlobalMaterials() : no SFMaterial node found ");
            return;
        }
        for (int i2 = 0; i2 < nodeList.getLength(); ++i2) {
            Node node;
            Node node2 = nodeList.item(i2);
            Node node3 = node2.getAttributes().getNamedItem("ID");
            Integer n2 = 0;
            if (node3 != null && node3.getNodeValue() != null) {
                n2 = Integer.parseInt(node3.getNodeValue());
            }
            if ((node = jqv.j("Far", node2)) == null) continue;
            Node node4 = node.getAttributes().getNamedItem("Texture");
            if (node4 == null) {
                return;
            }
            String string2 = node4.getNodeValue();
            this.cGI.put(n2, new las(this, string2));
        }
        document.getChildNodes();
    }

    public float getRadius() {
        return (float)this.cGs.getValue() / 100.0f;
    }

    public void setRadius(float f2) {
        this.cGs.setValue((int)(f2 * 100.0f));
    }

    public float oL() {
        return (float)this.cGt.getValue() / 100.0f;
    }

    public void an(float f2) {
        this.cGt.setValue((int)(f2 * 100.0f));
    }

    public void iE(int n2) {
        this.cGu.setValue(n2);
    }

    public void bT(float f2) {
        this.cGx.setText(String.valueOf(f2));
        this.Ty();
    }

    public void iF(int n2) {
        if (n2 == -1) {
            return;
        }
        this.cGm.setSelectedIndex(n2);
        this.Ty();
    }

    public void iG(int n2) {
        if (n2 == 0) {
            this.cFX.setSelected(true);
        } else if (n2 == 1 && this.cFY.isEnabled()) {
            this.cFY.setSelected(true);
        } else if (n2 == 2) {
            this.cGb.setSelected(true);
        } else if (n2 == 3 && this.cFZ.isEnabled()) {
            this.cFZ.setSelected(true);
        } else if (n2 == 4) {
            this.cGa.setSelected(true);
        }
        this.Ty();
    }

    private int TA() {
        if (this.cFX.isSelected()) {
            return 0;
        }
        if (this.cFY.isSelected()) {
            return 1;
        }
        if (this.cGb.isSelected()) {
            return 2;
        }
        if (this.cFZ.isSelected()) {
            return 3;
        }
        if (this.cGa.isSelected()) {
            return 4;
        }
        return 0;
    }

    public void TB() {
        this.cGh.setSelected(!this.cGh.isSelected());
        this.Ty();
    }

    public void h(kof kof2) {
        Object object2;
        if (!(kof2 instanceof izh)) {
            dkh.c(5, this.getClass().getName(), "setEditedMesh() : object not a worldmesh object");
        }
        this.cGN.clear();
        izh izh2 = (izh)kof2;
        ArrayList arrayList = kvs.cgy();
        arrayList.add(izh2.Jr());
        this.cGN.add(izh2.getObjectDescriptionFilename());
        for (Object object2 : this.fx.yw().values()) {
            for (kof kof3 : ((guv)object2).bky()) {
                String string = kof3.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water") || SFGUID.equal(izh2.getGUID(), kof3.getGUID())) continue;
                this.cGN.add(string);
                arrayList.add(kof3.getGUID());
            }
        }
        this.cGJ = new SFGUID[arrayList.size()];
        arrayList.toArray(this.cGJ);
        this.setTitle("Terrain Mesh Editor...Currently editing:" + izh2.getObjectDescriptionFilename());
        this.Ty();
        vj vj2 = (vj)this.fx.uk(4103);
        object2 = new giu(this);
        this.fx.a(vj2, (jlq)object2, null);
        this.TJ();
        this.cGl.setSelectedIndex(0);
        this.cGM = null;
        ioa ioa2 = (ioa)this.fx.uk(3586);
        ioa2.c(this.cGJ[0]);
        ioa2.cU(2);
        ioa2.ey(true);
        this.fx.a(ioa2, new gjc(this), null);
    }

    private void TC() {
        Object object;
        frh frh2 = this.fx;
        JDialog jDialog = new JDialog((Frame)frh2, true);
        jDialog.setTitle("Global Materials");
        jDialog.setSize(new Dimension(300, 700));
        JPanel jPanel = new JPanel(new BorderLayout());
        Vector<String> vector = new Vector<String>();
        for (int i2 = 0; i2 < this.cGI.size(); ++i2) {
            object = (las)this.cGI.get(i2);
            if (object != null) {
                vector.add(((las)object).DisplayName);
                continue;
            }
            vector.add("error not found");
        }
        JList jList = new JList(vector);
        object = new JScrollPane(jList);
        JPanel jPanel2 = new JPanel(new FlowLayout(1));
        JButton jButton = new JButton("Ok");
        jButton.addActionListener(new gjb(this, jList, jDialog));
        JButton jButton2 = new JButton("Cancel");
        jButton2.addActionListener(new giy(this, jDialog));
        jPanel2.add(jButton);
        jPanel2.add(jButton2);
        jPanel.add((Component)object, "Center");
        jPanel.add((Component)jPanel2, "South");
        jDialog.add(jPanel);
        this.cGQ = -1;
        jDialog.setVisible(true);
    }

    public void close() {
        cGP = null;
        this.dispose();
    }

    public boolean TD() {
        Vector<String> vector = new Vector<String>();
        Vector<kof> vector2 = new Vector<kof>();
        for (guv guv2 : this.fx.yw().values()) {
            for (kof kof2 : guv2.bky()) {
                String string = kof2.getObjectDescriptionFilename();
                if (!string.contains("terrain/ter") || string.contains("surf") || string.contains("water")) continue;
                vector.add(string);
                vector2.add(kof2);
            }
        }
        if (vector.size() == 0) {
            return false;
        }
        if (vector.size() == 1) {
            this.h((kof)vector2.get(0));
            return true;
        }
        String string = (String)JOptionPane.showInternalInputDialog(this, "Please pick mesh whose palette will be editable.", "Pick pallette mesh", 1, null, vector.toArray(), vector.get(0));
        if (string != null) {
            int n2;
            for (n2 = 0; n2 < vector.size() && !((String)vector.get(n2)).equals(string); ++n2) {
            }
            this.h((kof)vector2.get(n2));
            return true;
        }
        return false;
    }

    private void TE() {
    }

    private void TF() {
    }

    private void TG() {
        for (String string : this.cGN) {
            jbn jbn2 = (jbn)this.fx.eh(22);
            jbn2.juk = jbn2.juj = hip.igT + "xml/" + string;
            jbn2.jui = 1;
            jbn2.jun = false;
            jbn2.jul = true;
            if (ewo.fFX == null) {
                ewo.aJR();
            }
            jbn2.jum = ewo.fFX;
            jbn2.Scale = 1.0f;
            this.fx.d(jbn2);
        }
    }

    private void TH() {
        if (this.cGJ == null || this.cGJ.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.cGJ.length; ++i2) {
            dgo dgo2 = (dgo)this.fx.uk(4107);
            int[] nArray = new int[]{this.cGO + 1000, this.cGO, this.cGO + 2000};
            dgo2.r(nArray);
            dgo2.c(this.cGJ[i2]);
            this.fx.a(dgo2, null, null);
        }
    }

    private void TI() {
        if (iav.iIh == null) {
            return;
        }
        if (!iav.iIh.isVisible()) {
            return;
        }
        kzr kzr2 = iav.iIh.bAF();
        lhr lhr2 = (lhr)this.fx.uk(4105);
        lhr2.ljA = kzr2.cjf();
        lhr2.ljB = true;
        gji gji2 = new gji(this);
        this.fx.a(lhr2, gji2, null);
    }

    public void TJ() {
        this.cGR = this.cGJ.length;
        this.cGK.clear();
        for (int i2 = 0; i2 < this.cGJ.length; ++i2) {
            lge lge2 = (lge)this.fx.uk(4106);
            lge2.c(this.cGJ[i2]);
            lge2.KE(2);
            this.fx.a(lge2, new gjh(this), null);
        }
    }

    private void do(boolean bl2) {
        if (this.cGM == null || this.cGJ == null || this.cGJ.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < this.cGJ.length; ++i2) {
            iqj iqj2 = (iqj)this.fx.uk(3585);
            iqj2.dJ(1);
            iqj2.c(this.cGJ[i2]);
            iqj2.ey(false);
            int n2 = this.cGv.getSelectedIndex();
            if (!bl2) {
                iqj2.setShaderName(this.cGM);
            } else {
                iqj2.setShaderName("shaderchannelpainting.xml");
            }
            this.fx.a(iqj2, null, null);
        }
    }

    public void iH(int n2) {
        this.cGO = n2;
        guf guf2 = (guf)bmy.SP().get(this.cGO);
        this.cGw.setText(String.valueOf(guf2.hGi));
        this.cGk.setText(guf2.DisplayName);
        this.cGy.setText(guf2.cIj);
        this.Ty();
        this.TH();
    }

    static /* synthetic */ JList a(bnn bnn2) {
        return bnn2.cGm;
    }

    static /* synthetic */ void b(bnn bnn2) {
        bnn2.TC();
    }

    static /* synthetic */ int[] c(bnn bnn2) {
        return bnn2.aHq;
    }

    static /* synthetic */ int[] a(bnn bnn2, int[] nArray) {
        bnn2.aHq = nArray;
        return nArray;
    }

    static /* synthetic */ frh d(bnn bnn2) {
        return bnn2.fx;
    }

    static /* synthetic */ List e(bnn bnn2) {
        return bnn2.cGL;
    }

    static /* synthetic */ Set f(bnn bnn2) {
        return bnn2.cGK;
    }

    static /* synthetic */ JList g(bnn bnn2) {
        return bnn2.cGl;
    }

    static /* synthetic */ Map h(bnn bnn2) {
        return bnn2.cGI;
    }

    static /* synthetic */ void i(bnn bnn2) {
        bnn2.Ty();
    }

    static /* synthetic */ JList j(bnn bnn2) {
        return bnn2.cGn;
    }

    static /* synthetic */ JButton k(bnn bnn2) {
        return bnn2.cGj;
    }

    static /* synthetic */ JComboBox l(bnn bnn2) {
        return bnn2.cGi;
    }

    static /* synthetic */ void a(bnn bnn2, boolean bl2) {
        bnn2.do(bl2);
    }

    static /* synthetic */ bnn m(bnn bnn2) {
        cGP = bnn2;
        return cGP;
    }

    static /* synthetic */ JSlider n(bnn bnn2) {
        return bnn2.cGs;
    }

    static /* synthetic */ JCheckBox o(bnn bnn2) {
        return bnn2.cGh;
    }

    static /* synthetic */ JTabbedPane p(bnn bnn2) {
        return bnn2.cGv;
    }

    static /* synthetic */ JToggleButton q(bnn bnn2) {
        return bnn2.cFX;
    }

    static /* synthetic */ JToggleButton r(bnn bnn2) {
        return bnn2.cFY;
    }

    static /* synthetic */ JToggleButton s(bnn bnn2) {
        return bnn2.cFZ;
    }

    static /* synthetic */ JToggleButton t(bnn bnn2) {
        return bnn2.cGa;
    }

    static /* synthetic */ void u(bnn bnn2) {
        bnn2.TH();
    }

    static /* synthetic */ SFGUID[] v(bnn bnn2) {
        return bnn2.cGJ;
    }

    static /* synthetic */ void w(bnn bnn2) {
        bnn2.TI();
    }

    static /* synthetic */ void x(bnn bnn2) {
        bnn2.Tu();
    }

    static /* synthetic */ void y(bnn bnn2) {
        bnn2.Tx();
    }

    static /* synthetic */ void z(bnn bnn2) {
        bnn2.Tt();
    }

    static /* synthetic */ void b(bnn bnn2, boolean bl2) {
        bnn2.dn(bl2);
    }

    static /* synthetic */ void A(bnn bnn2) {
        bnn2.Ts();
    }

    static /* synthetic */ String a(bnn bnn2, String string) {
        bnn2.cGM = string;
        return bnn2.cGM;
    }
}

