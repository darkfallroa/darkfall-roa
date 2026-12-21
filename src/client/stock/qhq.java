// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qhq
extends kpb
implements kpg {
    public final hzc cgdv;
    public final hyl cgff;
    kpf alrm;
    private final kpe cgfv;
    private static final int cgfy = 22;
    private static final int cggd = 8;
    private static final int cgge = 30;
    private static final int cggi = 100;
    private static final int cggl = 190;
    private static final int cggm = 28;
    private static final int cggn = 90;
    private static final int cggs = 0;
    private static final int cggt = 1;
    private static final int cggu = 2;
    private static final int cggv = 10000;
    private static final int chqe = 3;
    private final SFControlButton[] clem = new SFControlButton[2];
    private final List clen = ner.rzj();
    private final Map cleo = ner.rzk();
    private int ciah = 0;
    private final let clep;
    private final lez cleq;
    private final Map cles = ner.rzk();
    final Map clet = ner.rzk();
    final Map cleu = ner.rzk();
    private static final String crcm = "New Tab";

    public qhq(hzc hzc2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hzc2.apeq.apde, null, sFPoint, new SFSize(n, qhq.uxl()), hzc2.apeq.apde.axau);
        int n2;
        this.cgff = hzc2.apeq;
        this.cgdv = hzc2;
        this.alrm = kpf2;
        this.cgfv = this.cgff.apde.axat;
        for (n2 = 0; n2 < 2; ++n2) {
            this.clen.add(ner.rzj());
        }
        n2 = this.cgfv.aznh.Y;
        this.aal(new SFComponentText(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n2), new SFSize(90, 22), this.cgff.apde.awvu, "Tab name"));
        this.clep = new let(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X + 90, n2), new SFSize(this.ovt() - this.cgfv.aznh.X * 2 - 90, 22), this.cgff.apde.axag, 40);
        this.clep.pvj().bao(this.cgdv.getDisplayName());
        this.clep.pvj().mvk().aaa(true, new qhr(this));
        this.aal(this.clep);
        int n3 = (this.ovt() - this.cgfv.aznh.X * 2 - this.cgfv.azni.X) / 2;
        this.clem[0] = this.aaa("Categories", this.cgfv.aznh.X, n2 += 30, n3, 0);
        this.clem[1] = this.aaa("Options", this.cgfv.aznh.X + n3 + this.cgfv.azni.X, n2, n3, 1);
        int n4 = n2 += 36;
        this.ciah = 0;
        this.cleq = this.esl(n4);
        this.ciah = 1;
        this.esm(n4);
        this.maj();
        this.ekw(0);
    }

    private lez esl(int n) {
        int n2 = n;
        lez lez2 = new lez((kbr)this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n2), new SFSize(this.ovt() - this.cgfv.aznh.X * 2, 22), this.cgff.apde.awys, "Show category prefix on messages");
        lez2.bgn(this.cgff.apdf.ccy(this.cgdv.aper));
        lez lez3 = lez2;
        lez2.pti().aaa(true, new qnr(this, lez3));
        this.abi(lez2);
        this.abi(new SFComponentText(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n2 += 38), new SFSize(this.ovt() - this.cgfv.aznh.X * 2, 22), this.cgff.apde.awvu, "Tab only cycles the chat channels ticked below."));
        int n3 = (this.ovt() - this.cgfv.aznh.X * 2 - this.cgfv.azni.X * 2) / 3;
        this.aaa("All Chat", this.cgfv.aznh.X, n2 += 38, n3, qjt.vke());
        this.aaa("All System", this.cgfv.aznh.X + n3 + this.cgfv.azni.X, n2, n3, qjt.vvr());
        this.aaa("Nothing", this.cgfv.aznh.X + 2 * (n3 + this.cgfv.azni.X), n2, n3, new HashSet());
        this.abi(new SFComponentText(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n2 += 38), new SFSize(190 - this.cgfv.azni.X, 22), this.cgff.apde.awwe, "Social (player chat channels)"));
        this.abi(new SFComponentText(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X + 190, n2), new SFSize(190 - this.cgfv.azni.X, 22), this.cgff.apde.awwe, "System (game notifications)"));
        Set set2 = this.uxm();
        this.aaa(qjt.vke(), this.cgfv.aznh.X, n2 += 30, set2);
        this.aaa(qjt.vvr(), this.cgfv.aznh.X + 190, n2, set2);
        return lez2;
    }

    private void esm(int n) {
        int n2 = n;
        this.aaa(SFChatUIConfig$ChatOption.ViewAutoAttachOnChange, n2, "Reopen tab when content is added");
        this.aaa(SFChatUIConfig$ChatOption.ViewAutoAttachOnHighlightRaise, n2 += 30, "Reopen tab when importance level increases");
        this.aad(SFChatUIConfig$ChatOption.ViewMaxHighlightLevel, n2 += 30, "Max importance level for this tab");
        this.aaa(SFChatUIConfig$ChatOption.ViewMaxHistoryLength, n2 += 30, "Max lines in history", 20.0, 200.0, 10.0);
        this.aaa(SFChatUIConfig$ChatOption.ViewMaxHistoryAge, n2 += 30, "Max age of lines in history, in hours", 1.0, 48.0, 1.0);
        this.aaa(SFChatUIConfig$ChatOption.ViewRedisplayHistory, n2 += 30, "Show history when tab is displayed");
    }

    private void abi(SFComponent sFComponent) {
        this.aal(sFComponent);
        ((List)this.clen.get(this.ciah)).add(sFComponent);
        this.cleo.put(sFComponent, sFComponent.ovm());
    }

    private SFControlButton aaa(String string, int n, int n2, int n3, int n4) {
        lfp lfp2 = new lfp((kbr)this.cgff.apde, null, new SFPoint(n, n2), new SFSize(n3, 28), SFControlButton$Mode.Toggle, this.cgff.apde.awyx, string);
        lfp2.pti().aaa(true, new rca(this, n4));
        this.aal(lfp2);
        return lfp2;
    }

    void ekw(int n) {
        int n2;
        if (n < 0 || n >= 2) {
            return;
        }
        for (n2 = 0; n2 < 2; ++n2) {
            boolean bl = n2 == n;
            for (SFComponent sFComponent : (List)this.clen.get(n2)) {
                SFPoint sFPoint = (SFPoint)this.cleo.get(sFComponent);
                if (sFPoint == null) continue;
                sFComponent.ahl(bl ? sFPoint.X : sFPoint.X - 10000, sFPoint.Y);
            }
        }
        for (n2 = 0; n2 < 2; ++n2) {
            if (this.clem[n2] == null) continue;
            this.clem[n2].bgn(n2 == n);
        }
        this.alrm.psm();
    }

    public void wes() {
        this.ekw(1);
    }

    public void wet() {
        this.ekw(0);
    }

    private void aaa(String string, int n, int n2, int n3, Set set2) {
        lfp lfp2 = new lfp((kbr)this.cgff.apde, null, new SFPoint(n, n2), new SFSize(n3, 22), SFControlButton$Mode.Click, this.cgff.apde.axaw.azmv.azmf, string);
        lfp2.pti().aaa(true, new rcb(this, set2));
        this.abi(lfp2);
    }

    void aba(Set set2) {
        for (Map.Entry entry : this.cles.entrySet()) {
            ((lez)entry.getValue()).bgn(set2.contains(entry.getKey()));
        }
        this.alrm.psm();
    }

    private void aaa(Set set2, int n, int n2, Set set3) {
        int n3 = 0;
        for (String string : set2) {
            int n4 = n2 + n3 * 30;
            lez lez2 = new lez((kbr)this.cgff.apde, null, new SFPoint(n, n4), new SFSize(190 - this.cgfv.azni.X, 22), this.cgff.apde.awys, qjt.ccr(string));
            lez2.bgn(set3.contains(string));
            lez2.pti().aaa(true, new rcd(this, lez2));
            this.abi(lez2);
            this.cles.put(string, lez2);
            ++n3;
        }
    }

    private Set uxm() {
        if (this.cgdv.uzo() == null) {
            return new HashSet();
        }
        Set set2 = this.cgdv.uzo().uzf();
        if (set2.isEmpty()) {
            return qjt.vge();
        }
        return set2;
    }

    private Set uxn() {
        Set set2 = ner.rzl();
        for (Map.Entry entry : this.cles.entrySet()) {
            if (!((lez)entry.getValue()).ptk()) continue;
            set2.add((String)entry.getKey());
        }
        return set2;
    }

    private lez aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        lez lez2 = new lez((kbr)this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X + 100 - this.cgff.apde.awys.bbse.btyc.W, n), new SFSize(this.cgff.apde.awys.bbse.btyc.W + this.cgff.apde.awys.bbsf + this.maa(), 22), this.cgff.apde.awys, string);
        lez2.pti().aaa(true, new rce(this, sFChatUIConfig$ChatOption));
        this.clet.put(sFChatUIConfig$ChatOption, this.cgff.apdf.aae(this.cgdv.aper, sFChatUIConfig$ChatOption));
        this.abi(lez2);
        this.cleu.put(sFChatUIConfig$ChatOption, lez2);
        return lez2;
    }

    private leg aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string, double d, double d2, double d3) {
        this.clet.put(sFChatUIConfig$ChatOption, this.cgff.apdf.aae(this.cgdv.aper, sFChatUIConfig$ChatOption));
        leg leg2 = new leg(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n), new SFSize(100, 22), this.cgff.apde.axbz, d, d2, ((Integer)this.clet.get((Object)sFChatUIConfig$ChatOption)).intValue(), 0, d3);
        leg2.pvh().oua().aaa(true, new rcg(this, leg2, sFChatUIConfig$ChatOption));
        this.abi(leg2);
        this.cleu.put(sFChatUIConfig$ChatOption, leg2);
        this.abi(new SFComponentText(this.axfv, null, new SFPoint(this.cgfv.aznh.X + 100 + this.cgfv.azni.X, n), new SFSize(this.maa(), 22), this.cgff.apde.awvu, string));
        return leg2;
    }

    private ldc aad(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption, int n, String string) {
        this.clet.put(sFChatUIConfig$ChatOption, this.cgff.apdf.aae(this.cgdv.aper, sFChatUIConfig$ChatOption));
        ldc ldc2 = new ldc(this.cgff.apde, null, new SFPoint(this.cgfv.aznh.X, n), new SFSize(100, 22), this.cgff.apde.axcm, this.cgff.apde.axci, 100, new rcf(this, sFChatUIConfig$ChatOption));
        for (SFChatHighlightLevel sFChatHighlightLevel : SFChatHighlightLevel.VALUES) {
            ldc2.bbll.bef(sFChatHighlightLevel.toString());
        }
        ldc2.bbks.dem(((SFChatHighlightLevel)((Object)this.clet.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        this.abi(ldc2);
        this.cleu.put(sFChatUIConfig$ChatOption, ldc2);
        this.abi(new SFComponentText(this.axfv, null, new SFPoint(this.cgfv.aznh.X + 100 + this.cgfv.azni.X, n), new SFSize(this.maa(), 22), this.cgff.apde.awvu, string));
        return ldc2;
    }

    private int maa() {
        return this.ovt() - (this.cgfv.aznh.X * 2 + 100 + this.cgfv.azni.X);
    }

    void aaa(SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption) {
        koc koc2 = (koc)this.cleu.get((Object)sFChatUIConfig$ChatOption);
        if (koc2 instanceof lez) {
            ((lez)koc2).bgn((Boolean)this.clet.get((Object)sFChatUIConfig$ChatOption));
        } else if (koc2 instanceof leg) {
            ((leg)koc2).pvh().ahg(((Integer)this.clet.get((Object)sFChatUIConfig$ChatOption)).intValue());
        } else if (koc2 instanceof ldc && this.clet.get((Object)sFChatUIConfig$ChatOption) instanceof SFChatHighlightLevel) {
            ((ldc)koc2).bbks.dem(((SFChatHighlightLevel)((Object)this.clet.get((Object)sFChatUIConfig$ChatOption))).ordinal());
        }
    }

    private void maj() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.clet.keySet()) {
            this.aaa(sFChatUIConfig$ChatOption);
        }
    }

    private String weu() {
        String string = this.clep.pvj().mvl().trim();
        return string.isEmpty() ? null : string;
    }

    @Override
    public void mak() {
        boolean bl;
        String string = this.weu();
        boolean bl2 = bl = string != null && !string.equals(this.cgdv.getDisplayName());
        if (bl) {
            this.cgdv.setDisplayName(string);
        }
        for (Object object : this.clet.keySet()) {
            this.cgff.apdf.aab(this.cgdv.aper, (SFChatUIConfig$ChatOption)((Object)object), this.clet.get(object));
        }
        this.cgff.apdf.aab(this.cgdv.aper, SFChatUIConfig$ChatOption.ViewShowCategoryPrefix, this.cleq.ptk() ? Boolean.TRUE : Boolean.FALSE);
        Set set2 = this.uxn();
        if (set2.isEmpty()) {
            this.cgdv.aab((qju)null);
        } else {
            String string2;
            Object object;
            object = new qju().ack(set2.toArray(new String[set2.size()]));
            qju qju2 = this.cgdv.uzo();
            String string3 = string2 = qju2 == null ? null : qju2.uze();
            if (string2 == null) {
                string2 = qjt.ccv(this.cgdv.mtg());
            }
            if (string2 != null && set2.contains(string2)) {
                ((qju)object).ccx(string2);
            } else {
                qhq.aaa((qju)object, set2);
            }
            this.cgdv.aab((qju)object);
            if (!bl) {
                this.abs(set2);
            }
        }
        this.maj();
        this.cgff.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mal() {
        Set set2 = ner.rzl();
        set2.addAll(this.clet.keySet());
        this.clet.clear();
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : set2) {
            this.cgff.apdf.aaf(this.cgdv.aper, sFChatUIConfig$ChatOption);
            this.clet.put(sFChatUIConfig$ChatOption, this.cgff.apdf.aab(sFChatUIConfig$ChatOption));
        }
        this.maj();
        this.cgff.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mam() {
        this.clep.pvj().bao(this.cgdv.getDisplayName());
        Set set2 = ner.rzl();
        set2.addAll(this.clet.keySet());
        this.clet.clear();
        for (Object object : set2) {
            this.clet.put(object, this.cgff.apdf.aae(this.cgdv.aper, (SFChatUIConfig$ChatOption)((Object)object)));
        }
        this.maj();
        this.cleq.bgn(this.cgff.apdf.ccy(this.cgdv.aper));
        Set set3 = this.uxm();
        for (Map.Entry entry : this.cles.entrySet()) {
            ((lez)entry.getValue()).bgn(set3.contains(entry.getKey()));
        }
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.clet.keySet()) {
            if (this.clet.get((Object)sFChatUIConfig$ChatOption).equals(this.cgff.apdf.aab(sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        return true;
    }

    @Override
    public boolean mao() {
        String string = this.weu();
        if (string != null && !string.equals(this.cgdv.getDisplayName())) {
            return false;
        }
        for (SFChatUIConfig$ChatOption sFChatUIConfig$ChatOption : this.clet.keySet()) {
            if (this.clet.get((Object)sFChatUIConfig$ChatOption).equals(this.cgff.apdf.aae(this.cgdv.aper, sFChatUIConfig$ChatOption))) continue;
            return false;
        }
        if (this.cleq.ptk() != this.cgff.apdf.ccy(this.cgdv.aper)) {
            return false;
        }
        return this.uxn().equals(this.uxm());
    }

    @Override
    public boolean isValid() {
        return true;
    }

    public static int uxl() {
        return 126 + Math.max(qhq.wev(), qhq.wew()) + 40;
    }

    private static int wev() {
        int n = Math.max(qjt.vke().size(), qjt.vvr().size());
        return 144 + n * 30;
    }

    private static int wew() {
        return 180;
    }

    private void abs(Set set2) {
        if (set2.size() != 1) {
            return;
        }
        String string = this.cgdv.getDisplayName();
        if (!crcm.equals(string) && !qhq.cod(string)) {
            return;
        }
        String string2 = qjt.ccr((String)set2.iterator().next());
        if (string2 == null || string2.isEmpty() || string2.equals(string)) {
            return;
        }
        this.cgdv.setDisplayName(string2);
        this.clep.pvj().bao(string2);
    }

    private static boolean cod(String string) {
        for (String string2 : qjt.vke()) {
            if (!string.equals(qjt.ccr(string2))) continue;
            return true;
        }
        for (String string2 : qjt.vvr()) {
            if (!string.equals(qjt.ccr(string2))) continue;
            return true;
        }
        return false;
    }

    private static void aaa(qju qju2, Set set2) {
        for (String string : qjt.uzb()) {
            if (!set2.contains(string) || qjt.cct(string) == null) continue;
            qju2.ccx(string);
            return;
        }
    }
}

