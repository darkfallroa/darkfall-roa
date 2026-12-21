// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class deh
extends deg {
    private int ResourceType = 0;
    private int orh = 0;
    private int gjm = 0;
    private float ubk = 0.0f;
    private float ubl = 0.0f;
    private int hhc = 0;
    private dek[] ubm = null;
    private boolean ubn = false;
    private String ckle = null;
    private int cong = 0;
    private float conh = 0.0f;
    private ddz[][] coni = null;

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int fsf() {
        return this.orh;
    }

    public void bcs(int n) {
        this.orh = n;
    }

    public int byd() {
        return this.gjm;
    }

    public void akx(int n) {
        this.gjm = n;
    }

    public float ify() {
        return this.ubk;
    }

    public void akb(float f) {
        this.ubk = f;
    }

    public float ifz() {
        return this.ubl;
    }

    public void akc(float f) {
        this.ubl = f;
    }

    public int iga() {
        return this.hhc;
    }

    public void bqk(int n) {
        this.hhc = n;
    }

    public dek[] igb() {
        return this.ubm;
    }

    public void aaa(dek[] dekArray) {
        this.ubm = dekArray;
    }

    public boolean igc() {
        return false;
    }

    public String vzu() {
        return this.ckle;
    }

    public void cfy(String string) {
        this.ckle = string;
    }

    public void aqo(boolean bl) {
        this.ubn = bl;
    }

    public int xfl() {
        return this.cong;
    }

    public void fdf(int n) {
        this.cong = n;
    }

    public float xfm() {
        return this.conh;
    }

    public void bfs(float f) {
        this.conh = f;
    }

    public boolean xfn() {
        return this.cong > 0 && this.conh > 0.0f;
    }

    public ddz[][] xfo() {
        return this.coni;
    }

    public void aaa(ddz[][] ddzArray) {
        this.coni = ddzArray;
    }

    public int xfp() {
        return 1 + (this.coni == null ? 0 : this.coni.length);
    }

    public ddz[] fdg(int n) {
        if (n == 0) {
            return this.Ingredients;
        }
        if (this.coni == null || n < 0 || n > this.coni.length) {
            return null;
        }
        return this.coni[n - 1];
    }

    public ddz[] fdh(int n) {
        if (n == 0) {
            return this.Ingredients;
        }
        int[] nArray = this.fdi(n);
        if (nArray == null) {
            return null;
        }
        return this.adz(nArray);
    }

    public int[] fdi(int n) {
        int n2 = rne.fdc((int)n);
        ddz[] ddzArray = this.fdg(n2);
        if (ddzArray == null) {
            return null;
        }
        int[] nArray = new int[1 + ddzArray.length];
        nArray[0] = n2;
        for (int i = 0; i < 5; ++i) {
            int n3 = rne.aom((int)n, (int)i);
            if (n3 == 0) continue;
            if (i >= ddzArray.length) {
                return null;
            }
            int n4 = ddzArray[i].fdd(n3);
            if (n4 <= 0) {
                return null;
            }
            nArray[1 + i] = n4;
        }
        return nArray;
    }

    public ddz[] adz(int[] nArray) {
        if (nArray == null || nArray.length == 0) {
            return this.Ingredients;
        }
        ddz[] ddzArray = this.fdg(nArray[0]);
        if (ddzArray == null || nArray.length > ddzArray.length + 1) {
            return null;
        }
        ddz[] ddzArray2 = null;
        for (int i = 0; i < nArray.length - 1; ++i) {
            int n = nArray[1 + i];
            if (n == 0 || n == ddzArray[i].ResourceType) continue;
            boolean bl = false;
            if (ddzArray[i].cona != null) {
                for (int j = 0; j < ddzArray[i].cona.length; ++j) {
                    if (ddzArray[i].cona[j] != n) continue;
                    bl = true;
                    break;
                }
            }
            if (!bl) {
                return null;
            }
            if (ddzArray2 == null) {
                ddzArray2 = new ddz[ddzArray.length];
                System.arraycopy(ddzArray, 0, ddzArray2, 0, ddzArray.length);
            }
            ddz ddz2 = ddzArray[i].ifv();
            ddz2.ResourceType = n;
            ddz2.cona = null;
            ddzArray2[i] = ddz2;
        }
        return ddzArray2 == null ? ddzArray : ddzArray2;
    }

    public final String igd() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public final String ige() {
        return SFGamelogicInfo.sby().dww(this.hhc);
    }

    public final boolean aaa(dek dek2) {
        if (dek2 == null) {
            return false;
        }
        if (this.ubm == null) {
            this.ubm = new dek[]{dek2};
            return true;
        }
        if (this.bql(dek2.SkillType) >= 0) {
            return false;
        }
        dek[] dekArray = new dek[this.ubm.length + 1];
        for (int i = 0; i < this.ubm.length; ++i) {
            dekArray[i] = this.ubm[i];
        }
        dekArray[dekArray.length - 1] = dek2;
        this.ubm = dekArray;
        return true;
    }

    public final boolean aab(dek dek2) {
        if (dek2 == null) {
            return false;
        }
        int n = this.bql(dek2.SkillType);
        if (n < 0) {
            return false;
        }
        if (this.ubm.length == 1) {
            this.ubm = null;
            return true;
        }
        dek[] dekArray = new dek[this.ubm.length - 1];
        int n2 = 0;
        for (int i = 0; i < this.ubm.length; ++i) {
            if (i == n) continue;
            dekArray[n2] = this.ubm[i];
            ++n2;
        }
        this.ubm = dekArray;
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRecipeCrafting: ResourceName='");
        stringBuilder.append(this.igd());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" Difficulty=");
        stringBuilder.append(this.ubk);
        stringBuilder.append(" DurationMultiplier=");
        stringBuilder.append(this.ubl);
        stringBuilder.append(" RequiredResourceName='");
        stringBuilder.append(this.ige());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        if (this.ubm != null) {
            for (int i = 0; i < this.ubm.length; ++i) {
                if (i > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(this.ubm[i].toString());
            }
        }
        return stringBuilder.toString();
    }

    protected void copyValues(deg deg2) {
        int n;
        ddz[][] ddzArrayArray;
        super.copyValues(deg2);
        deh deh2 = (deh)deg2;
        deh2.aai(this.ResourceType);
        deh2.akx(this.gjm);
        deh2.akb(this.ubk);
        deh2.akc(this.ubl);
        deh2.bqk(this.hhc);
        deh2.aqo(this.ubn);
        deh2.cfy(this.ckle);
        deh2.fdf(this.cong);
        deh2.bfs(this.conh);
        if (this.coni != null) {
            ddzArrayArray = new ddz[this.coni.length][];
            for (n = 0; n < this.coni.length; ++n) {
                ddzArrayArray[n] = new ddz[this.coni[n].length];
                for (int i = 0; i < this.coni[n].length; ++i) {
                    ddzArrayArray[n][i] = this.coni[n][i].ifv();
                }
            }
            deh2.aaa(ddzArrayArray);
        }
        if (this.ubm != null) {
            ddzArrayArray = new dek[this.ubm.length];
            for (n = 0; n < this.ubm.length; ++n) {
                ddzArrayArray[n] = this.ubm[n].igf();
            }
            deh2.aaa((dek[])ddzArrayArray);
        }
    }

    private int bql(int n) {
        assert (this.ubm != null);
        assert (this.ubm.length > 0);
        for (int i = 0; i < this.ubm.length; ++i) {
            if (this.ubm[i].SkillType != n) continue;
            return i;
        }
        return -1;
    }
}

