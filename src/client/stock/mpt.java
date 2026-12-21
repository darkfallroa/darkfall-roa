// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mpt
extends mpu {
    protected SFGUID eer = null;
    protected String bmrz = null;

    mpt() {
        this.bmvd = 8;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public String rmn() {
        return this.bmrz;
    }

    public void bmk(String string) {
        this.bmrz = string;
    }

    public String toString() {
        return "SFResourceRequest: XMLFilename=[" + this.bmrz + "], ObjectGUID=[" + String.valueOf(this.eer) + "]";
    }
}

