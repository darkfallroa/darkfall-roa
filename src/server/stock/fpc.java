// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.object.resource.SFMovementSpeedInfo;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector3;

public class fpc {
    public final ak geX;
    public final SFGUID gla;
    public bcs aK;
    public cyk glb;
    private zk glc;
    private double gld;
    public final String cV;
    public final String gS;
    public final int dCD;
    public final int gle;
    public final int glf;
    private final SFMovementSpeedInfo cps;
    private LinkedList glg = kvs.cgD();
    private LinkedList glh = kvs.cgD();
    private LinkedList gli = kvs.cgD();
    public int[] glj = new int[3];
    private final hcz gfa = new iij(this);

    public fpc(ak ak2, fqk fqk2) {
        this.geX = ak2;
        this.gla = fqk2.cC();
        this.cV = fqk2.cV.trim();
        this.gle = fqk2.gle;
        this.dCD = fqk2.dCD;
        this.gS = fqk2.gS;
        this.glf = fqk2.glf;
        this.cps = lji.KU(this.glf);
        assert (this.cps != null);
    }

    public void az(double d2) {
        this.gld = d2;
    }

    public void shutdown() {
    }

    public void aQm() {
        if (amh.aHw == null) {
            assert (false);
            return;
        }
        this.aK = amh.aHw.cM();
        this.glb = new cyk(this);
        this.glb.aGS();
    }

    public void aSu() {
        if (this.aK == null) {
            return;
        }
        if (this.glb == null) {
            return;
        }
        if (this.glb.aGQ()) {
            this.glb.aGT();
            this.glb = null;
        }
        this.aK = null;
    }

    public final void a(ege ege2) {
    }

    public final void a(ict ict2) {
        while (!this.glg.isEmpty() && ((anu)this.glg.getFirst()).aLe < ict2.aLe - 10.0) {
            this.glg.removeFirst();
        }
        anu anu2 = new anu();
        anu2.aLe = ict2.aLe;
        anu2.Lx = ict2.iKN;
        anu anu3 = this.aSB();
        if (anu3 != null) {
            anu2.aLw = anu3.aLw;
        }
        if ((ict2.iKN & 2) != 0) {
            anu2.aLt = ict2.aLt;
            anu2.aLu = ict2.aLu;
            anu2.aLh = ict2.aLh;
            anu2.aLi = ict2.aLi;
            anu2.aLj = ict2.aLj;
            anu2.Ys = ict2.Ys;
            anu2.Yr = ict2.Yr;
            anu2.aLk = ict2.aLk;
            anu2.aLl = ict2.aLl;
            anu2.aLm = ict2.aLm;
            anu2.aLn = ict2.aLn;
            anu2.ani = ict2.ani;
            anu2.K = ict2.K;
            anu2.Ld = ict2.Ld;
            anu2.aLo = ict2.aLo;
            anu2.aLp = ict2.aLp;
            anu2.aLq = ict2.aLq;
            anu2.aLr = ict2.aLr;
            anu2.aLs = ict2.aLs;
            if (anu3 != null && (anu3.Lx & 2) != 0) {
                anu2.aLv = anu2.aLp - anu3.aLp;
            }
        }
        anu2.aLf = 0.0;
        anu2.aLg = 0.0;
        if ((ict2.iKN & 1) != 0) {
            double d2;
            if (anu3 != null && (anu3.Lx & 1) != 0 && anu3.Position != null && ict2.Position != null && (d2 = ict2.aLe - anu3.aLe) >= 0.01 && d2 < 10.0) {
                float f2 = anu3.Position.x - ict2.Position.x;
                float f3 = anu3.Position.y - ict2.Position.y;
                float f4 = anu3.Position.z - ict2.Position.z;
                double d3 = Math.sqrt(f2 * f2 + f3 * f3 + f4 * f4);
                anu2.aLf = d3 / d2;
                d3 = Math.sqrt(f2 * f2 + f4 * f4);
                anu2.aLg = d3 / d2;
            }
            anu2.Position = ict2.Position;
        } else {
            anu2.Position = null;
        }
        if ((ict2.iKN & 4) != 0) {
            if (ict2.iKO != null) {
                for (int i2 = 0; i2 < ict2.iKO.length; ++i2) {
                    this.glh.add(ict2.iKO[i2]);
                    if (!this.ua(ict2.iKO[i2].UL)) continue;
                    anu2.aLw = ict2.iKO[i2];
                }
                while (this.glh.size() > 10) {
                    this.glh.removeFirst();
                }
            }
        } else {
            this.glh.clear();
        }
        if ((ict2.iKN & 8) != 0) {
            if (ict2.iKP != null) {
                for (int i3 = 0; i3 < ict2.iKP.length; ++i3) {
                    this.gli.add(ict2.iKP[i3]);
                }
                while (this.gli.size() > 10) {
                    this.gli.removeFirst();
                }
            }
        } else {
            this.gli.clear();
        }
        if ((ict2.iKN & 0x10) != 0) {
            anu2.aLx = ict2.aLx;
            anu2.aLy = ict2.aLy;
        }
        this.glg.add(anu2);
        this.aSv();
        this.aSz();
    }

