// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class hph {
    public String gaP = null;
    public SFGUID kT = null;
    public int iut = 0;
    public String elf = null;

    public static String zX(int n2) {
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl2 = false;
        if ((n2 & 2) != 0) {
            stringBuilder.append("public");
            bl2 = true;
        }
        if ((n2 & 1) != 0) {
            if (bl2) {
                stringBuilder.append(",");
            }
            stringBuilder.append("private");
            bl2 = true;
        }
        if ((n2 & 8) != 0) {
            if (bl2) {
                stringBuilder.append(",");
            }
            stringBuilder.append("clan");
            bl2 = true;
        }
        if ((n2 & 4) != 0) {
            if (bl2) {
                stringBuilder.append(",");
            }
            stringBuilder.append("party");
            bl2 = true;
        }
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        if (this.gaP == null) {
            stringBuilder.append("Nick=null");
        } else {
            stringBuilder.append("Nick='" + this.gaP + "'");
        }
        if (this.kT == null) {
            stringBuilder.append(" PSOGUID=null");
        } else {
            stringBuilder.append(" PSOGUID=" + this.kT);
        }
        stringBuilder.append(" Types=");
        stringBuilder.append(hph.zX(this.iut));
        if (this.elf == null) {
            stringBuilder.append(" Reason=null");
        } else {
            stringBuilder.append(" Reason='" + this.elf + "'");
        }
        return stringBuilder.toString();
    }

    public hph bua() {
        hph hph2 = new hph();
        hph2.gaP = this.gaP;
        hph2.elf = this.elf;
        hph2.iut = this.iut;
        hph2.kT = this.kT;
        return hph2;
    }
}

