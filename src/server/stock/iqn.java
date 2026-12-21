// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class iqn {
    private SFGUID GUID = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final iqn bIl() {
        iqn iqn2;
        block2: {
            iqn2 = null;
            try {
                Class<?> clazz = this.getClass();
                iqn2 = (iqn)clazz.newInstance();
                this.a(iqn2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFSpecialFunction", "createCopy() Unable to create copy of specialfunction.");
                dkh.c(5, "SFSpecialFunction", "createCopy() Exception: " + exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return iqn2;
    }

    protected void a(iqn iqn2) {
    }

    public String toString() {
        return " GUID=" + this.GUID;
    }
}

