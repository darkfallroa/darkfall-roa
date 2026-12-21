// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFComponentInventory;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jxu
extends hpd {
    private static SFInventoryConstants$InventoryType awdr;
    static final kuw awds;
    private static final kuw awdt;
    private static final kuw awem;
    private final ndk awdu = new jxv(this);
    private final ndk awdv = new jxw(this);
    private final ndk awdw = new jxx(this);
    private final ndk awdx = new jxy(this);
    private final ndk awdy = new jxz(this);
    private final ndk clua = new jya(this);
    private final ndk club = new rdt(this);
    private final ndk awdz = new rdu(this);
    kdw awea;
    private hxa aweb;

    public jxu(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "TRASHBIN", 20, null);
        this.ahp(true);
    }

    public boolean aaa(ipi ipi2, SFComponentInventory sFComponentInventory) {
        htr htr2 = sFComponentInventory.ndc();
        double d = this.amlx.axkj.ryj();
        if (!(SFInventoryConstants.fmx() + 0.75 <= d)) {
            SFGuiManagerDarkfall.aoff.aaa(new nlg[]{nfb.bray}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            return false;
        }
        SFInventoryConstants.adv(d);
        if (ipi2.ouu()) {
            ipi2.ous();
        }
        int n = 0;
        Collection collection = nle.aaa(htr2.mmo(), hsc.class);
        ArrayList arrayList = ner.rzj();
        Iterator iterator = collection.iterator();
        while (iterator.hasNext() && (double)n < 200.0) {
            hsc hsc2 = (hsc)iterator.next();
            if (hsc2.aobs.Type != ipi2.arip.Type) continue;
            arrayList.add(hsc2);
            ++n;
        }
        this.amlx.mfz().aaa(arrayList.toArray(new hsc[0]), null, null);
        return true;
    }

    public boolean aah(ipi ipi2, boolean bl) {
        hsc hsc2 = ipi2.ngb();
        SFComponentInventory sFComponentInventory = (SFComponentInventory)this.amlx.anuw.otp();
        htr htr2 = sFComponentInventory.ndc();
        agi agi2 = hsc2.adl(4100);
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
        if (agi2 != null) {
            sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
        }
        if (!hsc2.mjw().aaa(htr2, null, false, sFAttributeTypes$DropTypes)) {
            if (htr2.aolx.aoma != awdr) {
                awdr = htr2.aolx.aoma;
            }
            return false;
        }
        awdr = null;
        if (!bl) {
            if (!this.osk()) {
                SFGuiManagerDarkfall.aoff.aaa(new nlg[]{nfb.brbb}, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
                return false;
            }
            if (this.amlx.anvb.mdi().sse()) {
                ipi2.aad(this.amlx.anuw.otp());
                nlg nlg2 = nfb.braz.aad(hsc2.mia());
                jyb jyb2 = new jyb(ipi2, this.amlx.anuw.otp(), this.amlx.anuw.otq());
                this.awea = this.amlx.aaa(nlg2.fjh(), null, new kuw[]{awds, awdt}, nfb.bqll.fjh(), !this.amlx.anvb.mdi().sse(), (Object)jyb2, awds, awdt, this.awdv);
            } else {
                this.amlx.mfz().aac(hsc2);
                ipi2.ous();
            }
        }
        return true;
    }

    public boolean osk() {
        return !this.amlx.mfz().aofs.ohy();
    }

    public boolean aaa(ipi ipi2, boolean bl, boolean bl2) {
        boolean bl3;
        hsc hsc2 = ipi2.ngb();
        SFComponentInventory sFComponentInventory = (SFComponentInventory)this.amlx.anuw.otp();
        htr htr2 = sFComponentInventory.ndc();
        agi agi2 = ipi2.ngb().adl(4100);
        SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
        if (agi2 != null) {
            sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(agi2.aqc().toUpperCase());
        }
        boolean bl4 = bl3 = !bl2 && SFResourceConstants.erl(hsc2.mjw().Type);
        if (!bl3 && !hsc2.mjw().aaa(htr2, null, false, sFAttributeTypes$DropTypes) || SFGamelogicInfo.sby().adz(hsc2.mjw().Type, SFResourceConstants.vfy)) {
            if (htr2.aolx.aoma != awdr) {
                awdr = htr2.aolx.aoma;
            }
            return false;
        }
        awdr = null;
        if (!bl) {
            boolean bl5 = SFResourceConstants.etg(hsc2.mjw().Type);
            if (bl2 && (bl5 || this.amlx.anvb.mdh().sse())) {
                ipi2.aad(this.amlx.anuw.otp());
                nlg nlg2 = nfb.brax.aad(hsc2.mia());
                jyb jyb2 = new jyb(ipi2, this.amlx.anuw.otp(), this.amlx.anuw.otq());
                this.awea = bl5 ? this.amlx.aaa(nlg2.fjh(), null, new kuw[]{awds, awem}, jyb2, awds, awem, this.club) : this.amlx.aaa(nlg2.fjh(), null, new kuw[]{awds, awdt}, nfb.bqll.fjh(), !this.amlx.anvb.mdh().sse(), (Object)jyb2, awds, awdt, this.awdy);
            } else if (!bl2 && (bl5 || this.amlx.anvb.mdg().sse())) {
                ipi2.aad(this.amlx.anuw.otp());
                nlg nlg3 = nfb.brav.aad(hsc2.mia());
                jyb jyb3 = new jyb(ipi2, this.amlx.anuw.otp(), this.amlx.anuw.otq());
                this.awea = bl5 ? this.amlx.aaa(nlg3.fjh(), null, new kuw[]{awds, awem}, jyb3, awds, awem, this.clua) : this.amlx.aaa(nlg3.fjh(), null, new kuw[]{awds, awdt}, nfb.bqll.fjh(), !this.amlx.anvb.mdg().sse(), (Object)jyb3, awds, awdt, this.awdx);
            } else if (bl2) {
                this.aaa(ipi2, sFComponentInventory);
            } else {
                this.amlx.mfz().aaa(ipi2.ngb(), true);
                ipi2.ous();
            }
        }
        return true;
    }

    public final void aac(hsc hsc2, int n, int n2) {
        if (this.amlx.anvb.mdg().sse()) {
            nlg nlg2 = nfb.braw.aad(hsc2.mia(), new nlx(n2));
            jyc jyc2 = new jyc(hsc2, n, n2);
            this.awea = this.amlx.aaa(nlg2.fjh(), null, new kuw[]{awds, awdt}, nfb.bqll.fjh(), !this.amlx.anvb.mdg().sse(), (Object)jyc2, awds, awdt, this.awdz);
        } else {
            this.amlx.mfz().aaa(hsc2, n, n2);
        }
    }

    public final void aab(hsc hsc2, int n, SFComponentInventory sFComponentInventory, int n2, SFPoint sFPoint) {
        if (this.amlx.anvb.mdi().sse()) {
            nlg nlg2 = nfb.brba.aad(hsc2.mia(), new nlx(n2));
            jyd jyd2 = new jyd(hsc2, n, sFComponentInventory, n2, sFPoint);
            this.awea = this.amlx.aaa(nlg2.fjh(), null, new kuw[]{awds, awdt}, nfb.bqll.fjh(), !this.amlx.anvb.mdi().sse(), (Object)jyd2, awds, awdt, this.awdw);
        } else {
            this.amlx.mfz().aaa(hsc2, n, sFComponentInventory, n2, sFPoint);
        }
    }

    @Override
    protected hus mfr() {
        return null;
    }

    @Override
    protected void lxh() {
        if (this.awea != null) {
            this.osl();
        }
        this.ahp(false);
        super.lxh();
    }

    private void osl() {
        this.amlx.aav(this.awea);
        assert (this.awea == null);
    }

    void osm() {
        this.aweb.ous();
        this.aweb = null;
    }

    void osn() {
        SFSize sFSize = this.amlx.annr.amtc.btxx;
        SFSize sFSize2 = this.amlx.axln.ovl();
        SFPoint sFPoint = new SFPoint(sFSize2.W - sFSize.W, sFSize2.H - sFSize.H);
        this.aweb = new hxa(this.amlx, null, sFPoint, sFSize);
        this.amlx.anux.aal(this.aweb);
    }

    boolean oso() {
        return this.aweb != null;
    }

    private void ahp(boolean bl) {
        this.amlx.anuw.otv().aaa(bl, this.awdu);
    }

    static /* synthetic */ SFGuiDarkfall aaa(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aab(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aac(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aad(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aae(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aaf(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aag(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aah(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aai(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aaj(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aak(jxu jxu2) {
        return jxu2.amlx;
    }

    static /* synthetic */ SFGuiDarkfall aal(jxu jxu2) {
        return jxu2.amlx;
    }

    static {
        awds = new kuw(nfb.bqla);
        awdt = new kuw(nfb.bqlb, true);
        awem = new kuw(nfb.bqlb, false);
    }
}

