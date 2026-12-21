// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class clt
extends cgf
implements cgj {
    private boolean qau = false;
    private final int qav;
    private SFVector3 qaw;
    private final clx qax;
    private cls qay;
    private SFGUID qaz;
    private SFGUID qba;
    private int qbb = -1;
    private SFGUID ezz = null;
    private static final boolean qbc = false;
    private static final double qbd = 15.0;
    private static final SFVector3 qbe = new SFVector3(0.0, -1.0, 0.0);
    private static final float qbf = 3000.0f;
    private boolean qbg = false;
    private double qbh = 0.0;
    private mhp qbi = null;
    private fpa qbj = null;
    private SFGUID qbk;

    public clt(clx clx2, cls cls2, int n) {
        this.qax = clx2;
        this.qay = cls2;
        this.qav = n;
    }

    public clt(clx clx2, int n, SFVector3 sFVector3, SFGUID sFGUID) {
        this.qax = clx2;
        this.qav = n;
        this.qaw = sFVector3;
        this.ezz = sFGUID;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.qau && !this.gjs() && !this.gjv() && this.gjr()) {
            if (this.gjz()) {
                this.aef(this.qaw);
            } else if (this.qbg) {
                this.aee(this.gjx());
                this.qbh = this.MessageDelegator.fcs().TotalTime;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 25346: {
                this.aaa((fpb)sFMessageBase);
                break;
            }
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4866: {
                this.handleLineContainmentResponse((mrn)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(fpb fpb2) {
        this.qaz = fpb2.lcj();
        this.qau = true;
        this.qaw = this.qbj.lce();
        this.qbj = null;
        this.qax.aaa(this.qaz, this);
        this.gjp();
    }

    private void gjp() {
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, this.qaz);
        gdv2.aiwq = 2;
        this.MessageDelegator.abd(gdv2);
    }

    private void aab(gdw gdw2) {
        if (gdw2.dho == null) {
            nhv.acz("SFObeliskChest", "handleObjectInfoGUIDResponse() MeshObjectGUID == null");
            return;
        }
        this.qba = gdw2.dho;
        this.gjq();
    }

    private void gjq() {
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("se_obelisk_chest_untouched");
        gsk2.TargetObjectGUID = this.qba;
        gsk2.TargetPosition = this.qaw;
        gsk2.IgnoreSubscriberGUID = null;
        gsk2.setDuration(-2.0);
        gsk2.ayt(true);
        this.MessageDelegator.abd(gsk2);
    }

    private void aab(gse gse2) {
        this.qbk = gse2.hjp;
    }

    private boolean gjr() {
        return this.qbh + 15.0 < this.MessageDelegator.fcs().TotalTime;
    }

    private boolean gjs() {
        return this.qbj != null;
    }

    public void gjt() {
        if (this.qbk != null) {
            this.gju();
        }
        if (this.qaz != null) {
            this.avq(this.qaz);
        }
        this.qaz = null;
    }

    private void gju() {
        if (this.qbk == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = this.qbk;
        this.MessageDelegator.abd(gsm2);
        this.qbk = null;
    }

    private boolean gjv() {
        return this.qbi != null;
    }

    public SFVector3 gjw() {
        return this.qaw;
    }

    private void avq(SFGUID sFGUID) {
        SFGUID sFGUID2 = SFDarkfallConfig.sah() ? net.bpaz : net.acu(net.bpaz, this.qbb);
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), sFGUID2);
        fpe2.awx(false);
        fpe2.bhl(sFGUID);
        this.MessageDelegator.abd(fpe2);
        this.qax.aab(sFGUID, this);
    }

    private SFVector3 gjx() {
        float f = nhd.lerp(this.qay.gje(), this.qay.gjf(), (float)Math.random());
        float f2 = nhd.lerp(this.qay.gjg(), this.qay.gjh(), (float)Math.random());
        return new SFVector3(f, 1000.0f, f2);
    }

    private void aee(SFVector3 sFVector3) {
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(qbe);
        mhp2.setLength(3000.0f);
        this.MessageDelegator.aaa(mhp2);
        this.qbi = mhp2;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        this.qbi = null;
        if (mrn2.ResourceTypes == null || mrn2.ResourceTypes.length <= 0) {
            nhv.acv("SFObeliskChest", "handleLineContainmentResponse() No hit");
            return;
        }
        if (mrn2.aghs == null) {
            nhv.acv("SFObeliskChest", "handleLineContainmentResponse() Positions are null");
            return;
        }
        int n = 0;
        float f = SFDarkfallConfig.bpki.y;
        int n2 = -1;
        int n3 = -1;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (mrn2.aghs[i].y > f) {
                n = i;
                f = mrn2.aghs[i].y;
            }
            if (mrn2.ResourceTypes[i] == SFResourceConstants.vbm) {
                n2 = i;
                continue;
            }
            if (mrn2.ResourceTypes[i] != SFResourceConstants.ulk) continue;
            n3 = i;
        }
        float f2 = 0.0f;
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm && n3 >= 0) {
            f2 = mrn2.aghs[n2].y - mrn2.aghs[n3].y;
        }
        if (this.qay.gji() > 0.0f && mrn2.ResourceTypes[n] != SFResourceConstants.vbm) {
            return;
        }
        if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm) {
            if (f2 < this.qay.gji() || f2 > this.qay.gjj()) {
                return;
            }
            if (!this.qay.gjk() && n3 > -1) {
                n = n3;
            }
        }
        if (!(SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.ulj) || SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.uni) || SFGamelogicInfo.sby().adz(mrn2.ResourceTypes[n], SFResourceConstants.ulk))) {
            if (mrn2.ResourceTypes[n] == SFResourceConstants.vbm && this.qay.gjk()) {
                nhv.acv("SFObeliskChest", "handleLineContainmentResponse() Floater landing on top of water");
            } else {
                nhv.acv("SFObeliskChest", "handleLineContainmentResponse() Wrong ResourceType to place " + this.qay.erb() + " on. Resource: " + SFGamelogicInfo.sby().dww(mrn2.ResourceTypes[n]));
                return;
            }
        }
        if (!this.qay.aab(mrn2.bncw[n], mrn2.aghs[n])) {
            return;
        }
        this.aef(mrn2.aghs[n]);
    }

    private void aef(SFVector3 sFVector3) {
        SFGUID sFGUID;
        if (SFDarkfallConfig.sah()) {
            sFGUID = net.bpaz;
        } else {
            this.qbb = this.qax.bsb();
            sFGUID = net.acu(net.bpaz, this.qbb);
        }
        fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), sFGUID);
        fpa2.blt(0);
        fpa2.col(this.gjy());
        fpa2.aha(sFVector3);
        float f = (float)(Math.PI * Math.random());
        fpa2.abw(new nir(new SFVector3(0.0f, f, 0.0f)));
        fpa2.aww(true);
        fpa2.bhj(null);
        this.MessageDelegator.abd(fpa2);
        this.qbj = fpa2;
    }

    private int gjy() {
        String string = SFGamelogicInfo.sby().dww(this.qav);
        String string2 = SFResourceConstants.apw(string);
        String string3 = String.format("r_obelisk_chest_%s", string2);
        return SFGamelogicInfo.sby().arm(string3);
    }

    public boolean gjz() {
        return this.ezz != null;
    }

    public SFGUID bok() {
        return this.ezz;
    }

    public void avr(SFGUID sFGUID) {
        this.ezz = sFGUID;
    }

    public int getResourceType() {
        return this.qav;
    }

    @Override
    public String toString() {
        return String.format("%d - %s at %s; %s; %s", this.ezz == null ? -1 : this.ezz.getObjectGUID(), this.gjz() ? "[On the ground (Persistent 'chest')]" : "[In chest]", this.qaw == null ? "[Not placed yet]" : this.qaw, SFGamelogicInfo.sby().dxj(this.qav).getDisplayName(), this.gjz() ? "[Persistent]" : "[Not persistent]");
    }

    public void gka() {
        this.qbg = true;
    }
}

