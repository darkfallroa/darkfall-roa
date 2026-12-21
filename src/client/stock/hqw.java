// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;

class hqw
extends hqy {
    final SFGuiDarkfall anyy;
    final SFGUID anyz;
    private final rxy crke;
    static final /* synthetic */ boolean anzc;

    public hqw(SFGuiDarkfall sFGuiDarkfall, rxy rxy2, SFGUID sFGUID, String[] stringArray, String string, String string2, double d) {
        if (!anzc && sFGUID == null) {
            throw new AssertionError();
        }
        this.anyy = sFGuiDarkfall;
        this.anyz = sFGUID;
        this.crke = rxy2;
        this.crke.aaa(sFGUID, string, string2, stringArray, d, new hqx(this));
    }

    @Override
    protected void lxh() {
        this.crke.afl(this.anyz);
    }

    static {
        anzc = !hqu.class.desiredAssertionStatus();
    }
}

