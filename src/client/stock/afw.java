// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class afw
extends afm {
    private SFGUID cxr = null;

    public afw() {
        super(4);
    }

    public SFGUID aoo() {
        return this.cxr;
    }

    public void abk(SFGUID sFGUID) {
        if (nle.aaj(this.cxr, sFGUID)) {
            return;
        }
        this.cxr = sFGUID;
        if (this.cap != null) {
            this.cap.aae(this);
        }
    }

    @Override
    public afm anj() {
        afw afw2 = new afw();
        this.aaa(afw2);
        return afw2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    @Override
    public Object anl() {
        return this.cxr;
    }

    @Override
    public void aae(Object object) {
        if (object == null) {
            this.abk(null);
        } else if (object instanceof SFGUID) {
            this.abk((SFGUID)object);
        } else {
            nhv.aav(5, "SFGUIDAttribute", "setValue() Value is not an SFGUID, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.cxr == null) {
            return "null";
        }
        return this.cxr.toString();
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        afw afw2 = (afw)afm2;
        afw2.abk(this.cxr);
    }

    @Override
    public final String ang() {
        if (this.cxr == null) {
            return "null";
        }
        return this.cxr.toString();
    }

    @Override
    public final boolean acd(String string) {
        if (string.equalsIgnoreCase("null")) {
            this.aae(null);
        } else {
            SFGUID sFGUID = SFGUID.fromString(string);
            if (sFGUID == null) {
                nhv.aav(5, "SFGUIDAttribute", "setDataAsString(): Data '" + string + "' isn't a valid GUID");
                return false;
            }
            this.aae(sFGUID);
        }
        return true;
    }
}

