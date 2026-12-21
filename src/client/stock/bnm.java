// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGUID;

class bnm
implements ntl {
    final /* synthetic */ SFGUID[] azdb;
    final /* synthetic */ long[] azdc;
    final /* synthetic */ fbd azdd;
    final /* synthetic */ String[] azdm;
    final /* synthetic */ int[] azem;
    final /* synthetic */ int[] azer;
    final /* synthetic */ int azes;
    final /* synthetic */ int[] azet;
    final /* synthetic */ int[] azeu;
    final /* synthetic */ int[] azew;
    final /* synthetic */ int[] azex;
    final /* synthetic */ boolean[] azey;
    final /* synthetic */ bnl azez;

    bnm(bnl bnl2, SFGUID[] sFGUIDArray, long[] lArray, fbd fbd2, String[] stringArray, int[] nArray, int[] nArray2, int n, int[] nArray3, int[] nArray4, int[] nArray5, int[] nArray6, boolean[] blArray) {
        this.azez = bnl2;
        this.azdb = sFGUIDArray;
        this.azdc = lArray;
        this.azdd = fbd2;
        this.azdm = stringArray;
        this.azem = nArray;
        this.azer = nArray2;
        this.azes = n;
        this.azet = nArray3;
        this.azeu = nArray4;
        this.azew = nArray5;
        this.azex = nArray6;
        this.azey = blArray;
    }

    public void aaa(List list, Throwable throwable) {
        this.azez.azbu.add(new kna(this, throwable, list));
    }
}

