// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

final class rui
extends rua {
    private final rva crmv;
    private final rvj crmw;

    rui(rva rva2, SFGuiDarkfall sFGuiDarkfall) {
        this.crmv = rva2;
        this.crmw = new rvj(sFGuiDarkfall);
    }

    @Override
    String xup() {
        return "slayer_progress";
    }

    @Override
    boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        return this.crmw.aaa(sFGuiManagerDarkfall, d);
    }

    @Override
    rwv aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        return this.crmw.aaf(sFGuiManagerDarkfall, d);
    }

    @Override
    rwt aaa(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl) {
        return new rwt(sFGuiDarkfall, rwv2, qxr2, bl, this.crmw.xwd(), this.crmw);
    }

    @Override
    String aaa(rwt rwt2) {
        return this.crmw.xwd();
    }

    @Override
    String aab(rwt rwt2) {
        return this.crmw.xwf();
    }

    @Override
    int xur() {
        return this.crmw.xwg();
    }

    @Override
    String xus() {
        return "gui/skills/mastery_slayer01.dds";
    }

    @Override
    int xut() {
        return 32;
    }

    @Override
    String aac(rwt rwt2) {
        return "";
    }

    @Override
    boolean aaa(rwt rwt2, rub rub2) {
        return this.crmw.aaa(rwt2, rub2);
    }

    @Override
    boolean aaa(rwv rwv2, double d) {
        return this.crmw.aaa(rwv2);
    }

    @Override
    boolean aog(double d) {
        return this.crmw.aaf(d, this.crmv.xxl());
    }

    @Override
    boolean aae(double d, boolean bl) {
        return !bl && this.crmv.xxk().aoj(d) && !this.crmv.aok(d);
    }

    @Override
    boolean aoh(double d) {
        return this.crmv.xxk().aoj(d) && !this.crmv.aok(d) && this.crmw.aaf(d, this.crmv.xxl());
    }

    @Override
    void clear() {
        this.crmw.clear();
    }
}

