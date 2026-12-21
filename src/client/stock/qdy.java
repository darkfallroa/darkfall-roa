// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class qdy {
    public final int cear;
    public final String[] ceas;
    public final String[][] ceat;
    public final int ceau;
    public final int ceav;
    public final int ceaw;

    public qdy(int n, String[] stringArray, String[][] stringArray2, int n2, int n3, int n4) {
        this.cear = n;
        this.ceas = stringArray != null ? stringArray : new String[]{};
        this.ceat = stringArray2 != null ? stringArray2 : new String[][]{};
        this.ceau = n2;
        this.ceav = n3 > 0 ? n3 : 1;
        this.ceaw = n4;
    }

    public int uud() {
        if (this.ceau <= 0) {
            return 1;
        }
        return (this.ceau + this.ceav - 1) / this.ceav;
    }
}

