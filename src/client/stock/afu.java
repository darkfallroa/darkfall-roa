// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class afu
extends afm {
    public static final int cxm = 1;
    public static final int cxn = 2;
    public static final int cxo = 3;
    protected float cxp = 0.0f;
    protected int cxq = 1;

    public afu() {
        super(2);
    }

    public final int aol() {
        return this.cxq;
    }

    public final void aer(int n) {
        this.cxq = n;
    }

    public final void aaj(float f) {
        if (f == 0.0f) {
            return;
        }
        this.aak(this.cxp + f);
    }

    public float aom() {
        return this.cxp;
    }

    public final float aon() {
        return this.cxp;
    }

    public void aak(float f) {
        if (this.cxp == f) {
            return;
        }
        float f2 = this.cxp;
        this.cxp = f;
        if (this.cap != null) {
            this.cap.aaa(this, f2);
        }
    }

    @Override
    public final Object anl() {
        return new Float(this.aom());
    }

    @Override
    public final void aae(Object object) {
        if (object == null) {
            nhv.aav(5, "SFFloatAttribute", "setValue() Value is null.");
        } else if (object instanceof Float) {
            this.aak(((Float)object).floatValue());
        } else {
            nhv.aav(5, "SFFloatAttribute", "setValue() Could not set value of attribute '" + this.anh() + "'");
            nhv.aav(5, "SFFloatAttribute", "setValue() Value is not a Float, it is: " + object.getClass().getName());
        }
    }

    @Override
    public afm anj() {
        afu afu2 = new afu();
        this.aaa(afu2);
        return afu2;
    }

    @Override
    public afm ank() {
        afu afu2 = new afu();
        this.aaa(afu2);
        return afu2;
    }

    public void reset() {
        this.cxq = 1;
    }

    @Override
    public final String anm() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.anm());
        stringBuilder.append(" ModifierSumType=");
        stringBuilder.append(this.cxq);
        return stringBuilder.toString();
    }

    public final String toString() {
        return Float.toString(this.aom());
    }

    @Override
    protected final void aaa(afm afm2) {
        super.aaa(afm2);
        afu afu2 = (afu)afm2;
        afu2.aak(this.aom());
        afu2.aer(this.cxq);
    }

    @Override
    public final String ang() {
        return Float.toString(this.aon()) + " " + this.aol();
    }

    @Override
    public final boolean acd(String string) {
        int n = string.indexOf(" ");
        if (n < 0) {
            nhv.aav(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' doesn't contain space");
            return false;
        }
        String string2 = string.substring(0, n);
        String string3 = string.substring(n + 1);
        try {
            this.aak(Float.parseFloat(string2));
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' value isn't a valid float");
            return false;
        }
        try {
            this.aer(Integer.parseInt(string3));
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' MST isn't a valid integer");
            return false;
        }
        return true;
    }
}

