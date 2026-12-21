// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class agj
extends afm {
    private SFVector3 czi = null;

    public agj() {
        super(6);
    }

    public SFVector3 aqe() {
        return this.czi;
    }

    public void aat(SFVector3 sFVector3) {
        if (nle.aaj(this.czi, sFVector3)) {
            return;
        }
        this.czi = sFVector3;
        if (this.cap != null) {
            this.cap.aae(this);
        }
    }

    @Override
    public afm anj() {
        agj agj2 = new agj();
        this.aaa(agj2);
        return agj2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    @Override
    public Object anl() {
        return this.czi;
    }

    @Override
    public void aae(Object object) {
        if (object == null) {
            this.aat(null);
        } else if (object instanceof SFVector3) {
            this.aat((SFVector3)object);
        } else {
            nhv.aav(5, "SFVector3Attribute", "setValue() Value is not an SFVector3, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.czi == null) {
            return "null";
        }
        return this.czi.toString();
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        agj agj2 = (agj)afm2;
        agj2.aat(this.czi);
    }

    @Override
    public final String ang() {
        if (this.czi == null) {
            return "null";
        }
        return this.czi.toString();
    }

    @Override
    public final boolean acd(String string) {
        if (string.equalsIgnoreCase("null")) {
            this.aat(null);
        } else {
            SFVector3 sFVector3 = SFVector3.fromString(string);
            if (sFVector3 == null) {
                nhv.aav(5, "SFVector3Attribute", "setDataAsString(): Data '" + string + "' isn't a valid SFVector3");
                return false;
            }
            this.aat(sFVector3);
        }
        return true;
    }
}

