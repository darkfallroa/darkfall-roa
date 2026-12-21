// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.Box;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class ayl
extends dqj {
    private frh fx = null;
    private Dimension dP = new Dimension(420, 550);
    private esk bpM;
    private lke bpN;
    private lhb bpO;
    private lza bpP;
    private lke bpQ;
    private lhb bpR;
    private lza bpS;
    private lke bpT;
    private lhb bpU;
    private lza bpV;
    private lke bpW;
    private lhb bpX;
    private lza bpY;
    private lke bpZ;
    private lhb bqa;
    private lza bqb;
    private lke bqc;

    public ayl(esk esk2) {
        super(false);
        this.bpM = esk2;
        this.setTitle("Light Manager Setup Dialog");
        this.bX();
        this.setPreferredSize(this.dP);
        this.setMinimumSize(this.dP);
        this.setMaximumSize(this.dP);
        this.setMaximizable(false);
        this.setClosable(true);
        this.pack();
    }

    private void bX() {
        Box box2 = Box.createVerticalBox();
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.bpN = new lke("Lerp Frequency", 0.0f, 50.0f, this.bpM.getLerpFrequency(), 2, false);
        this.bpN.a(new qm(this));
        jPanel.add(this.bpN);
        this.bpP = new lza(this.bpM.ady().getColor(), "Choose Global Color 0");
        this.bpP.getColorSelectionModel().addChangeListener(new qr(this));
        this.bpO = new lhb(this, this.bpP, "Color 0", this.bpM.ady().getColor(), false);
        jPanel.add(this.bpO);
        this.bpQ = new lke("Color0 Power", 0.0f, 1.0f, this.bpM.ady().a, 2, false);
        this.bpQ.a(new qn(this));
        jPanel.add(this.bpQ);
        this.bpS = new lza(this.bpM.adz().getColor(), "Choose Global Color 1");
        this.bpS.getColorSelectionModel().addChangeListener(new qh(this));
        this.bpR = new lhb(this, this.bpS, "Color 1", this.bpM.adz().getColor(), false);
        jPanel.add(this.bpR);
        this.bpT = new lke("Color1 Power", 0.0f, 1.0f, this.bpM.adz().a, 2, false);
        this.bpT.a(new qg(this));
        jPanel.add(this.bpT);
        this.bpV = new lza(this.bpM.adA().getColor(), "Choose Global Color 2");
        this.bpV.getColorSelectionModel().addChangeListener(new qj(this));
        this.bpU = new lhb(this, this.bpV, "Color 2", this.bpM.adA().getColor(), false);
        jPanel.add(this.bpU);
        this.bpW = new lke("Color2 Power", 0.0f, 1.0f, this.bpM.adA().a, 2, false);
        this.bpW.a(new qi(this));
        jPanel.add(this.bpW);
        this.bpY = new lza(this.bpM.adC().getColor(), "Choose Global LerpColor End");
        this.bpY.getColorSelectionModel().addChangeListener(new qx(this));
        this.bpX = new lhb(this, this.bpY, "LerpColor End", this.bpM.adC().getColor(), false);
        jPanel.add(this.bpX);
        this.bpZ = new lke("LerpColor End Power", 0.0f, 1.0f, this.bpM.adC().a, 2, false);
        this.bpZ.a(new qv(this));
        jPanel.add(this.bpZ);
        this.bqb = new lza(this.bpM.adB().getColor(), "Choose Global LerpColor Start");
        this.bqb.getColorSelectionModel().addChangeListener(new juw(this));
        this.bqa = new lhb(this, this.bqb, "LerpColor Start", this.bpM.adB().getColor(), false);
        jPanel.add(this.bqa);
        this.bqc = new lke("LerpColor Start Power", 0.0f, 1.0f, this.bpM.adB().a, 2, false);
        this.bqc.a(new jtu(this));
        jPanel.add(this.bqc);
        this.ezQ.add(jPanel);
    }

    private void bM(float f2) {
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.setLerpFrequency(f2);
        cgj2.lr(cgj.dCW);
        this.fx.a(cgj2);
    }

    private void j(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.bpQ.getValue());
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.v(sFColorRGBA);
        cgj2.lr(cgj.dCR);
        this.fx.a(cgj2);
    }

    private void bN(float f2) {
        Color color = this.bpO.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color.getRed(), color.getGreen(), color.getBlue(), f2);
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.v(sFColorRGBA);
        cgj2.lr(cgj.dCR);
        this.fx.a(cgj2);
    }

    private void k(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.bpT.getValue());
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.w(sFColorRGBA);
        cgj2.lr(cgj.dCS);
        this.fx.a(cgj2);
    }

    private void bO(float f2) {
        Color color = this.bpR.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color.getRed(), color.getGreen(), color.getBlue(), f2);
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.w(sFColorRGBA);
        cgj2.lr(cgj.dCS);
        this.fx.a(cgj2);
    }

    private void l(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.bpW.getValue());
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.x(sFColorRGBA);
        cgj2.lr(cgj.dCT);
        this.fx.a(cgj2);
    }

    private void bP(float f2) {
        Color color = this.bpU.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color.getRed(), color.getGreen(), color.getBlue(), f2);
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.x(sFColorRGBA);
        cgj2.lr(cgj.dCT);
        this.fx.a(cgj2);
    }

    private void m(SFColorRGBA sFColorRGBA) {
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.z(sFColorRGBA);
        cgj2.lr(cgj.dCV);
        this.fx.a(cgj2);
    }

    private void bQ(float f2) {
        Color color = this.bpX.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color.getRed(), color.getGreen(), color.getBlue(), f2);
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.z(sFColorRGBA);
        cgj2.lr(cgj.dCV);
        this.fx.a(cgj2);
    }

    private void n(SFColorRGBA sFColorRGBA) {
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.y(sFColorRGBA);
        cgj2.lr(cgj.dCU);
        this.fx.a(cgj2);
    }

    private void bR(float f2) {
        Color color = this.bqa.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA(color.getRed(), color.getGreen(), color.getBlue(), f2);
        cgj cgj2 = (cgj)this.fx.g(1539);
        cgj2.hD(this.bpM.getGUID());
        cgj2.l(bvd.cVT);
        cgj2.y(sFColorRGBA);
        cgj2.lr(cgj.dCU);
        this.fx.a(cgj2);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ lke a(ayl ayl2) {
        return ayl2.bpN;
    }

    static /* synthetic */ void a(ayl ayl2, float f2) {
        ayl2.bM(f2);
    }

    static /* synthetic */ lza b(ayl ayl2) {
        return ayl2.bpP;
    }

    static /* synthetic */ void a(ayl ayl2, SFColorRGBA sFColorRGBA) {
        ayl2.j(sFColorRGBA);
    }

    static /* synthetic */ lhb c(ayl ayl2) {
        return ayl2.bpO;
    }

    static /* synthetic */ lke d(ayl ayl2) {
        return ayl2.bpQ;
    }

    static /* synthetic */ void b(ayl ayl2, float f2) {
        ayl2.bN(f2);
    }

    static /* synthetic */ lza e(ayl ayl2) {
        return ayl2.bpS;
    }

    static /* synthetic */ void b(ayl ayl2, SFColorRGBA sFColorRGBA) {
        ayl2.k(sFColorRGBA);
    }

    static /* synthetic */ lhb f(ayl ayl2) {
        return ayl2.bpR;
    }

    static /* synthetic */ lke g(ayl ayl2) {
        return ayl2.bpT;
    }

    static /* synthetic */ void c(ayl ayl2, float f2) {
        ayl2.bO(f2);
    }

    static /* synthetic */ lza h(ayl ayl2) {
        return ayl2.bpV;
    }

    static /* synthetic */ void c(ayl ayl2, SFColorRGBA sFColorRGBA) {
        ayl2.l(sFColorRGBA);
    }

    static /* synthetic */ lhb i(ayl ayl2) {
        return ayl2.bpU;
    }

    static /* synthetic */ lke j(ayl ayl2) {
        return ayl2.bpW;
    }

    static /* synthetic */ void d(ayl ayl2, float f2) {
        ayl2.bP(f2);
    }

    static /* synthetic */ lza k(ayl ayl2) {
        return ayl2.bpY;
    }

    static /* synthetic */ void d(ayl ayl2, SFColorRGBA sFColorRGBA) {
        ayl2.m(sFColorRGBA);
    }

    static /* synthetic */ lhb l(ayl ayl2) {
        return ayl2.bpX;
    }

    static /* synthetic */ lke m(ayl ayl2) {
        return ayl2.bpZ;
    }

    static /* synthetic */ void e(ayl ayl2, float f2) {
        ayl2.bQ(f2);
    }

    static /* synthetic */ lza n(ayl ayl2) {
        return ayl2.bqb;
    }

    static /* synthetic */ void e(ayl ayl2, SFColorRGBA sFColorRGBA) {
        ayl2.n(sFColorRGBA);
    }

    static /* synthetic */ lhb o(ayl ayl2) {
        return ayl2.bqa;
    }

    static /* synthetic */ lke p(ayl ayl2) {
        return ayl2.bqc;
    }

    static /* synthetic */ void f(ayl ayl2, float f2) {
        ayl2.bR(f2);
    }
}

