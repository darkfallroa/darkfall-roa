// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class gtx
extends dqj {
    private frh fx = null;
    private lke hFM = null;
    private lke hFN = null;
    private lza hFO = null;
    private lhb hFP = null;
    private lza hFQ = null;
    private lhb hFR = null;
    private Dimension dP = new Dimension(550, 300);
    private kbh hFS = null;

    public gtx(kbh kbh2) {
        super(false);
        assert (kbh2 != null) : "Cannot show dialog for NULL Atmosphere object!";
        this.hFS = kbh2;
        this.setClosable(true);
        this.setTitle("Atmosphere Properties");
        this.setPreferredSize(this.dP);
        this.qw();
        this.pack();
    }

    public void qw() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.hFM = new lke("Cloud Cover", 0.0f, 1.0f, this.hFS.Bj(), 2);
        this.hFM.a(new cbn(this));
        jPanel.add(this.hFM);
        this.hFN = new lke("Thickness", 0.0f, 1.0f, this.hFS.Bk(), 2);
        this.hFN.a(new cbm(this));
        jPanel.add(this.hFN);
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.hFS.Bl();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.hFO = new lza(color, "Cloud Color");
        this.hFO.getColorSelectionModel().addChangeListener(new cbp(this));
        this.hFP = new lhb(this, this.hFO, "Cloud Color", color);
        jPanel.add(this.hFP);
        sFColorRGBA = this.hFS.aiO();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.hFQ = new lza(color, "Atmospherice Light");
        this.hFQ.getColorSelectionModel().addChangeListener(new cbo(this));
        this.hFR = new lhb(this, this.hFQ, "Atmospheric Light", color);
        jPanel.add(this.hFR);
        this.ezQ.add(jPanel);
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void gN(float f2) {
        cqk cqk2 = (cqk)this.fx.g(1795);
        cqk2.mf(4);
        cqk2.hD(this.hFS.getGUID());
        cqk2.l(bvd.cVT);
        cqk2.bx(f2);
        this.fx.a(cqk2);
    }

    private void gO(float f2) {
        cqk cqk2 = (cqk)this.fx.g(1795);
        cqk2.hD(this.hFS.getGUID());
        cqk2.l(bvd.cVT);
        cqk2.mf(16);
        cqk2.by(f2);
        this.fx.a(cqk2);
    }

    private void O(SFColorRGBA sFColorRGBA) {
        cqk cqk2 = (cqk)this.fx.g(1795);
        cqk2.hD(this.hFS.getGUID());
        cqk2.l(bvd.cVT);
        cqk2.mf(8);
        cqk2.f(sFColorRGBA);
        this.fx.a(cqk2);
    }

    private void P(SFColorRGBA sFColorRGBA) {
        dkh.c(0, "SFAtmospherePropertiesDialog.ApplyAtmosphericLightChange()", "CALLED");
        cqk cqk2 = (cqk)this.fx.g(1795);
        cqk2.hD(this.hFS.getGUID());
        cqk2.l(bvd.cVT);
        cqk2.mf(32);
        cqk2.E(sFColorRGBA);
        this.fx.a(cqk2);
    }

    static /* synthetic */ lke a(gtx gtx2) {
        return gtx2.hFM;
    }

    static /* synthetic */ void a(gtx gtx2, float f2) {
        gtx2.gN(f2);
    }

    static /* synthetic */ lke b(gtx gtx2) {
        return gtx2.hFN;
    }

    static /* synthetic */ void b(gtx gtx2, float f2) {
        gtx2.gO(f2);
    }

    static /* synthetic */ lza c(gtx gtx2) {
        return gtx2.hFO;
    }

    static /* synthetic */ void a(gtx gtx2, SFColorRGBA sFColorRGBA) {
        gtx2.O(sFColorRGBA);
    }

    static /* synthetic */ lhb d(gtx gtx2) {
        return gtx2.hFP;
    }

    static /* synthetic */ lza e(gtx gtx2) {
        return gtx2.hFQ;
    }

    static /* synthetic */ void b(gtx gtx2, SFColorRGBA sFColorRGBA) {
        gtx2.P(sFColorRGBA);
    }

    static /* synthetic */ lhb f(gtx gtx2) {
        return gtx2.hFR;
    }
}

