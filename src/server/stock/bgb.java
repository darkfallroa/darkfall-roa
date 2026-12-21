// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSlider;
import javax.swing.border.EtchedBorder;
import spenefett.util.SFGUID;

public class bgb
extends dqj {
    private fyc[] cpv = null;
    private SFGUID ahV = null;
    private cj[] cpw = null;
    private gzz[] cpx = null;
    private gzz[] cpy = null;
    private ahb[] cpz = null;
    private ahb[] cpA = null;
    private JSlider[] cpB = null;
    private float cpC = 100.0f;
    private int cpD = 0;
    private int cpE = 100;
    private lke[] cpF = null;
    private lke[] cpG;
    private lke cpH;
    private dwq cpI = new dwq("Lock Weights?", false);
    private Dimension cnB = new Dimension(500, 650);
    private frh fx = null;
    private String cpJ = "no title";
    private boolean cpK = true;
    private float cpL = 0.0f;
    private float cpM = 5.0f;

    public bgb(frh frh2, String string, SFGUID sFGUID, fyc[] fycArray) {
        this.cpJ = string;
        this.fx = frh2;
        this.ahV = sFGUID;
        this.cpv = fycArray;
        this.setTitle("| " + this.cpJ + "| NrOfTracks [" + this.cpv.length + "]");
        this.setPreferredSize(this.cnB);
        this.setMinimumSize(this.cnB);
        this.setClosable(true);
        int n2 = this.cpv.length;
        this.cpw = new cj[n2];
        this.cpx = new gzz[n2];
        this.cpy = new gzz[n2];
        this.cpz = new ahb[n2];
        this.cpA = new ahb[n2];
        this.cpB = new JSlider[n2];
        this.cpF = new lke[n2];
        this.cpG = new lke[n2];
        this.LO();
        Box box2 = Box.createVerticalBox();
        JScrollPane jScrollPane = new JScrollPane(box2);
        this.ezQ.add((Component)jScrollPane, "Center");
        JPanel jPanel = null;
        for (int i2 = 0; i2 < this.cpv.length; ++i2) {
            jPanel = this.a(this.cpv[i2], i2);
            box2.add(jPanel);
        }
        box2.add(this.LN());
        this.pack();
    }

    private JPanel LN() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.setPreferredSize(new Dimension(480, 100));
        jPanel.setBorder(new EtchedBorder());
        this.cpH = new lke("Global Blending", this.cpL, 1.0f, 0.0f, 2);
        this.cpH.a(new cxi(this));
        jPanel.add(this.cpH);
        jPanel.add(this.cpI);
        return jPanel;
    }

    private void LO() {
        JPanel jPanel = new JPanel(new FlowLayout());
        JLabel jLabel = new JLabel(this.cpJ);
        jPanel.add(jLabel);
        this.ezQ.add((Component)jPanel, "North");
    }

    private JPanel a(fyc fyc2, int n2) {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        jPanel.setBorder(new EtchedBorder(1, Color.white, Color.black));
        jPanel.setPreferredSize(new Dimension(480, 150));
        if (fyc2 == null) {
            dkh.c(5, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "createTrackPane() : AnimationTrack [" + n2 + "] is null!");
            return jPanel;
        }
        JPanel jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cpy[n2] = new gzz("Weight", Float.toString(fyc2.dQ()));
        jPanel2.add(this.cpy[n2]);
        this.cpB[n2] = new JSlider(this.cpD, this.cpE);
        this.cpB[n2].setValue((int)(fyc2.dQ() * this.cpC));
        this.cpB[n2].addChangeListener(new cxj(this, n2));
        jPanel2.add(this.cpB[n2]);
        jPanel.add(jPanel2);
        jPanel2 = new JPanel(new FlowLayout());
        jPanel2.setBorder(new EtchedBorder());
        this.cpF[n2] = new lke("Speed", this.cpL, this.cpM, this.cpv[n2].dP(), 2);
        this.cpF[n2].a(new cxl(this, n2));
        jPanel2.add(this.cpF[n2]);
        jPanel.add(jPanel2);
        this.cpG[n2] = new lke("Track Position (secs)", this.cpL, this.cpM, (float)fyc2.dR(), 2);
        this.cpG[n2].a(new cxn(this, n2));
        jPanel.add(this.cpG[n2]);
        this.cpw[n2] = new cj("TrackNr", Integer.toString(fyc2.dN()));
        jPanel.add(this.cpw[n2]);
        this.cpx[n2] = new gzz("SetName", fyc2.Lv());
        jPanel.add(this.cpx[n2]);
        int n3 = 0;
        if (fyc2.dO()) {
            n3 = 1;
        }
        this.cpz[n2] = new ahb("Enabled:", (Object[])new String[]{"FALSE", "TRUE"}, n3);
        jPanel.add(this.cpz[n2]);
        n3 = fyc2.dL() - 1;
        if (n3 < 0) {
            n3 = 0;
        }
        this.cpA[n2] = new ahb("Priority:", (Object[])new String[]{"LOW", "HIGH"}, n3);
        jPanel.add(this.cpA[n2]);
        return jPanel;
    }

    @Override
    protected void qx() {
        for (int i2 = 0; i2 < this.cpv.length; ++i2) {
            ezb ezb2 = (ezb)this.fx.g(7428);
            ezb2.hD(this.ahV);
            ezb2.l(bvd.cUO);
            ezb2.W(this.cpv[i2].dN());
            int n2 = 0;
            if (this.cpx[i2].hasChanged()) {
                n2 |= 0x20;
                int n3 = Integer.parseInt(this.cpx[i2].ait());
                ezb2.sd(n3);
            }
            if (this.cpz[i2].hasChanged()) {
                n2 |= 0x10;
                if (this.cpz[i2].getSelectedIndex() == 0) {
                    this.cpv[i2].o(false);
                    ezb2.o(false);
                } else {
                    this.cpv[i2].o(true);
                    ezb2.o(true);
                }
            }
            if (this.cpA[i2].hasChanged()) {
                n2 |= 1;
                if (this.cpA[i2].getSelectedIndex() == 0) {
                    this.cpv[i2].U(1);
                    ezb2.U(1);
                } else {
                    this.cpv[i2].U(2);
                    ezb2.U(2);
                }
            }
            if (n2 == 0) continue;
            ezb2.V(n2);
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationTrackPropertyDialog", "ApplyChanges() : Sending AnimationTrack Message!");
            this.fx.a(ezb2);
        }
    }

    private void a(float f2, int n2) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(8);
        ezb2.W(this.cpv[n2].dN());
        ezb2.hD(this.ahV);
        ezb2.l(bvd.cVT);
        ezb2.g(f2);
        this.fx.a(ezb2);
    }

    private void G(int n2, int n3) {
        float f2 = (float)n2 / this.cpC;
        this.cpy[n3].k(Float.toString(f2));
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(4);
        ezb2.W(this.cpv[n3].dN());
        ezb2.hD(this.ahV);
        ezb2.l(bvd.cVT);
        ezb2.C(f2);
        this.fx.a(ezb2);
        if (this.cpI.awL()) {
            for (int i2 = 0; i2 < this.cpv.length; ++i2) {
                if (i2 == n3) continue;
                if (n2 + this.cpB[i2].getValue() >= this.cpE && this.cpB[i2].getValue() != this.cpD) {
                    this.cpB[i2].setValue(this.cpE - n2);
                    float f3 = (float)this.cpB[i2].getValue() / this.cpC;
                    this.cpy[i2].k(Float.toString(f3));
                    ezb2 = (ezb)this.fx.g(7428);
                    ezb2.V(4);
                    ezb2.W(this.cpv[i2].dN());
                    ezb2.hD(this.ahV);
                    ezb2.l(bvd.cVT);
                    ezb2.C(f3);
                    this.fx.a(ezb2);
                }
                n2 += this.cpB[i2].getValue();
            }
        }
    }

    private void b(float f2, int n2) {
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(2);
        ezb2.W(this.cpv[n2].dN());
        ezb2.hD(this.ahV);
        ezb2.l(bvd.cVT);
        ezb2.B(f2);
        this.fx.a(ezb2);
    }

    private void cf(float f2) {
        dkh.c(0, "spenefett.worldbuilder.gui.component.animation.create.SFAnimationBlendingDialog", "applyGlobalBlendingSliderChanges() : GobalPrio!");
        ezb ezb2 = (ezb)this.fx.g(7428);
        ezb2.V(64);
        ezb2.W(0);
        ezb2.hD(this.ahV);
        ezb2.l(bvd.cVT);
        ezb2.C(f2);
        this.fx.a(ezb2);
    }

    static /* synthetic */ lke a(bgb bgb2) {
        return bgb2.cpH;
    }

    static /* synthetic */ void a(bgb bgb2, float f2) {
        bgb2.cf(f2);
    }

    static /* synthetic */ JSlider[] b(bgb bgb2) {
        return bgb2.cpB;
    }

    static /* synthetic */ void a(bgb bgb2, int n2, int n3) {
        bgb2.G(n2, n3);
    }

    static /* synthetic */ lke[] c(bgb bgb2) {
        return bgb2.cpF;
    }

    static /* synthetic */ void a(bgb bgb2, float f2, int n2) {
        bgb2.b(f2, n2);
    }

    static /* synthetic */ lke[] d(bgb bgb2) {
        return bgb2.cpG;
    }

    static /* synthetic */ void b(bgb bgb2, float f2, int n2) {
        bgb2.a(f2, n2);
    }
}

