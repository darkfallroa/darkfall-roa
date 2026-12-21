// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JPanel;

public class adu
extends dqj {
    private frh fx = null;
    dpe alW = null;
    private lke alX = null;
    private lke alY = null;
    private lke alZ = null;
    private lke ama = null;
    private jzu amb = null;

    public adu(dpe dpe2) {
        assert (dpe2 != null) : "Wind cannot be null!";
        this.alW = dpe2;
        this.setTitle("Wind Properties");
        this.setSize(550, 400);
        this.setClosable(true);
        this.qw();
    }

    private void qw() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.alX = new lke("Turbidity", 0.0f, 1.0f, this.alW.asd(), 2);
        this.alX.a(new hid(this));
        jPanel.add(this.alX);
        this.alZ = new lke("Speed", 0.0f, 1.0f, this.alW.getSpeed(), 2);
        this.alZ.a(new hic(this));
        jPanel.add(this.alZ);
        this.alY = new lke("GustSpeed", 0.0f, 1.0f, this.alW.ase(), 2);
        this.alY.a(new hig(this));
        jPanel.add(this.alY);
        this.ama = new lke("Strength", 0.0f, 1.0f, this.alW.oL(), 2);
        this.ama.a(new hie(this));
        jPanel.add(this.ama);
        this.amb = new jzu("Direction", this.alW.am());
        jPanel.add(this.amb);
        this.ezQ.add(jPanel);
    }

    private void aK(float f2) {
        hqp hqp2 = (hqp)this.fx.g(1798);
        hqp2.oQ(2);
        hqp2.hD(this.alW.getGUID());
        hqp2.l(bvd.cVT);
        hqp2.eY(f2);
        this.fx.a(hqp2);
    }

    private void aL(float f2) {
        hqp hqp2 = (hqp)this.fx.g(1798);
        hqp2.oQ(16);
        hqp2.hD(this.alW.getGUID());
        hqp2.l(bvd.cVT);
        hqp2.eZ(f2);
        this.fx.a(hqp2);
    }

    private void aM(float f2) {
        hqp hqp2 = (hqp)this.fx.g(1798);
        hqp2.oQ(4);
        hqp2.hD(this.alW.getGUID());
        hqp2.l(bvd.cVT);
        hqp2.an(f2);
        this.fx.a(hqp2);
    }

    private void aN(float f2) {
        hqp hqp2 = (hqp)this.fx.g(1798);
        hqp2.oQ(32);
        hqp2.hD(this.alW.getGUID());
        hqp2.l(bvd.cVT);
        hqp2.setSpeed(f2);
        this.fx.a(hqp2);
    }

    @Override
    protected void qx() {
        hqp hqp2 = (hqp)this.fx.g(1798);
        hqp2.hD(this.alW.getGUID());
        hqp2.l(bvd.cVT);
        if (this.amb.hasChanged()) {
            hqp2.oQ(8);
            hqp2.Y(this.amb.aaq());
        }
        if (hqp2.avO() != 0) {
            this.fx.a(hqp2);
        }
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    static /* synthetic */ lke a(adu adu2) {
        return adu2.alX;
    }

    static /* synthetic */ void a(adu adu2, float f2) {
        adu2.aK(f2);
    }

    static /* synthetic */ lke b(adu adu2) {
        return adu2.alZ;
    }

    static /* synthetic */ void b(adu adu2, float f2) {
        adu2.aN(f2);
    }

    static /* synthetic */ lke c(adu adu2) {
        return adu2.alY;
    }

    static /* synthetic */ void c(adu adu2, float f2) {
        adu2.aL(f2);
    }

    static /* synthetic */ lke d(adu adu2) {
        return adu2.ama;
    }

    static /* synthetic */ void d(adu adu2, float f2) {
        adu2.aM(f2);
    }
}

