// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class mvw {
    public String bntp = null;
    public boolean bntq = false;
    public boolean bntr = false;
    public boolean bnts = false;

    mvw() {
    }

    public boolean aaa(mvw mvw2) {
        if (this.bntq != mvw2.bntq) {
            return false;
        }
        if (this.bntr != mvw2.bntr) {
            return false;
        }
        if (this.bnts != mvw2.bnts) {
            return false;
        }
        if (this.bntr) {
            return this.bntp.equals(mvw2.bntp);
        }
        return this.bntp.equalsIgnoreCase(mvw2.bntp);
    }
}

