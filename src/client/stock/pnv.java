// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class pnv
extends nzd {
    private nvt bwdk = null;
    private dvx caug = null;
    nyi cauh = null;
    private nym caui = null;
    private nym cauj = null;
    private nym cauk = null;
    private nwf caul = null;
    private nwf caum = null;
    private nwf caun = null;
    nwe cauo = null;

    public pnv(dvx dvx2) {
        this.caug = dvx2;
        this.setTitle("FogProperties");
        this.setSize(400, 300);
        this.setClosable(true);
        this.tyt();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void tyt() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout());
        Color color = null;
        SFColorRGBA sFColorRGBA = this.caug.jvi();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b);
        this.cauo = new nwe(color, "Choose Fog GUID[" + String.valueOf(this.caug.getGUID()) + "] color.");
        this.cauo.tel().addChangeListener(new pnw(this));
        this.cauh = new nyi(this, this.cauo, "FogColor", color);
        jPanel.add(this.cauh);
        this.caui = new nym("Fog Start", Float.toString(this.caug.jvj()));
        jPanel.add(this.caui);
        this.cauj = new nym("Fog End", Float.toString(this.caug.jvk()));
        jPanel.add(this.cauj);
        this.cauk = new nym("Density", Float.toString(this.caug.jvl()));
        jPanel.add(this.cauk);
        int n = 0;
        if (this.caug.jvp()) {
            n = 1;
        }
        this.caun = new nwf("Fog On:", (Object[])new String[]{"FALSE", "TRUE"}, n);
        jPanel.add(this.caun);
        n = 0;
        if (this.caug.jvm()) {
            n = 1;
        }
        this.caul = new nwf("Range Based:", (Object[])new String[]{"FALSE", "TRUE"}, n);
        jPanel.add(this.caul);
        n = 0;
        if (this.caug.jvn()) {
            n = 1;
        }
        this.caum = new nwf("Vertex Fog:", (Object[])new String[]{"FALSE", "TRUE"}, n);
        jPanel.add(this.caum);
        this.bwhv.add(jPanel);
    }

    @Override
    protected void tgg() {
        float f;
        fls fls2 = (fls)this.bwdk.aac(1793);
        fls2.bfa(this.caug.getGUID());
        fls2.aal(net.bowf);
        int n = 0;
        if (this.caui.nbh()) {
            n |= 8;
            f = Float.parseFloat(this.caui.ter());
            this.caug.afl(f);
            fls2.afl(f);
        }
        if (this.cauj.nbh()) {
            n |= 0x10;
            f = Float.parseFloat(this.cauj.ter());
            this.caug.afk(f);
            fls2.afk(f);
        }
        if (this.cauk.nbh()) {
            n |= 0x40;
            f = Float.parseFloat(this.cauk.ter());
            this.caug.afh(f);
            fls2.afh(f);
        }
        if (this.cauh.nbh()) {
            n |= 4;
            Color color = this.cauh.getColor();
            float f2 = color.getRed();
            float f3 = color.getGreen();
            float f4 = color.getBlue();
            float f5 = color.getAlpha();
            SFColorRGBA sFColorRGBA = new SFColorRGBA(f2 /= 255.0f, f3 /= 255.0f, f4 /= 255.0f, f5 /= 255.0f);
            this.caug.aae(sFColorRGBA);
            fls2.aae(sFColorRGBA);
            System.out.println(sFColorRGBA.toString());
        }
        if (this.caun.nbh()) {
            n |= 0x20;
            if (this.caun.nlf() == 0) {
                this.caug.atx(false);
                fls2.atx(false);
            } else {
                this.caug.atx(true);
                fls2.atx(true);
            }
        }
        if (this.caul.nbh()) {
            n |= 0x80;
            if (this.caul.nlf() == 0) {
                this.caug.atv(false);
                fls2.atv(false);
            } else {
                this.caug.atv(true);
                fls2.atv(true);
            }
        }
        if (n != 0) {
            nhv.aav(0, "spenefett.worldbuilder.gui.darkfall.object.worldobject.environment.SFFogPropertiesDialog", "ApplyChanges() : Sending FogMsg, type=" + n);
            fls2.coa(n);
            this.bwdk.aaa(fls2);
        }
    }

    void act(SFColorRGBA sFColorRGBA) {
        fls fls2 = (fls)this.bwdk.aac(1793);
        fls2.coa(4);
        fls2.bfa(this.caug.getGUID());
        fls2.aal(net.bowf);
        fls2.aae(sFColorRGBA);
        this.bwdk.aaa(fls2);
    }
}

