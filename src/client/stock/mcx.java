// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class mcx {
    private Map nxj = ner.rzk();
    private int ogj = 0;
    private int CurrentStage = 0;
    private long ofo = 0L;
    private long ofn = 0L;
    private boolean fft = false;

    public boolean fkt() {
        return this.fft;
    }

    public void abf(Map map2) {
        this.nxj = map2;
    }

    public Map fhs() {
        return this.nxj;
    }

    public int fla() {
        return this.ogj;
    }

    public void bbh(int n) {
        this.ogj = n;
    }

    public int flb() {
        return this.CurrentStage;
    }

    public void dmn(int n) {
        this.CurrentStage = n;
    }

    public boolean qsz() {
        return this.fft;
    }

    public void akk(boolean bl) {
        this.fft = bl;
    }

    public long qta() {
        return this.ofn;
    }

    public void abx(long l) {
        this.ofn = l;
    }

    public long qtb() {
        return this.ofo;
    }

    public void aby(long l) {
        this.ofo = l;
    }
}

