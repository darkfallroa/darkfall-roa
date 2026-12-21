// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.hid.gui.util.SFGUIClipType;
import spenefett.hid.gui.util.SFGUICursor;
import spenefett.hid.gui.util.SFGUIHitTestResult;

public class ljh
extends ljg {
    private ljl bcea = null;
    private Map bcgt;
    private int bcgu = 0;
    private int bcgv = 0;
    private int bcgw = 0;
    private int bcgx = 0;
    private float bcgy = 0.0f;
    private float bcgz = 0.0f;
    private float zob = 0.0f;
    private float zoc = 0.0f;
    private SFGUIClipType bcha = SFGUIClipType.CLIP_PARENT_CLIENT;
    private int bchb = 0;
    private boolean bchc = false;
    private boolean Visible = true;
    private float bchd = 1.0f;
    private float bche = 1.0f;
    private float bchf = 1.0f;
    private float erh = 1.0f;
    private SFGUICursor bchg = SFGUICursor.DEFAULT;

    protected ljh() {
    }

    public final void aaa(lke lke2) {
        ljj ljj2;
        if (this.bcgt == null) {
            this.bcgt = ner.rzk();
        }
        if ((ljj2 = (ljj)this.bcgt.get((Object)lke2.bckx)) == null) {
            ljj2 = new ljj();
            this.bcgt.put(lke2.bckx, ljj2);
        }
        ljj2.bchk.add(lke2);
        lke2.aah(this);
        this.aac(lke2.bckx);
    }

    public final void aab(lke lke2) {
        if (this.bcgt == null) {
            return;
        }
        ljj ljj2 = (ljj)this.bcgt.get((Object)lke2.bckx);
        if (ljj2 == null) {
            return;
        }
        if (ljj2.bchk.remove(lke2)) {
            if (ljj2.bchk.isEmpty()) {
                this.bcgt.remove((Object)lke2.bckx);
                if (this.bcgt.isEmpty()) {
                    this.bcgt = null;
                }
            }
            lke2.aah(null);
            this.aac(lke2.bckx);
        }
    }

    protected final float aaa(SFGUIModifierType sFGUIModifierType) {
        ljj ljj2 = null;
        if (this.bcgt != null) {
            ljj2 = (ljj)this.bcgt.get((Object)sFGUIModifierType);
        }
        float f = 1.0f;
        if (ljj2 != null) {
            f *= ljj2.qby();
        }
        if (sFGUIModifierType.isCascading() && this.qbt() != null) {
            f *= this.qbt().aaa(sFGUIModifierType);
        }
        return f;
    }

    protected final float aab(SFGUIModifierType sFGUIModifierType) {
        ljj ljj2 = null;
        if (this.bcgt != null) {
            ljj2 = (ljj)this.bcgt.get((Object)sFGUIModifierType);
        }
        float f = 0.0f;
        if (ljj2 != null) {
            f += ljj2.qbz();
        }
        if (sFGUIModifierType.isCascading() && this.qbt() != null) {
            f *= this.qbt().aab(sFGUIModifierType);
        }
        return f;
    }

    public final void aac(SFGUIModifierType sFGUIModifierType) {
        switch (sFGUIModifierType) {
            case OPACITY_LOCAL: 
            case OPACITY_CASCADING: 
            case COLOR_LOCAL: 
            case COLOR_CASCADING: 
            case COLOR_RED_LOCAL: 
            case COLOR_RED_CASCADING: 
            case COLOR_GREEN_LOCAL: 
            case COLOR_GREEN_CASCADING: 
            case COLOR_BLUE_LOCAL: 
            case COLOR_BLUE_CASCADING: {
                this.qbk();
                break;
            }
            case POSITION_X: 
            case POSITION_Y: {
                this.qaw();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public final void aaa(ljo ljo2) {
        ljo2.bcid.aaa(ljo2, this);
    }

    public final void aab(ljo ljo2) {
        ljo2.bcid.aab(ljo2, this);
    }

    public final void abj(float f, float f2) {
        this.aae(f, f2, this.qal(), this.qam());
    }

    public final void abk(float f, float f2) {
        this.aae(this.qaj(), this.qak(), f, f2);
    }

    public final float qaj() {
        return this.bcgy;
    }

    public final float qak() {
        return this.bcgz;
    }

    public final float qal() {
        return this.zob;
    }

    public final float qam() {
        return this.zoc;
    }

    public final float getX() {
        return this.bcgy + this.aab(SFGUIModifierType.POSITION_X);
    }

    public final float getY() {
        return this.bcgz + this.aab(SFGUIModifierType.POSITION_Y);
    }

    public final float qan() {
        return this.zob;
    }

    public final float qao() {
        return this.zoc;
    }

    public final float qap() {
        return this.getX() + this.qan();
    }

    public final float qaq() {
        return this.getY() + this.qao();
    }

    public final void aae(float f, float f2, float f3, float f4) {
        if (nfu.aav(this.qaj(), f, ljc.bcfp) && nfu.aav(this.qak(), f2, ljc.bcfp) && nfu.aav(this.qal(), f3, ljc.bcfp) && nfu.aav(this.qam(), f4, ljc.bcfp)) {
            return;
        }
        this.bcgy = f;
        this.bcgz = f2;
        this.zob = f3;
        this.zoc = f4;
        this.qaw();
    }

    public final int qar() {
        return this.bcgu;
    }

    public final int qas() {
        return this.bcgv;
    }

    public final int qat() {
        return this.bcgw;
    }

    public final int qau() {
        return this.bcgx;
    }

    public final SFGUIClipType qav() {
        return this.bcha;
    }

    public final void aaa(SFGUIClipType sFGUIClipType) {
        if (sFGUIClipType == null) {
            assert (false);
            return;
        }
        if (sFGUIClipType == this.bcha) {
            return;
        }
        this.bcha = sFGUIClipType;
        this.qay();
    }

    protected void qaw() {
        if (this.aaa(SFGUIEventType.EVENT_BOUNDSRECT_CHANGED)) {
            ljz ljz2 = new ljz(this, this.getX(), this.getY(), this.qan(), this.qao());
            this.aaa(ljz2);
        }
        this.qba();
    }

    protected void qax() {
        this.bcgr.qag();
        this.qay();
    }

    protected void qay() {
        this.bcgr.qag();
    }

    protected void qaz() {
        this.qba();
    }

    protected void qba() {
        int n;
        int n2;
        int n3;
        int n4;
        if (this.qbu()) {
            n4 = Math.round(this.getX());
            n3 = Math.round(this.getY());
            n2 = Math.round(this.qap());
            n = Math.round(this.qaq());
        } else {
            if (this.qbt() == null) {
                return;
            }
            n4 = Math.round(this.bcea.atz(this.getX()));
            n3 = Math.round(this.bcea.atz(this.getY()));
            n2 = Math.round(this.bcea.atz(this.qap()));
            n = Math.round(this.bcea.atz(this.qaq()));
        }
        if (n4 != this.bcgu || n3 != this.bcgv || n2 != this.bcgw || n != this.bcgx) {
            this.bcgu = n4;
            this.bcgv = n3;
            this.bcgw = n2;
            this.bcgx = n;
            this.qax();
        }
    }

    public SFGUIHitTestResult abl(float f, float f2) {
        if (f >= 0.0f && f < this.qan() && f2 >= 0.0f && f2 < this.qao()) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    protected int qbb() {
        switch (this.bcha) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.qbt() == null) {
                    return this.qar();
                }
                return Math.max(this.qar(), this.qbt().qbb());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.qbt() == null) {
                    return this.qar();
                }
                return Math.max(this.qar(), Math.round(this.qbt().atz(0.0f)));
            }
        }
        return 0;
    }

    protected int qbc() {
        switch (this.bcha) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.qbt() == null) {
                    return this.qas();
                }
                return Math.max(this.qas(), this.qbt().qbc());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.qbt() == null) {
                    return this.qas();
                }
                return Math.max(this.qas(), Math.round(this.qbt().aua(0.0f)));
            }
        }
        return 0;
    }

    protected int qbd() {
        switch (this.bcha) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.qbt() == null) {
                    return this.qat();
                }
                return Math.min(this.qat(), this.qbt().qbd());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.qbt() == null) {
                    return this.qat();
                }
                return Math.min(this.qat(), Math.round(this.qbt().atz(this.qbt().qca())));
            }
        }
        return 0;
    }

    protected int qbe() {
        switch (this.bcha) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.qbt() == null) {
                    return this.qau();
                }
                return Math.min(this.qau(), this.qbt().qbe());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.qbt() == null) {
                    return this.qau();
                }
                return Math.min(this.qau(), Math.round(this.qbt().aua(this.qbt().qcb())));
            }
        }
        return 0;
    }

    public float atz(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.qbt().atz(f + this.getX());
    }

    public float aua(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.qbt().aua(f + this.getY());
    }

    public final float aub(float f) {
        return f - this.atz(0.0f);
    }

    public final float auc(float f) {
        return f - this.aua(0.0f);
    }

    public float aud(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.qbt().aub(this.atz(f));
    }

    public float aue(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.qbt().auc(this.aua(f));
    }

    public float auf(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.aub(this.qbt().atz(f));
    }

    public float aug(float f) {
        if (this.qbt() == null) {
            return f;
        }
        return this.auc(this.qbt().aua(f));
    }

    public final boolean qbf() {
        return this.Visible;
    }

    public final boolean qbg() {
        if (!this.Visible) {
            return false;
        }
        if (this.qbu()) {
            return true;
        }
        if (this.bcea == null) {
            return false;
        }
        return this.bcea.qbg();
    }

    public final void bhq(boolean bl) {
        if (this.Visible == bl) {
            return;
        }
        this.Visible = bl;
        this.qbh();
    }

    protected void qbh() {
        if (this.aaa(SFGUIEventType.EVENT_VISIBLE_CHANGED)) {
            lkd lkd2 = new lkd(this, this.qbf(), this.qbg());
            this.aaa(lkd2);
        }
        this.qbi();
    }

    protected final void qbi() {
        if (this.bchc != this.qbg()) {
            this.bchc = this.qbg();
            this.qbj();
        }
    }

    protected void qbj() {
        this.bcgr.qaf();
    }

    protected void qbk() {
    }

    public final float qbl() {
        return this.erh;
    }

    public final float qbm() {
        return this.erh * this.aaa(SFGUIModifierType.OPACITY_LOCAL) * this.aaa(SFGUIModifierType.OPACITY_CASCADING);
    }

    public void abf(float f) {
        if (nfu.aav(this.erh, f, ljc.bcfq)) {
            return;
        }
        this.erh = f;
        this.qbk();
    }

    public void aar(float f, float f2, float f3) {
        if (nfu.aav(f, this.bchd, ljc.bcfq) && nfu.aav(f2, this.bche, ljc.bcfq) && nfu.aav(f3, this.bchf, ljc.bcfq)) {
            return;
        }
        this.bchd = f;
        this.bche = f2;
        this.bchf = f3;
        this.qbk();
    }

    public final float qbn() {
        return this.bchd;
    }

    public final float qbo() {
        return this.bche;
    }

    public final float qbp() {
        return this.bchf;
    }

    public final float qbq() {
        return this.qbn() * this.aaa(SFGUIModifierType.COLOR_LOCAL) * this.aaa(SFGUIModifierType.COLOR_CASCADING) * this.aaa(SFGUIModifierType.COLOR_RED_LOCAL) * this.aaa(SFGUIModifierType.COLOR_RED_CASCADING);
    }

    public final float qbr() {
        return this.qbo() * this.aaa(SFGUIModifierType.COLOR_LOCAL) * this.aaa(SFGUIModifierType.COLOR_CASCADING) * this.aaa(SFGUIModifierType.COLOR_GREEN_LOCAL) * this.aaa(SFGUIModifierType.COLOR_GREEN_CASCADING);
    }

    public final float qbs() {
        return this.qbp() * this.aaa(SFGUIModifierType.COLOR_LOCAL) * this.aaa(SFGUIModifierType.COLOR_CASCADING) * this.aaa(SFGUIModifierType.COLOR_BLUE_LOCAL) * this.aaa(SFGUIModifierType.COLOR_BLUE_CASCADING);
    }

    public final ljl qbt() {
        return this.bcea;
    }

    void aaa(ljl ljl2, int n) {
        this.bcea = ljl2;
        this.bchb = n;
        this.qba();
        this.qbi();
        this.qbk();
        this.bcgr.qaa();
        this.bcgr.qaf();
    }

    void djp(int n) {
        this.bchb = n;
    }

    protected boolean qbu() {
        return this instanceof ljk;
    }

    public final SFGUICursor qbv() {
        return this.bchg;
    }

    public int djq(int n) {
        return n;
    }

    public final void aaa(SFGUICursor sFGUICursor) {
        if (sFGUICursor == this.bchg) {
            return;
        }
        this.bchg = sFGUICursor;
        if (this.qbx()) {
            this.bcgr.qaa();
        }
    }

    public final SFGUICursor qbw() {
        if (this.qbv() == SFGUICursor.DEFAULT) {
            if (this.qbt() == null) {
                return this.qbv();
            }
            return this.qbt().qbw();
        }
        return this.qbv();
    }

    public final boolean qbx() {
        return this.bcgr.aaa(this);
    }

    public void djr(int n) {
    }

    public void djs(int n) {
    }

    public void abd(int n, int n2, int n3) {
    }

    public void abe(int n, int n2, int n3) {
        if (this.aaa(SFGUIEventType.EVENT_MOUSE_MOVE)) {
            lkb lkb2 = new lkb(this, n, n2, n3);
            this.aaa(lkb2);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " X=" + this.getX() + " Y=" + this.getY() + " W=" + this.qan() + " H=" + this.qao() + " Visible=" + this.Visible;
    }
}

