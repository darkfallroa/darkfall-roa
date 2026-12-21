// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;

public class etg
extends etd {
    private int agab;
    public int agaa;

    public SFCharacterCreatorUtility$SFNameCheckResult krz() {
        if (this.agab >= 0 && this.agab < SFCharacterCreatorUtility$SFNameCheckResult.VALUES.length) {
            return SFCharacterCreatorUtility$SFNameCheckResult.VALUES[this.agab];
        }
        return SFCharacterCreatorUtility$SFNameCheckResult.ServerError;
    }

    public void aaa(SFCharacterCreatorUtility$SFNameCheckResult sFCharacterCreatorUtility$SFNameCheckResult) {
        this.agab = sFCharacterCreatorUtility$SFNameCheckResult == null ? -1 : sFCharacterCreatorUtility$SFNameCheckResult.ordinal();
    }

    etg() {
        super(14344);
    }
}

