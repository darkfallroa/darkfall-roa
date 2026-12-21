// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class cra
extends cqx {
    private cqp qxp = null;
    private bsm qxq = new bsm(this);
    protected cgi qxr = null;
    protected String gao = null;
    protected int[] qxs = null;
    private static final float qxt = 10.0f;
    private SFGUID nfv = null;
    private bsc nfw = null;

    public cra(boolean bl) {
        super(bl);
    }

    public cqp gxa() {
        return this.qxp;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qxq != null) {
            this.qxq.abe(sFGameTime);
        }
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    public boolean bhx(int n) {
        if (this.qxs == null) {
            return true;
        }
        if (this.qxs.length == 0) {
            return true;
        }
        for (int n2 : this.qxs) {
            if (n2 != n) continue;
            return true;
        }
        return false;
    }

    public Set gxb() {
        return this.qvl.keySet();
    }

    public Map gxc() {
        return this.qvl;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                case 12813: {
                    this.aaa((erz)sFMessageBase);
                    break;
                }
                case 17415: {
                    this.aaa((eom)sFMessageBase);
                    break;
                }
                case 17417: {
                    this.aaa((eoi)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    public cgi gxd() {
        return this.qxr;
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    private void aaa(eom eom2) {
        assert (false) : "SHOULD NOT HAPPEN HERE!";
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), eom2.aej());
        this.MessageDelegator.aab(eom2, eon2);
        eon2.avm(false);
        this.MessageDelegator.abd(eon2);
    }

    private void aaa(eoi eoi2) {
        if (this instanceof crh) assert (false) : "SHOULD NOT HAPPEN HERE!";
        if (!this.awe(eoi2.dbz)) {
            return;
        }
        this.awf(eoi2.dbz);
    }

    public String bvv() {
        return this.gao;
    }

    public void aeo(String string) {
        this.gao = string;
    }

    public int[] ehk() {
        return this.qxs;
    }

    public void abe(int[] nArray) {
        this.qxs = nArray;
    }

    public void aaa(eoj eoj2, int n, SFGUID sFGUID) {
        eok eok2 = (eok)this.MessageDelegator.aap(17410, sFGUID, eoj2.aej());
        this.MessageDelegator.aab(eoj2, eok2);
        eok2.afsc = n;
        eok2.jmx = this.gwz();
        eok2.qvt = this.gww();
        eok2.gao = this.gao;
        eok2.gan = this.bvu();
        this.MessageDelegator.abd(eok2);
        this.aad(eoj2);
    }

    private void aad(eoj eoj2) {
        if (eoj2 == null || eoj2.hqo() != 1) {
            return;
        }
        SFGUID sFGUID = eoj2.kpx();
        if (sFGUID == null) {
            return;
        }
        gms gms2 = (gms)this.MessageDelegator.aap(10253, this.getGUID(), sFGUID);
        gms2.bai(SFSkillConstants.vyf);
        gms2.baj(this.getResourceType());
        this.MessageDelegator.abd(gms2);
    }

    public void aaa(eoo eoo2, int n, SFGUID sFGUID) {
        eop eop2 = (eop)this.MessageDelegator.aap(17425, sFGUID, eoo2.aej());
        this.MessageDelegator.aab(eoo2, eop2);
        eop2.afsc = n;
        eop2.jmx = this.gwz();
        eop2.qvt = this.gww();
        eop2.gao = this.gao;
        eop2.gan = this.bvu();
        this.MessageDelegator.abd(eop2);
    }

    public void aaa(eos eos2, int n, SFGUID sFGUID) {
        eot eot2 = (eot)this.MessageDelegator.aap(17434, sFGUID, eos2.aej());
        this.MessageDelegator.aab(eos2, eot2);
        eot2.afsc = n;
        eot2.jmx = this.gwz();
        eot2.qvt = this.gww();
        eot2.gao = this.gao;
        eot2.gan = this.bvu();
        this.MessageDelegator.abd(eot2);
    }

    public void gxe() {
        this.gwm();
    }

    public void bhy(int n) {
        assert (false);
    }

    public int abt(SFGUID sFGUID, int n) {
        assert (false);
        return -1;
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 == null) {
                nhv.aav(5, "SFBindStoneServer", "handleFloatAttributeBelowMin() LastEventOccured is null - self-healing.");
                this.fbp();
                afu2.aak(10.0f);
                return;
            }
            if (this.nfv != null) {
                this.fbp();
                afu2.aak(10.0f);
                return;
            }
            if (bsc2.hjk == null) {
                this.fbp();
                afu2.aak(10.0f);
                return;
            }
            this.nfw = bsc2;
            if (SFGamelogicInfo.sby().adz(bsc2.hjl, SFResourceConstants.ucn)) {
                this.fbp();
                afu2.aak(10.0f);
                return;
            }
            this.nfv = net.bmt(bsc2.hjk);
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), this.nfv);
            this.MessageDelegator.abd(ery2);
            return;
        }
        super.aaf(afu2);
    }

    private void aaa(erz erz2) {
        if (erz2.bas()) {
            // empty if block
        }
        if (this.qxp != null) {
            this.qxp.aad(this);
        }
        this.nfv = null;
    }

    private void aad(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void fbp() {
        afm afm2 = this.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFBindStoneServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFBindStoneServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
    }

    public void aaa(bss bss2) {
        this.qxq.aaa(bss2);
    }

    public void aab(bss bss2) {
        this.qxq.aab(bss2);
    }
}

