// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ScrollerLocation;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hll
extends kpb
implements kpg {
    hyl alrl;
    kpf alrm;
    private final kpe alrn;
    private static final int alro = 31;
    private static final int alrp = 8;
    private static final int alrq = 39;
    private static final int alrr = 100;
    private static final int chzs = 28;
    private static final int chzt = 400;
    private static final int chzu = 0;
    private static final int chzv = 1;
    private static final int chzw = 2;
    private static final int chzx = 3;
    private static final int chzy = 10000;
    final Map alrt = ner.rzk();
    final Map alru = ner.rzk();
    private final lez alrv;
    private final lez alrw;
    private final leg alrx;
    private final leg alry;
    private final leg alrz;
    private final lez alsa;
    private final lez alsb;
    private final lez alsc;
    private final ldc alsd;
    private final ldc alse;
    private final ldc alsf;
    private final ldc alsg;
    private final ldc alsh;
    private final ldc alsi;
    private final SFControlButton[] chzz = new SFControlButton[3];
    private final List ciaa = ner.rzj();
    private final Map ciab = ner.rzk();
    private int ciah = 0;
    private final lfp alsj;
    private final lfp alsk;
    private final lfp cexp;
    private final lfp citj;
    private final lez ciyc;
    private final leg ciyd;
    private final leg cldj;

    public hll(hyl hyl2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hyl2.apde, null, sFPoint, new SFSize(n, 400), hyl2.apde.axau);
        int n2;
        int n3;
        this.alrl = hyl2;
        this.alrm = kpf2;
        this.alrn = this.alrl.apde.axat;
        for (n3 = 0; n3 < 3; ++n3) {
            this.ciaa.add(ner.rzj());
        }
        n3 = this.alrn.aznh.Y;
        int n4 = (this.ovt() - this.alrn.aznh.X * 2 - this.alrn.azni.X * 2) / 3;
        this.chzz[0] = this.aaa("Display", this.alrn.aznh.X, n3, n4, 0);
        this.chzz[1] = this.aaa("Behaviour", this.alrn.aznh.X + n4 + this.alrn.azni.X, n3, n4, 1);
        this.chzz[2] = this.aaa("History", this.alrn.aznh.X + 2 * (n4 + this.alrn.azni.X), n3, n4, 2);
        int n5 = n2 = (n3 += 36);
        this.ciah = 0;
        n3 = n2;
        this.alsb = this.aaa(SFChatUIConfig$ChatOption.GlobalTimestamps, n3, "Show timestamps");
        this.alsc = this.aaa(SFChatUIConfig$ChatOption.GlobalSecondsInTimestamps, n3 += 39, "Show seconds in timestamps");
        this.ciyc = this.aaa(SFChatUIConfig$ChatOption.GlobalOverheadChat, n3 += 39, hhp.akxx.ayf("options_chat_overhead_bubbles"));
        this.ciyd = this.aaa(SFChatUIConfig$ChatOption.GlobalOverheadChatSeconds, n3 += 39, hhp.akxx.ayf("options_chat_overhead_bubble_seconds"), 5.0, 60.0, 5.0);
        this.cldj = this.aaa(SFChatUIConfig$ChatOption.GlobalOverheadChatOpacity, n3 += 39, hhp.akxx.ayf("options_chat_overhead_bubble_opacity"), 20.0, 100.0, 5.0);
        this.alsd = this.aab(SFChatUIConfig$ChatOption.GlobalSmallScrollerLocation, n3 += 39, "Location of small onscreen text");
        this.alse = this.aab(SFChatUIConfig$ChatOption.GlobalMediumScrollerLocation, n3 += 39, "Location of medium-sized onscreen text");
        this.alsf = this.aab(SFChatUIConfig$ChatOption.GlobalLargeScrollerLocation, n3 += 39, "Location of large onscreen text");
        this.alsg = this.aac(SFChatUIConfig$ChatOption.GlobalHighlightHighColorName, n3 += 39, "Color of highlighted tabs with high importance");
        this.alsh = this.aac(SFChatUIConfig$ChatOption.GlobalHighlightMediumColorName, n3 += 39, "Color of highlighted tabs with medium importance");
        this.alsi = this.aac(SFChatUIConfig$ChatOption.GlobalHighlightLowColorName, n3 += 39, "Color of highlighted tabs with low importance");
        n5 = Math.max(n5, n3 += 39);
        this.ciah = 1;
        n3 = n2;
        this.alrv = this.aaa(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGameMode, n3, "Enter deactivates chat editor in game mode");
        this.alrw = this.aaa(SFChatUIConfig$ChatOption.GlobalEnterDeactivatesInGUIMode, n3 += 39, "Enter deactivates chat editor in GUI mode");
        this.alsa = this.aaa(SFChatUIConfig$ChatOption.GlobalLogging, n3 += 39, "Log all chat");
        this.alrz = this.aaa(SFChatUIConfig$ChatOption.GlobalMaxRememberedDetachedViews, n3 += 39, "Maximum number of closed tabs to remember", 0.0, 50.0, 1.0);
        n5 = Math.max(n5, n3 += 39);
        this.ciah = 2;
        n3 = n2;
        this.alrx = this.aaa(SFChatUIConfig$ChatOption.GlobalHistoryLength, n3, "Maximum number of lines in history", 200.0, 2000.0, 100.0);
        this.alry = this.aaa(SFChatUIConfig$ChatOption.GlobalHistoryAge, n3 += 39, "Maximum age of lines in history, in hours", 1.0, 48.0, 1.0);
        n5 = Math.max(n5, n3 += 39);
        int n6 = n5 + 8;
        int n7 = (this.ovt() - this.alrn.aznh.X * 2 - this.alrn.azni.X) / 2;
        this.alsj = this.aab("Show all chat windows", this.alrn.aznh.X, n6, n7);
        this.alsk = this.aab("Show all chat tabs", this.alrn.aznh.X + n7 + this.alrn.azni.X, n6, n7);
        this.cexp = this.aab("Message categories...", this.alrn.aznh.X, n6 += 36, n7);
        this.citj = this.aab("Commands & text modifiers...", this.alrn.aznh.X + n7 + this.alrn.azni.X, n6, n7);
        this.ddx(n6 + 28 + this.alrn.aznh.Y);
        this.ekw(0);
        this.maj();
    }

    private void abi(SFComponent sFComponent) {
        this.aal(sFComponent);
        ((List)this.ciaa.get(this.ciah)).add(sFComponent);
        this.ciab.put(sFComponent, sFComponent.ovm());
    }

    private SFControlButton aaa(String string, int n, int n2, int n3, int n4) {
        lfp lfp2 = new lfp((kbr)this.alrl.apde, null, new SFPoint(n, n2), new SFSize(n3, 28), SFControlButton$Mode.Toggle, this.alrl.apde.awyx, string);
        lfp2.pti().aaa(true, new qxj(this, n4));
        this.aal(lfp2);
        return lfp2;
    }

    private lfp aab(String string, int n, int n2, int n3) {
        lfp lfp2 = new lfp((kbr)this.alrl.apde, null, new SFPoint(n, n2), new SFSize(n3, 28), SFControlButton$Mode.Click, this.alrl.apde.awyx, string);
        lfp2.pti().aaa(true, new hlm(this, lfp2));
        this.aal(lfp2);
        return lfp2;
    }

    void ekw(int n) {
        int n2;
        if (n < 0 || n >= 3) {
            return;
        }
        for (n2 = 0; n2 < 3; ++n2) {
            boolean bl = n2 == n;
            for (SFComponent sFComponent : (List)this.ciaa.get(n2)) {
                SFPoint sFPoint = (SFPoint)this.ciab.get(sFComponent);
                if (sFPoint == null) continue;
                sFComponent.ahl(bl ? sFPoint.X : sFPoint.X - 10000, sFPoint.Y);
            }
        }
        for (n2 = 0; n2 < 3; ++n2) {
            if (this.chzz[n2] == null) continue;
            this.chzz[n2].bgn(n2 == n);
        }
        this.alrm.psm();
    }

    void aab(SFControlButton sFControlButton) {
        if (sFControlButton == this.alsj) {
            this.alrl.msy();
        } else if (sFControlButton == this.alsk) {
            this.alrl.msx();
        } else if (sFControlButton == this.cexp) {
            this.alrl.uzi();
        } else if (sFControlButton == this.citj) {
            this.alrl.vmj();
        }
    }

    private lez aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        lez lez2 = new lez((kbr)this.alrl.apde, null, new SFPoint(this.alrn.aznh.X + 100 - this.alrl.apde.awys.bbse.btyc.W, n), new SFSize(this.alrl.apde.awys.bbse.btyc.W + this.alrl.apde.awys.bbsf + this.maa(), 31), this.alrl.apde.awys, string);
        lez2.pti().aaa(true, new hln(this, sFChatUIConfig$ChatOption));
        this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aad(sFChatUIConfig$ChatOption));
        this.abi(lez2);
        this.alru.put(sFChatUIConfig$ChatOption, lez2);
        return lez2;
    }

    private leg aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string, double d, double d2, double d3) {
        this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aad(sFChatUIConfig$ChatOption));
        leg leg2 = new leg(this.alrl.apde, null, new SFPoint(this.alrn.aznh.X, n), new SFSize(100, 31), this.alrl.apde.axbz, d, d2, ((Integer)this.alrt.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d3);
        leg2.pvh().oua().aaa(true, new hlq(this, leg2, sFChatUIConfig$ChatOption));
        this.abi(leg2);
        this.alru.put(sFChatUIConfig$ChatOption, leg2);
        int n2 = this.alrn.aznh.X + 100 + this.alrn.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alrl.apde.awvu, string);
        this.abi(sFComponentText);
        return leg2;
    }

    private ldc aab(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aad(sFChatUIConfig$ChatOption));
        ldc ldc2 = new ldc(this.alrl.apde, null, new SFPoint(this.alrn.aznh.X, n), new SFSize(100, 31), this.alrl.apde.axcm, this.alrl.apde.axci, 100, new hlp(this, sFChatUIConfig$ChatOption));
        for (SFChatUIConfig$ScrollerLocation sFChatUIConfig$ScrollerLocation : SFChatUIConfig$ScrollerLocation.VALUES) {
            ldc2.bbll.bef(sFChatUIConfig$ScrollerLocation.toString());
        }
        ldc2.bbks.dem(((SFChatUIConfig$ScrollerLocation)((Object)this.alrt.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.abi(ldc2);
        this.alru.put(sFChatUIConfig$ChatOption, ldc2);
        int n2 = this.alrn.aznh.X + 100 + this.alrn.azni.X;
        SFComponentText sFComponentText = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alrl.apde.awvu, string);
        this.abi(sFComponentText);
        return ldc2;
    }

    private ldc aac(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        Object object2;
        this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aad(sFChatUIConfig$ChatOption));
        ldc ldc2 = new ldc(this.alrl.apde, null, new SFPoint(this.alrn.aznh.X, n), new SFSize(100, 31), this.alrl.apde.axcm, this.alrl.apde.axci, 100, new hlo(this, sFChatUIConfig$ChatOption));
        for (Object object2 : SFGamelogicInfo.btdi) {
            ldc2.bbll.bef(((hyi)object2).apcl);
        }
        ldc2.bbks.dem(this.ayw((String)this.alrt.get((Object)sFChatUIConfig$ChatOption)));
        this.abi(ldc2);
        this.alru.put(sFChatUIConfig$ChatOption, ldc2);
        int n2 = this.alrn.aznh.X + 100 + this.alrn.azni.X;
        object2 = new SFComponentText(this.axfv, null, new SFPoint(n2, n), new SFSize(this.maa(), 31), this.alrl.apde.awvu, string);
        this.abi((SFComponent)object2);
        return ldc2;
    }

    private int ayw(String string) {
        for (int i = 0; i < SFGamelogicInfo.btdi.size(); ++i) {
            if (!((hyi)SFGamelogicInfo.btdi.get((int)i)).apcl.equalsIgnoreCase(string)) continue;
            return i;
        }
        return 0;
    }

    private int maa() {
        return this.ovt() - (this.alrn.aznh.X * 2 + 100 + this.alrn.azni.X);
    }

    void aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        koc koc2 = (koc)this.alru.get((Object)sFChatUIConfig$ChatOption);
        if (koc2 instanceof lez) {
            ((lez)koc2).bgn((Boolean)this.alrt.get((Object)sFChatUIConfig$ChatOption));
        } else if (koc2 instanceof leg) {
            ((leg)koc2).pvh().ahg(((Integer)this.alrt.get((Object)sFChatUIConfig$ChatOption)).intValue());
        } else if (koc2 instanceof ldc) {
            if (this.alrt.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatUIConfig$ScrollerLocation) {
                ((ldc)koc2).bbks.dem(((SFChatUIConfig$ScrollerLocation)((Object)this.alrt.get((Object)sFChatUIConfig$ChatOption))).ordinal());
            } else if (this.alrt.get((Object)sFChatUIConfig$ChatOption) instanceof String) {
                ((ldc)koc2).bbks.dem(this.ayw((String)this.alrt.get((Object)sFChatUIConfig$ChatOption)));
            }
        }
    }

    private void maj() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.alrt.keySet()) {
            this.aaa(sFChatUIConfig$ChatOption);
        }
    }

    @Override
    public void mak() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.alrt.keySet()) {
            this.alrl.apdf.aaa(sFChatUIConfig$ChatOption, this.alrt.get((Object)sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alrl.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mal() {
        Set set2 = ner.rzl();
        set2.addAll(this.alrt.keySet());
        this.alrt.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.alrl.apdf.aae(sFChatUIConfig$ChatOption);
            this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aab(sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alrl.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mam() {
        Set set2 = ner.rzl();
        set2.addAll(this.alrt.keySet());
        this.alrt.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.alrt.put(sFChatUIConfig$ChatOption, this.alrl.apdf.aad(sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.alrt.keySet()) {
            if (this.alrt.get((Object)sFChatUIConfig$ChatOption).equals(this.alrl.apdf.aab(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean mao() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.alrt.keySet()) {
            if (this.alrt.get((Object)sFChatUIConfig$ChatOption).equals(this.alrl.apdf.aad(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean isValid() {
        return true;
    }
}

