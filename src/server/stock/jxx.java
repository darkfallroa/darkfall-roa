// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class jxx
implements Comparable {
    String Name;
    rr[] jUh = new rr[0];
    final /* synthetic */ cep jUi;

    jxx(cep cep2) {
        this.jUi = cep2;
    }

    public void a(rr rr2) {
        rr[] rrArray = new rr[this.jUh.length + 1];
        System.arraycopy(this.jUh, 0, rrArray, 0, this.jUh.length);
        this.jUh = rrArray;
        this.jUh[this.jUh.length - 1] = rr2;
    }

    public int a(jxx jxx2) {
        if (jxx2.equals(this)) {
            return 0;
        }
        return jxx2.hashCode() - this.hashCode();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (!(object instanceof jxx)) {
            return false;
        }
        jxx jxx2 = (jxx)object;
        return !(this.Name == null ? jxx2.Name != null : !this.Name.equals(jxx2.Name));
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.Name == null ? 0 : this.Name.hashCode());
        return n3;
    }
}

