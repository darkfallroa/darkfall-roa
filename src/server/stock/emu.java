// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import javax.swing.JPanel;
import spenefett.util.SFColorRGBA;

public class emu
extends dqj {
    private frh fx = null;
    private izm fsm = null;
    private lhb fsn = null;
    private gzz fso = null;
    private gzz fsp = null;
    private gzz fsq = null;
    private ahb fsr = null;
    private ahb fss = null;
    private ahb fst = null;
    private lza fsu = null;

    public emu(izm izm2) {
        this.fsm = izm2;
        this.setTitle("FogProperties");
        this.setSize(400, 300);
        this.setClosable(true);
        this.qw();
    }

    public void a(frh frh2) {
        this.fx = frh2;
    }

    private void qw() {
        JPanel jPanel = new JPanel();
        jPanel.setLayout(new FlowLayout());
        Color color = null;
        SFColorRGBA sFColorRGBA = this.fsm.YM();
        color = new Color(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b);
        this.fsu = new lza(color, "Choose Fog GUID[" + this.fsm.getGUID() + "] color.");
        this.fsu.getColorSelectionModel().addChangeListener(new bjm(this));
        this.fsn = new lhb(this, this.fsu, "FogColor", color);
        jPanel.add(this.fsn);
        this.fso = new gzz("Fog Start", Float.toString(this.fsm.Bg()));
        jPanel.add(this.fso);
        this.fsp = new gzz("Fog End", Float.toString(this.fsm.Bh()));
        jPanel.add(this.fsp);
        this.fsq = new gzz("Density", Float.toString(this.fsm.YH()));
        jPanel.add(this.fsq);
        int n2 = 0;
        if (this.fsm.Bi()) {
            n2 = 1;
        }
        this.fst = new ahb("Fog On:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.fst);
        n2 = 0;
        if (this.fsm.YI()) {
            n2 = 1;
        }
        this.fsr = new ahb("Range Based:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.fsr);
        n2 = 0;
        if (this.fsm.YJ()) {
            n2 = 1;
        }
        this.fss = new ahb("Vertex Fog:", (Object[])new String[]{"FALSE", "TRUE"}, n2);
        jPanel.add(this.fss);
        this.ezQ.add(jPanel);
    }

    @Override
    protected void qx() {
        float f2;
        gce gce2 = (gce)this.fx.g(1793);
        gce2.hD(this.fsm.getGUID());
        gce2.l(bvd.cUO);
        int n2 = 0;
        if (this.fso.hasChanged()) {
            n2 |= 8;
            f2 = Float.parseFloat(this.fso.ait());
            this.fsm.bu(f2);
            gce2.bu(f2);
        }
        if (this.fsp.hasChanged()) {
            n2 |= 0x10;
            f2 = Float.parseFloat(this.fsp.ait());
            this.fsm.bv(f2);
            gce2.bv(f2);
        }
        if (this.fsq.hasChanged()) {
            n2 |= 0x40;
            f2 = Float.parseFloat(this.fsq.ait());
            this.fsm.dp(f2);
            gce2.dp(f2);
        }
        if (this.fsn.hasChanged()) {
            n2 |= 4;
            Color color = this.fsn.getColor();
            float f3 = color.getRed();
            float f4 = color.getGreen();
            float f5 = color.getBlue();
            float f6 = color.getAlpha();
            SFColorRGBA sFColorRGBA = new SFColorRGBA(f3 /= 255.0f, f4 /= 255.0f, f5 /= 255.0f, f6 /= 255.0f);
            this.fsm.t(sFColorRGBA);
            gce2.t(sFColorRGBA);
            System.out.println(sFColorRGBA.toString());
        }
        if (this.fst.hasChanged()) {
            n2 |= 0x20;
            if (this.fst.getSelectedIndex() == 0) {
                this.fsm.bq(false);
                gce2.bq(false);
            } else {
                this.fsm.bq(true);
                gce2.bq(true);
            }
        }
        if (this.fsr.hasChanged()) {
            n2 |= 0x80;
            if (this.fsr.getSelectedIndex() == 0) {
                this.fsm.dR(false);
                gce2.dR(false);
            } else {
                this.fsm.dR(true);
                gce2.dR(true);
            }
        }
        if (n2 != 0) {
            dkh.c(0, "spenefett.worldbuilder.gui.darkfall.object.worldobject.environment.SFFogPropertiesDialog", "ApplyChanges() : Sending FogMsg, type=" + n2);
            gce2.kd(n2);
            this.fx.a(gce2);
        }
    }

    private void J(SFColorRGBA sFColorRGBA) {
        gce gce2 = (gce)this.fx.g(1793);
        gce2.kd(4);
        gce2.hD(this.fsm.getGUID());
        gce2.l(bvd.cUO);
        gce2.t(sFColorRGBA);
        this.fx.a(gce2);
    }

    static /* synthetic */ lza a(emu emu2) {
        return emu2.fsu;
    }

    static /* synthetic */ void a(emu emu2, SFColorRGBA sFColorRGBA) {
        emu2.J(sFColorRGBA);
    }

    static /* synthetic */ lhb b(emu emu2) {
        return emu2.fsn;
    }
}

