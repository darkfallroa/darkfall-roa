// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bbf {
    private Class hqx;
    private String Name;
    private dao[] hqr;
    private int[] hqy;
    private bbf hqz;

    public bbf(Class clazz, bbf bbf2, String string, dao[] daoArray, int[] nArray) {
        assert (daoArray != null);
        bbf.aaa(string, daoArray, bbf2 == null ? 0 : bbf2.cnj());
        assert (nArray == null || nArray.length == daoArray.length + (bbf2 == null ? 0 : bbf2.cnj()));
        this.hqx = clazz;
        this.hqz = bbf2;
        this.Name = string;
        this.hqr = daoArray;
        this.hqy = nArray;
    }

    public bbe cnh() {
        try {
            return (bbe)this.hqx.newInstance();
        }
        catch (Exception exception) {
            return new bbe(this);
        }
    }

    public final String cni() {
        return this.Name;
    }

    public boolean aaa(bbf bbf2) {
        if (bbf2 == this) {
            return true;
        }
        if (this.hqz == null) {
            return false;
        }
        return this.hqz.aaa(bbf2);
    }

    public final int cnj() {
        int n = this.hqr.length;
        if (this.hqz != null) {
            n += this.hqz.cnj();
        }
        return n;
    }

    public final dao aql(int n) {
        int n2 = n;
        if (this.hqz != null && (n2 -= this.hqz.cnj()) < 0) {
            return this.hqz.aql(n);
        }
        return this.hqr[n2];
    }

    public final int agi(String string) {
        int n = this.cnj();
        for (int i = 0; i < n; ++i) {
            if (!string.equalsIgnoreCase(this.aql(i).hzl())) continue;
            return i;
        }
        return -1;
    }

    public final int[] cnk() {
        return this.hqy;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(1024);
        stringBuilder.append("{SFLogicObjectGenericClass: super=");
        stringBuilder.append(super.toString());
        stringBuilder.append("Name=");
        stringBuilder.append(this.Name);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private static void aaa(String string, dao[] daoArray, int n) {
        for (int i = 0; i < daoArray.length; ++i) {
            assert (daoArray[i].hzk() == i + n) : "object: '" + string + "' property: '" + daoArray[i].hzl() + "' found ID: " + daoArray[i].hzk() + " expected ID: " + i;
            assert (daoArray[i].hzl().length() > 0) : string + " " + i + " " + daoArray[i].hzl();
            assert (daoArray[i].hzl().indexOf(32) == -1) : string + " " + i + " " + daoArray[i].hzl();
            for (int j = 0; j < i; ++j) {
                assert (!daoArray[j].hzl().equalsIgnoreCase(daoArray[i].hzl())) : string + " " + j + " " + daoArray[j].hzl() + " " + i + " " + daoArray[i].hzl();
            }
        }
    }
}

