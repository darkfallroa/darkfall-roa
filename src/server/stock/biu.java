// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class biu
extends dsy {
    private int Value = 0;

    public biu() {
        super(3);
    }

    public final void hS(int n2) {
        if (n2 == 0) {
            return;
        }
        this.hT(this.Value + n2);
    }

    public int NS() {
        return this.Value;
    }

    public final int NT() {
        return this.NS();
    }

    public void hT(int n2) {
        if (this.Value == n2) {
            return;
        }
        int n3 = this.Value;
        this.Value = n2;
        if (this.eDg != null) {
            this.eDg.c(this, n3);
        }
    }

    @Override
    public final Object getValue() {
        return new Integer(this.NS());
    }

    @Override
    public final void setValue(Object object) {
        if (object == null) {
            dkh.c(5, "SFIntegerAttribute", "setValue() Value is null.");
        } else if (object instanceof Integer) {
            this.hT((Integer)object);
        } else {
            dkh.c(5, "SFIntegerAttribute", "setValue() Could not set value of attribute '" + this.getName() + "'");
            dkh.c(5, "SFIntegerAttribute", "setValue() Value is not an Integer, it is: " + object.getClass().getName());
        }
    }

    @Override
    public dsy FE() {
        biu biu2 = new biu();
        this.b(biu2);
        return biu2;
    }

    @Override
    public dsy FF() {
        biu biu2 = new biu();
        this.b(biu2);
        return biu2;
    }

    public void reset() {
    }

    @Override
    public final String NU() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.NU());
        return stringBuilder.toString();
    }

    public final String toString() {
        return Integer.toString(this.NS());
    }

    @Override
    protected final void b(dsy dsy2) {
        super.b(dsy2);
        biu biu2 = (biu)dsy2;
        biu2.hT(this.NS());
    }

    @Override
    public final String FG() {
        return "" + this.NS();
    }

    @Override
    public final boolean cQ(String string) {
        try {
            this.hT(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFIntegerAttribute", "setDataAsString(): Data '" + string + "' isn't a valid integer");
            return false;
        }
        return true;
    }
}

