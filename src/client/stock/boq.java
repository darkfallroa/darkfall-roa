// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class boq {
    private int lup = -1;
    private SFGUID luq = null;
    private double lnr = 0.0;
    private SFGUID esz = null;
    private String fjk = null;
    private SFGUID loc = null;
    private String lod = null;
    private String loe = null;
    private int loa = 0;
    private String[] lur = null;
    private SFVector3[] lus = null;
    private int[] lut = null;
    private Set luu = null;
    private int lov = 0;
    private int luv = 0;
    private int loz = 0;
    private int lpa = 0;

    public boq(ffy ffy2) {
        assert (ffy2 != null);
        this.lup = ffy2.eox();
        this.lnr = ffy2.kyf();
        this.esz = ffy2.kya();
        this.fjk = ffy2.kyb();
        this.lur = ffy2.kyh();
        this.lus = ffy2.kyi();
        this.lut = ffy2.kyj();
        this.loa = ffy2.kxz();
        this.lod = ffy2.kyd();
        this.loe = ffy2.kye();
        this.loc = ffy2.kyc();
        this.luu = ner.rzl();
    }

    public boq(ffu ffu2) {
        assert (ffu2 != null);
        this.lup = ffu2.eii();
        this.luq = ffu2.eoy();
        this.lnr = ffu2.eij();
        this.esz = ffu2.auz();
        this.fjk = ffu2.awc();
        this.lur = ffu2.epc();
        this.lus = ffu2.epd();
        this.lut = ffu2.epe();
        this.loa = ffu2.eil();
        this.lod = ffu2.ein();
        this.loe = ffu2.eio();
        this.loc = ffu2.eim();
        this.loz = ffu2.eoz();
        this.luv = ffu2.epg();
        this.lpa = ffu2.eja();
        this.luu = ner.rzl();
    }

    public int eox() {
        return this.lup;
    }

    public double eij() {
        return this.lnr;
    }

    public SFGUID eoy() {
        return this.luq;
    }

    public void and(SFGUID sFGUID) {
        this.luq = sFGUID;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public String awc() {
        return this.fjk;
    }

    public SFGUID eim() {
        return this.loc;
    }

    public String ein() {
        return this.lod;
    }

    public String eio() {
        return this.loe;
    }

    public int eil() {
        return this.loa;
    }

    public void avk(int n) {
        this.loa = n;
    }

    public int eoz() {
        return this.loz;
    }

    public void awk(int n) {
        this.loz = n;
    }

    public int getScore() {
        return this.lov;
    }

    public void alx(int n) {
        this.lov = n;
    }

    public int eja() {
        return this.lpa;
    }

    public void avr(int n) {
        this.lpa = n;
    }

    public boolean epa() {
        return this.lur != null && this.lur.length > 0;
    }

    public int epb() {
        return this.epa() ? this.lur.length : 0;
    }

    public String[] epc() {
        return this.lur;
    }

    public SFVector3[] epd() {
        return this.lus;
    }

    public int[] epe() {
        return this.lut;
    }

    public boolean ajv(String string) {
        if (!this.epa()) {
            return false;
        }
        for (String string2 : this.lur) {
            if (string2 == null || string2.compareTo(string) != 0) continue;
            return true;
        }
        return false;
    }

    public boolean ajw(String string) {
        int n;
        if (!this.epa()) {
            return false;
        }
        int n2 = -1;
        for (n = 0; n < this.lur.length; ++n) {
            if (this.lur[n] == null || this.lur[n].compareTo(string) != 0) continue;
            n2 = n;
            break;
        }
        if (n2 < 0) {
            return false;
        }
        n = this.epb() - 1;
        String[] stringArray = new String[n];
        SFVector3[] sFVector3Array = new SFVector3[n];
        int[] nArray = new int[n];
        int n3 = 0;
        for (int i = 0; i < this.lur.length; ++i) {
            if (i == n2) continue;
            stringArray[n3] = this.lur[i];
            sFVector3Array[n3] = this.lus[i];
            nArray[n3++] = this.lut[i];
        }
        this.lur = stringArray;
        this.lus = sFVector3Array;
        this.lut = nArray;
        return true;
    }

    public int epf() {
        return this.luu.isEmpty() ? 0 : this.luu.size();
    }

    public int epg() {
        return this.luv;
    }

    public Set eph() {
        return this.luu;
    }

    public bor aab(fhb fhb2) {
        for (bor bor2 : this.luu) {
            if (!bor2.getGUID().equals(fhb2.kzp())) continue;
            return bor2;
        }
        bor bor3 = new bor(fhb2.kzp(), fhb2.kzr(), fhb2.kzq(), fhb2.kzs(), fhb2.kzt(), fhb2.kzu());
        this.luu.add(bor3);
        if (this.luu.size() > this.luv) {
            this.luv = this.luu.size();
        }
        return bor3;
    }

    public void aaa(fhg fhg2) {
        assert (fhg2.ahkd != null);
        assert (fhg2.ahkd.length == fhg2.lsp.length);
        assert (fhg2.ahkd.length == fhg2.ahke.length);
        for (int i = 0; i < fhg2.ahkd.length; ++i) {
            boolean bl = false;
            for (bor bor2 : this.luu) {
                if (!bor2.getGUID().equals(fhg2.ahkd[i])) continue;
                bl = true;
                break;
            }
            if (bl) continue;
            this.luu.add(new bor(fhg2.ahkd[i], fhg2.ahke[i], fhg2.lsp[i], fhg2.lsq[i], fhg2.ahkf[i], fhg2.ahkg[i]));
            if (this.luu.size() <= this.luv) continue;
            this.luv = this.luu.size();
        }
    }

    public bor aab(fha fha2) {
        bor bor2 = null;
        Iterator iterator = this.luu.iterator();
        while (iterator.hasNext()) {
            bor2 = (bor)iterator.next();
            if (bor2.getGUID().equals(fha2.ahji)) {
                iterator.remove();
                break;
            }
            bor2 = null;
        }
        return bor2;
    }

    public String toString() {
        String string = "Attacker Challenge GUID = " + String.valueOf(this.luq) + ", ID = " + this.lup;
        String string2 = "Clan = " + this.fjk + " " + String.valueOf(this.esz);
        String string3 = "Cities = " + this.lur.length;
        String string4 = "Siege-Stones Placed = " + this.luu.size();
        String string5 = "Wager = " + this.loa;
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2 + " : " + string3 + " : " + string4 + " : " + string5;
    }
}

