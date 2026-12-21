// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class kgo {
    public SFGUID HV = null;
    public String cV = null;

    public boolean equals(Object object) {
        if (object instanceof kgo) {
            kgo kgo2 = (kgo)object;
            if (kgo2.HV.equals(this.HV) && kgo2.cV.equals(this.cV)) {
                return true;
            }
        }
        return false;
    }
}

