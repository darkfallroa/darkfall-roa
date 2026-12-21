// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class njh {
    private String btpv = "";
    private String[] btpw = new String[0];

    public njh() {
    }

    public njh(nmp nmp2) {
        this.btpv = nmp2.smr();
        this.btpw = nmp2.sjq();
    }

    public String sjp() {
        return this.btpv;
    }

    public void bsv(String string) {
        this.btpv = string;
    }

    public String[] sjq() {
        return this.btpw;
    }

    public void aca(String[] stringArray) {
        this.btpw = stringArray;
    }

    public String toString() {
        String string = "SFResourceSkinnedConversionAnimSetBones: toString() diabled..";
        return string;
    }
}

