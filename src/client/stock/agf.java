// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class agf
extends afm {
    private age cyy = null;

    public agf() {
        super(5);
    }

    @Override
    public Object anl() {
        return this.cyy;
    }

    @Override
    public void aae(Object object) {
        if (object instanceof age) {
            this.cyy = (age)object;
        } else {
            nhv.aav(5, "SFPositionalInfoAttribute", "setValue() Value is not a SFPositionalInfo, it is: " + object.getClass().getName());
        }
    }

    @Override
    public afm anj() {
        agf agf2 = new agf();
        this.aaa(agf2);
        return agf2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    public String toString() {
        if (this.cyy != null) {
            return this.cyy.toString();
        }
        return "SFPositionalInfoAttribute: Value=null";
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        if (this.cyy != null) {
            agf agf2 = (agf)afm2;
            agf2.aae(this.cyy.apw());
        }
    }

    @Override
    public final String ang() {
        assert (false);
        return null;
    }

    @Override
    public final boolean acd(String string) {
        assert (false);
        return false;
    }
}

