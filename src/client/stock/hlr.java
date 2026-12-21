// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hlr
extends kpb
implements kpg {
    public final hzc alsw;
    public final hyl alsx;
    kpf alrm;
    private final kpe alsy;
    private static final int alsz = 22;
    private static final int alta = 8;
    private static final int altb = 30;
    private static final int altc = 100;
    final Map altd = ner.rzk();
    final Map alte = ner.rzk();
    private final lez altf;
    private final lez altg;
    private final ldc alth;
    private final leg alti;
    private final leg altj;
    private final lez altk;

    public hlr(hzc hzc2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hzc2.apeq.apde, null, sFPoint, new SFSize(n, hlr.uxl()), hzc2.apeq.apde.axau);
        this.alsx = hzc2.apeq;
        this.alsw = hzc2;
        this.alrm = kpf2;
        this.alsy = this.alsx.apde.axat;
        int n2 = this.alsy.aznh.Y;
        this.aal(new SFComponentText(this.alsx.apde, null, new SFPoint(this.alsy.aznh.X, n2), new SFSize(this.ovt() - this.alsy.aznh.X * 2, 22), this.alsx.apde.awwe, "Chat Tab '" + this.alsw.getDisplayName() + "'"));
        this.altf = this.aaa(SFChatUIConfig$ChatOption.ViewAutoAttachOnChange, n2 += 30, "Reopen tab when content is added");
        this.altg = this.aaa(SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise, n2 += 30, "Reopen tab when importance level increases");
        this.alth = this.aad(SFChatUIConfig$ChatOption.ViewMaxHighlightLevel, n2 += 30, "Max importance level for this tab");
        this.alti = this.aaa(SFChatUIConfig$ChatOption.ViewMaxHistoryLength, n2 += 30, "Max lines in history", 20.0, 200.0, 10.0);
        this.altj = this.aaa(SFChatUIConfig$ChatOption.ViewMaxHistoryAge, n2 += 30, "Max age of lines in history, in hours", 1.0, 48.0, 1.0);
        this.altk = this.aaa(SFChatUIConfig$ChatOption.ViewRedisplayHistory, n2 += 30, "Show history when tab is displayed");
        n2 += 30;
        this.maj();
    }

    private static int uxl() {
        return 310;
    }

    private lez aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        lez lez2 = new lez((kbr)this.alsx.apde, null, new SFPoint(this.alsy.aznh.X + 100 - this.alsx.apde.awys.bbse.btyc.W, n), new SFSize(this.alsx.apde.awys.bbse.btyc.W + this.alsx.apde.awys.bbsf + this.maa(), 22), this.alsx.apde.awys, string);
        lez2.pti().aaa(true, new hls(this, sFChatUIConfig$ChatOption));
        this.altd.put(sFChatUIConfig$ChatOption, this.alsx.apdf.aae(this.alsw.aper, sFChatUIConfig$ChatOption));
        this.aal(lez2);
        this.alte.put(sFChatUIConfig$ChatOption, lez2);
        return lez2;
    }

    private leg aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string, double d, double d2, double d3) {
        this.altd.put(sFChatUIConfig$ChatOption, this.alsx.apdf.aae(this.alsw.aper, sFChatUIConfig$ChatOption));
        leg leg2 = new leg(this.alsx.apde, null, new SFPoint(this.alsy.aznh.X, n), new SFSize(100, 22), this.alsx.apde.axbz, d, d2, ((Integer)this.altd.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d3);
        leg2.pvh().oua().aaa(true, new hlu(this, leg2, sFChatUIConfig$ChatOption));
        this.aal(leg2);
        this.alte.put(sFChatUIConfig$ChatOption, leg2);
        int n2 = this.alsy.aznh.X + 100 + this.alsy.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 22), this.alsx.apde.awvu, string);
        this.aal(sFComponentText);
        return leg2;
    }

    private ldc aad(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        this.altd.put(sFChatUIConfig$ChatOption, this.alsx.apdf.aae(this.alsw.aper, sFChatUIConfig$ChatOption));
        ldc ldc2 = new ldc(this.alsx.apde, null, new SFPoint(this.alsy.aznh.X, n), new SFSize(100, 22), this.alsx.apde.axcm, this.alsx.apde.axci, 100, new hlt(this, sFChatUIConfig$ChatOption));
        for (SFChatHighlightLevel sFChatHighlightLevel : SFChatHighlightLevel.VALUES) {
            ldc2.bbll.bef(sFChatHighlightLevel.toString());
        }
        ldc2.bbks.dem(((SFChatHighlightLevel)((Object)this.altd.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.aal(ldc2);
        this.alte.put(sFChatUIConfig$ChatOption, ldc2);
        int n2 = this.alsy.aznh.X + 100 + this.alsy.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 22), this.alsx.apde.awvu, string);
        this.aal(sFComponentText);
        return ldc2;
    }

    private int maa() {
        return this.ovt() - (this.alsy.aznh.X * 2 + 100 + this.alsy.azni.X);
    }

    void aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        koc koc2 = (koc)this.alte.get((Object)sFChatUIConfig$ChatOption);
        if (koc2 instanceof lez) {
            ((lez)koc2).bgn((Boolean)this.altd.get((Object)sFChatUIConfig$ChatOption));
        } else if (koc2 instanceof leg) {
            ((leg)koc2).pvh().ahg(((Integer)this.altd.get((Object)sFChatUIConfig$ChatOption)).intValue());
        } else if (koc2 instanceof ldc && this.altd.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatHighlightLevel) {
            ((ldc)koc2).bbks.dem(((SFChatHighlightLevel)((Object)this.altd.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        }
    }

    private void maj() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altd.keySet()) {
            this.aaa(sFChatUIConfig$ChatOption);
        }
    }

    @Override
    public void mak() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altd.keySet()) {
            this.alsx.apdf.aab(this.alsw.aper, sFChatUIConfig$ChatOption, this.altd.get((Object)sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alsx.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mal() {
        Set set2 = ner.rzl();
        set2.addAll(this.altd.keySet());
        this.altd.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.alsx.apdf.aaf(this.alsw.aper, sFChatUIConfig$ChatOption);
            this.altd.put(sFChatUIConfig$ChatOption, this.alsx.apdf.aab(sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alsx.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mam() {
        Set set2 = ner.rzl();
        set2.addAll(this.altd.keySet());
        this.altd.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.altd.put(sFChatUIConfig$ChatOption, this.alsx.apdf.aae(this.alsw.aper, sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altd.keySet()) {
            if (this.altd.get((Object)sFChatUIConfig$ChatOption).equals(this.alsx.apdf.aab(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean mao() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altd.keySet()) {
            if (this.altd.get((Object)sFChatUIConfig$ChatOption).equals(this.alsx.apdf.aae(this.alsw.aper, sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean isValid() {
        return true;
    }
}

