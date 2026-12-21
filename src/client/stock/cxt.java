// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.teleporters.strategy.SFDynamicPortalType;

public final class cxt {
    private cxt() {
    }

    public static cxs aaa(int n, cxn cxn2) {
        SFDynamicPortalType sFDynamicPortalType = SFDynamicPortalType.isValidOrdinal(n) ? SFDynamicPortalType.getValueByOrdinal(n) : SFDynamicPortalType.TIMED_TELEPORT;
        switch (sFDynamicPortalType) {
            case TUTORIAL_ISLAND_EXIT: {
                return new pzp();
            }
        }
        return new cxv();
    }
}

