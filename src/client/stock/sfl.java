// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFColorRGBA;

public final class sfl {
    private static final SFColorRGBA[] cvfd = new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE, new SFColorRGBA(0, 200, 0, 255), new SFColorRGBA(0, 146, 255, 255), new SFColorRGBA(178, 0, 255, 255)};
    private static final SFColorRGBA[] cvfe = new SFColorRGBA[]{SFColorRGBA.BRIGHT_WHITE, new SFColorRGBA(0, 200, 0, 255), new SFColorRGBA(0, 146, 255, 255), new SFColorRGBA(200, 110, 255, 255)};
    private static final String[] cvff = new String[]{"%1", "Uncommon %1", "Rare %1", "Epic %1"};

    private sfl() {
    }

    public static SFColorRGBA fpv(int n) {
        return cvfd[rnv.ffe(n)];
    }

    public static SFColorRGBA aaa(int n, SFColorRGBA sFColorRGBA) {
        int n2 = rnv.ffe(n);
        return n2 == 0 ? sFColorRGBA : cvfe[n2];
    }

    public static String adk(String string, int n) {
        int n2 = rnv.ffe(n);
        if (n2 == 0 || string == null) {
            return string;
        }
        String string2 = "slayer_contract_rarity_" + n2;
        if (hhp.akxx == null || ntu.bus(string2) == null) {
            return cvff[n2].replace("%1", string);
        }
        return hhp.akxx.aaa(string2, new String[]{string});
    }

    public static int aag(SFGuiManagerDarkfall sFGuiManagerDarkfall, int n) {
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null || sFGuiManagerDarkfall.aofz.auoo == null) {
            return 0;
        }
        now now2 = sFGuiManagerDarkfall.aofz.auoo.btz(SFManagerForCharacter.cvjb.auuh);
        String string = now2 instanceof nrt ? ((nrt)now2).suf() : null;
        int[][] nArray = rnv.cmd(string);
        for (int i = 0; i < nArray.length; ++i) {
            if (nArray[i][0] != n) continue;
            return rnv.aec(nArray[i]);
        }
        return 0;
    }
}

