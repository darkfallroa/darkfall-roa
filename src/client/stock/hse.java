// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

class hse
implements Comparator {
    hse() {
    }

    public int aaa(hsc hsc2, hsc hsc3) {
        String string;
        Integer n;
        Integer n2 = SFGamelogicInfo.sby().dxi(hsc2.aobs.Type);
        int n3 = n2.compareTo(n = Integer.valueOf(SFGamelogicInfo.sby().dxi(hsc3.aobs.Type)));
        if (n3 != 0) {
            return n3;
        }
        String string2 = SFResourceConstants.brt(hsc2.aobs.Type);
        if (string2 == null) {
            string2 = hsc2.aoen.fjh();
        }
        if ((string = SFResourceConstants.brt(hsc3.aobs.Type)) == null) {
            string = hsc3.aoen.fjh();
        }
        if ((n3 = string2.compareTo(string)) == 0) {
            n3 = Integer.valueOf(hsc2.mjz()).compareTo(hsc3.mjz());
        }
        return n3;
    }

    @Override
    public boolean equals(Object object) {
        return super.equals(object);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((hsc)object, (hsc)object2);
    }
}

