// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;

public class ddf
extends ddg {
    private boolean tsj = true;
    public static final boolean tsk = true;
    private float tsl = 100.0f;
    public static final float tsm = 100.0f;
    public static final float tsn = 90.0f;
    public static final float tso = 120.0f;
    public static float tsp = 100.0f;
    public static final int clbz = 380;
    public static final int clca = 380;
    public static final int clcb = 760;
    public static final int clcc = 10;
    private int clcd = 380;
    public static final boolean como = false;
    private boolean comp = false;
    public static final float tsq = 100.0f;
    public static final float tsr = 10.0f;
    public static final float tss = 400.0f;
    private float tst = 100.0f;
    public static final float tsu = 200.0f;
    public static final float tsv = 20.0f;
    public static final float tsw = 1000.0f;
    private float tsx = 10.0f;
    public static final float tsy = 10.0f;
    public static final float tsz = 1.0f;
    public static final float tta = 100.0f;
    private boolean ttb = this.tsj;
    private boolean ttc = true;
    public static final boolean ttd = true;
    public static final int tte = 30;
    private int ttf = 30;
    public static final int ttg = 15;
    public static final int tth = 120;
    private static final float tti = 100.0f;
    private static final float ttj = 50.0f;

    @Override
    public void aaa(dbk dbk2) {
        if (dbk2.iai().sse() != this.idi()) {
            this.aqi(dbk2.iai().sse());
            this.idp();
        }
        if (dbk2.iaj().sta() != this.idk()) {
            this.ajx(dbk2.iaj().sta());
            this.idp();
        }
        if (dbk2.iak().sta() != this.idl()) {
            this.ajy(dbk2.iak().sta());
            this.idp();
        }
        if (dbk2.ial().sta() != this.idm()) {
            this.ajz(dbk2.ial().sta());
            this.idp();
        }
        if (dbk2.ibo().sse() != this.idj()) {
            this.aqj(dbk2.ibo().sse());
            this.idq();
        }
        if (dbk2.ibn().sti() != this.idn()) {
            this.bpm(dbk2.ibn().sti());
            this.idr();
        }
        float f = this.ido();
        if (dbk2.ibl().sta() != f) {
            this.aka(dbk2.ibl().sta());
            this.ids();
        }
        if (dbk2.wed().sti() != this.wee()) {
            this.erx(dbk2.wed().sti());
            this.wef();
        }
        if (dbk2.xfd().sse() != this.xfg()) {
            this.bxj(dbk2.xfd().sse());
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iai().bqe(this.idi());
        dbk2.iaj().ayr(this.idk());
        dbk2.iak().ayr(this.idl());
        dbk2.ial().ayr(this.idm());
        dbk2.ibo().bqe(this.idj());
        dbk2.ibn().eag(this.idn());
        dbk2.ibl().ayr(this.ido());
        dbk2.wed().eag(this.wee());
        dbk2.xfd().bqe(this.xfg());
    }

    public boolean idi() {
        return this.tsj;
    }

    public void aqi(boolean bl) {
        this.ttb = this.tsj = bl;
    }

    public final boolean idj() {
        return this.ttc;
    }

    public final void aqj(boolean bl) {
        this.ttc = bl;
    }

    public float idk() {
        return this.tsl;
    }

    public void ajx(float f) {
        if (f < 10.0f) {
            f = 10.0f;
        }
        if (f > 400.0f) {
            f = 400.0f;
        }
        this.tsl = f;
    }

    public float idl() {
        return this.tst;
    }

    public void ajy(float f) {
        if (f < 20.0f) {
            f = 20.0f;
        }
        if (f > 1000.0f) {
            f = 1000.0f;
        }
        this.tst = f;
    }

    public float idm() {
        return this.tsx;
    }

    public void ajz(float f) {
        if (f < 1.0f) {
            f = 1.0f;
        }
        if (f > 100.0f) {
            f = 100.0f;
        }
        this.tsx = f;
    }

    public final int idn() {
        return this.ttf;
    }

    public final float ido() {
        return tsp;
    }

    public final void bpm(int n) {
        if (n < 15) {
            n = 15;
        }
        if (n > 120) {
            n = 120;
        }
        this.ttf = n;
    }

    public final void aka(float f) {
        if (f > 120.0f) {
            f = 120.0f;
        }
        if (f < 90.0f) {
            f = 90.0f;
        }
        tsp = f;
    }

    public final int wee() {
        return this.clcd;
    }

    public final void erx(int n) {
        if (n > 760) {
            n = 760;
        }
        if (n < 380) {
            n = 380;
        }
        this.clcd = n;
    }

    private void idp() {
        mev mev2 = this.dvt();
        mev2.dnb(18);
        mev2.bjr(this.idi());
        mev2.aus(this.idk());
        mev2.auo(1.0f / this.idl());
        mev2.bjq(this.ttb);
        mev2.auw(100.0f);
        mev2.auy(50.0f);
        this.MessageDelegator.aab(mev2);
    }

    private void idq() {
        mev mev2 = this.dvt();
        mev2.dnb(4096);
        mev2.bjw(this.idj());
        this.MessageDelegator.aab(mev2);
    }

    private void idr() {
        mev mev2 = this.dvt();
        mev2.dnb(64);
        mev2.ava(this.idn());
        this.MessageDelegator.aab(mev2);
    }

    public boolean xfg() {
        return this.comp;
    }

    public void bxj(boolean bl) {
        this.comp = bl;
        SFClientStateInfo.kaj().bxj(bl);
    }

    private void ids() {
        mha mha2 = this.idt();
        mha2.dpg(16);
        mha2.bgk(net.bbr);
        mha2.aof((float)Math.toRadians(this.ido()) / 2.0f);
        this.MessageDelegator.aaa(mha2);
    }

    private void wef() {
        Object object;
        float f = this.wee();
        float f2 = 1.3f;
        float f3 = 1.15f;
        SFObject sFObject = this.MessageDelegator.aad(net.bbr);
        if (sFObject instanceof dpv) {
            object = (dpv)sFObject;
            ((dpv)object).aoe(f);
            f2 = ((dpv)object).jhk();
            f3 = ((dpv)object).jhl();
        }
        object = this.idt();
        ((mha)object).dpg(98);
        ((mhc)object).bgk(net.bbr);
        ((mha)object).aoe(f);
        ((mha)object).aog(f2);
        ((mha)object).aoh(f3);
        this.MessageDelegator.aaa((mfr)object);
    }
}

