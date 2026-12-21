// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;

public class qkn {
    private final Map ckfu = ner.rzk();
    private final Map ckkg = ner.rzk();

    public Set aaa(SFGUID sFGUID, boolean bl, SFGUID[] sFGUIDArray) {
        Set set2 = ner.rzl();
        if (sFGUID == null) {
            return set2;
        }
        Set set3 = (Set)this.ckfu.remove(sFGUID);
        if (set3 != null) {
            for (SFGUID sFGUID2 : set3) {
                if (sFGUID.equals(this.ckkg.get(sFGUID2))) {
                    this.ckkg.remove(sFGUID2);
                }
                set2.add(sFGUID2);
            }
        }
        if (!bl || sFGUIDArray == null) {
            return set2;
        }
        Set set4 = ner.rzl();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            Set set5;
            SFGUID sFGUID3 = sFGUIDArray[i];
            if (sFGUID3 == null) continue;
            SFGUID sFGUID4 = this.ckkg.put(sFGUID3, sFGUID);
            if (sFGUID4 != null && !sFGUID4.equals(sFGUID) && (set5 = (Set)this.ckfu.get(sFGUID4)) != null) {
                set5.remove(sFGUID3);
                set2.addAll(set5);
                if (set5.isEmpty()) {
                    this.ckfu.remove(sFGUID4);
                }
            }
            set4.add(sFGUID3);
            set2.add(sFGUID3);
        }
        if (!set4.isEmpty()) {
            this.ckfu.put(sFGUID, set4);
        }
        return set2;
    }

    public Set bud(SFGUID sFGUID) {
        Set set2 = ner.rzl();
        if (sFGUID == null) {
            return set2;
        }
        SFGUID sFGUID2 = (SFGUID)this.ckkg.get(sFGUID);
        if (sFGUID2 == null) {
            return set2;
        }
        Set set3 = (Set)this.ckfu.get(sFGUID2);
        if (set3 == null) {
            return set2;
        }
        set2.addAll(set3);
        set2.remove(sFGUID);
        return set2;
    }

    public static int[] aaa(int n, int[] nArray, int[] nArray2) {
        int n2;
        int[] nArray3 = new int[nArray.length + nArray2.length];
        int n3 = 0;
        if ((n & 8) == 0) {
            for (n2 = 0; n2 < nArray.length; ++n2) {
                nArray3[n3++] = nArray[n2];
            }
        }
        if ((n & 4) != 0) {
            for (n2 = 0; n2 < nArray2.length; ++n2) {
                boolean bl = false;
                for (int i = 0; i < n3 && !bl; ++i) {
                    bl = nArray3[i] == nArray2[n2];
                }
                if (bl) continue;
                nArray3[n3++] = nArray2[n2];
            }
        }
        int[] nArray4 = new int[n3];
        System.arraycopy(nArray3, 0, nArray4, 0, n3);
        return nArray4;
    }
}

