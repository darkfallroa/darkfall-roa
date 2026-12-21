// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ctt
extends ctx {
    private int ria = -1;
    private int rib = 0;
    private float[] ric = null;
    private float[] rid = null;
    private boolean[] rie = null;
    private SFGUID[] rif = null;
    private String[] lur = null;
    private String[] rig = null;
    private SFVector3[] lus = null;
    private SFGUID[] rih = null;
    private String[] rii = null;
    private int[] rij = null;
    private int[] rik = null;

    protected ctt(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID[] hde() {
        return this.rif;
    }

    public String[] epc() {
        return this.lur;
    }

    public void bjh(int n) {
        this.ria = n;
    }

    public int hdf() {
        return this.ria;
    }

    public void aaf(fah fah2) {
        this.Name = fah2.awc();
    }

    public void aab(ewm ewm2) {
        this.ric = ewm2.aghm == 0 ? new float[]{} : ewm2.aghf;
        this.rid = ewm2.aghm == 0 ? new float[]{} : ewm2.aghg;
        this.rie = ewm2.aghm == 0 ? new boolean[]{} : ewm2.aghj;
        this.rif = ewm2.aghm == 0 ? new SFGUID[]{} : ewm2.aghe;
        this.lur = ewm2.aghm == 0 ? new String[]{} : ewm2.aghc;
        this.lus = ewm2.aghm == 0 ? new SFVector3[]{} : ewm2.aghk;
        this.rig = ewm2.aghm == 0 ? new String[]{} : ewm2.aghd;
        this.rih = new SFGUID[ewm2.aghm];
        this.rii = new String[ewm2.aghm];
        this.rij = new int[ewm2.aghm];
        this.rik = new int[ewm2.aghm];
        if (ewm2.aghm == 0) {
            this.rji = true;
        }
    }

    public void aab(ewx ewx2) {
        if (this.rih == null) {
            return;
        }
        if (this.rih[ewx2.hqo()] == null) {
            this.rih[ewx2.hqo()] = ewx2.kzm;
            if (ewx2.kzm == null) {
                ++this.rib;
                if (this.rib == this.rii.length) {
                    this.rji = true;
                }
            }
        }
    }

    public void aae(erz erz2) {
        if (this.rii == null) {
            return;
        }
        if (this.rii[erz2.hqo()] == null) {
            this.rii[erz2.hqo()] = SFDarkfallConstants.aac(erz2.avw(), erz2.avy());
            this.rij[erz2.hqo()] = erz2.axu();
            this.rik[erz2.hqo()] = erz2.axw();
            ++this.rib;
            if (this.rib == this.rii.length) {
                this.rji = true;
            }
        }
    }

    @Override
    public String[] hdg() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        String[] stringArray = new String[this.hda() ? 4 + 5 * this.lur.length : 4];
        if (this.rji) {
            int n = 0;
            stringArray[n++] = object;
            stringArray[n++] = "Clan Holdings Information for '" + this.Name + "':";
            stringArray[n++] = "Total number of held cities " + this.lur.length;
            for (int i = 0; i < this.lur.length; ++i) {
                stringArray[n++] = "CITY: " + this.lur[i];
                stringArray[n++] = " - Mayor: " + (String)(this.rii[i] == null ? "No City Mayor!" : this.rii[i] + " {" + SFDarkfallConstants.aau(this.rik[i]) + " " + SFDarkfallConstants.aal(this.rij[i]) + "}");
                stringArray[n++] = " - Position: " + SFDarkfallConfig.ajo(this.lus[i]) + " {Tile: " + this.rig[i] + "}";
                stringArray[n++] = " - Power: " + this.rid[i] + " {Max: " + this.ric[i] + "}";
                stringArray[n++] = " - Vulnerable: " + (this.rie[i] ? "Yes" : "No");
            }
            stringArray[n++] = object;
        } else {
            stringArray[0] = object;
            stringArray[1] = "Clan Holdings Information for '" + this.Name + "':";
            stringArray[2] = "*Holdings Unknown*";
            stringArray[3] = object;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Holdings Values for '" + this.Name + "' - " + super.toString();
    }
}

