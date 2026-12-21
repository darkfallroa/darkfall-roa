// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dzj {
    private SFGUID GUID = null;

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final dzj kfi() {
        dzj dzj2;
        block2: {
            dzj2 = null;
            try {
                Class<?> clazz = this.getClass();
                dzj2 = (dzj)clazz.newInstance();
                this.aaa(dzj2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFSpecialFunction", "createCopy() Unable to create copy of specialfunction.");
                nhv.aav(5, "SFSpecialFunction", "createCopy() Exception: " + String.valueOf(exception));
                if (aarf) break block2;
                throw new AssertionError();
            }
        }
        return dzj2;
    }

    protected void aaa(dzj dzj2) {
    }

    public String toString() {
        return " GUID=" + String.valueOf(this.GUID);
    }
}

