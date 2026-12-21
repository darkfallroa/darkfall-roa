// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class ilc {
    protected int Type = 0;
    private SFGUID GUID = null;

    public final int getType() {
        return this.Type;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public final ilc bFQ() {
        ilc ilc2;
        block2: {
            ilc2 = null;
            try {
                Class<?> clazz = this.getClass();
                ilc2 = (ilc)clazz.newInstance();
                this.a(ilc2);
            }
            catch (Exception exception) {
                dkh.c(5, "SFExtraAbility", "createCopy() Unable to create copy of extraability.");
                dkh.c(5, "SFExtraAbility", "createCopy() Exception: " + exception);
                if (s) break block2;
                throw new AssertionError();
            }
        }
        return ilc2;
    }

    public final String bFR() {
        return huz.AU(this.Type);
    }

    public String toString() {
        return this.bFR() + ": GUID=" + this.GUID;
    }

    protected void a(ilc ilc2) {
        ilc2.setGUID(this.GUID);
    }
}

