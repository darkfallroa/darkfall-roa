// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class azr {
    protected int Type = 0;
    private SFGUID GUID = null;

    public final int chu() {
        return this.Type;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final azr chv() {
        azr azr2;
        block2: {
            azr2 = null;
            try {
                Class<?> clazz = this.getClass();
                azr2 = (azr)clazz.newInstance();
                this.aaa(azr2);
            }
            catch (Exception exception) {
                nhv.aav(5, "SFExtraAbility", "createCopy() Unable to create copy of extraability.");
                nhv.aav(5, "SFExtraAbility", "createCopy() Exception: " + String.valueOf(exception));
                if (hhi) break block2;
                throw new AssertionError();
            }
        }
        return azr2;
    }

    public final String chw() {
        return azs.aoo(this.Type);
    }

    public String toString() {
        return this.chw() + ": GUID=" + String.valueOf(this.GUID);
    }

    protected void aaa(azr azr2) {
        azr2.setGUID(this.GUID);
    }
}

