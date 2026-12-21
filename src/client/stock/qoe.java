// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;

class qoe
implements ndk {
    final /* synthetic */ SFClanAccessLevelType cgiu;
    final /* synthetic */ qob cgiv;

    qoe(qob qob2, SFClanAccessLevelType sFClanAccessLevelType) {
        this.cgiv = qob2;
        this.cgiu = sFClanAccessLevelType;
    }

    @Override
    public void observeEvent() {
        this.cgiv.aad(this.cgiu);
    }
}

