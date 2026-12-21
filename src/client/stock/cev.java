// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cev {
    public final ngg osf;
    public final SFGUID osg;
    public final boolean osh;

    public cev(SFGUID sFGUID) {
        this(sFGUID, false);
    }

    public cev(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        this.osg = sFGUID;
        this.osh = bl;
        this.osf = ngh.sfl();
    }

    public final boolean equals(Object object) {
        assert (this.osf != null);
        assert (this.osg != null);
        if (object instanceof cev) {
            cev cev2 = (cev)object;
            if (this.osf.equals(cev2.osf)) {
                assert (this.osg.equals(cev2.osg));
                return true;
            }
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLock: LockID=");
        stringBuilder.append(this.osf);
        stringBuilder.append(" LockedObjectGUID=");
        stringBuilder.append(this.osg);
        return stringBuilder.toString();
    }
}

