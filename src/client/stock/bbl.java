// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;

public class bbl {
    public static final float hxs = 0.25f;
    private String hxt;
    private int hxu = -1;
    private List hxv = ner.rzj();
    private List hxw = ner.rzj();
    private List hxx = ner.rzj();
    private int hxy = -1;
    private int hxz = -1;
    private int hya = -1;
    private int hyb = -1;
    private int hyc = -1;
    private int hyd = -1;
    private int hye = -1;
    private int hyf = -1;
    private int hyg = -1;
    private int hyh = -1;
    private boolean hyi;
    private String hyj = null;
    private String cchw = null;
    private int cchx = -1;

    public void agl(String string) {
        int n = this.aac(string, true);
        this.hxw.add(n);
    }

    public void agm(String string) {
        int n = this.aac(string, true);
        this.hxv.add(n);
    }

    public void aaa(bbk bbk2) {
        this.hxx.add(bbk2);
    }

    public String coh() {
        String string = SFGamelogicInfo.sby().dww(this.hxu);
        return string;
    }

    public int coi() {
        return this.hxu;
    }

    public void aqs(int n) {
        this.hxu = n;
    }

    public String coj() {
        return this.hxt;
    }

    public void agn(String string) {
        this.hxt = string;
    }

    private int ago(String string) {
        return this.aac(string, true);
    }

    private int aac(String string, boolean bl) {
        int n;
        if (string == null || string.equals("")) {
            if (!bl) {
                return -1;
            }
            nhv.aav(5, "SFStructureInfo", "getSpecialEffectType() Unknown EffectName: " + string);
            assert (false);
        }
        if ((n = SFSpecialEffectConstants.ago(string)) <= 0 && bl) {
            nhv.aav(5, "SFStructureInfo", "getSpecialEffectType() Unknown Effect: " + string);
            assert (false);
        }
        return n;
    }

    public boolean cok() {
        return this.hyi;
    }

    public void afr(boolean bl) {
        this.hyi = bl;
    }

    public List col() {
        return this.hxv;
    }

    public void abf(List list) {
        this.hxv = list;
    }

    public int com() {
        return this.hyd;
    }

    public void aqt(int n) {
        this.hyd = n;
    }

    public int coo() {
        return this.hyc;
    }

    public void aqu(int n) {
        this.hyc = n;
    }

    public int cop() {
        return this.hxz;
    }

    public void aqv(int n) {
        this.hxz = n;
    }

    public int coq() {
        return this.hxy;
    }

    public void aqw(int n) {
        this.hxy = n;
    }

    public List cor() {
        return this.hxx;
    }

    public bbk aqx(int n) {
        for (bbk bbk2 : this.hxx) {
            if (bbk2.cdo() != n) continue;
            return bbk2;
        }
        return null;
    }

    public void abg(List list) {
        this.hxx = list;
    }

    public int cos() {
        return this.hyb;
    }

    public void aqy(int n) {
        this.hyb = n;
    }

    public int cot() {
        return this.hya;
    }

    public void aqz(int n) {
        this.hya = n;
    }

    public int cou() {
        return this.hye;
    }

    public void ara(int n) {
        this.hye = n;
    }

    public int cov() {
        return this.hyf;
    }

    public void arb(int n) {
        this.hyf = n;
    }

    public int cow() {
        return this.hyg;
    }

    public void arc(int n) {
        this.hyg = n;
    }

    public int cox() {
        return this.hyh;
    }

    public void ard(int n) {
        this.hyh = n;
    }

    public final String coy() {
        return this.hyj;
    }

    public final void agp(String string) {
        this.hyj = string;
    }

    public final String uko() {
        return this.cchw;
    }

    public final void bzg(String string) {
        this.cchw = string;
    }

    public final int ukp() {
        return this.cchx;
    }

    public final void eep(int n) {
        this.cchx = n;
    }
}

