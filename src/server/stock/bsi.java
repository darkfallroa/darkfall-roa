// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bsi {
    public boolean cOx = false;
    public int cOy = 0;
    public String aIW = null;
    public String FileName = null;
    public boolean cOz = false;
    public boolean cOA = true;

    public boolean validate() {
        if (this.cOx) {
            if (this.aIW == null || this.aIW.trim().equals("")) {
                return false;
            }
            return this.FileName != null && !this.FileName.trim().equals("");
        }
        return this.cOy >= 10000;
    }
}

