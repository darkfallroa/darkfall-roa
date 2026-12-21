// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;

public final class qev {
    private qev() {
    }

    public static List abw(Map map2) {
        ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
        if (map2 == null || map2.isEmpty()) {
            return arrayList;
        }
        for (SFGUID sFGUID : map2.keySet()) {
            if (sFGUID == null) continue;
            arrayList.add(sFGUID);
        }
        return arrayList;
    }

    public static boolean adj(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return false;
        }
        if (sFGUID.equals(SFGUID.DUMMY_GUID)) {
            return false;
        }
        return sFGUID.equals(sFGUID2);
    }
}

