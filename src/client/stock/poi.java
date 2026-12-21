// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.FlowLayout;
import javax.swing.JPanel;

public class poi
extends nzd {
    private nvt bwdk = null;
    dvs cavr = null;
    nzt cavs = null;
    nzt cavt = null;
    nzt cavu = null;
    nzt cavv = null;
    private nyo cavw = null;

    public poi(dvs dvs2) {
        assert (dvs2 != null) : "Wind cannot be null!";
        this.cavr = dvs2;
        this.setTitle("Wind Properties");
        this.setSize(550, 400);
        this.setClosable(true);
        this.tyt();
    }

    private void tyt() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cavs = new nzt("Turbidity", 0.0f, 1.0f, this.cavr.jut(), 2);
        this.cavs.aab(new poj(this));
        jPanel.add(this.cavs);
        this.cavu = new nzt("Speed", 0.0f, 1.0f, this.cavr.getSpeed(), 2);
        this.cavu.aab(new pok(this));
        jPanel.add(this.cavu);
        this.cavt = new nzt("GustSpeed", 0.0f, 1.0f, this.cavr.juu(), 2);
        this.cavt.aab(new pol(this));
        jPanel.add(this.cavt);
        this.cavv = new nzt("Strength", 0.0f, 1.0f, this.cavr.jff(), 2);
        this.cavv.aab(new pom(this));
        jPanel.add(this.cavv);
        this.cavw = new nyo("Direction", this.cavr.jho());
        jPanel.add(this.cavw);
        this.bwhv.add(jPanel);
    }

    void bas(float f) {
        flm flm2 = (flm)this.bwdk.aac(1798);
        flm2.cnx(2);
        flm2.bfa(this.cavr.getGUID());
        flm2.aal(net.boyu);
        flm2.apt(f);
        this.bwdk.aaa(flm2);
    }

    void bat(float f) {
        flm flm2 = (flm)this.bwdk.aac(1798);
        flm2.cnx(16);
        flm2.bfa(this.cavr.getGUID());
        flm2.aal(net.boyu);
        flm2.apu(f);
        this.bwdk.aaa(flm2);
    }

    void bau(float f) {
        flm flm2 = (flm)this.bwdk.aac(1798);
        flm2.cnx(4);
        flm2.bfa(this.cavr.getGUID());
        flm2.aal(net.boyu);
        flm2.anp(f);
        this.bwdk.aaa(flm2);
    }

    void bav(float f) {
        flm flm2 = (flm)this.bwdk.aac(1798);
        flm2.cnx(32);
        flm2.bfa(this.cavr.getGUID());
        flm2.aal(net.boyu);
        flm2.setSpeed(f);
        this.bwdk.aaa(flm2);
    }

    @Override
    protected void tgg() {
        flm flm2 = (flm)this.bwdk.aac(1798);
        flm2.bfa(this.cavr.getGUID());
        flm2.aal(net.boyu);
        if (this.cavw.nbh()) {
            flm2.cnx(8);
            flm2.agl(this.cavw.lhw());
        }
        if (flm2.lbe() != 0) {
            this.bwdk.aaa(flm2);
        }
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

