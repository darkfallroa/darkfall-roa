// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanRole;

class qoj
implements ndk {
    final /* synthetic */ SFClanRole cgja;
    final /* synthetic */ qob cgjb;

    qoj(qob qob2, SFClanRole sFClanRole) {
        this.cgjb = qob2;
        this.cgja = sFClanRole;
    }

    @Override
    public void observeEvent() {
        this.cgjb.aac(this.cgja);
    }
}

