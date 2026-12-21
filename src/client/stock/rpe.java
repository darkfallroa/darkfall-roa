// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public final class rpe {
    public final String cpjx;
    public final String cpjy;
    public final SFGUID cpjz;

    private rpe(String string, String string2, SFGUID sFGUID) {
        this.cpjx = string;
        this.cpjy = string2 == null ? "" : string2;
        this.cpjz = sFGUID;
    }

    public static rpe aam(String string, SFGUID sFGUID) {
        return new rpe("clan", string, sFGUID);
    }

    public static rpe aas(SFRaceAlliance sFRaceAlliance) {
        return new rpe("race", sFRaceAlliance == null ? "" : sFRaceAlliance.name(), null);
    }

    public static rpe xjv() {
        return new rpe("neutral", "", null);
    }
}

