// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

final class ruh
extends rua {
    static final String crmq = "gui/skills/mastery_slayer01.dds";
    static final int crmr = 32;
    static final String crms = "slayer_guide_meet";
    private rwv crmt;
    private hoi crmu;

    ruh() {
    }

    @Override
    String xup() {
        return "slayer";
    }

    @Override
    int xuq() {
        return 1;
    }

    @Override
    boolean aaa(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        this.crmt = rwt.adg(rva.abb(sFGuiManagerDarkfall), rva.xxi());
        this.crmu = sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.mkz() != null ? sFGuiManagerDarkfall.mkz().anvb : null;
        return this.crmt != null;
    }

    @Override
    boolean aog(double d) {
        if (this.crmt == null || this.crmt.csrw != 0 || this.crmu == null) {
            return true;
        }
        if (this.crmu.ayx(crms)) {
            return false;
        }
        this.crmu.ayy(crms);
        return true;
    }

    @Override
    rwv aab(SFGuiManagerDarkfall sFGuiManagerDarkfall, double d) {
        return this.crmt;
    }

    @Override
    rwt aaa(SFGuiDarkfall sFGuiDarkfall, rwv rwv2, qxr qxr2, boolean bl) {
        return new rwt(sFGuiDarkfall, rwv2, qxr2, bl);
    }

    @Override
    String aaa(rwt rwt2) {
        return "Slayer Guide  Step " + rwt2.xzm() + " of 7";
    }

    @Override
    String aab(rwt rwt2) {
        return rwt2.xzn();
    }

    @Override
    String xus() {
        return crmq;
    }

    @Override
    int xut() {
        return 32;
    }

    @Override
    void clear() {
        this.crmt = null;
        this.crmu = null;
    }
}

