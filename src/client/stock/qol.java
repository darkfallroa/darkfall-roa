// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanRole;

class qol
implements ndk {
    final /* synthetic */ SFClanRole cgkc;
    final /* synthetic */ kvc cgkd;

    qol(kvc kvc2, SFClanRole sFClanRole) {
        this.cgkd = kvc2;
        this.cgkc = sFClanRole;
    }

    @Override
    public void observeEvent() {
        this.cgkd.aac(this.cgkc);
    }
}

