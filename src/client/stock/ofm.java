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
import java.lang.invoke.CallSite;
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
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants$AudioEffectTypes;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ofm
extends JInternalFrame
implements ActionListener {
    public static String[] bwzy = new String[]{"alfar_f_effects.xml", "alfar_m_effects.xml", "dwarf_f_effects.xml", "dwarf_m_effects.xml", "hum_f_effects.xml", "hum_m_effects.xml", "mahirim_f_effects.xml", "mahirim_m_effects.xml", "mirdain_f_effects.xml", "mirdain_m_effects.xml", "ork_f_effects.xml", "ork_m_effects.xml"};
    public static String[] bwzz = new String[]{"alfar_f.xml", "alfar_m.xml", "dwarf_f.xml", "dwarf_m.xml", "hum_f.xml", "hum_m.xml", "mahirim_f.xml", "mahirim_m.xml", "mirdain_f.xml", "mirdain_m.xml", "ork_f.xml", "ork_m.xml"};
    private JComboBox bxaa;
    JList bxab;
    JList bxac;
    private JComboBox bxad;
    JCheckBox bxae;
    private JTextField bxaf;
    JCheckBox bwrd;
    JCheckBox bxag;
    private JButton bwxo;
    JCheckBox bxah;
    JList bxai;
    nzt bxaj;
    private JComboBox bxak;
    JCheckBox bxal;
    nzt bxam;
    private JLabel icj;
    private JLabel ick;
    private JLabel bwce;
    private JLabel hzx;
    private JPanel bwcf;
    private JPanel bwcg;
    private JPanel bwih;
    private JPanel ibi;
    private JPanel ibj;
    private JPanel ibk;
    private JPanel bxan;
    private JScrollPane hzy;
    private JScrollPane hzz;
    private JScrollPane bxao;
    nvt bwdk;
    nnh bxap = null;
    private oga bxaq = null;
    SFAnimatedMeshObjectClient bwsw;
    ogn bxar;
    oel bxas;
    ocm bxat;

    public ofm() {
        this.cpz();
        this.tes();
    }

    public ofm(nvt nvt2, nnh nnh2, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.bwdk = nvt2;
        this.bxap = nnh2;
        this.bwsw = sFAnimatedMeshObjectClient;
        this.bxaq = new oga(this);
        this.bxar = new ogn(this);
        this.bxas = new oel(this);
        this.bxat = new ocm(this);
        this.cpz();
        this.tes();
    }

    private void cpz() {
        this.bwcf = new JPanel();
        this.icj = new JLabel();
        this.bxak = new JComboBox();
        this.ick = new JLabel();
        this.bxaa = new JComboBox();
        this.bxae = new JCheckBox();
        this.bwcg = new JPanel();
        this.bwrd = new JCheckBox();
        this.bxag = new JCheckBox();
        this.bxah = new JCheckBox();
        this.bwce = new JLabel();
        this.bxad = new JComboBox();
        this.bxaj = new nzt();
        this.bwih = new JPanel();
        this.bxal = new JCheckBox();
        this.bxam = new nzt();
        this.ibi = new JPanel();
        this.bwxo = new JButton();
        this.hzx = new JLabel();
        this.bxaf = new JTextField();
        this.ibj = new JPanel();
        this.hzy = new JScrollPane();
        this.bxac = new JList();
        this.ibk = new JPanel();
        this.hzz = new JScrollPane();
        this.bxai = new JList();
        this.bxan = new JPanel();
        this.bxao = new JScrollPane();
        this.bxab = new JList();
        this.setClosable(true);
        this.setIconifiable(true);
        this.setMaximizable(true);
        this.setResizable(true);
        this.setTitle("Animation State");
        this.bwcf.setBorder(BorderFactory.createTitledBorder("State Mapping"));
        this.icj.setText("Java State:");
        this.bxak.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.ick.setText("Animation Set:");
        this.bxaa.setModel(new DefaultComboBoxModel<String>(new String[]{"Item 1", "Item 2", "Item 3", "Item 4"}));
        this.bxae.setText("Fallback State");
        GroupLayout groupLayout = new GroupLayout((Container)this.bwcf);
        this.bwcf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(1).add((Component)this.bxae).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.icj).addPreferredGap(0).add((Component)this.bxak, -2, 195, -2).addPreferredGap(0, 136, Short.MAX_VALUE).add((Component)this.ick).addPreferredGap(0).add((Component)this.bxaa, -2, 213, -2))).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((GroupLayout.Group)groupLayout.createParallelGroup(3).add((Component)this.icj).add((Component)this.bxak, -2, -1, -2).add((Component)this.bxaa, -2, -1, -2).add((Component)this.ick)).addPreferredGap(1).add((Component)this.bxae).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwcg.setBorder(BorderFactory.createTitledBorder("Playback"));
        this.bwrd.setSelected(true);
        this.bwrd.setText("Loop");
        this.bwrd.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwrd.setMargin(new Insets(0, 0, 0, 0));
        this.bxag.setText("Partial Animation");
        this.bxag.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxag.setMargin(new Insets(0, 0, 0, 0));
        this.bxah.setText("Remove Partial");
        this.bxah.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxah.setMargin(new Insets(0, 0, 0, 0));
        this.bwce.setText("Direction:");
        this.bxad.setModel(new DefaultComboBoxModel<String>(new String[]{"Forward", "Backward"}));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwcg);
        this.bwcg.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwrd).addPreferredGap(0).add((Component)this.bxah).addPreferredGap(0).add((Component)this.bxag)).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxaj, -2, -1, -2).addPreferredGap(0, 201, Short.MAX_VALUE).add((Component)this.bwce).addPreferredGap(0).add((Component)this.bxad, -2, 139, -2))).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bxaj, -2, -1, -2).addPreferredGap(0, -1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwrd).add((Component)this.bxah).add((Component)this.bxag))).add((GroupLayout.Group)groupLayout2.createParallelGroup(3).add((Component)this.bwce).add((Component)this.bxad, -2, -1, -2))).addContainerGap()));
        this.bwih.setBorder(BorderFactory.createTitledBorder("Stop @Position"));
        this.bxal.setText("Stop at Position");
        this.bxal.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bxal.setMargin(new Insets(0, 0, 0, 0));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwih);
        this.bwih.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bxal).addPreferredGap(0).add((Component)this.bxam, -2, -1, -2).addContainerGap(301, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((Component)this.bxam, -2, -1, -2).add((GroupLayout.Group)groupLayout3.createSequentialGroup().addContainerGap().add((Component)this.bxal))).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwxo.setText("Play Animation");
        this.bwxo.addActionListener(new ofn(this));
        this.hzx.setText("Length (seconds):");
        this.bxaf.setEditable(false);
        GroupLayout groupLayout4 = new GroupLayout((Container)this.ibi);
        this.ibi.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwxo).addPreferredGap(0).add((Component)this.hzx).addPreferredGap(0).add((Component)this.bxaf, -2, 127, -2).addContainerGap(375, Short.MAX_VALUE)));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.bwxo).add((Component)this.hzx).add((Component)this.bxaf, -2, -1, -2)).addContainerGap()));
        this.ibj.setBorder(BorderFactory.createTitledBorder("Chained states"));
        this.bxac.setModel(new ofs(this));
        this.hzy.setViewportView(this.bxac);
        GroupLayout groupLayout5 = new GroupLayout((Container)this.ibj);
        this.ibj.setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((Component)this.hzy, -1, 196, Short.MAX_VALUE).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.hzy, -1, 115, Short.MAX_VALUE).addContainerGap()));
        this.ibk.setBorder(BorderFactory.createTitledBorder("Specialeffects"));
        this.bxai.setModel(new oft(this));
        this.hzz.setViewportView(this.bxai);
        GroupLayout groupLayout6 = new GroupLayout((Container)this.ibk);
        this.ibk.setLayout((LayoutManager)groupLayout6);
        groupLayout6.setHorizontalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().addContainerGap().add((Component)this.hzz, -1, 198, Short.MAX_VALUE).addContainerGap()));
        groupLayout6.setVerticalGroup((GroupLayout.Group)groupLayout6.createParallelGroup(1).add((GroupLayout.Group)groupLayout6.createSequentialGroup().add((Component)this.hzz, -1, 115, Short.MAX_VALUE).addContainerGap()));
        this.bxan.setBorder(BorderFactory.createTitledBorder("Audio effects"));
        this.bxab.setModel(new ofu(this));
        this.bxao.setViewportView(this.bxab);
        GroupLayout groupLayout7 = new GroupLayout((Container)this.bxan);
        this.bxan.setLayout((LayoutManager)groupLayout7);
        groupLayout7.setHorizontalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().addContainerGap().add((Component)this.bxao, -1, 195, Short.MAX_VALUE).addContainerGap()));
        groupLayout7.setVerticalGroup((GroupLayout.Group)groupLayout7.createParallelGroup(1).add((GroupLayout.Group)groupLayout7.createSequentialGroup().add((Component)this.bxao, -1, 115, Short.MAX_VALUE).addContainerGap()));
        GroupLayout groupLayout8 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout8);
        groupLayout8.setHorizontalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout8.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout8.createParallelGroup(2).add(1, (Component)this.ibi, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwcg, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwcf, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwih, -1, -1, Short.MAX_VALUE).add(1, (GroupLayout.Group)groupLayout8.createSequentialGroup().add((Component)this.ibj, -2, -1, -2).addPreferredGap(0).add((Component)this.ibk, -2, -1, -2).addPreferredGap(0).add((Component)this.bxan, -2, -1, -2))).addContainerGap()));
        groupLayout8.setVerticalGroup((GroupLayout.Group)groupLayout8.createParallelGroup(1).add((GroupLayout.Group)groupLayout8.createSequentialGroup().addContainerGap().add((Component)this.bwcf, -1, -1, Short.MAX_VALUE).addPreferredGap(0).add((Component)this.bwcg, -2, -1, -2).addPreferredGap(0).add((Component)this.bwih, -2, -1, -2).addPreferredGap(0).add((GroupLayout.Group)groupLayout8.createParallelGroup(1, false).add((Component)this.bxan, -1, -1, Short.MAX_VALUE).add((Component)this.ibj, -1, -1, Short.MAX_VALUE).add((Component)this.ibk, -1, -1, Short.MAX_VALUE)).addPreferredGap(0).add((Component)this.ibi, -2, -1, -2).addContainerGap()));
        this.pack();
    }

    void abv(ActionEvent actionEvent) {
        this.tju();
    }

    private void tes() {
        this.addInternalFrameListener(new ofv(this));
        this.tjt();
        this.tka();
    }

    private void tjt() {
        String[] stringArray = nnk.soy();
        Arrays.sort(stringArray, String.CASE_INSENSITIVE_ORDER);
        this.bxak.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.bxak.setSelectedItem(nnk.dzk(this.bxap.soi()));
        String[] stringArray2 = this.bwsw.gcl().sod();
        Arrays.sort(stringArray2, String.CASE_INSENSITIVE_ORDER);
        this.bxaa.setModel(new DefaultComboBoxModel<String>(stringArray2));
        this.bxaa.setSelectedItem(this.bxap.getSetName());
        this.bxaj.aby(5.0f);
        this.bxaj.bvn("Speed");
        this.bxaj.azw(this.bxap.kps());
        this.bxaj.aab(new ofw(this));
        this.bxaf.setText(Float.toString(this.bxap.sok()));
        this.bwrd.setSelected(this.bxap.isLooping());
        this.bwrd.addChangeListener(new ofx(this));
        this.bxae.setSelected(this.bxap.sou());
        this.bxae.addChangeListener(new ofy(this));
        this.bxad.setModel(new DefaultComboBoxModel<String>(mgl.bkil));
        this.bxad.setSelectedIndex(this.bxap.soo());
        this.bxag.setSelected(this.bxap.soj());
        this.bxag.addChangeListener(new ofz(this));
        this.bxah.setSelected(this.bxap.som());
        this.bxah.addChangeListener(new ofo(this));
        this.bxal.setSelected(this.bxap.sor());
        this.bxal.addChangeListener(new ofp(this));
        this.bxam.aby(1.0f);
        this.bxam.bvn("Stop Position:");
        this.bxam.azw(this.bxap.soq());
        this.bxam.aab(new ofq(this));
        this.bxac.setVisibleRowCount(5);
        this.bxac.addMouseListener(this.bxaq);
        this.tjv();
        this.bxai.setVisibleRowCount(5);
        this.bxai.addMouseListener(this.bxaq);
        this.tjw();
        this.bxab.setVisibleRowCount(5);
        this.bxab.addMouseListener(this.bxaq);
        this.tjx();
    }

    protected void mak() {
        String string;
        nhv.aav(0, this.getClass().getSimpleName(), "applyChanges() : CLOSING..!");
        Object object = this.bxak.getSelectedItem();
        if (object != null) {
            int n = nnk.btt((String)object);
            n = nnk.dzj(n);
            this.bxap.dyy(n);
        }
        if ((string = (String)this.bxaa.getSelectedItem()) != null) {
            this.bxap.setSetName(string);
        } else {
            nhv.aav(0, this.getClass().getSimpleName(), "ApplyChanges() : SelIndex = -1!");
        }
        int n = this.bxad.getSelectedIndex();
        if (n != -1) {
            this.bxap.dza(n);
        }
        if (this.bxap.getSetName() == null) {
            this.bxap.setSetName(this.bwsw.gcl().sod()[0]);
        }
        this.tke();
    }

    private void tju() {
        Object object;
        if (this.bxap.getSetName() == null) {
            String string = nnk.dzk(this.bxap.soi());
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + string + "] has invalid setname [null]!");
            return;
        }
        List list = this.bwsw.gcl().soc();
        boolean bl = false;
        for (nnb nnb2 : list) {
            if (!nnb2.ral().equalsIgnoreCase(this.bxap.getSetName())) continue;
            bl = true;
            break;
        }
        if (!bl) {
            object = nnk.dzk(this.bxap.soi());
            JOptionPane.showInternalMessageDialog(this.bwdk.tdt(), "State [" + (String)object + "] refers to non-existing set [" + this.bxap.getSetName() + "] !");
            return;
        }
        object = (enh)this.bwdk.aac(7425);
        ((SFMessageBase)object).bfa(this.bwsw.getGUID());
        ((SFMessageBase)object).aal(net.bowf);
        ((enh)object).pou = this.bxap.soi();
        this.bwdk.aaa((SFMessageBase)object);
    }

    private void tjv() {
        if (this.bxap.sop() != null) {
            String[] stringArray = new String[this.bxap.sop().length];
            int[] nArray = this.bxap.sop();
            for (int i = 0; i < nArray.length; ++i) {
                stringArray[i] = nnk.dzk(nArray[i]);
            }
            this.bxac.setListData(stringArray);
        } else {
            this.bxac.setListData(new String[0]);
        }
        this.bxac.repaint();
    }

    private void tjw() {
        if (this.bxap.sos() != null) {
            List list = this.bxap.sos();
            nnf[] nnfArray = new nnf[list.size()];
            int n = 0;
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                nnf nnf2;
                nnfArray[n] = nnf2 = (nnf)iterator.next();
                ++n;
            }
            this.bxai.setListData(nnfArray);
        } else {
            this.bxai.setListData(new String[0]);
        }
        this.bxai.repaint();
    }

    private void tjx() {
        this.bxab.setListData(new String[0]);
        this.bxab.repaint();
    }

    private void eci(int n) {
        int[] nArray = this.bxap.sop();
        int[] nArray2 = null;
        if (this.bxap.sop() != null) {
            nArray2 = new int[nArray.length + 1];
            System.arraycopy(nArray, 0, nArray2, 0, nArray.length);
            nArray2[nArray.length] = n;
        } else {
            nArray2 = new int[]{n};
        }
        nArray = nArray2;
        this.bxap.adg(nArray);
    }

    private void ecj(int n) {
        int[] nArray = this.bxap.sop();
        int[] nArray2 = null;
        if (nArray != null) {
            int n2;
            ArrayList arrayList = ner.rzj();
            for (n2 = 0; n2 < nArray.length; ++n2) {
                arrayList.add(new Integer(nArray[n2]));
            }
            arrayList.remove(n);
            nArray2 = new int[arrayList.size()];
            n2 = 0;
            for (Integer n3 : arrayList) {
                nArray2[n2] = n3;
                ++n2;
            }
        } else {
            return;
        }
        nArray = nArray2;
        this.bxap.adg(nArray);
    }

    protected void tjy() {
        nnf nnf2 = new nnf();
        nnf2.dyx(SFSpecialEffectConstants.yfg);
        nnf2.setStartTime(0.0f);
        this.bxap.aac(nnf2);
        oec oec2 = new oec(this.bwdk, this.bwsw, this.bxap);
        oec2.aad(nnf2);
        this.bwdk.tdt().add(oec2);
        oec2.setVisible(true);
        this.tjw();
    }

    private void tjz() {
        this.bvx(this.bwsw.gar().toLowerCase());
    }

    private void bvx(String string) {
        lzj lzj2 = new lzj();
        String string2 = nnk.dzk(this.bxap.soi());
        ocg ocg2 = new ocg(null, true);
        ocg2.setLocationRelativeTo(this);
        ocg2.bvr(string2);
        ocg2.setVisible(true);
        SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes = ocg2.thw();
        String string3 = ocg2.getEffectName();
        if (string3 == null || string3.equals("")) {
            return;
        }
        boolean bl = ocg2.thu();
        boolean bl2 = ocg2.isLooping();
        lqo lqo2 = null;
        if (bl) {
            if ((string3 = string3.toLowerCase()).endsWith(".xml")) {
                string3 = string3.substring(0, string3.indexOf(".xml"));
            }
            if (SFWorldbuilderGlobals.bvyc == null) {
                SFWorldbuilderGlobals.bvyc = SFDarkfallConfig.bprh + "xml/audio/";
            }
            var10_10 = new lqo(SFWorldbuilderGlobals.bvyc);
            UIManager.put("FileChooser.readOnly", Boolean.FALSE);
            nwx nwx2 = new nwx((lqo)var10_10);
            nwx2.setDragEnabled(false);
            nwx2.setFileSelectionMode(1);
            int n = nwx2.showDialog(this, "Set Directory For SFFile");
            UIManager.put("FileChooser.readOnly", Boolean.TRUE);
            if (n != 0) {
                return;
            }
            lqo2 = nwx2.tfa();
            assert (lqo2 != null);
            switch (sFSpecialEffectConstants$AudioEffectTypes) {
                case SINGLE_AUDIO: {
                    boolean bl3 = this.aaa(lzj2, string3 + ".xml", lqo2);
                    if (!bl3) {
                        return;
                    }
                    JOptionPane.showMessageDialog(this, "New Audio Effect File created: " + String.valueOf(lqo2) + string3 + ".xml");
                    break;
                }
                case RANDOM_SINGLE_AUDIO: 
                case RANDOM_SINGLE_CHANCE_AUDIO: {
                    for (int i = 1; i <= 8; ++i) {
                        String string4 = string3 + "_" + i + ".xml";
                        boolean bl4 = this.aaa(lzj2, string4, lqo2);
                        if (bl4) continue;
                        return;
                    }
                    JOptionPane.showMessageDialog(this, "New Audio Effect File(s) created: " + String.valueOf(lqo2) + string3 + "_1.xml to: " + String.valueOf(lqo2) + string3 + "_8.xml");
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
            var10_10 = new File(string3);
            if (!var10_10.exists()) {
                nhv.aav(0, this.getClass().getSimpleName(), "addAudioEffect() : File [" + string3 + "] does not exist!");
                return;
            }
            string3 = lqq.bfe(string3);
            String string5 = lqq.bfe(SFDarkfallConfig.bprh + "xml/");
            if (!string3.toLowerCase().startsWith(string5.toLowerCase())) assert (false) : "Animation is not in correct path! Anim  = " + string3 + ", Correct Path = " + string5;
            string3 = string3.substring(string5.length());
        }
        try {
            this.aaa(string, sFSpecialEffectConstants$AudioEffectTypes, string3, bl, bl2, lqo2);
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "addAudioEffect() : Error adding audio special effect -->" + String.valueOf(acf2) + "\n");
            acf2.printStackTrace();
            return;
        }
        try {
            lzj2.qqe();
        }
        catch (acf acf3) {
            nhv.aav(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + String.valueOf(acf3) + " \nCause:" + String.valueOf(acf3.getCause()));
            acf3.printStackTrace();
            return;
        }
        this.tka();
    }

    private void aaa(String string, SFSpecialEffectConstants$AudioEffectTypes sFSpecialEffectConstants$AudioEffectTypes, String string2, boolean bl, boolean bl2, lqo lqo2) {
        lzj lzj2 = new lzj();
        Object object = this.bvz(string);
        int n = 1;
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        String string3 = decimalFormat.format(n);
        String string4 = SFDarkfallConfig.bprh + "xml/";
        Object object2 = string2;
        if (bl) {
            assert (lqo2 != null);
            switch (sFSpecialEffectConstants$AudioEffectTypes) {
                case SINGLE_AUDIO: {
                    object2 = lqo2.getAbsolutePath().substring(string4.length()) + "/" + string2;
                    break;
                }
                case RANDOM_SINGLE_AUDIO: 
                case RANDOM_SINGLE_CHANCE_AUDIO: {
                    object2 = lqo2.getAbsolutePath().substring(string4.length()) + "/" + string2 + "_1";
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
        }
        if (!((String)object2).endsWith(".xml")) {
            object2 = (String)object2 + ".xml";
        }
        int n2 = SFSpecialEffectConstants.ark((String)object + string3);
        while (n2 == -1) {
            string3 = decimalFormat.format(++n);
            n2 = SFSpecialEffectConstants.ark((String)object + string3);
        }
        object = (String)object + string3;
        string = lqq.bfj(string);
        lzj2.aaa((String)object2, (String)object, n2, bl2, sFSpecialEffectConstants$AudioEffectTypes, string, this.bxap.sok());
        nhv.aav(0, this.getClass().getSimpleName(), "addAudioEffect() : SFName = " + (String)object);
        nhv.aav(0, this.getClass().getSimpleName(), "addAudioEffect() : XMLFilename = " + (String)object2);
    }

    private boolean aaa(lzj lzj2, String string, lqo lqo2) {
        int n;
        String string2 = lqq.bfe(SFDarkfallConfig.bprh + "xml/audio/");
        string2 = this.bvy(string2).toLowerCase();
        if (!lqo2.getAbsolutePath().toLowerCase().startsWith(string2)) {
            nhv.aav(5, "SFAnimationStateEditDialog", "addAudioEffect() AudioEffects must be in  (" + string2 + ")");
            nhv.aav(0, "SFAnimationStateEditDialog", "addAudioEffect() audioXMLDir = " + string2);
            nhv.aav(0, "SFAnimationStateEditDialog", "addAudioEffect() SelectedDir = " + String.valueOf(lqo2));
            JOptionPane.showMessageDialog(this, "Audio effect must be in dfdata/xml/audio");
            return false;
        }
        SFWorldbuilderGlobals.bvyc = lqo2.getAbsolutePath();
        lqo lqo3 = new lqo(SFDarkfallConfig.bprh + "worldbuilder/templates/audioeffect_template.xml");
        lqo lqo4 = new lqo(lqo2.getAbsolutePath() + "/" + string);
        if (lqo4.exists() && (n = JOptionPane.showConfirmDialog(this, "Do you want to overwrite the file (" + lqo4.getName() + "?", "SFFile already exists!", 0)) != 0) {
            return false;
        }
        Object object = SFWorldbuilderGlobals.bvyc;
        String string3 = SFWorldbuilderGlobals.bvyc;
        string3 = string3.substring(string2.length());
        object = ((String)object).substring(string2.length());
        lqo lqo5 = new lqo((String)(object = SFDarkfallConfig.bprh + "audio/" + (String)object));
        if (!lqo5.exists()) {
            lqq.aag(lqo5);
        }
        String string4 = string.substring(0, string.indexOf(".xml")) + ".wav";
        lqo lqo6 = new lqo(SFDarkfallConfig.bprh + "audio/nonono_human_male.wav");
        if (!lqo6.exists()) {
            nhv.aav(5, "SFAnimationStateEditDialog", "addAudioEffect() Default Wav (" + String.valueOf(lqo6) + ") does not exist!");
            return false;
        }
        lqq.aaa(new lqo((String)object + "/" + string4), lqo6);
        lqq.aaa(lqo4, lqo3);
        try {
            lzj2.aah(lqo4, string3 + "/" + string4);
        }
        catch (acf acf2) {
            acf2.printStackTrace();
            return false;
        }
        return true;
    }

    private String bvy(String string) {
        return string.replace("/", "\\");
    }

    private String bvz(String string) {
        int n = string.lastIndexOf(".");
        string = string.substring(0, n);
        String string2 = nnk.dzk(this.bxap.soi());
        String string3 = "se_animaudio:" + string + ":" + string2 + ":";
        return string3;
    }

    private void tka() {
        String string = this.bwsw.gar().toLowerCase();
        String string2 = this.bvz(string);
        DecimalFormat decimalFormat = new DecimalFormat("##");
        decimalFormat.setMinimumIntegerDigits(2);
        int n = 1;
        String string3 = decimalFormat.format(n);
        Vector<CallSite> vector = new Vector<CallSite>();
        String string4 = string2 + string3;
        while (SFSpecialEffectConstants.arl(string4)) {
            vector.add((CallSite)((Object)string4));
            string3 = decimalFormat.format(++n);
            string4 = string2 + string3;
        }
        this.bxab.setListData(vector);
        this.bxab.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        if (actionEvent.getActionCommand().equals("Add State")) {
            nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : Ja!");
            Object[] objectArray = nnk.soy();
            Arrays.sort(objectArray, String.CASE_INSENSITIVE_ORDER);
            nwf nwf2 = new nwf("Choose", objectArray, 0);
            int n = JOptionPane.showConfirmDialog(this.bwdk.tdt(), nwf2, "Add Chained State", 2);
            if (n == 0 && nwf2.prk() != null) {
                nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + String.valueOf(nwf2.prk()));
                this.eci(nnk.btt((String)nwf2.prk()));
                this.tjv();
            } else {
                nhv.aav(5, this.getClass().getSimpleName(), "mousePressed() : Selected Item = " + String.valueOf(nwf2.prk()));
            }
        } else if (actionEvent.getActionCommand().equals("Remove State")) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : REMOVE");
            int n = this.bxac.getSelectedIndex();
            if (n != -1) {
                this.ecj(n);
                this.tjv();
            }
        } else if (actionEvent.getActionCommand().equals("Add effect")) {
            this.tjy();
        } else if (actionEvent.getActionCommand().equals("Remove effect")) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
            int n = this.bxai.getSelectedIndex();
            if (n != -1) {
                List list = this.bxap.sos();
                list.remove(n);
                this.tjw();
            } else {
                nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            }
        } else if (actionEvent.getActionCommand().equals("Refresh effect list")) {
            this.tjw();
        } else if (actionEvent.getActionCommand().equals("Refresh State list")) {
            this.tjv();
        } else if (actionEvent.getActionCommand().equals("Add audio effect")) {
            this.tjz();
        } else if (actionEvent.getActionCommand().equals("Remove audio effect")) {
            this.tkd();
        } else if (actionEvent.getActionCommand().equals("Copy to All Playable Chars")) {
            this.tkb();
        } else if (actionEvent.getActionCommand().equals("Copy Effect to All Playable Chars")) {
            this.tkc();
        }
    }

    private void tkb() {
        String string;
        nhv.aav(0, this.getClass().getSimpleName(), "copyAudioEffectToAllCharacters() : Copy effect to all chars");
        String string2 = (String)this.bxab.getSelectedValue();
        if (string2 == null) {
            nhv.aav(0, this.getClass().getSimpleName(), "copyAudioEffectToAllCharacters() : Nothing selected!");
            return;
        }
        lzj lzj2 = new lzj();
        List<String> list = Arrays.asList(bwzz);
        if (!list.contains(string = this.bwsw.gar().toLowerCase())) {
            JOptionPane.showMessageDialog(this, "Not a character Animation File!");
            return;
        }
        for (String string3 : list) {
            Object object;
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/" + string3);
            if (!lqo2.exists()) {
                JOptionPane.showMessageDialog(this, "AnimationEffectFile [" + lqo2.getName() + "] does not exist!");
                continue;
            }
            int n = SFSpecialEffectConstants.ago(string2);
            assert (n > 0);
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n);
            SFSpecialEffect sFSpecialEffect2 = sFSpecialEffect.createCopy();
            Object object2 = this.bvz(string3);
            int n2 = 1;
            DecimalFormat decimalFormat = new DecimalFormat("##");
            decimalFormat.setMinimumIntegerDigits(2);
            String string4 = decimalFormat.format(n2);
            int n3 = SFSpecialEffectConstants.ark((String)object2 + string4);
            if (n3 == -1) {
                object = (String)object2 + string4;
                n3 = Math.abs(((String)object).hashCode());
            }
            object2 = (String)object2 + string4;
            sFSpecialEffect2.setSpecialEffectType(n3);
            SFGamelogicInfo.jde().put(n3, sFSpecialEffect2);
            object = lqq.bfj(string3);
            lzj2.blc((String)object);
        }
        try {
            new lzj().qqe();
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + String.valueOf(acf2) + " \nCause:" + String.valueOf(acf2.getCause()));
            acf2.printStackTrace();
            return;
        }
        this.tka();
    }

    private void tkc() {
        String string;
        nhv.aav(0, this.getClass().getSimpleName(), "copySpecialEffectToAllCharacters() : Copy Effect to all chars");
        int n = this.bxai.getSelectedIndex();
        if (n == -1) {
            nhv.aav(0, this.getClass().getSimpleName(), "copySpecialEffectToAllCharacters() : Nothing selected!");
            return;
        }
        List list = this.bxap.sos();
        nnf nnf2 = (nnf)list.get(n);
        assert (nnf2 != null);
        List<String> list2 = Arrays.asList(bwzy);
        if (!list2.contains(string = (lqq.bfj(this.bwsw.gar()) + "_effects.xml").toLowerCase())) {
            JOptionPane.showMessageDialog(this, "Not a character Animation File!");
            return;
        }
        lvl lvl2 = new lvl();
        for (String string2 : list2) {
            lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/object/animation/effects/" + string2);
            if (!lqo2.exists()) {
                JOptionPane.showMessageDialog(this, "AnimationEffectFile [" + lqo2.getName() + "] does not exist!");
                continue;
            }
            nnf nnf3 = new nnf(nnf2);
            String string3 = SFSpecialEffectConstants.cch(nnf2.soh());
            assert (string3 != null);
            String string4 = nnk.dzk(this.bxap.soi());
            lvl2.aaa(string4, nnf3, string2);
        }
    }

    private void tkd() {
        nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Remove Effect");
        String string = (String)this.bxab.getSelectedValue();
        if (string == null) {
            nhv.aav(0, this.getClass().getSimpleName(), "actionPerformed() : Nothing selected!");
            return;
        }
        Map map2 = SFGamelogicInfo.jde();
        int n = SFSpecialEffectConstants.ago(string);
        SFSpecialEffectConstants.aan(string, n);
        map2.remove(string);
        lzj lzj2 = new lzj();
        String string2 = lqq.bfj(this.bwsw.gar().toLowerCase());
        lzj2.blc(string2);
        try {
            new lzj().qqe();
        }
        catch (acf acf2) {
            nhv.aav(5, this.getClass().getSimpleName(), "addAudioEffect() : Error reading specialeffects-xml file -->" + String.valueOf(acf2) + " \nCause:" + String.valueOf(acf2.getCause()));
            acf2.printStackTrace();
            return;
        }
        this.tka();
    }

    public void tke() {
        double d = 0.0;
        String string = null;
        nnd nnd2 = this.bwsw.gcl();
        nnb nnb2 = null;
        string = this.bxap.getSetName();
        nnb2 = nnd2.btq(string);
        if (nnb2 != null && d < nnb2.getDuration()) {
            d = nnb2.getDuration();
        }
        this.bxap.ayo((float)d);
    }
}

