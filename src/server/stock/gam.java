// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;

public class gam
extends hdp {
    private int hbW;
    public int bxN;

    public SFCharacterCreatorUtility$SFNameCheckResult aZZ() {
        if (this.hbW >= 0 && this.hbW < SFCharacterCreatorUtility$SFNameCheckResult.VALUES.length) {
            return SFCharacterCreatorUtility$SFNameCheckResult.VALUES[this.hbW];
        }
        return SFCharacterCreatorUtility$SFNameCheckResult.ServerError;
    }

    public void a(SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult) {
        this.hbW = sFCharacterCreatorUtility$SFNameCheckResult == null ? -1 : sFCharacterCreatorUtility$SFNameCheckResult.ordinal();
    }

    gam() {
        super(14344);
    }
}

