// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.math.BigDecimal;

public class amh {
    private BigDecimal eym = null;
    private BigDecimal eyn = null;
    private Integer eyo = null;
    private Float eyp = null;
    private String eyq = null;
    private String eyr = null;

    public amh() {
    }

    public amh(BigDecimal bigDecimal, BigDecimal bigDecimal2, int n, float f, String string, String string2) {
        this.eym = bigDecimal;
        this.eyn = bigDecimal2;
        this.eyo = n;
        this.eyp = Float.valueOf(f);
        this.eyq = string;
        this.eyr = string2;
    }

    public void clear() {
        this.eym = null;
        this.eyn = null;
        this.eyo = null;
        this.eyp = null;
        this.eyq = null;
        this.eyr = null;
    }

    public BigDecimal[] bke() {
        BigDecimal[] bigDecimalArray = new BigDecimal[]{this.eym, this.eyn};
        return bigDecimalArray;
    }

    public BigDecimal bkf() {
        return this.eym;
    }

    public BigDecimal bkg() {
        return this.eyn;
    }

    public Integer bkh() {
        return this.eyo;
    }

    public Float bki() {
        return this.eyp;
    }

    public String bkj() {
        return this.eyq;
    }

    public String bkk() {
        return this.eyr;
    }
}

