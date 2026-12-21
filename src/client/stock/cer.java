// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import spenefett.util.IPersistable;
import spenefett.util.IPersistor;

public class cer
implements IPersistable {
    public cet[] oro = new cet[0];
    public boolean orp = false;
    public boolean orq = false;
    public boolean orr = true;
    public boolean ors = true;
    public static final IPersistor ort = new ces();

    public cer() {
    }

    public cer(cet[] cetArray, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this.oro = cetArray != null ? cetArray : new cet[]{};
        this.orp = bl;
        this.orq = bl2;
        this.orr = bl3;
        this.ors = bl4;
    }

    public cer(List list, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        this(list != null ? list.toArray(new cet[list.size()]) : null, bl, bl2, bl3, bl4);
    }

    public List fst() {
        return Arrays.asList(this.oro);
    }

    public cet[] fsu() {
        return this.oro;
    }

    public void acg(List list) {
        this.oro = list != null ? list.toArray(new cet[list.size()]) : new cet[]{};
    }

    public void aaa(cet[] cetArray) {
        this.oro = cetArray != null ? cetArray : new cet[]{};
    }

    public void aac(cet cet2) {
        cet[] cetArray = Arrays.copyOf(this.oro, this.oro.length + 1);
        cetArray[this.oro.length] = cet2;
        this.oro = cetArray;
    }

    public void bcu(int n) {
        if (n < 0 || n >= this.oro.length) {
            return;
        }
        cet[] cetArray = new cet[this.oro.length - 1];
        System.arraycopy(this.oro, 0, cetArray, 0, n);
        System.arraycopy(this.oro, n + 1, cetArray, n, this.oro.length - n - 1);
        this.oro = cetArray;
    }

    public void fsv() {
        this.oro = new cet[0];
    }

    public boolean fsw() {
        return this.orp;
    }

    public void alm(boolean bl) {
        this.orp = bl;
    }

    public boolean fsx() {
        return this.orq;
    }

    public void aln(boolean bl) {
        this.orq = bl;
    }

    public boolean fsy() {
        return this.orr;
    }

    public void alo(boolean bl) {
        this.orr = bl;
    }

    public boolean fsz() {
        return this.ors;
    }

    public void alp(boolean bl) {
        this.ors = bl;
    }

    public boolean isEmpty() {
        return this.oro.length == 0;
    }

    public int fta() {
        return this.oro.length;
    }

    public cer utq() {
        cet[] cetArray = new cet[this.oro.length];
        for (int i = 0; i < this.oro.length; ++i) {
            cetArray[i] = this.oro[i] != null ? this.oro[i].utr() : new cet();
        }
        return new cer(cetArray, this.orp, this.orq, this.orr, this.ors);
    }
}

