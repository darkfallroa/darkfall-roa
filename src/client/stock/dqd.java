// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.framework.object.city.SFCityStructureActionType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public abstract class dqd
extends cgf
implements cgi,
cgj,
cqp,
dua {
    protected static final int ysf = 0;
    protected static final int ysg = 1;
    public static final float ysh = 15.0f;
    private SFPhysicalObject cza = null;
    protected SFVector3 saa = null;
    protected SFVector3 ysi = null;
    protected nir ysj = null;
    protected czb ysk = null;
    protected ckg qvx = null;
    protected boolean ysl = true;
    protected bmk kwc = null;
    protected SFCityServer kwf = null;
    protected cru ysm = null;
    protected boolean ysn = false;
    protected static int nfp = 1;
    protected static int yso = 2;
    protected static int ysp = 3;
    protected static int ysq = 4;
    protected static int ysr = 5;
    protected int kwz = -1;
    protected int yss = 0;
    protected long kxb = 0L;
    protected LinkedList yst = ner.rzo();
    protected int ysu = -1;
    protected boolean sab = false;
    protected boolean ysv = false;
    protected boolean ysw = false;
    protected int ysx = -1;
    protected bbl qvu = null;
    protected boolean Enabled = false;
    private int ysy = 0;
    private double ysz = 0.0;
    protected duc yta;
    protected duc ytb;
    private int kwd = -1;
    private float kxm = 0.0f;
    private float ytc;
    boolean ytd = true;

    public void jii() {
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        return false;
    }

    public bmj jjl() {
        return this.kwc.dzg();
    }

    public void jjm() {
        this.kwc.aaa((bmj)null);
        this.jiw();
    }

    public SFGamelogicInfo$TileRating adf() {
        if (this.kwc == null) {
            return null;
        }
        if (this.kwc.getPosition() == null) {
            return null;
        }
        SFVector3 sFVector3 = this.kwc.getPosition();
        return SFGamelogicInfo.ajq(sFVector3);
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        if (sFPhysicalObject instanceof cru && (cru)sFPhysicalObject == this.ysm) {
            this.jjt();
            return;
        }
        assert (sFPhysicalObject == this.cza);
        assert (this.kwz >= 0);
        SFCityStructureActionType sFCityStructureActionType = this.kwf.aaa(this, this.kwz);
        switch (sFCityStructureActionType) {
            case DISABLE_BUILDING: {
                if (this.Enabled) {
                    this.cqy();
                    break;
                }
                this.fbp();
                break;
            }
            case DOWNGRADE_BUILDING: {
                this.ccz(this.kwz - 1);
                break;
            }
            case DESTROY_BUILDING: {
                if (this.Enabled) {
                    this.cqy();
                }
                this.dyf();
                break;
            }
            case NO_ACTION: {
                nhv.aav(4, "SFStructure", "handleDeadObject() Taking no action!");
                break;
            }
            default: {
                assert (false) : "Unknown operation";
                break;
            }
        }
    }

    public void jjn() {
        if (this.Enabled) {
            this.cqy();
        }
        this.dyf();
    }

    public float dyj() {
        if (this.cza == null) {
            return 0.0f;
        }
        afu afu2 = this.cza.gvz().adb(352);
        return afu2.aom();
    }

    public float getMaxHealth() {
        if (this.cza == null) {
            return 0.0f;
        }
        return this.cza.gvz().adc(352);
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (sFPhysicalObject == this.ysm || this.kwz < 0) {
            return true;
        }
        if (!this.Enabled) {
            if (this.kwf.eas()) {
                return true;
            }
            this.fbp();
            return false;
        }
        return true;
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        if (sFPhysicalObject == this.ysm || this.kwz < 0) {
            return;
        }
        if (!this.Enabled && afu2.getType() == 352) {
            if (this.kwf.aak(this) || !this.kwf.aac(this)) {
                return;
            }
            this.jjv();
            return;
        }
        if (this.ysw) {
            return;
        }
        if (afu2.getType() != 352) {
            return;
        }
        if (afu2.aom() <= 0.0f) {
            return;
        }
        SFPhysicalObject sFPhysicalObject2 = sFPhysicalObject;
        if (sFPhysicalObject2 != this.cza) {
            return;
        }
        int n = this.aak(afu2);
        if (n < 0) {
            return;
        }
        this.afi(n, ysp);
        this.ysw = true;
        this.aad(this.cza, true);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.qvx != null) {
            this.qvx.doTick(this.MessageDelegator.fcs());
        }
        if (!this.yst.isEmpty()) {
            Iterator iterator = this.yst.iterator();
            while (iterator.hasNext()) {
                cru cru2 = (cru)iterator.next();
                if (!cru2.gdz().isReadyToRun()) continue;
                this.aad(cru2);
                iterator.remove();
            }
        }
        if (this.ysv && this.gdx()) {
            this.ysl = false;
            assert (this.ysx >= 0);
            int n = this.kwc.atz(this.ysx);
            assert (n > 0);
            this.afi(n, yso);
            this.kwf.aaa(this, this.kwz, this.ysx);
            this.kwz = this.ysx;
            this.cqy();
            this.ysv = false;
        }
        if (this.sab && this.gdx()) {
            this.sab = false;
            this.kwc.ahu(false);
            this.cqz();
            this.jiu();
        }
    }

    protected void jiu() {
    }

    public int dyg() {
        if (this.kwz < 0) {
            return 0;
        }
        int n = this.kwc.atz(this.kwz);
        assert (n > 0);
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n);
        if (njb2 == null) {
            nhv.aav(5, "SFStructure", "getCurrentPowerLevel() Could NOT get SFResourceListItem!");
            return 0;
        }
        return (int)njb2.sjg();
    }

    public void jiv() {
        this.kwz = -1;
        assert (this.kwc != null);
        if (this.kwc.dzd()) {
            this.jjs();
        }
    }

    public void jik() {
        assert (this.kwc != null);
        this.afi(this.kwc.dyx(), ysq);
        this.ysl = false;
        this.kwz = 0;
        this.kwf.aaa(this, -1, 0);
        if (this.ysm != null) {
            this.yst.add(this.ysm);
            this.ysm = null;
        }
    }

    public void dxt() {
        assert (this.kwc != null);
        if (this.kwc.dxx() < 0) {
            this.jiv();
            return;
        }
        this.ysx = this.kwc.dxx();
        this.kxb = this.kwc.dxy();
        this.kxm = this.kwc.dxz();
        int n = this.kwc.atz(this.ysx);
        assert (n > 0);
        this.afi(n, ysr);
        this.kwf.aaa(this, -1, this.ysx);
        this.kwz = this.ysx;
    }

    public void dyf() {
        assert (this.ysl);
        if (this.ytb != null) {
            nhv.acv("SFStructure", String.format("destroyStructure(): Stopping secondary timer %s", this.ytb));
            this.ytb.stop();
            this.ytb = null;
        }
        if (this.yta != null) {
            nhv.acv("SFStructure", String.format("destroyStructure(): Stopping restoration timer %s", this.yta));
            this.yta.stop();
            this.yta = null;
        }
        if (this.cza == null) {
            nhv.aav(5, "SFStructure", "destroyStructure() PhysicalObject == null");
            return;
        }
        if (!this.gdx()) {
            this.gdv();
        }
        this.aaw(this.cza);
        this.kwf.aaa(this, this.kwz, -1);
        this.kwz = -1;
        this.cza = null;
        this.kwf.aae(this);
        if (this.kwc.dzd()) {
            this.jjs();
        }
    }

    public void ccz(int n) {
        assert (this.kwz >= 0);
        this.ysv = true;
        this.jjr();
        this.ysx = n;
    }

    public void jjo() {
        this.dyf();
        if (this.ysm != null) {
            assert (this.ysm.gdz().isReadyToRun());
            this.jju();
        }
    }

    public void aaw(SFPhysicalObject sFPhysicalObject) {
    }

    public void aax(SFPhysicalObject sFPhysicalObject) {
        float f = this.cza.gvx().adf(352);
        this.aaw(this.cza);
        this.cza = sFPhysicalObject;
        this.cza.gdz().ado(this.kwc.getPosition());
        this.cza.gdz().aag(this.kwc.getRotation());
        this.MessageDelegator.aaa(this.cza);
        this.ysw = false;
        this.aad(this.cza, false);
        this.cza.gvx().aac(352, f);
    }

    protected void cda(int n) {
        if (this.kwc.dyz() == null) {
            return;
        }
        if (this.kwc.dyz().equals("")) {
            return;
        }
        assert (this.cza != null);
        this.ysi = null;
        this.ysj = null;
        this.ysk = null;
        cjc cjc2 = this.cza.gdz();
        if (cjc2 == null) {
            nhv.aav(5, "SFStructure", "createVendor() MO == NULL");
            return;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            nhv.aav(5, "SFStructure", "createVendor() AttMap == null");
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Vendor 01");
        if (afk2 == null) {
            nhv.aav(5, "SFStructure", "createVendor() ATTACHPOINT_STRUCTURE_VENDOR_01 == null");
            assert (false);
            return;
        }
        this.ysj = new nir(afk2.getRotation());
        this.ysj.aco(this.kwc.getRotation());
        this.ysi = nir.aaa(this.kwc.getRotation(), afk2.amy());
        this.ysi.add(this.kwc.getPosition());
        Object object = this.kwc.dyz();
        if (n > 0) {
            object = (String)object + (n + 1);
        }
        object = (String)object + ".xml";
        ++this.ysy;
        hex hex2 = (hex)this.MessageDelegator.aap(20225, this.getGUID(), net.bpak);
        hex2.aws((String)object);
        hex2.setPosition(this.ysi);
        hex2.setRotation(this.ysj);
        hex2.azk(false);
        hex2.avn(true);
        hex2.bgj(this.getGUID());
        hex2.blt(this.ysy);
        this.MessageDelegator.abd(hex2);
    }

    private void aab(hey hey2) {
        if (hey2.lrh() == null) {
            nhv.aav(5, "SFStructure", "handleVendorCreateResponse() Vendor did NOT assemble!");
            return;
        }
        if (hey2.hqo() != this.ysy) {
            nhv.aav(5, "SFStructure", "handleVendorCreateResponse() Vendor Already removed");
            this.aab(hey2.lrh());
            return;
        }
        this.ysk = hey2.lrh();
    }

    private void aab(czb czb2) {
        assert (czb2 != null);
        hfd hfd2 = (hfd)this.MessageDelegator.aap(20227, this.getGUID(), net.bpak);
        hfd2.azl(true);
        hfd2.bjl(czb2.getGUID());
        this.MessageDelegator.abd(hfd2);
    }

    public int coi() {
        return this.kwc.dyx();
    }

    public String coj() {
        return this.kwc.dyy();
    }

    public bmk dxr() {
        return this.kwc;
    }

    public void aab(bmk bmk2) {
        this.kwc = bmk2;
    }

    protected void hkq() {
        cjc cjc2 = this.cza.gdz();
        if (cjc2 == null) {
            nhv.aav(5, "SFStructure", "setupSpawnDelta() MO == NULL");
            this.saa = new SFVector3();
            return;
        }
        Map map2 = afl.acb(cjc2.getFileName());
        if (map2 == null) {
            assert (false);
            nhv.aav(5, "SFStructure", "setupSpawnDelta() AttMap == null");
            this.saa = new SFVector3();
            return;
        }
        afk afk2 = (afk)map2.get("AttachPoint_Structure Spawn Delta");
        if (afk2 == null) {
            assert (false);
            nhv.aav(5, "SFStructure", "setupSpawnDelta() SpawnPoint == null");
            this.saa = new SFVector3();
            return;
        }
        this.saa = new SFVector3(afk2.amy());
        this.saa.z = 0.0f;
        this.saa.x = 0.0f;
    }

    protected void hkp() {
        this.hkq();
        SFVector3 sFVector3 = this.kwc.getPosition();
        sFVector3.subtract(this.saa);
        this.cza.gdz().ado(sFVector3);
        this.cza.gdz().aag(this.kwc.getRotation());
        this.MessageDelegator.aaa(this.cza);
        this.hkr();
        this.sab = true;
        if (this.cza.gvz() == null) {
            return;
        }
        this.ytc = this.cza.gvz().adf(352);
        this.jkb();
    }

    protected void jjp() {
        SFVector3 sFVector3 = this.kwc.getPosition();
        this.cza.gdz().ado(sFVector3);
        this.cza.gdz().aag(this.kwc.getRotation());
        this.MessageDelegator.aaa(this.cza);
        this.hkq();
        if (this.cza.gvz() == null) {
            return;
        }
        this.ytc = this.cza.gvz().adf(352);
        this.jkb();
    }

    protected void jjq() {
        if (this.kwc.isEnabled()) {
            this.Enabled = false;
            this.cqz();
        } else {
            this.Enabled = true;
            this.cqy();
        }
        this.cza.gvz().aac(352, this.kwc.dyj());
    }

    private void aaj(SFVector3 sFVector3, SFVector3 sFVector32) {
        assert (this.cza != null);
        cjc cjc2 = this.cza.gdz();
        this.qvx = new ckg();
        this.qvx.ams(true);
        this.qvx.amt(false);
        this.qvx.aad(cjc2);
        this.qvx.setMessageDelegator(this.MessageDelegator);
        this.qvx.aeh(15.0);
        this.qvx.adw(sFVector3);
        this.qvx.aan(this.kwc.getRotation());
        this.qvx.ady(sFVector32);
        this.qvx.aao(this.kwc.getRotation());
        this.qvx.setStartTime(this.MessageDelegator.fcs().TotalTime);
        this.qvx.initialize();
    }

    private void aak(SFVector3 sFVector3, SFVector3 sFVector32) {
        gdl gdl2 = (gdl)this.MessageDelegator.aap(1038, this.cza.getGUID(), this.cza.getGUID());
        gdl2.StartPosition = sFVector3;
        gdl2.EndPosition = sFVector32;
        gdl2.aivs = this.kwc.getRotation();
        gdl2.aivt = this.kwc.getRotation();
        gdl2.Duration = 15.0;
        gdl2.StartTime = this.MessageDelegator.fcs().TotalTime;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 15.0f;
        gxo2.aiwv = gdl2;
        this.MessageDelegator.abd(gxo2);
    }

    protected void hkr() {
        assert (this.cza != null);
        assert (this.saa != null);
        SFVector3 sFVector3 = this.kwc.getPosition();
        sFVector3.subtract(this.saa);
        this.aaj(sFVector3, this.kwc.getPosition());
        this.aak(sFVector3, this.kwc.getPosition());
    }

    protected void jjr() {
        assert (this.cza != null);
        assert (this.saa != null);
        SFVector3 sFVector3 = this.kwc.getPosition();
        sFVector3.subtract(this.saa);
        this.aaj(this.kwc.getPosition(), sFVector3);
        this.aak(this.kwc.getPosition(), sFVector3);
    }

    public boolean gdx() {
        if (this.qvx == null) {
            return true;
        }
        return this.qvx.gdx();
    }

    protected void gdv() {
    }

    public boolean dyl() {
        if (this.ysn) {
            return false;
        }
        if (this.ysm != null && !this.ysm.gdz().isReadyToRun()) {
            return false;
        }
        return this.ysl;
    }

    public SFCityServer dxv() {
        return this.kwf;
    }

    public void aab(SFCityServer sFCityServer) {
        this.kwf = sFCityServer;
    }

    private void jjs() {
        assert (this.kwc.dzd());
        this.ysn = true;
        eqj eqj2 = (eqj)this.MessageDelegator.aap(19457, this.getGUID(), net.bpae);
        eqj2.aai(this.kwc.dze());
        eqj2.blt(nfp);
        eqj2.avn(true);
        eqj2.setPosition(this.kwc.getPosition());
        eqj2.setRotation(this.kwc.getRotation());
        eqj2.bgj(this.getGUID());
        this.MessageDelegator.abd(eqj2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19458: {
                this.aab((eqk)sFMessageBase);
                break;
            }
            case 20226: {
                this.aab((hey)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aab(eqk eqk2) {
        if (eqk2.hqo() != nfp) {
            super.receiveMessage(eqk2);
            return;
        }
        this.ysn = false;
        this.ysm = eqk2.kra();
        if (this.ysm == null) {
            nhv.aav(5, "SFStructure", "handleBuildingCreateResponse() Could not assemble rubble.");
            assert (false);
            return;
        }
        this.ysm.aaa(this);
        this.MessageDelegator.aaa(this.ysm);
    }

    private void jjt() {
        this.jju();
    }

    private void jju() {
        if (this.ysm == null) {
            return;
        }
        this.aad(this.ysm);
        this.ysm = null;
    }

    private void aad(cru cru2) {
        eqp eqp2 = (eqp)this.MessageDelegator.aap(19459, this.getGUID(), net.bpae);
        eqp2.awm(cru2.getGUID());
        eqp2.avq(true);
        this.MessageDelegator.abd(eqp2);
        this.MessageDelegator.aoi(cru2.getGUID());
    }

    protected void aaa(SFPhysicalObject sFPhysicalObject, float f, SFAttributeTypes$AttributeBlockingTypes sFAttributeTypes$AttributeBlockingTypes) {
        azw azw2 = new azw();
        azw2.aiu(this.MessageDelegator.kbu());
        azw2.abc(f);
        azw2.aou(1);
        azw2.aot(352);
        azw2.aow(0);
        azw2.aiv(this.getGUID());
        azw2.aox(sFPhysicalObject.getResourceType());
        azw2.aoy(SFSkillConstants.vym);
        azw2.aoz(bsb.mqq);
        azw2.apa(1);
        azw2.aaa(sFAttributeTypes$AttributeBlockingTypes);
        sFPhysicalObject.gvz().aaa((azx)azw2);
    }

    protected void aad(SFPhysicalObject sFPhysicalObject, boolean bl) {
        if (sFPhysicalObject == null || sFPhysicalObject.gdz() == null) {
            return;
        }
        aga aga2 = (aga)sFPhysicalObject.gvx().acx(352);
        assert (aga2 != null);
        if (bl) {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NEGATIVE_CHANGES);
        } else {
            aga2.aaa(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    protected int aaj(afu afu2) {
        if (!this.kwc.dzk()) {
            return 0;
        }
        int n = this.kwc.aua(this.kwz);
        if (n == 0) {
            return 0;
        }
        return 0;
    }

    protected int aak(afu afu2) {
        assert (afu2.getType() == 352);
        if (!this.kwc.dzk()) {
            return -1;
        }
        assert (this.kwz >= 0);
        int n = this.kwc.aua(this.kwz);
        if (n <= 0) {
            return -1;
        }
        ++n;
        float f = afu2.aom();
        float f2 = afu2.anf().adc(352);
        assert (f2 > 0.0f);
        if (f > f2) {
            f = f2;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        float f3 = f / f2;
        f3 = 1.0f - f3;
        float f4 = n;
        int n2 = (int)(f4 * f3);
        if (n2 > n - 1) {
            n2 = n - 1;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 == this.yss) {
            return -1;
        }
        this.yss = n2;
        return this.kwc.abw(n2, this.kwz);
    }

    public int dxx() {
        return this.kwz;
    }

    public void aue(int n) {
        this.kwz = n;
    }

    public long dxy() {
        return this.kxb;
    }

    public void aau(long l) {
        this.kxb = l;
    }

    private int cdb(int n) {
        if (!this.kwf.dxi().isFaction()) {
            return n;
        }
        return SFResourceConstants.aab(n, this.kwf.eae());
    }

    private void afi(int n, int n2) {
        this.afg(this.cdb(n), n2);
    }

    protected void afg(int n, int n2) {
    }

    public bbl gwy() {
        return null;
    }

    protected double jiq() {
        return 0.0;
    }

    protected void jjv() {
        double d;
        if (this.yta != null) {
            nhv.acv("SFStructure", String.format("startEnableTimer(): Stopping timer %s", this.yta));
            this.yta.stop();
            this.yta = null;
        }
        if ((d = this.jiq()) <= 0.0) {
            this.jjw();
            return;
        }
        this.yta = new duc(1.0, this, 0);
        this.yta.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.yta);
        this.afh(12816, SFStructureStatus.RESTORING.ordinal());
        this.abf(12800, (float)d);
        nhv.acv("SFStructure", String.format("startEnableTimer(): New timer %s started with time %f", this.yta, d));
    }

    @Override
    public void aha(int n) {
        if (n == 0) {
            if (this.kwf != null && this.kwf.aak(this)) {
                return;
            }
            float f = this.adf(12800);
            if ((f -= 1.0f) <= 0.0f) {
                this.jjw();
            } else {
                this.abf(12800, f);
            }
        } else if (n == 1) {
            float f = this.adf(12832);
            if ((f -= 1.0f) <= 0.0f) {
                this.jjx();
            } else {
                this.abf(12832, f);
            }
        }
    }

    private void jjw() {
        nhv.acv("SFStructure", String.format("onRestorationTimerFinished(): Timer %s", this.yta));
        if (this.yta != null) {
            nhv.acv("SFStructure", String.format("onRestorationTimerFinished(): Stopping timer %s", this.yta));
            this.yta.stop();
            this.yta = null;
        }
        this.afh(12816, SFStructureStatus.ENABLED.ordinal());
        this.abf(12800, -1.0f);
        this.cqz();
    }

    protected void jjx() {
        nhv.acv("SFStructure", String.format("onSecondaryTimerFinished(): Timer %s", this.ytb));
        if (this.ytb != null) {
            nhv.acv("SFStructure", String.format("onSecondaryTimerFinished(): Stopping timer %s", this.ytb));
            this.ytb.stop();
            this.ytb = null;
        }
        this.abf(12832, -1.0f);
    }

    protected void cqz() {
        assert (!this.Enabled);
        this.Enabled = true;
        this.cda(this.kwz);
        bbl bbl2 = this.gwy();
        if (bbl2 == null) {
            nhv.aav(5, "SFStructure", "enable() No structureinfo");
            return;
        }
        this.jjy();
        this.hil();
        this.hik();
        this.ajy(this.kwf.dxf());
        this.aaq(this.kwf.ebv());
        this.aan(this.kwf.ebt());
        this.aao(this.kwf.ebu());
        this.kwf.aaf(this);
        this.ask(true);
        this.jjz();
        this.afh(12816, SFStructureStatus.ENABLED.ordinal());
        this.abf(12800, -1.0f);
    }

    public void jjy() {
        List list = this.kwc.dzh();
        ArrayList arrayList = new ArrayList(list);
        arrayList.addAll(pzk.aac(this, this.gwy().cor()));
        this.kwf.aab(this, arrayList);
    }

    protected void ask(boolean bl) {
        if (this.cza == null) {
            nhv.aav(5, "SFStructure", "setActiveFlag() PhysicalObject == null");
            return;
        }
        afs afs2 = this.cza.gvx().acz(1280);
        if (afs2 == null) {
            nhv.aav(5, "SFStructure", "setActiveFlag() Could NOT get active attribute!");
            return;
        }
        afs2.acc(bl);
    }

    protected void fbp() {
        if (this.cza == null) {
            nhv.aav(5, "SFStructure", "enableAttributeNotification() PhysicalObject is null!");
            return;
        }
        afm afm2 = this.cza.gvx().acx(352);
        if (afm2 == null) {
            nhv.aav(5, "SFStructure", "enableAttributeNotification() No Health Attribute!");
            return;
        }
        if (!(afm2 instanceof afy)) {
            nhv.aav(5, "SFStructure", "enableAttributeNotification() Health NOT limited float attribute");
            return;
        }
        afy afy2 = (afy)afm2;
        afy2.acd(true);
    }

    public void cqy() {
        assert (this.Enabled);
        this.Enabled = false;
        this.kwf.aad(this);
        if (!this.ysv && pzk.ulb() != null) {
            pzk.ulb().aaj(this);
        }
        if (this.ysk != null) {
            this.aab(this.ysk);
            this.ysk = null;
        }
        this.kwf.aag(this);
        this.ysz = this.MessageDelegator.fcs().TotalTime;
        this.ask(false);
        this.fbp();
        if (this.yta != null) {
            nhv.acv("SFStructure", String.format("disable(): Stopping restoration timer %s", this.yta));
            this.yta.stop();
            this.yta = null;
        }
        this.afh(12816, SFStructureStatus.DISABLED.ordinal());
        this.abf(12800, -1.0f);
    }

    public void jjz() {
        if (this.cza == null) {
            return;
        }
        int n = 352;
        if (this.cza.gvz() == null) {
            return;
        }
        this.jka();
        SFCityServer$InvulnerableState sFCityServer$InvulnerableState = this.kwf.ebz();
        if (this instanceof dqb) {
            sFCityServer$InvulnerableState = this.kwf.wqr() ? SFCityServer$InvulnerableState.Active : SFCityServer$InvulnerableState.Invulnerable;
        }
        switch (sFCityServer$InvulnerableState) {
            case Invulnerable: {
                aga aga2;
                if (!(this instanceof dqa) && (aga2 = (aga)this.cza.gvx().acx(352)).apk().equals((Object)SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING)) {
                    this.aad(this.cza, true);
                }
                if (!(this.dyj() >= this.ytc)) break;
                this.cza.gvz().aac(352, this.ytc);
                break;
            }
            default: {
                aga aga3;
                if (!(this instanceof dqa) && ((aga3 = (aga)this.cza.gvx().acx(352)).apk().equals((Object)SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES) || aga3.apk().equals((Object)SFAttributeTypes$AttributeBlockingTypes.BLOCK_NEGATIVE_CHANGES))) {
                    this.aad(this.cza, false);
                }
                if (!(this.dyj() >= this.ytc)) break;
                this.cza.gvz().aac(352, this.ytc);
            }
        }
    }

    private void jka() {
        if (this.cza instanceof cru) {
            cru cru2 = (cru)this.cza;
            cru2.aac(this.kwf.ebz());
        }
    }

    private void jkb() {
        if (this.cza instanceof cru) {
            cru cru2 = (cru)this.cza;
            cru2.aac(this.kwf.ebz());
            cru2.aai(this);
        }
    }

    public SFPhysicalObject gbc() {
        return this.cza;
    }

    public void axc(SFGUID sFGUID) {
    }

    public void axd(SFGUID sFGUID) {
    }

    public void aaq(Set set2) {
    }

    public void hik() {
    }

    public void axe(SFGUID sFGUID) {
    }

    public void axf(SFGUID sFGUID) {
    }

    public void axg(SFGUID sFGUID) {
    }

    public void axh(SFGUID sFGUID) {
    }

    public void hil() {
    }

    public void aan(Set set2) {
    }

    public void aao(Set set2) {
    }

    public void ajy(SFGUID sFGUID) {
    }

    public void afx(boolean bl) {
    }

    public double jkc() {
        return this.ysz;
    }

    public void afj(double d) {
        this.ysz = d;
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public SFCityElementAddOnAdditionValidationResult dyk() {
        if (this.kwc.dzg() != null) {
            return SFCityElementAddOnAdditionValidationResult.STRUCTURE_ALREADY_HAS_AN_ADD_ON;
        }
        return this.isEnabled() ? SFCityElementAddOnAdditionValidationResult.OK : SFCityElementAddOnAdditionValidationResult.STRUCTURE_IS_DISABLED;
    }

    public void jiw() {
        this.jjy();
    }

    public void jkd() {
        this.fbo();
        if (this.yta != null) {
            this.yta.stop();
            this.yta = null;
        }
        this.cqz();
    }

    public void fbo() {
        this.fbp();
        if (this.cza == null) {
            return;
        }
        ((aga)this.cza.gvz().adb(352)).aoy();
    }

    protected void abf(int n, float f) {
        if (this.cza == null) {
            return;
        }
        if (this.cza.gvz() == null) {
            return;
        }
        afm afm2 = this.cza.gvz().acx(n);
        if (afm2 == null) {
            afm2 = new afu();
            afm2.setType(n);
            afm2.aae(Float.valueOf(f));
            this.cza.gvz().aab(afm2);
        } else {
            this.cza.gvz().aac(n, f);
        }
    }

    protected void afh(int n, int n2) {
        if (this.cza == null) {
            return;
        }
        if (this.cza.gvz() == null) {
            return;
        }
        afm afm2 = this.cza.gvz().acx(n);
        if (afm2 == null) {
            afm2 = new afx();
            afm2.setType(n);
            afm2.aae(n2);
            this.cza.gvz().aab(afm2);
        } else {
            this.cza.gvz().aam(n, n2);
        }
    }

    private void aau(int n, SFGUID sFGUID) {
        if (this.cza == null) {
            return;
        }
        if (this.cza.gvz() == null) {
            return;
        }
        afm afm2 = this.cza.gvz().acx(n);
        if (afm2 == null) {
            afm2 = new afw();
            afm2.setType(n);
            afm2.aae(sFGUID);
            this.cza.gvz().aab(afm2);
        } else {
            this.cza.gvz().aab(n, sFGUID);
        }
    }

    protected float adf(int n) {
        if (this.cza == null) {
            return -1.0f;
        }
        if (this.cza.gvz() == null) {
            return -1.0f;
        }
        afu afu2 = this.cza.gvz().adb(n);
        if (afu2 == null) {
            return -1.0f;
        }
        return afu2.aom();
    }

    public void aaa(SFPhysicalObject sFPhysicalObject) {
        this.cza = sFPhysicalObject;
        if (sFPhysicalObject != null) {
            this.jke();
        }
    }

    protected void jke() {
        if (this.kwf.dxi().isFaction()) {
            this.jkf();
        }
        this.aau(12848, this.kwf.getGUID());
    }

    public void jkf() {
        this.afh(11136, this.kwf.eae().ordinal());
    }

    public void atw(int n) {
        this.kwd = n;
    }

    public int dxq() {
        return this.kwd;
    }

    public void aom(float f) {
        if (this.ytb != null) {
            nhv.acv("SFStructure", String.format("setSecondaryTimerAttribute(): Stopping timer %s", this.ytb));
            this.ytb.stop();
            this.ytb = null;
        }
        if (f <= 0.0f) {
            return;
        }
        this.ytb = new duc(1.0, this, 1);
        this.ytb.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.ytb);
        this.abf(12832, f);
        nhv.acv("SFStructure", String.format("setSecondaryTimerAttribute(): New timer %s started with time %f", this.ytb, Float.valueOf(f)));
    }

    public boolean dym() {
        return this.sab;
    }

    public boolean dyn() {
        return this.ysv;
    }

    public float dxz() {
        return this.kxm;
    }

    public void afr(float f) {
        this.kxm = f;
    }

    public int jkg() {
        if (this.cza != null) {
            return this.cza.getResourceType();
        }
        return this.cdb(this.kwc.dyx());
    }
}

