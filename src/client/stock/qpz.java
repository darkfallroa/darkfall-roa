// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class qpz
implements ndk {
    final /* synthetic */ aku csli;
    final /* synthetic */ SFGUID cslj;

    qpz(hwu hwu2, aku aku2, SFGUID sFGUID) {
        this.csli = aku2;
        this.cslj = sFGUID;
    }

    @Override
    public void observeEvent() {
        this.csli.ade(this.cslj, 1);
    }
}

