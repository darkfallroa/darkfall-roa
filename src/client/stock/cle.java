// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class cle {
    public final clg pxx;
    public final SFGUID pxy;
    public SFGuiDarkfall pxr;
    public jwm pxz;
    private isp pya;
    private double pyb;
    public final String pyc;
    public final String pyd;
    public final int pye;
    public final int pyf;
    public final int pyg;
    private final SFMovementSpeedInfo pyh;
    private LinkedList pyi = ner.rzo();
    private LinkedList pyj = ner.rzo();
    private LinkedList pyk = ner.rzo();
    public int[] pyl = new int[3];
    private final ndk pym = new clf(this);

    public cle(clg clg2, gbo gbo2) {
        this.pxx = clg2;
        this.pxy = gbo2.aej();
        this.pyc = gbo2.dqb.trim();
        this.pyf = gbo2.pyf;
        this.pye = gbo2.pye;
        this.pyd = gbo2.aoo;
        this.pyg = gbo2.pyg;
        this.pyh = dho.bye(this.pyg);
        assert (this.pyh != null);
    }

    public void aej(double d) {
        this.pyb = d;
    }

    public void shutdown() {
    }

    public void gij() {
        if (SFGuiManagerDarkfall.aoff == null) {
            assert (false);
            return;
        }
        this.pxr = SFGuiManagerDarkfall.aoff.mkz();
        this.pxz = new jwm(this);
        this.pxz.mfo();
    }

    public void gik() {
        if (this.pxr == null) {
            return;
        }
        if (this.pxz == null) {
            return;
        }
        if (this.pxz.mfm()) {
            this.pxz.mfp();
            this.pxz = null;
        }
        this.pxr = null;
    }

    public final void aaa(gbw gbw2) {
    }

    public final void aaa(gca gca2) {
        while (!this.pyi.isEmpty() && ((clb)this.pyi.getFirst()).pwy < gca2.pwy - 10.0) {
            this.pyi.removeFirst();
        }
        clb clb2 = new clb();
        clb2.pwy = gca2.pwy;
        clb2.fnr = gca2.aisn;
        clb clb3 = this.gir();
        if (clb3 != null) {
            clb2.pxm = clb3.pxm;
        }
        if ((gca2.aisn & 2) != 0) {
            clb2.pxj = gca2.pxj;
            clb2.pxk = gca2.pxk;
            clb2.pxb = gca2.pxb;
            clb2.pxc = gca2.pxc;
            clb2.haw = gca2.haw;
            clb2.pxd = gca2.pxd;
            clb2.pxe = gca2.pxe;
            clb2.pxf = gca2.pxf;
            clb2.pxg = gca2.pxg;
            clb2.pxh = gca2.pxh;
            clb2.pxi = gca2.pxi;
            clb2.jtn = gca2.jtn;
            clb2.fjk = gca2.fjk;
            clb2.jhb = gca2.jhb;
            clb2.jhc = gca2.jhc;
            clb2.jia = gca2.jia;
            clb2.jib = gca2.jib;
            clb2.jhk = gca2.jhk;
            clb2.jhl = gca2.jhl;
            if (clb3 != null && (clb3.fnr & 2) != 0) {
                clb2.pxl = clb2.jia - clb3.jia;
            }
        }
        clb2.pwz = 0.0;
        clb2.pxa = 0.0;
        if ((gca2.aisn & 1) != 0) {
            double d;
            if (clb3 != null && (clb3.fnr & 1) != 0 && clb3.Position != null && gca2.Position != null && (d = gca2.pwy - clb3.pwy) >= 0.01 && d < 10.0) {
                float f = clb3.Position.x - gca2.Position.x;
                float f2 = clb3.Position.y - gca2.Position.y;
                float f3 = clb3.Position.z - gca2.Position.z;
                double d2 = Math.sqrt(f * f + f2 * f2 + f3 * f3);
                clb2.pwz = d2 / d;
                d2 = Math.sqrt(f * f + f3 * f3);
                clb2.pxa = d2 / d;
            }
            clb2.Position = gca2.Position;
        } else {
            clb2.Position = null;
        }
        if ((gca2.aisn & 4) != 0) {
            if (gca2.aiso != null) {
                for (int i = 0; i < gca2.aiso.length; ++i) {
                    this.pyj.add(gca2.aiso[i]);
                    if (!this.bfa(gca2.aiso[i].pwx)) continue;
                    clb2.pxm = gca2.aiso[i];
                }
                while (this.pyj.size() > 10) {
                    this.pyj.removeFirst();
                }
            }
        } else {
            this.pyj.clear();
        }
        if ((gca2.aisn & 8) != 0) {
            if (gca2.aisp != null) {
                for (int i = 0; i < gca2.aisp.length; ++i) {
                    this.pyk.add(gca2.aisp[i]);
                }
                while (this.pyk.size() > 10) {
                    this.pyk.removeFirst();
                }
            }
        } else {
            this.pyk.clear();
        }
        if ((gca2.aisn & 0x10) != 0) {
            clb2.pxn = gca2.pxn;
            clb2.pxo = gca2.pxo;
        }
        this.pyi.add(clb2);
        this.gil();
        this.gip();
    }

    private final void gil() {
        this.gio();
        this.gin();
        this.gim();
    }

    private final void gim() {
        int n = 0;
        for (clb clb2 : this.pyi) {
            if (clb2.pxo < 0 || clb2.pxn < 0 || clb2.pxn != 0 || clb2.pxo != SFResourceConstants.ulk && clb2.pxo != 0) continue;
            ++n;
        }
        this.pyl[2] = n > 6 ? 2 : (n > 3 ? 1 : 0);
    }

    private final void gin() {
        clb clb2 = this.gir();
        if (clb2 == null) {
            return;
        }
        int n = 0;
        for (clb clb3 : this.pyi) {
            if (clb3.pxm == null || clb3.pwy < clb2.pwy - 6.5) continue;
            if (!this.bfa(clb3.pxm.pwx)) {
                assert (false);
                continue;
            }
            if (!this.bez(clb3.pxm.pwx) || !(clb3.pxl >= 0.0)) continue;
            ++n;
        }
        this.pyl[1] = n > 4 ? 2 : (n > 2 ? 1 : 0);
    }

    private final void gio() {
        int n;
        clb clb2 = this.gir();
        if (clb2 == null) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        for (clb clb3 : this.pyi) {
            if (clb3.pxm == null) {
                return;
            }
            if (clb3.pwy < clb2.pwy - 6.5) continue;
            if (!this.bfa(clb3.pxm.pwx)) {
                assert (false);
                return;
            }
            float f = this.aaa(clb3.pxm.pwx, clb3.pxh, clb3.pxi);
            if (clb3.pwz > (double)f * 1.5) {
                ++n3;
                continue;
            }
            if (!(clb3.pwz > (double)f * 1.05)) continue;
            ++n2;
        }
        if (clb2.pxm != null && (n = (clb2.pxm.pwx >> 16 & 0xFF) << 16) == 65536 && clb2.pwz < (double)0.1f) {
            n3 = 0;
            n2 = 0;
        }
        this.pyl[0] = n3 > 2 || n2 > 4 ? 2 : (n3 > 1 || n2 > 2 ? 1 : 0);
    }

    private final void gip() {
        clb clb2 = this.gir();
        if (clb2 == null) {
            assert (false);
            return;
        }
        if (this.pya != null && this.pya.ouu()) {
            this.pya.aab(clb2.pxj, clb2.pxk);
            if (clb2.Position == null) {
                this.pya.setPosition(SFVector3.ZERO);
            } else {
                this.pya.setPosition(clb2.Position);
            }
            this.pya.aaa(clb2.pwz, clb2.pxa, clb2.pxh);
            this.pya.aaa(clb2.pxm);
            this.pya.adp(this.pyj);
            this.pya.adq(this.pyk);
            this.pya.aaa(clb2.jhb, clb2.jhc, clb2.jia, clb2.jib, clb2.jhk, clb2.jhl);
            this.pya.aau(clb2.fjk, clb2.jtn);
            this.pya.aaa(clb2.pxb, clb2.pxc, clb2.haw, clb2.pxd, clb2.pxe, clb2.pxf, clb2.pxg);
            this.pya.agq(clb2.pxo, clb2.pxn);
            this.pya.acf(this.pyl);
        }
    }

    public final void giq() {
        this.pxx.aaa(this);
    }

    public hus gii() {
        SFPoint sFPoint = new SFPoint(100, 100);
        hus hus2 = new hus(this.pxr, this.pyc, sFPoint, new SFSize(520, 585), this.pxr.anoz, new hvc(new nmc(this.pyc + " monitor")), new kec(this.pym), new hvd(true), new hva(this.pxz.org()));
        SFSize sFSize = hus2.ovl().aav(hus2.mpd().aorp.axdw.axud.piq());
        this.pya = new isp(this.pxr, "Surface", SFPoint.ZERO, sFSize, this.pxr.axar, this);
        hus2.aaz(this.pya);
        this.pya.aab(this.pyd, this.pyc, this.pye, this.pyf);
        return hus2;
    }

    public clb gir() {
        if (this.pyi.isEmpty()) {
            return null;
        }
        return (clb)this.pyi.getLast();
    }

    private final boolean bez(int n) {
        int n2 = (n >> 16 & 0xFF) << 16;
        switch (n2) {
            case 917504: {
                return true;
            }
            case 786432: {
                return n == 786730;
            }
            case 0x100000: {
                switch (n) {
                    case 0x100190: 
                    case 0x100191: 
                    case 1048978: 
                    case 1048979: {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    private final boolean bfa(int n) {
        int n2 = (n >> 16 & 0xFF) << 16;
        switch (n2) {
            case 65536: 
            case 131072: 
            case 196608: 
            case 262144: 
            case 524288: 
            case 589824: 
            case 720896: 
            case 786432: 
            case 917504: 
            case 983040: 
            case 0x100000: 
            case 0x140000: 
            case 0x150000: {
                return true;
            }
        }
        return false;
    }

    private final float aaa(int n, boolean bl, float f) {
        if (this.pyh == null) {
            return 0.0f;
        }
        int n2 = (n >> 16 & 0xFF) << 16;
        switch (n2) {
            case 65536: 
            case 131072: 
            case 0x140000: 
            case 0x150000: {
                return 0.0f;
            }
            case 524288: {
                return this.pyh.ContactVelocityCrouchWalk;
            }
            case 720896: {
                return this.pyh.ContactVelocityClimbing;
            }
            case 917504: {
                if (bl) {
                    return 2.5f;
                }
                return 7.7f;
            }
            case 262144: {
                if (n == 262410) {
                    return 3.0f;
                }
                return 2.5f;
            }
            case 786432: {
                if (!bl && n == 786730) {
                    return this.pyh.ContactVelocitySwimFast;
                }
                return this.pyh.ContactVelocitySwim;
            }
            case 0x100000: {
                switch (n) {
                    case 0x100190: 
                    case 0x100191: 
                    case 1048978: 
                    case 1048979: {
                        if (bl) {
                            return 1.5f;
                        }
                        return this.pyh.ContactVelocitySprint;
                    }
                    case 0x100010: 
                    case 0x100011: 
                    case 1048618: 
                    case 1048619: 
                    case 1048634: 
                    case 1048635: 
                    case 1048649: 
                    case 1048650: {
                        if (bl) {
                            return 1.5f;
                        }
                        return this.pyh.ContactVelocityRunStrafe * f;
                    }
                }
                if (bl) {
                    return 1.5f;
                }
                return this.pyh.ContactVelocityRun * f;
            }
            case 983040: {
                if (bl) {
                    return 1.5f;
                }
                return this.pyh.ContactVelocityWalk;
            }
            case 589824: {
                return this.pyh.ContactVelocitySprint;
            }
            case 196608: {
                return this.pyh.ContactVelocitySprint;
            }
        }
        return 0.0f;
    }

    public final void gis() {
        this.pxx.anj(this.pyc);
    }

    public final void git() {
        this.pxx.ank(this.pyc);
    }

    public final void giu() {
        this.pxx.anl(this.pyc);
    }
}

