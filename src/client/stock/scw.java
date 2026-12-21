// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class scw
extends kay {
    final hzc cumr;
    private final SFComponentText cums;
    private final kvo cumt;
    private final kvo cumu;
    private final kvo cumv;
    private boolean cumm;
    private SFPoint cumw;
    private boolean aovp;
    private SFChatHighlightLevel cumx;
    private int cmox;
    final /* synthetic */ scr cumy;

    scw(scr scr2, hzc hzc2, int n) {
        this.cumy = scr2;
        super(scr2.culm, null, new SFPoint(10, n), new SFSize(170, 24));
        this.cmox = -1;
        this.cumr = hzc2;
        this.cumt = new kvo((kbr)scr2.culm, null, SFPoint.ZERO, new SFSize(170, 24), scr.cumd);
        this.cumt.abi(5.3125f, 0.75f);
        this.aal(this.cumt);
        this.cumu = new kvo((kbr)scr2.culm, null, new SFPoint(0, 3), new SFSize(3, 18), scr.cumd);
        this.cumu.abi(0.09375f, 0.5625f);
        this.aal(this.cumu);
        this.cums = new SFComponentText(scr2.culm, null, new SFPoint(8, 0), new SFSize(138, 24), scr2.culm.awvu, hzc2.getDisplayName());
        this.aal(this.cums);
        this.cumv = new kvo((kbr)scr2.culm, null, new SFPoint(150, 3), new SFSize(16, 16), scr.cumf);
        this.cumv.abw(sjj.cwce);
        this.aal(this.cumv);
        kvo kvo2 = new kvo((kbr)scr2.culm, null, new SFPoint(0, 19), new SFSize(170, 5), scr.cume);
        kvo2.abi(34.0f, 1.0f);
        this.aal(kvo2);
        this.yhy();
    }

    void yhy() {
        if (this.cumy.cqe(this.cumr.aper)) {
            this.cumt.bew(false);
            this.cumt.abw(sjj.cwck);
        } else if (this.cumm) {
            this.cumt.bew(false);
            this.cumt.abw(sjj.cwcl);
        } else {
            this.cumt.bew(true);
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.cumm = true;
        this.yhy();
    }

    @Override
    public void muh() {
        super.muh();
        this.cumm = false;
        this.yhy();
        this.cumv.abw(sjj.cwce);
    }

    private boolean yhz() {
        SFPoint sFPoint = this.ovk();
        return sFPoint.X >= this.cumv.ovn() - 3 && sFPoint.X < this.cumv.ovn() + 16 + 3 && sFPoint.Y >= 0 && sFPoint.Y < 24;
    }

    private void yia() {
        SFPoint sFPoint = this.abj(SFPoint.ZERO);
        if (this.cumy.cqe(this.cumr.aper)) {
            this.cumy.yhu();
        }
        this.cumy.culn.aaa(this.cumr, new SFPoint(Math.max(0, sFPoint.X - 420), sFPoint.Y));
    }

    void bhc(float f) {
        SFChatHighlightLevel sFChatHighlightLevel = this.cumr.mtc();
        if (sFChatHighlightLevel == SFChatHighlightLevel.LEVEL_NONE) {
            if (this.cumx != sFChatHighlightLevel) {
                this.cums.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
                this.cumu.bew(true);
                this.cumx = sFChatHighlightLevel;
                this.cmox = -1;
            }
            return;
        }
        int n = Math.round(f * 64.0f);
        if (sFChatHighlightLevel == this.cumx && n == this.cmox) {
            return;
        }
        this.cumx = sFChatHighlightLevel;
        this.cmox = n;
        SFColorRGBA sFColorRGBA = this.cumy.culn.apdf.aab(sFChatHighlightLevel);
        SFColorRGBA sFColorRGBA2 = new SFColorRGBA(sFColorRGBA.r, sFColorRGBA.g, sFColorRGBA.b, (float)n / 64.0f);
        this.cums.abw(sFColorRGBA2);
        this.cumu.bew(false);
        this.cumu.abw(sFColorRGBA2);
    }

    @Override
    public void cne() {
        if (this.cumy.culm.ozq() == this) {
            this.cumy.culm.aat(this);
        }
        super.cne();
    }

    @Override
    public void lyq() {
        super.lyq();
        this.cumw = this.cumy.culm.anux.ovk();
        this.aovp = false;
        this.cumy.culm.aau(this);
    }

    @Override
    public void lxy() {
        super.lxy();
        this.cumv.abw(this.yhz() ? sjj.cwca : sjj.cwce);
        if (this.cumw == null) {
            return;
        }
        SFPoint sFPoint = this.cumy.culm.anux.ovk();
        if (!(this.aovp || Math.abs(sFPoint.X - this.cumw.X) <= 6 && Math.abs(sFPoint.Y - this.cumw.Y) <= 6)) {
            this.aovp = true;
        }
    }

    @Override
    public void lzu() {
        this.cumv.abw(this.yhz() ? sjj.cwca : sjj.cwce);
        this.yib();
    }

    @Override
    public void lxz() {
        super.lxz();
        if (this.cumy.culm.ozq() == this) {
            this.cumy.culm.aat(this);
        }
        if (this.cumw == null) {
            return;
        }
        this.cumw = null;
        SFPoint sFPoint = this.cumy.culm.anux.ovk();
        if (this.aovp) {
            this.aovp = false;
            if (!this.cumy.ovz()) {
                if (this.cumy.cqe(this.cumr.aper)) {
                    this.cumy.yhu();
                }
                this.cumy.culn.aaa(this.cumr, sFPoint);
            }
            return;
        }
        if (this.yhz()) {
            this.yia();
            return;
        }
        if (this.cumy.cqe(this.cumr.aper)) {
            this.cumy.yhu();
        } else {
            this.cumy.aaw(this.cumr);
        }
    }

    private void yib() {
        super.lzu();
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.cumy.culm.axbn, this.cumr.getDisplayName()));
        arrayList.add(new kdu(this.cumy.culm.axbq, (this.yhz() ? nfb.cxmk : nfb.cxmj).fjh()));
        this.cumy.culm.aaa(null, arrayList);
    }

    @Override
    public void lzj() {
        super.lzj();
        this.cumy.culm.aaa(new String[]{nfb.cxmh.fjh()}, new ndk[]{new scx(this)});
    }
}