    private final void aSv() {
        this.aSy();
        this.aSx();
        this.aSw();
    }

    private final void aSw() {
        int n2 = 0;
        for (anu anu2 : this.glg) {
            if (anu2.aLy < 0 || anu2.aLx < 0 || anu2.aLx != 0 || anu2.aLy != lft.laC && anu2.aLy != 0) continue;
            ++n2;
        }
        this.glj[2] = n2 > 6 ? 2 : (n2 > 3 ? 1 : 0);
    }

    private final void aSx() {
        anu anu2 = this.aSB();
        if (anu2 == null) {
            return;
        }
        int n2 = 0;
        for (anu anu3 : this.glg) {
            if (anu3.aLw == null || anu3.aLe < anu2.aLe - 6.5) continue;
            if (!this.ua(anu3.aLw.UL)) {
                assert (false);
                continue;
            }
            if (!this.tZ(anu3.aLw.UL) || !(anu3.aLv >= 0.0)) continue;
            ++n2;
        }
        this.glj[1] = n2 > 4 ? 2 : (n2 > 2 ? 1 : 0);
    }

    private final void aSy() {
        int n2;
        anu anu2 = this.aSB();
        if (anu2 == null) {
            return;
        }
        int n3 = 0;
        int n4 = 0;
        for (anu anu3 : this.glg) {
            if (anu3.aLw == null) {
                return;
            }
            if (anu3.aLe < anu2.aLe - 6.5) continue;
            if (!this.ua(anu3.aLw.UL)) {
                assert (false);
                return;
            }
            float f2 = this.a(anu3.aLw.UL, anu3.aLm, anu3.aLn);
            if (anu3.aLf > (double)f2 * 1.5) {
                ++n4;
                continue;
            }
            if (!(anu3.aLf > (double)f2 * 1.05)) continue;
            ++n3;
        }
        if (anu2.aLw != null && (n2 = (anu2.aLw.UL >> 16 & 0xFF) << 16) == 65536 && anu2.aLf < (double)0.1f) {
            n4 = 0;
            n3 = 0;
        }
        this.glj[0] = n4 > 2 || n3 > 4 ? 2 : (n4 > 1 || n3 > 2 ? 1 : 0);
    }

    private final void aSz() {
        anu anu2 = this.aSB();
        if (anu2 == null) {
            assert (false);
            return;
        }
        if (this.glc != null && this.glc.isInitialized()) {
            this.glc.a(anu2.aLt, anu2.aLu);
            if (anu2.Position == null) {
                this.glc.setPosition(SFVector3.ZERO);
            } else {
                this.glc.setPosition(anu2.Position);
            }
            this.glc.a(anu2.aLf, anu2.aLg, anu2.aLm);
            this.glc.a(anu2.aLw);
            this.glc.l(this.glh);
            this.glc.m(this.gli);
            this.glc.a(anu2.Ld, anu2.aLo, anu2.aLp, anu2.aLq, anu2.aLr, anu2.aLs);
            this.glc.f(anu2.K, anu2.ani);
            this.glc.a(anu2.aLh, anu2.aLi, anu2.aLj, anu2.Ys, anu2.Yr, anu2.aLk, anu2.aLl);
            this.glc.q(anu2.aLy, anu2.aLx);
            this.glc.e(this.glj);
        }
    }

