// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cho
extends cgf
implements cgj {
    public static final float pcx = 3.5f;
    public static final float pcy = 6.9f;
    public static final float ccpe = 20.0f;
    private final SFGamelogicActionHandler pcz;
    private SFGUID eiy = null;
    private SFGUID pda = null;
    private SFGUID pdb = null;
    private SFVector3 DeltaPos = null;
    private SFVector3 pdc = new SFVector3(0.0f, 0.0f, 0.0f);
    private SFVector3 StartDirection = new SFVector3(0.0f, 0.0f, 1.0f);
    private SFGUID[] pdd = null;
    private boolean pde = true;
    private chd pdf = null;
    private boolean pdg = false;
    private int pdh = 0;
    private int pdi = 0;
    SFGuiManagerDarkfall pdj;
    private boolean cffq = false;
    private double cfvr = 0.0;
    private static final double cgxs = 2.0;
    private double pdk;
    private boolean pdl;
    private SFGameTime pdm;
    nkj pdn;
    nkj pdo;
    nkj pdp;
    ngt pdq;

    public cho(SFGamelogicActionHandler sFGamelogicActionHandler) {
        this.pcz = sFGamelogicActionHandler;
    }

    public SFGUID fxb() {
        return this.eiy;
    }

    public void aip(SFGUID sFGUID) {
        assert (this.eiy == null);
        if (sFGUID == null) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"setPlayerObjectGUID() ObjectGUID is null.");
            return;
        }
        this.eiy = sFGUID;
    }

    public void aut(SFGUID sFGUID) {
        assert (this.eiy != null);
        if (sFGUID == null) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"replacePlayerObjectGUID() ObjectGUID is null.");
            return;
        }
        this.eiy = sFGUID;
    }

    public void auu(SFGUID sFGUID) {
        this.pda = sFGUID;
        if (SFDarkfallConfig.sah()) {
            if (SFDarkfallConfig.bpkz && SFDarkfallConfig.bpla) {
                this.pdd = new SFGUID[3];
                this.pdd[0] = this.pda;
                this.pdd[1] = this.fxf();
                this.pdd[2] = net.acu((SFGUID)this.pda, (int)7000);
            } else if (SFDarkfallConfig.bpkz) {
                this.pdd = null;
            } else if (SFDarkfallConfig.bpla) {
                this.pdd = new SFGUID[2];
                this.pdd[0] = this.pda;
                this.pdd[1] = this.fxf();
            }
        } else {
            this.pdd = new SFGUID[1];
            this.pdd[0] = this.pda;
        }
    }

    public void abu(SFVector3 sFVector3) {
        this.DeltaPos = sFVector3;
    }

    public void setStartDirection(SFVector3 sFVector3) {
        this.StartDirection = sFVector3;
    }

    public chd fxc() {
        return this.pdf;
    }

    public void initialize() {
        super.initialize();
        this.pdb = this.MessageDelegator.kbu();
        this.pdf = new chd();
        this.pdf.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa((SFObject)this.pdf);
    }

    public void aad(chs chs2) {
        if (this.pdf.dop() == null) {
            return;
        }
        if (chs2.pdx.equalsObjectSpace(this.pdf.dop())) {
            this.pdf.aaa(chs2);
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4632: {
                this.aaa((gqq)sFMessageBase);
                break;
            }
            case 6169: {
                this.pdf.receiveMessage(sFMessageBase);
                break;
            }
            case 6175: {
                this.pdf.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        LocalRayContact.receive(sFResponseBase);
        switch (sFResponseBase.roa()) {
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 517: {
                this.aaa((mtb)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void auv(SFGUID sFGUID) {
        this.abs(sFGUID, false);
    }

    public void abs(SFGUID sFGUID, boolean bl) {
        assert (this.eiy != null);
        ngt ngt2 = this.pdf.fvz();
        if (ddt.txx) {
            ngt2 = this.fxe();
        }
        if (ngt2 == null) {
            return;
        }
        if (ngt2.nla == null) {
            return;
        }
        if (ngt2.saj == null) {
            return;
        }
        if (ngt2.ResourceType <= 0) {
            return;
        }
        if (ngt2.Position == null) {
            return;
        }
        if (SFResourceConstants.efd((int)ngt2.ResourceType)) {
            if (ngt2.avy > 20.0f) {
                return;
            }
            grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
            grh2.SkillType = SFSkillConstants.vyf;
            grh2.ConfigType = 268;
            grh2.TargetObjectGUID = ngt2.nla;
            grh2.njt = ngt2.saj;
            grh2.TargetResourceType = ngt2.ResourceType;
            grh2.TargetPosition = ngt2.Position;
            grh2.xoi = true;
            this.aaa(grh2, sFGUID);
            return;
        }
        float f = 3.5f;
        if (this.pcz.qir().qhs()) {
            f = 6.9f;
        }
        if (ngt2.avy > f) {
            return;
        }
        if (bl && this.aaa(ngt2)) {
            return;
        }
        if (SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.uce)) {
            if (this.cffq) {
                double d = this.MessageDelegator.fcs().TotalTime - this.cfvr;
                if (SFDarkfallConfig.ckho || d < 2.0) {
                    return;
                }
                this.cffq = false;
            }
            this.cffq = true;
            this.cfvr = this.MessageDelegator.fcs().TotalTime;
            SFDarkfallConfig.ckhn = true;
            this.auw(sFGUID);
            return;
        }
        if (SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.ukc)) {
            grh grh3 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
            grh3.SkillType = SFSkillConstants.vyf;
            grh3.ConfigType = 268;
            grh3.TargetObjectGUID = ngt2.nla;
            grh3.njt = ngt2.saj;
            grh3.TargetResourceType = ngt2.ResourceType;
            grh3.TargetPosition = ngt2.Position;
            grh3.xoi = true;
            this.aaa(grh3, sFGUID);
            return;
        }
        int n = -1;
        if (SFResourceConstants.btj((int)ngt2.ResourceType) || SFResourceConstants.bti((int)ngt2.ResourceType) && !SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.utw)) {
            n = SFSkillConstants.weh;
        }
        if (n > 0) {
            grh grh4 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
            grh4.SkillType = n;
            grh4.ConfigType = 12;
            grh4.TargetObjectGUID = ngt2.nla;
            grh4.njt = ngt2.saj;
            grh4.TargetResourceType = ngt2.ResourceType;
            grh4.TargetPosition = ngt2.Position;
            this.MessageDelegator.abd((SFMessageBase)grh4);
            return;
        }
        cuv cuv2 = this.pcz.qis().qje();
        diu diu2 = this.wwm();
        if (cuv2 == null || diu2 == null || cuv2.hah().goy().gok() || SFResourceConstants.buu((int)ngt2.ResourceType)) {
            this.aaa(sFGUID, ngt2.saj, ngt2.nla, ngt2.ResourceType);
            return;
        }
        SFGUID sFGUID2 = ngt2.saj;
        SFGUID sFGUID3 = ngt2.nla;
        int n2 = ngt2.ResourceType;
        diu2.aaa((Runnable)new rkq(this, sFGUID, sFGUID2, sFGUID3, n2));
    }

    private diu wwm() {
        cuv cuv2 = this.pcz.qis().qje();
        if (cuv2 == null || !(cuv2.had() instanceof djd)) {
            return null;
        }
        return ((djd)cuv2.had()).xgm();
    }

    private void aaa(grh grh2, SFGUID sFGUID) {
        cnw cnw2 = this.pcz.qis().qje().hah().goy();
        if (cnw2.gok()) {
            this.MessageDelegator.abd((SFMessageBase)grh2);
            return;
        }
        grg grg2 = (grg)this.MessageDelegator.aap(4631, this.GUID, sFGUID);
        grg2.xbw = grh2;
        this.MessageDelegator.abd((SFMessageBase)grg2);
    }

    private boolean aaa(ngt ngt2) {
        if (!SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.ury) && !SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.urz)) {
            return false;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(ngt2.nla);
        if (!(sFObject instanceof cre)) {
            return false;
        }
        cre cre2 = (cre)sFObject;
        if (!rbv.bxk((boolean)cre2.wzd())) {
            return false;
        }
        cgk cgk2 = (cgk)this.MessageDelegator.kbw().kbs().aad(net.bpbq);
        if (cgk2 == null) {
            return false;
        }
        cgk2.unw();
        return true;
    }

    public void alv(boolean bl) {
        smt.cax((boolean)bl);
        this.ady(0.0);
        this.pdl = bl;
        this.pdq = this.pdf.fvz();
        if (bl) {
            if (this.pdj != null) {
                if (this.pdq != null) {
                    boolean bl2;
                    boolean bl3 = bl2 = SFResourceConstants.buz((int)this.pdq.ResourceType) && this.pdf.fwf();
                    if (bl2) {
                        if (SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.uci)) {
                            return;
                        }
                        this.ady(SFResourceConstants.btm((int)this.pdq.ResourceType));
                        if (this.pdk > 0.0) {
                            this.pdo = new nkj(this.pdm.TotalTime, 0.2);
                            return;
                        }
                    }
                }
                this.auw(this.eiy);
            }
        } else {
            boolean bl4;
            this.pdn = null;
            if (this.pdj != null) {
                this.pdj.aogf.setStartTime(0.0);
            }
            if (this.pdo != null) {
                this.pdo = null;
                if (this.pdq != null && !SFResourceConstants.btn((int)this.pdq.ResourceType)) {
                    this.auw(this.eiy);
                }
            }
            boolean bl5 = bl4 = this.pdq != null && SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.uce);
            if (!bl4) {
                this.bdv(SFSkillConstants.vyf);
            }
            this.bdv(SFSkillConstants.vzl);
        }
    }

    private void ady(double d) {
        this.pdk = d;
        if (this.pdj != null) {
            this.pdj.aogf.ady(this.pdk);
        }
    }

    private void bdv(int n) {
        assert (n > 0);
        grj grj2 = (grj)this.MessageDelegator.aap(4618, this.GUID, this.eiy);
        grj2.SkillType = n;
        grj2.ajry = false;
        grj2.ajrz = false;
        this.MessageDelegator.abd((SFMessageBase)grj2);
    }

    public void auw(SFGUID sFGUID) {
        cnw cnw2;
        if (SFDarkfallConfig.ckhn && this.MessageDelegator.fcs().TotalTime - this.cfvr > 2.0) {
            SFDarkfallConfig.ckhn = false;
        }
        ngt ngt2 = this.pdf.fvz();
        if (ddt.txx) {
            ngt2 = this.fxe();
        }
        if (ngt2 == null) {
            return;
        }
        if (ngt2.nla == null) {
            return;
        }
        if (ngt2.saj == null) {
            return;
        }
        if (ngt2.ResourceType <= 0) {
            return;
        }
        if (ngt2.Position == null) {
            return;
        }
        float f = 3.5f;
        if (this.pcz.qir().qhs()) {
            f = 6.9f;
        }
        if (ngt2.avy > f) {
            return;
        }
        if (SFResourceConstants.buq((int)ngt2.ResourceType)) {
            SFGuiManagerDarkfall.aoff.aogf.beo(true);
        }
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = SFSkillConstants.vyf;
        grh2.ConfigType = 268;
        grh2.TargetObjectGUID = ngt2.nla;
        grh2.njt = ngt2.saj;
        grh2.TargetResourceType = ngt2.ResourceType;
        grh2.TargetPosition = ngt2.Position;
        grh2.xoi = false;
        if (ngt2.ResourceType == aks.emy) {
            grh2.SkillType = SFSkillConstants.wig;
            this.MessageDelegator.abd((SFMessageBase)grh2);
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        if (sFGuiDarkfall.ansa != null && SFGamelogicInfo.sby().adz(grh2.TargetResourceType, SFResourceConstants.ulx)) {
            if (sFGuiDarkfall.ansa.mfm() && sFGuiDarkfall.ansa.orl()) {
                if (sFGuiDarkfall.ansa.bcq("This will close the currently open crafting window and cancel all items currently in the queue.")) {
                    sFGuiDarkfall.ansa.aaa(this, sFGUID);
                    return;
                }
            } else if (sFGuiDarkfall.ansa.mfm()) {
                sFGuiDarkfall.ansa.mxx();
            }
        }
        if (!(cnw2 = this.pcz.qis().qje().hah().goy()).gok() && SFResourceConstants.buu((int)ngt2.ResourceType)) {
            return;
        }
        this.aaa(grh2, sFGUID);
    }

    private void fxd() {
        ngt ngt2 = this.pdf.fvz();
        if (ngt2 == null) {
            return;
        }
        if (ngt2.nla == null) {
            return;
        }
        if (ngt2.saj == null) {
            return;
        }
        if (ngt2.ResourceType <= 0) {
            return;
        }
        if (ngt2.Position == null) {
            return;
        }
        float f = 3.5f;
        if (this.pcz.qir().qhs()) {
            f = 6.9f;
        }
        if (ngt2.avy > f) {
            return;
        }
        SFGamelogicInfo.TileRating tileRating = SFGamelogicInfo.TileRating.LAWLESS;
        int n = 0;
        boolean bl = false;
        SFDarkfallConstants.PvpFlag pvpFlag = SFDarkfallConstants.PvpFlag.red;
        for (afm afm2 : SFGuiManagerDarkfall.aoff.aogf.onm()) {
            if (afm2 instanceof afx) {
                if (afm2.getType() == 9843) {
                    tileRating = SFGamelogicInfo.TileRating.valueByOrdinal((int)((afx)afm2).aop());
                }
                if (afm2.getType() == 1296) {
                    n = ((afx)afm2).aop();
                }
                if (afm2.getType() != 11104) continue;
                pvpFlag = SFDarkfallConstants.PvpFlag.getFlag((int)((afx)afm2).aop());
                continue;
            }
            if (!(afm2 instanceof afs) || afm2.getType() != 1312) continue;
            bl = ((afs)afm2).aoa();
        }
        SFDarkfallConstants.PvpFlag pvpFlag2 = SFDarkfallConstants.PvpFlag.getFlag((int)SFGuiManagerDarkfall.aoff.aofz.obz());
        this.fxo();
    }

    public void alw(boolean bl) {
        this.pdl = bl;
    }

    private ngt fxe() {
        dxx dxx2 = (dxx)this.MessageDelegator;
        dxb dxb2 = dxx2.kdm();
        ngt ngt2 = new ngt();
        ngt2.GUID = dxb2.aady;
        ngt2.saj = dxb2.aady;
        ngt2.ResourceType = dxb2.drp;
        ngt2.Position = ((cjc)dxx2.kbs().aad(ngt2.saj)).gav();
        ngt2.avy = 1.0f;
        ngt2.nla = dxb2.aadx;
        return ngt2;
    }

    private SFGUID fxf() {
        dxu dxu2 = (dxu)((dxg)this.MessageDelegator).kbs();
        SFGUID sFGUID = net.acu((SFGUID)this.pda, (int)3);
        cjc cjc2 = (cjc)dxu2.kdf().aad(sFGUID);
        if (cjc2 == null) {
            return null;
        }
        return cjc2.gau();
    }

    private void aaa(gqq gqq2) {
        switch (gqq2.ailq) {
            case 1: {
                if (this.eiy == null) {
                    return;
                }
                this.auy(this.pcz.qis().qje().gdz().getGUID());
                break;
            }
            default: {
                nhv.aav((int)5, (String)"SFTargetingManager", (String)("handleSkillExtensionChangedMessage() Invalid changetype provided: " + gqq2.ailq));
                return;
            }
        }
    }

    void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3, int n) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (n > 0);
        gka gka2 = (gka)this.MessageDelegator.aap(4866, this.GUID, sFGUID);
        gka2.dho = sFGUID2;
        gka2.nla = sFGUID3;
        gka2.ResourceType = n;
        this.MessageDelegator.abd((SFMessageBase)gka2);
    }

    public void fxg() {
        if (this.pdd == null) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"addIgnoreGUIDs() ExcludeList is null.");
            return;
        }
        mms mms2 = (mms)this.MessageDelegator.aae(518);
        mms2.afs = this.GUID;
        mms2.ajnu = true;
        mms2.dhk = this.pdb;
        mms2.bmip = 8;
        mms2.eer = this.pda;
        mms2.pdd = this.pdd;
        this.MessageDelegator.aaa((mfr)mms2);
    }

    public void auy(SFGUID sFGUID) {
        assert (this.Initialized);
        this.fxl();
        this.auu(sFGUID);
        this.fxk();
    }

    public void auz(SFGUID sFGUID) {
        assert (this.Initialized);
        this.auu(sFGUID);
        this.fxk();
        SFGUID sFGUID2 = this.pcz.qis().qje().getGUID();
        this.pdf.aip(sFGUID2);
    }

    public SFGUID fvw() {
        assert (this.pdf != null);
        return this.pdf.dop();
    }

    public void fxh() {
        assert (this.Initialized);
        this.fxl();
        this.fxk();
    }

    public void fxi() {
        mms mms2 = (mms)this.MessageDelegator.aae(518);
        mms2.afs = this.GUID;
        mms2.ajnu = true;
        mms2.dhk = this.pdb;
        mms2.bmip = 16;
        mms2.eer = this.pda;
        mms2.pdd = this.pdd;
        this.MessageDelegator.aaa((mfr)mms2);
    }

    public void fxj() {
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = SFSkillConstants.wek;
        this.MessageDelegator.abd((SFMessageBase)grh2);
    }

    public void wwn() {
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.eiy);
        grh2.SkillType = SFSkillConstants.coqb;
        this.MessageDelegator.abd((SFMessageBase)grh2);
    }

    private void fxk() {
        cuv cuv2 = this.pcz.qis().qje();
        float f = cuq.aak((cuv)cuv2);
        mms mms2 = (mms)this.MessageDelegator.aae(518);
        mms2.afs = this.GUID;
        mms2.ajnu = true;
        mms2.dhk = this.pdb;
        mms2.bmip = 65;
        if (this.pdd != null && this.pdd.length > 0) {
            mms2.bmip |= 8;
        }
        mms2.bmiq = 0;
        mms2.bmis = 0;
        mms2.Length = f;
        mms2.pdd = this.pdd;
        mms2.StartDirection = this.StartDirection;
        mms2.bmit = true;
        if (this.pde) {
            mms2.bmir = 2;
            mms2.eer = net.bbr;
            mms2.DeltaPos = new SFVector3();
            mms2.pdc = new SFVector3();
        } else {
            mms2.bmir = 1;
            mms2.eer = this.pda;
            mms2.DeltaPos = this.DeltaPos;
            mms2.pdc = this.pdc;
            mms2.StartDirection = this.pdc;
        }
        this.MessageDelegator.aaa((mfr)mms2);
    }

    private void aaa(mtb mtb2) {
        cea cea2;
        int n;
        ngt[] ngtArray;
        if (mtb2.SourcePosition == null) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"handleLineSweepSensorResponse() SourcePosition is null.");
            return;
        }
        if (mtb2.bnfr == null) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"handleLineSweepSensorResponse() Hits array is null.");
            return;
        }
        if (mtb2.bnfr.length == 0) {
            this.pdf.fwa();
            return;
        }
        ngt[] ngtArray2 = mtb2.bnfr;
        int n2 = ngtArray2.length;
        for (int i = 0; i < n2; ++i) {
            ngtArray = ngtArray2[i];
            if (ngtArray.GUID == null) {
                nhv.aav((int)5, (String)"SFTargetingManager", (String)("handleLineSweepSensorResponse() SensorHit[" + i + "]: GUID is null."));
                return;
            }
            if (ngtArray.saj == null) {
                nhv.aav((int)5, (String)"SFTargetingManager", (String)("handleLineSweepSensorResponse() SensorHit[" + i + "]: OwnerGUID is null."));
                return;
            }
            if (ngtArray.ResourceType < 0) {
                return;
            }
            if (ngtArray.avy < 0.0f) {
                return;
            }
            if (ngtArray.Position == null) {
                return;
            }
            assert (!ngtArray.GUID.equals((Object)net.boys));
            if (!SFDarkfallConfig.sah() || ngtArray.GUID.getNodeID() == 1024 || ngtArray.GUID.equals((Object)net.boys) || ngtArray.saj.equals((Object)net.boys)) continue;
            ngtArray.GUID = ngtArray.saj = net.acv((SFGUID)ngtArray.saj, (int)1024);
        }
        if ((ngtArray2 = this.aaa(ngtArray2)).length == 0) {
            this.pdf.fwa();
            return;
        }
        ngt ngt2 = ngtArray2[0];
        cuv cuv2 = this.pcz.qis().qje();
        if (cuv2 != null && cuv2.hah().goy().goe()) {
            ngtArray = ngtArray2;
            n = ngtArray.length;
            for (int i = 0; i < n; ++i) {
                cea2 = ngtArray[i];
                cys cys2 = cuv2.hfm().dtp();
                if (cys2.gwd().equals((Object)cea2.GUID)) continue;
                ngt2 = cea2;
                break;
            }
        }
        int n3 = 0;
        if (cuv2 != null) {
            cdb cdb2;
            cdl cdl2 = cuv2.hag();
            if (cdl2 != null && (cdb2 = cdl2.fgb()) != null && (cea2 = cdb2.fmk()) != null) {
                n3 = cea2.aak(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
            }
            if (n3 <= 0 && cuv2.haf() != null && cuv2.haf().gdu > 0) {
                n3 = cuv2.haf().gdu;
            }
        }
        this.pdf.alu(this.acx(ngt2.ResourceType, n3));
        if (cuv2 != null && cuv2.haf().jbz()) {
            for (n = 0; n < ngtArray2.length; ++n) {
                if (this.bdw(ngtArray2[n].ResourceType)) continue;
                if (!this.acx(ngtArray2[n].ResourceType, cuv2.haf().gdu)) break;
                ngt2 = ngtArray2[n];
                break;
            }
        }
        n = 0;
        if (this.pdf.cwn() == null) {
            n = 1;
            this.pdf.aaa(ngt2, ngtArray2);
        } else if (this.pdf.cwn().equals((Object)ngt2.GUID)) {
            if (this.pdf.getResourceType() != ngt2.ResourceType) {
                n = 1;
                this.pdf.aaa(ngt2, ngtArray2);
            } else {
                this.pdf.aab(ngt2, ngtArray2);
            }
        } else {
            n = 1;
            this.pdf.aaa(ngt2, ngtArray2);
        }
        if (n != 0) {
            this.fxo();
        }
        if (this.pdl && !smt.isHeld()) {
            this.pdl = false;
        }
        if (n != 0 && this.pdl && (ngt2.ResourceType == SFResourceConstants.ucq || SFGamelogicInfo.sby().adz(ngt2.ResourceType, SFResourceConstants.ujx))) {
            this.auw(this.eiy);
        }
    }

    private ngt[] aaa(ngt[] ngtArray) {
        int n = 0;
        for (ngt ngt2 : ngtArray) {
            if (this.aab(ngt2)) continue;
            ++n;
        }
        if (n == ngtArray.length) {
            return ngtArray;
        }
        ngt[] ngtArray2 = new ngt[n];
        int n2 = 0;
        for (ngt ngt3 : ngtArray) {
            if (this.aab(ngt3)) continue;
            ngtArray2[n2++] = ngt3;
        }
        return ngtArray2;
    }

    private boolean aab(ngt ngt2) {
        int n;
        if (ngt2.saj.equals((Object)net.boys)) {
            return false;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(ngt2.saj);
        if (!(sFObject instanceof cjc)) {
            return false;
        }
        SFPhysicalObject sFPhysicalObject = ((cjc)sFObject).gbc();
        if (sFPhysicalObject instanceof ctn) {
            n = ((ctn)sFPhysicalObject).hah().goy().gnk();
        } else if (sFPhysicalObject instanceof czd) {
            n = ((czd)sFPhysicalObject).hvh();
        } else {
            return false;
        }
        return n == 3 || n == 4;
    }

    private void aaa(gog gog2) {
        this.pdf.receiveMessage((SFMessageBase)gog2);
    }

    private boolean acx(int n, int n2) {
        dnw dnw2 = null;
        if (n2 == SFResourceConstants.uqt || n2 == SFResourceConstants.uqu) {
            dnw2 = dho.byu(dho.are("tg_Mining"));
        } else if (n2 == SFResourceConstants.url || n2 == SFResourceConstants.uqv) {
            dnw2 = dho.byu(dho.are("tg_Logging"));
        } else if (n2 == SFResourceConstants.ura || n2 == SFResourceConstants.uqw) {
            dnw2 = dho.byu(dho.are("tg_Herb Gathering"));
        } else if (n2 == SFResourceConstants.uqr || n2 == SFResourceConstants.uqx) {
            dnw2 = dho.byu(dho.are("tg_Water"));
        }
        return dnw2 != null && dnw2.cbr(n);
    }

    private boolean bdw(int n) {
        return SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.ulv) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uti) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.umm) || SFGamelogicInfo.sby().adz(n, SFResourceConstants.uly);
    }

    private void aaa(mtm mtm2) {
        if (mtm2.kph() != 0) {
            nhv.aav((int)5, (String)"SFTargetingManager", (String)"handleSensorResponse() LineSweepSensor could not be created.");
        }
    }

    private void fxl() {
        mms mms2 = (mms)this.MessageDelegator.aae(518);
        mms2.afs = this.GUID;
        mms2.dhk = this.pdb;
        mms2.bmip = 2;
        mms2.eer = this.pde ? net.bbr : this.pda;
        mms2.DeltaPos = this.DeltaPos;
        mms2.pdc = this.pdc;
        this.MessageDelegator.aaa((mfr)mms2);
    }

    private void fxm() {
        this.pdn = new nkj(this.pdm.TotalTime, this.pdk);
        if (this.pdj != null) {
            this.pdj.aogf.setStartTime(this.pdm.TotalTime);
        }
    }

    private void fxn() {
        if (this.pdq != null && SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.uci)) {
            this.fxd();
            this.pdj.aogf.ady(5.0);
            this.pdj.aogf.setStartTime(this.pdm.TotalTime);
            return;
        }
    }

    public void fxo() {
        this.pdn = null;
        this.pdo = null;
        if (this.pdj != null) {
            this.pdj.aogf.setStartTime(0.0);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        LocalRayContact.tick();
        this.pdm = sFGameTime;
        if (this.pdj == null) {
            this.pdj = SFGuiManagerDarkfall.aoff;
        } else {
            this.pdj.aogf.doTick(this.pdm);
        }
        if (this.pdo != null && this.pdo.aip(this.pdm.TotalTime)) {
            this.pdo = null;
            this.fxm();
        }
        if (this.pdp != null && this.pdp.aip(this.pdm.TotalTime)) {
            this.pdp = null;
            this.fxn();
        }
        if (this.pdn != null && this.pdn.aip(this.pdm.TotalTime)) {
            this.pdn = null;
            this.pdj.aogf.setStartTime(0.0);
            if (this.pdq != null) {
                if (SFResourceConstants.btn((int)this.pdq.ResourceType)) {
                    if (SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.usa) || SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.usd)) {
                        this.auw(this.eiy);
                        return;
                    }
                    if (SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.ury) || SFGamelogicInfo.sby().adz(this.pdq.ResourceType, SFResourceConstants.urz)) {
                        this.auv(this.eiy);
                        return;
                    }
                    this.auw(this.eiy);
                } else {
                    this.auv(this.eiy);
                }
            }
        }
    }
}

