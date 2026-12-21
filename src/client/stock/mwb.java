// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mwb {
    public boolean bnuk = false;
    public int bntk = 0;
    public String bjno = null;
    public String FileName = null;
    public boolean bnul = false;
    public boolean bnug = true;

    public boolean dwj() {
        if (this.bnuk) {
            if (this.bjno == null || this.bjno.trim().equals("")) {
                return false;
            }
            return this.FileName != null && !this.FileName.trim().equals("");
        }
        return this.bntk >= 10000;
    }
}

