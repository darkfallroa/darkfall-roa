// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.instrument.SFInstrumentType;

public class snh {
    private static final String cyml = "r_instrument_lute";
    private static final String cymm = "r_instrument_flute";
    private static final String cymn = "r_instrument_harp";
    private static final String cymo = "r_instrument_drum";
    private static volatile Map cymp = null;
    private static final long cymq = 1000L;
    private static volatile Map cymr = null;
    private static volatile long cyms = 0L;

    private snh() {
    }

    public static SFInstrumentType fsp(int n) {
        if (n <= 0) {
            return null;
        }
        return (SFInstrumentType)((Object)snh.ysl().get(n));
    }

    public static SFInstrumentType aaa(cqd cqd2, boolean bl) {
        if (!bl || cqd2 == null || cqd2.gph) {
            return null;
        }
        return snh.fsp(cqd2.ResourceType);
    }

    private static Map ysl() {
        Map map2 = cymp;
        if (map2 != null) {
            return map2;
        }
        long l = System.currentTimeMillis();
        Map map3 = cymr;
        if (map3 != null && l < cyms + 1000L) {
            return map3;
        }
        HashMap hashMap = new HashMap();
        boolean bl = snh.aaa(hashMap, cyml, SFInstrumentType.LUTE);
        bl &= snh.aaa(hashMap, cymm, SFInstrumentType.FLUTE);
        bl &= snh.aaa(hashMap, cymn, SFInstrumentType.HARP);
        if (bl &= snh.aaa(hashMap, cymo, SFInstrumentType.DRUM)) {
            cymp = hashMap;
        } else {
            cymr = hashMap;
            cyms = l;
        }
        return hashMap;
    }

    private static boolean aaa(Map map2, String string, SFInstrumentType sFInstrumentType) {
        int n = SFResourceConstants.apv(string);
        if (n <= 0) {
            return false;
        }
        map2.put(n, sFInstrumentType);
        return true;
    }
}

