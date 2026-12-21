// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class cxi
extends cxj
implements cdu {
    private final boolean shn = false;
    public static final double sho = 1800.0;
    public static final float shp = 1.25f;
    public static final int shq = -2;
    public static final double shr = 1800.0;
    private dea shs;
    private ckg shj;
    private SFVector3 sht;
    private nir shu;
    private SFVector3 shv;
    private nir shw;
    private SFVector3 shx;
    private ccp shy;
    private mhp shz = null;
    private gcs sia = null;
    private cxb sib = null;
    private boolean sic = false;
    private SFGUID sid = null;
    private double sie = -1.0;
    private double sif = 0.0;
    private boolean cgzn = false;
    private boolean sig = false;
    private boolean sih = false;
    private static final SFVector3 sii = new SFVector3(0.0, -1.0, 0.0);
    private static final float sij = 500.0f;
    private float sik;
    private float sil;
    private double sim;
    SFListItemTree sin = SFGamelogicInfo.sby();

    public void btw(boolean bl) {
        this.cgzn = bl;
    }

    public boolean gjz() {
        return this.cgzn;
    }

    public void aaa(cxb cxb2) {
        this.sib = cxb2;
    }

    public cxi() {
        this.setObjectType(157);
    }

    public SFVector3 getStartPosition() {
        return this.sht;
    }

    public void setStartPosition(SFVector3 sFVector3) {
        this.sht = sFVector3;
    }

    public nir hnv() {
        return this.shu;
    }

    public void aau(nir nir2) {
        this.shu = nir2;
    }

    public SFVector3 getEndPosition() {
        return this.shv;
    }

    public void setEndPosition(SFVector3 sFVector3) {
        this.shv = sFVector3;
    }

    public nir hnw() {
        return this.shw;
    }

    public void aav(nir nir2) {
        this.shw = nir2;
    }

    public dea hnx() {
        return this.shs;
    }

    public void aaa(dea dea2) {
        this.shs = dea2;
    }

    public void aaa(ccp ccp2) {
        this.shy = ccp2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 6152: {
                this.aaa((gol)sFMessageBase);
                break;
            }
            case 5634: {
                this.aaa((gdr)sFMessageBase);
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

    @Override
    public void initialize() {
        super.initialize();
        this.sif = this.MessageDelegator.fcs().TotalTime + 1800.0;
        this.sic = this.sin.adz(this.getResourceType(), SFResourceConstants.vfy);
        this.hag().fgb().akt(true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.sic && !this.cgzn && this.MessageDelegator.fcs().TotalTime > this.sif) {
            this.hny();
            return;
        }
        if (this.shz != null) {
            return;
        }
        if (sFGameTime.TotalTime >= this.sim && this.sig && !this.sih) {
            this.hnz();
        }
        if (this.shj != null) {
            this.shj.doTick(sFGameTime);
            if (this.shj.gdx()) {
                this.hnu();
                this.hoa();
                this.shj = null;
            }
        }
        if (this.sie > 0.0 && sFGameTime.TotalTime >= this.sie) {
            this.hob();
        }
    }

    @Override
    public void aaf(cej cej2) {
    }

    @Override
    public void aaa(cej cej2, int n) {
    }

    @Override
    public void aab(cej cej2, int n) {
    }

    @Override
    public void aag(cej cej2) {
        if (this.hag().fgb().fmm() && !this.sic) {
            this.hny();
        }
    }

    private void hny() {
        if (this.sid != null) {
            this.hod();
        }
        this.hag().fgb().fmj().fon();
        this.hoh();
        this.MessageDelegator.aoi(this.hag().getGUID());
        this.MessageDelegator.aoi(this.GUID);
    }

    public void aex(double d) {
        this.sim = d;
        this.giy();
    }

    @Override
    public void gwm() {
        super.gwm();
    }

    public void aar(float f, float f2) {
        this.sik = f;
        this.sil = f2;
    }

    private void giy() {
        SFVector3 sFVector3 = SFVector3.randomWithinCircle(this.sht, this.sil, this.sik);
        mhp mhp2 = (mhp)this.MessageDelegator.aae(2818);
        mhp2.bme(true);
        mhp2.bmf(false);
        mhp2.afs = this.GUID;
        mhp2.bkqx = 0;
        mhp2.dpn(2);
        mhp2.dpo(2);
        mhp2.afs(sFVector3);
        mhp2.agl(sii);
        mhp2.setLength(500.0f);
        this.MessageDelegator.aaa(mhp2);
        this.shz = mhp2;
    }

    private void handleLineContainmentResponse(mrn mrn2) {
        this.shv = this.aag(mrn2);
        if (this.shv == null) {
            this.shv = this.hoe();
        }
        if (this.sib != null) {
            this.sib.abf(this.shv);
        }
        this.sig = true;
    }

    private SFVector3 aag(mrn mrn2) {
        if (mrn2.aghs == null || mrn2.aghs.length == 0) {
            // empty if block
        }
        this.shz = null;
        if (mrn2.ResourceTypes == null) {
            return null;
        }
        if (mrn2.ResourceTypes.length <= 0) {
            return null;
        }
        if (mrn2.aghs == null) {
            return null;
        }
        int n = 0;
        float f = SFDarkfallConfig.bpki.y;
        for (int i = 0; i < mrn2.ResourceTypes.length; ++i) {
            if (!(mrn2.aghs[i].y > f) || this.sin.adz(mrn2.ResourceTypes[i], SFResourceConstants.ucs) || this.sin.adz(mrn2.ResourceTypes[i], SFResourceConstants.ucq) || this.sin.adz(mrn2.ResourceTypes[i], SFResourceConstants.ucr) || this.sin.adz(mrn2.ResourceTypes[i], SFResourceConstants.umm) || this.sin.adz(mrn2.ResourceTypes[i], SFResourceConstants.uco)) continue;
            n = i;
            f = mrn2.aghs[i].y;
        }
        if (!(this.sin.adz(mrn2.ResourceTypes[n], SFResourceConstants.ulj) || this.sin.adz(mrn2.ResourceTypes[n], SFResourceConstants.uni) || this.sin.adz(mrn2.ResourceTypes[n], SFResourceConstants.ulk))) {
            return null;
        }
        return mrn2.aghs[n];
    }

    private void hnz() {
        float f;
        this.sih = true;
        SFVector3 sFVector3 = SFVector3.midPoint(this.sht, this.shv);
        float f2 = this.sht.y >= this.shv.y ? ((f = this.sht.y - this.shv.y) > 0.5f ? this.sht.y + 0.25f : this.sht.y + 0.75f) : ((f = this.shv.y - this.sht.y) > 0.5f ? this.shv.y + 0.75f : this.shv.y + 0.25f);
        sFVector3 = new SFVector3(sFVector3.x, f2, sFVector3.z);
        f = 3.0f;
        double d = SFVector3.distance(this.sht, this.shv) / f;
        double d2 = this.MessageDelegator.fcs().TotalTime;
        this.shj = new ckg();
        this.shj.ams(true);
        this.shj.amt(false);
        this.shj.aad(this.gdz());
        this.shj.setMessageDelegator(this.MessageDelegator);
        this.shj.aeh(d);
        this.shj.adw(this.sht);
        this.shj.aan(this.shu);
        this.shj.adx(sFVector3);
        this.shj.ady(this.shv);
        this.shj.aao(this.shw);
        this.shj.setStartTime(d2 + 0.25);
        this.shj.initialize();
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.gdz().gbc().getGUID(), this.gdz().gbc().getGUID());
        gdl2.StartPosition = this.sht;
        gdl2.EndPosition = this.shv;
        gdl2.aivs = this.shu;
        gdl2.pqb = sFVector3;
        gdl2.aivt = this.shw;
        gdl2.Duration = d;
        gdl2.StartTime = d2;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.GUID, net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 3.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
    }

    private void hnu() {
        if (this.gdz() == null) {
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("se_pe_itemimpact1");
        gsk2.TargetObjectGUID = this.gwd();
        gsk2.TargetPosition = this.gdz().gaw();
        gsk2.IgnoreSubscriberGUID = null;
        this.MessageDelegator.abd(gsk2);
    }

    private void hoa() {
        if (this.sic) {
            this.sie = this.MessageDelegator.fcs().TotalTime + 1800.0;
        }
    }

    private void hob() {
        this.sie = -1.0;
        this.hoc();
    }

    private void hoc() {
        if (this.gdz() == null) {
            nhv.acz("SFStorageObjectDroppedItem", "startItemDropEffect() MeshObject is null. NOT starting impact effect.");
            return;
        }
        SFGUID sFGUID = net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID);
        gsk2.nhn = -2;
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("se_obelisk_chest_untouched");
        gsk2.TargetObjectGUID = this.gwd();
        gsk2.TargetPosition = this.gdz().gaw();
        gsk2.setDuration(-2.0);
        gsk2.ayt(true);
        gsk2.IgnoreSubscriberGUID = null;
        this.MessageDelegator.abd(gsk2);
    }

    private void aab(gse gse2) {
        this.sid = gse2.hjp;
    }

    private void hod() {
        if (this.sid == null) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfx);
        gsm2.ajtn = 1;
        gsm2.hjp = this.sid;
        this.MessageDelegator.abd(gsm2);
        this.sid = null;
    }

    private void aaa(gol gol2) {
        Object object;
        gom gom2 = (gom)this.MessageDelegator.aap(6153, this.GUID, gol2.aej());
        if (gol2.dcl <= 0) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.SourceObjectGUID == null) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.ajmt == null) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.ajmu <= 0) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        if (gol2.ajmu != SFResourceConstants.ucq && !this.sin.adz(gol2.ajmu, SFResourceConstants.vfy) && !ResourceTree.adz(gol2.ajmu, SFResourceConstants.ukc)) {
            this.MessageDelegator.abd(gom2);
            return;
        }
        ceo[] ceoArray = null;
        if (this.shy != null) {
            this.shy.ogr = ((cec)this.hag().fgb()).fqh();
            ceoArray = new ceo[]{this.shy};
        } else {
            ceoArray = ((cec)this.hag().fgb()).fqh();
        }
        if (ceoArray.length == 0) {
            this.hny();
            return;
        }
        if (this.sic) {
            object = (cdi)ceoArray[0].orf;
            this.aab(net.bmt(gol2.SourceObjectGUID), (cdi)object);
        }
        object = (fwg)this.MessageDelegator.aap(7974, this.GUID, gol2.SourceObjectGUID);
        ((fwg)object).gpb = gol2.SourceObjectGUID;
        ((fwg)object).yzv = ceoArray;
        this.MessageDelegator.abd((SFMessageBase)object);
        if (!this.sic) {
            this.hny();
        }
        String string = "";
        string = ceoArray[0].fld() > 1 ? this.aab((ccp)ceoArray[0]) : this.aaa(ceoArray[0]);
        String string2 = "INSERT INTO ground_item_log(CharacterID,Type,Items,Position)  values(" + gol2.SourceObjectGUID.getObjectSpaceGUID() + ",3," + ebq.aoj(string) + "," + ebq.aoj(this.getStartPosition().toString()) + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aab(SFGUID sFGUID, cdi cdi2) {
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.chy(4);
        gcs2.avt(sFGUID);
        gcs2.aeg(this.shv);
        gcs2.aai(cdi2.getResourceType());
        this.sia = gcs2;
        this.aae(cdi2.getGUID(), new int[]{4065});
    }

    private void aae(SFGUID sFGUID, int[] nArray) {
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, sFGUID);
        gdq2.aiwd = 2;
        gdq2.nok = nArray;
        this.MessageDelegator.abd(gdq2);
    }

    private void aaa(gdr gdr2) {
        afm[] afmArray = gdr2.caq;
        if (afmArray == null) {
            nhv.acz("SFStorageObjectDroppedItemServer", "handleObjectInfoAttributeResponse: Attributes null");
            this.hny();
            return;
        }
        afm afm2 = this.aab(4065, afmArray);
        if (afm2 == null) {
            nhv.acz("SFStorageObjectDroppedItemServer", "handleObjectInfoAttributeResponse: Obelisk GUID attribute null");
            this.hny();
            return;
        }
        SFGUID sFGUID = ((afw)afm2).aoo();
        this.sia.avr(sFGUID);
        this.MessageDelegator.abd(this.sia);
        this.sia = null;
        this.hny();
    }

    private afm aab(int n, afm[] afmArray) {
        int n2 = afmArray.length;
        for (int i = 0; i < n2; ++i) {
            if (afmArray[i] == null || afmArray[i].getType() != n) continue;
            return afmArray[i];
        }
        return null;
    }

    private String aab(ccp ccp2) {
        StringBuilder stringBuilder = new StringBuilder();
        cdi cdi2 = (cdi)ccp2.orf;
        stringBuilder.append(this.aci(cdi2));
        HashMap hashMap = new HashMap();
        for (ceo ceo2 : ccp2.ogr) {
            this.aaa(ceo2, hashMap);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            stringBuilder.append(",").append((String)entry.getKey()).append(":").append(entry.getValue());
        }
        return stringBuilder.toString();
    }

    private void aaa(ceo ceo2, Map map2) {
        cdi cdi2 = (cdi)ceo2.orf;
        if (cdi2.fnx() && ceo2 instanceof ccp) {
            ccp ccp2 = (ccp)ceo2;
            for (ceo ceo3 : ccp2.ogr) {
                this.aaa(ceo3, map2);
            }
        } else if (map2.containsKey(cdi2.getResourceName())) {
            map2.put(cdi2.getResourceName(), (Integer)map2.get(cdi2.getResourceName()) + cdi2.byd());
        } else {
            map2.put(cdi2.getResourceName(), cdi2.byd());
        }
    }

    private String aaa(ceo ceo2) {
        cdi cdi2 = (cdi)ceo2.orf;
        return this.acj(cdi2);
    }

    private String aci(cdi cdi2) {
        return cdi2.getResourceName() + ":" + cdi2.byd();
    }

    private String acj(cdi cdi2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(cdi2.getResourceName());
        stringBuilder.append(":");
        stringBuilder.append(cdi2.byd());
        afm[] afmArray = cdi2.foe();
        if (afmArray != null && afmArray.length > 0) {
            stringBuilder.append("(");
            StringBuilder stringBuilder2 = new StringBuilder();
            for (afm afm2 : cdi2.fof()) {
                if (stringBuilder2.length() != 0) {
                    stringBuilder2.append(",");
                }
                stringBuilder2.append(afm2.ani());
                stringBuilder2.append("|");
                stringBuilder2.append(afm2.anh());
                stringBuilder2.append("|");
                stringBuilder2.append(afm2.anl());
            }
            stringBuilder.append(stringBuilder2.toString());
            stringBuilder.append(")");
        }
        return stringBuilder.toString();
    }

    public SFVector3 hoe() {
        if (this.shx == null) {
            assert (false);
            return SFVector3.add(this.sht, new SFVector3(0.0f, -1.25f, 0.0f));
        }
        return this.shx;
    }

    public void aet(SFVector3 sFVector3) {
        this.shx = sFVector3;
    }
}

