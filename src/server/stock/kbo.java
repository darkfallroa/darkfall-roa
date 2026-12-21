// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JPanel;

public class kbo
extends dqj {
    private igg irD;
    private hsb jYO;
    private lke irJ;
    private lke irK;
    private lke irL;
    private float cpL = 0.0f;
    private float cpM = 5.0f;
    private Dimension cnB = new Dimension(500, 450);
    private ijv irM;
    private ahb irN;
    private dwq irO;
    private dwq irP;
    private gzz irQ = new gzz("Relative Speed Multiplier", "n/a");
    private gzz irR = new gzz("Relative Position Multiplier", "n/a");

    public kbo(frh frh2, String string, hsb hsb2, igg igg2) {
        this.setTitle("| " + string + "| Transition Data dialog.");
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        this.irD = igg2;
        this.jYO = hsb2;
        JPanel jPanel = new JPanel(new FlowLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout(2));
        JPanel jPanel3 = new JPanel(new FlowLayout());
        this.irJ = new lke("Duration", this.cpL, this.cpM, (float)this.jYO.axw(), 2);
        this.irJ.a(new lwu(this));
        jPanel2.add(this.irJ);
        this.irK = new lke("Delay (secs)", this.cpL, this.cpM, (float)this.jYO.axx(), 2);
        this.irK.a(new lwv(this));
        jPanel2.add(this.irK);
        this.irL = new lke("StartPoint (secs)", this.cpL, this.cpM, (float)this.jYO.axy(), 2);
        this.irL.a(new lws(this));
        jPanel2.add(this.irL);
        int n2 = 0;
        switch (this.jYO.axv()) {
            case 0: {
                n2 = 0;
                break;
            }
            case 1: {
                n2 = 1;
                break;
            }
            default: {
                n2 = 0;
            }
        }
        this.irN = new ahb("Transition Type:", (Object[])new String[]{"Linear", "Spline"}, n2);
        jPanel2.add(this.irN);
        JPanel jPanel4 = new JPanel(new FlowLayout(0));
        jPanel4.setBorder(BorderFactory.createTitledBorder("Relative stuff"));
        jPanel4.setPreferredSize(new Dimension(480, 150));
        JPanel jPanel5 = new JPanel();
        jPanel5.setBorder(BorderFactory.createEtchedBorder());
        this.irO = new dwq("Use Relative Speed Multiplier", this.jYO.axz());
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelSpeed =" + this.jYO.axz());
        this.irQ.setEnabled(this.irO.awL());
        this.irO.addChangeListener(new lwt(this));
        jPanel5.add(this.irO);
        this.irQ.k(Double.toString(this.jYO.axB()));
        jPanel5.add(this.irQ);
        jPanel4.add(jPanel5);
        JPanel jPanel6 = new JPanel();
        jPanel6.setBorder(BorderFactory.createEtchedBorder());
        this.irP = new dwq("Use Relative Position Multiplier", this.jYO.axA());
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelPos=" + this.jYO.axA());
        this.irR.setEnabled(this.irP.awL());
        this.irP.addChangeListener(new lwr(this));
        jPanel6.add(this.irP);
        this.irR.k(Double.toString(this.jYO.axC()));
        jPanel6.add(this.irR);
        jPanel4.add(jPanel6);
        jPanel2.add(jPanel4);
        this.ezQ.add((Component)jPanel, "North");
        this.ezQ.add((Component)jPanel2, "Center");
        this.ezQ.add((Component)jPanel3, "South");
        this.pack();
    }

    @Override
    protected void qx() {
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Applying Changes");
        if (this.irR.hasChanged()) {
            this.jYO.am(Double.parseDouble(this.irR.ait()));
        }
        if (this.irQ.hasChanged()) {
            this.jYO.al(Double.parseDouble(this.irQ.ait()));
        }
        if (this.irN.hasChanged()) {
            int n2 = this.irN.getSelectedIndex();
            switch (n2) {
                case 0: {
                    this.jYO.pB(0);
                    break;
                }
                case 1: {
                    this.jYO.pB(1);
                    break;
                }
                default: {
                    dkh.c(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Error. Index [" + n2 + "] does not exist!");
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hj(float f2) {
        hsb hsb2 = this.jYO;
        synchronized (hsb2) {
            this.jYO.aj(f2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hk(float f2) {
        hsb hsb2 = this.jYO;
        synchronized (hsb2) {
            this.jYO.ai(f2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hl(float f2) {
        hsb hsb2 = this.jYO;
        synchronized (hsb2) {
            this.jYO.ak(f2);
        }
    }

    static /* synthetic */ lke a(kbo kbo2) {
        return kbo2.irJ;
    }

    static /* synthetic */ void a(kbo kbo2, float f2) {
        kbo2.hk(f2);
    }

    static /* synthetic */ lke b(kbo kbo2) {
        return kbo2.irK;
    }

    static /* synthetic */ void b(kbo kbo2, float f2) {
        kbo2.hj(f2);
    }

    static /* synthetic */ lke c(kbo kbo2) {
        return kbo2.irL;
    }

    static /* synthetic */ void c(kbo kbo2, float f2) {
        kbo2.hl(f2);
    }

    static /* synthetic */ dwq d(kbo kbo2) {
        return kbo2.irO;
    }

    static /* synthetic */ hsb e(kbo kbo2) {
        return kbo2.jYO;
    }

    static /* synthetic */ dwq f(kbo kbo2) {
        return kbo2.irP;
    }

    static /* synthetic */ gzz g(kbo kbo2) {
        return kbo2.irQ;
    }

    static /* synthetic */ gzz h(kbo kbo2) {
        return kbo2.irR;
    }
}

