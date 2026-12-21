// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class bdr {
    public static List d(Map map2) {
        ArrayList arrayList = new ArrayList(map2.entrySet());
        Collections.sort(arrayList, new awj(null));
        return arrayList;
    }

    public static List e(Map map2) {
        ArrayList arrayList = new ArrayList(map2.entrySet());
        Collections.sort(arrayList, new gbn(null));
        return arrayList;
    }
}

