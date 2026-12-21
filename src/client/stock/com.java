// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;

public class com {
    private int hdp = 0;
    private int qjt = 0;

    public int cfp() {
        return this.hdp;
    }

    public void anu(int n) {
        this.hdp = n;
    }

    public int gpf() {
        return this.qjt;
    }

    public void bgl(int n) {
        this.qjt = n;
    }

    public com gqa() {
        com com2 = new com();
        com2.anu(this.hdp);
        com2.bgl(this.qjt);
        return com2;
    }

    public boolean equals(Object object) {
        if (object instanceof com) {
            com com2 = (com)object;
            return this.hdp == com2.cfp() && this.qjt == com2.gpf();
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateChange: Mode='");
        stringBuilder.append(SFObjectStateConstants.bfx(this.hdp));
        stringBuilder.append("' NewModeValue='");
        stringBuilder.append(SFObjectStateConstants.add(this.hdp, this.qjt));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

