// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class qqb
implements ndk {
    final /* synthetic */ aku cslm;
    final /* synthetic */ SFGUID csln;
    final /* synthetic */ boolean cslo;
    final /* synthetic */ String cslp;

    qqb(hwu hwu2, aku aku2, SFGUID sFGUID, boolean bl, String string) {
        this.cslm = aku2;
        this.csln = sFGUID;
        this.cslo = bl;
        this.cslp = string;
    }

    @Override
    public void observeEvent() {
        this.cslm.aaa(this.csln, !this.cslo, this.cslp);
    }
}

