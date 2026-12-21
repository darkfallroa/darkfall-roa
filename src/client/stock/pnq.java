// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class pnq
extends nzd {
    private nvt bwdk = null;
    nzt catv = null;
    nzt catw = null;
    nwe catx = null;
    nyi caty = null;
    nwe catz = null;
    nyi caua = null;
    private Dimension bwny = new Dimension(550, 300);
    private dvo mnh = null;

    public pnq(dvo dvo2) {
        super(false);
        assert (dvo2 != null) : "Cannot show dialog for NULL Atmosphere object!";
        this.mnh = dvo2;
        this.setClosable(true);
        this.setTitle("Atmosphere Properties");
        this.setPreferredSize(this.bwny);
        this.tyt();
        this.pack();
    }

    public void tyt() {
        JPanel jPanel = new JPanel(new FlowLayout(2));
        this.catv = new nzt("Cloud Cover", 0.0f, 1.0f, this.mnh.jtv(), 2);
        this.catv.aab(new pnr(this));
        jPanel.add(this.catv);
        this.catw = new nzt("Thickness", 0.0f, 1.0f, this.mnh.jtw(), 2);
        this.catw.aab(new pns(this));
        jPanel.add(this.catw);
        SFColorRGBA sFColorRGBA = null;
        Color color = null;
        sFColorRGBA = this.mnh.jtx();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.catx = new nwe(color, "Cloud Color");
        this.catx.tel().addChangeListener(new pnt(this));
        this.caty = new nyi(this, this.catx, "Cloud Color", color);
        jPanel.add(this.caty);
        sFColorRGBA = this.mnh.jty();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, sFColorRGBA.a);
        this.catz = new nwe(color, "Atmospherice Light");
        this.catz.tel().addChangeListener(new pnu(this));
        this.caua = new nyi(this, this.catz, "Atmospheric Light", color);
        jPanel.add(this.caua);
        this.bwhv.add(jPanel);
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    void bam(float f) {
        flh flh2 = (flh)this.bwdk.aac(1795);
        flh2.cnu(4);
        flh2.bfa(this.mnh.getGUID());
        flh2.aal(net.boyu);
        flh2.afj(f);
        this.bwdk.aaa(flh2);
    }

    void ban(float f) {
        flh flh2 = (flh)this.bwdk.aac(1795);
        flh2.bfa(this.mnh.getGUID());
        flh2.aal(net.boyu);
        flh2.cnu(16);
        flh2.afi(f);
        this.bwdk.aaa(flh2);
    }

    void acr(SFColorRGBA sFColorRGBA) {
        flh flh2 = (flh)this.bwdk.aac(1795);
        flh2.bfa(this.mnh.getGUID());
        flh2.aal(net.boyu);
        flh2.cnu(8);
        flh2.aaf(sFColorRGBA);
        this.bwdk.aaa(flh2);
    }

    void acs(SFColorRGBA sFColorRGBA) {
        nhv.aav(0, "SFAtmospherePropertiesDialog.ApplyAtmosphericLightChange()", "CALLED");
        flh flh2 = (flh)this.bwdk.aac(1795);
        flh2.bfa(this.mnh.getGUID());
        flh2.aal(net.boyu);
        flh2.cnu(32);
        flh2.aam(sFColorRGBA);
        this.bwdk.aaa(flh2);
    }
}

