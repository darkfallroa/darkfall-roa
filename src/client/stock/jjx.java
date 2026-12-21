// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFStore;
import spenefett.util.SFGUID;

public class jjx {
    public static final nhw aujw = hhq.akxy;
    private final njj aujx;
    private final SFStore aujy;
    final nfo aujz = new nfo();
    final hjv auka = new hjv();
    private final ndf aukb = new jjy(this);
    private final ndf aukc = new jjz(this);

    public void oad() {
        this.aaa(9, 0.0, 0.0, null, 0.0, false);
    }

    public void aac(double d, double d2, double d3) {
        this.aaa(9, d2, d, null, d3, false);
    }

    public void atk(float f) {
        this.auka.aljg = f;
        this.aujz.say();
    }

    void aaa(int n, double d, double d2, SFGUID sFGUID, double d3, boolean bl) {
        switch (n) {
            case 9: {
                if (d == 0.0) {
                    this.auka.aljd = false;
                } else {
                    this.auka.aljd = true;
                    this.auka.alje = (float)d2;
                    this.auka.aljf = (float)d;
                    this.auka.aljg = 0.0f;
                }
                this.aujz.say();
                break;
            }
            case 0: {
                if (d == 0.0) {
                    this.auka.aliz = false;
                } else {
                    this.auka.aliz = true;
                    this.auka.alja = (float)d2;
                    this.auka.aljb = (float)d;
                    this.auka.aljc = 0.0f;
                }
                this.aujz.say();
                break;
            }
            case 1: {
                if (d == 0.0) {
                    this.auka.aljt = false;
                } else {
                    this.auka.aljt = true;
                    this.auka.alju = d2;
                    this.auka.aljv = d;
                }
                this.aujz.say();
                break;
            }
            case 2: {
                if (d == 0.0) {
                    this.auka.aljw = false;
                } else {
                    this.auka.aljw = true;
                    this.auka.aljx = d2;
                    this.auka.aljy = d;
                }
                this.aujz.say();
                break;
            }
            case 3: {
                if (d == 0.0) {
                    this.auka.aliw = false;
                } else {
                    this.auka.aliw = true;
                    this.auka.alix = d2;
                    this.auka.cqzu = d3;
                    this.auka.aliy = d;
                }
                this.aujz.say();
                break;
            }
            case 4: {
                hrv hrv2 = this.aujy.bjz(sFGUID);
                if (hrv2 == null || !(hrv2 instanceof hsf)) break;
                hsf hsf2 = (hsf)hrv2;
                hsf2.aah(d2, d);
                break;
            }
            case 5: {
                if (d == 0.0) {
                    this.auka.aljo = false;
                } else {
                    hrv hrv3 = this.aujy.bjz(sFGUID);
                    if (hrv3 == null || !(hrv3 instanceof hsf)) break;
                    this.auka.aljn = (hsf)hrv3;
                    this.auka.aljp = bl;
                    this.auka.aljo = true;
                    this.auka.aljq = d2;
                    this.auka.aljr = d3;
                    this.auka.aljs = d;
                }
                this.aujz.say();
                break;
            }
            case 8: {
                if (d == 0.0) {
                    this.auka.alji = false;
                } else {
                    hrv hrv4 = this.aujy.bjz(sFGUID);
                    if (hrv4 == null || !(hrv4 instanceof hsf)) break;
                    this.auka.aljh = (hsf)hrv4;
                    this.auka.aljj = bl;
                    this.auka.alji = true;
                    this.auka.aljk = d2;
                    this.auka.aljl = d3;
                    this.auka.aljm = d;
                }
                this.aujz.say();
                break;
            }
            case 6: {
                if (d == 0.0) {
                    this.auka.aljz = false;
                } else {
                    this.auka.aljz = true;
                    this.auka.alka = d2;
                    this.auka.alkb = d;
                }
                this.aujz.say();
                break;
            }
            case 7: {
                if (d == 0.0) {
                    this.auka.alkc = false;
                } else {
                    this.auka.alkc = true;
                    this.auka.alkd = d2;
                    this.auka.alke = d;
                }
                this.aujz.say();
                break;
            }
            default: {
                assert (false) : n;
                return;
            }
        }
    }

    public jjx(njj njj2, SFStore sFStore) {
        this.aujx = njj2;
        this.aujy = sFStore;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
        assert (this.aujz.saz());
    }

    public final ndi oae() {
        return this.aujz;
    }

    public final hjv oaf() {
        return this.auka.lzm();
    }

    private void bal(boolean bl) {
        this.aujx.btpz.aab(bl, esh.class, this.aukb);
        this.aujx.btpz.aab(bl, esi.class, this.aukc);
    }
}

