// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JPanel;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;

public class ogr
extends nzd {
    private SFAnimatedMeshObjectClient bxct;
    nnn bxcu;
    nzt bxcv;
    nzt bxcw;
    nzt bxcx;
    private float bwsb = 0.0f;
    private float bwsc = 5.0f;
    private Dimension bwry = new Dimension(500, 450);
    private nno ply;
    private nwf bxcy;
    nyc bxcz;
    nyc bxda;
    nym bxdb = new nym("Relative Speed Multiplier", "n/a");
    nym bxdc = new nym("Relative Position Multiplier", "n/a");

    public ogr(nvt nvt2, String string, nnn nnn2, SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient) {
        this.setTitle("| " + string + "| Transition Data dialog.");
        this.setPreferredSize(this.bwry);
        this.setMinimumSize(this.bwry);
        this.setClosable(true);
        this.bxct = sFAnimatedMeshObjectClient;
        this.bxcu = nnn2;
        JPanel jPanel = new JPanel(new FlowLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.bxcv = new nzt("Duration", this.bwsb, this.bwsc, (float)this.bxcu.spt(), 2);
        this.bxcv.aab(new ogs(this));
        jPanel2.add(this.bxcv);
        this.bxcw = new nzt("Delay (secs)", this.bwsb, this.bwsc, (float)this.bxcu.sps(), 2);
        this.bxcw.aab(new ogt(this));
        jPanel2.add(this.bxcw);
        this.bxcx = new nzt("StartPoint (secs)", this.bwsb, this.bwsc, (float)this.bxcu.spp(), 2);
        this.bxcx.aab(new ogu(this));
        jPanel2.add(this.bxcx);
        int n = 0;
        switch (this.bxcu.spu()) {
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
        jPanel2.add(this.bxcy);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.setBorder(BorderFactory.createTitledBorder("Relative stuff"));
        jPanel4.setPreferredSize(new Dimension(480, 150));
        JPanel jPanel5 = new JPanel();
        jPanel5.setBorder(BorderFactory.createEtchedBorder());
        this.bxcz = new nyc("Use Relative Speed Multiplier", this.bxcu.spw());
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelSpeed =" + this.bxcu.spw());
        this.bxdb.setEnabled(this.bxcz.tfp());
        this.bxcz.aaa(new ogv(this));
        jPanel5.add(this.bxcz);
        this.bxdb.bvb(Double.toString(this.bxcu.spr()));
        jPanel5.add(this.bxdb);
        jPanel4.add(jPanel5);
        JPanel jPanel6 = new JPanel();
        jPanel6.setBorder(BorderFactory.createEtchedBorder());
        this.bxda = new nyc("Use Relative Position Multiplier", this.bxcu.spv());
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelPos=" + this.bxcu.spv());
        this.bxdc.setEnabled(this.bxda.tfp());
        this.bxda.aaa(new ogw(this));
        jPanel6.add(this.bxda);
        this.bxdc.bvb(Double.toString(this.bxcu.spq()));
        jPanel6.add(this.bxdc);
        jPanel4.add(jPanel6);
        jPanel2.add(jPanel4);
        this.bwhv.add((Component)jPanel, "North");
        this.bwhv.add((Component)jPanel2, "Center");
        this.bwhv.add((Component)jPanel3, "South");
        this.pack();
    }

    @Override
    protected void tgg() {
        nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Applying Changes");
        if (this.bxdc.nbh()) {
            this.bxcu.ajg(Double.parseDouble(this.bxdc.ter()));
        }
        if (this.bxdb.nbh()) {
            this.bxcu.ajh(Double.parseDouble(this.bxdb.ter()));
        }
        if (this.bxcy.nbh()) {
            int n = this.bxcy.nlf();
            switch (n) {
                case 0: {
                    this.bxcu.dzq(0);
                    break;
                }
                case 1: {
                    this.bxcu.dzq(1);
                    break;
                }
                default: {
                    nhv.aav(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Error. Index [" + n + "] does not exist!");
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void baa(float f) {
        nnn nnn2 = this.bxcu;
        synchronized (nnn2) {
            this.bxcu.aji(f);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bab(float f) {
        nnn nnn2 = this.bxcu;
        synchronized (nnn2) {
            this.bxcu.ajj(f);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void bac(float f) {
        nnn nnn2 = this.bxcu;
        synchronized (nnn2) {
            this.bxcu.ajf(f);
        }
    }
}

