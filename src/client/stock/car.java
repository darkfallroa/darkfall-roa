// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class car {
    public String dqz;
    public String dra;
    public String fjk;
    public String drl;
    public int dak;
    public int drm;
    public int drn;
    public SFGUID esz = null;

    public car(cbe cbe2) {
        this.dqz = cbe2.dqz;
        this.dra = cbe2.dra;
        this.fjk = cbe2.fjk;
        this.drl = cbe2.drl;
        this.dak = cbe2.dak;
        this.drm = cbe2.drm;
        this.drn = cbe2.drn;
        this.esz = cbe2.esz;
    }

    public car(erz erz2) {
        this.dqz = erz2.avw();
        this.dra = erz2.avy();
        this.fjk = erz2.awc();
        this.drl = erz2.aws();
        this.dak = erz2.aqf();
        this.drm = erz2.axh();
        this.drn = erz2.axu();
        this.esz = erz2.auz();
    }
}

