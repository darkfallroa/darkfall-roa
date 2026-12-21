// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Container;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import org.jdesktop.layout.GroupLayout;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class oec
extends JInternalFrame {
    private SFAnimatedMeshObjectClient bwsw;
    private nnl bwwj;
    private nnh bwwk;
    private nvt bwdk = null;
    nnf bwwl;
    private pbo[] bwwm;
    private SFGUID AttachPointRelationGUID;
    private SFGUID bwwn;
    private afk qqd;
    private JCheckBox bwwo;
    JComboBox bwwp;
    private JPanel bwwq;
    private JButton bwwr;
    JComboBox bwws;
    private JPanel bwwt;
    private JButton bwwu;
    private nyo bwwv;
    private JPanel bwww;
    private JButton bwwx;
    private JPanel bwwy;
    nzt bwwz;
    nzt bwxa;
    private JLabel icj;

    public oec(nvt nvt2, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, nnh nnh2) {
        this();
        this.bwdk = nvt2;
        this.bwsw = sFAnimatedMeshObjectClient;
        this.bwwk = nnh2;
        List list = this.bwsw.gck().spe();
        nnl nnl2 = (nnl)list.get(0);
        if (this.bwwk.soj() && list.size() > 1) {
            nhv.aav(0, this.getClass().getSimpleName(), "SFAnimationSpecialEffectDialog() : Getting partial track");
            nnl2 = (nnl)list.get(1);
        }
        this.bwwj = nnl2;
        assert (this.bwwj != null);
        this.setClosable(true);
        this.aac((nnl)list.get(0));
        this.pack();
    }

    public oec() {
        this.cpz();
    }

    private void cpz() {
        this.bwwy = new JPanel();
        this.bwwz = new nzt();
        this.bwxa = new nzt();
        this.bwww = new JPanel();
        this.bwwv = new nyo();
        this.bwwt = new JPanel();
        this.icj = new JLabel();
        this.bwws = new JComboBox();
        this.bwwo = new JCheckBox();
        this.bwwp = new JComboBox();
        this.bwwq = new JPanel();
        this.bwwu = new JButton();
        this.bwwx = new JButton();
        this.bwwr = new JButton();
        this.setTitle("Animation Effect Dialog");
        this.bwwy.setBorder(BorderFactory.createTitledBorder("Track properties"));
        GroupLayout groupLayout = new GroupLayout((Container)this.bwwy);
        this.bwwy.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.bwxa, -1, 392, Short.MAX_VALUE).add(1, (Component)this.bwwz, -1, 392, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.bwwz, -2, -1, -2).addPreferredGap(0).add((Component)this.bwxa, -2, -1, -2).addContainerGap(55, Short.MAX_VALUE)));
        this.bwww.setBorder(BorderFactory.createTitledBorder("Effect offset"));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.bwww);
        this.bwww.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(62, Short.MAX_VALUE).add((Component)this.bwwv, -2, 340, -2).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.bwwv, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwwt.setBorder(BorderFactory.createTitledBorder("Effect Type"));
        this.icj.setText("Effect:");
        this.bwws.setModel(new DefaultComboBoxModel<String>(new String[]{"choose effect"}));
        this.bwwo.setText("Attach To Bone");
        this.bwwo.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.bwwo.setMargin(new Insets(0, 0, 0, 0));
        this.bwwo.addActionListener(new oed(this));
        this.bwwp.setModel(new DefaultComboBoxModel<String>(new String[]{"choose bone"}));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.bwwt);
        this.bwwt.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.icj, -2, 45, -2).addPreferredGap(0).add((Component)this.bwws, -2, 207, -2)).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.bwwo).addPreferredGap(0).add((Component)this.bwwp, 0, -1, Short.MAX_VALUE))).addContainerGap(156, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.icj).add((Component)this.bwws, -2, -1, -2)).add(17, 17, 17).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.bwwo).add((Component)this.bwwp, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.bwwu.setText("Enable Effect");
        this.bwwu.addActionListener(new oee(this));
        this.bwwx.setText("Close Dialog");
        this.bwwx.addActionListener(new oef(this));
        this.bwwr.setText("Disable Effect");
        this.bwwr.addActionListener(new oeg(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.bwwq);
        this.bwwq.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.bwwu).addPreferredGap(0).add((Component)this.bwwr).addPreferredGap(0, 115, Short.MAX_VALUE).add((Component)this.bwwx).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.bwwu).add((Component)this.bwwr).add((Component)this.bwwx)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(2).add((Component)this.bwww, -1, -1, Short.MAX_VALUE).add((Component)this.bwwt, -1, -1, Short.MAX_VALUE).add(1, (Component)this.bwwq, -1, -1, Short.MAX_VALUE).add((Component)this.bwwy, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.bwwy, -2, -1, -2).addPreferredGap(0).add((Component)this.bwww, -2, -1, -2).addPreferredGap(0).add((Component)this.bwwt, -2, -1, -2).addPreferredGap(0).add((Component)this.bwwq, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    void abp(ActionEvent actionEvent) {
        this.tjd();
        this.tjg();
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    void abq(ActionEvent actionEvent) {
        this.tjf();
    }

    void abr(ActionEvent actionEvent) {
        boolean bl = this.bwwo.isSelected();
        this.bwwp.setEnabled(bl);
        if (bl) {
            this.bwwl.bqi((String)this.bwwp.getSelectedItem());
        } else {
            this.bwwl.bqi(null);
        }
    }

    void abs(ActionEvent actionEvent) {
        if (this.bwwl != null && this.qqd != null) {
            this.bwwl.setOffset(this.qqd.amy());
        }
        this.tjd();
        this.tjg();
        SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
        this.dispose();
    }

    private void tiz() {
    }

    private void aac(nnl nnl2) {
        if (nnl2 == null) {
            nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack is null!");
            assert (false);
            return;
        }
        this.bwxa.aab(new oeh(this));
        this.bwxa.abz(0.0f);
        this.bwxa.aby(5.0f);
        this.bwxa.abe(0.0f);
        this.bwxa.bqv(true);
        this.bwxa.bvn("Speed");
        this.bwwz.aab(new oei(this));
        this.bwwz.abz(0.0f);
        this.bwwz.aby(this.bwwk.sok());
        this.bwwz.abe((float)nnl2.kpu());
        this.bwwz.bqv(true);
        this.bwwz.bvn("Track Position");
        this.tjb();
        this.bwws.setModel(new DefaultComboBoxModel<pbo>(this.bwwm));
        this.bwws.addActionListener(new oej(this));
        String[] stringArray = this.bwsw.gcg();
        this.bwwp.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.bwwp.addActionListener(new oek(this));
        this.bwwv.setTitle("Offset");
    }

    void azy(float f) {
        if (this.bwwl != null) {
            assert (this.bwwl != null);
            this.bwwl.setStartTime(f);
        }
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(8);
        enk2.cik(this.bwwj.kpp());
        enk2.bfa(this.bwsw.getGUID());
        enk2.aal(net.boyu);
        enk2.agf(f);
        this.bwdk.aaa(enk2);
    }

    void azz(float f) {
        enk enk2 = (enk)this.bwdk.aac(7428);
        enk2.cij(2);
        enk2.cik(this.bwwj.kpp());
        enk2.bfa(this.bwsw.getGUID());
        enk2.aal(net.boyu);
        enk2.ari(f);
        this.bwdk.aaa(enk2);
    }

    public nnf tja() {
        return this.bwwl;
    }

    public void aad(nnf nnf2) {
        this.bwwl = nnf2;
        this.bwwz.azw(this.bwwl.getStartTime());
        this.bwwv.ahg(this.bwwl.getOffset());
        String string = SFSpecialEffectConstants.cch(this.bwwl.soh());
        assert (string != null);
        for (int i = 0; i < this.bwwm.length; ++i) {
            pbo pbo2 = this.bwwm[i];
            if (!string.equals(pbo2.getName())) continue;
            this.bwws.setSelectedIndex(i);
            break;
        }
        if (this.bwwl.rzg() != null) {
            this.bwwp.setSelectedItem(this.bwwl.rzg());
            this.bwwo.setSelected(true);
        } else {
            this.bwwo.setSelected(false);
            this.bwwp.setEnabled(false);
        }
        this.bwwv.tfu();
    }

    private void tjb() {
        ArrayList arrayList = null;
        ArrayList arrayList2 = ner.rzj();
        Map map2 = SFGamelogicInfo.scb();
        arrayList = map2.values();
        ArrayList arrayList32 = ner.rzj();
        for (Object v : arrayList) {
            if (!(v instanceof String)) continue;
            arrayList32.add(new pbo((String)v, false));
        }
        arrayList = arrayList32;
        for (ArrayList arrayList32 : arrayList) {
            if (!(arrayList32 instanceof pbo)) assert (false);
            arrayList2.add(arrayList32);
            nhv.aav(0, this.getClass().getName(), "createEffectArray() : Added SpecialEffect = " + String.valueOf(arrayList32));
        }
        Collections.sort(arrayList2);
        this.bwwm = arrayList2.toArray(new pbo[arrayList2.size()]);
        nhv.aav(0, this.getClass().getName(), "createEffectArray() : Sizeof EffectNames = " + this.bwwm.length);
    }

    private void tjc() {
        if (SFWorldbuilderGlobals.bvwo == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        SFGUID sFGUID = SFWorldbuilderGlobals.bvwo;
        if (this.AttachPointRelationGUID != null) {
            JOptionPane.showInternalMessageDialog(this, "Item already attached to this Attachpoint!", "Error: Could not Attach Item", 0);
            return;
        }
        this.AttachPointRelationGUID = this.bwdk.kbu();
        this.tje();
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = this.bwsw;
        hfz hfz2 = (hfz)this.bwdk.aac(4112);
        if (this.qqd.amw() == 0) {
            hfz2.cvh(5);
        } else if (this.qqd.amw() == 1) {
            hfz2.cvh(64);
            hfz2.azm(true);
        } else assert (false);
        hfz2.bfa(sFAnimatedMeshObjectClient.getGUID());
        hfz2.aal(net.bowf);
        hfz2.bjo(sFAnimatedMeshObjectClient.getGUID());
        hfz2.bjn(sFGUID);
        hfz2.setAttachPointName("");
        hfz2.aby(this.qqd.amx());
        hfz2.setRotation(this.qqd.getRotation());
        hfz2.aas(this.qqd.amy());
        hfz2.bjp(this.AttachPointRelationGUID);
        hfz2.acp(this.qqd.amw());
        this.bwdk.aaa(hfz2);
    }

    private void tjd() {
        if (this.bwwn == null) {
            return;
        }
        if (SFWorldbuilderGlobals.bvwo == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        SFGUID sFGUID = SFWorldbuilderGlobals.bvwo;
        this.tje();
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = this.bwsw;
        if (sFGUID != null && !sFGUID.equals(sFAnimatedMeshObjectClient.getGUID())) {
            hfz hfz2 = (hfz)this.bwdk.aac(4112);
            if (this.qqd.amw() == 0) {
                hfz2.cvh(2);
            } else if (this.qqd.amw() == 1) {
                hfz2.cvh(1);
            } else assert (false);
            hfz2.bfa(sFAnimatedMeshObjectClient.getGUID());
            hfz2.aal(net.bowf);
            hfz2.bjo(sFAnimatedMeshObjectClient.getGUID());
            hfz2.bjn(sFGUID);
            hfz2.setAttachPointName("");
            hfz2.aby(this.qqd.amx());
            hfz2.setRotation(new SFVector3());
            hfz2.aas(new SFVector3());
            hfz2.bjp(this.AttachPointRelationGUID);
            hfz2.acp(this.qqd.amw());
            this.bwdk.aaa(hfz2);
            this.AttachPointRelationGUID = null;
            SFWorldbuilderGlobals.bvwo = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void tje() {
        SFGUID sFGUID;
        if (this.qqd == null) {
            this.qqd = new afk();
            this.qqd.aas(this.bwwv.lhw());
        }
        if ((sFGUID = this.bwdk.tdv()) != null) {
            if (this.bwwl.rzg() == null) {
                this.qqd.acp(1);
            } else {
                this.qqd.acp(0);
                this.qqd.aby(this.bwwl.rzg());
            }
            this.qqd.setRotation(new SFVector3());
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void tjf() {
        if (this.bwwn != null) {
            nhv.aav(5, this.getClass().getSimpleName(), "addEffect() : Effect Already added!");
            return;
        }
        if (SFWorldbuilderGlobals.bvwm == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "addEffect() : No ObjectSpace Selected!");
            return;
        }
        SFWorldbuilderGlobals.bvwo = this.bwwn = this.bwdk.azx(SFWorldbuilderGlobals.bvwm);
        int n = this.bwwl.soh();
        nhv.aav(0, this.getClass().getName(), "addEffect() : Adding effect!");
        hhb hhb2 = (hhb)this.bwdk.aac(4117);
        hhb2.bfa(net.boyu);
        hhb2.aal(net.boyu);
        hhb2.ahc(-2.0);
        hhb2.ahr(new SFVector3(this.bwwl.getOffset()));
        hhb2.cwf(n);
        hhb2.ahm(this.bwwn);
        hhb2.bea(this.bwsw.getGUID());
        this.bwdk.aaa(hhb2);
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.tjc();
        SFGUID sFGUID = this.bwdk.tdv();
        if (sFGUID != null) {
            this.tje();
            SFWorldbuilderGlobals.bvwl = SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT;
            SFWorldbuilderGlobals.bvxt = this.qqd;
            SFWorldbuilderGlobals.bvxu = this.AttachPointRelationGUID;
            SFWorldbuilderGlobals.bvxv = this.bwsw.gav();
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void tjg() {
        if (this.bwwn == null) {
            return;
        }
        gdg gdg2 = (gdg)this.bwdk.aac(1027);
        gdg2.bfa(this.bwwn);
        gdg2.aal(net.boyu);
        gdg2.cqn(gdg.aiuy);
        this.bwdk.aaa(gdg2);
        this.bwwn = null;
    }
}

