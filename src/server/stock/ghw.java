// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.UIManager;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;

public class ghw
extends JInternalFrame
implements ActionListener {
    public static String[] hoJ = new String[]{"alfar_f_effects.xml", "alfar_m_effects.xml", "dwarf_f_effects.xml", "dwarf_m_effects.xml", "hum_f_effects.xml", "hum_m_effects.xml", "mahirim_f_effects.xml", "mahirim_m_effects.xml", "mirdain_f_effects.xml", "mirdain_m_effects.xml", "ork_f_effects.xml", "ork_m_effects.xml"};
    public static String[] ctm = new String[]{"alfar_f.xml", "alfar_m.xml", "dwarf_f.xml", "dwarf_m.xml", "hum_f.xml", "hum_m.xml", "mahirim_f.xml", "mahirim_m.xml", "mirdain_f.xml", "mirdain_m.xml", "ork_f.xml", "ork_m.xml"};
    private JComboBox hoK;
    private JList hoL;
    private JList hoM;
    private JComboBox hoN;
    private JCheckBox hoO;
    private JTextField hoP;
    private JCheckBox hoQ;
    private JCheckBox hoR;
    private JButton eBh;
    private JCheckBox hoS;
    private JList hoT;
    private lke hoU;
    private JComboBox hoV;
    private JCheckBox hoW;
    private lke hoX;
    private JLabel dv;
    private JLabel Nx;
    private JLabel ajJ;
    private JLabel ajK;
    private JPanel tV;
    private JPanel tW;
    private JPanel tX;
    private JPanel avC;
    private JPanel avD;
    private JPanel cGC;
    private JPanel cGD;
    private JScrollPane tZ;
    private JScrollPane ua;
    private JScrollPane cGG;
    private frh fx;
    private hb hoY = null;
    private jfk hoZ = null;
    private igg cBI;
    private eiv hpa;
    private jsq hpb;
    private aqh hpc;

    public ghw() {
        this.hf();
        this.it();
    }

    public ghw(frh frh2, hb hb2, igg igg2) {
        this.fx = frh2;
        this.hoY = hb2;
        this.cBI = igg2;
        this.hoZ = new jfk(this);
        this.hpa = new eiv(this);
        this.hpb = new jsq(this);
        this.hpc = new aqh(this);
        this.hf();
        this.it();
    }

    private void hf() {
        this.tV = new JPanel();
        this.dv = new JLabel();
        this.hoV = new JComboBox();
        this.Nx = new JLabel();
        this.hoK = new JComboBox();
        this.hoO = new JCheckBox();
        this.tW = new JPanel();
        this.hoQ = new JCheckBox();
        this.hoR = new JCheckBox();
        this.hoS = new JCheckBox();
        this.ajJ = new JLabel();
        this.hoN = new JComboBox();
        this.hoU = new lke();
        this.tX = new JPanel();
        this.hoW = new JCheckBox();
        this.hoX = new lke();
        this.avC = new JPanel();
        this.eBh = new JButton();
        this.ajK = new JLabel();
        this.hoP = new JTextField();
        this.avD = new JPanel();
        this.tZ = new JScrollPane();
        this.hoM = new JList();
        this.cGC = new JPanel();
        this.ua = new JScrollPane();
        this.hoT = new JList();
        this.cGD = new JPanel();
        this.cGG = new JScrollPane();
        this.hoL = new JList();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Animation State");
        this.tV.setBorder(BorderFactory.createTitledBorder("State Mapping"));
        this.dv.setText("Java State:");
        this.hoV.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.Nx.setText("Animation Set:");
        this.hoK.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.hoO.setText("Fallback State");
        GroupLayout groupLayout = new GroupLayout((Container)this.tV);
        this.tV.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.hoO).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.dv).addPreferredGap(0).add((Component)this.hoV, -2, 195, -2).addPreferredGap(0, 136, Short.MAX_VALUE).add((Component)this.Nx).addPreferredGap(0).add((Component)this.hoK, -2, 213, -2))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.dv).add((Component)this.hoV, -2, -1, -2).add((Component)this.hoK, -2, -1, -2).add((Component)this.Nx)).addPreferredGap(1).add((Component)this.hoO).addContainerGap(-1, Short.MAX_VALUE)));
        this.tW.setBorder(BorderFactory.createTitledBorder("Playback"));
        this.hoQ.setSelected(true);
        this.hoQ.setText("Loop");
        this.hoQ.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hoQ.setMargin(new Insets(0, 0, 0, 0));
        this.hoR.setText("Partial Animation");
        this.hoR.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hoR.setMargin(new Insets(0, 0, 0, 0));
        this.hoS.setText("Remove Partial");
        this.hoS.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hoS.setMargin(new Insets(0, 0, 0, 0));
        this.ajJ.setText("Direction:");
        this.hoN.setModel(new DefaultComboBoxModel<String>(new String[]{"Forward", "Backward"}));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.tW);
        this.tW.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hoQ).addPreferredGap(0).add((Component)this.hoS).addPreferredGap(0).add((Component)this.hoR)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hoU, -2, -1, -2).addPreferredGap(0, 201, Short.MAX_VALUE).add((Component)this.ajJ).addPreferredGap(0).add((Component)this.hoN, -2, 139, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.hoU, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.hoQ).add((Component)this.hoS).add((Component)this.hoR))).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.ajJ).add((Component)this.hoN, -2, -1, -2))).addContainerGap()));
        this.tX.setBorder(BorderFactory.createTitledBorder("Stop @Position"));
        this.hoW.setText("Stop at Position");
        this.hoW.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.hoW.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.tX);
        this.tX.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.hoW).addPreferredGap(0).add((Component)this.hoX, -2, -1, -2).addContainerGap(301, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.hoX, -2, -1, -2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.hoW))).addContainerGap(-1, Short.MAX_VALUE)));
        this.eBh.setText("Play Animation");
        this.eBh.addActionListener(new ddo(this));
        this.ajK.setText("Length (seconds):");
        this.hoP.setEditable(false);
        GroupLayout groupLayout4 = new GroupLayout((Container)this.avC);
        this.avC.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.eBh).addPreferredGap(0).add((Component)this.ajK).addPreferredGap(0).add((Component)this.hoP, -2, 127, -2).addContainerGap(375, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.eBh).add((Component)this.ajK).add((Component)this.hoP, -2, -1, -2)).addContainerGap()));
        this.avD.setBorder(BorderFactory.createTitledBorder("Chained states"));
        this.hoM.setModel(new ddm(this));
        this.tZ.setViewportView(this.hoM);
        GroupLayout groupLayout5 = new GroupLayout((Container)this.avD);
        this.avD.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.tZ, -1, 196, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.tZ, -1, 115, Short.MAX_VALUE).addContainerGap()));
        this.cGC.setBorder(BorderFactory.createTitledBorder("Specialeffects"));
        this.hoT.setModel(new ddl(this));
        this.ua.setViewportView(this.hoT);
        GroupLayout groupLayout6 = new GroupLayout((Container)this.cGC);
        this.cGC.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.ua, -1, 198, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((Component)this.ua, -1, 115, Short.MAX_VALUE).addContainerGap()));
        this.cGD.setBorder(BorderFactory.createTitledBorder("Audio effects"));
        this.hoL.setModel(new ddk(this));
        this.cGG.setViewportView(this.hoL);
        GroupLayout groupLayout7 = new GroupLayout((Container)this.cGD);
        this.cGD.setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.cGG, -1, 195, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.cGG, -1, 115, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout8 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout8);
        groupLayout8.setHorizontalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout8.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout8.createParallelGroup(2).add(1, (Component)this.avC, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tW, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tV, -1, -1, Short.MAX_VALUE).add(1, (Component)this.tX, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.avD, -2, -1, -2).addPreferredGap(0).add((Component)this.cGC, -2, -1, -2).addPreferredGap(0).add((Component)this.cGD, -2, -1, -2))).addContainerGap()));
        groupLayout8.setVerticalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().addContainerGap().add((Component)this.tV, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.tW, -2, -1, -2).addPreferredGap(0).add((Component)this.tX, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout8.createParallelGroup(1, false).add((Component)this.cGD, -1, -1, Short.MAX_VALUE).add((Component)this.avD, -1, -1, Short.MAX_VALUE).add((Component)this.cGC, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.avC, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    private void bl(ActionEvent actionEvent) {
        this.beA();
    }

    private void it() {
        this.addInternalFrameListener(new ddi(this));
        this.bez();
        this.beG();
    }

    private void bez() {
        String[] stringArray = byg.Zp();
        Arrays.sort(stringArray, String.CASE_INSENSITIVE_ORDER);
        this.hoV.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.hoV.setSelectedItem(byg.ku(this.hoY.fk()));
        String[] stringArray2 = this.cBI.bEc().HX();
        Arrays.sort(stringArray2, String.CASE_INSENSITIVE_ORDER);
        this.hoK.setModel(new DefaultComboBoxModel<String>(stringArray2));
        this.hoK.setSelectedItem(this.hoY.getSetName());
        this.hoU.eQ(5.0f);
        this.hoU.rN("Speed");
        this.hoU.jZ(this.hoY.dP());
        this.hoU.a(new ddj(this));
        this.hoP.setText(Float.toString(this.hoY.fl()));
        this.hoQ.setSelected(this.hoY.isLooping());
        this.hoQ.addChangeListener(new ddf(this));
        this.hoO.setSelected(this.hoY.fv());
        this.hoO.addChangeListener(new ddh(this));
        this.hoN.setModel(new DefaultComboBoxModel<String>(fn.jp));
        this.hoN.setSelectedIndex(this.hoY.fp());
        this.hoR.setSelected(this.hoY.isPartial());
        this.hoR.addChangeListener(new dde(this));
        this.hoS.setSelected(this.hoY.fn());
        this.hoS.addChangeListener(new knu(this));
        this.hoW.setSelected(this.hoY.fs());
        this.hoW.addChangeListener(new knt(this));
        this.hoX.eQ(1.0f);
        this.hoX.rN("Stop Position:");
        this.hoX.jZ(this.hoY.fr());
        this.hoX.a(new knx(this));
        this.hoM.setVisibleRowCount(5);
        this.hoM.addMouseListener(this.hoZ);
        this.beB();
        this.hoT.setVisibleRowCount(5);
        this.hoT.addMouseListener(this.hoZ);
        this.beC();
        this.hoL.setVisibleRowCount(5);
        this.hoL.addMouseListener(this.hoZ);
        this.beD();
    }

    protected void wV() {
        String string;
        dkh.c(0, this.getClass().getSimpleName(), "applyChanges() : CLOSING..!");
        Object object = this.hoV.getSelectedItem();
        if (object != null) {
            int n2 = byg.eL((String)object);
            n2 = byg.kt(n2);
            this.hoY.ae(n2);
        }
        if ((string = (String)this.hoK.getSelectedItem()) != null) {
            this.hoY.setSetName(string);
        } else {
            dkh.c(0, this.getClass().getSimpleName(), "ApplyChanges() : SelIndex = -1!");
        }
        int n3 = this.hoN.getSelectedIndex();
        if (n3 != -1) {
            this.hoY.ag(n3);
        }
        if (this.hoY.getSetName() == null) {
            this.hoY.setSetName(this.cBI.bEc().HX()[0]);
        }
        this.beK();
    }

    private void beA() {
        Object object;
        if (this.hoY.getSetName() == null) {
            String string = byg.ku(this.hoY.fk());
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + string + "] has invalid setname [null]!");
            return;
        }
        List list = this.cBI.bEc().HW();
        boolean bl2 = false;
        for (bfq bfq2 : list) {
            if (!bfq2.Lv().equalsIgnoreCase(this.hoY.getSetName())) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            object = byg.ku(this.hoY.fk());
            JOptionPane.showInternalMessageDialog(this.fx.aVC(), "State [" + (String)object + "] refers to non-existing set [" + this.hoY.getSetName() + "] !");
            return;
        }
        object = (jgp)this.fx.g(7425);
        ((SFMessageBase)object).hD(this.cBI.getGUID());
        ((SFMessageBase)object).l(bvd.cUO);
        ((jgp)object).jzv = this.hoY.fk();
        this.fx.a((SFMessageBase)object);
    }

    private void beB() {
        if (this.hoY.fq() != null) {
            String[] stringArray = new String[this.hoY.fq().length];
            int[] nArray = this.hoY.fq();
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                stringArray[i2] = byg.ku(nArray[i2]);
            }
            this.hoM.setListData(stringArray);
        } else {
            this.hoM.setListData(new String[0]);
        }
        this.hoM.repaint();
    }

    private void beC() {
        if (this.hoY.ft() != null) {
            List list = this.hoY.ft();
            eyb[] eybArray = new eyb[list.size()];
            int n2 = 0;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                eyb eyb2;
                eybArray[n2] = eyb2 = (eyb)iterator.next();
                ++n2;
            }
            this.hoT.setListData(eybArray);
        } else {
            this.hoT.setListData(new String[0]);
        }
        this.hoT.repaint();
    }

    private void beD() {
        this.hoL.setListData(new String[0]);
        this.hoL.repaint();
    }

    private void wk(int n2) {
        int[] nArray = this.hoY.fq();
        int[] nArray2 = null;
        if (this.hoY.fq() != null) {
            nArray2 = new int[nArray.length + 1];
            System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
            nArray2[nArray.length] = n2;
        } else {
            nArray2 = new int[]{n2};
        }
        nArray = nArray2;
        this.hoY.c(nArray);
    }

    private void wl(int n2) {
        int[] nArray = this.hoY.fq();
        int[] nArray2 = null;
        if (nArray != null) {
            int n3;
            ArrayList arrayList = kvs.cgy();
            for (n3 = 0; n3 < nArray.length; ++n3) {
                arrayList.add(new Integer(nArray[n3]));
            }
            arrayList.remove(n2);
            nArray2 = new int[arrayList.size()];
            n3 = 0;
            for (Integer n4 : arrayList) {
                nArray2[n3] = n4;
                ++n3;
            }
        } else {
            return;
        }
        nArray = nArray2;
        this.hoY.c(nArray);
    }

    protected void beE() {
        eyb eyb2 = new eyb();
        eyb2.rV(lut.lxN);
        eyb2.setStartTime(0.0f);
        this.hoY.a(eyb2);
        ebg ebg2 = new ebg(this.fx, this.cBI, this.hoY);
        ebg2.c(eyb2);
        this.fx.aVC().add(ebg2);
        ebg2.setVisible(true);
        this.beC();
    }

    private void beF() {
        this.ku(this.cBI.dX().toLowerCase());
    }

    private void ku(String string) {
        File file;
        jal jal2 = new jal();
        String string2 = byg.ku(this.hoY.fk());
        hdq hdq2 = new hdq(null, true);
        hdq2.setLocationRelativeTo(this);
        hdq2.lA(string2);
        hdq2.setVisible(true);
        SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes = hdq2.boX();
        String string3 = hdq2.getEffectName();
        if (string3 == null || string3.equals("")) {
            return;
        }
        boolean bl2 = hdq2.isNew();
        boolean bl3 = hdq2.isLooping();
        jtz jtz2 = null;
        if (bl2) {
            if ((string3 = string3.toLowerCase()).endsWith(".xml")) {
                string3 = string3.substring(0, string3.indexOf(".xml"));
            }
            if (act.ahj == null) {
                act.ahj = hip.igT + "xml/" + "audio" + "/";
            }
            file = new jtz(act.ahj);
            UIManager.put("FileChooser.readOnly", Boolean.FALSE);
            krn krn2 = new krn((jtz)file);
            krn2.setDragEnabled(false);
            krn2.setFileSelectionMode(1);
            int n2 = krn2.showDialog(this, "Set Directory For SFFile");
            UIManager.put("FileChooser.readOnly", Boolean.TRUE);
            if (n2 != 0) {
                return;
            }
            jtz2 = krn2.lR();
            assert (jtz2 != null);
            switch (sFSpecialEffectConstants$AudioEffectTypes) {
                case SINGLE_AUDIO: {
                    boolean bl4 = this.a(jal2, string3 + ".xml", jtz2);
                    if (!bl4) {
                        return;
                    }
                    JOptionPane.showMessageDialog(this, "New Audio Effect File created: " + jtz2 + string3 + ".xml");
                    break;
                }
                case RANDOM_SINGLE_AUDIO: 
                case RANDOM_SINGLE_CHANCE_AUDIO: {
                    for (int i2 = 1; i2 <= 8; ++i2) {
                        String string4 = string3 + "_" + i2 + ".xml";
                        boolean bl5 = this.a(jal2, string4, jtz2);
                        if (bl5) continue;
                        return;
                    }
                    JOptionPane.showMessageDialog(this, "New Audio Effect File(s) created: " + jtz2 + string3 + "_1.xml to: " + jtz2 + string3 + "_8.xml");
                    break;
                }
                default: {
                    assert (false);
                    {
                        break;
                    }
                }
            }
        } else {
            file = new File(string3);
            if (!file.exists()) {
                dkh.c(0, this.getClass().getSimpleName(), "addAudioEffect() : File [" + string3 + "] does not exist!");
                return;
            }
            string3 = kqo.qM(string3);
            String string5 = kqo.qM(hip.igT + "xml/");
            if (!string3.toLowerCase().startsWith(string5.toLowerCase())) assert (false) : "Animation is not in correct path! Anim  = " + string3 + ", Correct Path = " + string5;
            string3 = string3.substring(string5.length());
        }
        try {
            this.a(string, sFSpecialEffectConstants$AudioEffectTypes, string3, bl2, bl3, jtz2);
        }
        catch (iyg iyg2) {
            dkh.c(5, this.getClass().getSimpleName(), "addAudioEffect() : Error adding audio special effect -->" + iyg2 + "\n");
            iyg2.printStackTrace();
            return;
        }
        try {
            jal2.bNL();
        }
        catch (iyg iyg3) {
            dkh.c(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + iyg3 + " \nCause:" + iyg3.getCause());
            iyg3.printStackTrace();
            return;
        }
        this.beG();
    }

    private void a(String string, SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes, String string2, boolean bl2, boolean bl3, jtz jtz2) {
        jal jal2 = new jal();
        String string3 = this.kw(string);
        int n2 = 1;
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        String string4 = decimalFormat.format(n2);
        String string5 = hip.igT + "xml/";
        String string6 = string2;
        if (bl2) {
            assert (jtz2 != null);
            switch (sFSpecialEffectConstants$AudioEffectTypes) {
                case SINGLE_AUDIO: {
                    string6 = jtz2.getAbsolutePath().substring(string5.length()) + "/" + string2;
                    break;
                }
                case RANDOM_SINGLE_AUDIO: 
                case RANDOM_SINGLE_CHANCE_AUDIO: {
                    string6 = jtz2.getAbsolutePath().substring(string5.length()) + "/" + string2 + "_1";
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
        }
        if (!string6.endsWith(".xml")) {
            string6 = string6 + ".xml";
        }
        int n3 = lut.sl(string3 + string4);
        while (n3 == -1) {
            string4 = decimalFormat.format(++n2);
            n3 = lut.sl(string3 + string4);
        }
        string3 = string3 + string4;
        string = kqo.qR(string);
        jal2.a(string6, string3, n3, bl3, sFSpecialEffectConstants$AudioEffectTypes, string, this.hoY.fl());
        dkh.c(0, this.getClass().getSimpleName(), "addAudioEffect() : SFName = " + string3);
        dkh.c(0, this.getClass().getSimpleName(), "addAudioEffect() : XMLFilename = " + string6);
    }

    private boolean a(jal jal2, String string, jtz jtz2) {
        int n2;
        String string2 = kqo.qM(hip.igT + "xml/" + "audio" + "/");
        string2 = this.kv(string2).toLowerCase();
        if (!jtz2.getAbsolutePath().toLowerCase().startsWith(string2)) {
            dkh.c(5, "SFAnimationStateEditDialog", "addAudioEffect() AudioEffects must be in  (" + string2 + ")");
            dkh.c(0, "SFAnimationStateEditDialog", "addAudioEffect() audioXMLDir = " + string2);
            dkh.c(0, "SFAnimationStateEditDialog", "addAudioEffect() SelectedDir = " + jtz2);
            JOptionPane.showMessageDialog(this, "Audio effect must be in dfdata/xml/audio");
            return false;
        }
        act.ahj = jtz2.getAbsolutePath();
        jtz jtz3 = new jtz(hip.igT + "worldbuilder/templates/" + "audioeffect_template.xml");
        jtz jtz4 = new jtz(jtz2.getAbsolutePath() + "/" + string);
        if (jtz4.exists() && (n2 = JOptionPane.showConfirmDialog(this, "Do you want to overwrite the file (" + jtz4.getName() + "?", "SFFile already exists!", 0)) != 0) {
            return false;
        }
        String string3 = act.ahj;
        String string4 = act.ahj;
        string4 = string4.substring(string2.length());
        string3 = string3.substring(string2.length());
        string3 = hip.igT + "audio" + "/" + string3;
        jtz jtz5 = new jtz(string3);
        if (!jtz5.exists()) {
            kqo.ap(jtz5);
        }
        String string5 = string.substring(0, string.indexOf(".xml")) + ".wav";
        jtz jtz6 = new jtz(hip.igT + "audio" + "/" + "nonono_human_male.wav");
        if (!jtz6.exists()) {
            dkh.c(5, "SFAnimationStateEditDialog", "addAudioEffect() Default Wav (" + jtz6 + ") does not exist!");
            return false;
        }
        kqo.c(new jtz(string3 + "/" + string5), jtz6);
        kqo.c(jtz4, jtz3);
        try {
            jal2.f(jtz4, string4 + "/" + string5);
        }
        catch (iyg iyg2) {
            iyg2.printStackTrace();
            return false;
        }
        return true;
    }

    private String kv(String string) {
        return string.replace("/", "\\");
    }

    private String kw(String string) {
        int n2 = string.lastIndexOf(".");
        string = string.substring(0, n2);
        String string2 = byg.ku(this.hoY.fk());
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void beG() {
        String string = this.cBI.dX().toLowerCase();
        String string2 = this.kw(string);
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        int n2 = 1;
        String string3 = decimalFormat.format(n2);
        Vector<String> vector = new Vector<String>();
        String string4 = string2 + string3;
        while (lut.sm(string4)) {
            vector.add(string4);
            string3 = decimalFormat.format(++n2);
            string4 = string2 + string3;
        }
        this.hoL.setListData(vector);
        this.hoL.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Add State")) {
            dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : Ja!");
            Object[] objectArray = byg.Zp();
            Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
            ahb ahb2 = new ahb("Choose", objectArray, 0);
            int n2 = JOptionPane.showConfirmDialog(this.fx.aVC(), ahb2, "Add Chained State", 2);
            if (n2 == 0 && ahb2.getSelectedItem() != null) {
                dkh.c(0, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + ahb2.getSelectedItem());
                this.wk(byg.eL((String)ahb2.getSelectedItem()));
                this.beB();
            } else {
                dkh.c(5, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + ahb2.getSelectedItem());
            }
        } else if (actionEvent.getActionCommand().equals("Remove State")) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : REMOVE");
            int n3 = this.hoM.getSelectedIndex();
            if (n3 != -1) {
                this.wl(n3);
                this.beB();
            }
        } else if (actionEvent.getActionCommand().equals("Add effect")) {
            this.beE();
        } else if (actionEvent.getActionCommand().equals("Remove effect")) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
            int n4 = this.hoT.getSelectedIndex();
            if (n4 != -1) {
                List list = this.hoY.ft();
                list.remove(n4);
                this.beC();
            } else {
                dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            }
        } else if (actionEvent.getActionCommand().equals("Refresh effect list")) {
            this.beC();
        } else if (actionEvent.getActionCommand().equals("Refresh State list")) {
            this.beB();
        } else if (actionEvent.getActionCommand().equals("Add audio effect")) {
            this.beF();
        } else if (actionEvent.getActionCommand().equals("Remove audio effect")) {
            this.beJ();
        } else if (actionEvent.getActionCommand().equals("Copy to All Playable Chars")) {
            this.beH();
        } else if (actionEvent.getActionCommand().equals("Copy Effect to All Playable Chars")) {
            this.beI();
        }
    }

    private void beH() {
        String string;
        dkh.c(0, this.getClass().getSimpleName(), "copyAudioEffectToAllCharacters() : Copy effect to all chars");
        String string2 = (String)this.hoL.getSelectedValue();
        if (string2 == null) {
            dkh.c(0, this.getClass().getSimpleName(), "copyAudioEffectToAllCharacters() : Nothing selected!");
            return;
        }
        jal jal2 = new jal();
        List<String> list = Arrays.asList(ctm);
        if (!list.contains(string = this.cBI.dX().toLowerCase())) {
            JOptionPane.showMessageDialog(this, "Not a character Animation File!");
            return;
        }
        for (String string3 : list) {
            String string4;
            jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/" + string3);
            if (!jtz2.exists()) {
                JOptionPane.showMessageDialog(this, "AnimationEffectFile [" + jtz2.getName() + "] does not exist!");
                continue;
            }
            int n2 = lut.Q(string2);
            assert (n2 > 0);
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n2);
            SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
            String string5 = this.kw(string3);
            int n3 = 1;
            DecimalFormat decimalFormat = new DecimalFormat("##");
            decimalFormat.setMinimumIntegerDigits(2);
            String string6 = decimalFormat.format(n3);
            int n4 = lut.sl(string5 + string6);
            if (n4 == -1) {
                string4 = string5 + string6;
                n4 = Math.abs(string4.hashCode());
            }
            string5 = string5 + string6;
            sFSpecialEffect2.setSpecialEffectType(n4);
            hsj.bvN().put(n4, sFSpecialEffect2);
            string4 = kqo.qR(string3);
            jal2.pc(string4);
        }
        try {
            new jal().bNL();
        }
        catch (iyg iyg2) {
            dkh.c(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + iyg2 + " \nCause:" + iyg2.getCause());
            iyg2.printStackTrace();
            return;
        }
        this.beG();
    }

    private void beI() {
        String string;
        dkh.c(0, this.getClass().getSimpleName(), "copySpecialEffectToAllCharacters() : Copy Effect to all chars");
        int n2 = this.hoT.getSelectedIndex();
        if (n2 == -1) {
            dkh.c(0, this.getClass().getSimpleName(), "copySpecialEffectToAllCharacters() : Nothing selected!");
            return;
        }
        List list = this.hoY.ft();
        eyb eyb2 = (eyb)list.get(n2);
        assert (eyb2 != null);
        List<String> list2 = Arrays.asList(hoJ);
        if (!list2.contains(string = (kqo.qR(this.cBI.dX()) + "_effects.xml").toLowerCase())) {
            JOptionPane.showMessageDialog(this, "Not a character Animation File!");
            return;
        }
        ebw ebw2 = new ebw();
        for (String string2 : list2) {
            jtz jtz2 = new jtz(hip.igT + "xml-files/object/animation/effects/" + string2);
            if (!jtz2.exists()) {
                JOptionPane.showMessageDialog(this, "AnimationEffectFile [" + jtz2.getName() + "] does not exist!");
                continue;
            }
            eyb eyb3 = new eyb(eyb2);
            String string3 = lut.N(eyb2.aKq());
            assert (string3 != null);
            String string4 = byg.ku(this.hoY.fk());
            ebw2.a(string4, eyb3, string2);
        }
    }

    private void beJ() {
        dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
        String string = (String)this.hoL.getSelectedValue();
        if (string == null) {
            dkh.c(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            return;
        }
        Map map2 = hsj.bvN();
        int n2 = lut.Q(string);
        lut.I(string, n2);
        map2.remove(string);
        jal jal2 = new jal();
        String string2 = kqo.qR(this.cBI.dX().toLowerCase());
        jal2.pc(string2);
        try {
            new jal().bNL();
        }
        catch (iyg iyg2) {
            dkh.c(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + iyg2 + " \nCause:" + iyg2.getCause());
            iyg2.printStackTrace();
            return;
        }
        this.beG();
    }

    public void beK() {
        double d2 = 0.0;
        String string = null;
        bbo bbo2 = this.cBI.bEc();
        bfq bfq2 = null;
        string = this.hoY.getSetName();
        bfq2 = bbo2.ds(string);
        if (bfq2 != null && d2 < bfq2.getDuration()) {
            d2 = bfq2.getDuration();
        }
        this.hoY.F((float)d2);
    }

    static /* synthetic */ void a(ghw ghw2, ActionEvent actionEvent) {
        ghw2.bl(actionEvent);
    }

    static /* synthetic */ lke a(ghw ghw2) {
        return ghw2.hoU;
    }

    static /* synthetic */ hb b(ghw ghw2) {
        return ghw2.hoY;
    }

    static /* synthetic */ JCheckBox c(ghw ghw2) {
        return ghw2.hoQ;
    }

    static /* synthetic */ JCheckBox d(ghw ghw2) {
        return ghw2.hoO;
    }

    static /* synthetic */ JCheckBox e(ghw ghw2) {
        return ghw2.hoR;
    }

    static /* synthetic */ JCheckBox f(ghw ghw2) {
        return ghw2.hoS;
    }

    static /* synthetic */ JCheckBox g(ghw ghw2) {
        return ghw2.hoW;
    }

    static /* synthetic */ lke h(ghw ghw2) {
        return ghw2.hoX;
    }

    static /* synthetic */ JList i(ghw ghw2) {
        return ghw2.hoM;
    }

    static /* synthetic */ eiv j(ghw ghw2) {
        return ghw2.hpa;
    }

    static /* synthetic */ JList k(ghw ghw2) {
        return ghw2.hoT;
    }

    static /* synthetic */ jsq l(ghw ghw2) {
        return ghw2.hpb;
    }

    static /* synthetic */ JList m(ghw ghw2) {
        return ghw2.hoL;
    }

    static /* synthetic */ aqh n(ghw ghw2) {
        return ghw2.hpc;
    }

    static /* synthetic */ frh o(ghw ghw2) {
        return ghw2.fx;
    }

    static /* synthetic */ igg p(ghw ghw2) {
        return ghw2.cBI;
    }
}

