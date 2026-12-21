// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kwg {
    public final String FirstName;
    public final String LastName;
    public final String kMU;
    public final int gP;
    public final int M;
    public final int Race;
    public final int Gender;
    public final int kMV;
    public final int kMW;

    public kwg(czn[] cznArray) {
        this.gP = ((cwa)cznArray[0]).getValue();
        this.M = ((cwa)cznArray[1]).getValue();
        this.FirstName = ((bak)cznArray[2]).getValue();
        this.LastName = ((bak)cznArray[3]).getValue();
        this.kMU = this.FirstName + " " + this.LastName;
        this.Race = ((cwa)cznArray[4]).getValue();
        this.Gender = ((cwa)cznArray[5]).getValue();
        this.kMW = (int)((kmb)cznArray[6]).getValue();
        this.kMV = ((cwa)cznArray[7]).getValue();
    }
}

