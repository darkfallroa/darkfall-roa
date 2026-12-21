// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.kos.SFClanKOSOperationResultType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkt
implements ndf {
    final /* synthetic */ SFManagerForCharacter aush;

    public jkt(SFManagerForCharacter sFManagerForCharacter) {
        this.aush = sFManagerForCharacter;
    }

    public void aab(fad fad2) {
        if (fad2.agnx == SFClanKOSOperationResultType.GUARD_KOS_POLICY_CHANGED.ordinal()) {
            this.aush.auqw.autt = this.aush.auqw.autu;
        } else {
            this.aush.auqw.autu = this.aush.auqw.autt;
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fad)object);
    }
}

