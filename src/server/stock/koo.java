// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class koo
extends hfa
implements aiw {
    public final ecy del;
    public final em ffv;
    gru hAf;
    private final tu hpL;
    private static final int dEy = 22;
    private static final int hpI = 8;
    private static final int hpJ = 30;
    private static final int hpK = 100;
    private final Map hAg = kvs.cgz();
    private final Map hAh = kvs.cgz();
    private final hkk kFt;
    private final hkk kFu;
    private final eyp jip;
    private final py kFv;
    private final py kFw;
    private final hkk kFx;

    public koo(ecy ecy2, gru gru2, SFPoint sFPoint, int n2) {
        super((hnf)ecy2.ffv.aK, (String)null, sFPoint, new SFSize(n2, 1000), ecy2.ffv.aK.kEz);
        this.ffv = ecy2.ffv;
        this.del = ecy2;
        this.hAf = gru2;
        this.hpL = this.ffv.aK.end;
        int n3 = this.hpL.Rc.Y;
        this.c(new dck(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n3), new SFSize(this.getWidth() - this.hpL.Rc.X * 2, 22), this.ffv.aK.kDL, "Chat Tab '" + this.del.getDisplayName() + "'"));
        this.kFt = this.a(SFChatUIConfig$ChatOption.ViewAutoAttachOnChange, n3 += 30, "Reopen tab when content is added");
        this.kFu = this.a(SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise, n3 += 30, "Reopen tab when importance level increases");
        this.jip = this.d(SFChatUIConfig$ChatOption.ViewMaxHighlightLevel, n3 += 30, "Max importance level for this tab");
        this.kFv = this.a(SFChatUIConfig$ChatOption.ViewMaxHistoryLength, n3 += 30, "Max lines in history", 20.0, 200.0, 10.0);
        this.kFw = this.a(SFChatUIConfig$ChatOption.ViewMaxHistoryAge, n3 += 30, "Max age of lines in history, in hours", 1.0, 48.0, 1.0);
        this.kFx = this.a(SFChatUIConfig$ChatOption.ViewRedisplayHistory, n3 += 30, "Show history when tab is displayed");
        n3 += 30;
        this.bhW();
    }

    private hkk a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string) {
        hkk hkk2 = new hkk((hnf)this.ffv.aK, (String)null, new SFPoint(this.hpL.Rc.X + 100 - this.ffv.aK.gkd.ftk.ang.W, n2), new SFSize(this.ffv.aK.gkd.ftk.ang.W + this.ffv.aK.gkd.inz + this.beR(), 22), this.ffv.aK.gkd, string);
        hkk2.eB().a(true, new laq(this, sFChatUIConfig$ChatOption));
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.g(this.del.ffw, sFChatUIConfig$ChatOption));
        this.c(hkk2);
        this.hAh.put(sFChatUIConfig$ChatOption, hkk2);
        return hkk2;
    }

    private py a(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string, double d2, double d3, double d4) {
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.g(this.del.ffw, sFChatUIConfig$ChatOption));
        py py2 = new py(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.ffv.aK.kEI, d2, d3, ((Integer)this.hAg.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d4);
        py2.lT().bpc().a(true, new epc(this, py2, sFChatUIConfig$ChatOption));
        this.c(py2);
        this.hAh.put(sFChatUIConfig$ChatOption, py2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.ffv.aK.kDF, string);
        this.c(dck2);
        return py2;
    }

    private eyp d(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n2, String string) {
        this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.g(this.del.ffw, sFChatUIConfig$ChatOption));
        eyp eyp2 = new eyp(this.ffv.aK, null, new SFPoint(this.hpL.Rc.X, n2), new SFSize(100, 22), this.ffv.aK.kER, this.ffv.aK.kEO, 100, new fpo(this, sFChatUIConfig$ChatOption));
        for (SFChatHighlightLevel sFChatHighlightLevel : SFChatHighlightLevel.VALUES) {
            eyp2.fIx.aV(sFChatHighlightLevel.toString());
        }
        eyp2.aJK.qR(((SFChatHighlightLevel)((Object)this.hAg.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.c(eyp2);
        this.hAh.put(sFChatUIConfig$ChatOption, eyp2);
        int n3 = this.hpL.Rc.X + 100 + this.hpL.Rd.X;
        dck dck2 = new dck(this.fvt, null, new SFPoint(n3, n2), new SFSize(this.beR(), 22), this.ffv.aK.kDF, string);
        this.c(dck2);
        return eyp2;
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
        } else if (lvr2 instanceof eyp && this.hAg.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatHighlightLevel) {
            ((eyp)lvr2).aJK.qR(((SFChatHighlightLevel)((Object)this.hAg.get((Object)sFChatUIConfig$ChatOption))).ordinal());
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
            this.ffv.hj.b(this.del.ffw, sFChatUIConfig$ChatOption, this.hAg.get((Object)sFChatUIConfig$ChatOption));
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
            this.ffv.hj.h(this.del.ffw, sFChatUIConfig$ChatOption);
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
            this.hAg.put(sFChatUIConfig$ChatOption, this.ffv.hj.g(this.del.ffw, sFChatUIConfig$ChatOption));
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
            if (this.hAg.get((Object)sFChatUIConfig$ChatOption).equals(this.ffv.hj.g(this.del.ffw, sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean isValid() {
        return true;
    }

    static /* synthetic */ Map a(koo koo2) {
        return koo2.hAg;
    }

    static /* synthetic */ void a(koo koo2, SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        koo2.b(sFChatUIConfig$ChatOption);
    }

    static /* synthetic */ Map b(koo koo2) {
        return koo2.hAh;
    }
}

