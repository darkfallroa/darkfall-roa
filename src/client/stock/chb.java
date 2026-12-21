// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

class chb {
    public SFGUID del = null;
    public String dqb = null;

    public boolean equals(Object object) {
        if (object instanceof chb) {
            chb chb2 = (chb)object;
            if (chb2.del.equals(this.del) && chb2.dqb.equals(this.dqb)) {
                return true;
            }
        }
        return false;
    }
}

