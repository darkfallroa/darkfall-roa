// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;

class qoc
implements ndq {
    final /* synthetic */ qob cgis;

    qoc(qob qob2) {
        this.cgis = qob2;
    }

    public void aab(kng kng2) {
        int[] nArray = kng2.uwz();
        if (nArray == null) {
            return;
        }
        for (SFClanAccessLevelType sFClanAccessLevelType : this.cgis.cghz) {
            EnumSet enumSet = sFClanAccessLevelType.ordinal() < nArray.length ? SFClanRole.decode(nArray[sFClanAccessLevelType.ordinal()], SFClanRole.class) : SFClanRole.getDefaultAccess(sFClanAccessLevelType);
            this.cgis.cgia.put(sFClanAccessLevelType, enumSet);
            this.cgis.cgib.put(sFClanAccessLevelType, EnumSet.copyOf(enumSet));
        }
        this.cgis.cgic.clear();
        if (this.cgis.cgid == null) {
            this.cgis.aad((SFClanAccessLevelType)((Object)this.cgis.cghz.get(0)));
        } else {
            this.cgis.vdp();
        }
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((kng)object);
    }
}

