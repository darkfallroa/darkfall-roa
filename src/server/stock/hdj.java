// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class hdj
extends huy {
    private String aAN = null;
    private int hUC = -1;
    private int hUD = -1;
    private String hUE = null;
    private int fUi = -1;
    private int hUF = -1;
    private int hUG = -1;

    public hdj(Map map2) {
        super(map2);
    }

    public int boM() {
        if (this.hUC == -1) {
            try {
                this.hUC = Integer.parseInt((String)this.bxX().get(fin.iW("Index")));
            }
            catch (NumberFormatException numberFormatException) {
                this.hUC = -1;
            }
        }
        return this.hUC;
    }

    public int boN() {
        if (this.fUi == -1) {
            try {
                this.fUi = Integer.parseInt((String)this.bxX().get(fin.iW("FightFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.fUi = -1;
            }
        }
        return this.fUi;
    }

    public int boO() {
        if (this.hUG == -1) {
            try {
                this.hUG = Integer.parseInt((String)this.bxX().get(fin.iW("QuestFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.hUG = -1;
            }
        }
        return this.hUG;
    }

    public int boP() {
        if (this.hUF == -1) {
            try {
                this.hUF = Integer.parseInt((String)this.bxX().get(fin.iW("GankReviveFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.hUF = -1;
            }
        }
        return this.hUF;
    }

    public int boQ() {
        if (this.hUD == -1) {
            try {
                this.hUD = Integer.parseInt((String)this.bxX().get(fin.iW("Selected")));
            }
            catch (NumberFormatException numberFormatException) {
                this.hUD = -1;
            }
        }
        return this.hUD;
    }

    public String aQG() {
        if (this.aAN == null) {
            this.aAN = (String)this.bxX().get(fin.iW("ComplexName"));
        }
        return this.aAN;
    }

    public String boR() {
        if (this.hUE == null) {
            this.hUE = (String)this.bxX().get(fin.iW("RefID"));
        }
        return this.hUE;
    }
}

