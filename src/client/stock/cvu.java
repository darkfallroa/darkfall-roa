// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cvu
extends cvo
implements cgi {
    private static final int rxe = 1;
    private static final int rxf = 2;
    private static final int rxg = 1;
    private static final int rxh = 1000;
    private static final boolean rxi = true;
    private static final boolean rxj = false;
    private static final int rxk = 1000;
    private static final int rxl = 2000;
    private static final int rxm = 1;
    private static final double rxn = 2.0;
    private static final double rxo = 300.0;
    private cqp qxp = null;
    private bsm qxq = null;
    private cgi qxr = null;
    private czr qzm;
    private czs rxp;
    private boolean rxq = false;
    private boolean rxr = false;
    private boolean rxs = false;
    private int rxt = 1;
    private fqy rxu = null;
    private int rxv = 1;
    private cvz rxw = null;
    private Map rxx = ner.rzk();
    private Map rxy = ner.rzk();
    private cvx rxz = null;
    private SFGUID evk = null;
    private fsh rya = null;
    private cvw ryb = null;
    private SFVector3 euv = null;
    private int ryc;
    private czb ryd;
    private cwd rye;
    private int ryf = 1;
    private Map ryg = ner.rzk();
    private double ryh = -300.0;
    private double ryi = -2.0;
    private cvt ryj = null;
    private double fqg = 0.0;
    private static final int chyu = 5;
    private static final long chyv = 30000L;
    private SFGUID chyw = null;
    private int chyx = 0;
    private long chyy = 0L;

    public cvu() {
        super(true);
        this.qxq = new bsm(this);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hiw();
    }

    private void hiw() {
        for (cgf cgf2 : this.rxy.values()) {
            this.aab(cgf2);
        }
        if (this.ryb != null) {
            this.MessageDelegator.aoi(this.ryb.getGUID());
            this.ryb = null;
        }
    }

    public void aaa(cvt cvt2) {
        assert (!this.hjj());
        this.ryb = new cvw(this);
        this.ryb.setGUID(this.MessageDelegator.kbu());
        this.ryb.aba(cvt2.qzz);
        this.MessageDelegator.aaa(this.ryb);
        this.rxr = false;
        this.ryj = cvt2;
        afx afx2 = this.gvx().adi(2496);
        if (afx2 != null) {
            this.ryf = afx2.aop();
        }
        if (cvt2.rxa != null) {
            for (int i = 0; i < cvt2.rxa.length; ++i) {
                SFMessageBase sFMessageBase;
                Object object;
                if (!this.rxw.ado(this.getResourceType(), cvt2.rxa[i])) continue;
                if (cvt2.rxa[i] == SFResourceConstants.vdj) {
                    assert (this.rwn == null);
                    this.rwn = new cvq(this);
                    this.rwn.setGUID(this.MessageDelegator.kbu());
                    this.MessageDelegator.aaa(this.rwn);
                    this.fbo();
                    object = this.gvx().adi(1424);
                    int n = ((afx)object).aop();
                    ((afx)object).aet(n |= 1);
                    this.aaa(cvt2.rxa[i], (cgf)this.rwn);
                    this.ajp(false);
                    this.fbo();
                    continue;
                }
                object = afl.acb(this.gdz().getFileName());
                if (object == null) {
                    assert (false);
                    continue;
                }
                String string = this.rxw.adn(this.getResourceType(), cvt2.rxa[i]).hkc();
                afk afk2 = (afk)object.get(string);
                if (afk2 == null) {
                    assert (false);
                    continue;
                }
                SFVector3 sFVector3 = afk2.amy();
                nir nir2 = new nir(afk2.getRotation());
                SFVector3 sFVector32 = new SFVector3(this.gdz().gaw());
                nir nir3 = new nir(this.gdz().gay());
                sFVector32.add(nir3.akc(sFVector3));
                nir3.aco(nir2);
                int n = this.rxw.adn(this.getResourceType(), cvt2.rxa[i]).hkb();
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdr) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdy)) {
                    sFMessageBase = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
                    ((fpa)sFMessageBase).blt(1000 + i);
                    ((fpa)sFMessageBase).col(n);
                    ((fpa)sFMessageBase).aha(sFVector32);
                    ((fpa)sFMessageBase).abw(nir3);
                    ((fpa)sFMessageBase).aww(true);
                    ((fpa)sFMessageBase).bhj(this.getGUID());
                    this.MessageDelegator.abd(sFMessageBase);
                    continue;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vds)) {
                    sFMessageBase = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
                    ((gaa)sFMessageBase).blt(1000 + i);
                    ((gaa)sFMessageBase).cpw(n);
                    ((gaa)sFMessageBase).ahf(sFVector32);
                    ((gaa)sFMessageBase).aby(nir3);
                    ((gaa)sFMessageBase).axo(true);
                    ((gaa)sFMessageBase).bhy(this.getGUID());
                    this.MessageDelegator.abd(sFMessageBase);
                    continue;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.vdt)) {
                    sFMessageBase = (grt)this.MessageDelegator.aap(26113, this.getGUID(), net.bpbc);
                    ((grt)sFMessageBase).blt(1000 + i);
                    ((grt)sFMessageBase).ctj(n);
                    ((grt)sFMessageBase).ahk(sFVector32);
                    ((grt)sFMessageBase).acc(nir3);
                    ((grt)sFMessageBase).ayq(true);
                    ((grt)sFMessageBase).bip(this.getGUID());
                    this.MessageDelegator.abd(sFMessageBase);
                    continue;
                }
                if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.veb)) {
                    sFMessageBase = (hex)this.MessageDelegator.aap(20225, this.getGUID(), net.bpak);
                    ((hex)sFMessageBase).aws(SFGamelogicInfo.sby().dww(n) + ".xml");
                    ((hex)sFMessageBase).blt(1000 + i);
                    ((hex)sFMessageBase).azk(false);
                    ((hex)sFMessageBase).setPosition(sFVector32);
                    ((hex)sFMessageBase).setRotation(nir3);
                    ((hex)sFMessageBase).azk(false);
                    ((hex)sFMessageBase).avn(true);
                    ((hex)sFMessageBase).bgj(this.getGUID());
                    this.MessageDelegator.abd(sFMessageBase);
                    continue;
                }
                sFMessageBase = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
                ((eqj)sFMessageBase).blt(1000 + i);
                ((eqj)sFMessageBase).aai(this.rxw.adn(this.getResourceType(), cvt2.rxa[i]).hkb());
                ((eqj)sFMessageBase).setPosition(sFVector32);
                ((eqj)sFMessageBase).setRotation(nir3);
                ((eqj)sFMessageBase).avn(true);
                ((eqj)sFMessageBase).bgj(this.getGUID());
                this.MessageDelegator.abd(sFMessageBase);
            }
        }
        if (cvt2.rwx != null) {
            this.chyw = cvt2.rwx;
            this.chyx = 0;
            this.bsk(cvt2.rwx);
        }
    }

    private void bsk(SFGUID sFGUID) {
        if (this.gdz() == null) {
            nhv.aav(5, "SFHouseServer", "sendOwnerRegisterRequest() MeshObject == null");
            return;
        }
        frg frg2 = (frg)this.MessageDelegator.aap(23816, this.getGUID(), sFGUID);
        frg2.acom = true;
        frg2.eus = this.getGUID();
        frg2.eut = this.gdz().gav();
        frg2.euv = this.euv;
        frg2.ahzm = false;
        frg2.euw = this.getResourceType();
        frg2.blt(1000);
        this.MessageDelegator.abd(frg2);
    }

    private void aac(gxy gxy2) {
        if (gxy2.lpb() == 23816) {
            if (gxy2.lpc() == 1000) {
                nhv.aav(4, "SFHouseServer", "handleSystemMessageSendErrorMessage() Could not register the house with player who owns it");
                this.vju();
            } else {
                nhv.aav(4, "SFHouseServer", "handleSystemMessageSendErrorMessage() Could not register the house with a tenant");
            }
            return;
        }
        super.receiveMessage(gxy2);
    }

    private void vju() {
        if (this.chyw == null) {
            return;
        }
        if (this.chyx >= 5) {
            nhv.aav(4, "SFHouseServer", "scheduleOwnerRegisterRetry() Owner registration failed after 5 retries. Keeping persisted owner: " + String.valueOf(this.chyw));
            return;
        }
        ++this.chyx;
        this.chyy = System.currentTimeMillis() + 30000L;
    }

    private void aaa(frh frh2) {
        if (frh2.hqo() == 1000) {
            assert (this.ryj != null);
            if (frh2.agn != 1) {
                this.chyw = null;
                this.chyy = 0L;
                switch (frh2.agn) {
                    case 2: {
                        assert (false);
                        break;
                    }
                    case 3: {
                        assert (false);
                        break;
                    }
                    default: {
                        assert (false);
                        break;
                    }
                }
                return;
            }
            this.chyw = null;
            this.chyy = 0L;
            assert (this.rxz == null);
            this.rxz = new cvx();
            this.rxz.axm(frh2.mvx);
            this.rxz.aow(frh2.dqz);
            this.rxz.aox(frh2.dra);
            this.rxz.apg(true);
            if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
                this.aoh("Home of " + this.rxz.hjw() + " " + this.rxz.hjx());
            }
            if (this.ryj.rwy != null && this.ryj.rwy.length > 0) {
                for (int i = 0; i < this.ryj.rwy.length; ++i) {
                    frg frg2 = (frg)this.MessageDelegator.aap(23816, this.getGUID(), this.ryj.rwy[i]);
                    frg2.acom = false;
                    frg2.eus = this.getGUID();
                    frg2.eut = this.gdz().gav();
                    frg2.euv = this.euv;
                    frg2.ahzm = true;
                    frg2.euw = this.getResourceType();
                    frg2.blt(2000 + i);
                    this.MessageDelegator.abd(frg2);
                }
            }
        } else {
            assert (frh2.hqo() >= 2000);
            int n = frh2.hqo() - 2000;
            assert (n < this.ryj.rwy.length);
            cvx cvx2 = new cvx();
            cvx2.aow(frh2.dqz);
            cvx2.aox(frh2.dra);
            cvx2.axm(frh2.mvx);
            cvx2.apg(false);
            if (this.ryj.rxd != null) {
                int n2 = 0;
                for (SFGUID sFGUID : this.ryj.rwy) {
                    if (sFGUID.equals(frh2.mvx)) {
                        cvx2.apg(this.ryj.rxd[n2]);
                        break;
                    }
                    ++n2;
                }
            }
            this.ryg.put(frh2.mvx, cvx2);
        }
    }

    public void aab(cvt cvt2) {
        int n;
        assert (cvt2 != null);
        if (this.rxz != null) {
            cvt2.rwx = this.rxz.hjv();
        } else if (this.chyw != null) {
            cvt2.rwx = this.chyw;
        }
        if (!this.ryg.isEmpty()) {
            cvt2.rwy = new SFGUID[this.ryg.size()];
            cvt2.rxd = new boolean[this.ryg.size()];
            n = 0;
            for (Object object : this.ryg.values()) {
                cvt2.rwy[n] = ((cvx)object).hjv();
                cvt2.rxd[n] = ((cvx)object).hjz();
                ++n;
            }
        }
        if (!this.rxy.isEmpty()) {
            cvt2.rxa = new int[this.rxy.size()];
            n = 0;
            for (Object object : this.rxy.keySet()) {
                cvt2.rxa[n] = (Integer)object;
                ++n;
            }
        }
        if (this.ryb != null) {
            cvt2.qzz = this.ryb.hju();
        }
        cvt2.rwz = this.qzm.hxa();
        if (this.ryd != null) {
            cvt2.rxb = this.ryd.hvg();
        }
        if (this.rye != null) {
            cvt2.rxc = this.rye.hkk();
            this.hje();
        }
    }

    @Override
    public final bsh gwl() {
        return this.qxq;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.qxq.abe(sFGameTime);
        if (this.ryb != null) {
            this.ryb.doTick(sFGameTime);
        }
        if (this.chyw != null && this.chyy > 0L && System.currentTimeMillis() >= this.chyy) {
            this.chyy = 0L;
            this.bsk(this.chyw);
        }
    }

    private void hix() {
        if (this.rxz == null) {
            return;
        }
    }

    public int hiy() {
        assert (this.gwa().toLowerCase().endsWith("_base"));
        String string = this.gwa().toLowerCase();
        string.replace("_base", "");
        int n = SFGamelogicInfo.sby().arm(string);
        assert (n > 0);
        return n;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            switch (sFMessageBase.kor()) {
                case 23812: {
                    this.aaa((fqr)sFMessageBase);
                    break;
                }
                case 23814: {
                    this.aaa((fqy)sFMessageBase);
                    break;
                }
                case 7982: {
                    this.aaa((fxa)sFMessageBase);
                    break;
                }
                case 23818: {
                    this.aaa((fsh)sFMessageBase);
                    break;
                }
                case 4354: {
                    this.aaa((hbn)sFMessageBase);
                    break;
                }
                case 4357: {
                    this.aaa((hbt)sFMessageBase);
                    break;
                }
                case 18180: {
                    this.aab((ffd)sFMessageBase);
                    break;
                }
                case 19458: {
                    this.aaa((eqk)sFMessageBase);
                    break;
                }
                case 25346: {
                    this.aaa((fpb)sFMessageBase);
                    break;
                }
                case 25858: {
                    this.aaa((gab)sFMessageBase);
                    break;
                }
                case 26114: {
                    this.aaa((gru)sFMessageBase);
                    break;
                }
                case 20226: {
                    this.aaa((hey)sFMessageBase);
                    break;
                }
                case 23820: {
                    this.aaa((fsf)sFMessageBase);
                    break;
                }
                case 23822: {
                    this.aaa((fqv)sFMessageBase);
                    break;
                }
                case 23825: {
                    this.aaa((frn)sFMessageBase);
                    break;
                }
                case 23823: {
                    this.aaa((frp)sFMessageBase);
                    break;
                }
                case 23829: {
                    this.aaa((frx)sFMessageBase);
                    break;
                }
                case 23837: {
                    this.aaa((frt)sFMessageBase);
                    break;
                }
                case 23831: {
                    this.aaa((frz)sFMessageBase);
                    break;
                }
                case 23835: {
                    this.aaa((fsb)sFMessageBase);
                    break;
                }
                case 23841: {
                    this.aaa((fri)sFMessageBase);
                    break;
                }
                case 23843: {
                    this.aaa((frv)sFMessageBase);
                    break;
                }
                case 23847: {
                    this.aaa((frr)sFMessageBase);
                    break;
                }
                case 23817: {
                    this.aaa((frh)sFMessageBase);
                    break;
                }
                case 23845: {
                    this.aaa((fra)sFMessageBase);
                    break;
                }
                case 26632: {
                    this.aaa((gbr)sFMessageBase);
                    break;
                }
                case 8001: {
                    this.aaa((fxr)sFMessageBase);
                    break;
                }
                case 8003: {
                    this.aaa((fxf)sFMessageBase);
                    break;
                }
                case 11034: {
                    this.aac((gxy)sFMessageBase);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    private void aaa(fqr fqr2) {
        fqs fqs2 = (fqs)this.MessageDelegator.aap(23813, this.getGUID(), fqr2.aej());
        this.MessageDelegator.aab(fqr2, fqs2);
        fqs2.ahyt = this.hjc();
        this.MessageDelegator.abd(fqs2);
    }

    public boolean hiz() {
        return true;
    }

    protected void hja() {
        assert (this.hjb());
        if (this.rxz == null) {
            return;
        }
        fse fse2 = (fse)this.MessageDelegator.aap(23827, this.getGUID(), this.rxz.hjv());
        fse2.acko = this.getGUID();
        fse2.agoz = 1;
        this.MessageDelegator.abd(fse2);
        for (cvx cvx2 : this.ryg.values()) {
            fsd fsd2 = (fsd)this.MessageDelegator.aap(23828, this.getGUID(), cvx2.hjv());
            fsd2.agoz = 1;
            fsd2.acko = this.getGUID();
            fsd2.aibu = this.rxz.hjv();
            this.MessageDelegator.abd(fsd2);
        }
        this.ryg.clear();
        if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
            this.aoh("Former home of " + this.rxz.hjw() + " " + this.rxz.hjx());
        } else {
            this.aoh("House");
        }
        this.hip();
        this.hjg();
        this.rxz = null;
    }

    protected void aay(String string, String string2) {
        this.rxz.aow(string);
        this.rxz.aox(string2);
        if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
            this.aoh("Home of " + this.rxz.hjw() + " " + this.rxz.hjx());
        }
    }

    protected void aah(SFGUID sFGUID, String string, String string2) {
        fse fse2 = (fse)this.MessageDelegator.aap(23827, this.getGUID(), this.rxz.hjv());
        fse2.acko = this.getGUID();
        fse2.agoz = 2;
        this.MessageDelegator.abd(fse2);
        for (cvx cvx2 : this.ryg.values()) {
            if (cvx2.hjv().equals(sFGUID)) continue;
            fsd fsd2 = (fsd)this.MessageDelegator.aap(23828, this.getGUID(), cvx2.hjv());
            fsd2.agoz = 2;
            fsd2.acko = this.getGUID();
            fsd2.aibu = this.rxz.hjv();
            this.MessageDelegator.abd(fsd2);
        }
        this.ryg.clear();
        this.rxz.axm(sFGUID);
        this.rxz.aow(string);
        this.rxz.aox(string2);
        if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
            this.aoh("Home of " + this.rxz.hjw() + " " + this.rxz.hjx());
        }
    }

    protected boolean hjb() {
        return this.rxz != null;
    }

    protected boolean hjc() {
        if (this.rxz != null) {
            return false;
        }
        if (this.chyw != null) {
            return false;
        }
        if (this.rxr) {
            return false;
        }
        return !this.rxs;
    }

    protected boolean hjd() {
        if (this.rxz == null) {
            return false;
        }
        if (this.rxr) {
            return false;
        }
        return !this.rxs;
    }

    private void aaa(fqy fqy2) {
        if (!this.hjc()) {
            this.aaa(fqy2, 3);
            return;
        }
        this.rxr = true;
        assert (this.him() != null);
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), fqy2.mvx);
        fwz2.acom = true;
        fwz2.nhn = 1;
        fwz2.ResourceType = this.him().hiv();
        fwz2.gjm = 1;
        this.rxu = fqy2;
        this.MessageDelegator.abd(fwz2);
        ++this.rxt;
    }

    private void aaa(fxa fxa2) {
        if (fxa2.hqo() == 1) {
            this.aad(fxa2);
            return;
        }
        if (fxa2.hqo() == 2) {
            this.aac(fxa2);
            return;
        }
    }

    private void aaa(gbr gbr2) {
        for (cgf cgf2 : this.rxy.values()) {
            if (cgf2 instanceof cwd) {
                cgf2.receiveMessage(gbr2);
                continue;
            }
            if (!(cgf2 instanceof czb)) continue;
            cgf2.receiveMessage(gbr2);
        }
    }

    private void aaa(fxf fxf2) {
        fxg fxg2 = (fxg)this.MessageDelegator.aap(8004, this.GUID, fxf2.aej());
        fxg2.cph(fxf2.lel());
        fxg2.blt(fxf2.hqo());
        for (cgf cgf2 : this.rxy.values()) {
            if (cgf2 instanceof cwd) {
                fxg2.cpf(8);
                continue;
            }
            if (!(cgf2 instanceof czb)) continue;
            fxg2.cpf(16);
        }
        this.MessageDelegator.abd(fxg2);
    }

    private void aaa(fxr fxr2) {
        for (cgf cgf2 : this.rxy.values()) {
            if (cgf2 instanceof cwd) {
                cgf2.receiveMessage(fxr2);
                continue;
            }
            if (!(cgf2 instanceof czb)) continue;
            cgf2.receiveMessage(fxr2);
        }
    }

    private void aab(cgf cgf2) {
        int n;
        cgf cgf3;
        if (cgf2 instanceof cru) {
            this.aaa((cru)cgf2);
        } else if (cgf2 instanceof cvk) {
            this.aac((cvk)cgf2);
        } else if (cgf2 instanceof cwd) {
            this.aaa((cwd)cgf2);
        } else if (cgf2 instanceof cwx) {
            this.aaa((cwx)cgf2);
        } else if (cgf2 instanceof czb) {
            this.aaa((czb)cgf2);
        } else if (cgf2 instanceof cvq) {
            cgf3 = (cvq)cgf2;
            this.rwn = null;
            ((cvq)cgf3).remove();
            afx afx2 = this.gvx().adi(1424);
            n = afx2.aop();
            afx2.aet(n &= 0xFFFFFFFE);
        } else assert (false);
        if (cgf2 instanceof SFPhysicalObject) {
            cgf3 = (SFPhysicalObject)cgf2;
            int n2 = ((SFPhysicalObject)cgf3).getResourceType();
            if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vdy) && (n = cvx.bkj(n2)) > 0) {
                Object object;
                this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_MAX_TENANTS_CHANGED, new nmc(Integer.toString(this.ryf)), new nmc(Integer.toString(this.ryf - n)));
                this.ryf -= n;
                assert (this.ryf > 0);
                if (this.ryf <= 0) {
                    this.ryf = 1;
                    object = this.gvx().adi(2496);
                    if (object != null) {
                        this.ryf = ((afx)object).aop();
                    }
                }
                if (this.ryg.size() > this.ryf) {
                    object = this.ryg.keySet();
                    Iterator iterator = object.iterator();
                    while (this.ryg.size() > this.ryf) {
                        assert (iterator.hasNext());
                        cvx cvx2 = (cvx)this.ryg.remove(iterator.next());
                        assert (cvx2 != null);
                        fsd fsd2 = (fsd)this.MessageDelegator.aap(23828, this.getGUID(), cvx2.hjv());
                        fsd2.acko = this.getGUID();
                        fsd2.aibu = this.rxz.hjv();
                        fsd2.agoz = 4;
                        this.MessageDelegator.abd(fsd2);
                    }
                }
            }
        }
    }

    private void aaa(int n, cgf cgf2) {
        int n2;
        this.rxx.put(this.rxw.adn(this.getResourceType(), n).hkc(), n);
        this.rxy.put(n, cgf2);
        int n3 = this.rxw.adn(this.getResourceType(), n).hkb();
        assert (n3 > 0);
        if (SFGamelogicInfo.sby().adz(n3, SFResourceConstants.vdy) && (n2 = cvx.bkj(n3)) > 0) {
            this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_MAX_TENANTS_CHANGED, new nmc(Integer.toString(this.ryf)), new nmc(Integer.toString(this.ryf + n2)));
            this.ryf += n2;
        }
    }

    private void aac(fxa fxa2) {
        Object object;
        int n;
        Object object2;
        assert (this.rya != null);
        if (this.rya == null) {
            nhv.aav(5, "SFHouseServer", "handleBuildableRemoval Upgrade request == null!");
            return;
        }
        if (!fxa2.aikt) {
            this.aaa(this.rya, 1);
            return;
        }
        if (this.rxx.containsKey(this.rxw.adn(this.getResourceType(), this.ryc).hkc())) {
            object2 = (Integer)this.rxx.remove(this.rxw.adn(this.getResourceType(), this.ryc).hkc());
            assert (object2 != null);
            n = (Integer)object2;
            assert (this.rxy.containsKey(n));
            object = (cgf)this.rxy.remove(n);
            assert (object != null);
            this.bki(n);
            this.aab((cgf)object);
        }
        if (this.ryc == SFResourceConstants.vdj) {
            assert (this.rwn == null);
            this.rwn = new cvq(this);
            this.rwn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.rwn);
            this.fbo();
            object2 = this.gvx().adi(1424);
            n = ((afx)object2).aop();
            ((afx)object2).aet(n |= 1);
            this.aaa(this.ryc, (cgf)this.rwn);
            this.aaa(this.rya, 8);
            this.ajp(false);
            this.fbo();
            return;
        }
        object2 = afl.acb(this.gdz().getFileName());
        if (object2 == null) {
            assert (false);
            return;
        }
        String string = this.rxw.adn(this.getResourceType(), this.ryc).hkc();
        object = (afk)object2.get(string);
        if (object == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector3 = ((afk)object).amy();
        nir nir2 = new nir(((afk)object).getRotation());
        SFVector3 sFVector32 = new SFVector3(this.gdz().gaw());
        nir nir3 = new nir(this.gdz().gay());
        sFVector32.add(nir3.akc(sFVector3));
        nir3.aco(nir2);
        int n2 = this.rxw.adn(this.getResourceType(), this.ryc).hkb();
        if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vdr) || SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vdy)) {
            fpa fpa2 = (fpa)this.MessageDelegator.aap(25345, this.getGUID(), net.bpaz);
            fpa2.blt(1);
            fpa2.col(n2);
            fpa2.aha(sFVector32);
            fpa2.abw(nir3);
            fpa2.aww(true);
            fpa2.bhj(this.getGUID());
            this.MessageDelegator.abd(fpa2);
        } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vds)) {
            gaa gaa2 = (gaa)this.MessageDelegator.aap(25857, this.getGUID(), net.bpbb);
            gaa2.blt(1);
            gaa2.cpw(n2);
            gaa2.ahf(sFVector32);
            gaa2.aby(nir3);
            gaa2.axo(true);
            gaa2.bhy(this.getGUID());
            this.MessageDelegator.abd(gaa2);
        } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.vdt)) {
            grt grt2 = (grt)this.MessageDelegator.aap(26113, this.getGUID(), net.bpbc);
            grt2.blt(1);
            grt2.ctj(n2);
            grt2.ahk(sFVector32);
            grt2.acc(nir3);
            grt2.ayq(true);
            grt2.bip(this.getGUID());
            this.MessageDelegator.abd(grt2);
        } else if (SFGamelogicInfo.sby().adz(n2, SFResourceConstants.veb)) {
            hex hex2 = (hex)this.MessageDelegator.aap(20225, this.getGUID(), net.bpak);
            hex2.blt(1);
            hex2.aws(SFGamelogicInfo.sby().dww(n2) + ".xml");
            hex2.azk(false);
            hex2.setPosition(sFVector32);
            hex2.setRotation(nir3);
            hex2.azk(false);
            hex2.avn(true);
            hex2.bgj(this.getGUID());
            this.MessageDelegator.abd(hex2);
        } else {
            eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
            eqj2.blt(1);
            eqj2.aai(n2);
            eqj2.setPosition(sFVector32);
            eqj2.setRotation(nir3);
            eqj2.avn(true);
            eqj2.bgj(this.getGUID());
            this.MessageDelegator.abd(eqj2);
        }
    }

    private void bki(int n) {
        int n2 = n;
        int n3 = this.hjn().bkp(n);
        if (n3 > 0) {
            return;
        }
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.getGUID(), this.rxz.hjv());
        int[] nArray = new int[1];
        int[] nArray2 = new int[1];
        nArray[0] = n2;
        nArray2[0] = 1;
        fww2.ahtg = nArray2;
        fww2.ResourceTypes = nArray;
        this.MessageDelegator.abd(fww2);
    }

    private void aaa(eqk eqk2) {
        if (eqk2.hqo() == 1) {
            assert (eqk2.kra() != null);
            this.MessageDelegator.aaa(eqk2.kra());
            eqk2.kra().gxe();
            this.aaa(this.ryc, (cgf)eqk2.kra());
            this.aaa(this.rya, 8);
            eqk2.kra().bhq(SFSpecialEffectConstants.yga);
        } else {
            assert (eqk2.hqo() >= 1000);
            assert (this.ryj != null);
            int n = eqk2.hqo() - 1000;
            assert (n < this.ryj.rxa.length);
            this.MessageDelegator.aaa(eqk2.kra());
            eqk2.kra().gxe();
            this.aaa(this.ryj.rxa[n], (cgf)eqk2.kra());
        }
    }

    private void aaa(fpb fpb2) {
        if (fpb2.hqo() == 1) {
            assert (fpb2.lck() != null);
            this.MessageDelegator.aaa(fpb2.lck());
            fpb2.lck().gxe();
            this.aaa(this.ryc, (cgf)fpb2.lck());
            this.aaa(this.rya, 8);
            fpb2.lck().bhq(SFSpecialEffectConstants.yga);
        } else {
            assert (fpb2.hqo() >= 1000);
            assert (this.ryj != null);
            int n = fpb2.hqo() - 1000;
            assert (n < this.ryj.rxa.length);
            this.MessageDelegator.aaa(fpb2.lck());
            fpb2.lck().gxe();
            this.aaa(this.ryj.rxa[n], (cgf)fpb2.lck());
        }
    }

    private void aaa(gab gab2) {
        this.rye = gab2.lgm();
        if (gab2.hqo() == 1) {
            assert (gab2.lgm() != null);
            this.MessageDelegator.aaa(gab2.lgm());
            gab2.lgm().gxe();
            this.aaa(this.ryc, (cgf)gab2.lgm());
            this.aaa(this.rya, 8);
            gab2.lgm().bhq(SFSpecialEffectConstants.yga);
            gab2.lgm().aab(this);
            this.hje();
        } else {
            assert (gab2.hqo() >= 1000);
            assert (this.ryj != null);
            int n = gab2.hqo() - 1000;
            assert (n < this.ryj.rxa.length);
            this.MessageDelegator.aaa(gab2.lgm());
            gab2.lgm().gxe();
            gab2.lgm().aab(this);
            this.aaa(this.ryj.rxa[n], (cgf)gab2.lgm());
            this.rye.bkt(this.ryj.rxc);
            this.hjf();
        }
    }

    private void hje() {
        this.rye.hkh();
    }

    private void hjf() {
        assert (this.rye != null);
        this.rye.hki();
    }

    private void aaa(gru gru2) {
        if (gru2.hqo() == 1) {
            assert (gru2.lnd() != null);
            this.MessageDelegator.aaa(gru2.lnd());
            gru2.lnd().gxe();
            this.aaa(this.ryc, (cgf)gru2.lnd());
            this.aaa(this.rya, 8);
            gru2.lnd().bhq(SFSpecialEffectConstants.yga);
        } else {
            assert (gru2.hqo() >= 1000);
            assert (this.ryj != null);
            int n = gru2.hqo() - 1000;
            assert (n < this.ryj.rxa.length);
            this.MessageDelegator.aaa(gru2.lnd());
            gru2.lnd().gxe();
            this.aaa(this.ryj.rxa[n], (cgf)gru2.lnd());
        }
    }

    private void aaa(hey hey2) {
        this.ryd = hey2.lrh();
        if (hey2.hqo() == 1) {
            assert (hey2.lrh() != null);
            assert (hey2.lrh() == this.MessageDelegator.aad(hey2.lrh().getGUID()));
            hey2.lrh().gxe();
            this.aaa(this.ryc, (cgf)hey2.lrh());
            this.aaa(this.rya, 8);
            hey2.lrh().bhq(SFSpecialEffectConstants.yga);
            hey2.lrh().aab(this);
        } else {
            assert (hey2.hqo() >= 1000);
            assert (this.ryj != null);
            int n = hey2.hqo() - 1000;
            assert (n < this.ryj.rxa.length);
            assert (hey2.lrh() == this.MessageDelegator.aad(hey2.lrh().getGUID()));
            hey2.lrh().gxe();
            this.aaa(this.ryj.rxa[n], (cgf)hey2.lrh());
            hey2.lrh().aab(this);
            if (this.ryj.rxb != null) {
                this.ryd.aac(this.ryj.rxb);
            }
        }
    }

    private void aac(cvk cvk2) {
        assert (cvk2 != null);
        fpe fpe2 = (fpe)this.MessageDelegator.aap(25347, this.getGUID(), net.bpaz);
        fpe2.awx(true);
        fpe2.bhl(cvk2.getGUID());
        this.MessageDelegator.abd(fpe2);
        this.MessageDelegator.aoi(cvk2.getGUID());
    }

    private void aaa(cwd cwd2) {
        assert (cwd2 != null);
        gae gae2 = (gae)this.MessageDelegator.aap(25859, this.getGUID(), net.bpbb);
        gae2.axp(true);
        gae2.bia(cwd2.getGUID());
        this.MessageDelegator.abd(gae2);
        this.MessageDelegator.aoi(cwd2.getGUID());
    }

    private void aaa(cwx cwx2) {
        assert (cwx2 != null);
        gsc gsc2 = (gsc)this.MessageDelegator.aap(26115, this.getGUID(), net.bpbc);
        gsc2.ayr(true);
        gsc2.bir(cwx2.getGUID());
        this.MessageDelegator.abd(gsc2);
        this.MessageDelegator.aoi(cwx2.getGUID());
    }

    private void aaa(czb czb2) {
        assert (czb2 != null);
        hfd hfd2 = (hfd)this.MessageDelegator.aap(20227, this.getGUID(), net.bpak);
        hfd2.azl(true);
        hfd2.bjl(czb2.getGUID());
        this.MessageDelegator.abd(hfd2);
        this.MessageDelegator.aoi(czb2.getGUID());
    }

    private void aaa(cru cru2) {
        assert (cru2 != null);
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.avq(true);
        eqp2.awm(cru2.getGUID());
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(cru2.getGUID());
    }

    private void aad(fxa fxa2) {
        fqy fqy2 = this.rxu;
        if (fqy2 == null) {
            this.rxr = false;
            nhv.aav(5, "SFHouseServer", "handleInventoryResourceRemoveResponseMessage() Could not find HousePlayerClaimMessage: " + fxa2.hqo());
            assert (false);
            return;
        }
        this.rxu = null;
        if (!fxa2.aikt) {
            this.rxr = false;
            this.aaa(fqy2, 1);
            return;
        }
        assert (fxa2.gjm == 1);
        this.chyw = null;
        this.chyy = 0L;
        this.rxz = new cvx();
        this.rxz.aow(fqy2.dqz);
        this.rxz.aox(fqy2.dra);
        this.rxz.axm(fqy2.mvx);
        if (this.ryb != null) {
            this.ryb.hjr();
        }
        if (!this.hjj()) {
            this.rxr = false;
            this.aaa(fqy2, 5);
        } else {
            assert (this.rxp != null);
            if (this.rxp != null) {
                this.rxp.aaa(fqy2, this);
            }
        }
    }

    public void aaa(fri fri2) {
        frj frj2 = (frj)this.MessageDelegator.aap(23842, this.getGUID(), fri2.aej());
        this.MessageDelegator.aab(fri2, frj2);
        if (!this.hjd()) {
            frj2.agn = 2;
            this.MessageDelegator.abd(frj2);
            return;
        }
        assert (this.rxz != null);
        if (!this.rxz.hjv().equals(fri2.ahzr)) {
            frj2.agn = 3;
            this.MessageDelegator.abd(frj2);
            return;
        }
        if (this.rxz.hjv().equals(fri2.ahzs)) {
            this.aay(fri2.ahzt, fri2.ahzu);
            return;
        }
        this.aah(fri2.ahzs, fri2.ahzt, fri2.ahzu);
        frj2.agn = 5;
        frj2.eus = this.getGUID();
        frj2.eut = this.gdz().gav();
        frj2.euw = this.getResourceType();
        frj2.euv = this.euv;
        this.MessageDelegator.abd(frj2);
    }

    public void aab(fqy fqy2) {
        assert (!this.hjj());
        this.rxr = false;
        this.rxz = new cvx();
        this.rxz.aow(fqy2.dqz);
        this.rxz.aox(fqy2.dra);
        this.rxz.axm(fqy2.mvx);
        this.aaa(fqy2, 5);
        this.ryb = new cvw(this);
        this.ryb.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ryb);
    }

    private void aaa(fqy fqy2, int n) {
        fqz fqz2 = (fqz)this.MessageDelegator.aap(23815, this.getGUID(), fqy2.aej());
        this.MessageDelegator.aab(fqy2, fqz2);
        fqz2.agn = n;
        fqz2.ahzc = this.him().hiv();
        fqz2.eus = this.getGUID();
        if (this.gdz() != null) {
            fqz2.eut = this.gdz().gav();
        }
        fqz2.euv = this.euv;
        fqz2.euw = this.getResourceType();
        this.MessageDelegator.abd(fqz2);
        if (n == 5) {
            afx afx2 = this.gvx().adi(2496);
            if (afx2 != null) {
                this.ryf = afx2.aop();
            }
            if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
                this.aoh("Home of " + this.rxz.hjw() + " " + this.rxz.hjx());
            }
        }
    }

    public cqp gxa() {
        return this.qxp;
    }

    public void aaa(cqp cqp2) {
        this.qxp = cqp2;
    }

    private void hjg() {
        if (this.rxx != null) {
            this.rxx.clear();
        }
        for (cgf cgf2 : this.rxy.values()) {
            this.aab(cgf2);
        }
        if (this.rxy != null) {
            this.rxy.clear();
        }
    }

    private void hip() {
        cgf cgf2 = (cgf)this.rxy.remove(SFResourceConstants.vdj);
        if (cgf2 != null) {
            assert (cgf2 instanceof cvq);
            if (cgf2 instanceof cvq) {
                Integer n = (Integer)this.rxx.remove(this.rxw.adn(this.getResourceType(), SFResourceConstants.vdj).hkc());
                assert (n != null);
                this.aab(cgf2);
                this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_DOOR_DESTROYED, new nlg[]{null});
            }
        }
    }

    @Override
    public void aaf(afu afu2) {
        if (afu2.getType() == 352) {
            bsc bsc2 = (bsc)this.qxq.exz();
            if (bsc2 != null) {
                this.qxq.aaa(5, bsc2);
            }
            if (this.qxp != null) {
                this.qxp.aad(this);
            }
        }
        super.aaf(afu2);
        this.fbo();
        this.ajp(true);
        this.hip();
    }

    @Override
    public void aad(afu afu2, float f) {
        super.aad(afu2, f);
        if (this.qxp != null) {
            this.qxp.aaa(this, afu2);
        }
        if (afu2.getType() == 352 && f > afu2.aom()) {
            double d;
            bse bse2 = this.qxq.exz();
            if (bse2 != null && bse2 instanceof bsc) {
                bsc bsc2 = (bsc)bse2;
                if (bsc2.hjk != null) {
                    float f2 = afu2.aom() - f;
                    SFGUID sFGUID = net.bmt(bsc2.hjk);
                    if (!this.axk(sFGUID) && !this.axi(sFGUID)) {
                        emb emb2 = (emb)this.MessageDelegator.aap(23303, this.getGUID(), sFGUID);
                        emb2.Magnitude = f2;
                        this.MessageDelegator.abd(emb2);
                    }
                }
            }
            this.ryh = d = this.MessageDelegator.fcs().TotalTime;
            if (this.ryi + 2.0 > d) {
                return;
            }
            this.ryi = d;
            this.hjh();
        }
    }

    private void hjh() {
        this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_BEING_ATTACKED, new nlg[]{null});
    }

    @Override
    public void gwm() {
        super.gwm();
        if (!this.hjj()) {
            this.fcd();
        }
    }

    private void fcd() {
        assert (this.gdz() != null);
        if (this.gdz() == null) {
            return;
        }
        Map map2 = afl.acb(this.gdz().getFileName());
        if (map2 == null) {
            assert (false);
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Player_Spawn_Location");
        if (afk2 == null) {
            assert (false);
        } else {
            SFVector3 sFVector3 = new SFVector3(this.gdz().gaw());
            nir nir2 = new nir(this.gdz().gay());
            sFVector3.add(nir2.akc(afk2.amy()));
            this.euv = sFVector3;
        }
    }

    public void gxe() {
        this.gwm();
        this.ajp(true);
    }

    public cgi gxd() {
        return this.qxr;
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    private boolean axi(SFGUID sFGUID) {
        if (this.rxz == null) {
            return false;
        }
        return this.rxz.hjv().equals(sFGUID);
    }

    private void aaa(fsh fsh2) {
        boolean bl;
        boolean bl2 = bl = fsh2.aibz == SFResourceConstants.vdj;
        if (!(this.axi(fsh2.mvx) || bl && this.axk(fsh2.mvx))) {
            this.aaa(fsh2, 4);
            return;
        }
        if (this.rxs) {
            this.aaa(fsh2, 7);
            return;
        }
        if (bl && this.MessageDelegator.fcs().TotalTime - this.ryh < 300.0) {
            this.aaa(fsh2, 9);
            return;
        }
        int n = fsh2.aibz;
        if (this.rxw.bko(n)) {
            n = this.rxw.bkq(n);
        }
        if (!this.rxw.ado(this.getResourceType(), n)) {
            this.aaa(fsh2, 3);
            return;
        }
        if (this.rxy.containsKey(n)) {
            this.aaa(fsh2, 2);
            return;
        }
        List list = this.rxw.adm(this.getResourceType(), n);
        if (list != null && !list.isEmpty()) {
            for (Integer n2 : list) {
                if (this.rxy.containsKey(n2)) continue;
                this.aaa(fsh2, 5);
                return;
            }
        }
        this.rxs = true;
        this.rya = fsh2;
        this.ryc = n;
        if (this.rxx.containsKey(this.rxw.adn(this.getResourceType(), n).hkc())) {
            Integer n3 = (Integer)this.rxx.get(this.rxw.adn(this.getResourceType(), n).hkc());
            assert (n3 != null);
            boolean bl3 = false;
            int n4 = this.hjn().bkp(n3);
            if (n4 > 0) {
                bl3 = true;
            }
            this.aaa(fsh2, n, n3, bl3);
            return;
        }
        this.hji();
    }

    private void hji() {
        assert (this.rya != null);
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.rya.mvx);
        fwz2.acom = true;
        fwz2.nhn = 2;
        fwz2.ResourceType = this.rya.aibz;
        fwz2.gjm = 1;
        this.MessageDelegator.abd(fwz2);
    }

    private void aaa(fsh fsh2, int n, int n2, boolean bl) {
        double d = this.MessageDelegator.fcs().TotalTime + 60.0;
        String[] stringArray = SFConfirmationDialogConstants.mek;
        String string = null;
        string = bl ? "You are about to replace " + SFResourceConstants.brt(n2) + ". Are you sure you want to accept this? " + SFResourceConstants.brt(n2) + " will be lost." : "You are about to replace " + SFResourceConstants.brt(n2) + " with " + SFResourceConstants.brt(n) + ". Are you sure you want to accept this? " + SFResourceConstants.brt(n2) + " will be placed in your backpack.";
        bpy bpy2 = new bpy(this.GUID, d, string, stringArray);
        bpy2.Title = "";
        SFGUID sFGUID = net.aal(net.nlu, fsh2.dcl, fsh2.mvx.getObjectSpaceGUID());
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.aao(60.0);
    }

    private void aao(double d) {
        hbm hbm2 = (hbm)this.MessageDelegator.aap(4353, this.GUID, this.MessageDelegator.getGUID());
        hbm2.xsa = 1;
        hbm2.eer = this.GUID;
        hbm2.StartTime = 0.0;
        hbm2.shd = d;
        this.MessageDelegator.abd(hbm2);
    }

    private void aaa(fsh fsh2, int n) {
        fsi fsi2 = (fsi)this.MessageDelegator.aap(23819, this.getGUID(), fsh2.aej());
        this.MessageDelegator.aab(fsh2, fsi2);
        fsi2.agn = n;
        this.MessageDelegator.abd(fsi2);
        this.rya = null;
        this.rxs = false;
    }

    public final boolean hjj() {
        return this.rxq;
    }

    public final void ape(boolean bl) {
        this.rxq = bl;
    }

    public final czr hjk() {
        return this.qzm;
    }

    public final void aab(czr czr2) {
        this.qzm = czr2;
    }

    public final czs hjl() {
        return this.rxp;
    }

    public final void aaa(czs czs2) {
        this.rxp = czs2;
    }

    public final boolean hjm() {
        return this.rxr;
    }

    public final void apf(boolean bl) {
        this.rxr = bl;
    }

    public final cvz hjn() {
        return this.rxw;
    }

    public final void aaa(cvz cvz2) {
        this.rxw = cvz2;
        if (!this.hjj()) assert (this.rxw.bkn(this.getResourceType()));
    }

    private void aaa(hbn hbn2) {
        assert (this.evk == null);
        if (hbn2.evk == null) {
            return;
        }
        this.evk = hbn2.evk;
    }

    private void aaa(hbt hbt2) {
        assert (this.evk != null);
        if (hbt2.evk == null) {
            assert (false);
            return;
        }
        if (!this.evk.equals(hbt2.evk)) {
            assert (false);
            return;
        }
        if (this.rya == null) {
            return;
        }
        this.aaa(this.rya, 6);
        this.evk = null;
    }

    private void aab(ffd ffd2) {
        if (ffd2.ahcs == null) {
            return;
        }
        if (this.evk == null) {
            return;
        }
        if (this.rya == null) {
            return;
        }
        this.ags(this.evk);
        this.evk = null;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getHouseUpgradeButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    this.hji();
                    return;
                }
                case Decline: {
                    this.aaa(this.rya, 6);
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            this.aaa(this.rya, 6);
        } else {
            this.aaa(this.rya, 6);
        }
    }

    private void ags(SFGUID sFGUID) {
        assert (sFGUID != null);
        hbr hbr2 = (hbr)this.MessageDelegator.aap(4355, this.GUID, this.MessageDelegator.getGUID());
        hbr2.xsa = 1;
        hbr2.evk = sFGUID;
        hbr2.akgb = false;
        this.MessageDelegator.abd(hbr2);
    }

    private void aaa(fsf fsf2) {
        fsg fsg2 = (fsg)this.MessageDelegator.aap(23821, this.getGUID(), fsf2.aej());
        this.MessageDelegator.aab(fsf2, fsg2);
        int[] nArray = new int[this.rxy.size()];
        int n = 0;
        for (Integer n2 : this.rxy.keySet()) {
            nArray[n] = n2;
            ++n;
        }
        fsg2.aiby = nArray;
        this.MessageDelegator.abd(fsg2);
    }

    private void aaa(fqv fqv2) {
        if (this.rwn == null) {
            return;
        }
        if (!this.rwn.gvj()) {
            return;
        }
        this.rwn.gvk();
    }

    private void aaa(frn frn2) {
        if (this.ryb != null) {
            this.ryb.receiveMessage(frn2);
            return;
        }
        fro fro2 = (fro)this.MessageDelegator.aap(23826, this.getGUID(), frn2.aej());
        this.MessageDelegator.aab(frn2, fro2);
        fro2.aiad = 0;
        this.MessageDelegator.abd(fro2);
    }

    private void aaa(frp frp2) {
        if (this.ryb != null) {
            this.ryb.receiveMessage(frp2);
            return;
        }
        frq frq2 = (frq)this.MessageDelegator.aap(23824, this.getGUID(), frp2.aej());
        this.MessageDelegator.aab(frp2, frq2);
        frq2.agn = 4;
        frq2.Amount = 0;
        this.MessageDelegator.abd(frq2);
    }

    public boolean axj(SFGUID sFGUID) {
        return this.axk(sFGUID) || this.axi(sFGUID);
    }

    private void aaa(frx frx2) {
        fry fry2 = (fry)this.MessageDelegator.aap(23830, this.getGUID(), frx2.aej());
        this.MessageDelegator.aab(frx2, fry2);
        if (this.rxz == null) {
            this.MessageDelegator.abd(fry2);
            return;
        }
        fry2.aiay = this.rxz.hjw();
        fry2.aiaz = this.rxz.hjx();
        fry2.aial = this.rxz.hjv();
        if (this.ryg.isEmpty()) {
            this.MessageDelegator.abd(fry2);
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[this.ryg.size()];
        String[] stringArray = new String[this.ryg.size()];
        String[] stringArray2 = new String[this.ryg.size()];
        boolean[] blArray = new boolean[this.ryg.size()];
        int n = 0;
        for (cvx cvx2 : this.ryg.values()) {
            sFGUIDArray[n] = cvx2.hjv();
            stringArray[n] = cvx2.hjw();
            stringArray2[n] = cvx2.hjx();
            blArray[n] = cvx2.hjz();
            ++n;
        }
        fry2.aibb = stringArray;
        fry2.aibc = stringArray2;
        fry2.aiba = sFGUIDArray;
        fry2.aibd = blArray;
        this.MessageDelegator.abd(fry2);
    }

    private void aaa(frt frt2) {
        fru fru2 = (fru)this.MessageDelegator.aap(23838, this.getGUID(), frt2.aej());
        this.MessageDelegator.aab(frt2, fru2);
        fru2.aiaq = this.ryg.size();
        fru2.aiar = this.ryf;
        this.MessageDelegator.abd(fru2);
    }

    private void aaa(frz frz2) {
        fsa fsa2 = (fsa)this.MessageDelegator.aap(23832, this.getGUID(), frz2.aej());
        this.MessageDelegator.aab(frz2, fsa2);
        if (!this.hjb()) {
            fsa2.agn = 3;
            this.MessageDelegator.abd(fsa2);
            return;
        }
        if (this.ryg.size() >= this.ryf) {
            fsa2.agn = 2;
            this.MessageDelegator.abd(fsa2);
            return;
        }
        if (this.axk(frz2.aias)) {
            fsa2.agn = 4;
            this.MessageDelegator.abd(fsa2);
            return;
        }
        cvx cvx2 = new cvx();
        cvx2.aow(frz2.aibe);
        cvx2.aox(frz2.aibf);
        cvx2.axm(frz2.aias);
        this.aaa(cvx2);
        fsa2.agn = 1;
        fsa2.eus = this.getGUID();
        fsa2.eut = this.gdz().gav();
        fsa2.euv = this.euv;
        fsa2.euw = this.getResourceType();
        this.MessageDelegator.abd(fsa2);
    }

    private void aaa(cvx cvx2) {
        assert (this.rxz != null);
        this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_NEW_PLAYER_LIVING, new nmc(cvx2.hjw()), new nmc(cvx2.hjx()));
        this.ryg.put(cvx2.hjv(), cvx2);
    }

    protected void aar(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (this.rxz != null) {
            this.aad(this.rxz.hjv(), sFChatConstants$ChatNotificationType, nlgArray);
        }
        for (cvx cvx2 : this.ryg.values()) {
            this.aad(cvx2.hjv(), sFChatConstants$ChatNotificationType, nlgArray);
        }
    }

    protected void aad(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private boolean axk(SFGUID sFGUID) {
        return this.ryg.containsKey(sFGUID);
    }

    private final int hjo() {
        return this.ryg.size();
    }

    private void axl(SFGUID sFGUID) {
        assert (this.axk(sFGUID));
        cvx cvx2 = (cvx)this.ryg.remove(sFGUID);
        assert (cvx2 != null);
        this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_PLAYER_NO_LONGER_LIVING, new nmc(cvx2.hjw()), new nmc(cvx2.hjx()));
    }

    private void aaa(fsb fsb2) {
        fsc fsc2 = (fsc)this.MessageDelegator.aap(23836, this.getGUID(), fsb2.aej());
        this.MessageDelegator.aab(fsb2, fsc2);
        if (!this.axk(fsb2.aias)) {
            fsc2.agn = 1;
            this.MessageDelegator.abd(fsc2);
            return;
        }
        this.axl(fsb2.aias);
        fsc2.agn = 2;
        this.MessageDelegator.abd(fsc2);
    }

    private void aaa(frv frv2) {
        frw frw2 = (frw)this.MessageDelegator.aap(23844, this.getGUID(), frv2.aej());
        this.MessageDelegator.aab(frv2, frw2);
        if (!this.axk(frv2.aias)) {
            frw2.agn = 1;
            this.MessageDelegator.abd(frw2);
            return;
        }
        if (this.rxz == null) {
            frw2.agn = 2;
            this.MessageDelegator.abd(frw2);
            return;
        }
        if (!this.rxz.hjv().equals(frv2.aiat)) {
            frw2.agn = 2;
            this.MessageDelegator.abd(frw2);
            return;
        }
        cvx cvx2 = (cvx)this.ryg.remove(frv2.aias);
        assert (cvx2 != null);
        this.aar(SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_TENANT_KICKED, cvx2.hjy(), this.rxz.hjy());
        frw2.agn = 3;
        this.MessageDelegator.abd(frw2);
        fsd fsd2 = (fsd)this.MessageDelegator.aap(23828, this.getGUID(), cvx2.hjv());
        fsd2.acko = this.getGUID();
        fsd2.aibu = this.rxz.hjv();
        fsd2.agoz = 3;
        this.MessageDelegator.abd(fsd2);
    }

    private void aaa(frr frr2) {
        frs frs2 = (frs)this.MessageDelegator.aap(23848, this.getGUID(), frr2.aej());
        SFGUID sFGUID = frr2.ldn();
        SFGUID[] sFGUIDArray = frr2.ldo();
        if (sFGUID == null || sFGUIDArray == null) {
            frs2.cow(2);
            this.MessageDelegator.abd(frs2);
            return;
        }
        if (this.rxz == null || this.rxz.hjv() == null || !this.rxz.hjv().equals(sFGUID)) {
            frs2.cow(0);
            this.MessageDelegator.abd(frs2);
            return;
        }
        if (this.ryg.isEmpty()) {
            frs2.cow(3);
            this.MessageDelegator.abd(frs2);
            return;
        }
        for (cvx cvx2 : this.ryg.values()) {
            int n;
            boolean bl = cvx2.hjz();
            boolean bl2 = false;
            for (n = 0; n < sFGUIDArray.length; ++n) {
                boolean bl3;
                SFGUID sFGUID2 = sFGUIDArray[n];
                if (!cvx2.hjv().equals(sFGUID2)) continue;
                boolean bl4 = bl3 = !bl;
                if (bl3) {
                    cvx2.apg(true);
                    this.aad(sFGUID2, SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_GOT_BANK_ACCESS, new nlg[0]);
                }
                bl2 = true;
                break;
            }
            if (bl2 || (n = bl ? 1 : 0) == 0) continue;
            cvx2.apg(false);
            this.aad(cvx2.hjv(), SFChatConstants$ChatNotificationType.NOTIFICATION_HOUSE_LOST_BANK_ACCESS, new nlg[0]);
            if (this.rye == null || this.rye.hkj() == null) continue;
            nhv.aav(0, "SFHouseServer", "handleHouseTenantBankAccessRequestMessage() There is a bank object so try to close any active sessions.");
            this.rye.hkj().blj(cvx2.hjv().getObjectSpaceGUID());
        }
        frs2.cow(1);
        this.MessageDelegator.abd(frs2);
    }

    private void ajp(boolean bl) {
        aga aga2 = (aga)this.gvx().acx(352);
        if (aga2 != null) {
            if (bl) {
                aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
            } else {
                aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
            }
        }
    }

    private void fbo() {
        this.fbp();
        aga aga2 = (aga)this.gvx().acx(352);
        if (aga2 != null) {
            aga2.aoy();
        }
    }

    protected void fbp() {
        afm afm2 = this.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFHouseServer", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFHouseServer", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    public final cvx hjp() {
        return this.rxz;
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        if (cgf2 instanceof cwd) {
            switch (sFMessageBase.kor()) {
                case 25860: {
                    this.aaa((fzy)sFMessageBase, (cwd)cgf2);
                    return true;
                }
            }
        } else if (cgf2 instanceof czb) {
            switch (sFMessageBase.kor()) {
                case 20228: {
                    this.aaa((hfb)sFMessageBase, (czb)cgf2);
                    return true;
                }
            }
        }
        return false;
    }

    private void aaa(hfb hfb2, czb czb2) {
        hfc hfc2 = (hfc)this.MessageDelegator.aap(20229, this.getGUID(), hfb2.aej());
        this.MessageDelegator.aab(hfb2, hfc2);
        hfc2.nvs = this.axi(hfb2.dbz);
        hfc2.dbz = hfb2.dbz;
        this.MessageDelegator.abd(hfc2);
    }

    private void aaa(fzy fzy2, cwd cwd2) {
        fzz fzz2 = (fzz)this.MessageDelegator.aap(25861, cwd2.getGUID(), fzy2.aej());
        this.MessageDelegator.aab(fzy2, fzz2);
        fzz2.aiqe = SFResourceConstants.vem;
        fzz2.agly = false;
        fzz2.odh = null;
        if (cwd2.hkj() != null) {
            if (this.axi(fzy2.mvx)) {
                fzz2.agly = true;
                fzz2.odh = cwd2.hkj().getGUID();
            } else {
                cvx cvx2 = (cvx)this.ryg.get(fzy2.mvx);
                if (cvx2 != null) {
                    fzz2.agly = cvx2.hjz();
                    fzz2.odh = cwd2.hkj().getGUID();
                }
            }
        }
        this.MessageDelegator.abd(fzz2);
    }

    private void aaa(fra fra2) {
        frb frb2 = (frb)this.MessageDelegator.aap(23846, this.getGUID(), fra2.aej());
        this.MessageDelegator.aab(fra2, frb2);
        assert (fra2.mvx != null);
        if (this.axi(fra2.mvx)) {
            assert (this.rxz != null);
            for (cvx cvx2 : this.ryg.values()) {
                fsd fsd2 = (fsd)this.MessageDelegator.aap(23828, this.getGUID(), cvx2.hjv());
                fsd2.agoz = 2;
                fsd2.acko = this.getGUID();
                fsd2.aibu = this.rxz.hjv();
                this.MessageDelegator.abd(fsd2);
            }
            this.ryg.clear();
            if (this.rxz.hjw() != null && this.rxz.hjx() != null) {
                this.aoh("Former home of " + this.rxz.hjw() + " " + this.rxz.hjx());
            } else {
                this.aoh("House");
            }
            this.hip();
            this.rxz = null;
            frb2.agn = 2;
        } else if (this.axk(fra2.mvx)) {
            this.ryg.remove(fra2.mvx);
            frb2.agn = 3;
        } else {
            frb2.agn = 1;
        }
        this.MessageDelegator.abd(frb2);
    }

    @Override
    public void aac(afx afx2, int n) {
        if (afx2.getType() == 2496) {
            this.ryf = afx2.aop();
        }
        super.aac(afx2, n);
    }
}

