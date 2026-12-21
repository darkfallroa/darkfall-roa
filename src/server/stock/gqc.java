// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gqc
extends hfa
implements aiw {
    em ffv;
    gru hAf;
    private final tu hpL;
    private static final int dEy = 22;
    private static final int hpI = 8;
    private static final int hpJ = 30;
    private static final int hpK = 100;
    private final Map hAg = kvs.cgz();
    private final Map hAh = kvs.cgz();
    private final hkk hAi;
    private final hkk hAj;
    private final py hAk;
    private final py hAl;
    private final py hAm;
    private final hkk hAn;
    private final hkk hAo;
    private final hkk hAp;
    private final eyp hAq;
    private final eyp hAr;
    private final eyp hAs;
    private final eyp hAt;
    private final eyp hAu;
    private final eyp hAv;
    private final bua hAw;
    private final bua hAx;

    public gqc(em em2, gru gru2, SFPoint sFPoint, int n2) {
        super((hnf)em2.aK, (String)null, sFPoint, new SFSize(n2, 1000), em2.aK.kEz);
        this.ffv = em2;
        this.hAf = gru2;
        this.hpL = this.ffv.aK.end;
        int n3 = this.hpL.Rc.Y;
        this.hAo = this.a(SFChatUIConfig$ChatOption.GlobalTimestamps, n3, "Show timestamps");
        this.hAp = this.a(SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps, n3 += 30, "Show seconds in timestamps");
        this.hAi = this.a(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGameMode, n3 += 30, "Enter deactivates chat editor in game mode");
        this.hAj = this.a(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGUIMode, n3 += 30, "Enter deactivates chat editor in GUI mode");
        this.hAk = this.a(SFChatUIConfig$ChatOption.GlobalHistoryLength, n3 += 30, "Maximum number of lines in history", 200.0, 2000.0, 100.0);
        this.hAl = this.a(SFChatUIConfig$ChatOption.GlobalHistoryAge, n3 += 30, "Maximum age of lines in history, in hours", 1.0, 48.0, 1.0);
        this.hAn = this.a(SFChatUIConfig$ChatOption.GlobalLogging, n3 += 30, "Log all chat");
        this.hAm = this.a(SFChatUIConfig$ChatOption.GlobalMaxRememberedDetachedViews, n3 += 30, "Maximum number of closed tabs to remember", 0.0, 50.0, 1.0);
        this.hAq = this.b(SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation, n3 += 30, "Location of small onscreen text");
        this.hAr = this.b(SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation, n3 += 30, "Location of medium-sized onscreen text");
        this.hAs = this.b(SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation, n3 += 30, "Location of large onscreen text");
        this.hAt = this.c(SFChatUIConfig$ChatOption.GlobalHighlightHighColorName, n3 += 30, "Color of highlighted tabs with high importance");
        this.hAu = this.c(SFChatUIConfig$ChatOption.GlobalHighlightMediumColorName, n3 += 30, "Color of highlighted tabs with medium importance");
        this.hAv = this.c(SFChatUIConfig$ChatOption.GlobalHighlightLowColorName, n3 += 30, "Color of highlighted tabs with low importance");
        n3 += 30;
        this.hAw = new bua(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n3 += 30), new SFSize(200, 28), SFControlButton$Mode.Click, this.ffv.aK.kDZ, "Show all chat windows");
        this.hAw.eB().a(true, new gwi(this, this.hAw));
        this.c(this.hAw);
        this.hAx = new bua(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n3 += 36), new SFSize(200, 28), SFControlButton$Mode.Click, this.ffv.aK.kDZ, "Show all chat tabs");
        this.hAx.eB().a(true, new gwi(this, this.hAx));
        this.c(this.hAx);
        this.bhW();
    }

    private void f(gh gh2) {
        if (gh2 == this.hAw) {
            this.ffv.cV();
        } else if (gh2 == this.hAx) {
            this.ffv.cU();
        }
    }

    private hkk a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string) {
        hkk hkk2 = new hkk((hnf)this.ffv.aK, (String)null, new SFPoint(this.hpL.Rc.X + 100 - this.ffv.aK.gkd.ftk.ang.W, n2), new SFSize(this.ffv.aK.gkd.ftk.ang.W + this.ffv.aK.gkd.inz + this.beR(), 22), this.ffv.aK.gkd, string);
        hkk2.eB().a(true, new zi(this, sFChatUIConfig$ChatOption));
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.e(sFChatUIConfig$ChatOption));
        this.c(hkk2);
        this.hAh.put(sFChatUIConfig$ChatOption, hkk2);
        return hkk2;
    }

    private py a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string, double d2, double d3, double d4) {
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.e(sFChatUIConfig$ChatOption));
        py py2 = new py(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.ffv.aK.kEI, d2, d3, ((Integer)this.hAg.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d4);
        py2.lT().bpc().a(true, new ckz(this, py2, sFChatUIConfig$ChatOption));
        this.c(py2);
        this.hAh.put(sFChatUIConfig$ChatOption, py2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.ffv.aK.kDF, string);
        this.c(dck2);
        return py2;
    }

    private eyp b(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string) {
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.e(sFChatUIConfig$ChatOption));
        eyp eyp2 = new eyp(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.ffv.aK.kER, this.ffv.aK.kEO, 100, new fxq(this, sFChatUIConfig$ChatOption));
        for (SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation : SFChatUIConfig$ScrollerLocation.VALUES) {
            eyp2.fIx.aV(sFChatUIConfig$ScrollerLocation.toString());
        }
        eyp2.aJK.qR(((SFChatUIConfig$ScrollerLocation)((Object)this.hAg.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.c(eyp2);
        this.hAh.put(sFChatUIConfig$ChatOption, eyp2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.ffv.aK.kDF, string);
        this.c(dck2);
        return eyp2;
    }

    private eyp c(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string) {
        Object object2;
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.e(sFChatUIConfig$ChatOption));
        eyp eyp2 = new eyp(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.ffv.aK.kER, this.ffv.aK.kEO, 100, new loj(this, sFChatUIConfig$ChatOption));
        for (Object object2 : hsj.ixV) {
            eyp2.fIx.aV(((ejn)object2).DisplayName);
        }
        eyp2.aJK.qR(this.kJ((String)this.hAg.get((Object)sFChatUIConfig$ChatOption)));
        this.c(eyp2);
        this.hAh.put(sFChatUIConfig$ChatOption, eyp2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        object2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.ffv.aK.kDF, string);
        this.c((eqi)object2);
        return eyp2;
    }

    private int kJ(String string) {
        for (int i2 = 0; i2 < hsj.ixV.size(); ++i2) {
            if (!((ejn)hsj.ixV.get((int)i2)).DisplayName.equalsIgnoreCase(string)) continue;
            return i2;
        }
        return 0;
    }

    private int beR() {
        return this.getWidth() - (this.hpL.Rc.X * 2 + 100 + this.hpL.Rd.X);
    }

    private void b(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        lvr lvr2 = (lvr)this.hAh.get((Object)sFChatUIConfig$ChatOption);
        if (lvr2 instanceof hkk) {
            ((hkk)lvr2).p((Boolean)this.hAg.get((Object)sFChatUIConfig$ChatOption));
        } else if (lvr2 instanceof py) {
            ((py)lvr2).lT().aO(((Integer)this.hAg.get((Object)sFChatUIConfig$ChatOption)).intValue());
        } else if (lvr2 instanceof eyp) {
            if (this.hAg.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatUIConfig$ScrollerLocation) {
                ((eyp)lvr2).aJK.qR(((SFChatUIConfig$ScrollerLocation)((Object)this.hAg.get((Object)sFChatUIConfig$ChatOption))).ordinal());
            } else if (this.hAg.get((Object)sFChatUIConfig$ChatOption) instanceof String) {
                ((eyp)lvr2).aJK.qR(this.kJ((String)this.hAg.get((Object)sFChatUIConfig$ChatOption)));
            }
        }
    }

    private void bhW() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.hAg.keySet()) {
            this.b(sFChatUIConfig$ChatOption);
        }
    }

    @Override
    public void wV() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.hAg.keySet()) {
            this.ffv.hj.a(sFChatUIConfig$ChatOption, this.hAg.get((Object)sFChatUIConfig$ChatOption));
        }
        this.bhW();
        this.hAf.refresh();
    }

    @Override
    public void wW() {
        Set set = kvs.cgA();
        set.addAll(this.hAg.keySet());
        this.hAg.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set) {
            this.ffv.hj.f(sFChatUIConfig$ChatOption);
            this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.c(sFChatUIConfig$ChatOption));
        }
        this.bhW();
        this.hAf.refresh();
    }

    @Override
    public void wX() {
        Set set = kvs.cgA();
        set.addAll(this.hAg.keySet());
        this.hAg.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set) {
            this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.e(sFChatUIConfig$ChatOption));
        }
        this.bhW();
        this.hAf.refresh();
    }

    @Override
    public boolean wT() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.hAg.keySet()) {
            if (this.hAg.get((Object)sFChatUIConfig$ChatOption).equals(this.ffv.hj.c(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean wU() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.hAg.keySet()) {
            if (this.hAg.get((Object)sFChatUIConfig$ChatOption).equals(this.ffv.hj.e(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean isValid() {
        return true;
    }

    static /* synthetic */ void a(gqc gqc2, gh gh2) {
        gqc2.f(gh2);
    }

    static /* synthetic */ Map a(gqc gqc2) {
        return gqc2.hAg;
    }

    static /* synthetic */ void a(gqc gqc2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        gqc2.b(sFChatUIConfig$ChatOption);
    }

    static /* synthetic */ Map b(gqc gqc2) {
        return gqc2.hAh;
    }
}

