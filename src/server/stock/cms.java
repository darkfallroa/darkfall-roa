// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cms
extends kze {
    private ffh[] dNg = null;
    private int dNh = 0;

    cms() {
        super(2839);
    }

    public void a(ffh ffh2) {
        if (this.dNg == null) {
            this.dNg = new ffh[20];
        }
        if (this.dNh < this.dNg.length) {
            this.dNg[this.dNh++] = ffh2;
        } else {
            System.out.println("Error: Keyboard buffer full!!");
        }
    }

    public void a(ffh[] ffhArray) {
        this.dNg = ffhArray;
        this.dNh = ffhArray.length;
    }

    public ffh[] ahy() {
        return this.dNg;
    }
}

