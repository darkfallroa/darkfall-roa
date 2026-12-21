// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;

public class gro
extends gqy
implements ekp {
    private int nhn = -1;
    private int[] ajse = null;
    private float[] ajsj = null;
    private boolean ajsh = false;
    private boolean aoi = true;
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

    public float[] lmr() {
        return this.ajsj;
    }

    public void aaa(SFXPGainCategories[] sFXPGainCategoriesArray, float[] fArray) {
        int n;
        if (sFXPGainCategoriesArray == null || fArray == null || sFXPGainCategoriesArray.length != fArray.length) {
            this.ajsi = null;
            this.ajse = null;
            this.ajsj = null;
            return;
        }
        this.ajsi = sFXPGainCategoriesArray;
        this.ajsj = fArray;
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
            float[] fArray2 = new float[n];
            n = 0;
            for (int i = 0; i < this.ajsi.length; ++i) {
                if (this.ajsi[i] == null) continue;
                sFXPGainCategoriesArray2[n] = this.ajsi[i];
                fArray2[n] = this.ajsj[i];
                ++n;
            }
            this.ajsi = sFXPGainCategoriesArray2;
            this.ajsj = fArray2;
        }
        this.ajse = new int[this.ajsi.length];
        for (n = 0; n < this.ajsi.length; ++n) {
            this.ajse[n] = this.ajsi[n].ordinal();
        }
    }

    public boolean lmq() {
        return this.ajsh;
    }

    public void ayp(boolean bl) {
        this.ajsh = bl;
    }

    public boolean lms() {
        return this.aoi;
    }

    public void aam(boolean bl) {
        this.aoi = bl;
    }

    gro() {
        super(4635);
    }

    public boolean aam(String string, boolean bl) {
        int n;
        if (string == null || string.isEmpty()) {
            return false;
        }
        String[] stringArray = string.trim().split(";");
        SFXPGainCategories[] sFXPGainCategoriesArray = new SFXPGainCategories[stringArray.length];
        float[] fArray = new float[stringArray.length];
        for (n = 0; n < stringArray.length; ++n) {
            if (!stringArray[n].contains(":")) {
                sFXPGainCategoriesArray[n] = null;
                fArray[n] = -1.0f;
                continue;
            }
            try {
                sFXPGainCategoriesArray[n] = SFXPGainCategories.getValueByName(stringArray[n].substring(0, stringArray[n].indexOf(":")).trim());
                fArray[n] = Float.parseFloat(stringArray[n].substring(stringArray[n].lastIndexOf(":") + 1, stringArray[n].length()).trim());
                continue;
            }
            catch (Exception exception) {
                sFXPGainCategoriesArray[n] = null;
                fArray[n] = -1.0f;
            }
        }
        n = 0;
        boolean bl2 = false;
        for (int i = 0; i < sFXPGainCategoriesArray.length; ++i) {
            if (sFXPGainCategoriesArray[i] == null || fArray[i] <= 0.0f) {
                bl2 = true;
                continue;
            }
            n = 1;
        }
        if (n != 0 && (!bl || bl && !bl2)) {
            this.aaa(sFXPGainCategoriesArray, fArray);
            return true;
        }
        return false;
    }
}

