// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class eho
extends ebw {
    private String khc = null;
    private int acdw = -1;
    private int acdx = -1;
    private String acdy = null;
    private int acdz = -1;
    private int acea = -1;
    private int aceb = -1;

    public eho(Map map2) {
        super(map2);
    }

    public int knw() {
        if (this.acdw == -1) {
            try {
                this.acdw = Integer.parseInt((String)this.kla().get(ebs.atr("Index")));
            }
            catch (NumberFormatException numberFormatException) {
                this.acdw = -1;
            }
        }
        return this.acdw;
    }

    public int knx() {
        if (this.acdz == -1) {
            try {
                this.acdz = Integer.parseInt((String)this.kla().get(ebs.atr("FightFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.acdz = -1;
            }
        }
        return this.acdz;
    }

    public int kny() {
        if (this.aceb == -1) {
            try {
                this.aceb = Integer.parseInt((String)this.kla().get(ebs.atr("QuestFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.aceb = -1;
            }
        }
        return this.aceb;
    }

    public int knz() {
        if (this.acea == -1) {
            try {
                this.acea = Integer.parseInt((String)this.kla().get(ebs.atr("GankReviveFilter")));
            }
            catch (NumberFormatException numberFormatException) {
                this.acea = -1;
            }
        }
        return this.acea;
    }

    public int koa() {
        if (this.acdx == -1) {
            try {
                this.acdx = Integer.parseInt((String)this.kla().get(ebs.atr("Selected")));
            }
            catch (NumberFormatException numberFormatException) {
                this.acdx = -1;
            }
        }
        return this.acdx;
    }

    public String fhc() {
        if (this.khc == null) {
            this.khc = (String)this.kla().get(ebs.atr("ComplexName"));
        }
        return this.khc;
    }

    public String kob() {
        if (this.acdy == null) {
            this.acdy = (String)this.kla().get(ebs.atr("RefID"));
        }
        return this.acdy;
    }
}

