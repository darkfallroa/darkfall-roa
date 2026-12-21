// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;

public class huv {
    public gmx iAm = new gmx();
    public gmx iAn = new gmx();
    public Color iAo = new Color(151, 153, 153);
    public Color iAp = new Color(0, 204, 204);
    public Color iAq = Color.BLUE;
    public Color iAr = new Color(255, 0, 255);
    public Color iAs = new Color(165, 91, 66);
    public Color iAt = new Color(255, 51, 51);
    public Color iAu = new Color(255, 51, 51);
    public Color iAv = Color.WHITE;
    public Color iAw = Color.BLACK;
    public Color iAx = new Color(255, 255, 223);
    public boolean iAy = true;
    public boolean iAz = false;
    public boolean iAA = true;
    public boolean iAB = false;
    public int iAC = 0;
    public long iAD = 1000L;
    public int iAE = 4;
    public String[] iAF = new String[0];
    public eoe[] iAG = new eoe[0];
    public bsi[] iAH = null;

    public void mF(String string) {
        if (string == null) {
            dkh.c(5, "SFLogViewConfig", "addDirectory() Directory is null.");
            return;
        }
        if (this.iAF == null) {
            this.iAF = new String[]{string};
        } else if (this.mH(string) >= 0) {
            dkh.c(0, "SFLogViewConfig", "addDirectory() Directory is already added.");
        } else {
            String[] stringArray = new String[this.iAF.length + 1];
            System.arraycopy(this.iAF, 0, stringArray, 0, this.iAF.length);
            stringArray[this.iAF.length] = string;
            this.iAF = stringArray;
        }
    }

    public void mG(String string) {
        if (string == null) {
            dkh.c(5, "SFLogViewConfig", "removeDirectory() Directory is null.");
            return;
        }
        if (this.iAF == null) {
            return;
        }
        int n2 = this.mH(string);
        if (n2 < 0) {
            dkh.c(0, "SFLogViewConfig", "addDirectory() Could not find directory.");
        } else if (this.iAF.length == 1) {
            this.iAF = null;
        } else {
            String[] stringArray = new String[this.iAF.length - 1];
            int n3 = 0;
            for (int i2 = 0; i2 < this.iAF.length; ++i2) {
                if (i2 == n2) continue;
                stringArray[n3] = this.iAF[i2];
                ++n3;
            }
            this.iAF = stringArray;
        }
    }

    private int mH(String string) {
        if (this.iAF == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.iAF.length; ++i2) {
            if (!this.iAF[i2].equalsIgnoreCase(string)) continue;
            return i2;
        }
        return -1;
    }
}

