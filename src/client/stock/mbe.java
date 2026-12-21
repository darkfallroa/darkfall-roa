// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;

public class mbe
extends mbb {
    public boolean bjay = false;
    public boolean cxgu = false;
    public long bjaz = 0L;
    public int bjba = 0;
    public boolean bjbb;
    public int dfe;
    public mbf[] bjbc;
    public afm[] caq;
    public mbi ajdd;
    public mbh[] bjbd = new mbh[0];
    public mcc bjbe;
    public mcc bjbf;
    public mcc bjbg;
    public int bjbh = 1;
    public String bjbi = "0";
    public int[] bjbj = new int[0];
    public int[] bjbk = new int[0];
    public int[] ckmh = new int[0];
    public int[] ckmi = new int[0];
    public boolean tzm = false;
    public int cfwy = 0;
    public SFColorRGBA gsx = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    public SFColorRGBA gsy = new SFColorRGBA(1.0f, 1.0f, 1.0f);
    public mbj[] bjbl = new mbj[0];
    public SFGUID bbgd;

    public String toString() {
        String string = "CharacterID = " + this.dfe + " lastSaveTime = " + this.bjaz;
        if (this.ajdd != null) {
            string = string + ", Skills [" + this.ajdd.xqc.length + "]";
        }
        if (this.bjbd != null) {
            string = string + ", Research [" + this.bjbd.length + "]";
        }
        if (this.caq != null) {
            string = string + ", Attribs [" + this.caq.length + "]";
        }
        if (this.bjbe != null && this.bjbe.bjda != null) {
            string = string + ", InvItems [" + this.bjbe.bjda.length + "]";
        }
        if (this.bjbc != null) {
            string = string + ", Features [" + this.bjbc.length + "].";
        }
        if (this.bjbi != null) {
            string = string + ", Global Currency [" + this.bjbi + "]";
        }
        if (this.bjbj != null) {
            string = string + ", ActiveSkins: " + this.bjbj.length;
        }
        if (this.bjbk != null) {
            string = string + ", UnlockedRecipes: " + this.bjbk.length;
        }
        return string;
    }

    public mbf[] qsc() {
        return this.bjbc;
    }

    public void aab(mbf[] mbfArray) {
        this.bjbc = mbfArray;
    }

    public afm[] bpj() {
        return this.caq;
    }

    public void aai(afm[] afmArray) {
        this.caq = afmArray;
    }

    public mbi bpg() {
        return this.ajdd;
    }

    public void aab(mbi mbi2) {
        this.ajdd = mbi2;
    }

    public mbh[] qsd() {
        return this.bjbd;
    }

    public void aaa(mbh[] mbhArray) {
        this.bjbd = mbhArray;
    }

    public String bpi() {
        return this.bjbi;
    }

    public void blm(String string) {
        this.bjbi = string;
    }

    public void aag(BigDecimal bigDecimal) {
        this.bjbi = bigDecimal.toString();
    }

    public int[] hgc() {
        return this.bjbj;
    }

    public void aac(int[] nArray) {
        this.bjbj = nArray;
    }

    public int[] azn() {
        return this.bjbk;
    }

    public void aad(int[] nArray) {
        this.bjbk = nArray;
    }

    public mcc qse() {
        return this.bjbe;
    }

    public void aah(mcc mcc2) {
        this.bjbe = mcc2;
    }

    public void aab(mbj[] mbjArray) {
        this.bjbl = mbjArray;
    }
}

