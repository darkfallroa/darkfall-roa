// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class duw
extends duz
implements bbj,
cgj {
    private int ResourceType = 0;
    private String zls = null;
    protected boolean zlt = false;
    protected SFVector3 Position = new SFVector3(0.0f, 0.0f, 0.0f);
    protected nir Rotation = new nir();
    protected boolean Visible = true;
    protected float Scale = 1.0f;
    protected SFPhysicalObject cza = null;
    protected float ypw = 0.0f;
    protected float ypx = 0.0f;
    protected boolean zlu = false;
    protected SFGUID zlv = null;
    protected double zlw = 0.0;
    protected SFGameTime CurrentTime = new SFGameTime(0.0, 0.0, 0, 0);
    protected dzb zlx = null;
    protected dza zly = null;
    protected boolean zlz = false;
    protected boolean rno = false;
    protected boolean zma = false;
    private final float zmb = Float.MAX_VALUE;
    private boolean zmc = false;
    private SFGUID PhysicsStateSensorGUID = null;
    private boolean zmd = false;
    private SFGUID pro = null;
    private boolean zme = false;
    private SFGUID prr = null;
    private boolean zmf = false;
    private boolean ppe = false;
    private boolean ppn = true;
    private SFGUID zmg = null;
    private boolean zmh = true;
    private boolean zmi = false;
    protected List zmj = null;
    private boolean zmk = false;
    private dux zml = new dux();
    private int drs = 0;
    private double zmm = 0.0;
    protected double zmn = 0.0;
    protected boolean zmo = false;
    private boolean zmp = false;
    private boolean zmq = false;
    private boolean zmr = false;
    private boolean zms = false;
    private final int zmt = 2;
    private int zmu = 0;
    private dvd zmv = new dvd();
    private boolean zmw = true;
    protected Map ppd = ner.rzk();

    public duw() {
        this.ObjectType = 5;
        this.zlx = new dzb(this);
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public void asu(boolean bl) {
        this.zlt = bl;
    }

    public SFPhysicalObject gbc() {
        return this.cza;
    }

    public void aaa(SFPhysicalObject sFPhysicalObject) {
        this.cza = sFPhysicalObject;
        if (this.cza == null) {
            this.ResourceType = 0;
            if (this.zmq) {
                return;
            }
        } else {
            this.ResourceType = this.cza.getResourceType();
        }
        if (this.zmh && this.Initialized && this.rno) {
            this.gbn();
        }
    }

    public String jra() {
        return this.zls;
    }

    public void asb(String string) {
        if (this.zls == null) {
            this.zls = string;
        } else {
            nhv.aav(4, "spenefett.gamelogic.framework.object.worldobject.SFWorldMeshObject", "setDefaultShader() : Defaultshader already set!");
        }
    }

    @Override
    public final boolean isReadyToRun() {
        return this.rno;
    }

    public final boolean jrb() {
        if (!this.zma) {
            return true;
        }
        return this.zmv.gfl();
    }

    @Override
    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public final SFVector3 jrc() {
        return this.Position;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        this.znf |= 4;
    }

    @Override
    public SFVector3 cob() {
        if (this.Rotation == null) {
            return null;
        }
        return this.Rotation.shq();
    }

    @Override
    public void aab(SFVector3 sFVector3) {
        if (this.Rotation == null) {
            this.Rotation = new nir(sFVector3);
        } else {
            this.Rotation.akb(sFVector3);
        }
        this.znf |= 8;
    }

    @Override
    public nir getRotation() {
        if (this.Rotation == null) {
            return null;
        }
        return new nir(this.Rotation);
    }

    @Override
    public void setRotation(nir nir2) {
        this.Rotation = nir2;
        this.znf |= 8;
    }

    public boolean isVisible() {
        return this.Visible;
    }

    public void setVisible(boolean bl) {
        this.Visible = bl;
        if (this.Initialized) {
            if (this.MessageDelegator != null) {
                mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
                mjb2.blu(this.GUID);
                mjb2.cqm(2);
                mjb2.ahm(this.ple);
                mjb2.setVisible(this.Visible);
                this.MessageDelegator.aaa(mjb2);
            } else {
                nhv.aav(5, "SFWorldMeshObject", "setVisible() MessageDelegator is null!");
            }
        }
    }

    public float getScale() {
        return this.Scale;
    }

    public void setScale(float f) {
        if (this.Scale != f) {
            this.Scale = f;
        }
    }

    public void apf(float f) {
        this.ypw = f;
    }

    public void apg(float f) {
        this.ypx = f;
    }

    public void asv(boolean bl) {
        this.zlu = bl;
    }

    public dza jrd() {
        return this.zly;
    }

    public void aaa(dza dza2) {
        this.zly = dza2;
    }

    public boolean jre() {
        return this.zlz;
    }

    public void asw(boolean bl) {
    }

    public void asx(boolean bl) {
        this.zma = bl;
    }

    public void asy(boolean bl) {
        this.zmc = bl;
    }

    public void bdq(SFGUID sFGUID) {
        this.PhysicsStateSensorGUID = sFGUID;
    }

    public void asz(boolean bl) {
        this.zmd = bl;
    }

    public void bdr(SFGUID sFGUID) {
        this.pro = sFGUID;
    }

    public void ata(boolean bl) {
        this.zme = bl;
    }

    public void bds(SFGUID sFGUID) {
        this.prr = sFGUID;
    }

    public void atb(boolean bl) {
        this.zmf = bl;
    }

    public boolean jrf() {
        return this.zmh;
    }

    public void atc(boolean bl) {
        this.zmh = bl;
    }

    public boolean jrg() {
        return this.zmi;
    }

    public void atd(boolean bl) {
        this.zmi = bl;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.zma && !this.zmv.gfp()) {
            assert (this.ServerObject);
            if (this.zmv.gfj() && this.zmv.gfl()) {
                this.Position = this.zmv.gfm();
                this.Rotation = this.zmv.gfn();
                this.zmv.anb(true);
                assert (!this.rno);
                this.rno = true;
                this.jrm();
            }
        }
        this.CurrentTime = sFGameTime;
        if (this.zms) {
            if (2 == this.zmu) {
                this.jrh();
                this.zms = false;
                this.zmu = 0;
                return;
            }
            ++this.zmu;
        }
        if (this.zmo && this.rno) {
            double d = this.CurrentTime.TotalTime - this.zmn;
            this.zmn = this.CurrentTime.TotalTime;
            this.aaw(8, false);
            this.zmo = false;
            this.znf = 0;
        }
        if (!this.znc && this.CurrentTime.TotalTime > this.zmm + 1.0) {
            this.zmm = this.CurrentTime.TotalTime;
            this.drs = 0;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            this.jrh();
            this.Initialized = true;
        }
    }

    private void jrh() {
        if (this.zmh) {
            if (this.ServerObject && (SFDarkfallConfig.sal() || SFDarkfallConfig.sah())) {
                if (this.zma) {
                    this.jrp();
                } else {
                    this.jro();
                }
            } else {
                this.jrn();
            }
        } else {
            this.rno = true;
            this.ple = null;
            this.zlx.initialize();
        }
    }

    @Override
    public void cleanUp() {
        if (this.GUID != null && !this.CleanedUp) {
            if (this.zlu && this.zlv != null) {
                this.jrk();
            }
            if (this.znc && this.psc != null) {
                this.gfb();
            }
            if (this.zmc && this.PhysicsStateSensorGUID != null) {
                this.removePhysicsStateSensor();
            }
            if (this.zmd && this.pro != null) {
                this.gev();
            }
            if (this.zmh) {
                this.sendObjectRemoveRequest();
            }
            if (this.zlx != null) {
                this.zlx.cleanUp();
            }
            if (this.zmv.getGUID() != null) {
                this.MessageDelegator.aoi(this.zmv.getGUID());
            }
        }
        super.cleanUp();
    }

    protected void sendObjectRemoveRequest() {
        mjc mjc2 = (mjc)this.MessageDelegator.aae(1026);
        mjc2.blu(this.GUID);
        mjc2.cqn(mjc.aiuy);
        mjc2.ahm(this.ple);
        this.MessageDelegator.aaa(mjc2);
        this.zmq = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        assert (this.Initialized) : "Cannot receive Messages before Object is initialized! \n\n Message = " + String.valueOf(sFMessageBase) + "\n\n";
        if (!this.rno) {
            if (this.zmj == null) {
                this.zmj = ner.rzj();
            }
            this.zmj.add(sFMessageBase);
            return;
        }
        switch (sFMessageBase.kor()) {
            case 774: {
                this.aaa((gnh)sFMessageBase);
                break;
            }
            case 1025: {
                this.aaa((gda)sFMessageBase);
                break;
            }
            case 1029: {
                this.aaa((gdf)sFMessageBase);
                break;
            }
            case 1028: {
                this.aaa((gde)sFMessageBase);
                break;
            }
            case 1030: {
                this.aaa((gdj)sFMessageBase);
                break;
            }
            case 1031: {
                this.aaa((gcx)sFMessageBase);
                break;
            }
            case 1034: {
                this.aaa((gdi)sFMessageBase);
                break;
            }
            case 3330: {
                this.aaa((fhq)sFMessageBase);
                break;
            }
            case 5635: {
                this.aab((gdv)sFMessageBase);
                break;
            }
            case 6401: {
                this.aaa((gjr)sFMessageBase);
                break;
            }
            case 6402: {
                this.aaa((gjs)sFMessageBase);
                break;
            }
            case 6913: {
                this.aab((gqb)sFMessageBase);
                break;
            }
            case 6914: {
                this.jsi();
                break;
            }
            case 6915: {
                this.aaa((gqd)sFMessageBase);
                break;
            }
            case 6916: {
                this.aaa((gqc)sFMessageBase);
                break;
            }
            case 6917: {
                this.aaa((gqk)sFMessageBase);
                break;
            }
            case 6918: {
                this.aaa((gqh)sFMessageBase);
                break;
            }
            case 6919: {
                this.aaa((gqi)sFMessageBase);
                break;
            }
            case 1032: {
                this.aaa((gdn)sFMessageBase);
                break;
            }
            case 7430: {
                this.aaa((enj)sFMessageBase);
                break;
            }
            case 11033: {
                super.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                if (this.cza != null) {
                    sFMessageBase.bfa(this.cza.getGUID());
                    this.MessageDelegator.abf(sFMessageBase);
                    break;
                }
                nhv.aav(4, "SFWorldMeshObject", "receiveMessage() Received unknown Message: " + sFMessageBase.getClass().getName());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdn gdn2) {
        int n = gdn2.lia();
        if ((n & 2) != 0) {
            this.zml.aak(gdn2.gvs());
        }
        if ((n & 4) != 0) {
            this.zml.abu(gdn2.ghz());
        }
        if ((n & 8) != 0) {
            this.zml.aph(gdn2.lhz());
        }
        if ((n & 1) != 0) {
            this.jri();
        }
    }

    private void jri() {
        if (this.ServerObject && !SFDarkfallConfig.sam()) {
            return;
        }
        mnj mnj2 = (mnj)this.MessageDelegator.aae(3589);
        nmh nmh2 = this.zml.gvs().getVector4();
        nmh2.ayb(this.zml.jsq());
        mnj2.aab(nmh2);
        mnj2.abu(this.zml.ghz());
        mnj2.aaa(new nmh());
        mnj2.dto(0);
        mnj2.alc(0);
        mnj2.ahm(this.GUID);
        mnj2.blu(this.GUID);
        mnj2.dtn(3);
        this.MessageDelegator.aaa(mnj2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 1024: {
                mry mry2 = (mry)sFResponseBase;
                int n = mry2.kph();
                break;
            }
            case 1026: {
                this.aaa((mrx)sFResponseBase);
                break;
            }
            case 5633: {
                try {
                    mtp mtp2 = (mtp)sFResponseBase;
                    int[] nArray = mtp2.rpv();
                    String[] stringArray = mtp2.rpu();
                    this.zly = new dza();
                    dyz dyz2 = null;
                    int n = mtp2.rpw();
                    for (int i = 0; i < n; ++i) {
                        dyz2 = new dyz();
                        dyz2.alc(i);
                        dyz2.bgu(0);
                        dyz2.setShaderName(stringArray[i]);
                        dyz2.aob(false);
                        dyz2.cgq(nArray[i]);
                        dyw dyw2 = new dyw();
                        dyw2.bgu(1);
                        dyw2.aar(new String[0]);
                        this.zly.aaa(dyz2);
                    }
                    break;
                }
                catch (ClassCastException classCastException) {
                    nhv.aav(5, "spenefett.gamelogic.framework.object.worldobject.SFWorldMeshObject", "receiveResponse() : SFFile is CLASS: ->" + String.valueOf(sFResponseBase.getClass()));
                    nhv.aad("SFWorldMeshObject", classCastException);
                    break;
                }
            }
            case 4868: {
                mrq mrq2 = (mrq)sFResponseBase;
                if (mrq2.kph() != 0) {
                    nhv.aav(4, this.getClass().getSimpleName(), "receiveResponse() : ErrorCode for RayContainmentResponse = " + mrq2.kph());
                    break;
                }
                for (int i = 0; i < mrq2.roi().length; ++i) {
                    if (mrq2.roi()[i]) {
                        SFVector3 sFVector3 = mrq2.roj()[i];
                        this.Position.y = sFVector3.y;
                        this.aaw(8, false);
                        continue;
                    }
                    nhv.aav(5, "SFWorldMeshObject", "receiveResponse() Ray didnt intersect with object! Intersectiing[" + mrq2.roi()[i] + "], Result=[" + mrq2.kph() + "], Value [" + String.valueOf(mrq2.roj()[i]) + "]");
                }
                break;
            }
            case 512: {
                this.aaa((mtm)sFResponseBase);
                break;
            }
            case 516: {
                this.aaa((mtk)sFResponseBase);
                break;
            }
            case 518: {
                this.aaa((mtj)sFResponseBase);
                break;
            }
            case 519: {
                this.aaa((mth)sFResponseBase);
                break;
            }
            case 527: {
                this.aaa((mti)sFResponseBase);
                break;
            }
            case 5376: {
                this.aaa((msm)sFResponseBase);
                break;
            }
            default: {
                nhv.aav(0, "SFWorldMeshObject", "receiveResponse() Unknown response received: " + sFResponseBase.getClass().getName());
            }
        }
    }

    public void aaa(mrx mrx2) {
        mrx mrx3 = mrx2;
        if (mrx3.kph() != 0) {
            nhv.aav(5, "SFWorldMeshObject", "receiveResponse() ObjectPosInfoRequest failed! GUID=" + String.valueOf(this.GUID) + " Mesh=" + this.ObjectDescriptionFilename);
            return;
        }
        this.setPosition(mrx3.getPosition());
        this.setRotation(mrx3.getRotation());
        nhv.aav(0, this.getClass().getName(), "receiveResponse() Received ObjectPositionInfoResponse. Object [" + String.valueOf(this.GUID) + "], Position=[" + String.valueOf(this.Position) + "], Rotation=" + String.valueOf(this.Rotation));
    }

    private void aab(gdv gdv2) {
        gdw gdw2 = (gdw)this.MessageDelegator.aap(5636, this.GUID, gdv2.aej());
        this.MessageDelegator.aab(gdv2, gdw2);
        gdw2.aiwq = gdv2.lib();
        if ((gdv2.lib() & 1) != 0 && this.cza != null) {
            gdw2.nla = this.cza.getGUID();
        }
        if ((gdv2.lib() & 4) != 0) {
            gdw2.dhp = this.ple;
        }
        this.MessageDelegator.abd(gdw2);
    }

    private void aaa(fhq fhq2) {
        mht mht2 = (mht)this.MessageDelegator.aae(2820);
        mht2.cnf(mht.ahld);
        mht2.aaj(new SFVector3[]{new SFVector3(this.Position)});
        mht2.ahm(fhq2.bsf());
        mht2.blu(this.GUID);
        this.MessageDelegator.aaa(mht2);
        nhv.aav(0, this.getClass().getName(), "Sending RayObjectContainmentRequest. Position: " + String.valueOf(this.Position) + ", RequestGUID=" + String.valueOf(mht2.getGUID()) + ", ObjectGUID=" + String.valueOf(mht2.bsf()));
    }

    private void aaa(gdf gdf2) {
        if (gdf2.lhs() == 3) {
            this.jsj();
            return;
        }
        if (gdf2.lhs() == 1) {
            mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
            mjb2.blu(this.GUID);
            mjb2.cqm(1);
            mjb2.ahm(this.ple);
            this.Scale = gdf2.getScale();
            mjb2.setScale(this.Scale);
            this.MessageDelegator.aaa(mjb2);
        }
        if (gdf2.lhs() == 2) {
            this.setVisible(gdf2.isVisible());
        }
    }

    private void aaa(gde gde2) {
        gde gde3 = (gde)this.MessageDelegator.aap(1028, this.GUID, gde2.aej());
        gde3.Position = this.getPosition();
        gde3.Rotation = this.getRotation();
        this.MessageDelegator.abd(gde3);
    }

    private void aaa(gdj gdj2) {
        mjh mjh2 = (mjh)this.MessageDelegator.aae(1032);
        mjh2.ary(gdj2.dci());
        mjh2.dqp(gdj2.lhv());
        mjh2.abz(gdj2.lhx());
        mjh2.setRotation(new SFVector3(gdj2.getRotation()));
        mjh2.ahg(gdj2.lhw());
        mjh2.ahm(this.ple);
        mjh2.blu(this.GUID);
        this.MessageDelegator.aaa(mjh2);
        this.jrq();
    }

    private void aaa(gcx gcx2) {
        if (this.zlu) {
            if (gcx2.lhn()) {
                nhv.aav(4, "SFWorldMeshObject", "handleObjectInterpolationMessage() Object " + String.valueOf(this.GUID) + " already uses interpolation.");
                return;
            }
            this.zlu = false;
            if (this.zlv != null) {
                this.jrk();
            }
        } else {
            if (!gcx2.lhn()) {
                nhv.aav(4, "SFWorldMeshObject", "handleObjectInterpolationMessage() Object " + String.valueOf(this.GUID) + " does not use interpolation.");
                return;
            }
            this.zlu = true;
            if (this.zlv == null) {
                this.jrj();
            }
        }
    }

    private void aaa(gdi gdi2) {
        assert (this.Initialized);
        if (gdi2.aivc <= 0) {
            nhv.aav(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ModifyMessageType is invalid.");
            return;
        }
        if (gdi2.ResourceType <= 0) {
            nhv.aav(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        if (!SFGamelogicInfo.sby().dxh(gdi2.ResourceType)) {
            nhv.aav(5, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType is invalid.");
            return;
        }
        this.ResourceType = gdi2.ResourceType;
        nhv.aav(0, "SFWorldMeshObject", "handleResourceTypeModifyMessage() ResourceType for " + String.valueOf(this.GUID) + " is '" + SFGamelogicInfo.sby().dww(this.ResourceType) + "'");
        this.gbn();
    }

    private void gbn() {
        assert (this.zmh);
        assert (this.Initialized);
        assert (this.rno);
        assert (this.ple != null);
        if (this.isScheduledForRemoval()) {
            nhv.aav(5, "SFWorldMeshObject", "sendObjectTypeModifyRequest() WorldMeshObject Scheduled for removal. Not modifying object");
            return;
        }
        mjm mjm2 = (mjm)this.MessageDelegator.aae(1035);
        mjm2.blu(this.GUID);
        mjm2.ahm(this.ple);
        mjm2.dqt(1);
        mjm2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mjm2);
    }

    private void jrj() {
        assert (this.zlv == null);
        this.zlv = this.MessageDelegator.kbu();
        mpa mpa2 = (mpa)this.MessageDelegator.aae(2307);
        mpa2.blu(this.GUID);
        mpa2.ahm(this.ple);
        mpa2.bbw(this.zlv);
        mpa2.dtx(1);
        this.MessageDelegator.aaa(mpa2);
    }

    private void jrk() {
        assert (this.zlv != null);
        mpa mpa2 = (mpa)this.MessageDelegator.aae(2307);
        mpa2.blu(this.GUID);
        mpa2.ahm(this.ple);
        mpa2.bbw(this.zlv);
        mpa2.dtx(32768);
        this.MessageDelegator.aaa(mpa2);
        this.MessageDelegator.bel(this.zlv);
        this.zlv = null;
    }

    protected final void jrl() {
    }

    protected void aaa(gda gda2) {
        if (gda2.lho() == 32 || gda2.lho() == 33) {
            this.aab(gda2);
            return;
        }
        if (null != gda2.getPosition() && gda2.getPosition().isZero() && null != gda2.getRotation() && gda2.getRotation().shq().isZero()) {
            return;
        }
        if (this.ServerObject) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blu(this.GUID);
            miz2.ahm(this.ple);
            miz2.blac = gda2.lho();
            miz2.blad = gda2.getPosition().x;
            miz2.blae = gda2.getPosition().y;
            miz2.blaf = gda2.getPosition().z;
            if (gda2.lhr()) {
                miz2.bbm = this.Rotation.x;
                miz2.bbn = this.Rotation.y;
                miz2.bbo = this.Rotation.z;
                miz2.blag = this.Rotation.btms;
            } else {
                miz2.bbm = gda2.getRotation().x;
                miz2.bbn = gda2.getRotation().y;
                miz2.bbo = gda2.getRotation().z;
                miz2.blag = gda2.getRotation().btms;
            }
            this.MessageDelegator.aaa(miz2);
            return;
        }
        if (!this.zlu) {
            if (this.zmw) {
                miz miz3 = (miz)this.MessageDelegator.aae(1025);
                miz3.blu(this.GUID);
                miz3.blac = gda2.lho();
                miz3.ahm(this.ple);
                miz3.blad = gda2.getPosition().x;
                miz3.blae = gda2.getPosition().y;
                miz3.blaf = gda2.getPosition().z;
                miz3.bbm = gda2.getRotation().x;
                miz3.bbn = gda2.getRotation().y;
                miz3.bbo = gda2.getRotation().z;
                miz3.blag = gda2.getRotation().btms;
                this.MessageDelegator.aaa(miz3);
                if (this.ObserverObjects != null && !this.ObserverObjects.isEmpty()) {
                    assert (false) : "Contact Ricki! Cloning not supported";
                    gda gda3 = null;
                    SFGUID sFGUID = null;
                    int n = this.ObserverObjects.size();
                    for (int i = 0; i < n; ++i) {
                        gda3 = (gda)gda2.clone();
                        sFGUID = (SFGUID)this.ObserverObjects.get(i);
                        gda3.bfa(sFGUID);
                        this.MessageDelegator.abd(gda3);
                    }
                }
            } else {
                this.setPosition(gda2.getPosition());
                this.setRotation(gda2.getRotation());
            }
        } else {
            if (this.zmw) {
                if (this.zlv == null) {
                    this.jrj();
                }
                mpa mpa2 = (mpa)this.MessageDelegator.aae(2307);
                mpa2.blu(this.GUID);
                mpa2.ahm(this.ple);
                mpa2.bbw(this.zlv);
                mpa2.dtx(2 | 0x1000 | 0x2000 | 0x800 | 0x400 | 8 | 0x10);
                mpa2.bnp(true);
                mpa2.air(this.Position);
                mpa2.ais(this.cob());
                mpa2.aip(gda2.getPosition());
                mpa2.aiq(gda2.getRotation().shq());
                mpa2.axn((float)this.zlw);
                mpa2.axm((float)this.CurrentTime.TotalTime);
                this.MessageDelegator.aaa(mpa2);
                this.zlw = this.CurrentTime.TotalTime;
            }
            this.setPosition(gda2.getPosition());
            this.setRotation(gda2.getRotation());
        }
    }

    private void aaa(gjr gjr2) {
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ple);
        if ((gjr2.lix() & 4) > 0) {
            mkj2.drg(mkj2.rhf() | 4);
            mkj2.ahh(gjr2.liy());
        }
        if ((gjr2.lix() & 1) > 0) {
            mkj2.drg(mkj2.rhf() | 1);
            mkj2.afd(gjr2.isCollider());
        }
        if ((gjr2.lix() & 2) > 0) {
            mkj2.drg(mkj2.rhf() | 2);
            mkj2.awy(gjr2.dmi());
        }
        if ((mkj2.rhf() & 4) > 0) {
            mkj2.arc(gjr2.isi());
            mkj2.ard(gjr2.isj());
            mkj2.setCapForceToXZPlane(gjr2.isCapForceToXZPlane());
            mkj2.axx(gjr2.ljb());
        }
        if (gjr2.ljc()) {
            mkj2.axy(gjr2.ljc());
            mkj2.ahi(gjr2.ljd());
            mkj2.asd(gjr2.ljf());
            mkj2.asc(gjr2.lje());
        }
        this.MessageDelegator.aaa(mkj2);
    }

    private void aaa(gjs gjs2) {
        mki mki2 = (mki)this.MessageDelegator.aae(3330);
        mki2.blu(this.GUID);
        mki2.ahm(this.ple);
        if ((gjs2.ljg() | 1) > 0) {
            mki2.drf(mki2.rhe() | 1);
            mki2.ahh(gjs2.liy());
            mki2.arc(gjs2.isi());
            mki2.ard(gjs2.isj());
            mki2.axx(gjs2.ljb());
            mki2.axz(gjs2.lji());
        } else assert (false);
        this.MessageDelegator.aaa(mki2);
    }

    private void aab(gda gda2) {
        if (gda2.lho() == 32) {
            if (gda2.lhq() == 1) {
                SFVector3 sFVector3 = this.cob();
                sFVector3.setX(0.0f);
                sFVector3.setZ(0.0f);
                this.aab(sFVector3);
                miz miz2 = (miz)this.MessageDelegator.aae(1025);
                miz2.blac = 8;
                miz2.blad = this.Position.x;
                miz2.blae = this.Position.y;
                miz2.blaf = this.Position.z;
                miz2.bbm = this.Rotation.x;
                miz2.bbn = this.Rotation.y;
                miz2.bbo = this.Rotation.z;
                miz2.blag = this.Rotation.btms;
                miz2.bjk(false);
                miz2.ahm(this.ple);
                miz2.blu(this.GUID);
                this.MessageDelegator.aaa(miz2);
                System.out.println("## Sending Align to XZ-PlaneMsg! Rotation:" + String.valueOf(this.Rotation) + ", Pos:" + String.valueOf(this.Position));
                nhv.aav(0, "##", "Sending Align to XZ-PlaneMsg! Rotation:" + String.valueOf(this.Rotation));
                return;
            }
            if (gda2.lhq() == 2) {
                SFVector3 sFVector3 = this.cob();
                sFVector3.setX(0.0f);
                sFVector3.setZ(0.0f);
                this.aab(sFVector3);
                this.aaw(32, false);
            } else if (gda2.lhq() == 3) {
                SFVector3 sFVector3 = this.cob();
                sFVector3.setY(0.0f);
                sFVector3.setZ(0.0f);
                this.aab(sFVector3);
                this.aaw(32, false);
            }
        } else {
            nhv.aav(4, this.getClass().getName(), ".handleAxisAlignedMovement() NOT IMPLEMENTED FOR GUID=" + String.valueOf(this.GUID));
        }
    }

    public void aaw(SFVector3 sFVector3, nir nir2) {
        assert (this.cza != null);
        assert (this.cza.gvu());
        assert (this.GUID != null);
        if (this.ple == null || !this.rno) {
            nhv.aav(5, "SFWorldMeshObject", "setServerPositionAndRotation() ResourceAssembled=" + this.rno + " CurrentTime=" + String.valueOf(this.MessageDelegator.fcs()));
            nhv.aav(5, "SFWorldMeshObject", "setServerPositionAndRotation() GUID=" + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(this.ple));
            nhv.aav(5, "SFWorldMeshObject", "setServerPositionAndRotation() ServerObject=" + this.ServerObject + " FileName=" + this.ObjectDescriptionFilename);
            return;
        }
        miz miz2 = (miz)this.MessageDelegator.aae(1025);
        miz2.blu(this.GUID);
        miz2.ahm(this.ple);
        miz2.blac = 8;
        miz2.blad = sFVector3.x;
        miz2.blae = sFVector3.y;
        miz2.blaf = sFVector3.z;
        miz2.bbm = nir2.x;
        miz2.bbn = nir2.y;
        miz2.bbo = nir2.z;
        miz2.blag = nir2.btms;
        this.MessageDelegator.aaa(miz2);
    }

    public void aao(SFVector3 sFVector3, SFVector3 sFVector32) {
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.add(this.Position);
        SFVector3 sFVector34 = new SFVector3(sFVector32);
        sFVector34.add(this.cob());
        this.aam(sFVector33, sFVector34);
    }

    public void aam(SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFVector3 != null) {
            this.setPosition(sFVector3);
        }
        if (sFVector32 != null) {
            this.aab(sFVector32);
        }
        this.aaw(8, false);
    }

    public void abf(SFVector3 sFVector3, nir nir2) {
        if (sFVector3 != null) {
            this.setPosition(sFVector3);
        }
        if (nir2 != null) {
            this.setRotation(new nir(nir2));
        }
        this.aaw(8, false);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (sFResourceResponseBase.rnu() == 1) {
            mqd mqd2 = (mqd)sFResourceResponseBase;
            if (mqd2.kph() == 0) {
                this.bdt(mqd2.bsf());
                if (this.zma) {
                    assert (this.ServerObject);
                    this.zmv.setGUID(this.MessageDelegator.kbu());
                    this.MessageDelegator.aaa(this.zmv);
                    this.zmv.avi(this.jst());
                    this.zmv.avj(this.getGUID());
                    this.zmv.aad(this.Rotation);
                    this.zmv.aea(this.Position);
                    this.zmv.setObjectType(this.ResourceType);
                    this.zmv.atk(this.zlt);
                    this.zmv.gfi();
                } else {
                    this.rno = true;
                    this.jrm();
                }
                if (this.zlt && !this.zma) {
                    // empty if block
                }
            } else {
                nhv.aav(5, "SFWorldMeshObject", "receiveResourceResponse() Could not assemble object " + String.valueOf(this.GUID) + " DescFile='" + this.ObjectDescriptionFilename + "'");
                nhv.aav(5, "SFWorldMeshObject", "receiveResourceResponse() ErrorString='" + ((mqd)sFResourceResponseBase).ezv() + "'");
                this.MessageDelegator.aoi(this.GUID);
            }
        } else {
            nhv.aav(4, "SFWorldMeshObject", "receiveResourceResponse() Unknown ResourceResponseType received: " + sFResourceResponseBase.rnu());
        }
    }

    private void jrm() {
        if (this.znc) {
            this.gfa();
        }
        if (this.zmc) {
            this.gey();
        }
        if (this.zmd) {
            this.geu();
        }
        if (this.zme) {
            this.gew();
        }
        if (this.zmf) {
            this.jsg();
        }
        if (this.zmj != null) {
            int n = this.zmj.size();
            for (int i = 0; i < n; ++i) {
                this.receiveMessage((SFMessageBase)this.zmj.get(i));
            }
            this.zmj.clear();
            this.zmj = null;
        }
        this.zlx.initialize();
        this.asw(this.zlz);
        if (this.zmk) {
            this.jri();
        }
        if (this.ServerObject && !SFDarkfallConfig.bpli) {
            this.setVisible(false);
        }
        if (this.zmh && this.ResourceType > 0) {
            this.gbn();
        }
        this.xqu();
    }

    private void xqu() {
        if (!this.zmh || this.ple == null || this.MessageDelegator == null) {
            return;
        }
        if (Math.abs(this.Scale - 1.0f) < 1.0E-4f) {
            return;
        }
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.blu(this.GUID);
        mjb2.cqm(1);
        mjb2.ahm(this.ple);
        mjb2.setScale(this.Scale);
        this.MessageDelegator.aaa(mjb2);
    }

    protected void jrn() {
        assert (this.GUID != null);
        assert (this.ple != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.zmi) {
            mpd2.dua(64);
        } else {
            mpd2.dua(4);
        }
        mpd2.ahm(this.ple);
        mpd2.blu(this.GUID);
        mpd2.bmk(this.ObjectDescriptionFilename);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mpd2);
    }

    protected void jro() {
        assert (this.GUID != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.ple == null) {
            mpd2.dua(8);
        } else {
            mpd2.dua(4);
            mpd2.ahm(this.ple);
        }
        mpd2.blu(this.GUID);
        mpd2.bmk(this.ObjectDescriptionFilename);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mpd2);
    }

    protected void jrp() {
        assert (this.GUID != null);
        mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
        mpd2.dtz(1);
        if (this.ple == null) {
            mpd2.dua(128);
        } else {
            mpd2.dua(64);
            mpd2.ahm(this.ple);
        }
        mpd2.blu(this.GUID);
        mpd2.bmk(this.ObjectDescriptionFilename);
        mpd2.bnr(true);
        mpd2.bmm("");
        mpd2.bml("");
        mpd2.setPosition(this.Position);
        mpd2.setRotation(this.Rotation);
        mpd2.amu(this.ResourceType);
        this.MessageDelegator.aaa(mpd2);
    }

    private void aaw(int n, boolean bl) {
        if (this.MessageDelegator != null) {
            miz miz2 = (miz)this.MessageDelegator.aae(1025);
            miz2.blad = this.Position.x;
            miz2.blae = this.Position.y;
            miz2.blaf = this.Position.z;
            miz2.bbm = this.Rotation.x;
            miz2.bbn = this.Rotation.y;
            miz2.bbo = this.Rotation.z;
            miz2.blag = this.Rotation.btms;
            miz2.ahm(this.ple);
            miz2.blu(this.GUID);
            miz2.bjk(bl);
            miz2.blac = n;
            this.MessageDelegator.aaa(miz2);
        } else {
            nhv.aav(0, this.getClass().getName(), "sendObjectPositionInfoRequest() : MessageDelegator is null!");
        }
    }

    protected void jrq() {
        mja mja2 = (mja)this.MessageDelegator.aae(1027);
        mja2.blaj = 3;
        mja2.ahm(this.ple);
        mja2.blu(this.GUID);
        mja2.bjk(true);
        this.MessageDelegator.aaa(mja2);
    }

    protected void jrr() {
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.ahm(this.ple);
        mjb2.blu(this.GUID);
        mjb2.bjk(false);
        mjb2.setScale(1.0f);
        nhv.aav(0, "SFWorldMeshObject", "sendObjectPropertyRequest() Sending ObjectPropertyRequest.");
        this.MessageDelegator.aaa(mjb2);
    }

    protected void jrs() {
        if (this.GUID != null) {
            mpd mpd2 = (mpd)this.MessageDelegator.aag(1);
            mpd2.dtz(1);
            mpd2.dua(4);
            mpd2.ahm(this.GUID);
            mpd2.blu(this.GUID);
            mpd2.bmk(this.ObjectDescriptionFilename);
            mpd2.bnr(true);
            mpd2.bmm("");
            mpd2.bml("");
            mpd2.setPosition(this.Position);
            mpd2.setRotation(this.Rotation);
            mpd2.amu(this.ResourceType);
            this.MessageDelegator.aaa(mpd2);
            nhv.aav(0, "SFWorldMeshObject", "sendResourceRequest() GUID " + String.valueOf(this.GUID) + ", GUIDLong=" + this.GUID.getGUID() + ", Pos=" + String.valueOf(this.Position) + ", Descfile=" + this.ObjectDescriptionFilename);
        } else {
            nhv.aav(5, "SFWorldMeshObject", "sendResourceRequest() GUID is null for: " + this.ObjectDescriptionFilename);
        }
    }

    @Override
    protected void aab(duz duz2) {
        super.aab(duz2);
        duw duw2 = (duw)duz2;
        duw2.aai(this.ResourceType);
        duw2.asu(this.zlt);
        duw2.setPosition(this.getPosition());
        duw2.setRotation(this.getRotation());
        duw2.setVisible(this.Visible);
        duw2.setScale(this.Scale);
        duw2.apf(this.ypw);
        duw2.apg(this.ypx);
        duw2.asv(this.zlu);
        duw2.apg(this.ypx);
        duw2.asb(this.zls);
        duw2.asw(this.zlz);
        duw2.asx(this.zma);
        duw2.asy(this.zmc);
        duw2.asz(this.zmd);
        duw2.atc(this.zmh);
        duw2.atd(this.zmi);
        duw2.atf(this.zmk);
        if (this.zml != null) {
            duw2.aaa(new dux(this.zml));
        }
    }

    @Override
    public void aaa(asq[] asqArray, boolean bl) {
        if (asqArray == null) {
            nhv.aav(5, "SFWorldMeshObject", "handleSubscriptionEvent() PropertyUpdates is null for object " + String.valueOf(this.GUID));
            return;
        }
        this.zmr = false;
        for (int i = 0; i < asqArray.length; ++i) {
            this.aaa(asqArray[i]);
        }
        this.zmr = false;
        if (!(!bl || this.zlt || this.zmf || (this.znf & 4) <= 0 && (this.znf & 8) <= 0 || this.zmi)) {
            this.zmo = true;
        }
    }

    protected void aaa(asq asq2) {
        switch (asq2.dhv) {
            case 1: {
                this.setObjectDescriptionFilename(((asu)asq2).Value);
                break;
            }
            case 2: {
                this.setPosition(((asw)asq2).czi);
                this.zmr = true;
                break;
            }
            case 3: {
                this.setRotation(((ass)asq2).gnn);
                this.zmr = true;
                break;
            }
            case 4: {
                this.aai(((asn)asq2).Value);
                if (!this.zmh || !this.Initialized || !this.rno) break;
                this.gbn();
                break;
            }
        }
    }

    protected void aaa(gnh gnh2) {
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(true);
        mlc2.blu(this.GUID);
        mlc2.csq(gnh2.llk());
        mlc2.axs(gnh2.hlj());
        mlc2.bim(gnh2.llg());
        mlc2.bin(gnh2.llh());
        if ((mlc2.llk() & 1) > 0) {
            cuv cuv2;
            mlc2.aby(gnh2.amx());
            mlc2.abq(gnh2.lll());
            mlc2.abr(gnh2.llm());
            mlc2.aev(gnh2.lln());
            if (this.gbc() != null && this.gbc() instanceof cuv && !(cuv2 = (cuv)this.gbc()).hal()) {
                mlc2.aev(true);
            }
        } else if ((mlc2.llk() & 2) <= 0) assert (false);
        this.MessageDelegator.aaa(mlc2);
    }

    public final void jrt() {
        if (this.psc != null) {
            nhv.aav(5, "SFWorldMeshObject", "createSensorPositionalReport() Object " + String.valueOf(this.GUID) + " already has a reportsensor.");
            return;
        }
        this.znc = true;
        this.gfa();
    }

    public final void jru() {
        if (this.psc == null) {
            nhv.aav(5, "SFWorldMeshObject", "removeSensorPositionalReport() Object " + String.valueOf(this.GUID) + " does not have a reportsensor.");
            return;
        }
        this.gfb();
    }

    private void aaa(mtm mtm2) {
        mfr mfr2 = (mfr)this.ppd.get(mtm2.qvs());
        if (mfr2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleSensorResponse() : Request is null for Response!");
            assert (false);
            return;
        }
        int n = mfr2.bjvl;
        nhv.aav(0, this.getClass().getSimpleName(), "handleSensorResponse() : Got response for RequestType []. SizeOf cache = " + this.ppd.size());
        if (mtm2.kph() != 0) {
            if (this.znc && this.psc == null) {
                nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() ReportSensor could not be created: " + mtm2.kph());
            }
            assert (false);
            return;
        }
        switch (n) {
            case 520: {
                assert (this.zmd);
                if (this.pro != null) {
                    nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsMotionStateSensorGUID is already set.");
                    return;
                }
                this.bdr(mtm2.gau());
                break;
            }
            case 519: {
                assert (this.zmc);
                if (this.PhysicsStateSensorGUID != null) {
                    nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsStateSensorGUID is already set.");
                    return;
                }
                this.bdq(mtm2.gau());
                break;
            }
            case 527: {
                assert (this.zme);
                if (this.prr != null) {
                    nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() PhysicsMovementSensorGUID is already set.");
                    return;
                }
                this.bds(mtm2.gau());
                nhv.aav(0, "SFWorldMeshObject", "handleSensorResponse() PhysicsMovementSensor created OK. PhysicsMovementSensorGUID=" + String.valueOf(this.prr));
                nhv.aav(0, "SFWorldMeshObject", "handleSensorResponse() GUID=" + String.valueOf(this.GUID) + " ServerObject=" + this.ServerObject);
                break;
            }
            case 517: {
                assert (this.znc);
                if (this.psc != null) {
                    nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() ReportSensorGUID is already set.");
                    return;
                }
                this.bby(mtm2.gau());
                break;
            }
            default: {
                nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() Unhandled sensorresponse with RequestType=" + n);
                nhv.aav(5, "SFWorldMeshObject", "handleSensorResponse() GUID=" + String.valueOf(this.GUID) + " ServerObject=" + this.ServerObject);
            }
        }
    }

    private void gfa() {
        assert (this.psc == null);
        if (this.znc) {
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.blu(this.GUID);
            mnc2.dth(1);
            mnc2.dti(1 | 2);
            mnc2.dtj(1);
            mnc2.dtk(1);
            mnc2.ayg(true);
            mnc2.bll(this.ple);
            mnc2.bjk(true);
            mnc2.apw(this.ple);
            mnc2.apf(this.ypw);
            mnc2.apg(this.ypx);
            mnc2.axj(this.znd);
            mnc2.cby(this.zne);
            this.MessageDelegator.aaa(mnc2);
            this.ppd.put(mnc2.GUID, mnc2);
        }
    }

    private void gfb() {
        assert (this.psc != null);
        if (this.znc) {
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.blu(this.GUID);
            mnc2.dth(2);
            mnc2.dtj(1);
            mnc2.bll(this.psc);
            mnc2.apw(this.ple);
            nhv.aav(0, "SFWorldMeshObject", "removeReportSensor() Removing PositionalReportSensor " + String.valueOf(this.psc) + " from object " + String.valueOf(this.GUID));
            this.MessageDelegator.aaa(mnc2);
            this.znc = false;
            this.psc = null;
        }
    }

    public void aaa(mtk mtk2) {
        this.psd = mtk2.jcq();
        --this.psd;
        if (this.psc == null) {
            nhv.aav(4, "SFWorldMeshObject", "handlePositionalReportResponse() ReportSensorGUID == null");
            return;
        }
        mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
        mnc2.dth(4);
        mnc2.dtj(1);
        mnc2.blu(this.GUID);
        mnc2.bll(this.psc);
        mnc2.apw(this.ple);
        this.MessageDelegator.aaa(mnc2);
        if (this.ServerObject || !this.zlt || !mtk2.getPosition().equals(this.Position)) {
            // empty if block
        }
        this.setPosition(mtk2.getPosition());
        this.setRotation(mtk2.getRotation());
        if (SFDarkfallConfig.bpli) {
            return;
        }
        if (this.ServerObject) {
            if (this.zlt) {
                this.cza.aap(this.getPosition(), this.getRotation());
            }
            heb heb2 = (heb)this.MessageDelegator.aap(12041, this.GUID, net.boyy);
            heb2.afnn = 1;
            heb2.Position = this.getPosition();
            heb2.Rotation = this.getRotation();
            this.MessageDelegator.abc(heb2);
        } else if (this.zlt) {
            this.cza.aap(this.getPosition(), this.getRotation());
        }
    }

    public final void jrv() {
        if (this.PhysicsStateSensorGUID != null) {
            nhv.aav(5, "SFWorldMeshObject", "createSensorPhysicsState() Object " + String.valueOf(this.GUID) + " already has a physicsstatesensor.");
            return;
        }
        this.zmc = true;
        this.gey();
    }

    public final void jrw() {
        if (this.PhysicsStateSensorGUID == null) {
            nhv.aav(5, "SFWorldMeshObject", "removeSensorPhysicsState() Object " + String.valueOf(this.GUID) + " does not have a physicsstatesensor.");
            return;
        }
        this.removePhysicsStateSensor();
    }

    private void gey() {
        if (this.PhysicsStateSensorGUID != null) {
            nhv.aav(5, "SFWorldMeshObject", "createPhysicsStateSensor() A PhysicsStateSensor has already been created.");
            return;
        }
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.blu(this.GUID);
        mnb2.dtf(1);
        mnb2.dtg(1);
        mnb2.ayg(true);
        mnb2.bll(this.ple);
        mnb2.bjk(true);
        mnb2.apw(this.ple);
        this.MessageDelegator.aaa(mnb2);
        this.ppd.put(mnb2.GUID, mnb2);
    }

    private void removePhysicsStateSensor() {
        if (this.PhysicsStateSensorGUID == null) {
            nhv.aav(5, "SFWorldMeshObject", "removePhysicsStateSensor() A PhysicsStateSensor has not been created.");
            return;
        }
        mnb mnb2 = (mnb)this.MessageDelegator.aae(519);
        mnb2.blu(this.GUID);
        mnb2.dtf(2);
        mnb2.dtg(1);
        mnb2.bll(this.PhysicsStateSensorGUID);
        mnb2.apw(this.ple);
        nhv.aav(0, "SFWorldMeshObject", "removePhysicsStateSensor() Removing PhysicsStateSensor " + String.valueOf(this.PhysicsStateSensorGUID) + " from object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mnb2);
        this.PhysicsStateSensorGUID = null;
    }

    private void aaa(mtj mtj2) {
        if (this.cza != null) {
            cod cod2 = new cod();
            cod2.qkh = mtj2.qkh;
            cod2.qki = mtj2.qki;
            cod2.qkj = mtj2.qkj;
            cod2.qkk = mtj2.qkk;
            cod2.qkl = mtj2.qkl;
            this.cza.aaa(cod2);
        }
    }

    public final void jrx() {
        if (this.pro != null) {
            nhv.aav(5, "SFWorldMeshObject", "createSensorPhysicsMotionState() Object " + String.valueOf(this.GUID) + " already has a physicsmotionstatesensor.");
            return;
        }
        this.zmd = true;
        this.geu();
    }

    public final void jry() {
        if (this.pro == null) {
            nhv.aav(5, "SFWorldMeshObject", "removeSensorPhysicsMotionState() Object " + String.valueOf(this.GUID) + " does not have a physicsmotionstatesensor.");
            return;
        }
        this.gev();
    }

    private void geu() {
        if (this.pro != null) {
            nhv.aav(5, "SFWorldMeshObject", "createPhysicsMotionStateSensor() A PhysicsMotionStateSensor has already been created.");
            return;
        }
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.blu(this.GUID);
        mmz2.dtc(1);
        mmz2.dtd(1);
        mmz2.cby(10);
        mmz2.ayg(true);
        mmz2.bll(this.ple);
        mmz2.bjk(true);
        mmz2.apw(this.ple);
        mmz2.axi(0.0f);
        this.MessageDelegator.aaa(mmz2);
        this.ppd.put(mmz2.GUID, mmz2);
    }

    private void gev() {
        if (this.pro == null) {
            nhv.aav(5, "SFWorldMeshObject", "removePhysicsMotionStateSensor() A PhysicsMotionStateSensor has not been created.");
            return;
        }
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.blu(this.GUID);
        mmz2.dtc(2);
        mmz2.dtd(1);
        mmz2.bll(this.pro);
        mmz2.apw(this.ple);
        nhv.aav(0, "SFWorldMeshObject", "removePhysicsMotionStateSensor() Removing PhysicsMotionStateSensor " + String.valueOf(this.pro) + " from object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mmz2);
        this.pro = null;
    }

    private void aaa(mth mth2) {
        if (this.pro == null) {
            nhv.aav(4, "SFWorldMeshObject", "handlePhysicsMotionStateSensorResponse() PhysicsMotionStateSensorGUID = null");
            return;
        }
        mmz mmz2 = (mmz)this.MessageDelegator.aae(520);
        mmz2.blu(this.GUID);
        mmz2.bll(this.pro);
        mmz2.dtc(4);
        this.MessageDelegator.aaa(mmz2);
        if (this.cza != null) {
            this.cza.ads(mth2.getVelocity());
        }
    }

    public void jrz() {
        if (!this.isReadyToRun()) {
            nhv.aav(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics on a non-assembled object");
            assert (false);
            return;
        }
        if (this.jst() == null) {
            nhv.aav(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics with no engineguid");
            assert (false);
            return;
        }
    }

    public void jsa() {
        if (!this.isReadyToRun()) {
            nhv.aav(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics on a non-assembled object");
            return;
        }
        if (this.jst() == null) {
            nhv.aav(5, "SFWorldMeshObject", "turnOffPhysics() Can't turn off physics with no engineguid");
            return;
        }
    }

    public final void jsb() {
        if (this.prr != null) {
            nhv.aav(5, "SFWorldMeshObject", "createSensorPhysicsMovement() Object " + String.valueOf(this.GUID) + " already has a physicsmovementsensor.");
            return;
        }
        this.zme = true;
        this.gew();
    }

    public final void jsc() {
        if (this.prr == null) {
            nhv.aav(5, "SFWorldMeshObject", "removeSensorPhysicsMovement() Object " + String.valueOf(this.GUID) + " does not have a physicsmovementsensor.");
            return;
        }
        this.gex();
    }

    private void gew() {
        if (this.prr != null) {
            nhv.aav(5, "SFWorldMeshObject", "createPhysicsMovementSensor() A PhysicsMovementSensor has already been created.");
            return;
        }
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(1);
        mna2.cby(100);
        mna2.ayg(true);
        mna2.bll(this.ple);
        mna2.bjk(true);
        mna2.apw(this.ple);
        this.MessageDelegator.aaa(mna2);
        this.ppd.put(mna2.GUID, mna2);
    }

    private void gex() {
        if (this.prr == null) {
            nhv.aav(5, "SFWorldMeshObject", "removePhysicsMovementSensor() A PhysicsMovementSensor has not been created.");
            return;
        }
        mna mna2 = (mna)this.MessageDelegator.aae(527);
        mna2.blu(this.GUID);
        mna2.dte(2);
        mna2.bll(this.prr);
        mna2.apw(this.ple);
        nhv.aav(0, "SFWorldMeshObject", "removePhysicsMovementSensor() Removing PhysicsMovementSensor " + String.valueOf(this.prr) + " from object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mna2);
        this.prr = null;
    }

    private void aaa(mti mti2) {
        if (this.prr == null) {
            nhv.aav(4, "SFWorldMeshObject", "handlePhysicsMovementSensorResponse() PhysicsMovementSensorGUID = null");
            return;
        }
        if (this.cza != null) {
            nip nip2 = new nip(mti2.rgi(), mti2.rgh(), mti2.getRotation(), mti2.rpm());
            this.cza.aae(nip2);
        }
    }

    public final void jsd() {
        assert (!this.zmf);
        assert (!this.ServerObject);
        assert (!this.zlt);
        assert (this.cza != null);
        if (this.zmg != null) {
            nhv.aav(5, "SFWorldMeshObject", "createControllerAnimationStream() Object " + String.valueOf(this.GUID) + " already has an animationstream controller.");
            return;
        }
        this.zmf = true;
        if (this.rno) {
            this.jsg();
        }
    }

    public final void ate(boolean bl) {
        if (!this.zmf) {
            nhv.aav(5, "SFWorldMeshObject", "setAnimationStreamControllerActive() EH This object isn't using AnimationStreamController.No point in activating/deactivating it: " + this.getMeshXML());
            assert (false);
            return;
        }
        if (bl && this.zmg == null) {
            nhv.aav(5, "SFWorldMeshObject", "setAnimationStreamControllerActive() You are trying to activate an animationstreamcontroller, where the GUID is null");
            assert (false);
            return;
        }
        if (this.zmg != null) {
            mkb mkb2 = (mkb)this.MessageDelegator.aae(3341);
            mkb2.blu(this.GUID);
            mkb2.bjk(false);
            mkb2.avf(false);
            mkb2.Type = 4;
            mkb2.ahm(this.zmg);
            mkb2.Active = bl;
            this.MessageDelegator.aaa(mkb2);
            if (bl) {
                this.jse();
            } else {
                this.jsf();
            }
        }
    }

    private void jse() {
        assert (this.zmf);
        assert (this.zmg != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(1);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ple);
        mkj2.afd(true);
        this.MessageDelegator.aaa(mkj2);
        mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(8);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ple);
        mkj2.bmh(this.zmg);
        this.MessageDelegator.aaa(mkj2);
    }

    private void jsf() {
        assert (this.zmg != null);
        mkj mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(1);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ple);
        mkj2.afd(true);
        this.MessageDelegator.aaa(mkj2);
        mkj2 = (mkj)this.MessageDelegator.aae(3329);
        mkj2.drg(16);
        mkj2.blu(this.GUID);
        mkj2.ahm(this.ple);
        mkj2.bmh(this.zmg);
        this.MessageDelegator.aaa(mkj2);
    }

    private void jsg() {
        assert (this.zmf);
        if (this.zmg != null) {
            nhv.aav(5, "SFWorldMeshObject", "createAnimationStreamController() An AnimationStreamController has already been created.");
            return;
        }
        mkb mkb2 = (mkb)this.MessageDelegator.aae(3341);
        mkb2.blu(this.GUID);
        mkb2.Type = 257;
        mkb2.njs = true;
        mkb2.bljh = this.ppe;
        mkb2.blkm = this.ppn;
        mkb2.bjk(true);
        mkb2.ahm(this.GUID);
        this.MessageDelegator.aaa(mkb2);
        this.ppd.put(mkb2.GUID, mkb2);
    }

    private void jsh() {
        assert (this.zmf);
        if (this.zmg == null) {
            nhv.aav(5, "SFWorldMeshObject", "removeAnimationStreamController() An AnimationStreamController has not been created.");
            return;
        }
        mkb mkb2 = (mkb)this.MessageDelegator.aae(3341);
        mkb2.blu(this.GUID);
        mkb2.Type = 2;
        mkb2.ahm(this.zmg);
        nhv.aav(0, "SFWorldMeshObject", "removeAnimationStreamController() Removing AnimationStreamController " + String.valueOf(this.zmg) + " for object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mkb2);
    }

    private void aal(nip nip2) {
        Object object;
        assert (this.zmf);
        assert (this.zmg != null);
        assert (nip2 != null);
        if (SFDarkfallConfig.sah()) {
            object = nip2.shi();
            ((nmm)object).bann = (int)((float)((nmm)object).bann + 65536.0f);
            nip2 = new nip(nip2.btmc, (nmm)object, nip2.shj(), nip2.btmd);
        }
        object = (mkb)this.MessageDelegator.aae(3341);
        ((mfr)object).blu(this.GUID);
        ((mkb)object).Type = 8;
        ((mkn)object).ahm(this.zmg);
        ((mkb)object).ipk = nip2.btmc;
        ((mkb)object).blji = nip2.shi();
        ((mkb)object).Rotation = nip2.shj();
        ((mkb)object).bljs = nip2.btmd;
        this.MessageDelegator.aaa((mfr)object);
    }

    private void aaa(msm msm2) {
        mfr mfr2 = (mfr)this.ppd.get(msm2.qvs());
        if (mfr2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handlePhysicsResponse() : Request is null for Response!");
            assert (false);
            return;
        }
        int n = mfr2.bjvl;
        nhv.aav(0, this.getClass().getSimpleName(), "handlePhysicsResponse() : Got response for RequestType []. SizeOf cache = " + this.ppd.size());
        if (msm2.kph() != 0) {
            if (this.zmg == null) {
                nhv.aav(5, "SFWorldMeshObject", "handlePhysicsResponse() AnimationStreamController could not be created: " + msm2.kph());
            }
            assert (false);
            return;
        }
        switch (n) {
            case 3341: {
                if (this.zmg != null) {
                    nhv.aav(5, "SFWorldMeshObject", "handlePhysicsResponse() AnimationStreamControllerGUID is already set.");
                    return;
                }
                this.zmg = msm2.gau();
                this.jse();
                break;
            }
            default: {
                nhv.aav(5, "SFWorldMeshObject", "handlePhysicsResponse() Unhandled physicsresponse with RequestType=" + n);
                nhv.aav(5, "SFWorldMeshObject", "handlePhysicsResponse() GUID=" + String.valueOf(this.GUID) + " ServerObject=" + this.ServerObject);
                assert (false);
                break;
            }
        }
    }

    private void jsi() {
        mno mno2 = (mno)this.MessageDelegator.aae(3586);
        mno2.ctf(7);
        mno2.ahm(this.ple);
        mno2.blu(this.GUID);
        mno2.bjk(false);
        nhv.aav(0, "SFWorldMeshObject", "sendShaderInfoRequest() Sending ShaderInfoRequest for object " + String.valueOf(this.GUID));
        this.MessageDelegator.aaa(mno2);
    }

    private void aab(gqb gqb2) {
        mnk mnk2 = (mnk)this.MessageDelegator.aae(3585);
        mnk2.ahm(this.ple);
        mnk2.blu(this.GUID);
        mnk2.ctb(gqb2.lmd());
        mnk2.cgq(gqb2.kfb());
        mnk2.alc(gqb2.grl());
        mnk2.bgu(gqb2.gra());
        mnk2.avf(true);
        mnk2.ayk(gqb2.lmc());
        if (gqb2.lme() && this.zls != null) {
            mnk2.setShaderName(this.zls);
        } else {
            mnk2.setShaderName(gqb2.gtz());
        }
        this.MessageDelegator.aaa(mnk2);
        nhv.aav(0, "SFWorldMeshObject", "handleModifyShaderMessage() GUID=" + String.valueOf(this.GUID) + " EngineGUID=" + String.valueOf(mnk2.bsf()) + "ShaderName='" + mnk2.gtz() + "'");
    }

    private void aaa(gqd gqd2) {
        if (gqd2.lmj() == 1) {
            this.asw(gqd2.lmk());
        } else {
            nhv.aav(5, "SFWorldMeshObject", "handleShadowShaderMessage() Wrong SFModifyShadowShaderMessageType: " + gqd2.lmj());
        }
    }

    private void aaa(gqc gqc2) {
        if ((gqc2.lmf() & 2) > 0) {
            this.aab(gqc2.grl(), gqc2.lmg(), gqc2.lmh());
        }
        if ((gqc2.lmf() & 1) > 0) {
            this.aai(gqc2.grl(), gqc2.lmi(), gqc2.lmh());
        }
    }

    private void aaa(gqk gqk2) {
        assert (this.zlx != null);
        if (gqk2.ajqc == null) {
            nhv.aav(5, "SFWorldMeshObject", "handleShaderSetShaderMessage() Shaders array is null for object " + String.valueOf(this.GUID));
            return;
        }
        dyz[] dyzArray = gqk2.ajqc;
        for (int i = 0; i < dyzArray.length; ++i) {
            this.zlx.aab(dyzArray[i]);
        }
    }

    private void aaa(gqh gqh2) {
        assert (this.zlx != null);
        if (gqh2.ajqa == null) {
            nhv.aav(5, "SFWorldMeshObject", "handleShaderSetMaterialMessage() Materials array is null for object " + String.valueOf(this.GUID));
            return;
        }
        dyw[] dywArray = gqh2.ajqa;
        for (int i = 0; i < dywArray.length; ++i) {
            this.zlx.aaa(dywArray[i]);
        }
    }

    private void aaa(enj enj2) {
        dzd dzd2 = new dzd();
        dzd2.alc(enj2.afqc);
        dzd2.ata(enj2.afqe);
        this.zlx.aaa(dzd2);
    }

    private void aaa(gqi gqi2) {
        this.zlx.aab(gqi2.gpt, gqi2.qnt, gqi2.qnz);
    }

    public void aaa(int n, String string, boolean bl, int n2) {
        mnk mnk2 = (mnk)this.MessageDelegator.aae(3585);
        mnk2.blu(this.GUID);
        mnk2.ahm(this.ple);
        mnk2.alc(n);
        mnk2.setShaderName(string);
        if (bl) {
            mnk2.ctb(17);
            mnk2.ayk(true);
        } else {
            mnk2.ctb(18);
            mnk2.bgu(n2);
            mnk2.ayk(false);
        }
        this.MessageDelegator.aaa(mnk2);
    }

    public void aab(int n, int n2, String string) {
        mnl mnl2 = (mnl)this.MessageDelegator.aae(3588);
        mnl2.blu(this.GUID);
        mnl2.ahm(this.ple);
        mnl2.alc(n);
        mnl2.ctc(2);
        mnl2.ctd(n2);
        mnl2.awb(string);
        this.MessageDelegator.aaa(mnl2);
    }

    public void aai(int n, String string, String string2) {
        mnl mnl2 = (mnl)this.MessageDelegator.aae(3588);
        mnl2.blu(this.GUID);
        mnl2.ahm(this.ple);
        mnl2.alc(n);
        mnl2.ctc(1);
        mnl2.awc(string);
        mnl2.awb(string2);
        this.MessageDelegator.aaa(mnl2);
    }

    public void aaa(int n, int n2, dyy dyy2) {
        Object object;
        assert (dyy2 != null);
        if (dyy2.key() != null) {
            object = dyy2.key();
            ((nmh)object).x = 1.0f - ((nmh)object).x;
            ((nmh)object).z = 1.0f - ((nmh)object).z;
            ((nmh)object).btms = 1.0f - ((nmh)object).btms;
        }
        object = (mnj)this.MessageDelegator.aae(3589);
        ((mfr)object).blu(this.GUID);
        ((mnq)object).ahm(this.ple);
        if (n < 0) {
            nhv.aav(0, "SFWorldMeshObject", "sendModifyShaderMaterialRequest() Changing global material in " + String.valueOf(this.GUID));
            nhv.aav(0, "SFWorldMeshObject", "sendModifyShaderMaterialRequest() " + String.valueOf(dyy2));
            ((mnq)object).alc(0);
            ((mnj)object).dto(0);
            if (dyy2.key() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 4);
                ((mnj)object).aaa(dyy2.key());
            }
            if (dyy2.kez() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 1);
                ((mnj)object).aab(dyy2.kez());
            }
            if (dyy2.ghz() > 0.0f) {
                ((mnj)object).dtn(((mnj)object).rkt() | 2);
                ((mnj)object).abu(dyy2.ghz());
            }
        } else {
            ((mnq)object).alc(n);
            ((mnj)object).dto(n2);
            if (dyy2.key() != null) {
                ((mnj)object).dtn(((mnj)object).rkt() | 0x20);
                ((mnj)object).aaa(dyy2.key());
            }
            if (dyy2.kez() != null && !dyy2.kez().isAbsoluteZero()) {
                ((mnj)object).dtn(((mnj)object).rkt() | 8);
                ((mnj)object).aab(dyy2.kez());
            }
            if (dyy2.ghz() > 0.0f) {
                ((mnj)object).dtn(((mnj)object).rkt() | 0x10);
                ((mnj)object).abu(dyy2.ghz());
            }
        }
        this.MessageDelegator.aaa((mfr)object);
    }

    public void aai(int n, String string) {
        mnn mnn2 = (mnn)this.MessageDelegator.aae(3591);
        mnn2.blu(this.GUID);
        mnn2.ahm(this.ple);
        mnn2.dtq(1);
        mnn2.alc(n);
        mnn2.bma(string);
        mnn2.bnj(true);
        this.MessageDelegator.aaa(mnn2);
    }

    @Override
    public void reset() {
        super.reset();
        this.ple = null;
        this.rno = false;
        this.psc = null;
        this.CleanedUp = false;
    }

    public void jsj() {
        this.zmh = true;
        this.rno = false;
        this.sendObjectRemoveRequest();
        this.zms = true;
        if (this.znc && this.psc != null) {
            this.psc = null;
            this.gfb();
        }
        if (this.zmc && this.PhysicsStateSensorGUID != null) {
            this.PhysicsStateSensorGUID = null;
        }
        if (this.zmd && this.pro != null) {
            this.pro = null;
        }
        if (this.zlx != null) {
            this.zlx.cleanUp();
        }
    }

    public dux jsk() {
        return this.zml;
    }

    public void aaa(dux dux2) {
        this.zml = dux2;
    }

    public boolean jsl() {
        return this.zmk;
    }

    public void atf(boolean bl) {
        this.zmk = bl;
    }

    public final boolean jsm() {
        return this.zmp;
    }

    public final void atg(boolean bl) {
        this.zmp = bl;
    }

    @Override
    public String toString() {
        return super.toString() + "WO-> Pos = " + String.valueOf(this.Position) + ", Rot = " + String.valueOf(this.Rotation);
    }

    public dvd jsn() {
        return this.zmv;
    }

    public boolean jso() {
        return this.zmw;
    }

    public void ath(boolean bl) {
        this.zmw = bl;
    }

    public boolean gdk() {
        return this.ppe;
    }

    public void amn(boolean bl) {
        this.ppe = bl;
    }

    public boolean jsp() {
        return this.ppn;
    }

    public void amp(boolean bl) {
        this.ppn = bl;
    }

    public void ati(boolean bl) {
        this.zmo = bl;
    }
}

