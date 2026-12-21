// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class akg {
    public final SFGUID eiw;
    public SFGUID dgh;
    public final boolean eix;
    public SFGUID eiy = null;
    private final ahv[] eiz;

    akg(akf akf2, SFGUID sFGUID, SFGUID sFGUID2, ahv[] ahvArray) {
        this.eiw = sFGUID;
        this.eix = sFGUID2 == null;
        this.dgh = sFGUID2;
        this.eiz = ahvArray;
    }

    public String toString() {
        return "[GUID=" + String.valueOf(this.eiw) + ", PSOGUID=" + String.valueOf(this.dgh) + ", AINode=" + this.eix + " POGUID=" + String.valueOf(this.eiy) + "]";
    }
}

