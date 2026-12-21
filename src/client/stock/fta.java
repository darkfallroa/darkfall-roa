// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class fta
extends fsn {
    public int aido;
    public int aidp;
    public int aidq;
    public int aidr;
    public int aids;
    public int aidt;
    public int aidu;

    public fta() {
        super(2832);
    }

    public static fta aaa(ndj ndj2, SFGUID sFGUID, int n, int n2, int n3, int n4, int n5, int n6, int n7) {
        fta fta2 = (fta)ndj2.atl(2832);
        fta2.ssa = sFGUID;
        fta2.aido = n;
        fta2.aidp = n2;
        fta2.aidq = n3;
        fta2.aidr = n4;
        fta2.aids = n5;
        fta2.aidt = n6;
        fta2.aidu = n7;
        return fta2;
    }
}

