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

public class hnn
extends dqj {
    private frh fx;
    private hsb irC;
    private igg irD;
    private gzz irE = new gzz("Name", "");
    private ahb irF;
    private ahb irG;
    private dwq irH;
    private jbi irI = null;
    private Dimension aks = new Dimension(650, 550);
    private lke irJ;
    private lke irK;
    private lke irL;
    private float cpL = 0.0f;
    private float cpM = 5.0f;
    private ijv irM;
    private ahb irN;
    private dwq irO;
    private dwq irP;
    private gzz irQ = new gzz("Relative Speed Multiplier", "n/a");
    private gzz irR = new gzz("Relative Position Multiplier", "n/a");

    public hnn(frh frh2, String string, igg igg2, hsb hsb2) {
        this.fx = frh2;
        this.setTitle("| " + string + "| Transition dialog.");
        this.setPreferredSize(this.aks);
        this.setMinimumSize(this.aks);
        this.setClosable(true);
        this.irI = new jbi(this);
        this.irD = igg2;
        this.irC = hsb2;
        assert (this.irC != null) : "AnimationTransition is null!";
        JPanel jPanel = new JPanel(new FlowLayout());
        JPanel jPanel2 = new JPanel(new FlowLayout());
        JPanel jPanel3 = new JPanel(new FlowLayout());
        JPanel jPanel4 = new JPanel(new FlowLayout());
        jPanel.setPreferredSize(new Dimension(this.aks.width - 25, 100));
        Object[] objectArray = byg.Zp();
        Arrays.sort(objectArray);
        String string2 = byg.ku(this.irC.bux());
        assert (string2 != null);
        this.irF = new ahb("From State", objectArray, string2);
        jPanel.add(this.irF);
        string2 = byg.ku(this.irC.buy());
        assert (string2 != null);
        this.irG = new ahb("To State", objectArray, string2);
        jPanel.add(this.irG);
        this.irE.k(this.irC.getName());
        jPanel.add(this.irE);
        this.irH = new dwq("Reversable Transition", this.irC.buz());
        this.irH.setToolTipText("This Transition can be used for blending from the ToSetID to the FromSetID also, if checked");
        jPanel.add(this.irH);
        jPanel2.add(this.btE());
        this.ezQ.add((Component)jPanel, "North");
        this.ezQ.add((Component)jPanel2, "Center");
        this.ezQ.add((Component)jPanel3, "South");
        this.ezQ.add((Component)jPanel4, "West");
        this.pack();
    }

    @Override
    protected void qx() {
        int n2;
        Object object;
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDialog", "ApplyChanges() : Applying Changes");
        boolean bl2 = false;
        if (this.irF.hasChanged() && (object = this.irF.getSelectedItem()) != null) {
            this.irD.bDZ().c(this.irC);
            n2 = byg.eL((String)object);
            this.irC.At(n2 &= 0xFFFF);
            dkh.c(0, this.getClass().getName(), "FromBox changed to " + n2);
            bl2 = true;
        }
        if (this.irG.hasChanged() && (object = this.irG.getSelectedItem()) != null) {
            if (!bl2) {
                this.irD.bDZ().c(this.irC);
            }
            n2 = byg.eL((String)object);
            this.irC.Au(n2 &= 0xFFFF);
            dkh.c(0, this.getClass().getName(), "ToBox changed to " + n2);
            bl2 = true;
        }
        if (bl2) {
            this.irD.bDZ().b(this.irC);
        }
        if (this.irE.hasChanged()) {
            this.irC.setName(this.irE.ait());
        }
        if (this.irH.hasChanged()) {
            this.irC.ly(this.irH.awL());
        }
        if (this.irR.hasChanged()) {
            this.irC.am(Double.parseDouble(this.irR.ait()));
        }
        if (this.irQ.hasChanged()) {
            this.irC.al(Double.parseDouble(this.irQ.ait()));
        }
        if (this.irN.hasChanged()) {
            int n3 = this.irN.getSelectedIndex();
            switch (n3) {
                case 0: {
                    this.irC.pB(0);
                    break;
                }
                case 1: {
                    this.irC.pB(1);
                    break;
                }
                default: {
                    dkh.c(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "ApplyChanges() : Error. Index [" + n3 + "] does not exist!");
                }
            }
        }
    }

    private JPanel btE() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setPreferredSize(new Dimension(this.aks.width - 20, 320));
        jPanel.setBorder(BorderFactory.createTitledBorder("Global Changes"));
        int n2 = 0;
        switch (this.irC.axv()) {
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
        jPanel.add(this.irN);
        this.irJ = new lke("Duration", this.cpL, this.cpM, (float)this.irC.axw(), 2);
        this.irJ.a(new ilw(this));
        jPanel.add(this.irJ);
        this.irK = new lke("Delay (secs)", this.cpL, this.cpM, (float)this.irC.axx(), 2);
        this.irK.a(new ilu(this));
        jPanel.add(this.irK);
        this.irL = new lke("StartPoint (secs)", this.cpL, this.cpM, (float)this.irC.axy(), 2);
        this.irL.a(new ilo(this));
        jPanel.add(this.irL);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.setBorder(BorderFactory.createTitledBorder("Relative stuff"));
        jPanel2.setPreferredSize(new Dimension(480, 130));
        JPanel jPanel3 = new JPanel();
        jPanel3.setBorder(BorderFactory.createEtchedBorder());
        this.irO = new dwq("Use Relative Speed Multiplier", this.irC.axz());
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelSpeed =" + this.irC.axz());
        this.irQ.setEnabled(this.irO.awL());
        this.irO.addChangeListener(new ilp(this));
        jPanel3.add(this.irO);
        this.irQ.k(Double.toString(this.irC.axB()));
        jPanel3.add(this.irQ);
        jPanel2.add(jPanel3);
        JPanel jPanel4 = new JPanel();
        jPanel4.setBorder(BorderFactory.createEtchedBorder());
        this.irP = new dwq("Use Relative Position Multiplier", this.irC.axA());
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTransitionDataDialog", "SFAnimationTransitionDataDialog() : RelPos=" + this.irC.axA());
        this.irR.setEnabled(this.irP.awL());
        this.irP.addChangeListener(new ilq(this));
        jPanel4.add(this.irP);
        this.irR.k(Double.toString(this.irC.axC()));
        jPanel4.add(this.irR);
        jPanel2.add(jPanel4);
        jPanel.add(jPanel2);
        return jPanel;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hj(float f2) {
        hsb hsb2 = this.irC;
        synchronized (hsb2) {
            this.irC.aj(f2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hk(float f2) {
        hsb hsb2 = this.irC;
        synchronized (hsb2) {
            this.irC.ai(f2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void hl(float f2) {
        hsb hsb2 = this.irC;
        synchronized (hsb2) {
            this.irC.ak(f2);
        }
    }

    static /* synthetic */ lke a(hnn hnn2) {
        return hnn2.irJ;
    }

    static /* synthetic */ void a(hnn hnn2, float f2) {
        hnn2.hk(f2);
    }

    static /* synthetic */ lke b(hnn hnn2) {
        return hnn2.irK;
    }

    static /* synthetic */ void b(hnn hnn2, float f2) {
        hnn2.hj(f2);
    }

    static /* synthetic */ lke c(hnn hnn2) {
        return hnn2.irL;
    }

    static /* synthetic */ void c(hnn hnn2, float f2) {
        hnn2.hl(f2);
    }

    static /* synthetic */ dwq d(hnn hnn2) {
        return hnn2.irO;
    }

    static /* synthetic */ hsb e(hnn hnn2) {
        return hnn2.irC;
    }

    static /* synthetic */ dwq f(hnn hnn2) {
        return hnn2.irP;
    }

    static /* synthetic */ gzz g(hnn hnn2) {
        return hnn2.irQ;
    }

    static /* synthetic */ gzz h(hnn hnn2) {
        return hnn2.irR;
    }
}

