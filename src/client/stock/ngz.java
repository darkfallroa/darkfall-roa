// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class ngz {
    public static List abh(Map map2) {
        ArrayList arrayList = new ArrayList(map2.entrySet());
        Collections.sort(arrayList, new nhb());
        return arrayList;
    }

    public static List abi(Map map2) {
        ArrayList arrayList = new ArrayList(map2.entrySet());
        Collections.sort(arrayList, new nha());
        return arrayList;
    }
}

