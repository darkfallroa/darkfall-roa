// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;

class kvf
implements ndq {
    final /* synthetic */ kvc bajc;

    kvf(kvc kvc2) {
        this.bajc = kvc2;
    }

    public void aab(kng kng2) {
        int[] nArray = kng2.uwz();
        if (nArray == null) {
            return;
        }
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            if (sFClanAccessLevelType.ordinal() >= nArray.length) continue;
            this.bajc.cgjn.put(sFClanAccessLevelType, SFClanRole.decode(nArray[sFClanAccessLevelType.ordinal()], SFClanRole.class));
        }
        this.bajc.vdp();
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((kng)object);
    }
}

