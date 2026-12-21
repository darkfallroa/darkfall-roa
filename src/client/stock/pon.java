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

public class pon
extends nzd {
    private nvt bwdk = null;
    private Dimension bwny = new Dimension(420, 550);
    private dwe cawc;
    nzt cawd;
    nyi cawe;
    nwe cawf;
    nzt cawg;
    nyi cawh;
    nwe cawi;
    nzt cawj;
    nyi cawk;
    nwe cawl;
    nzt cawm;
    nyi cawn;
    nwe cawo;
    nzt cawp;
    nyi cawq;
    nwe cawr;
    nzt caws;

    public pon(dwe dwe2) {
        super(false);
        this.cawc = dwe2;
        this.setTitle("Light Manager Setup Dialog");
        this.tge();
        this.setPreferredSize(this.bwny);
        this.setMinimumSize(this.bwny);
        this.setMaximumSize(this.bwny);
        this.setMaximizable(false);
        this.setClosable(true);
        this.pack();
    }

    private void tge() {
        Box box2 = Box.createVerticalBox();
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.cawd = new nzt("Lerp Frequency", 0.0f, 50.0f, this.cawc.getLerpFrequency(), 2, false);
        this.cawd.aab(new poo(this));
        jPanel.add(this.cawd);
        this.cawf = new nwe(this.cawc.jvz().getColor(), "Choose Global Color 0");
        this.cawf.tel().addChangeListener(new por(this));
        this.cawe = new nyi(this, this.cawf, "Color 0", this.cawc.jvz().getColor(), false);
        jPanel.add(this.cawe);
        this.cawg = new nzt("Color0 Power", 0.0f, 1.0f, this.cawc.jvz().a, 2, false);
        this.cawg.aab(new pos(this));
        jPanel.add(this.cawg);
        this.cawi = new nwe(this.cawc.jwa().getColor(), "Choose Global Color 1");
        this.cawi.tel().addChangeListener(new pot(this));
        this.cawh = new nyi(this, this.cawi, "Color 1", this.cawc.jwa().getColor(), false);
        jPanel.add(this.cawh);
        this.cawj = new nzt("Color1 Power", 0.0f, 1.0f, this.cawc.jwa().a, 2, false);
        this.cawj.aab(new pou(this));
        jPanel.add(this.cawj);
        this.cawl = new nwe(this.cawc.jwb().getColor(), "Choose Global Color 2");
        this.cawl.tel().addChangeListener(new pov(this));
        this.cawk = new nyi(this, this.cawl, "Color 2", this.cawc.jwb().getColor(), false);
        jPanel.add(this.cawk);
        this.cawm = new nzt("Color2 Power", 0.0f, 1.0f, this.cawc.jwb().a, 2, false);
        this.cawm.aab(new pow(this));
        jPanel.add(this.cawm);
        this.cawo = new nwe(this.cawc.jwd().getColor(), "Choose Global LerpColor End");
        this.cawo.tel().addChangeListener(new pox(this));
        this.cawn = new nyi(this, this.cawo, "LerpColor End", this.cawc.jwd().getColor(), false);
        jPanel.add(this.cawn);
        this.cawp = new nzt("LerpColor End Power", 0.0f, 1.0f, this.cawc.jwd().a, 2, false);
        this.cawp.aab(new poy(this));
        jPanel.add(this.cawp);
        this.cawr = new nwe(this.cawc.jwc().getColor(), "Choose Global LerpColor Start");
        this.cawr.tel().addChangeListener(new pop(this));
        this.cawq = new nyi(this, this.cawr, "LerpColor Start", this.cawc.jwc().getColor(), false);
        jPanel.add(this.cawq);
        this.caws = new nzt("LerpColor Start Power", 0.0f, 1.0f, this.cawc.jwc().a, 2, false);
        this.caws.aab(new poq(this));
        jPanel.add(this.caws);
        this.bwhv.add(jPanel);
    }

    void baw(float f) {
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.setLerpFrequency(f);
        fyv2.cpr(fyv.aiod);
        this.bwdk.aaa(fyv2);
    }

    void acv(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.cawg.cod());
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aap(sFColorRGBA);
        fyv2.cpr(fyv.ainy);
        this.bwdk.aaa(fyv2);
    }

    void bax(float f) {
        Color color = this.cawe.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), f);
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aap(sFColorRGBA);
        fyv2.cpr(fyv.ainy);
        this.bwdk.aaa(fyv2);
    }

    void acw(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.cawj.cod());
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aaq(sFColorRGBA);
        fyv2.cpr(fyv.ainz);
        this.bwdk.aaa(fyv2);
    }

    void bay(float f) {
        Color color = this.cawh.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), f);
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aaq(sFColorRGBA);
        fyv2.cpr(fyv.ainz);
        this.bwdk.aaa(fyv2);
    }

    void acx(SFColorRGBA sFColorRGBA) {
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, this.cawm.cod());
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aar(sFColorRGBA);
        fyv2.cpr(fyv.aioa);
        this.bwdk.aaa(fyv2);
    }

    void baz(float f) {
        Color color = this.cawk.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), f);
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aar(sFColorRGBA);
        fyv2.cpr(fyv.aioa);
        this.bwdk.aaa(fyv2);
    }

    void acy(SFColorRGBA sFColorRGBA) {
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aat(sFColorRGBA);
        fyv2.cpr(fyv.aioc);
        this.bwdk.aaa(fyv2);
    }

    void bba(float f) {
        Color color = this.cawn.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), f);
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aat(sFColorRGBA);
        fyv2.cpr(fyv.aioc);
        this.bwdk.aaa(fyv2);
    }

    void acz(SFColorRGBA sFColorRGBA) {
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aas(sFColorRGBA);
        fyv2.cpr(fyv.aiob);
        this.bwdk.aaa(fyv2);
    }

    void bbb(float f) {
        Color color = this.cawq.getColor();
        SFColorRGBA sFColorRGBA = new SFColorRGBA((float)color.getRed(), (float)color.getGreen(), (float)color.getBlue(), f);
        fyv fyv2 = (fyv)this.bwdk.aac(1539);
        fyv2.bfa(this.cawc.getGUID());
        fyv2.aal(net.boyu);
        fyv2.aas(sFColorRGBA);
        fyv2.cpr(fyv.aiob);
        this.bwdk.aaa(fyv2);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }
}

