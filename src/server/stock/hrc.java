// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hrc {
    public final ajo rZ;
    public final SFGUID ivk;

    public hrc(SFGUID sFGUID) {
        assert (sFGUID != null);
        this.ivk = sFGUID;
        this.rZ = eg.cG();
    }

    public final boolean equals(Object object) {
        assert (this.rZ != null);
        assert (this.ivk != null);
        if (object instanceof hrc) {
            hrc hrc2 = (hrc)object;
            if (this.rZ.equals(hrc2.rZ)) {
                assert (this.ivk.equals(hrc2.ivk));
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLock: LockID=");
        stringBuilder.append(this.rZ);
        stringBuilder.append(" LockedObjectGUID=");
        stringBuilder.append(this.ivk);
        return stringBuilder.toString();
    }
}

