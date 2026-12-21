// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.gui.darkfall.components.SFComponentInventory$PercentBarType;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.components.SFComponentPaperdollTab$QuestTrimTarget;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kui
extends SFComponentInventory {
    private Map bafc = ner.rzk();
    final SFGuiDarkfall bafd;
    private lfp bafe;
    private lfp baff;
    private SFComponentText bafg;
    private SFComponentText cwyx;
    private SFComponentText bafh;
    private SFComponentText cwyy;
    private SFComponentText cwyz;
    private SFComponentText bafi;
    private SFComponentText cwza;
    private SFComponentText bafj;
    private SFComponentText cwzb;
    private lfb cwzc;
    final npw cwzd = new npw(true);
    private lfw cwze;
    private kay aqcf;
    private kvq bafn;
    private final Map cwzf = ner.rzk();
    private final Map cwzg = ner.rzk();
    private static final int cwzh = 2;
    private static final int cwzi = 7;
    private static final double bafo = 1.0;
    private double bafp;
    private final ndk bafq = new kuj(this);
    private final ndk bafr = new kuk(this);
    private final ndk cwzj = new kul(this);
    private final ndk cwzk = new kum(this);
    private final ndk cwzl = new slu(this);
    private final ndk cwzm = new slv(this);
    private final ndk bafs = new slw(this);

    public kui(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lbb lbb2, htr htr2, SFComponentInventory$PercentBarType sFComponentInventory$PercentBarType) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lbb2, htr2, sFComponentInventory$PercentBarType);
        this.bafd = sFGuiDarkfall;
        this.cpz();
        this.ora();
        this.bal(true);
    }

    private void cpz() {
        this.png();
        this.pnj();
        this.yqi();
        this.pnh();
        this.pnl();
        this.pnk();
        this.pnr();
    }

    private void png() {
        this.bafn = new kvq(this.bafd, "Stats Tab", SFPoint.ZERO, new SFSize(this.ovl().W + 20, this.ovl().H));
    }

    private void pnh() {
        this.aqcf = new kay(this.bafd, "Bottom Bar", SFPoint.ZERO, new SFSize(this.ovt(), 28));
        this.aqcf.abk(new SFPoint(10, 635));
    }

    private void pnj() {
        this.bafg = this.aac(33, 600, 64, 16, nfb.brsk.fjh());
        this.cwyx = this.aac(101, 600, 64, 16, nfb.cxup.fjh());
        this.bafh = this.aac(253, 600, 64, 16, nfb.brsl.fjh());
        this.cwyy = this.aac(321, 600, 64, 16, nfb.brsl.fjh());
        this.cwyz = this.aac(389, 600, 64, 16, nfb.brsl.fjh());
        this.bafi = this.aac(421, 70, 64, 16, nfb.brsm.fjh());
        this.cwza = this.aac(221, 70, 64, 16, nfb.cxut.fjh());
        this.bafj = this.aab(225, 515, 200, 20, "", "Gear Score");
        this.cwzb = this.aab(330, 640, 185, 16, "", "Character ID");
    }

    private void yqi() {
        this.cwzc = new lfb((kbr)this.bafd, null, new SFPoint(93, 517), new SFSize(80, 16), this.bafd.awys, this.cwzd, nfb.cxuq.fjh());
        SFPoint sFPoint = this.bafd.annr.crhj;
        this.cwze = new lfw(this.bafd, null, new SFPoint(sFPoint.X + 64 - 16, sFPoint.Y + 64 - 16), new SFSize(16, 16), SFControlButton$Mode.Click, this.bafd.awyr, this.bafd.annr.anil, nfb.cxur.fjh(), this.bafd.axba);
    }

    private void pnk() {
        this.baff = this.aab(0, 0, 130, 28, nfb.brso.fjh());
        this.baff.pti().aaa(true, this.bafs);
    }

    private void pnl() {
        this.bafe = this.aab(0, 0, 130, 28, nfb.brsp.fjh());
        this.bafe.abk(new SFPoint(this.aqcf.ovt() / 2 - this.bafe.ovt() / 2, 0));
        this.bafe.pti().aaa(true, this.bafr);
    }

    private void ora() {
        this.pnm();
        this.aal(this.bafn);
        this.aal(this.aqcf);
        this.aal(this.bafg);
        this.aal(this.cwyx);
        this.aal(this.cwzc);
        this.aal(this.bafi);
        this.aal(this.cwza);
        this.aal(this.bafh);
        this.aal(this.cwyy);
        this.aal(this.cwyz);
        this.aal(this.bafj);
        this.aal(this.cwzb);
        this.aqcf.aal(this.bafe);
        this.aqcf.aal(this.baff);
        this.yqj();
        this.aal(this.cwze);
    }

    private void yqj() {
        this.aaa(SFComponentPaperdollTab$QuestTrimTarget.MOUNT, SFPaperdollConstants$LayerTypes.LAYER_FIGURINE);
        this.aaa(SFComponentPaperdollTab$QuestTrimTarget.LOOT_BAG, SFPaperdollConstants$LayerTypes.LAYER_LOOT_BAG);
        this.aaa(SFComponentPaperdollTab$QuestTrimTarget.TALISMAN, SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK);
        this.cwzg.put(SFComponentPaperdollTab$QuestTrimTarget.MOUNT, new sfi((kbr)this.bafd, this.bafi, this.bafd.awwm));
        this.cwzg.put(SFComponentPaperdollTab$QuestTrimTarget.LOOT_BAG, new sfi((kbr)this.bafd, this.bafg, this.bafd.awwm));
        for (SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget : this.bafd.xtx()) {
            this.aab(sFComponentPaperdollTab$QuestTrimTarget, true);
        }
    }

    private void aaa(SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes) {
        for (hud hud2 : this.bafd.anrm) {
            if (hud2.aonx != sFPaperdollConstants$LayerTypes) continue;
            this.aaa(sFComponentPaperdollTab$QuestTrimTarget, hud2.aonz, hud2.aooa.btxx);
            return;
        }
        axfu.bro("No paperdoll slot of type " + String.valueOf((Object)sFPaperdollConstants$LayerTypes) + " to hang the " + String.valueOf((Object)sFComponentPaperdollTab$QuestTrimTarget) + " quest trim on.");
    }

    private void aaa(SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget, SFPoint sFPoint, SFSize sFSize) {
        sdf sdf2 = new sdf(this.bafd, null, sFPoint, sFSize, 2, -2, 7);
        this.cwzf.put(sFComponentPaperdollTab$QuestTrimTarget, sdf2);
        this.aal(sdf2);
    }

    public void aab(SFComponentPaperdollTab$QuestTrimTarget sFComponentPaperdollTab$QuestTrimTarget, boolean bl) {
        sdf sdf2;
        if (sFComponentPaperdollTab$QuestTrimTarget == null) {
            return;
        }
        sfi sfi2 = (sfi)this.cwzg.get((Object)sFComponentPaperdollTab$QuestTrimTarget);
        if (sfi2 != null) {
            sfi2.setActive(bl);
        }
        if ((sdf2 = (sdf)this.cwzf.get((Object)sFComponentPaperdollTab$QuestTrimTarget)) == null) {
            return;
        }
        sdf2.bzt(bl);
    }

    private void pnm() {
        for (hud hud2 : this.bafd.anrm) {
            this.aaa(hud2, new iua(this.bafd, "Slot for " + String.valueOf(hud2), hud2));
        }
    }

    public void aaa(hud hud2, iua iua2) {
        this.bafc.put(hud2, iua2);
        this.aal(iua2);
    }

    private void bal(boolean bl) {
        this.bafe.pti().aaa(bl, this.bafr);
        this.baff.pti().aaa(bl, this.bafs);
    }

    private lfp aaa(int n, int n2, int n3, int n4, String string, String string2) {
        return new lfp(this.axfv, string2, new SFPoint(n, n2), new SFSize(n3, n4), SFControlButton$Mode.Click, this.bafd.awyx, string);
    }

    private lfp aab(int n, int n2, int n3, int n4, String string) {
        return this.aaa(n, n2, n3, n4, string, string + " Button");
    }

    private SFComponentText aab(int n, int n2, int n3, int n4, String string, String string2) {
        return new SFComponentText(this.axfv, string2, new SFPoint(n, n2), new SFSize(n3, n4), this.bafd.awwm, string);
    }

    private SFComponentText aac(int n, int n2, int n3, int n4, String string) {
        return this.aab(n, n2, n3, n4, string, string + " Label");
    }

    public void aab(hsc hsc2) {
        if (hsc2 == null) {
            return;
        }
        if (!this.abq(hsc2)) {
            return;
        }
        hud hud2 = this.aac(hsc2, SFPoint.ZERO);
        if (this.aaa(hud2)) {
            return;
        }
        iua iua2 = (iua)this.bafc.get(hud2);
        if (axfu.aae(iua2, "WTF? No slot component?")) {
            return;
        }
        this.pno().aaa(iua2, 1, 1.0, 1.0f, 1.5f);
    }

    private boolean abq(hsc hsc2) {
        if (hsc2 != null) {
            return this.aac(hsc2, " is not attachable!");
        }
        return false;
    }

    private boolean aac(hsc hsc2, String string) {
        if (hsc2 != null && hsc2.mjw() != null && hsc2.mif() != null && hsc2.mif().fsk() != null) {
            return axfu.aag(hsc2.mjw().mjb(), hsc2.mif().fsk() + string);
        }
        return false;
    }

    private boolean abr(hsc hsc2) {
        if (hsc2 != null) {
            return axfu.aag(hsc2.mke(), "wtf!? unattached item in paperdoll? " + String.valueOf(hsc2));
        }
        return false;
    }

    private boolean aaa(hud hud2) {
        if (hud2 != null) {
            return axfu.aae(hud2, "No slot to attach to.");
        }
        return false;
    }

    void pnn() {
        this.ndf().mlh();
    }

    private kcg pno() {
        return new kcg(this.axfv.axkj);
    }

    private hud aac(hsc hsc2, SFPoint sFPoint) {
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = hsc2.mkb();
        hud hud2 = this.aaa(hsc2, sFPaperdollConstants$LayerTypes, sFPoint, true);
        return hud2 != null ? hud2 : this.aaa(hsc2, sFPaperdollConstants$LayerTypes, sFPoint, false);
    }

    private boolean aaa(hsc hsc2, hud hud2) {
        if (hud2.aonx != SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK) {
            return true;
        }
        boolean bl = hsc2 != null && rnv.fes(hsc2.mjw().Type);
        return rnv.aab(hud2.aony, bl, this.wvz());
    }

    private int wvz() {
        return this.ndf().aofz == null ? 1 : this.ndf().aofz.ylf();
    }

    private hud aaa(hsc hsc2, SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, SFPoint sFPoint, boolean bl) {
        hud hud2 = null;
        int n = 0;
        for (hud hud3 : this.bafd.anrm) {
            if (sFPaperdollConstants$LayerTypes != hud3.aonx || !this.aaa(hsc2, hud3) || bl && this.aab(hud3) != null) continue;
            SFPoint sFPoint2 = hud3.mny();
            int n2 = sFPoint.distanceSq(sFPoint2);
            if (hud2 != null && n2 >= n) continue;
            hud2 = hud3;
            n = n2;
        }
        return hud2;
    }

    private hsc aab(hud hud2) {
        for (hsc hsc2 : nle.aaa(this.aqzq.mmo(), hsc.class)) {
            if (!this.aac(hsc2, "wtf!? Unattached item in paperdoll?") || hsc2.mkb() != hud2.aonx || hsc2.mkc() != hud2.aony) continue;
            return hsc2;
        }
        return null;
    }

    private void aab(hud hud2, iua iua2) {
        iua2.bcw(this.aab(hud2) != null);
        iua2.bzp(hud2.aonx == SFPaperdollConstants$LayerTypes.LAYER_RUNE_BOOK && hud2.aony >= this.wvz());
    }

    void pnp() {
        for (Map.Entry entry : this.bafc.entrySet()) {
            this.aab((hud)entry.getKey(), (iua)entry.getValue());
        }
    }

    private hud abs(hsc hsc2) {
        if (!this.abr(hsc2)) {
            this.bafd.mfz().aaa(hsc2, SFGuiManagerDarkfall.aoff.mkz().anru.ory());
            return null;
        }
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = hsc2.mjw().mja();
        int n = hsc2.mkc();
        assert (n >= 0);
        return this.aac(sFPaperdollConstants$LayerTypes, n);
    }

    private hud aac(SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes, int n) {
        for (hud hud2 : this.bafd.anrm) {
            if (sFPaperdollConstants$LayerTypes != hud2.aonx || n != hud2.aony) continue;
            return hud2;
        }
        return null;
    }

    void pnq() {
        int n = 0;
        if (this.ndf().aofz != null && this.ndf().aofz.aumq != null) {
            Collection collection = this.nde().mfz().aofz.aumq.mmo();
            n = this.aaa(collection, n);
        }
        if (this.ndf().aofz != null) {
            this.cwzb.bdx(nfb.cxuu.aad(new nls(this.ndf().aofz.aumo)).fjh());
        }
        this.bafj.bdx(nfb.brsn.aad(new nls(SFResourceConstants.buy(n))).fjh());
        this.bcd(true);
    }

    private int aaa(Collection collection, int n) {
        for (hrv hrv2 : collection) {
            njb njb2;
            if (!(hrv2 instanceof hsc)) continue;
            int n2 = 0;
            SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
            if (sFListItemTree.adz((njb2 = (njb)sFListItemTree.dxj(hrv2.aobs.Type)).getType(), SFResourceConstants.ujb) || sFListItemTree.adz(njb2.getType(), SFResourceConstants.ulo)) {
                n2 = Math.round(njb2.sjg());
            } else if (sFListItemTree.adz(njb2.getType(), SFResourceConstants.ugx)) {
                dex dex2 = (dex)SFGamelogicInfo.scr().get(njb2.getName());
                if (dex2 == null) continue;
                float f = dex2.vkr;
                n2 = SFResourceConstants.akd(f);
            }
            n += n2;
        }
        this.bafp = this.bafd.axkj.ryj();
        return n;
    }

    public void pnr() {
        this.axfv.axkj.aag(this.bafq);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.car(true);
        this.yqk();
        this.caq(true);
    }

    @Override
    public void cne() {
        for (sfi sfi2 : this.cwzg.values()) {
            sfi2.setActive(false);
        }
        this.car(false);
        this.caq(false);
        super.cne();
    }

    private void caq(boolean bl) {
        this.cwzd.sqw().aaa(bl, this.cwzk);
        this.cwze.pti().aaa(bl, this.cwzl);
        if (this.ndf().aofz == null) {
            return;
        }
        now now2 = this.ndf().aofz.auoo.btz(SFManagerForCharacter.cvjg.auuh);
        if (now2 != null) {
            now2.sqw().aaa(bl, this.cwzm);
        }
    }

    void yqk() {
        if (this.ndf().aofz != null) {
            this.cwzd.bqe(this.ndf().aofz.ylh());
        }
    }

    private void car(boolean bl) {
        if (this.ndf().aofz == null) {
            return;
        }
        now now2 = this.ndf().aofz.auoo.btz(SFManagerForCharacter.cvja.auuh);
        if (now2 != null) {
            now2.sqw().aaa(bl, this.cwzj);
        }
    }

    @Override
    public boolean aaa(ipi ipi2, boolean bl, boolean bl2, int n) {
        if (axfu.aae(ipi2, "Attempted to add a null component")) {
            return false;
        }
        hsc hsc2 = ipi2.ngb();
        if (!this.abq(hsc2)) {
            return false;
        }
        hud hud2 = this.aac(hsc2, this.ovk());
        if (this.aaa(hud2)) {
            return false;
        }
        if (!super.aaa(ipi2, bl, bl2, hud2.aony)) {
            return false;
        }
        if (hsc2.mjz() > 1 && hsc2.mkb() != SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION && hsc2.mkb() != SFPaperdollConstants$LayerTypes.LAYER_FOOD) {
            return false;
        }
        if (!bl && ipi2.ouu()) {
            SFPoint sFPoint = hud2.aae(hsc2);
            ipi2.aaa(sFPoint, (float)this.axfv.ozj());
        }
        return true;
    }

    @Override
    public void aaa(ipi ipi2) {
        super.aaa(ipi2);
        this.pnr();
    }

    @Override
    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint, int n3) {
        if (hsc2 == null) {
            return;
        }
        hud hud2 = this.aac(hsc2, this.ovk());
        if (this.aaa(hud2)) {
            return;
        }
        hsc hsc3 = this.aab(hud2);
        if (hsc3 == null || hsc3.mjw().Type != hsc2.mjw().Type) {
            this.ndf().aaa(hsc2, n, this, n2, sFPoint, n3);
        } else {
            this.ndf().aaa(hsc2, n, hsc3, n2);
        }
    }

    @Override
    public void bcd(boolean bl) {
        super.bcd(bl);
        this.ndg();
        this.pnp();
        for (hud hud2 : this.bafd.anrm) {
            hsc hsc2 = this.aab(hud2);
            if (hsc2 == null) continue;
            ipi ipi2 = this.aan(hsc2);
            SFPoint sFPoint = hud2.aae(hsc2);
            ipi2.aaa(sFPoint, bl ? (float)this.bafd.ozj() : 0.0f);
        }
    }

    @Override
    public SFPoint aal(hsc hsc2) {
        if (hsc2 == null) {
            return new SFPoint(0, 0);
        }
        hud hud2 = this.abs(hsc2);
        if (hud2 == null) {
            return new SFPoint(0, 0);
        }
        return this.aaa(hud2) ? new SFPoint(0, 0) : hud2.aae(hsc2);
    }

    static /* synthetic */ SFGuiManagerDarkfall aaa(kui kui2) {
        return kui2.ndf();
    }

    static /* synthetic */ SFGuiManagerDarkfall aab(kui kui2) {
        return kui2.ndf();
    }

    static /* synthetic */ SFGuiManagerDarkfall aac(kui kui2) {
        return kui2.ndf();
    }
}

