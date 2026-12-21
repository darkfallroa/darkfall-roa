// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.SFXPGainCategories;

public class grm
extends gqy
implements ekp {
    private int nhn = -1;
    private int[] ajse = null;
    private boolean ajsf = true;
    private boolean ajsg = false;
    private boolean ajsh = false;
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

    public void aaa(SFXPGainCategories[] sFXPGainCategoriesArray) {
        int n;
        if (sFXPGainCategoriesArray == null) {
            this.ajse = null;
            this.ajsi = null;
            return;
        }
        this.ajsi = sFXPGainCategoriesArray;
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
            n = 0;
            for (int i = 0; i < this.ajsi.length; ++i) {
                if (this.ajsi[i] == null) continue;
                sFXPGainCategoriesArray2[n++] = this.ajsi[i];
            }
            this.ajsi = sFXPGainCategoriesArray2;
        }
        this.ajse = new int[this.ajsi.length];
        for (n = 0; n < this.ajsi.length; ++n) {
            this.ajse[n] = this.ajsi[n].ordinal();
        }
    }

    public boolean lmo() {
        return this.ajsf;
    }

    public void ayn(boolean bl) {
        this.ajsf = bl;
    }

    public boolean lmp() {
        return this.ajsg;
    }

    public void ayo(boolean bl) {
        this.ajsg = bl;
    }

    public boolean lmq() {
        return this.ajsh;
    }

    public void ayp(boolean bl) {
        this.ajsh = bl;
    }

    grm() {
        super(4633);
    }

    public boolean aam(String string, boolean bl) {
        int n;
        if (string == null || string.isEmpty()) {
            return false;
        }
        String[] stringArray = string.trim().split(";");
        SFXPGainCategories[] sFXPGainCategoriesArray = new SFXPGainCategories[stringArray.length];
        for (n = 0; n < sFXPGainCategoriesArray.length; ++n) {
            sFXPGainCategoriesArray[n] = SFXPGainCategories.getValueByName(stringArray[n].trim());
        }
        n = 0;
        boolean bl2 = false;
        for (int i = 0; i < sFXPGainCategoriesArray.length; ++i) {
            if (sFXPGainCategoriesArray[i] == null) {
                bl2 = true;
                continue;
            }
            n = 1;
        }
        if (n != 0 && (!bl || bl && !bl2)) {
            this.aaa(sFXPGainCategoriesArray);
            return true;
        }
        return false;
    }
}

