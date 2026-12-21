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

public class ify
extends hog {
    private bpp ewD = null;
    private Map iOv;
    private int iOw = 0;
    private int iOx = 0;
    private int iOy = 0;
    private int iOz = 0;
    private float iOA = 0.0f;
    private float iOB = 0.0f;
    private float bqA = 0.0f;
    private float bqB = 0.0f;
    private SFGUIClipType iOC = SFGUIClipType.CLIP_PARENT_CLIENT;
    private int deK = 0;
    private boolean cFi = false;
    private boolean Visible = true;
    private float iOD = 1.0f;
    private float iOE = 1.0f;
    private float iOF = 1.0f;
    private float iOG = 1.0f;
    private SFGUICursor iOH = SFGUICursor.DEFAULT;

    protected ify() {
    }

    public final void a(kzi kzi2) {
        ebk ebk2;
        if (this.iOv == null) {
            this.iOv = kvs.cgz();
        }
        if ((ebk2 = (ebk)this.iOv.get((Object)kzi2.kQV)) == null) {
            ebk2 = new ebk(null);
            this.iOv.put(kzi2.kQV, ebk2);
        }
        ebk2.fdr.add(kzi2);
        kzi2.h(this);
        this.c(kzi2.kQV);
    }

    public final void b(kzi kzi2) {
        if (this.iOv == null) {
            return;
        }
        ebk ebk2 = (ebk)this.iOv.get((Object)kzi2.kQV);
        if (ebk2 == null) {
            return;
        }
        if (ebk2.fdr.remove(kzi2)) {
            if (ebk2.fdr.isEmpty()) {
                this.iOv.remove((Object)kzi2.kQV);
                if (this.iOv.isEmpty()) {
                    this.iOv = null;
                }
            }
            kzi2.h(null);
            this.c(kzi2.kQV);
        }
    }

    protected final float a(SFGUIModifierType sFGUIModifierType) {
        ebk ebk2 = null;
        if (this.iOv != null) {
            ebk2 = (ebk)this.iOv.get((Object)sFGUIModifierType);
        }
        float f2 = 1.0f;
        if (ebk2 != null) {
            f2 *= ebk2.azQ();
        }
        if (sFGUIModifierType.isCascading() && this.bDo() != null) {
            f2 *= this.bDo().a(sFGUIModifierType);
        }
        return f2;
    }

    protected final float b(SFGUIModifierType sFGUIModifierType) {
        ebk ebk2 = null;
        if (this.iOv != null) {
            ebk2 = (ebk)this.iOv.get((Object)sFGUIModifierType);
        }
        float f2 = 0.0f;
        if (ebk2 != null) {
            f2 += ebk2.azR();
        }
        if (sFGUIModifierType.isCascading() && this.bDo() != null) {
            f2 *= this.bDo().b(sFGUIModifierType);
        }
        return f2;
    }

    public final void c(SFGUIModifierType sFGUIModifierType) {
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
                this.UM();
                break;
            }
            case POSITION_X: 
            case POSITION_Y: {
                this.UI();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    public final void a(jti jti2) {
        jti2.hId.a(jti2, this);
    }

    public final void b(jti jti2) {
        jti2.hId.b(jti2, this);
    }

    public final void z(float f2, float f3) {
        this.d(f2, f3, this.bCQ(), this.bCR());
    }

    public final void setSize(float f2, float f3) {
        this.d(this.bCO(), this.bCP(), f2, f3);
    }

    public final float bCO() {
        return this.iOA;
    }

    public final float bCP() {
        return this.iOB;
    }

    public final float bCQ() {
        return this.bqA;
    }

    public final float bCR() {
        return this.bqB;
    }

    public final float getX() {
        return this.iOA + this.b(SFGUIModifierType.POSITION_X);
    }

    public final float getY() {
        return this.iOB + this.b(SFGUIModifierType.POSITION_Y);
    }

    public final float bCS() {
        return this.bqA;
    }

    public final float bCT() {
        return this.bqB;
    }

    public final float bCU() {
        return this.getX() + this.bCS();
    }

    public final float bCV() {
        return this.getY() + this.bCT();
    }

    public final void d(float f2, float f3, float f4, float f5) {
        if (koz.C(this.bCO(), f2, fmw.csL) && koz.C(this.bCP(), f3, fmw.csL) && koz.C(this.bCQ(), f4, fmw.csL) && koz.C(this.bCR(), f5, fmw.csL)) {
            return;
        }
        this.iOA = f2;
        this.iOB = f3;
        this.bqA = f4;
        this.bqB = f5;
        this.UI();
    }

    public final int bCW() {
        return this.iOw;
    }

    public final int bCX() {
        return this.iOx;
    }

    public final int bCY() {
        return this.iOy;
    }

    public final int bCZ() {
        return this.iOz;
    }

    public final SFGUIClipType bDa() {
        return this.iOC;
    }

    public final void a(SFGUIClipType sFGUIClipType) {
        if (sFGUIClipType == null) {
            assert (false);
            return;
        }
        if (sFGUIClipType == this.iOC) {
            return;
        }
        this.iOC = sFGUIClipType;
        this.UL();
    }

    protected void UI() {
        if (this.a(SFGUIEventType.EVENT_BOUNDSRECT_CHANGED)) {
            lcc lcc2 = new lcc(this, this.getX(), this.getY(), this.bCS(), this.bCT());
            this.b(lcc2);
        }
        this.bDc();
    }

    protected void UJ() {
        this.LO.bjP();
        this.UL();
    }

    protected void UL() {
        this.LO.bjP();
    }

    protected void bDb() {
        this.bDc();
    }

    protected void bDc() {
        int n2;
        int n3;
        int n4;
        int n5;
        if (this.bDp()) {
            n5 = Math.round(this.getX());
            n4 = Math.round(this.getY());
            n3 = Math.round(this.bCU());
            n2 = Math.round(this.bCV());
        } else {
            if (this.bDo() == null) {
                return;
            }
            n5 = Math.round(this.ewD.dg(this.getX()));
            n4 = Math.round(this.ewD.dg(this.getY()));
            n3 = Math.round(this.ewD.dg(this.bCU()));
            n2 = Math.round(this.ewD.dg(this.bCV()));
        }
        if (n5 != this.iOw || n4 != this.iOx || n3 != this.iOy || n2 != this.iOz) {
            this.iOw = n5;
            this.iOx = n4;
            this.iOy = n3;
            this.iOz = n2;
            this.UJ();
        }
    }

    public SFGUIHitTestResult j(float f2, float f3) {
        if (f2 >= 0.0f && f2 < this.bCS() && f3 >= 0.0f && f3 < this.bCT()) {
            return SFGUIHitTestResult.HT_CLIENT;
        }
        return SFGUIHitTestResult.HT_NONE;
    }

    protected int bDd() {
        switch (this.iOC) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.bDo() == null) {
                    return this.bCW();
                }
                return Math.max(this.bCW(), this.bDo().bDd());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.bDo() == null) {
                    return this.bCW();
                }
                return Math.max(this.bCW(), Math.round(this.bDo().dg(0.0f)));
            }
        }
        return 0;
    }

    protected int bDe() {
        switch (this.iOC) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.bDo() == null) {
                    return this.bCX();
                }
                return Math.max(this.bCX(), this.bDo().bDe());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.bDo() == null) {
                    return this.bCX();
                }
                return Math.max(this.bCX(), Math.round(this.bDo().dh(0.0f)));
            }
        }
        return 0;
    }

    protected int bDf() {
        switch (this.iOC) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.bDo() == null) {
                    return this.bCY();
                }
                return Math.min(this.bCY(), this.bDo().bDf());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.bDo() == null) {
                    return this.bCY();
                }
                return Math.min(this.bCY(), Math.round(this.bDo().dg(this.bDo().UC())));
            }
        }
        return 0;
    }

    protected int bDg() {
        switch (this.iOC) {
            case CLIP_NONE: {
                return 0;
            }
            case CLIP_PARENT_ALL: {
                if (this.bDo() == null) {
                    return this.bCZ();
                }
                return Math.min(this.bCZ(), this.bDo().bDg());
            }
            case CLIP_PARENT_CLIENT: {
                if (this.bDo() == null) {
                    return this.bCZ();
                }
                return Math.min(this.bCZ(), Math.round(this.bDo().dh(this.bDo().UD())));
            }
        }
        return 0;
    }

    public float dg(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.bDo().dg(f2 + this.getX());
    }

    public float dh(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.bDo().dh(f2 + this.getY());
    }

    public final float hO(float f2) {
        return f2 - this.dg(0.0f);
    }

    public final float hP(float f2) {
        return f2 - this.dh(0.0f);
    }

    public float hQ(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.bDo().hO(this.dg(f2));
    }

    public float hR(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.bDo().hP(this.dh(f2));
    }

    public float hS(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.hO(this.bDo().dg(f2));
    }

    public float hT(float f2) {
        if (this.bDo() == null) {
            return f2;
        }
        return this.hP(this.bDo().dh(f2));
    }

    public final boolean isVisible() {
        return this.Visible;
    }

    public final boolean bDh() {
        if (!this.Visible) {
            return false;
        }
        if (this.bDp()) {
            return true;
        }
        if (this.ewD == null) {
            return false;
        }
        return this.ewD.bDh();
    }

    public final void setVisible(boolean bl2) {
        if (this.Visible == bl2) {
            return;
        }
        this.Visible = bl2;
        this.bDi();
    }

    protected void bDi() {
        if (this.a(SFGUIEventType.EVENT_VISIBLE_CHANGED)) {
            bnb bnb2 = new bnb(this, this.isVisible(), this.bDh());
            this.b(bnb2);
        }
        this.aGC();
    }

    protected final void aGC() {
        if (this.cFi != this.bDh()) {
            this.cFi = this.bDh();
            this.UK();
        }
    }

    protected void UK() {
        this.LO.bjO();
    }

    protected void UM() {
    }

    public final float bDj() {
        return this.iOG;
    }

    public final float bDk() {
        return this.iOG * this.a(SFGUIModifierType.OPACITY_LOCAL) * this.a(SFGUIModifierType.OPACITY_CASCADING);
    }

    public void setOpacity(float f2) {
        if (koz.C(this.iOG, f2, fmw.ghN)) {
            return;
        }
        this.iOG = f2;
        this.UM();
    }

    public void n(float f2, float f3, float f4) {
        if (koz.C(f2, this.iOD, fmw.ghN) && koz.C(f3, this.iOE, fmw.ghN) && koz.C(f4, this.iOF, fmw.ghN)) {
            return;
        }
        this.iOD = f2;
        this.iOE = f3;
        this.iOF = f4;
        this.UM();
    }

    public final float getR() {
        return this.iOD;
    }

    public final float getG() {
        return this.iOE;
    }

    public final float getB() {
        return this.iOF;
    }

    public final float bDl() {
        return this.getR() * this.a(SFGUIModifierType.COLOR_LOCAL) * this.a(SFGUIModifierType.COLOR_CASCADING) * this.a(SFGUIModifierType.COLOR_RED_LOCAL) * this.a(SFGUIModifierType.COLOR_RED_CASCADING);
    }

    public final float bDm() {
        return this.getG() * this.a(SFGUIModifierType.COLOR_LOCAL) * this.a(SFGUIModifierType.COLOR_CASCADING) * this.a(SFGUIModifierType.COLOR_GREEN_LOCAL) * this.a(SFGUIModifierType.COLOR_GREEN_CASCADING);
    }

    public final float bDn() {
        return this.getB() * this.a(SFGUIModifierType.COLOR_LOCAL) * this.a(SFGUIModifierType.COLOR_CASCADING) * this.a(SFGUIModifierType.COLOR_BLUE_LOCAL) * this.a(SFGUIModifierType.COLOR_BLUE_CASCADING);
    }

    public final bpp bDo() {
        return this.ewD;
    }

    void a(bpp bpp2, int n2) {
        this.ewD = bpp2;
        this.deK = n2;
        this.bDc();
        this.aGC();
        this.UM();
        this.LO.bjK();
        this.LO.bjO();
    }

    void BW(int n2) {
        this.deK = n2;
    }

    protected boolean bDp() {
        return this instanceof dsf;
    }

    public final SFGUICursor bDq() {
        return this.iOH;
    }

    public int iO(int n2) {
        return n2;
    }

    public final void a(SFGUICursor sFGUICursor) {
        if (sFGUICursor == this.iOH) {
            return;
        }
        this.iOH = sFGUICursor;
        if (this.aGp()) {
            this.LO.bjK();
        }
    }

    public final SFGUICursor bDr() {
        if (this.bDq() == SFGUICursor.DEFAULT) {
            if (this.bDo() == null) {
                return this.bDq();
            }
            return this.bDo().bDr();
        }
        return this.bDq();
    }

    public final boolean aGp() {
        return this.LO.e(this);
    }

    public void BX(int n2) {
    }

    public void BY(int n2) {
    }

    public void u(int n2, int n3, int n4) {
    }

    public void v(int n2, int n3, int n4) {
        if (this.a(SFGUIEventType.EVENT_MOUSE_MOVE)) {
            hgn hgn2 = new hgn(this, n2, n3, n4);
            this.b(hgn2);
        }
    }

    @Override
    public String toString() {
        return super.toString() + " X=" + this.getX() + " Y=" + this.getY() + " W=" + this.bCS() + " H=" + this.bCT() + " Visible=" + this.Visible;
    }
}

