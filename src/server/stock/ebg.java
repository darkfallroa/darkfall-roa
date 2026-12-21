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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

public class ebg
extends JInternalFrame {
    private igg cBI;
    private fyc eJU;
    private hb eJV;
    private frh fx = null;
    private eyb fcT;
    private asa[] fcU;
    private SFGUID AttachPointRelationGUID;
    private SFGUID fcV;
    private dqc amx;
    private JCheckBox fcW;
    private JComboBox fcX;
    private JPanel cHz;
    private JButton fcY;
    private JComboBox fcZ;
    private JPanel fda;
    private JButton fdb;
    private jzu fdc;
    private JPanel fdd;
    private JButton fde;
    private JPanel fdf;
    private lke fdg;
    private lke fdh;
    private JLabel dv;

    public ebg(frh frh2, igg igg2, hb hb2) {
        this();
        this.fx = frh2;
        this.cBI = igg2;
        this.eJV = hb2;
        List list = this.cBI.bEb().ahG();
        fyc fyc2 = (fyc)list.get(0);
        if (this.eJV.isPartial() && list.size() > 1) {
            dkh.c(0, this.getClass().getSimpleName(), "SFAnimationSpecialEffectDialog() : Getting partial track");
            fyc2 = (fyc)list.get(1);
        }
        this.eJU = fyc2;
        assert (this.eJU != null);
        this.setClosable(true);
        this.d((fyc)list.get(0));
        this.pack();
    }

    public ebg() {
        this.hf();
    }

    private void hf() {
        this.fdf = new JPanel();
        this.fdg = new lke();
        this.fdh = new lke();
        this.fdd = new JPanel();
        this.fdc = new jzu();
        this.fda = new JPanel();
        this.dv = new JLabel();
        this.fcZ = new JComboBox();
        this.fcW = new JCheckBox();
        this.fcX = new JComboBox();
        this.cHz = new JPanel();
        this.fdb = new JButton();
        this.fde = new JButton();
        this.fcY = new JButton();
        this.setTitle("Animation Effect Dialog");
        this.fdf.setBorder(BorderFactory.createTitledBorder("Track properties"));
        GroupLayout groupLayout = new GroupLayout((Container)this.fdf);
        this.fdf.setLayout((LayoutManager)groupLayout);
        groupLayout.setHorizontalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout.createParallelGroup(2).add(1, (Component)this.fdh, -1, 392, Short.MAX_VALUE).add(1, (Component)this.fdg, -1, 392, Short.MAX_VALUE)).addContainerGap()));
        groupLayout.setVerticalGroup((GroupLayout.Group)groupLayout.createParallelGroup(1).add((GroupLayout.Group)groupLayout.createSequentialGroup().add((Component)this.fdg, -2, -1, -2).addPreferredGap(0).add((Component)this.fdh, -2, -1, -2).addContainerGap(55, Short.MAX_VALUE)));
        this.fdd.setBorder(BorderFactory.createTitledBorder("Effect offset"));
        GroupLayout groupLayout2 = new GroupLayout((Container)this.fdd);
        this.fdd.setLayout((LayoutManager)groupLayout2);
        groupLayout2.setHorizontalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout2.createSequentialGroup().addContainerGap(62, Short.MAX_VALUE).add((Component)this.fdc, -2, 340, -2).addContainerGap()));
        groupLayout2.setVerticalGroup((GroupLayout.Group)groupLayout2.createParallelGroup(1).add((GroupLayout.Group)groupLayout2.createSequentialGroup().add((Component)this.fdc, -2, -1, -2).addContainerGap(-1, Short.MAX_VALUE)));
        this.fda.setBorder(BorderFactory.createTitledBorder("Effect Type"));
        this.dv.setText("Effect:");
        this.fcZ.setModel(new DefaultComboBoxModel<String>(new String[]{"choose effect"}));
        this.fcW.setText("Attach To Bone");
        this.fcW.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.fcW.setMargin(new Insets(0, 0, 0, 0));
        this.fcW.addActionListener(new lpd(this));
        this.fcX.setModel(new DefaultComboBoxModel<String>(new String[]{"choose bone"}));
        GroupLayout groupLayout3 = new GroupLayout((Container)this.fda);
        this.fda.setLayout((LayoutManager)groupLayout3);
        groupLayout3.setHorizontalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(1, false).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.dv, -2, 45, -2).addPreferredGap(0).add((Component)this.fcZ, -2, 207, -2)).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((Component)this.fcW).addPreferredGap(0).add((Component)this.fcX, 0, -1, Short.MAX_VALUE))).addContainerGap(156, Short.MAX_VALUE)));
        groupLayout3.setVerticalGroup((GroupLayout.Group)groupLayout3.createParallelGroup(1).add((GroupLayout.Group)groupLayout3.createSequentialGroup().add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.dv).add((Component)this.fcZ, -2, -1, -2)).add(17, 17, 17).add((GroupLayout.Group)groupLayout3.createParallelGroup(3).add((Component)this.fcW).add((Component)this.fcX, -2, -1, -2)).addContainerGap(-1, Short.MAX_VALUE)));
        this.fdb.setText("Enable Effect");
        this.fdb.addActionListener(new lpb(this));
        this.fde.setText("Close Dialog");
        this.fde.addActionListener(new lpk(this));
        this.fcY.setText("Disable Effect");
        this.fcY.addActionListener(new lpj(this));
        GroupLayout groupLayout4 = new GroupLayout((Container)this.cHz);
        this.cHz.setLayout((LayoutManager)groupLayout4);
        groupLayout4.setHorizontalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add((GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap().add((Component)this.fdb).addPreferredGap(0).add((Component)this.fcY).addPreferredGap(0, 115, Short.MAX_VALUE).add((Component)this.fde).addContainerGap()));
        groupLayout4.setVerticalGroup((GroupLayout.Group)groupLayout4.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout4.createSequentialGroup().addContainerGap(-1, Short.MAX_VALUE).add((GroupLayout.Group)groupLayout4.createParallelGroup(3).add((Component)this.fdb).add((Component)this.fcY).add((Component)this.fde)).addContainerGap()));
        GroupLayout groupLayout5 = new GroupLayout(this.getContentPane());
        this.getContentPane().setLayout((LayoutManager)groupLayout5);
        groupLayout5.setHorizontalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add(2, (GroupLayout.Group)groupLayout5.createSequentialGroup().addContainerGap().add((GroupLayout.Group)groupLayout5.createParallelGroup(2).add((Component)this.fdd, -1, -1, Short.MAX_VALUE).add((Component)this.fda, -1, -1, Short.MAX_VALUE).add(1, (Component)this.cHz, -1, -1, Short.MAX_VALUE).add((Component)this.fdf, -1, -1, Short.MAX_VALUE)).addContainerGap()));
        groupLayout5.setVerticalGroup((GroupLayout.Group)groupLayout5.createParallelGroup(1).add((GroupLayout.Group)groupLayout5.createSequentialGroup().add((Component)this.fdf, -2, -1, -2).addPreferredGap(0).add((Component)this.fdd, -2, -1, -2).addPreferredGap(0).add((Component)this.fda, -2, -1, -2).addPreferredGap(0).add((Component)this.cHz, -2, -1, -2).addContainerGap(15, Short.MAX_VALUE)));
        this.pack();
    }

    private void bv(ActionEvent actionEvent) {
        this.azG();
        this.azJ();
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
    }

    private void bw(ActionEvent actionEvent) {
        this.azI();
    }

    private void bx(ActionEvent actionEvent) {
        boolean bl2 = this.fcW.isSelected();
        this.fcX.setEnabled(bl2);
        if (bl2) {
            this.fcT.iB((String)this.fcX.getSelectedItem());
        } else {
            this.fcT.iB(null);
        }
    }

    private void by(ActionEvent actionEvent) {
        if (this.fcT != null && this.amx != null) {
            this.fcT.setOffset(this.amx.kD());
        }
        this.azG();
        this.azJ();
        act.agq = SFWorldbuilderGlobals$WorldbuilderModes.CAMERA_CONTROL;
        this.dispose();
    }

    private void azC() {
    }

    private void d(fyc fyc2) {
        if (fyc2 == null) {
            dkh.c(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack is null!");
            assert (false);
            return;
        }
        this.fdh.a(new lpi(this));
        this.fdh.eR(0.0f);
        this.fdh.eQ(5.0f);
        this.fdh.ka(0.0f);
        this.fdh.oU(true);
        this.fdh.rN("Speed");
        this.fdg.a(new lpg(this));
        this.fdg.eR(0.0f);
        this.fdg.eQ(this.eJV.fl());
        this.fdg.ka((float)fyc2.dR());
        this.fdg.oU(true);
        this.fdg.rN("Track Position");
        this.azE();
        this.fcZ.setModel(new DefaultComboBoxModel<asa>(this.fcU));
        this.fcZ.addActionListener(new lon(this));
        String[] stringArray = this.cBI.aiK();
        this.fcX.setModel(new DefaultComboBoxModel<String>(stringArray));
        this.fcX.addActionListener(new lop(this));
        this.fdc.setTitle("Offset");
    }

    private void fm(float f2) {
        if (this.fcT != null) {
            assert (this.fcT != null);
            this.fcT.setStartTime(f2);
        }
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(8);
        ezb2.W(this.eJU.dN());
        ezb2.hD(this.cBI.getGUID());
        ezb2.l(bvd.cVT);
        ezb2.g(f2);
        this.fx.a(ezb2);
    }

    private void fn(float f2) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(2);
        ezb2.W(this.eJU.dN());
        ezb2.hD(this.cBI.getGUID());
        ezb2.l(bvd.cVT);
        ezb2.B(f2);
        this.fx.a(ezb2);
    }

    public eyb azD() {
        return this.fcT;
    }

    public void c(eyb eyb2) {
        this.fcT = eyb2;
        this.fdg.jZ(this.fcT.getStartTime());
        this.fdc.ad(this.fcT.getOffset());
        String string = lut.N(this.fcT.aKq());
        assert (string != null);
        for (int i2 = 0; i2 < this.fcU.length; ++i2) {
            asa asa2 = this.fcU[i2];
            if (!string.equals(asa2.getName())) continue;
            this.fcZ.setSelectedIndex(i2);
            break;
        }
        if (this.fcT.aKr() != null) {
            this.fcX.setSelectedItem(this.fcT.aKr());
            this.fcW.setSelected(true);
        } else {
            this.fcW.setSelected(false);
            this.fcX.setEnabled(false);
        }
        this.fdc.bWb();
    }

    private void azE() {
        ArrayList arrayList = null;
        ArrayList arrayList2 = kvs.cgy();
        Map map2 = hsj.bvM();
        arrayList = map2.values();
        ArrayList arrayList32 = kvs.cgy();
        for (Object v2 : arrayList) {
            if (!(v2 instanceof String)) continue;
            arrayList32.add(new asa((String)v2, false));
        }
        arrayList = arrayList32;
        for (ArrayList arrayList32 : arrayList) {
            if (!(arrayList32 instanceof asa)) assert (false);
            arrayList2.add(arrayList32);
            dkh.c(0, this.getClass().getName(), "createEffectArray() : Added SpecialEffect = " + arrayList32);
        }
        Collections.sort(arrayList2);
        this.fcU = arrayList2.toArray(new asa[arrayList2.size()]);
        dkh.c(0, this.getClass().getName(), "createEffectArray() : Sizeof EffectNames = " + this.fcU.length);
    }

    private void azF() {
        if (act.agu == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        SFGUID sFGUID = act.agu;
        if (this.AttachPointRelationGUID != null) {
            JOptionPane.showInternalMessageDialog(this, "Item already attached to this Attachpoint!", "Error: Could not Attach Item", 0);
            return;
        }
        this.AttachPointRelationGUID = this.fx.DT();
        this.azH();
        igg igg2 = this.cBI;
        vi vi2 = (vi)this.fx.g(4112);
        if (this.amx.ou() == 0) {
            vi2.ci(5);
        } else if (this.amx.ou() == 1) {
            vi2.ci(64);
            vi2.ad(true);
        } else assert (false);
        vi2.hD(igg2.getGUID());
        vi2.l(bvd.cUO);
        vi2.aq(igg2.getGUID());
        vi2.ap(sFGUID);
        vi2.setAttachPointName("");
        vi2.bd(this.amx.oo());
        vi2.setRotation(this.amx.getRotation());
        vi2.s(this.amx.kD());
        vi2.G(this.AttachPointRelationGUID);
        vi2.cj(this.amx.ou());
        this.fx.a(vi2);
    }

    private void azG() {
        if (this.fcV == null) {
            return;
        }
        if (act.agu == null) {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
            return;
        }
        SFGUID sFGUID = act.agu;
        this.azH();
        igg igg2 = this.cBI;
        if (sFGUID != null && !sFGUID.equals(igg2.getGUID())) {
            vi vi2 = (vi)this.fx.g(4112);
            if (this.amx.ou() == 0) {
                vi2.ci(2);
            } else if (this.amx.ou() == 1) {
                vi2.ci(1);
            } else assert (false);
            vi2.hD(igg2.getGUID());
            vi2.l(bvd.cUO);
            vi2.aq(igg2.getGUID());
            vi2.ap(sFGUID);
            vi2.setAttachPointName("");
            vi2.bd(this.amx.oo());
            vi2.setRotation(new SFVector3());
            vi2.s(new SFVector3());
            vi2.G(this.AttachPointRelationGUID);
            vi2.cj(this.amx.ou());
            this.fx.a(vi2);
            this.AttachPointRelationGUID = null;
            act.agu = null;
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void azH() {
        SFGUID sFGUID;
        if (this.amx == null) {
            this.amx = new dqc();
            this.amx.s(this.fdc.aaq());
        }
        if ((sFGUID = this.fx.aVD()) != null) {
            if (this.fcT.aKr() == null) {
                this.amx.cj(1);
            } else {
                this.amx.cj(0);
                this.amx.bd(this.fcT.aKr());
            }
            this.amx.setRotation(new SFVector3());
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void azI() {
        if (this.fcV != null) {
            dkh.c(5, this.getClass().getSimpleName(), "addEffect() : Effect Already added!");
            return;
        }
        if (act.ags == null) {
            dkh.c(5, this.getClass().getSimpleName(), "addEffect() : No ObjectSpace Selected!");
            return;
        }
        act.agu = this.fcV = this.fx.bk(act.ags);
        int n2 = this.fcT.aKq();
        dkh.c(0, this.getClass().getName(), "addEffect() : Adding effect!");
        lip lip2 = (lip)this.fx.g(4117);
        lip2.hD(bvd.cVT);
        lip2.l(bvd.cVT);
        lip2.setDuration(-2.0);
        lip2.setTargetPosition(new SFVector3(this.fcT.getOffset()));
        lip2.ab(n2);
        lip2.c(this.fcV);
        lip2.s(this.cBI.getGUID());
        this.fx.a(lip2);
        try {
            Thread.sleep(100L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        this.azF();
        SFGUID sFGUID = this.fx.aVD();
        if (sFGUID != null) {
            this.azH();
            act.agq = SFWorldbuilderGlobals$WorldbuilderModes.ATTACHPOINT_EDIT;
            act.aha = this.amx;
            act.ahb = this.AttachPointRelationGUID;
            act.ahc = this.cBI.getPosition();
        } else {
            JOptionPane.showInternalMessageDialog(this, "An Attachable Object Must be selected!", "Error: No Attachable Object", 0);
        }
    }

    private void azJ() {
        if (this.fcV == null) {
            return;
        }
        aon aon2 = (aon)this.fx.g(1027);
        aon2.hD(this.fcV);
        aon2.l(bvd.cVT);
        aon2.eE(aon.aMk);
        this.fx.a(aon2);
        this.fcV = null;
    }

    static /* synthetic */ void a(ebg ebg2, ActionEvent actionEvent) {
        ebg2.bx(actionEvent);
    }

    static /* synthetic */ void b(ebg ebg2, ActionEvent actionEvent) {
        ebg2.bw(actionEvent);
    }

    static /* synthetic */ void c(ebg ebg2, ActionEvent actionEvent) {
        ebg2.by(actionEvent);
    }

    static /* synthetic */ void d(ebg ebg2, ActionEvent actionEvent) {
        ebg2.bv(actionEvent);
    }

    static /* synthetic */ lke a(ebg ebg2) {
        return ebg2.fdh;
    }

    static /* synthetic */ void a(ebg ebg2, float f2) {
        ebg2.fn(f2);
    }

    static /* synthetic */ lke b(ebg ebg2) {
        return ebg2.fdg;
    }

    static /* synthetic */ void b(ebg ebg2, float f2) {
        ebg2.fm(f2);
    }

    static /* synthetic */ eyb c(ebg ebg2) {
        return ebg2.fcT;
    }

    static /* synthetic */ JComboBox d(ebg ebg2) {
        return ebg2.fcZ;
    }

    static /* synthetic */ JComboBox e(ebg ebg2) {
        return ebg2.fcX;
    }
}

