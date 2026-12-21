// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ftg
extends fsn {
    private pwy[] aiee = null;
    private int aief = 0;

    ftg() {
        super(2839);
    }

    public void aaa(pwy pwy2) {
        if (this.aiee == null) {
            this.aiee = new pwy[20];
        }
        if (this.aief < this.aiee.length) {
            this.aiee[this.aief++] = pwy2;
        } else {
            System.out.println("Error: Keyboard buffer full!!");
        }
    }

    public void aaa(pwy[] pwyArray) {
        this.aiee = pwyArray;
        this.aief = pwyArray.length;
    }

    public pwy[] ldy() {
        return this.aiee;
    }
}

