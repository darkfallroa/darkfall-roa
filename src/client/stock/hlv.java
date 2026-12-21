// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hlv
extends kpb
implements kpg {
    public final hze alts;
    public final hyl altt;
    kpf alrm;
    private final kpe altu;
    private static final int altv = 22;
    private static final int altw = 8;
    private static final int altx = 30;
    private static final int alty = 100;
    private static final int ceyb = 220;
    final Map altz = ner.rzk();
    final Map alua = ner.rzk();
    private final let ceyc;
    private final lez alub;
    private final ldc aluc;
    private final lez alud;
    private final lfp citk;

    public hlv(hze hze2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hze2.apfn.apde, null, sFPoint, new SFSize(n, 1000), hze2.apfn.apde.axau);
        this.altt = hze2.apfn;
        this.alts = hze2;
        this.alrm = kpf2;
        this.altu = this.altt.apde.axat;
        int n2 = this.altu.aznh.Y;
        this.aal(new SFComponentText(this.altt.apde, null, new SFPoint(this.altu.aznh.X, n2), new SFSize(this.ovt() - this.altu.aznh.X * 2, 22), this.altt.apde.awwe, "Chat Window '" + this.alts.getTitle() + "'"));
        this.aal(new SFComponentText(this.axfv, null, new SFPoint(this.altu.aznh.X + 220 + this.altu.azni.X, n2 += 30), new SFSize(this.maa() - 220 - this.altu.azni.X, 22), this.altt.apde.awvu, "Window name"));
        this.ceyc = new let(this.altt.apde, null, new SFPoint(this.altu.aznh.X, n2), new SFSize(220, 22), this.altt.apde.axag, 40);
        this.ceyc.pvj().bao(this.alts.getTitle());
        this.ceyc.pvj().mvk().aaa(true, new qhx(this));
        this.aal(this.ceyc);
        this.alub = this.aaa(SFChatUIConfig$ChatOption.WindowAutoShowOnAttach, n2 += 30, "Show window when a new tab is added");
        this.aluc = this.aad(SFChatUIConfig$ChatOption.WindowMaxHighlightLevel, n2 += 30, "Max importance level for tabs in this window");
        this.alud = this.aaa(SFChatUIConfig$ChatOption.WindowAffectedByMainMenu, n2 += 30, "Window is toggled by main menu Chat button");
        this.citk = new lfp((kbr)this.altt.apde, null, new SFPoint(this.altu.aznh.X, n2 += 30), new SFSize(300, 28), SFControlButton$Mode.Click, this.altt.apde.awyx, "List commands & text modifiers");
        this.citk.pti().aaa(true, new qui(this));
        this.aal(this.citk);
        n2 += 30;
        this.maj();
    }

    private lez aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        lez lez2 = new lez((kbr)this.altt.apde, null, new SFPoint(this.altu.aznh.X + 100 - this.altt.apde.awys.bbse.btyc.W, n), new SFSize(this.altt.apde.awys.bbse.btyc.W + this.altt.apde.awys.bbsf + this.maa(), 22), this.altt.apde.awys, string);
        lez2.pti().aaa(true, new hlw(this, sFChatUIConfig$ChatOption));
        this.altz.put(sFChatUIConfig$ChatOption, this.altt.apdf.aab(this.alts.apfm, sFChatUIConfig$ChatOption));
        this.aal(lez2);
        this.alua.put(sFChatUIConfig$ChatOption, lez2);
        return lez2;
    }

    private leg aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string, double d, double d2, double d3) {
        this.altz.put(sFChatUIConfig$ChatOption, this.altt.apdf.aab(this.alts.apfm, sFChatUIConfig$ChatOption));
        leg leg2 = new leg(this.altt.apde, null, new SFPoint(this.altu.aznh.X, n), new SFSize(100, 22), this.altt.apde.axbz, d, d2, ((Integer)this.altz.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d3);
        leg2.pvh().oua().aaa(true, new hly(this, leg2, sFChatUIConfig$ChatOption));
        this.aal(leg2);
        this.alua.put(sFChatUIConfig$ChatOption, leg2);
        int n2 = this.altu.aznh.X + 100 + this.altu.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 22), this.altt.apde.awvu, string);
        this.aal(sFComponentText);
        return leg2;
    }

    private ldc aad(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        this.altz.put(sFChatUIConfig$ChatOption, this.altt.apdf.aab(this.alts.apfm, sFChatUIConfig$ChatOption));
        ldc ldc2 = new ldc(this.altt.apde, null, new SFPoint(this.altu.aznh.X, n), new SFSize(100, 22), this.altt.apde.axcm, this.altt.apde.axci, 100, new hlx(this, sFChatUIConfig$ChatOption));
        for (SFChatHighlightLevel sFChatHighlightLevel : SFChatHighlightLevel.VALUES) {
            ldc2.bbll.bef(sFChatHighlightLevel.toString());
        }
        ldc2.bbks.dem(((SFChatHighlightLevel)((Object)this.altz.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.aal(ldc2);
        this.alua.put(sFChatUIConfig$ChatOption, ldc2);
        int n2 = this.altu.aznh.X + 100 + this.altu.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 22), this.altt.apde.awvu, string);
        this.aal(sFComponentText);
        return ldc2;
    }

    private int maa() {
        return this.ovt() - (this.altu.aznh.X * 2 + 100 + this.altu.azni.X);
    }

    void aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        koc koc2 = (koc)this.alua.get((Object)sFChatUIConfig$ChatOption);
        if (koc2 instanceof lez) {
            ((lez)koc2).bgn((Boolean)this.altz.get((Object)sFChatUIConfig$ChatOption));
        } else if (koc2 instanceof leg) {
            ((leg)koc2).pvh().ahg(((Integer)this.altz.get((Object)sFChatUIConfig$ChatOption)).intValue());
        } else if (koc2 instanceof ldc && this.altz.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatHighlightLevel) {
            ((ldc)koc2).bbks.dem(((SFChatHighlightLevel)((Object)this.altz.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        }
    }

    private void maj() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altz.keySet()) {
            this.aaa(sFChatUIConfig$ChatOption);
        }
    }

    @Override
    public void mak() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altz.keySet()) {
            this.altt.apdf.aaa(this.alts.apfm, sFChatUIConfig$ChatOption, this.altz.get((Object)sFChatUIConfig$ChatOption));
        }
        this.maj();
        String string = this.ceyc.pvj().mvl().trim();
        if (!string.isEmpty()) {
            this.alts.bal(string);
        }
        this.altt.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mal() {
        Set set2 = ner.rzl();
        set2.addAll(this.altz.keySet());
        this.altz.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.altt.apdf.aac(this.alts.apfm, sFChatUIConfig$ChatOption);
            this.altz.put(sFChatUIConfig$ChatOption, this.altt.apdf.aab(sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.altt.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mam() {
        Set set2 = ner.rzl();
        set2.addAll(this.altz.keySet());
        this.altz.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.altz.put(sFChatUIConfig$ChatOption, this.altt.apdf.aab(this.alts.apfm, sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.ceyc.pvj().bao(this.alts.getTitle());
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altz.keySet()) {
            if (this.altz.get((Object)sFChatUIConfig$ChatOption).equals(this.altt.apdf.aab(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean mao() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.altz.keySet()) {
            if (this.altz.get((Object)sFChatUIConfig$ChatOption).equals(this.altt.apdf.aab(this.alts.apfm, sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return this.ceyc.pvj().mvl().trim().equals(this.alts.getTitle());
    }

    @Override
    public boolean isValid() {
        return !this.ceyc.pvj().mvl().trim().isEmpty();
    }
}

