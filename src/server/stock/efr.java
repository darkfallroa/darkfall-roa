// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class efr
extends dsy {
    public static final int fiF = 1;
    public static final int fiG = 2;
    public static final int fiH = 3;
    protected float ake = 0.0f;
    protected int fiI = 1;

    public efr() {
        super(2);
    }

    public final int aBR() {
        return this.fiI;
    }

    public final void qi(int n2) {
        this.fiI = n2;
    }

    public final void fw(float f2) {
        if (f2 == 0.0f) {
            return;
        }
        this.cL(this.ake + f2);
    }

    public float OX() {
        return this.ake;
    }

    public final float aBS() {
        return this.ake;
    }

    public void cL(float f2) {
        if (this.ake == f2) {
            return;
        }
        float f3 = this.ake;
        this.ake = f2;
        if (this.eDg != null) {
            this.eDg.d(this, f3);
        }
    }

    @Override
    public final Object getValue() {
        return new Float(this.OX());
    }

    @Override
    public final void setValue(Object object) {
        if (object == null) {
            dkh.c(5, "SFFloatAttribute", "setValue() Value is null.");
        } else if (object instanceof Float) {
            this.cL(((Float)object).floatValue());
        } else {
            dkh.c(5, "SFFloatAttribute", "setValue() Could not set value of attribute '" + this.getName() + "'");
            dkh.c(5, "SFFloatAttribute", "setValue() Value is not a Float, it is: " + object.getClass().getName());
        }
    }

    @Override
    public dsy FE() {
        efr efr2 = new efr();
        this.b(efr2);
        return efr2;
    }

    @Override
    public dsy FF() {
        efr efr2 = new efr();
        this.b(efr2);
        return efr2;
    }

    public void reset() {
        this.fiI = 1;
    }

    @Override
    public final String NU() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.NU());
        stringBuilder.append(" ModifierSumType=");
        stringBuilder.append(this.fiI);
        return stringBuilder.toString();
    }

    public final String toString() {
        return Float.toString(this.OX());
    }

    @Override
    protected final void b(dsy dsy2) {
        super.b(dsy2);
        efr efr2 = (efr)dsy2;
        efr2.cL(this.OX());
        efr2.qi(this.fiI);
    }

    @Override
    public final String FG() {
        return Float.toString(this.OX()) + " " + this.aBR();
    }

    @Override
    public final boolean cQ(String string) {
        int n2 = string.indexOf(" ");
        if (n2 < 0) {
            dkh.c(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' doesn't contain space");
            return false;
        }
        String string2 = string.substring(0, n2);
        String string3 = string.substring(n2 + 1);
        try {
            this.cL(Float.parseFloat(string2));
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' value isn't a valid float");
            return false;
        }
        try {
            this.qi(Integer.parseInt(string3));
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFFloatAttribute", "setDataAsString(): Data '" + string + "' MST isn't a valid integer");
            return false;
        }
        return true;
    }
}

