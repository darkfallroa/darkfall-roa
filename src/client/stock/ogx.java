// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class ogx
extends nzd {
    private nvt bwdk;
    nnn afri;
    private SFAnimatedMeshObjectClient bxct;
    private nym bxdi = new nym("Name", "");
    private nwf bxdj;
    private nwf bxdk;
    private nyc bxdl;
    private ohd bxdm = null;
    private Dimension bwbt = new Dimension(650, 550);
    nzt bxcv;
    nzt bxcw;
    nzt bxcx;
    private float bwsb = 0.0f;
    private float bwsc = 5.0f;
    private nno ply;
    private nwf bxcy;
    nyc bxcz;
    nyc bxda;
    nym bxdb = new nym("Relative Speed Multiplier", "n/a");
    nym bxdc = new nym("Relative Position Multiplier", "n/a");

    public ogx(nvt nvt2, String string, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient, nnn nnn2) {
        this.bwdk = nvt2;
        this.setTitle("| " + string + "| Transition dialog.");
        this.setPreferredSize(this.bwbt);
        this.setMinimumSize(this.bwbt);
        this.setClosable(true);
        this.bxdm = new ohd(this);
        this.bxct = sFAnimatedMeshObjectClient;
        this.afri = nnn2;
        assert (this.afri != null) : "AnimationTransition is null!";
        JPanel jPanel = new JPanel(new FlowLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JPanel jPanel4 = new JPanel(new FlowLayout());
        jPanel.setPreferredSize(new Dimension(this.bwbt.width - 25, 100));
        Object[] objectArray = nnk.soy();
        Arrays.sort(objectArray);
        String string2 = nnk.dzk(this.afri.spm());
        assert (string2 != null);
        this.bxdj = new nwf("From State", objectArray, string2);
        jPanel.add(this.bxdj);
        string2 = nnk.dzk(this.afri.spn());
        assert (string2 != null);
        this.bxdk = new nwf("To State", objectArray, string2);
        jPanel.add(this.bxdk);
        this.bxdi.bvb(this.afri.getName());
        jPanel.add(this.bxdi);
        this.bxdl = new nyc("Reversable Transition", this.afri.spo());
        this.bxdl.setToolTipText("This Transition can be used for blending from the ToSetID to the FromSetID also, if checked");
        jPanel.add(this.bxdl);
        jPanel2.add(this.tkg());
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)jPanel2, "Center");
        this.bwhv.add((Component)jPanel3, "South");
        this.bwhv.add((Component)jPanel4, "West");
        this.pack();
    }

    @Override
    protected void tgg() {
        int n;
        Object object;
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDialog", "ApplyChanges() : Applying Changes");
        boolean bl = false;
        if (this.bxdj.nbh() && (object = this.bxdj.prk()) != null) {
            this.bxct.gci().aac(this.afri);
            n = nnk.btt((String)object);
            this.afri.dzo(n &= 0xFFFF);
            nhv.aav(0, this.getClass().getName(), "FromBox changed to " + n);
            bl = true;
        }
        if (this.bxdk.nbh() && (object = this.bxdk.prk()) != null) {
            if (!bl) {
                this.bxct.gci().aac(this.afri);
            }
            n = nnk.btt((String)object);
            this.afri.dzp(n &= 0xFFFF);
            nhv.aav(0, this.getClass().getName(), "ToBox changed to " + n);
            bl = true;
        }
        if (bl) {
            this.bxct.gci().aab(this.afri);
        }
        if (this.bxdi.nbh()) {
            this.afri.setName(this.bxdi.ter());
        }
        if (this.bxdl.nbh()) {
            this.afri.bpy(this.bxdl.tfp());
        }
        if (this.bxdc.nbh()) {
            this.afri.ajg(Double.parseDouble(this.bxdc.ter()));
        }
        if (this.bxdb.nbh()) {
            this.afri.ajh(Double.parseDouble(this.bxdb.ter()));
        }
        if (this.bxcy.nbh()) {
            int n2 = this.bxcy.nlf();
            switch (n2) {
                case 0: {
                    this.afri.dzq(0);
                    break;
                }
                case 1: {
                    this.afri.dzq(1);
                    break;
                }
                default: {
                    nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Error. Index [" + n2 + "] does not exist!");
                }
            }
        }
    }

    private JPanel tkg() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setPreferredSize(new Dimension(this.bwbt.width - 20, 320));
        jPanel.setBorder(BorderFactory.createTitledBorder("Global Changes"));
        int n = 0;
        switch (this.afri.spu()) {
            case 0: {
                n = 0;
                break;
            }
            case 1: {
                n = 1;
                break;
            }
            default: {
                n = 0;
            }
        }
        this.bxcy = new nwf("Transition Type:", (Object[])new String[]{"Linear", "Spline"}, n);
        jPanel.add(this.bxcy);
        this.bxcv = new nzt("Duration", this.bwsb, this.bwsc, (float)this.afri.spt(), 2);
        this.bxcv.aab(new ogy(this));
        jPanel.add(this.bxcv);
        this.bxcw = new nzt("Delay (secs)", this.bwsb, this.bwsc, (float)this.afri.sps(), 2);
        this.bxcw.aab(new ogz(this));
        jPanel.add(this.bxcw);
        this.bxcx = new nzt("StartPoint (secs)", this.bwsb, this.bwsc, (float)this.afri.spp(), 2);
        this.bxcx.aab(new oha(this));
        jPanel.add(this.bxcx);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.setBorder(BorderFactory.createTitledBorder("Relative stuff"));
        jPanel2.setPreferredSize(new Dimension(480, 130));
        JPanel jPanel3 = new JPanel();
        jPanel3.setBorder(BorderFactory.createEtchedBorder());
        this.bxcz = new nyc("Use Relative Speed Multiplier", this.afri.spw());
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelSpeed =" + this.afri.spw());
        this.bxdb.setEnabled(this.bxcz.tfp());
        this.bxcz.aaa(new ohb(this));
        jPanel3.add(this.bxcz);
        this.bxdb.bvb(Double.toString(this.afri.spr()));
        jPanel3.add(this.bxdb);
        jPanel2.add(jPanel3);
        JPanel jPanel4 = new JPanel();
        jPanel4.setBorder(BorderFactory.createEtchedBorder());
        this.bxda = new nyc("Use Relative Position Multiplier", this.afri.spv());
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelPos=" + this.afri.spv());
        this.bxdc.setEnabled(this.bxda.tfp());
        this.bxda.aaa(new ohc(this));
        jPanel4.add(this.bxda);
        this.bxdc.bvb(Double.toString(this.afri.spq()));
        jPanel4.add(this.bxdc);
        jPanel2.add(jPanel4);
        jPanel.add(jPanel2);
        return jPanel;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void baa(float f) {
        nnn nnn2 = this.afri;
        synchronized (nnn2) {
            this.afri.aji(f);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bab(float f) {
        nnn nnn2 = this.afri;
        synchronized (nnn2) {
            this.afri.ajj(f);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bac(float f) {
        nnn nnn2 = this.afri;
        synchronized (nnn2) {
            this.afri.ajf(f);
        }
    }
}

