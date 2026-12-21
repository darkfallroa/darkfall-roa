// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public final class rrr
implements rrt {
    private final boolean cqiy;
    private final rrs cqiz;
    private final rpw cqja = new rpw();

    public rrr(boolean bl, rrs rrs2) {
        this.cqiy = bl;
        this.cqiz = rrs2;
    }

    public boolean uof() {
        return this.cqiy;
    }

    public rrq aaa(rrk rrk2) {
        if (rrk2 == null || !rrk2.cqhy) {
            return null;
        }
        if (this.cqiy) {
            if (!SFDarkfallAlignmentRules.aaz(rrk2.ajnr, rrk2.cqhz)) {
                return null;
            }
            return rrr.aat(rrk2.auup);
        }
        SFGUID sFGUID = rrk2.hnr;
        if (sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID) || this.bxf(sFGUID)) {
            return null;
        }
        return rrr.abw(sFGUID, this.cqiz == null ? null : this.cqiz.bxh(sFGUID));
    }

    public rrq aab(rrk rrk2) {
        rrq rrq2 = this.aaa(rrk2);
        if (this.cqiy) {
            return rrq2;
        }
        return this.cqja.aaa(rrk2, rrq2, this);
    }

    public void aaa(rrq rrq2, rrq rrq3, Iterable iterable) {
        if (this.cqiy) {
            return;
        }
        this.cqja.aaa(rrq2, rrq3, iterable, this);
    }

    public void xqh() {
        this.cqja.clear();
    }

    public rpw xqi() {
        return this.cqja;
    }

    @Override
    public boolean areAllied(rrq rrq2, rrq rrq3) {
        if (this.cqiy || rrq2 == null || rrq3 == null || rrq2.equals(rrq3) || !rrq2.isClan() || !rrq3.isClan() || this.cqiz == null) {
            return false;
        }
        SFGUID sFGUID = rrr.aak(rrq2);
        SFGUID sFGUID2 = rrr.aak(rrq3);
        if (sFGUID == null || sFGUID2 == null || this.bxf(sFGUID) || this.bxf(sFGUID2)) {
            return false;
        }
        return this.adz(sFGUID, sFGUID2) && this.adz(sFGUID2, sFGUID);
    }

    @Override
    public boolean aan(rrq rrq2) {
        if (this.cqiy || rrq2 == null || !rrq2.isClan() || this.cqiz == null) {
            return false;
        }
        SFGUID sFGUID = rrr.aak(rrq2);
        return sFGUID != null && this.cqiz.bxk(sFGUID);
    }

    private boolean adz(SFGUID sFGUID, SFGUID sFGUID2) {
        Set set2 = this.cqiz.bxg(sFGUID);
        return set2 != null && set2.contains(sFGUID2);
    }

    private boolean bxf(SFGUID sFGUID) {
        return this.cqiz != null && this.cqiz.bxf(sFGUID);
    }

    public LinkedHashMap aaa(Iterable iterable, boolean bl) {
        LinkedHashMap<rrq, Integer> linkedHashMap = new LinkedHashMap<rrq, Integer>();
        if (iterable == null) {
            return linkedHashMap;
        }
        for (rrk rrk2 : iterable) {
            rrq rrq2;
            if (rrk2 == null || !rrk2.bxu(bl) || (rrq2 = this.aab(rrk2)) == null) continue;
            Integer n = (Integer)linkedHashMap.get(rrq2);
            linkedHashMap.put(rrq2, n == null ? 1 : n + 1);
        }
        return linkedHashMap;
    }

    public static String bxq(SFGUID sFGUID) {
        return sFGUID == null ? null : Long.toString(sFGUID.getGUID());
    }

    public static SFGUID aak(rrq rrq2) {
        if (rrq2 == null || !rrq2.isClan()) {
            return null;
        }
        try {
            return SFGUID.fromLong(Long.parseLong(rrq2.xqf()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static rrq abw(SFGUID sFGUID, String string) {
        if (sFGUID == null || sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return null;
        }
        return rrq.afs(rrr.bxq(sFGUID), string);
    }

    public static rrq aat(SFRaceAlliance sFRaceAlliance) {
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return null;
        }
        return rrq.adf(sFRaceAlliance.ordinal(), sFRaceAlliance.dsz());
    }
}