    public final void aSA() {
        this.geX.a(this);
    }

    public egc aQl() {
        SFPoint sFPoint = new SFPoint(100, 100);
        egc egc2 = new egc(this.aK, this.cV, sFPoint, new SFSize(520, 585), this.aK.byE, new kfn(new fsj(this.cV + " monitor")), new coz(this.gfa), new pi(true), new kwl(this.glb.alS()));
        SFSize sFSize = egc2.getSize().i(egc2.aBW().ggb.iWk.Tl.bIy());
        this.glc = new zk(this.aK, "Surface", SFPoint.ZERO, sFSize, this.aK.kEy, this);
        egc2.y(this.glc);
        this.glc.a(this.gS, this.cV, this.dCD, this.gle);
        return egc2;
    }

    public anu aSB() {
        if (this.glg.isEmpty()) {
            return null;
        }
        return (anu)this.glg.getLast();
    }

    private final boolean tZ(int n2) {
        int n3 = (n2 >> 16 & 0xFF) << 16;
        switch (n3) {
            case 917504: {
                return true;
            }
            case 786432: {
                return n2 == 786730;
            }
            case 0x100000: {
                switch (n2) {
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

    private final boolean ua(int n2) {
        int n3 = (n2 >> 16 & 0xFF) << 16;
        switch (n3) {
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

    private final float a(int n2, boolean bl2, float f2) {
        if (this.cps == null) {
            return 0.0f;
        }
        int n3 = (n2 >> 16 & 0xFF) << 16;
        switch (n3) {
            case 65536: 
            case 131072: 
            case 0x140000: 
            case 0x150000: {
                return 0.0f;
            }
            case 524288: {
                return this.cps.ContactVelocityCrouchWalk;
            }
            case 720896: {
                return this.cps.ContactVelocityClimbing;
            }
            case 917504: {
                if (bl2) {
                    return 2.5f;
                }
                return 7.5f;
            }
            case 262144: {
                if (n2 == 262410) {
                    return 3.0f;
                }
                return 2.5f;
            }
            case 786432: {
                if (!bl2 && n2 == 786730) {
                    return this.cps.ContactVelocitySwimFast;
                }
                return this.cps.ContactVelocitySwim;
            }
            case 0x100000: {
                switch (n2) {
                    case 0x100190: 
                    case 0x100191: 
                    case 1048978: 
                    case 1048979: {
                        if (bl2) {
                            return 1.5f;
                        }
                        return this.cps.ContactVelocitySprint;
                    }
                    case 0x100010: 
                    case 0x100011: 
                    case 1048618: 
                    case 1048619: 
                    case 1048634: 
                    case 1048635: 
                    case 1048649: 
                    case 1048650: {
                        if (bl2) {
                            return 1.5f;
                        }
                        return this.cps.ContactVelocityRunStrafe * f2;
                    }
                }
                if (bl2) {
                    return 1.5f;
                }
                return this.cps.ContactVelocityRun * f2;
            }
            case 983040: {
                if (bl2) {
                    return 1.5f;
                }
                return this.cps.ContactVelocityWalk;
            }
            case 589824: {
                return this.cps.ContactVelocitySprint;
            }
            case 196608: {
                return this.cps.ContactVelocitySprint;
            }
        }
        return 0.0f;
    }

    public final void aSC() {
        this.geX.f(this.cV);
    }

    public final void aSD() {
        this.geX.g(this.cV);
    }

    public final void aSE() {
        this.geX.h(this.cV);
    }
}

