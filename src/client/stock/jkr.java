// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanBankOperationResultType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkr
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausf;

    public jkr(SFManagerForCharacter sFManagerForCharacter) {
        this.ausf = sFManagerForCharacter;
    }

    public void aab(eyq eyq2) {
        if (eyq2.aglx == SFClanBankOperationResultType.OPERATION_SUCCESSFULL.ordinal()) {
            this.ausf.auqw.autr = this.ausf.auqw.auts;
        } else {
            this.ausf.auqw.auts = this.ausf.auqw.autr;
        }
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((eyq)object);
    }
}

