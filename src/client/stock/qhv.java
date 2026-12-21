// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import spenefett.gui.darkfall.chat.SFChatUIConfig$ChatOption;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPersistentStore$Direction;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qhv
extends kpb
implements kpg {
    public final hzc cexs;
    final lez ciye;
    final lez ciak;
    public final hyl cext;
    kpf alrm;
    private final kpe cexu;
    private static final int cexv = 22;
    private static final int cexw = 8;
    private static final int cexx = 30;
    private static final int cexy = 190;
    private static final int cial = 3;
    private final Map cexz = ner.rzk();

    public qhv(hzc hzc2, kpf kpf2, SFPoint sFPoint, int n) {
        super((kbr)hzc2.apeq.apde, null, sFPoint, new SFSize(n, qhv.uxl()), hzc2.apeq.apde.axau);
        this.cext = hzc2.apeq;
        this.cexs = hzc2;
        this.alrm = kpf2;
        this.cexu = this.cext.apde.axat;
        int n2 = this.cexu.aznh.Y;
        this.aal(new SFComponentText(this.cext.apde, null, new SFPoint(this.cexu.aznh.X, n2), new SFSize(this.ovt() - this.cexu.aznh.X * 2, 22), this.cext.apde.awwe, "Chat Tab '" + this.cexs.getDisplayName() + "'"));
        this.ciye = new lez((kbr)this.cext.apde, null, new SFPoint(this.cexu.aznh.X, n2 += 38), new SFSize(this.ovt() - this.cexu.aznh.X * 2, 22), this.cext.apde.awys, "Show category prefix on messages");
        this.ciye.bgn(this.cext.apdf.ccy(this.cexs.aper));
        this.ciye.pti().aaa(true, new qgy(this));
        this.aal(this.ciye);
        this.ciak = new lez((kbr)this.cext.apde, null, new SFPoint(this.cexu.aznh.X, n2 += 38), new SFSize(this.ovt() - this.cexu.aznh.X * 2, 22), this.cext.apde.awys, "Cycle selected Categories only");
        this.ciak.bgn(this.cext.apdf.ccz(this.cexs.aper));
        this.ciak.pti().aaa(true, new qxk(this));
        this.aal(this.ciak);
        int n3 = (this.ovt() - this.cexu.aznh.X * 2 - this.cexu.azni.X * 2) / 3;
        this.aaa("All Chat", this.cexu.aznh.X, n2 += 38, n3, qjt.vke());
        this.aaa("All System", this.cexu.aznh.X + n3 + this.cexu.azni.X, n2, n3, qjt.vvr());
        this.aaa("Nothing", this.cexu.aznh.X + 2 * (n3 + this.cexu.azni.X), n2, n3, new HashSet());
        this.aal(new SFComponentText(this.cext.apde, null, new SFPoint(this.cexu.aznh.X, n2 += 38), new SFSize(190 - this.cexu.azni.X, 22), this.cext.apde.awwe, "Social (player chat channels)"));
        this.aal(new SFComponentText(this.cext.apde, null, new SFPoint(this.cexu.aznh.X + 190, n2), new SFSize(190 - this.cexu.azni.X, 22), this.cext.apde.awwe, "System (game notifications)"));
        Set set2 = this.uxm();
        int n4 = n2 += 30;
        this.aaa(qjt.vke(), this.cexu.aznh.X, n4, set2);
        this.aaa(qjt.vvr(), this.cexu.aznh.X + 190, n4, set2);
    }

    private void aaa(String string, int n, int n2, int n3, Set set2) {
        lfp lfp2 = new lfp((kbr)this.cext.apde, null, new SFPoint(n, n2), new SFSize(n3, 22), SFControlButton$Mode.Click, this.cext.apde.axaw.azmv.azmf, string);
        lfp2.pti().aaa(true, new qxl(this, set2));
        this.aal(lfp2);
    }

    void aba(Set set2) {
        for (Map.Entry entry : this.cexz.entrySet()) {
            ((lez)entry.getValue()).bgn(set2.contains(entry.getKey()));
        }
        this.alrm.psm();
    }

    private void aaa(Set set2, int n, int n2, Set set3) {
        int n3 = 0;
        for (String string : set2) {
            int n4 = n2 + n3 * 30;
            lez lez2 = new lez((kbr)this.cext.apde, null, new SFPoint(n, n4), new SFSize(190 - this.cexu.azni.X, 22), this.cext.apde.awys, qjt.ccr(string));
            lez2.bgn(set3.contains(string));
            lez2.pti().aaa(true, new qhw(this, lez2));
            this.aal(lez2);
            this.cexz.put(string, lez2);
            ++n3;
        }
    }

    public static int uxl() {
        int n = Math.max(qjt.vke().size(), qjt.vvr().size());
        return 182 + n * 30 + 40;
    }

    private Set uxm() {
        if (this.cexs.uzo() == null) {
            return new HashSet();
        }
        Set set2 = this.cexs.uzo().uzf();
        if (set2.isEmpty()) {
            return qjt.vge();
        }
        return set2;
    }

    private Set uxn() {
        Set set2 = ner.rzl();
        for (Map.Entry entry : this.cexz.entrySet()) {
            if (!((lez)entry.getValue()).ptk()) continue;
            set2.add((String)entry.getKey());
        }
        return set2;
    }

    @Override
    public void mak() {
        this.cext.apdf.aab(this.cexs.aper, SFChatUIConfig$ChatOption.ViewShowCategoryPrefix, this.ciye.ptk() ? Boolean.TRUE : Boolean.FALSE);
        this.cext.apdf.aab(this.cexs.aper, SFChatUIConfig$ChatOption.ViewRestrictChannelsToTab, this.ciak.ptk() ? Boolean.TRUE : Boolean.FALSE);
        Set set2 = this.uxn();
        if (set2.isEmpty()) {
            this.cexs.aab((qju)null);
        } else {
            String string;
            qju qju2 = new qju().ack(set2.toArray(new String[set2.size()]));
            qju qju3 = this.cexs.uzo();
            String string2 = string = qju3 == null ? null : qju3.uze();
            if (string == null) {
                string = qjt.ccv(this.cexs.mtg());
            }
            if (string != null && set2.contains(string)) {
                qju2.ccx(string);
            } else {
                qhv.aaa(qju2, set2);
            }
            this.cexs.aab(qju2);
        }
        this.cext.apde.aad(SFPersistentStore$Direction.OUTPUT);
        this.alrm.psm();
    }

    @Override
    public void mal() {
    }

    @Override
    public void mam() {
        this.ciye.bgn(this.cext.apdf.ccy(this.cexs.aper));
        this.ciak.bgn(this.cext.apdf.ccz(this.cexs.aper));
        Set set2 = this.uxm();
        for (Map.Entry entry : this.cexz.entrySet()) {
            ((lez)entry.getValue()).bgn(set2.contains(entry.getKey()));
        }
        this.alrm.psm();
    }

    @Override
    public boolean man() {
        return true;
    }

    @Override
    public boolean mao() {
        if (this.ciye.ptk() != this.cext.apdf.ccy(this.cexs.aper)) {
            return false;
        }
        if (this.ciak.ptk() != this.cext.apdf.ccz(this.cexs.aper)) {
            return false;
        }
        return this.uxn().equals(this.uxm());
    }

    @Override
    public boolean isValid() {
        return true;
    }

    private static void aaa(qju qju2, Set set2) {
        for (String string : qjt.uzb()) {
            if (!set2.contains(string) || qjt.cct(string) == null) continue;
            qju2.ccx(string);
            return;
        }
    }
}

