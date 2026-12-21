// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mbd
extends mbb {
    private String hna;
    private SFGUID ldr;
    private SFGUID bjau;
    private mcc bjav;
    private mcc bjaw;
    private mcc bjax;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AllianceGUID ");
        if (this.ldr == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.ldr);
        }
        stringBuilder.append("AllianceName ");
        if (this.hna == null) {
            stringBuilder.append("null");
        } else {
            stringBuilder.append(this.hna);
        }
        return stringBuilder.toString();
    }

    public String ckl() {
        return this.hna;
    }

    public void ajo(String string) {
        this.hna = string;
    }

    public SFGUID qry() {
        return this.bjau;
    }

    public void blr(SFGUID sFGUID) {
        this.bjau = sFGUID;
    }

    public SFGUID eeu() {
        return this.ldr;
    }

    public void akv(SFGUID sFGUID) {
        this.ldr = sFGUID;
    }

    public mcc qrz() {
        return this.bjav;
    }

    public void aae(mcc mcc2) {
        this.bjav = mcc2;
    }

    public mcc qsa() {
        return this.bjaw;
    }

    public void aaf(mcc mcc2) {
        this.bjaw = mcc2;
    }

    public mcc qsb() {
        return this.bjax;
    }

    public void aag(mcc mcc2) {
        this.bjax = mcc2;
    }
}

