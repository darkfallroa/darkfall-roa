// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class afx
extends afm {
    private int Value = 0;

    public afx() {
        super(3);
    }

    public final void aes(int n) {
        if (n == 0) {
            return;
        }
        this.aet(this.Value + n);
    }

    public int aop() {
        return this.Value;
    }

    public final int aoq() {
        return this.aop();
    }

    public void aet(int n) {
        if (this.Value == n) {
            return;
        }
        int n2 = this.Value;
        this.Value = n;
        if (this.cap != null) {
            this.cap.aaa(this, n2);
        }
    }

    @Override
    public final Object anl() {
        return new Integer(this.aop());
    }

    @Override
    public final void aae(Object object) {
        if (object == null) {
            nhv.aav(5, "SFIntegerAttribute", "setValue() Value is null.");
        } else if (object instanceof Integer) {
            this.aet((Integer)object);
        } else {
            nhv.aav(5, "SFIntegerAttribute", "setValue() Could not set value of attribute '" + this.anh() + "'");
            nhv.aav(5, "SFIntegerAttribute", "setValue() Value is not an Integer, it is: " + object.getClass().getName());
        }
    }

    @Override
    public afm anj() {
        afx afx2 = new afx();
        this.aaa(afx2);
        return afx2;
    }

    @Override
    public afm ank() {
        afx afx2 = new afx();
        this.aaa(afx2);
        return afx2;
    }

    public void reset() {
    }

    @Override
    public final String anm() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.anm());
        return stringBuilder.toString();
    }

    public final String toString() {
        return Integer.toString(this.aop());
    }

    @Override
    protected final void aaa(afm afm2) {
        super.aaa(afm2);
        afx afx2 = (afx)afm2;
        afx2.aet(this.aop());
    }

    @Override
    public final String ang() {
        return "" + this.aop();
    }

    @Override
    public final boolean acd(String string) {
        try {
            this.aet(Integer.parseInt(string));
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFIntegerAttribute", "setDataAsString(): Data '" + string + "' isn't a valid integer");
            return false;
        }
        return true;
    }
}

