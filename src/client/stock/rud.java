// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

final class rud
extends rua {
    private final rva crlr;
    final SFGuiDarkfall crls;
    private final ruu crlt;
    private final Runnable crlu = new rue(this);

    rud(rva rva2, SFGuiDarkfall sFGuiDarkfall) {
        this.crlr = rva2;
        this.crls = sFGuiDarkfall;
        this.crlt = new ruu(sFGuiDarkfall);
    }

    @Override
    String xup() {
        return "mastery";
    }

    @Override
    int xuq() {
        return 2;
    }

    @Override
    boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        return this.crlt.aae(sFGuiManagerDarkfall, d);
    }

    @Override
    rwv aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        return this.crlt.aaf(sFGuiManagerDarkfall, d);
    }

    @Override
    rwt aaa(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl) {
        if (this.crlt.aab(rwv2)) {
            return new rwt(sFGuiDarkfall, rwv2, qxr2, bl, this.crlt.xwd(), this.crlt, "Open Mastery", this.crlu);
        }
        return new rwt(sFGuiDarkfall, rwv2, qxr2, bl, this.crlt.xwd(), this.crlt);
    }

    @Override
    String aaa(rwt rwt2) {
        return this.crlt.xwe();
    }

    @Override
    String aab(rwt rwt2) {
        return this.crlt.xwf();
    }

    @Override
    int xur() {
        return this.crlt.xwg();
    }

    @Override
    String xus() {
        return this.crlt.xus();
    }

    @Override
    String aac(rwt rwt2) {
        return "";
    }

    @Override
    boolean aaa(rwt rwt2, rub rub2) {
        return this.crlt.aaa(rwt2, rub2);
    }

    @Override
    boolean aaa(rwv rwv2, double d) {
        return this.crlt.aaa(rwv2);
    }

    @Override
    boolean aog(double d) {
        return this.crlt.aaf(d, this.crlr.xxl());
    }

    @Override
    boolean aae(double d, boolean bl) {
        return !bl && this.crlr.xxk().aoj(d) && !this.crlr.aok(d);
    }

    @Override
    boolean aoh(double d) {
        return this.crlr.xxk().aoj(d) && !this.crlr.aok(d) && this.crlt.aaf(d, this.crlr.xxl());
    }

    @Override
    int aad(rwt rwt2) {
        return this.crlt.aae(rwt2) && !this.crls.ciht.mfm() ? 1 : 0;
    }

    @Override
    rwv aaa(rwv rwv2, boolean bl) {
        return this.crlt.aab(rwv2, bl);
    }

    @Override
    void clear() {
        this.crlt.clear();
    }
}

