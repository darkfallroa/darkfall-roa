// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;

public class grp
extends gqy
implements ekp {
    private int nhn = -1;
    private int[] ajse = null;
    private float[] ajsk = null;
    private float[] ajsl = null;
    private int[] ajsm = null;
    private int[] ajsn = null;
    private String ajso = null;
    private SFXPGainCategories[] ajsi = null;

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFXPGainCategories[] lmn() {
        if (this.ajsi != null) {
            return this.ajsi;
        }
        if (this.ajse == null) {
            return new SFXPGainCategories[0];
        }
        this.ajsi = new SFXPGainCategories[this.ajse.length];
        for (int i = 0; i < this.ajse.length; ++i) {
            this.ajsi[i] = SFXPGainCategories.values()[this.ajse[i]];
        }
        return this.ajsi;
    }

    public float[] lmt() {
        return this.ajsk;
    }

    public float[] lmu() {
        return this.ajsl;
    }

    public int[] lmv() {
        return this.ajsm;
    }

    public int[] lmw() {
        return this.ajsn;
    }

    public void aaa(SFXPGainCategories[] sFXPGainCategoriesArray, float[] fArray, float[] fArray2, int[] nArray, int[] nArray2) {
        int n;
        if (sFXPGainCategoriesArray == null || fArray == null || fArray2 == null || nArray == null || nArray2 == null || sFXPGainCategoriesArray.length != fArray.length || fArray.length != fArray2.length || fArray2.length != nArray.length || nArray.length != nArray2.length) {
            this.ajsi = null;
            this.ajse = null;
            this.ajsk = null;
            this.ajsl = null;
            this.ajsm = null;
            this.ajsn = null;
            return;
        }
        this.ajsi = sFXPGainCategoriesArray;
        this.ajsk = fArray;
        this.ajsl = fArray2;
        this.ajsm = nArray;
        this.ajsn = nArray2;
        boolean bl = false;
        for (n = 0; n < this.ajsi.length; ++n) {
            if (this.ajsi[n] != null) continue;
            bl = true;
        }
        if (bl) {
            n = 0;
            for (int i = 0; i < this.ajsi.length; ++i) {
                if (this.ajsi[i] == null) continue;
                ++n;
            }
            SFXPGainCategories[] sFXPGainCategoriesArray2 = new SFXPGainCategories[n];
            float[] fArray3 = new float[n];
            float[] fArray4 = new float[n];
            int[] nArray3 = new int[n];
            int[] nArray4 = new int[n];
            n = 0;
            for (int i = 0; i < this.ajsi.length; ++i) {
                if (this.ajsi[i] == null) continue;
                sFXPGainCategoriesArray2[n] = this.ajsi[i];
                fArray3[n] = this.ajsk[i];
                fArray4[n] = this.ajsl[i];
                nArray3[n] = this.ajsm[i];
                nArray4[n] = this.ajsn[i];
                ++n;
            }
            this.ajsi = sFXPGainCategoriesArray2;
            this.ajsk = fArray3;
            this.ajsl = fArray4;
            this.ajsm = nArray3;
            this.ajsn = nArray4;
        }
        this.ajse = new int[this.ajsi.length];
        for (n = 0; n < this.ajsi.length; ++n) {
            this.ajse[n] = this.ajsi[n].ordinal();
        }
    }

    public String ezv() {
        return this.ajso;
    }

    public void awd(String string) {
        this.ajso = string;
    }

    grp() {
        super(4636);
    }
}

