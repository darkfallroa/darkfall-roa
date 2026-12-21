// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshSimple;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public final class rqz {
    private static final String cqcb = "SFRuneConquestVisuals";
    private static final double cqcc = 0.1;
    private static final double cqcd = 0.05;
    private static final double cqce = 5.0;
    private static final double cqcf = 0.15;
    private static final double cqcg = 0.6;
    private static final double cqch = 0.6;
    private static final double cqci = 1.6;
    private static final double cqcj = 5.0;
    private static final double cqck = 1.2;
    private static final double cqcl = 1.0;
    private static final double cqcm = 2.4;
    private static final float cqcn = 40.0f;
    private static final float cqco = 200.0f;
    private static final float cqcp = 10.0f;
    private static final float cqcq = 0.075f;
    private static final float cqcr = 0.3f;
    private static final float cqcs = 0.06f;
    private static final float cqct = 0.22f;
    private static final float cqcu = 0.05f;
    private static final float cqcv = 4.0f;
    private static final float cqcw = 10.0f;
    private static final float cqcx = 0.6f;
    private static final float cqcy = 0.8f;
    private static final float cqcz = 2.5f;
    private static final String cqda = "sfx_lightning_64x64_grey_01.dds";
    private static final String cqdb = "sfx_pulse_64x64_grey_01.dds";
    private static final String cqdc = "sfx_lightning_32x32_01.dds";
    private static final String cqdd = "se_mob_demon_slam_ring";
    private static final int cqde = 65;
    private static final float cqdf = 4.0f;
    private static final float cqdg = 6.0f;
    private static final float[] cqdh = new float[]{1.0f, 1.0f, 1.0f};
    private static final float[] cqdi = rpu.cpol;
    private static final float[] cqdj = rpu.cpoj;
    private static final float[] cqdk = rpu.cpoi;
    private static final int cqdl = 3;
    private static final float cqdm = 2.0f;
    private static final float cqdn = 30.0f;
    private static final double cqdo = 10.0;
    private static final Set cqdp = Collections.synchronizedSet(new HashSet());
    private static final Set cqdq = Collections.synchronizedSet(new HashSet());
    private static final int cqdr = -1;
    private final cre cqds;
    private final Random cqdt;
    private SFTerritoryGlyphDef cpsx = null;
    private boolean cqdu = false;
    private double cqdv = 0.0;
    private double cqdw = 0.0;
    private double cqdx = 0.0;
    private double cqdy = 0.0;
    private rqy cqdz = null;
    private long cpwu = 0L;
    private long cpwv = 0L;
    private final rra[] cqea = new rra[3];
    private final List cqeb = new ArrayList();
    private final dwh[] cqec = new dwh[3];
    private final float[][] cqed = new float[3][];
    private dwh cqee = null;
    private float[] cqef = null;
    private boolean cqeg = false;
    private boolean cqeh = true;
    private boolean cqei = false;
    private float[] cqej = null;
    private String cqek = null;
    private boolean cqel = false;
    private rqy cqem = null;
    private double cqen = -1.0;
    private float[] cqeo = null;
    private SFGUID cqep = null;
    private double cqeq = 0.0;
    private boolean cqer = false;
    private boolean cqes = false;
    private final int[] cqet = new int[10];
    private SFGUID cqeu = null;
    private SFGUID cqev = null;
    private int cqew = 0;
    private int cqex = 0;
    private final rrc[] cqey = rqz.xph();
    private boolean cqez = true;
    private int cqfa = 0;
    private boolean cqfb = true;
    private boolean cqfc = false;
    private double cqfd = -1.0;
    private boolean cqfe = false;

    public rqz(cre cre2) {
        this.cqds = cre2;
        SFGUID sFGUID = cre2 == null ? null : cre2.getGUID();
        this.cqdt = new Random(sFGUID == null ? 1L : sFGUID.getGUID());
    }

    public static SFTerritoryGlyphDef ank(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return null;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return null;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(sFTerritoryMapConfig.getOwningGlyphForTileID(string));
        if (sFTerritoryGlyphDef == null || !sFTerritoryGlyphDef.isRuneConquest()) {
            return null;
        }
        float f = sFVector3.x - sFTerritoryGlyphDef.WorldX;
        float f2 = sFVector3.z - sFTerritoryGlyphDef.WorldZ;
        if (f * f + f2 * f2 > 1600.0f) {
            return null;
        }
        return sFTerritoryGlyphDef;
    }

    public static boolean anl(SFVector3 sFVector3) {
        return rqz.ank(sFVector3) != null;
    }

    public static boolean aac(cre cre2) {
        if (cre2 == null || cre2.gdz() == null) {
            return false;
        }
        return rqz.anl(cre2.gdz().gaw());
    }

    public void xpe() {
        this.cqdu = true;
        this.cqeh = true;
        this.cqei = false;
        this.cqek = null;
        this.cqel = false;
        this.cqem = null;
        this.xpk();
        this.xpl();
        this.cqdz = null;
        this.cqdv = 0.0;
        this.cqdw = 0.0;
        this.cqdx = 0.0;
    }

    public void doTick(SFGameTime sFGameTime) {
        double d;
        if (!this.cqdu || sFGameTime == null) {
            return;
        }
        this.cqdy = d = sFGameTime.TotalTime;
        if (this.cpsx == null) {
            if (d < this.cqdv) {
                return;
            }
            this.cqdv = d + 5.0;
            this.cpsx = rqz.ank(this.xls());
            if (this.cpsx == null) {
                return;
            }
        }
        if (d >= this.cqdw) {
            this.cqdw = d + 0.1;
            this.anw(d);
        }
        if (d >= this.cqdx) {
            this.cqdx = d + 0.05;
            this.anx(d);
        }
    }

    public void xch() {
        for (int i = 0; i < this.cqea.length; ++i) {
            this.aab(this.cqea[i]);
            this.cqea[i] = null;
        }
        for (rra rra2 : this.cqeb) {
            this.aab(rra2);
        }
        this.cqeb.clear();
        for (int i = 0; i < this.cqec.length; ++i) {
            this.fjt(i);
        }
        this.xpg();
        if (this.cqep != null && this.cqdy - this.cqeq < 2.4) {
            this.axb(this.cqep);
        }
        this.cqep = null;
        if (this.cqeg) {
            this.aao(1.0f, 1.0f, 1.0f, 1.0f);
        }
        this.cqeg = false;
        this.cqem = null;
        this.xpn();
        this.xpk();
        this.xpl();
        this.cqen = -1.0;
        this.cqdz = null;
        this.cqdu = false;
    }

    private void anw(double d) {
        rqy rqy2 = this.xpf();
        if (this.cqeu == null && rru.aaa(this.cqdu, rqy2)) {
            this.cqeu = this.app(0, -1);
        }
        if (rqy2 == null) {
            this.xpn();
            this.fjw(0);
            if (this.cqdz == null) {
                this.aob(d);
            }
            this.aab((rqy)null, d);
            return;
        }
        if (this.cqdz == null || !rqy2.aab(this.cqdz)) {
            this.aaa(this.cqdz, rqy2, d);
            this.cqdz = rqy2;
            this.cqfb = true;
        } else if (this.cqew == 0) {
            this.fjw(rru.aad(rqy2, this.cqex));
        }
        this.any(d);
        this.aob(d);
        this.aab(rqy2, d);
        this.xpm();
    }

    private rqy xpf() {
        afo afo2 = this.cqds.gvx();
        if (afo2 == null) {
            return null;
        }
        afm afm2 = afo2.acx(9883);
        if (!(afm2 instanceof afx)) {
            return null;
        }
        afm afm3 = afo2.acx(9889);
        return rqy.aaa(((afx)afm2).aop(), rqz.aad(afo2, 9884), rqz.aad(afo2, 9885), rqz.aad(afo2, 9886), rqz.aad(afo2, 9887), rqz.aad(afo2, 9888), afm3 instanceof agi ? ((agi)afm3).aqc() : "", rqz.aad(afo2, 9891));
    }

    private static int aad(afo afo2, int n) {
        afm afm2 = afo2.acx(n);
        return afm2 instanceof afx ? ((afx)afm2).aop() : 0;
    }

    private void aaa(rqy rqy2, rqy rqy3, double d) {
        boolean bl;
        long l = System.currentTimeMillis();
        boolean bl2 = bl = rqy2 == null || rqy2.ele() != rqy3.ele() || rqy2.xow() != rqy3.xow();
        if (bl || rqy2.xoy() != rqy3.xoy()) {
            this.cpwu = l;
        }
        if (bl || rqy2.xpd() != rqy3.xpd() || rqy2.xpc() != rqy3.xpc()) {
            this.cpwv = l;
        }
        int[] nArray = rpx.aaa(rqy2, rqy3);
        boolean bl3 = rpx.aaa(rqy2);
        boolean bl4 = rpx.aab(rqy2, rqy3);
        block5: for (int i = 0; i < nArray.length; ++i) {
            switch (nArray[i]) {
                case 1: {
                    this.aab(this.cqea[i]);
                    this.cqea[i] = this.aaa(i, rqy3, d, bl3);
                    continue block5;
                }
                case 2: {
                    this.aab(i, d, false);
                    this.cqea[i] = this.aaa(i, rqy3, d, bl3);
                    continue block5;
                }
                case 3: {
                    this.aab(i, d, bl4);
                    continue block5;
                }
                default: {
                    this.aaa(this.cqea[i], rqy3);
                }
            }
        }
        if (bl4) {
            this.aac(rqy2, d);
        }
        this.aac(rqy2, rqy3);
        this.aac(rqy3);
    }

    private rra aaa(int n, rqy rqy2, double d, boolean bl) {
        SFVector3 sFVector3 = this.fjy(n);
        SFVector3 sFVector32 = this.xpo();
        if (sFVector3 == null || sFVector32 == null) {
            return null;
        }
        rra rra2 = new rra(rqy2.fjl(n), rpk.aab(rqy2.fjp(n)), sFVector3, sFVector32, d, bl);
        float f = bl ? 0.0f : 1.0f;
        rra2.cqfp = this.aaa(sFVector3, sFVector32, 0.075f * rqz.bgh(f), rqz.aab(rra2.cqfk, f), cqda, new SFVector2(1.0f, 1.0f), rqz.aap(0.0f, 0.0f, 0.0f, 0.0f));
        rra2.cqfq = this.aaa(sFVector3, sFVector32, 0.3f * rqz.bgh(f), rqz.aac(rra2.cqfk, f), cqdb, new SFVector2(Math.max(1.0f, rqz.abf(sFVector3, sFVector32) / 10.0f), 1.0f), rqz.aap(0.6f, 0.0f, 0.0f, 0.0f));
        if (rqz.aaa(rra2, this.xpq()) <= 200.0f) {
            this.aaa(rra2, d);
        }
        if (rru.aac(rqy2, n)) {
            rra2.cqfu = this.app(1, n);
        }
        return rra2;
    }

    private void aaa(rra rra2, double d) {
        float f = rqz.aac(rra2, d);
        rra2.cqfr = this.aaa(rra2.cqfg, rra2.cqfh, 0.06f, rqz.aaa(rra2.cqfk, f, 0.85f), cqdc, new SFVector2(1.0f, 1.0f), rqz.aap(0.0f, 0.0f, 0.0f, 0.0f));
        rra2.cqfs = this.aaa(rra2.cqfg, rra2.cqfh, 0.22f, rqz.aad(rra2.cqfk, f), cqdb, new SFVector2(1.0f, 1.0f), rqz.aap(0.0f, 0.0f, 0.0f, 0.0f));
        rra2.cqfo = d;
    }

    private void aaa(rra rra2) {
        this.aaa(rra2.cqfr);
        this.aaa(rra2.cqfs);
        rra2.cqfr = null;
        rra2.cqfs = null;
    }

    private void aab(int n, double d, boolean bl) {
        rra rra2 = this.cqea[n];
        this.cqea[n] = null;
        if (rra2 == null) {
            return;
        }
        this.aac(rra2);
        rra2.cqfm = d;
        rra2.cqfn = bl;
        this.aaa(rra2);
        if (!bl) {
            rra2.cqft = new rrb[3];
            for (int i = 0; i < rra2.cqft.length; ++i) {
                float f = 0.15f + this.cqdt.nextFloat() * 0.6f;
                SFVector3 sFVector3 = this.abb(rqz.lerp(rra2.cqfg, rra2.cqfh, f), 0.8f);
                SFVector3 sFVector32 = this.abb(rqz.lerp(rra2.cqfg, rra2.cqfh, Math.min(1.0f, f + 0.08f + this.cqdt.nextFloat() * 0.12f)), 1.2f);
                rra2.cqft[i] = this.aaa(sFVector3, sFVector32, 0.05f, rqz.aae(rqz.aab(rra2.cqfk, cqdh, 0.5f), 0.9f), cqdc, new SFVector2(1.0f, 1.0f), rqz.aap(0.0f, 0.0f, 0.0f, 0.0f));
            }
        }
        this.cqeb.add(rra2);
    }

    private void aab(rra rra2) {
        if (rra2 == null) {
            return;
        }
        this.aac(rra2);
        this.aaa(rra2.cqfp);
        this.aaa(rra2.cqfq);
        this.aaa(rra2);
        if (rra2.cqft != null) {
            for (rrb rrb2 : rra2.cqft) {
                this.aaa(rrb2);
            }
        }
        rra2.cqfp = null;
        rra2.cqfq = null;
        rra2.cqft = null;
    }

    private void aaa(rra rra2, rqy rqy2) {
        if (rra2 == null) {
            return;
        }
        float[] fArray = rpk.fhw(rpk.aaa(rqy2.fjo(rra2.cqff)));
        if (rqz.aaa(fArray, rra2.cqfk)) {
            return;
        }
        rra2.cqfk = fArray;
        float f = rqz.aac(rra2, this.cqdy);
        this.aaa(rra2.cqfp, 0.075f * rqz.bgh(f), rqz.aab(fArray, f));
        this.aaa(rra2.cqfq, 0.3f * rqz.bgh(f), rqz.aac(fArray, f));
    }

    private void anx(double d) {
        SFVector3 sFVector3 = this.xpq();
        for (rra rra2 : this.cqea) {
            if (rra2 == null) continue;
            this.aaa(rra2, d, sFVector3);
        }
        Iterator iterator = this.cqeb.iterator();
        while (iterator.hasNext()) {
            rra rra3 = (rra)iterator.next();
            if (!this.aab(rra3, d)) continue;
            this.aab(rra3);
            iterator.remove();
        }
        this.aoc(d);
        if (this.cqen >= 0.0 && d - this.cqen >= 5.0) {
            this.cqen = -1.0;
            if (this.cqdz == null || !this.cqdz.xms()) {
                this.xpg();
            }
        }
    }

    private void aaa(rra rra2, double d, SFVector3 sFVector3) {
        float f;
        float f2;
        float f3 = rqz.aac(rra2, d);
        if (!rra2.cqfl) {
            this.aaa(rra2.cqfp, 0.075f * rqz.bgh(f3), rqz.aab(rra2.cqfk, f3));
            this.aaa(rra2.cqfq, 0.3f * rqz.bgh(f3), rqz.aac(rra2.cqfk, f3));
            if (f3 >= 1.0f) {
                rra2.cqfl = true;
            }
        }
        float f4 = rqz.aaa(rra2, sFVector3);
        if (rra2.cqfr == null && f4 <= 200.0f) {
            this.aaa(rra2, d);
        } else if (rra2.cqfr != null && f4 > 210.0f) {
            this.aaa(rra2);
        }
        if (rra2.cqfr != null && d >= rra2.cqfo) {
            rra2.cqfo = d + 0.15;
            f2 = 0.05f + this.cqdt.nextFloat() * 0.65f;
            f = Math.min(1.0f, f2 + 0.12f + this.cqdt.nextFloat() * 0.18f);
            rra2.cqfr.cqfv = this.abb(rqz.lerp(rra2.cqfg, rra2.cqfh, f2), 0.8f);
            rra2.cqfr.cqfw = this.abb(rqz.lerp(rra2.cqfg, rra2.cqfh, f), 0.8f);
            rra2.cqfr.cqfy = rqz.aaa(rra2.cqfk, f3, 0.5f + this.cqdt.nextFloat() * 0.45f);
            this.aaa(rra2.cqfr, 24);
        }
        if (rra2.cqfs != null) {
            f2 = Math.min(1.0f, 4.0f / Math.max(4.0f, rqz.abf(rra2.cqfg, rra2.cqfh)));
            f = (float)((d - rra2.cqfi) / 1.2 % 1.0);
            float f5 = f * (1.0f - f2);
            rra2.cqfs.cqfv = rqz.lerp(rra2.cqfg, rra2.cqfh, f5);
            rra2.cqfs.cqfw = rqz.lerp(rra2.cqfg, rra2.cqfh, f5 + f2);
            rra2.cqfs.cqfy = rqz.aad(rra2.cqfk, f3);
            this.aaa(rra2.cqfs, 24);
        }
    }

    private boolean aab(rra rra2, double d) {
        double d2 = d - rra2.cqfm;
        if (rra2.cqfn) {
            SFColorRGBA sFColorRGBA;
            SFColorRGBA sFColorRGBA2;
            float f;
            if (d2 >= 1.6) {
                return true;
            }
            if (d2 < 0.6) {
                float f2 = (float)(d2 / 0.6);
                f = 1.0f + 1.5f * f2;
                sFColorRGBA2 = rqz.aae(rqz.aab(rra2.cqfk, cqdi, Math.max(0.7f, f2)), 1.0f);
                sFColorRGBA = rqz.aae(rqz.aab(rra2.cqfk, cqdi, f2), 0.55f + 0.45f * f2);
            } else {
                float f3 = 1.0f - (float)((d2 - 0.6) / 1.0);
                f = 2.5f;
                sFColorRGBA2 = rqz.aae(cqdi, f3);
                sFColorRGBA = rqz.aae(cqdi, f3);
            }
            this.aaa(rra2.cqfp, 0.075f * f, sFColorRGBA2);
            this.aaa(rra2.cqfq, 0.3f * f, sFColorRGBA);
            return false;
        }
        if (d2 >= 0.6) {
            return true;
        }
        float f = 1.0f - (float)(d2 / 0.6);
        float f4 = this.cqdt.nextFloat() < 0.5f ? 1.0f : 0.2f;
        this.aaa(rra2.cqfp, 0.075f, rqz.aab(rra2.cqfk, f * f4));
        this.aaa(rra2.cqfq, 0.3f, rqz.aac(rra2.cqfk, f * f4));
        if (rra2.cqft != null) {
            for (rrb rrb2 : rra2.cqft) {
                this.aaa(rrb2, 0.05f, rqz.aae(rqz.aab(rra2.cqfk, cqdh, 0.5f), 0.9f * f));
            }
        }
        return false;
    }

    private static float aac(rra rra2, double d) {
        return rpx.aae(rra2.cqfj, d - rra2.cqfi);
    }

    private static float bgh(float f) {
        return Math.max(0.05f, f);
    }

    private static SFColorRGBA aab(float[] fArray, float f) {
        return rqz.aae(rqz.aab(fArray, cqdh, 0.7f), 0.95f * f);
    }

    private static SFColorRGBA aac(float[] fArray, float f) {
        return rqz.aae(fArray, 0.55f * f);
    }

    private static SFColorRGBA aaa(float[] fArray, float f, float f2) {
        return rqz.aae(rqz.aab(fArray, cqdh, 0.4f), f2 * f);
    }

    private static SFColorRGBA aad(float[] fArray, float f) {
        return rqz.aae(rqz.aab(fArray, cqdh, 0.55f), 0.9f * f);
    }

    private void aac(rqy rqy2) {
        boolean bl = rqy2.xms();
        for (int i = 0; i < this.cqec.length; ++i) {
            if (bl && this.cqec[i] == null) {
                this.cqec[i] = this.aba(this.fjy(i), 4.0f);
                this.cqed[i] = null;
                continue;
            }
            if (bl) continue;
            this.fjt(i);
        }
        if ((bl || this.cqen >= 0.0) && this.cqee == null) {
            this.cqee = this.aba(this.xpo(), 6.0f);
            this.cqef = null;
        } else if (!bl && this.cqen < 0.0) {
            this.xpg();
        }
    }

    private void any(double d) {
        float[] fArray;
        for (int i = 0; i < this.cqec.length; ++i) {
            float[] fArray2;
            if (this.cqec[i] == null || this.cqdz == null || rqz.aab(fArray2 = this.aao(i, d), this.cqed[i])) continue;
            this.cqed[i] = fArray2;
            rqz.aaa(this.cqec[i], fArray2);
        }
        if (this.cqee != null && !rqz.aab(fArray = this.anz(d), this.cqef)) {
            this.cqef = fArray;
            rqz.aaa(this.cqee, fArray);
        }
    }

    private float[] aao(int n, double d) {
        float f;
        float[] fArray = this.cqdz.fjn(n) ? rqz.aab(cqdk, cqdj, rqz.aaq(d, 2.0)) : (this.cqdz.fjm(n) != 0 ? rpk.aab(this.cqdz.fjq(n)) : (this.cqdz.fjl(n) != 0 ? rpk.aab(this.cqdz.fjp(n)) : rpk.fhw(-1)));
        rra rra2 = this.cqea[n];
        float f2 = f = rra2 == null ? 0.0f : 1.0f - rqz.aac(rra2, d);
        if (f > 0.0f) {
            fArray = rqz.aab(fArray, cqdh, f);
        }
        return new float[]{fArray[0], fArray[1], fArray[2], rpx.aaa(this.cqdz, n, f)};
    }

    private float[] anz(double d) {
        return rpu.aaa(this.cqdz, this.aoa(d), this.cqeo, d);
    }

    private float aoa(double d) {
        if (this.cqen < 0.0) {
            return -1.0f;
        }
        return (float)Math.max(0.0, Math.min(1.0, (d - this.cqen) / 5.0));
    }

    private dwh aba(SFVector3 sFVector3, float f) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (ekm2 == null || sFVector3 == null) {
            return null;
        }
        dwh dwh2 = new dwh();
        dwh2.setObjectType(22);
        dwh2.ams(false);
        dwh2.setGUID(ekm2.kbu());
        dwh2.setPosition(new SFVector3(sFVector3));
        dwh2.setInnerOn(false);
        dwh2.setOuterOn(true);
        dwh2.setInnerRadius(0.0f);
        dwh2.setOuterRadius(f);
        dwh2.setInnerColor(rqz.aae(rpk.cpky, 1.0f));
        dwh2.setInnerIntensity(0.15f);
        dwh2.setOuterColorNumber(65);
        ekm2.aaa(dwh2);
        return dwh2;
    }

    private static void aaa(dwh dwh2, float[] fArray) {
        dwh2.setInnerColor(rqz.aae(fArray, 1.0f));
        dwh2.setInnerIntensity(rqz.bgi(fArray[3]));
        dwh2.updateObject();
    }

    private void fjt(int n) {
        this.aaa(this.cqec[n]);
        this.cqec[n] = null;
        this.cqed[n] = null;
    }

    private void xpg() {
        this.aaa(this.cqee);
        this.cqee = null;
        this.cqef = null;
    }

    private void aaa(dwh dwh2) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (dwh2 != null && ekm2 != null) {
            ekm2.aoi(dwh2.getGUID());
        }
    }

    private void aob(double d) {
        float f;
        boolean bl;
        String string;
        boolean bl2;
        cjc cjc2 = this.cqds.gdz();
        boolean bl3 = bl2 = cjc2 != null && cjc2.gas();
        if (bl2 && !this.cqei) {
            this.cqeh = true;
        }
        this.cqei = bl2;
        String string2 = string = cjc2 == null ? null : cjc2.getFileName();
        if (string != this.cqek) {
            this.cqek = string;
            this.cqel = rrf.cnn(string);
        }
        if ((bl = rpu.aab(this.cqdz, f = this.aoa(d))) && !this.cqel) {
            this.cqem = null;
            if (this.cqeg && (this.cqeh || this.cqej == null || this.cqej[0] != 1.0f || this.cqej[1] != 1.0f || this.cqej[2] != 1.0f || this.cqej[3] != 1.0f)) {
                this.aao(1.0f, 1.0f, 1.0f, 1.0f);
            }
            if (!this.cqeh) {
                this.cqeg = false;
            }
            return;
        }
        if (bl) {
            if (!bl2 || !this.cqeh && this.cqem == this.cqdz) {
                return;
            }
            this.cqem = this.cqdz;
        } else {
            this.cqem = null;
        }
        float[] fArray = rpu.aab(this.cqdz, f, this.cqeo, d);
        if (this.cqeh || !rqz.aab(fArray, this.cqej)) {
            this.aao(fArray[0], fArray[1], fArray[2], fArray[3]);
        }
        this.cqeg = true;
    }

    private void aao(float f, float f2, float f3, float f4) {
        if (!this.aaa(this.cqds.gdz(), f, f2, f3, f4)) {
            this.cqeh = true;
            return;
        }
        this.cqej = new float[]{f, f2, f3, f4};
        this.cqeh = false;
    }

    private boolean aaa(cjc cjc2, float f, float f2, float f3, float f4) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (cjc2 == null || ekm2 == null || !cjc2.gas() || cjc2.gau() == null) {
            return false;
        }
        mnj mnj2 = (mnj)ekm2.aae(3589);
        if (mnj2 == null) {
            return false;
        }
        mnj2.avf(false);
        mnj2.bjk(false);
        mnj2.ahm(cjc2.gau());
        mnj2.blu(this.cqds.getGUID());
        mnj2.alc(0);
        mnj2.dto(0);
        mnj2.aab(rqz.aap(rqz.bgi(f), rqz.bgi(f2), rqz.bgi(f3), rqz.bgi(f4)));
        mnj2.aaa(new nmh());
        mnj2.dtn(1);
        ekm2.aaa(mnj2);
        return true;
    }

    private static rrc[] xph() {
        rrc[] rrcArray = new rrc[3];
        for (int i = 0; i < rrcArray.length; ++i) {
            rrcArray[i] = new rrc();
        }
        return rrcArray;
    }

    private void aab(rqy rqy2, double d) {
        int n = rpp.xkd();
        if (this.cqez || n != this.cqfa) {
            this.cqez = false;
            this.cqfa = n;
            this.xpi();
            this.cqfd = d + 10.0;
        }
        if (this.cqfd >= 0.0 && d >= this.cqfd) {
            this.cqfd = -1.0;
            this.xpj();
        }
        boolean bl = this.cqen >= 0.0;
        boolean bl2 = this.cqfb || bl || bl != this.cqfc;
        this.cqfc = bl;
        for (int i = 0; i < this.cqey.length; ++i) {
            boolean bl3;
            rrc rrc2 = this.cqey[i];
            boolean bl4 = bl3 = rrc2.cqgb != null && rrc2.cqgb.gas();
            if (bl3 && !rrc2.plc) {
                rrc2.cqfk = null;
            }
            rrc2.plc = bl3;
            if (!bl3 || rrc2.cqfk != null) continue;
            bl2 = true;
        }
        if (!bl2) {
            return;
        }
        this.cqfb = false;
        float f = this.aoa(d);
        for (int i = 0; i < this.cqey.length; ++i) {
            float[] fArray;
            rrc rrc3 = this.cqey[i];
            if (!rrc3.plc) continue;
            float[] fArray2 = fArray = i == 3 ? rpu.aaa(rqy2, f, this.cqeo) : rpu.aaa(rqy2, i);
            if (rrc3.cqfk != null && rqz.aab(fArray, rrc3.cqfk)) continue;
            rrc3.cqfk = (float[])(this.aaa(rrc3.cqgb.xke(), fArray[0], fArray[1], fArray[2], 1.0f) ? fArray : null);
        }
    }

    private void xpi() {
        for (int i = 0; i < this.cqey.length; ++i) {
            SFVector3 sFVector3 = this.fjv(i);
            rpq rpq2 = sFVector3 == null ? null : rpp.aaa(rqz.fju(i), sFVector3.x, sFVector3.y, sFVector3.z, 2.0f);
            rrc rrc2 = this.cqey[i];
            if (rpq2 == rrc2.cqgb) continue;
            rrc2.cqgb = rpq2;
            rrc2.plc = false;
            rrc2.cqfk = null;
        }
    }

    private void xpj() {
        if (this.cqfe || this.cpsx == null) {
            return;
        }
        int n = 0;
        for (int i = 0; i < this.cqey.length; ++i) {
            if (this.cqey[i].cqgb == null) continue;
            ++n;
        }
        if (n == this.cqey.length) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        for (int i = 0; i < this.cqey.length; ++i) {
            if (this.cqey[i].cqgb != null) continue;
            SFVector3 sFVector3 = this.fjv(i);
            rpq rpq2 = sFVector3 == null ? null : rpp.aaa(rqz.fju(i), sFVector3.x, sFVector3.y, sFVector3.z, 30.0f);
            bl |= rpq2 != null;
            stringBuilder.append(stringBuilder.length() == 0 ? "" : "; ").append((String)(i == 3 ? "ring" : "altar " + rpn.fia(i))).append(" at ").append(sFVector3).append((String)(rpq2 == null ? ": no prop within 30 m" : ": nearest prop " + (double)Math.round(Math.sqrt(rpq2.abt(sFVector3.x, sFVector3.y, sFVector3.z)) * 10.0) / 10.0 + " m away"));
        }
        if (n == 0 && !bl) {
            return;
        }
        this.cqfe = true;
        if (cqdp.add(this.cpsx.Name)) {
            nhv.aav(4, cqcb, this.cpsx.Name + ": rune model(s) not within 2 m of their site, left untinted: " + String.valueOf(stringBuilder));
        }
    }

    private static int fju(int n) {
        return n == 3 ? 2 : 1;
    }

    private SFVector3 fjv(int n) {
        if (n == 3) {
            return this.xls();
        }
        rpn rpn2 = this.cpsx == null ? null : this.cpsx.getRuneSite();
        return rpn2 == null ? null : new SFVector3(rpn2.fib(n), rpn2.fic(n), rpn2.fid(n));
    }

    private void xpk() {
        for (int i = 0; i < this.cqey.length; ++i) {
            this.cqey[i].cqgb = null;
            this.cqey[i].plc = false;
            this.cqey[i].cqfk = null;
        }
        this.cqez = true;
        this.cqfb = true;
        this.cqfc = false;
        this.cqfd = -1.0;
    }

    private void aac(rqy rqy2, double d) {
        gsk gsk2;
        this.cqen = d;
        this.cqeo = rpk.aab(rqy2.xnm());
        if (this.cqee == null) {
            this.cqee = this.aba(this.xpo(), 6.0f);
            this.cqef = null;
        }
        ekm ekm2 = this.cqds.getMessageDelegator();
        SFVector3 sFVector3 = this.xls();
        int n = SFSpecialEffectConstants.ago(cqdd);
        if (ekm2 == null || sFVector3 == null || n <= 0) {
            return;
        }
        if (this.cqep != null && d - this.cqeq < 2.4) {
            this.axb(this.cqep);
        }
        if ((gsk2 = (gsk)ekm2.aap(13057, this.cqds.getGUID(), net.bpfw)) == null) {
            return;
        }
        this.cqep = ekm2.azx(net.bpfw);
        gsk2.SpecialEffectType = n;
        gsk2.hjp = this.cqep;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetPosition = new SFVector3(sFVector3);
        gsk2.ajtk = 0;
        ekm2.abd(gsk2);
        this.cqeq = d;
        this.cqer = false;
    }

    private void aoc(double d) {
        if (this.cqep == null) {
            return;
        }
        double d2 = d - this.cqeq;
        if (!this.cqer && d2 <= 1.0) {
            SFObject sFObject;
            ekm ekm2 = this.cqds.getMessageDelegator();
            SFObject sFObject2 = sFObject = ekm2 == null || ekm2.kbw() == null ? null : ekm2.kbw().kbs().aad(this.cqep);
            if (sFObject instanceof SFSpecialEffectMeshSimple) {
                SFSpecialEffectMeshSimple sFSpecialEffectMeshSimple = (SFSpecialEffectMeshSimple)sFObject;
                float[] fArray = this.cqeo == null ? cqdi : this.cqeo;
                sFSpecialEffectMeshSimple.setMeshStartColor(rqz.aae(fArray, 1.0f));
                sFSpecialEffectMeshSimple.setMeshEndColor(rqz.aae(fArray, 0.0f));
                sFSpecialEffectMeshSimple.setMeshStartScale(2.0f);
                sFSpecialEffectMeshSimple.setMeshEndScale(30.0f);
                this.cqer = true;
            }
        }
        if (d2 >= 2.4) {
            this.cqep = null;
        }
    }

    private void axb(SFGUID sFGUID) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (sFGUID == null || ekm2 == null) {
            return;
        }
        gsm gsm2 = (gsm)ekm2.aap(13058, this.cqds.getGUID(), net.bpfw);
        if (gsm2 == null) {
            return;
        }
        gsm2.ajtn = 1;
        gsm2.hjp = sFGUID;
        ekm2.abd(gsm2);
    }

    private void aac(rqy rqy2, rqy rqy3) {
        int n = rru.aad(rqy2, rqy3);
        int n2 = rru.aad(rqy3, this.cqex);
        boolean bl = rru.apr(this.cqew, n2);
        this.cqex = rru.aae(rqy3, this.cqex);
        this.fjw(n2);
        if ((n & 1) != 0) {
            this.app(5, -1);
        }
        for (int i = 0; i < 3; ++i) {
            if (!rru.aps(n, i)) continue;
            this.app(6, i);
        }
        if (bl) {
            this.app(7, -1);
        }
        if ((n & 2) != 0) {
            this.app(8, -1);
        }
        if ((n & 4) != 0) {
            this.app(9, -1);
        }
    }

    private void fjw(int n) {
        if (n == this.cqew) {
            return;
        }
        this.axb(this.cqev);
        this.cqev = n > 0 ? this.app(rru.fkl(n), -1) : null;
        this.cqew = n;
    }

    private void xpl() {
        this.axb(this.cqeu);
        this.cqeu = null;
        this.fjw(0);
        this.cqex = 0;
    }

    private void aac(rra rra2) {
        this.axb(rra2.cqfu);
        rra2.cqfu = null;
    }

    private SFGUID app(int n, int n2) {
        SFVector3 sFVector3;
        ekm ekm2 = this.cqds.getMessageDelegator();
        int n3 = this.fjx(n);
        if (ekm2 == null || n3 <= 0) {
            return null;
        }
        SFVector3 sFVector32 = sFVector3 = n2 == -1 ? this.xpo() : this.fjy(n2);
        if (sFVector3 == null) {
            return null;
        }
        gsk gsk2 = (gsk)ekm2.aap(13057, this.cqds.getGUID(), net.bpfw);
        if (gsk2 == null) {
            return null;
        }
        SFGUID sFGUID = ekm2.azx(net.bpfw);
        gsk2.SpecialEffectType = n3;
        gsk2.hjp = sFGUID;
        gsk2.StartTime = 0.0;
        gsk2.ajti = true;
        gsk2.TargetPosition = sFVector3;
        gsk2.ajtk = 0;
        ekm2.abd(gsk2);
        return sFGUID;
    }

    private int fjx(int n) {
        if (n < 0 || n >= this.cqet.length) {
            return -1;
        }
        int n2 = this.cqet[n];
        if (n2 != 0) {
            return n2;
        }
        String string = rru.fkk(n);
        int n3 = n2 = SFSpecialEffectConstants.arl(string) ? SFSpecialEffectConstants.ago(string) : -1;
        if (n2 <= 0) {
            n2 = -1;
            if (cqdq.add(string)) {
                nhv.aav(4, cqcb, "sound " + string + " is not a special effect in this client's data: it stays silent");
            }
        }
        this.cqet[n] = n2;
        return n2;
    }

    private void xpm() {
        if (this.cqdz == null || !this.cqdz.xms()) {
            this.xpn();
            return;
        }
        SFVector3 sFVector3 = this.xpp();
        SFVector3 sFVector32 = this.xls();
        if (sFVector3 == null || sFVector32 == null) {
            this.xpn();
            return;
        }
        double d = SFVector3.distance(sFVector3, sFVector32);
        if (!rqk.aaf(this.cqes, d)) {
            this.xpn();
            return;
        }
        rrq rrq2 = this.cqdz.xnn();
        rqk.aaa(this.cqds.getGUID(), new rqk(this.cqds.getGUID(), this.cpsx.Name, rrq2 == null ? "" : rrq2.getDisplayName(), d, this.cqdz, this.cpwu, this.cpwv));
        this.cqes = true;
    }

    private void xpn() {
        if (!this.cqes) {
            return;
        }
        rqk.bxo(this.cqds.getGUID());
        this.cqes = false;
    }

    private SFVector3 xls() {
        cjc cjc2 = this.cqds.gdz();
        return cjc2 == null ? null : cjc2.gaw();
    }

    private SFVector3 fjy(int n) {
        rpn rpn2;
        rpn rpn3 = rpn2 = this.cpsx == null ? null : this.cpsx.getRuneSite();
        if (rpn2 == null) {
            return null;
        }
        return new SFVector3(rpn2.fib(n), rpn2.fic(n) + rpn2.fif(n), rpn2.fid(n));
    }

    private SFVector3 xpo() {
        rpn rpn2 = this.cpsx == null ? null : this.cpsx.getRuneSite();
        SFVector3 sFVector3 = this.xls();
        if (rpn2 == null || sFVector3 == null) {
            return null;
        }
        return new SFVector3(sFVector3.x, sFVector3.y + rpn2.xjy(), sFVector3.z);
    }

    private SFVector3 xpp() {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (ekm2 == null || ekm2.kbw() == null) {
            return null;
        }
        SFObject sFObject = ekm2.kbw().kbs().aad(net.bpbq);
        if (!(sFObject instanceof cgk)) {
            return null;
        }
        cuv cuv2 = ((cgk)sFObject).fvk();
        if (cuv2 == null || cuv2.gdz() == null) {
            return null;
        }
        return cuv2.gdz().gaw();
    }

    private SFVector3 xpq() {
        SFVector3 sFVector3 = chn.getCameraPosition();
        if (sFVector3 == null || sFVector3.x == 0.0f && sFVector3.y == 0.0f && sFVector3.z == 0.0f) {
            return this.xpp();
        }
        return sFVector3;
    }

    private static float aaa(rra rra2, SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return 0.0f;
        }
        float f = rra2.cqfh.x - rra2.cqfg.x;
        float f2 = rra2.cqfh.y - rra2.cqfg.y;
        float f3 = rra2.cqfh.z - rra2.cqfg.z;
        float f4 = f * f + f2 * f2 + f3 * f3;
        float f5 = f4 <= 0.0f ? 0.0f : ((sFVector3.x - rra2.cqfg.x) * f + (sFVector3.y - rra2.cqfg.y) * f2 + (sFVector3.z - rra2.cqfg.z) * f3) / f4;
        f5 = Math.max(0.0f, Math.min(1.0f, f5));
        return SFVector3.distance(sFVector3, rqz.lerp(rra2.cqfg, rra2.cqfh, f5));
    }

    private rrb aaa(SFVector3 sFVector3, SFVector3 sFVector32, float f, SFColorRGBA sFColorRGBA, String string, SFVector2 sFVector2, nmh nmh2) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (ekm2 == null) {
            return null;
        }
        rrb rrb2 = new rrb();
        rrb2.lkt = ekm2.kbu();
        rrb2.avv = new SFVector3(sFVector3);
        rrb2.cqfv = new SFVector3(sFVector3);
        rrb2.cqfw = new SFVector3(sFVector32);
        rrb2.cqfx = f;
        rrb2.cqfy = sFColorRGBA;
        rrb2.Texture = string;
        rrb2.cqfz = sFVector2;
        rrb2.cqga = nmh2;
        this.aaa(rrb2, 1);
        return rrb2;
    }

    private void aaa(rrb rrb2, float f, SFColorRGBA sFColorRGBA) {
        if (rrb2 == null) {
            return;
        }
        rrb2.cqfx = f;
        rrb2.cqfy = sFColorRGBA;
        this.aaa(rrb2, 18);
    }

    private void aaa(rrb rrb2) {
        if (rrb2 == null || rrb2.lkt == null) {
            return;
        }
        SFGUID sFGUID = rrb2.lkt;
        boolean bl = this.aaa(rrb2, 256);
        rrb2.lkt = null;
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (bl && ekm2 != null) {
            ekm2.bel(sFGUID);
        }
    }

    private boolean aaa(rrb rrb2, int n) {
        ekm ekm2 = this.cqds.getMessageDelegator();
        if (rrb2 == null || rrb2.lkt == null || ekm2 == null) {
            return false;
        }
        miw miw2 = (miw)ekm2.aae(1031);
        if (miw2 == null) {
            return false;
        }
        miw2.avf(false);
        miw2.bjk(false);
        miw2.ayg(false);
        miw2.blu(this.cqds.getGUID());
        miw2.ahm(rrb2.lkt);
        miw2.setPosition(new SFVector3(rrb2.avv));
        miw2.setRotation(new nir());
        miw2.setTransformPoints(true);
        miw2.aak(new SFVector3[]{rqz.abe(rrb2.cqfv, rrb2.avv), rqz.abe(rrb2.cqfw, rrb2.avv)});
        miw2.setLineWidth(rrb2.cqfx);
        miw2.setConstantSize(false);
        miw2.setGlobalColor(rrb2.cqfy);
        miw2.setTextureName(rrb2.Texture);
        miw2.setHasTexture(true);
        miw2.setUVScale(new SFVector2(rrb2.cqfz));
        miw2.setAmbientColor(new nmh(rrb2.cqga));
        miw2.dqi(n);
        ekm2.aaa(miw2);
        return true;
    }

    private static nmh aap(float f, float f2, float f3, float f4) {
        return new nmh(f4, f, f2, f3);
    }

    private static SFVector3 abe(SFVector3 sFVector3, SFVector3 sFVector32) {
        return new SFVector3(sFVector3.x - sFVector32.x, sFVector3.y - sFVector32.y, sFVector3.z - sFVector32.z);
    }

    private static SFVector3 lerp(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        return new SFVector3(sFVector3.x + (sFVector32.x - sFVector3.x) * f, sFVector3.y + (sFVector32.y - sFVector3.y) * f, sFVector3.z + (sFVector32.z - sFVector3.z) * f);
    }

    private SFVector3 abb(SFVector3 sFVector3, float f) {
        return new SFVector3(sFVector3.x + (this.cqdt.nextFloat() * 2.0f - 1.0f) * f, sFVector3.y + (this.cqdt.nextFloat() * 2.0f - 1.0f) * f, sFVector3.z + (this.cqdt.nextFloat() * 2.0f - 1.0f) * f);
    }

    private static float abf(SFVector3 sFVector3, SFVector3 sFVector32) {
        return SFVector3.distance(sFVector3, sFVector32);
    }

    private static float[] aab(float[] fArray, float[] fArray2, float f) {
        float f2 = rqz.bgi(f);
        return new float[]{fArray[0] + (fArray2[0] - fArray[0]) * f2, fArray[1] + (fArray2[1] - fArray[1]) * f2, fArray[2] + (fArray2[2] - fArray[2]) * f2};
    }

    private static float aaq(double d, double d2) {
        return (float)(0.5 + 0.5 * Math.sin(Math.PI * 2 * d2 * d));
    }

    private static float bgi(float f) {
        return f < 0.0f ? 0.0f : (f > 1.0f ? 1.0f : f);
    }

    private static SFColorRGBA aae(float[] fArray, float f) {
        return new SFColorRGBA(rqz.bgi(fArray[0]), rqz.bgi(fArray[1]), rqz.bgi(fArray[2]), rqz.bgi(f));
    }

    private static boolean aaa(float[] fArray, float[] fArray2) {
        return fArray != null && fArray2 != null && fArray[0] == fArray2[0] && fArray[1] == fArray2[1] && fArray[2] == fArray2[2];
    }

    private static boolean aab(float[] fArray, float[] fArray2) {
        if (fArray == null || fArray2 == null || fArray.length != fArray2.length) {
            return false;
        }
        for (int i = 0; i < fArray.length; ++i) {
            if (!(Math.abs(fArray[i] - fArray2[i]) > 0.01f)) continue;
            return false;
        }
        return true;
    }
}

