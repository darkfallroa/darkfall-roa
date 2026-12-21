// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage;
import spenefett.gamelogic.message.gui.SFGuiMarkerRequestMessage$OPERATION;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cza
extends cyz
implements cpc {
    private cpy svj = null;
    private bzz cebd = null;
    private boolean cebe = false;
    private SFGUID cebf = null;
    private SFGUID cccn = null;
    private boolean cebg = false;
    private SFGUID cebh = null;
    private SFGUID cebi = null;
    private boolean cebj = false;
    private boolean cebk = false;
    private SFGUID cebl = null;
    private static final int cebm = 1;
    private SFGUID cebn = null;
    private boolean cofu = false;
    private boolean cofv = false;
    private boolean cofw = false;
    private boolean cofx = false;

    public cza() {
        super(false);
    }

    @Override
    public void initialize() {
        this.svj = new cpy();
        this.svj.setGUID(this.MessageDelegator.kbu());
        this.svj.aaa(this);
        this.MessageDelegator.aaa(this.svj);
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4878: {
                if (this.hvf() == null) {
                    return;
                }
                this.hvf().receiveMessage(sFMessageBase);
                break;
            }
            case 12291: {
                this.aad((ges)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void any(boolean bl) {
    }

    private void uuk() {
        if (this.hvf() == null) {
            return;
        }
        if ((this.hvf().ffy() & 4) == 0) {
            return;
        }
        bzj bzj2 = this.hvf().azo(4);
        if (bzj2 instanceof bzz) {
            this.cebd = (bzz)bzj2;
        }
    }

    public void bxa(boolean bl) {
        if (this.cofu == bl) {
            return;
        }
        this.cofu = bl;
        this.vik();
    }

    public void bxb(boolean bl) {
        this.cofv = bl;
    }

    public void bxc(boolean bl) {
        if (this.cofw == bl) {
            return;
        }
        this.cofw = bl;
        this.vik();
    }

    public void bxd(boolean bl) {
        this.cofx = bl;
    }

    private SFVector3 xcq() {
        SFVector3 sFVector3 = this.gdz().gav();
        if (!this.cofx || this.gdz().gax() == null) {
            return sFVector3;
        }
        SFVector3 sFVector32 = this.gdz().gax().akc(new SFVector3(-0.1f, 0.0f, 0.0f));
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(sFVector32);
        return sFVector33;
    }

    private int xcr() {
        String string = this.cofv ? "se_pe_slayer_board_icon" : (this.cofx ? "se_pe_slayer_master_icon" : null);
        int n = string == null ? 0 : SFSpecialEffectConstants.ago(string);
        return n > 0 ? n : SFSpecialEffectConstants.ceby;
    }

    private int xcs() {
        String string = this.cofv ? "se_pe_slayer_board_turnin_icon" : (this.cofx ? "se_pe_slayer_master_turnin_icon" : null);
        int n = string == null ? 0 : SFSpecialEffectConstants.ago(string);
        return n > 0 ? n : SFSpecialEffectConstants.ccco;
    }

    private void btf(boolean bl) {
        this.cebe = bl;
        if (bl) {
            this.cebg = true;
            this.uul();
            this.uup();
        } else {
            this.cebg = false;
            this.uum();
            this.uuq();
        }
        this.vik();
    }

    private void vik() {
        if (this.cebj) {
            this.uuy();
            this.vil();
            return;
        }
        this.vim();
        if (this.cebe || this.cofu || this.cofw) {
            this.uux();
            return;
        }
        this.uuy();
    }

    private boolean uul() {
        if (this.cebh != null) {
            return true;
        }
        if (!this.cebg) {
            return true;
        }
        if (this.gdz() == null) {
            return false;
        }
        if (!SFDarkfallConfig.bpii) {
            return false;
        }
        this.cebh = this.MessageDelegator.azx(net.bpct);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        String string = this.gwo();
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = this.cebh;
        sFGuiMarkerRequestMessage.ahxs = new nly(string != null ? string : "");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.cebo;
        sFGuiMarkerRequestMessage.ahxt = this.gdz().gav();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        return true;
    }

    private void uum() {
        if (this.cebh == null) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = this.cebh;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.cebh = null;
    }

    public boolean uun() {
        return this.uul();
    }

    public boolean uuo() {
        return this.cebg && this.cebh == null;
    }

    public boolean vjw() {
        if (this.cebj) {
            return this.cccn == null;
        }
        if (this.cebe) {
            return this.cebf == null;
        }
        return false;
    }

    public void vkc() {
        this.vik();
    }

    private boolean uup() {
        if (this.cebi != null) {
            return true;
        }
        if (!this.cebg) {
            return true;
        }
        if (this.gdz() == null) {
            return false;
        }
        if (!SFDarkfallConfig.bpii) {
            return false;
        }
        this.cebi = this.MessageDelegator.azx(net.bpct);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = this.cebi;
        sFGuiMarkerRequestMessage.ahxs = new nly("");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/mapindicator/mm_marker_vendor.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.cebq;
        sFGuiMarkerRequestMessage.ahxt = this.gdz().gav();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        return true;
    }

    private void uuq() {
        if (this.cebi == null) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = this.cebi;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.cebi = null;
    }

    public boolean uur() {
        return this.uup();
    }

    public boolean uus() {
        return this.cebg && this.cebi == null;
    }

    public void btg(boolean bl) {
        if (this.cebj == bl) {
            return;
        }
        this.cebj = bl;
        if (bl) {
            this.cebk = true;
            this.uut();
        } else {
            this.cebk = false;
            this.uuu();
        }
        this.vik();
    }

    private boolean uut() {
        if (this.cebl != null) {
            return true;
        }
        if (!this.cebk) {
            return true;
        }
        if (this.gdz() == null) {
            return false;
        }
        if (!SFDarkfallConfig.bpii) {
            return false;
        }
        this.cebl = this.MessageDelegator.azx(net.bpct);
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.CREATE;
        sFGuiMarkerRequestMessage.lkt = this.cebl;
        sFGuiMarkerRequestMessage.ahxs = new nly("");
        sFGuiMarkerRequestMessage.Texture = new nkh(16, 16, "gui/targeticons/take.dds");
        sFGuiMarkerRequestMessage.ResourceType = SFResourceConstants.cebp;
        sFGuiMarkerRequestMessage.ahxt = this.gdz().gav();
        sFGuiMarkerRequestMessage.Rotation = 0.0f;
        sFGuiMarkerRequestMessage.qsc = new SFVector2(1.0f, 1.0f);
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        return true;
    }

    private void uuu() {
        if (this.cebl == null) {
            return;
        }
        SFGuiMarkerRequestMessage sFGuiMarkerRequestMessage = (SFGuiMarkerRequestMessage)this.MessageDelegator.aap(2571, this.GUID, net.bpct);
        sFGuiMarkerRequestMessage.ahxr = SFGuiMarkerRequestMessage$OPERATION.DELETE;
        sFGuiMarkerRequestMessage.lkt = this.cebl;
        this.MessageDelegator.abd(sFGuiMarkerRequestMessage);
        this.cebl = null;
    }

    public boolean uuv() {
        return this.uut();
    }

    public boolean uuw() {
        return this.cebk && this.cebl == null;
    }

    private boolean uux() {
        if (this.cebf != null) {
            return true;
        }
        if (this.gdz() == null) {
            return false;
        }
        this.cebf = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = this.xcr();
        gsk2.hjp = this.cebf;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.xcq();
        this.MessageDelegator.abd(gsk2);
        return true;
    }

    private boolean vil() {
        if (this.cccn != null) {
            return true;
        }
        if (this.gdz() == null) {
            return false;
        }
        this.cccn = this.MessageDelegator.azx(net.bpfw);
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, net.bpfw);
        gsk2.SpecialEffectType = this.xcs();
        gsk2.hjp = this.cccn;
        gsk2.TargetObjectGUID = this.gdz().getGUID();
        gsk2.TargetPosition = this.xcq();
        this.MessageDelegator.abd(gsk2);
        return true;
    }

    private void vim() {
        if (this.cccn == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.cccn;
        this.MessageDelegator.abd(gsm2);
        this.cccn = null;
    }

    private void uuy() {
        if (this.cebf == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.ajtn = 1;
        gsm2.hjp = this.cebf;
        this.MessageDelegator.abd(gsm2);
        this.cebf = null;
    }

    private void aad(ges ges2) {
        if (ges2.pnz != 1) {
            return;
        }
        this.uvc();
    }

    private void uuz() {
        if (this.cebd == null) {
            return;
        }
        geo geo2 = (geo)this.MessageDelegator.aap(12289, this.GUID, this.cebd.getGUID());
        geo2.aiph = 1;
        geo2.pnz = 1;
        this.MessageDelegator.abd(geo2);
        this.cebn = this.cebd.getGUID();
    }

    private void uva() {
        if (this.cebn == null) {
            return;
        }
        geu geu2 = (geu)this.MessageDelegator.aap(12290, this.GUID, this.cebn);
        geu2.aiph = 1;
        this.MessageDelegator.abd(geu2);
        this.cebn = null;
    }

    public void uvb() {
        this.uvc();
    }

    private void uvc() {
        this.uuk();
        this.uuz();
        boolean bl = this.cebd != null && this.cebd.uto();
        this.btf(bl);
    }

    @Override
    public void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 3: {
                this.bme(((asn)asq2).Value);
                break;
            }
            default: {
                super.aaa(asq2);
            }
        }
    }

    @Override
    public void cleanUp() {
        this.uva();
        this.uuy();
        this.vim();
        this.cebg = false;
        this.uum();
        this.uuq();
        this.cebk = false;
        this.uuu();
        this.cebj = false;
        this.cebe = false;
        this.cebd = null;
        this.cebn = null;
        super.cleanUp();
    }

    @Override
    public final void gwm() {
        assert (this.svj != null);
        this.svj.gsz();
        this.uvc();
    }

    @Override
    public final void gwn() {
        this.uva();
        this.uuy();
        this.vim();
        this.cebg = false;
        this.uum();
        this.uuq();
        this.cebk = false;
        this.uuu();
        this.cebj = false;
        this.cebe = false;
        this.cebd = null;
        this.cebn = null;
        super.gwn();
        this.svj.gta();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        bzz bzz2 = this.cebd;
        this.uuk();
        if (this.cebd != bzz2) {
            this.uvc();
        }
        if (this.uuo()) {
            this.uul();
        }
        if (this.uus()) {
            this.uup();
        }
        if (this.uuw()) {
            this.uut();
        }
        if (this.vjw()) {
            this.vik();
        }
    }
}

