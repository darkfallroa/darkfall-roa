// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import spenefett.tools.logviewer.SFLogViewFilter;

public class mux {
    public mwc bnlk = new mwc();
    public mwc bnll = new mwc();
    public Color bnlm = new Color(151, 153, 153);
    public Color bnln = new Color(0, 204, 204);
    public Color bnlo = Color.BLUE;
    public Color bnlp = new Color(255, 0, 255);
    public Color bnlq = new Color(165, 91, 66);
    public Color bnlr = new Color(255, 51, 51);
    public Color bnls = new Color(255, 51, 51);
    public Color bnlt = Color.WHITE;
    public Color bnlu = Color.BLACK;
    public Color bnlv = new Color(255, 255, 223);
    public boolean bnlw = true;
    public boolean bnlx = false;
    public boolean bnly = true;
    public boolean bnlz = false;
    public int bnma = 0;
    public long bnmb = 1000L;
    public int bnmc = 4;
    public String[] bnmd = new String[0];
    public SFLogViewFilter[] bnme = new SFLogViewFilter[0];
    public mwb[] bnmf = null;

    public void bnm(String string) {
        if (string == null) {
            nhv.aav(5, "SFLogViewConfig", "addDirectory() Directory is null.");
            return;
        }
        if (this.bnmd == null) {
            this.bnmd = new String[]{string};
        } else if (this.bno(string) >= 0) {
            nhv.aav(0, "SFLogViewConfig", "addDirectory() Directory is already added.");
        } else {
            String[] stringArray = new String[this.bnmd.length + 1];
            System.arraycopy(this.bnmd, 0, stringArray, 0, this.bnmd.length);
            stringArray[this.bnmd.length] = string;
            this.bnmd = stringArray;
        }
    }

    public void bnn(String string) {
        if (string == null) {
            nhv.aav(5, "SFLogViewConfig", "removeDirectory() Directory is null.");
            return;
        }
        if (this.bnmd == null) {
            return;
        }
        int n = this.bno(string);
        if (n < 0) {
            nhv.aav(0, "SFLogViewConfig", "addDirectory() Could not find directory.");
        } else if (this.bnmd.length == 1) {
            this.bnmd = null;
        } else {
            String[] stringArray = new String[this.bnmd.length - 1];
            int n2 = 0;
            for (int i = 0; i < this.bnmd.length; ++i) {
                if (i == n) continue;
                stringArray[n2] = this.bnmd[i];
                ++n2;
            }
            this.bnmd = stringArray;
        }
    }

    private int bno(String string) {
        if (this.bnmd == null) {
            return -1;
        }
        for (int i = 0; i < this.bnmd.length; ++i) {
            if (!this.bnmd[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }
}

