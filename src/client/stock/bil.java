// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bil {
    public String deo = null;
    public SFGUID dbz = null;
    public int jrc = 0;
    public String fnw = null;

    public static String atf(int n) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = false;
        if ((n & 2) != 0) {
            stringBuilder.append("public");
            bl = true;
        }
        if ((n & 1) != 0) {
            if (bl) {
                stringBuilder.append(",");
            }
            stringBuilder.append("private");
            bl = true;
        }
        if ((n & 8) != 0) {
            if (bl) {
                stringBuilder.append(",");
            }
            stringBuilder.append("clan");
            bl = true;
        }
        if ((n & 4) != 0) {
            if (bl) {
                stringBuilder.append(",");
            }
            stringBuilder.append("party");
            bl = true;
        }
        if ((n & 0x10) != 0) {
            if (bl) {
                stringBuilder.append(",");
            }
            stringBuilder.append("voice");
            bl = true;
        }
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.deo == null) {
            stringBuilder.append("Nick=null");
        } else {
            stringBuilder.append("Nick='" + this.deo + "'");
        }
        if (this.dbz == null) {
            stringBuilder.append(" PSOGUID=null");
        } else {
            stringBuilder.append(" PSOGUID=" + String.valueOf(this.dbz));
        }
        stringBuilder.append(" Types=");
        stringBuilder.append(bil.atf(this.jrc));
        if (this.fnw == null) {
            stringBuilder.append(" Reason=null");
        } else {
            stringBuilder.append(" Reason='" + this.fnw + "'");
        }
        return stringBuilder.toString();
    }

    public bil dsv() {
        bil bil2 = new bil();
        bil2.deo = this.deo;
        bil2.fnw = this.fnw;
        bil2.jrc = this.jrc;
        bil2.dbz = this.dbz;
        return bil2;
    }

    public /* synthetic */ Object clone() {
        return this.dsv();
    }
}

