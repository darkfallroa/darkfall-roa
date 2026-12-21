// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.framework.object.city.SFCityStructureActionType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.admin.SFAdminCityStructureOperationType;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public abstract class SFCityServer
extends bmd
implements dua {
    private ana kyo = new ana();
    public static boolean kyp = true;
    protected static boolean kyq = false;
    private bmo kyr = null;
    protected dqa kys = null;
    private nea kyt = ner.rzp();
    private double kyu = -1.7976931348623157E308;
    private double kyv = -1.7976931348623157E308;
    private static final double kyw = 86400.0;
    private static final double kyx = 60.0;
    private boolean kyy = true;
    protected boolean kyz = false;
    protected boolean kza = true;
    protected int kzb = 0;
    private SFRaceAlliance dnn = SFRaceAlliance.UNKNOWN;
    private long kzc = -1L;
    protected int dah = 1;
    protected Map kzd = ner.rzk();
    protected bme kze = null;
    private Map kzf = ner.rzk();
    protected Set kzg = ner.rzl();
    protected Set kzh = ner.rzl();
    protected Set kzi = ner.rzl();
    protected SFGuardTowerKOSPolicy kzj = SFGuardTowerKOSPolicy.NeverAttack;
    public bmi kzk = null;
    protected List kzl = null;
    protected SFGUID kzm = null;
    private duc kzn;
    private duc kzo = new duc(1.0, this, 1);
    private mbk kzp = null;
    private SFGUID fid;
    protected bnb kzq;
    private List kzr = ner.rzj();
    private static final int kzs = 0;
    private static final int kzt = 1;
    private static final int cjnv = 2;
    private static final double cjnw = 300.0;
    private duc cjnx = null;
    protected float kzu = 0.0f;
    protected float kzv = 0.0f;

    public SFRaceAlliance eae() {
        return this.dnn;
    }

    public boolean eaf() {
        if (this.dnn == null) {
            return false;
        }
        return this.dnn != SFRaceAlliance.UNKNOWN;
    }

    public boolean wqp() {
        return false;
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        this.dnn = sFRaceAlliance;
    }

    public void eag() {
    }

    public void eah() {
    }

    public boolean eai() {
        return this.kys != null && this.kys.jim() != null;
    }

    public void eaj() {
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.GUID, this.GUID);
        this.aab(gja2);
    }

    public void aaa(int n, float f, SFGUID sFGUID, boolean bl, float f2) {
    }

    public void eak() {
        int n = this.dxi().getMapMarkerResourceType();
        gwz gwz2 = (gwz)this.MessageDelegator.aap(11119, this.GUID, net.bpgu);
        gwz2.pjv = this.getGUID();
        gwz2.DisplayName = this.dxa();
        gwz2.Position = this.dxc();
        if (this.dxi().isClan() && this.dxh() != null && !this.dxh().isEmpty()) {
            gwz2.dnm = this.dxh();
        }
        if (this.dxi().isFaction() && this.eaf()) {
            gwz2.aad(this.eae());
        }
        gwz2.ResourceType = n;
        gwz2.ajwp = 0;
        this.MessageDelegator.abd(gwz2);
        this.uno();
        if (this.kyr != null) {
            this.kyr.via();
        }
    }

    protected void uno() {
        qbz qbz2 = qbz.uph();
        if (qbz2 == null) {
            return;
        }
        String string = this.dxa();
        if (string == null || string.isEmpty()) {
            return;
        }
        if (this.dxi().isFaction()) {
            SFRaceAlliance sFRaceAlliance = this.eae();
            boolean bl = this.eaf();
            qbz2.aab(string, null, bl ? sFRaceAlliance.ordinal() : 0, bl ? sFRaceAlliance.dsz() : null);
        } else if (this.dxi().isClan()) {
            qbz2.aab(string, this.dxf(), 0, this.dxh());
        }
    }

    public void abl(List list) {
        assert (list != null);
        int n = 0;
        this.kzl = ner.dwb(list.size());
        for (bmk bmk2 : list) {
            bmk2.dyu();
            bmi bmi2 = null;
            if (bmk2.dyv()) {
                bmi2 = new bmi(bmk2);
                this.aaa(bmi2);
            } else {
                bmi bmi3 = new bmi(bmk2);
                this.kzl.add(bmi3);
                bmi2 = bmi3;
            }
            bmi2.atw(n);
            ++n;
        }
        assert (this.kzk != null) : "A Stone Element is REQUIRED for a city";
    }

    private void aaa(bmi bmi2) {
        this.kzk = bmi2;
    }

    public bmi akb(SFGUID sFGUID) {
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dyi().getGUID().equals(sFGUID)) continue;
            return bmi2;
        }
        return null;
    }

    public bmi efq(int n) {
        if (this.kzl == null || n <= 0) {
            return null;
        }
        for (bmi bmi2 : this.kzl) {
            int n2;
            if (bmi2 == null || bmi2.dxr() == null || bmi2.dyi() == null || !bmi2.dxw() || (n2 = bmi2.dxr().dyx()) != n && !SFResourceConstants.adz(n2, n)) continue;
            return bmi2;
        }
        return null;
    }

    public dqd bzi(String string) {
        if (this.kzl == null || string == null) {
            return null;
        }
        for (bmi bmi2 : this.kzl) {
            dqd dqd2;
            if (bmi2 == null || bmi2.dyi() == null || !(dqd2 = bmi2.dyi()).isEnabled() || dqd2.gwy() == null || !string.equals(dqd2.gwy().uko())) continue;
            return dqd2;
        }
        return null;
    }

    protected bmi auh(int n) {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dxq() != n) continue;
            return bmi2;
        }
        return null;
    }

    public void aad(bml bml2) {
        this.gql = bml2.dxa();
        this.ajx(null);
        this.ajh(null);
        this.gqo = bml2.dxb();
        this.gqn = bml2.dxc();
        this.atu(bml2.dxg());
        this.abl(bml2.dzu());
        this.eap();
        this.eal();
    }

    private void eal() {
        this.kzo.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.kzo);
    }

    public void eam() {
        this.ean();
        for (SFMessageBase sFMessageBase : this.kzr) {
            nhv.acv("SFCityServer", "finishInitializing(): About to process pending message of type " + sFMessageBase.kor());
            this.receiveMessage(sFMessageBase);
        }
        this.kzr.clear();
        this.cjnx = new duc(300.0, this, 2);
        this.cjnx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.cjnx);
    }

    protected abstract void ean();

    private void eao() {
        this.eax();
        for (bmi bmi2 : this.kzl) {
            bmi2.aab(this);
            bmi2.setMessageDelegator(this.MessageDelegator);
            if (!this.aui(bmi2.kwc.dyx())) {
                bmi2.kwc.aue(-1);
            }
            bmi2.dxt();
            this.kyt.put(bmi2.dxr().dyx(), bmi2);
        }
    }

    protected boolean aui(int n) {
        return true;
    }

    private void eap() {
        for (bmi bmi2 : this.kzl) {
            bmi2.aab(this);
            bmi2.setMessageDelegator(this.MessageDelegator);
            bmi2.dxs();
            this.kyt.put(bmi2.dxr().dyx(), bmi2);
        }
        this.eax();
    }

    public boolean eaq() {
        return this.kzo == null;
    }

    public void aaa(mbk mbk2) {
        this.aev(mbk2.aggw.dxa());
        this.abs(mbk2.aggw.dxc());
        this.abo(mbk2.aggw.dxb());
        this.atu(mbk2.aggw.dxg());
        this.abl(mbk2.aggw.dzu());
        this.aht(mbk2.aggw.dzv());
        this.aat(mbk2.aggw.dxe());
        if (mbk2.kzm != null) {
            amm amm2 = new amm();
            amm2.fai = mbk2.kzm.getObjectSpaceGUID();
            amm2.ehv = 4;
            ged ged2 = (ged)this.MessageDelegator.aap(26884, this.getGUID(), net.bozf);
            ged2.acom = true;
            ged2.dpi = amm2;
            this.MessageDelegator.abd(ged2);
        }
        this.kzc = mbk2.kzc;
        this.ajx(mbk2.ngk);
        this.ajh(mbk2.ngj);
        this.aad(SFRaceAlliance.getRaceAllianceFromOrdinal(mbk2.afsf));
        this.aaf(mbk2);
        this.kzu = mbk2.kzu;
        this.kzv = mbk2.kzv;
        this.eao();
        if (this.aab(mbk2)) {
            this.kzn = new duc(1.0, this, 0);
            this.kzn.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.kzn);
            this.kzp = mbk2;
        }
        this.eal();
        this.eaz();
    }

    private void aaf(mbk mbk2) {
        if (mbk2 == null) {
            return;
        }
        if (this.dxi() == null || !this.dxi().isFaction()) {
            return;
        }
        if (!mbk2.qsf()) {
            return;
        }
        nhv.aav(4, "SFCityServer", "TERRITORY RESIDUE: lawful holding '" + this.dxa() + "' (" + String.valueOf((Object)this.dxi()) + ") carries a persisted clan owner " + String.valueOf(mbk2.ngk) + " ('" + mbk2.ngj + "') -- IGNORED, the holding is race-ownable and comes up " + (mbk2.qsg() ? "race-owned" : "neutral") + ". No live clan ownership exists; nothing was written.");
    }

    protected abstract boolean aab(mbk var1);

    private void aaa(gee gee2) {
        amm amm2 = gee2.dpi;
        if (amm2 == null) {
            nhv.aav(5, "SFCityServer", "handleObjectInfoManagerLookupPlayerResponseMessage : (Validate City Mayor) KEY IS NULL!");
            assert (false);
            return;
        }
        int n = amm2.fai;
        SFGUID sFGUID = net.dwn(n);
        aml[] amlArray = gee2.aiww;
        if (amlArray == null || amlArray.length == 0 || amlArray[0] == null) {
            nhv.aav(5, "SFCityServer", "handleObjectInfoManagerLookupPlayerResponseMessage :(Validate City Mayor) PSOGUID " + String.valueOf(sFGUID) + " has been expired so there is not city mayor anymore.");
            return;
        }
        this.akc(sFGUID);
    }

    public void aac(mbk mbk2) {
        mbk2.fid = this.bol();
        bmk[] bmkArray = new bmk[this.kzl.size() + 1];
        int n = 0;
        for (bmi bmi2 : this.kzl) {
            bmi2.dxo();
            bmkArray[n] = bmi2.dxr();
            ++n;
        }
        this.kzk.dxo();
        bmkArray[n] = this.kzk.dxr();
        bml bml2 = new bml();
        bml2.aaa(bmkArray);
        bml2.aev(this.dxa());
        bml2.abs(this.dxc());
        bml2.abo(this.dxb());
        bml2.atu(this.dxg());
        bml2.aug(this.dxi().ordinal());
        bml2.aht(this.dxd());
        bml2.aat(this.dxe());
        mbk2.aggw = bml2;
        mbk2.lms = this.getGUID();
        mbk2.ngk = this.dxf();
        mbk2.kzm = this.ear();
        mbk2.ngj = this.dxh();
        if (this.eae() != null) {
            mbk2.afsf = this.eae().ordinal();
        }
        mbk2.kzu = this.kzu;
        mbk2.kzv = this.kzv;
        mbk2.kzc = this.kzc;
    }

    private SFGUID ear() {
        return this.kzm;
    }

    private void akc(SFGUID sFGUID) {
        this.kzm = sFGUID;
    }

    private boolean akd(SFGUID sFGUID) {
        if (this.kzm != null && sFGUID != null && this.kzm.getObjectSpaceGUID() == sFGUID.getObjectSpaceGUID()) {
            this.kzm = null;
            return true;
        }
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.kze = new bme(this, this.MessageDelegator);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.kze != null) {
            this.kze.cleanUp();
        }
        if (this.cjnx != null) {
            this.cjnx.stop();
            this.MessageDelegator.aoi(this.cjnx.getGUID());
            this.cjnx = null;
        }
    }

    public boolean eas() {
        if (!this.kyz) {
            return false;
        }
        return this.kyu + 86400.0 <= this.MessageDelegator.fcs().TotalTime;
    }

    protected void eat() {
        this.kyu = -1.7976931348623157E308;
        this.kyv = -1.7976931348623157E308;
    }

    private boolean eau() {
        return this.kyv + 60.0 <= this.MessageDelegator.fcs().TotalTime;
    }

    private float eav() {
        return (float)(this.kyu + 86400.0 - this.MessageDelegator.fcs().TotalTime);
    }

    private float eaw() {
        return (float)(this.kyv + 60.0 - this.MessageDelegator.fcs().TotalTime);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kov() == 17408) {
            assert (this.kzk != null);
            assert (this.kzk.dyi() != null);
            boolean bl = this.kzk.dyi().aaa(sFMessageBase, this);
            assert (bl);
        }
        switch (sFMessageBase.kor()) {
            case 18691: {
                this.aaa((ewu)sFMessageBase);
                break;
            }
            case 18693: {
                this.aaa((exh)sFMessageBase);
                break;
            }
            case 18744: {
                this.aab((ext)sFMessageBase);
                break;
            }
            case 18742: {
                nhv.aav(5, "SFCityServer", "Message SFCITY TERRITORY CONTROL REQUEST MESSAGE HAS BEEN REMOVED.");
                break;
            }
            case 18741: {
                this.aaa((ewn)sFMessageBase);
                break;
            }
            case 18732: {
                this.aaa((evk)sFMessageBase);
                break;
            }
            case 18704: {
                this.aaa((evo)sFMessageBase);
                break;
            }
            case 18718: {
                this.aaa((evm)sFMessageBase);
                break;
            }
            case 18720: {
                this.aaa((eww)sFMessageBase);
                break;
            }
            case 18735: {
                this.aaa((ewi)sFMessageBase);
                break;
            }
            case 7193: {
                this.aab((gja)sFMessageBase);
                break;
            }
            case 7192: {
                this.aab((gjh)sFMessageBase);
                break;
            }
            case 26885: {
                this.aaa((gee)sFMessageBase);
                break;
            }
            case 32774: {
                this.aaa((ekx)sFMessageBase);
                break;
            }
            case 32775: {
                this.aaa((eky)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected void aaa(cgf cgf2, SFMessageBase sFMessageBase, String string) {
        if (cgf2 == null) {
            if (this.kzr.contains(sFMessageBase)) {
                nhv.acz("SFCityServer", string + ": Message of type " + sFMessageBase.kor() + " could not be handled! No manager found.");
            } else {
                this.kzr.add(sFMessageBase);
            }
            return;
        }
        cgf2.receiveMessage(sFMessageBase);
    }

    private void aab(gja gja2) {
        mbk mbk2 = new mbk();
        this.aac(mbk2);
        mbl mbl2 = new mbl(mbk2);
        gjg gjg2 = (gjg)this.MessageDelegator.aap(7191, this.getGUID(), net.tzr);
        gjg2.nhn = this.dah;
        this.kzf.put(this.dah, gja2);
        gjg2.fox = mbk2.fid.getObjectSpaceGUID();
        gjg2.Sequence = mbk2.fid.getObjectGUID();
        gjg2.aae(SFPersistenceStorableCategory.CITY);
        gjg2.fus = mbl2;
        this.MessageDelegator.abc(gjg2);
        ++this.dah;
    }

    private void aab(gjh gjh2) {
        gja gja2 = (gja)this.kzf.remove(gjh2.nhn);
        if (gja2 == null) {
            nhv.aav(5, "SFCityServer", "handlePersistenceManagerStoreObjectResponseMessage: No SaveRequest found for tag " + gjh2.nhn);
            return;
        }
        gjb gjb2 = (gjb)this.MessageDelegator.aap(7194, this.getGUID(), gja2.aej());
        gjb2.nhn = gja2.nhn;
        gjb2.agf = gjh2.agf;
        this.MessageDelegator.abc(gjb2);
    }

    private void aaa(ewi ewi2) {
        ewj ewj2 = (ewj)this.MessageDelegator.aap(18736, this.getGUID(), ewi2.aej());
        nhz nhz2 = this.ebo();
        if (nhz2 != null) {
            ewj2.aggx = (SFVector3)nhz2.bszv;
            ewj2.aggy = (Integer)nhz2.bszw;
        }
        this.MessageDelegator.aab(ewi2, ewj2);
        this.MessageDelegator.abd(ewj2);
    }

    private void aaa(eww eww2) {
        int n = eww2.aft;
        ewx ewx2 = (ewx)this.MessageDelegator.aap(18721, this.getGUID(), eww2.aej());
        this.MessageDelegator.aab(eww2, ewx2);
        switch (n) {
            case 0: {
                if (eww2.dbz == null) {
                    ewx2.agn = 3;
                    this.MessageDelegator.abd(ewx2);
                    return;
                }
                if (this.kzm != null && eww2.dbz.getObjectSpaceGUID() == this.kzm.getObjectSpaceGUID()) {
                    ewx2.agn = 2;
                    this.MessageDelegator.abd(ewx2);
                    break;
                }
                this.akc(eww2.dbz);
                ewx2.agn = 0;
                this.MessageDelegator.abd(ewx2);
                break;
            }
            case 2: {
                ewx2.agn = 0;
                ewx2.kzm = this.ear();
                this.MessageDelegator.abd(ewx2);
                break;
            }
            case 1: {
                SFGUID sFGUID = this.ear();
                if (sFGUID == null) {
                    ewx2.agn = 4;
                    this.MessageDelegator.abd(ewx2);
                    return;
                }
                if (!this.akd(eww2.dbz)) {
                    ewx2.agn = 5;
                    this.MessageDelegator.abd(ewx2);
                    return;
                }
                ewx2.agn = 0;
                this.MessageDelegator.abd(ewx2);
            }
        }
    }

    private void aaa(evm evm2) {
        evn evn2 = (evn)this.MessageDelegator.aap(18719, this.getGUID(), evm2.aej());
        SFGUID sFGUID = evm2.ager;
        SFGUID sFGUID2 = evm2.ages;
        int n = evm2.aget;
        SFGUID sFGUID3 = this.dxf();
        if (!sFGUID3.equals(sFGUID2)) {
            evn2.agn = 0;
            this.MessageDelegator.abd(evn2);
            return;
        }
        if (n < SFClanAccessLevelType.getRequiredRankToSeeCityPopulation().ordinal()) {
            evn2.agn = 1;
            this.MessageDelegator.abd(evn2);
            return;
        }
        int n2 = evm2.afxe;
        Set set2 = this.kys.gxb();
        if (n2 > set2.size() || n2 < 0) {
            n2 = 0;
        }
        int n3 = 0;
        n3 = (evm2.ageu & evm.agep) > 0 ? set2.size() : (evm2.afxf + n2 <= set2.size() ? evm2.afxf : evm2.afxf - (evm2.afxf - (set2.size() - n2)));
        SFGUID[] sFGUIDArray = new SFGUID[n3];
        SFGUID[] sFGUIDArray2 = set2.toArray(new SFGUID[this.kys.gxb().size()]);
        System.arraycopy(sFGUIDArray2, n2, sFGUIDArray, 0, sFGUIDArray.length);
        if ((evm2.ageu & evm.ageq) > 0) {
            bms bms2 = new bms(evm2, this.kys.gxb());
            bms2.setGUID(this.MessageDelegator.kbu());
            this.getMessageDelegator().aaa(bms2);
            bms2.eck();
            return;
        }
        evn2.agev = sFGUIDArray;
        evn2.agew = set2.size();
        evn2.agn = 2;
        this.MessageDelegator.abd(evn2);
    }

    private void eax() {
        assert (this.kys == null);
        assert (this.kzk != null);
        this.kzk.aab(this);
        this.kzk.setMessageDelegator(this.MessageDelegator);
        this.kzk.dxs();
        this.aad(this.kzk);
        this.kys = (dqa)this.kzk.dyi();
        this.kyt.put(this.kzk.dxr().dyx(), this.kzk);
    }

    public void eay() {
    }

    public void aaa(bmo bmo2) {
        this.kyr = bmo2;
    }

    private boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType, int n) {
        if (this.dxf() == null) {
            return false;
        }
        if (!this.dxf().equals(sFGUID)) {
            return false;
        }
        if (!sFClanAccessLevelType.canPerformPoliticsOperation()) {
            return !this.kzm.equals(sFGUID2);
        }
        return true;
    }

    public boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, EnumSet enumSet, int n) {
        for (SFClanRole sFClanRole : enumSet) {
        }
        if (this.dxf() == null) {
            return false;
        }
        if (!this.dxf().equals(sFGUID)) {
            return false;
        }
        if (enumSet.contains((Object)SFClanRole.DIRECTOR)) {
            return true;
        }
        if (!enumSet.contains((Object)SFClanRole.CONSTRUCTION_MANAGER)) {
            if (this.kzm != null && sFGUID2 != null) {
                return this.kzm.equals(sFGUID2);
            }
            return false;
        }
        return true;
    }

    private void aaa(ewu ewu2) {
        ewv ewv2 = (ewv)this.MessageDelegator.aap(18692, this.getGUID(), ewu2.aej());
        this.MessageDelegator.aab(ewu2, ewv2);
        ewv2.awd(this.kyz);
        ewv2.ckg(0);
        if (this.kyz) {
            // empty if block
        }
        if (!this.kza) {
            // empty if block
        }
        EnumSet enumSet = SFClanRole.decode(ewu2.ktk(), SFClanRole.class);
        if (this.aaa(ewu2.auz(), ewu2.kle(), enumSet, 1) && this.kza) {
            ewv2.ckh(1);
        }
        if (this.aaa(ewu2.auz(), ewu2.kle(), enumSet, 2)) {
            ewv2.ckh(2);
        }
        this.MessageDelegator.abd(ewv2);
    }

    private void aaa(evo evo2) {
        evh[] evhArray = this.ebr();
        evp evp2 = (evp)this.MessageDelegator.aap(18705, this.getGUID(), evo2.aej());
        this.MessageDelegator.aab(evo2, evp2);
        evp2.agff = evhArray;
        this.MessageDelegator.abd(evp2);
    }

    private void aaa(ewn ewn2) {
        this.aht(ewn2.agfy);
        String string = SFDarkfallConfig.ajj(this.gqn);
        if (ewn2.agfy) {
            this.kyo.aeb(string);
        } else {
            this.kyo.aec(string);
        }
        this.ahx(ewn2.agfy);
        this.eaz();
    }

    private void aab(ext ext2) {
        double d = System.currentTimeMillis();
        if (d < (double)(this.kvj + 86400000L)) {
            return;
        }
        this.aht(ext2.agku);
        String string = SFDarkfallConfig.ajj(this.gqn);
        if (ext2.agkv) {
            this.kyo.aeb(string);
        } else {
            this.kyo.aec(string);
        }
        this.ahx(ext2.agkv);
        this.kvj = System.currentTimeMillis();
        this.eaz();
        gja gja2 = (gja)this.MessageDelegator.aap(7193, this.GUID, this.GUID);
        this.aab(gja2);
    }

    private void ahx(boolean bl) {
        ewn ewn2 = (ewn)this.MessageDelegator.aap(18741, this.getGUID(), net.aagg);
        ewn2.agfy = bl;
        this.MessageDelegator.abc(ewn2);
    }

    private void eaz() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().afx(this.dxd());
        }
    }

    private void aaa(exh exh2) {
        EnumSet enumSet = SFClanRole.decode(exh2.ktk(), SFClanRole.class);
        if (!kyp && enumSet.contains((Object)SFClanRole.CONSTRUCTION_MANAGER)) {
            exi exi2 = (exi)this.MessageDelegator.aap(18694, this.getGUID(), exh2.aej());
            this.MessageDelegator.aab(exh2, exi2);
            exi2.aaa((exx[])null);
            exi2.aev(this.gql);
            this.MessageDelegator.abd(exi2);
            return;
        }
        if (kyp && !this.aaa(exh2.auz(), exh2.kle(), enumSet, 1)) {
            exi exi3 = (exi)this.MessageDelegator.aap(18694, this.getGUID(), exh2.aej());
            this.MessageDelegator.aab(exh2, exi3);
            exi3.aaa((exx[])null);
            exi3.aev(this.gql);
            this.MessageDelegator.abd(exi3);
            return;
        }
        List list = this.eba();
        exi exi4 = (exi)this.MessageDelegator.aap(18694, this.getGUID(), exh2.aej());
        this.MessageDelegator.aab(exh2, exi4);
        exi4.aev(this.gql);
        if (list.isEmpty()) {
            exi4.aaa((exx[])null);
            exi4.aaa((exx)null);
            this.MessageDelegator.abd(exi4);
        } else {
            exx[] exxArray = new exx[list.size()];
            list.toArray(exxArray);
            exx exx2 = new exx();
            exx2.zhi = this.kzk.dxr().dyw().ordinal();
            exx2.kwz = 0;
            exx2.kwd = this.kzk.dxq();
            exx2.kwu = this.kzk.dxr().dya();
            exx2.ResourceType = this.kzk.dxr().dyx();
            exx2.Position = this.kzk.dxr().getPosition();
            exx2.Rotation = this.kzk.dxr().getRotation();
            exi4.aaa(exxArray);
            exi4.aaa(exx2);
            this.MessageDelegator.abd(exi4);
        }
    }

    private void aaa(ekx ekx2) {
        List list = this.eba();
        exx[] exxArray = new exx[list.size()];
        list.toArray(exxArray);
        ekr ekr2 = (ekr)this.MessageDelegator.aap(32772, this.getGUID(), ekx2.aej());
        ekr2.afmn = exxArray;
        ekr2.blt(ekx2.hqo());
        this.MessageDelegator.abd(ekr2);
    }

    public boolean aaa(EnumSet enumSet, SFMessageBase sFMessageBase) {
        if (!kyp && enumSet.contains((Object)SFClanRole.CONSTRUCTION_MANAGER)) {
            exi exi2 = (exi)this.MessageDelegator.aap(18694, this.getGUID(), sFMessageBase.aej());
            this.MessageDelegator.aab(sFMessageBase, exi2);
            exi2.aaa((exx[])null);
            exi2.aev(this.gql);
            this.MessageDelegator.abd(exi2);
            return false;
        }
        return true;
    }

    public boolean aaa(EnumSet enumSet, exj exj2) {
        if (kyp && !this.aaa(exj2.auz(), exj2.kle(), enumSet, 1)) {
            exi exi2 = (exi)this.MessageDelegator.aap(18694, this.getGUID(), exj2.aej());
            this.MessageDelegator.aab(exj2, exi2);
            exi2.aaa((exx[])null);
            exi2.aev(this.gql);
            this.MessageDelegator.abd(exi2);
            return false;
        }
        return true;
    }

    public List eba() {
        ArrayList arrayList = ner.rzj();
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dxw() && bmi2.dxx() == bmi2.dya() || !bmi2.dyl() || bmi2.dym() || bmi2.dyn()) continue;
            if (bmi2.dxw()) {
                exx exx2 = new exx();
                exx2.zhi = bmi2.dxr().dyw().ordinal();
                exx2.kwz = bmi2.dxx();
                exx2.kwd = bmi2.dxq();
                exx2.kwu = bmi2.dxr().dya();
                exx2.ResourceType = bmi2.dxr().dyx();
                exx2.Position = bmi2.dxr().getPosition();
                exx2.Rotation = bmi2.dxr().getRotation();
                arrayList.add(exx2);
                continue;
            }
            boolean bl = true;
            for (nhz nhz2 : bmi2.dxr().dzi()) {
                ArrayList arrayList2 = this.kyt.abp(nhz2.bszv);
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    bl = false;
                    break;
                }
                int n = Integer.MIN_VALUE;
                bmi bmi3 = null;
                for (bmi bmi4 : arrayList2) {
                    if (bmi4.dxx() <= n) continue;
                    n = bmi4.dxx();
                    bmi3 = bmi4;
                }
                assert (bmi3 != null);
                if (bmi3.dxx() >= (Integer)nhz2.bszw) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            exx exx3 = new exx();
            exx3.zhi = bmi2.dxr().dyw().ordinal();
            exx3.kwz = bmi2.dxx();
            exx3.kwd = bmi2.dxq();
            exx3.kwu = bmi2.dxr().dya();
            exx3.ResourceType = bmi2.dxr().dyx();
            exx3.Position = bmi2.dxr().getPosition();
            exx3.Rotation = bmi2.dxr().getRotation();
            arrayList.add(exx3);
        }
        return arrayList;
    }

    private void aaa(eky eky2) {
        if (!this.kza) {
            return;
        }
        SFAdminCityStructureOperationType sFAdminCityStructureOperationType = SFAdminCityStructureOperationType.fromOrdinal(eky2.afmp);
        if (sFAdminCityStructureOperationType == null) {
            return;
        }
        switch (sFAdminCityStructureOperationType) {
            case RazeCity: {
                this.ebj();
                break;
            }
            case BuildOrUpgrade: {
                for (int n : eky2.afmo) {
                    this.auj(n);
                }
                break;
            }
        }
    }

    protected boolean auj(int n) {
        bmi bmi2 = this.auh(n);
        if (bmi2 == null) {
            return false;
        }
        if (!this.aui(bmi2.dxr().dyx())) {
            return false;
        }
        if (!bmi2.dyl()) {
            return false;
        }
        if (bmi2.dyb()) {
            return false;
        }
        if (!bmi2.acr(this.MessageDelegator.fcs().TotalTime)) {
            return false;
        }
        if (bmi2.dxx() == bmi2.dya()) {
            return false;
        }
        this.aad(bmi2);
        return true;
    }

    public int wqq() {
        if (!this.kza) {
            nhv.aav(5, "SFCityServer", "adminBuildAllStructures() " + this.gql + " is not allowed to build");
            return 0;
        }
        int n = 0;
        for (bmi bmi2 : this.kzl) {
            if (!this.auj(bmi2.dxq())) continue;
            ++n;
        }
        return n;
    }

    protected SFCityElementAddOnAdditionValidationResult aab(bmi bmi2) {
        if (!bmi2.isEnabled()) {
            nhv.acv("SFCityServer", "validateElementCanReceiveAddOn(): Structure is disabled!");
            return SFCityElementAddOnAdditionValidationResult.STRUCTURE_IS_DISABLED;
        }
        return bmi2.dyk();
    }

    public void ebb() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().jjz();
        }
        this.kys.jjz();
    }

    protected void ebc() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().aaq(this.kzg);
        }
    }

    private void aac(bmi bmi2) {
        bmi2.dye();
    }

    protected void aad(bmi bmi2) {
        bmi2.dyd();
    }

    protected final void aaa(fxa fxa2, exp exp2) {
        exx[] exxArray;
        Object object;
        if (exp2 == null) {
            assert (false);
            return;
        }
        bmi bmi2 = this.auh(exp2.ktt());
        if (bmi2 == null) {
            assert (false);
            return;
        }
        exq exq2 = (exq)this.MessageDelegator.aap(18695, this.getGUID(), exp2.aej());
        this.MessageDelegator.aab(exp2, exq2);
        if (!fxa2.aikt) {
            bmi2.ahu(false);
            List list = this.eba();
            exx[] exxArray2 = new exx[list.size()];
            list.toArray(exxArray2);
            exx exx2 = new exx();
            exx2.zhi = this.kzk.dxr().dyw().ordinal();
            exx2.kwz = this.kzk.dxx();
            exx2.kwd = this.kzk.dxq();
            exx2.kwu = this.kzk.dxr().dya();
            exx2.ResourceType = this.kzk.dxr().dyx();
            exx2.Position = this.kzk.dxr().getPosition();
            exx2.Rotation = this.kzk.dxr().getRotation();
            exq2.aaa(exxArray2);
            exq2.aaa(exx2);
            exq2.cib(10);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (exp2.kkn() == 5) {
            this.aaa(bmi2, exp2.getResourceType(), exp2.dyq());
            object = (exp)this.kzd.remove(fxa2.hqo());
            if (object != null && SFGamelogicInfo.sby().adz(exp2.getResourceType(), SFResourceConstants.vfy)) {
                exxArray = ((exp)object).kle();
                this.aaa(exp2.getResourceType(), (SFGUID)exxArray, bmi2.dyi().dxr().dzm(), bmi2.dyi().gbc().gdz().gav(), exp2.dyq());
            }
        } else {
            this.aad(bmi2);
        }
        object = this.eba();
        exxArray = new exx[object.size()];
        object.toArray(exxArray);
        exx exx3 = new exx();
        exx3.zhi = this.kzk.dxr().dyw().ordinal();
        exx3.kwz = this.kzk.dxx();
        exx3.kwd = this.kzk.dxq();
        exx3.kwu = this.kzk.dxr().dya();
        exx3.ResourceType = this.kzk.dxr().dyx();
        exx3.Position = this.kzk.dxr().getPosition();
        exx3.Rotation = this.kzk.dxr().getRotation();
        exq2.aaa(exxArray);
        exq2.aaa(exx3);
        exq2.cib(0);
        this.MessageDelegator.abd(exq2);
    }

    private void aaa(bmi bmi2, int n, SFGUID sFGUID) {
        bmi2.aah(n, sFGUID);
        bmi2.dyi().jiw();
        bmi2.ahu(false);
    }

    private void aaa(int n, SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3, SFGUID sFGUID3) {
        gcs gcs2 = (gcs)this.MessageDelegator.aap(30722, this.GUID, net.bpau);
        gcs2.avr(sFGUID3);
        gcs2.chy(5);
        gcs2.avt(sFGUID);
        gcs2.aeg(sFVector3);
        gcs2.aai(n);
        gcs2.avs(sFGUID2);
        this.MessageDelegator.abd(gcs2);
    }

    protected void ebd() {
        this.kzc = System.currentTimeMillis();
        if (this.kzq != null) {
            this.kzq.edi();
        }
    }

    protected void ebe() {
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dxr().dzt() || !bmi2.dxw()) continue;
            bmi2.dyf();
        }
    }

    protected void ebf() {
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dxr().dzt() || bmi2.dxx() == bmi2.dya()) continue;
            this.aad(bmi2);
        }
    }

    public void ebg() {
        nhv.acv("SFCityServer", "resetCityToNeutral() CityName: " + this.gql);
        this.ebi();
        if (this.kys != null) {
            this.ebk();
            this.ebp();
            this.ebh();
            this.kys.jii();
            this.kys.fbo();
            this.ahy(false);
            for (bmi bmi2 : this.kzl) {
                bmi2.ajy(null);
                if (!(bmi2.dyi() instanceof dqj)) continue;
                dqj dqj2 = (dqj)bmi2.dyi();
                dqj2.asl(true);
            }
            this.ebn();
            this.eat();
            if (this.kyr != null) {
                this.kyr.via();
            }
        }
    }

    private void ebh() {
        this.ajx(null);
        this.ajh(null);
        this.aad(SFRaceAlliance.UNKNOWN);
    }

    protected abstract void ebi();

    public void ebj() {
        for (bmi bmi2 : this.kzl) {
            if (!bmi2.dxw()) continue;
            bmi2.dyf();
        }
    }

    protected void ebk() {
        this.kys.ebk();
    }

    private void aaa(evk evk2) {
        if (this.kza == evk2.ageg) {
            return;
        }
        if (!evk2.esz.equals(this.dxf())) {
            // empty if block
        }
        this.kza = evk2.ageg;
    }

    public void ahy(boolean bl) {
        this.kyz = bl;
        this.kys.aig(bl);
    }

    public boolean ebl() {
        return this.kyz;
    }

    public SFCityStructureActionType aaa(dqd dqd2, int n) {
        if (SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.uxz) || SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.uxv) || SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.utp)) {
            return SFCityStructureActionType.DESTROY_BUILDING;
        }
        if (this.eas()) {
            return SFCityStructureActionType.DESTROY_BUILDING;
        }
        return SFCityStructureActionType.DISABLE_BUILDING;
    }

    public boolean aac(dqd dqd2) {
        if (dqd2.gbc() == null) {
            assert (false);
            return false;
        }
        float f = dqd2.gbc().gvz().adc(352);
        float f2 = dqd2.gbc().gvz().adf(352);
        if (f2 <= 0.0f) {
            return false;
        }
        float f3 = f2 / f;
        return f3 > 0.25f;
    }

    public void aah(int n, float f) {
        if (n == 9824) {
            int n2 = -((int)f);
            if (n2 == 0) {
                return;
            }
            this.kys.ccw(n2);
            this.ebm();
        }
    }

    public void aai(int n, float f) {
        if (n == 9824) {
            int n2 = (int)f;
            if (n2 == 0) {
                return;
            }
            this.kys.ccw(n2);
            this.ebm();
        }
    }

    public void ebm() {
    }

    public void aab(dqd dqd2, List list) {
        this.kze.aaa(dqd2, list);
    }

    public void aad(dqd dqd2) {
        this.kze.aaa(dqd2);
    }

    public void aae(dqd dqd2) {
        if (SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.uxz) || SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.uxv) || SFGamelogicInfo.sby().adz(dqd2.coi(), SFResourceConstants.utp)) {
            return;
        }
        this.kyu = this.MessageDelegator.fcs().TotalTime;
    }

    public void aaf(dqd dqd2) {
    }

    public void aag(dqd dqd2) {
    }

    public void aaa(dqd dqd2, int n, int n2) {
    }

    public void aah(dqd dqd2) {
    }

    public int dyg() {
        return this.kzb;
    }

    public void auk(int n) {
        this.kzb = n;
        if (this.kzb < 0) {
            this.kzb = 0;
        }
    }

    protected void ebn() {
        if (this.kzl == null) {
            return;
        }
        for (bmi bmi2 : this.kzl) {
            if (!SFGamelogicInfo.sby().adz(bmi2.dxr().dyx(), SFResourceConstants.uxj) || bmi2.dyi() == null || !bmi2.dyi().dyl()) continue;
            bmi2.dyi().jjn();
        }
    }

    public boolean aul(int n) {
        if (this.kzl == null) {
            return false;
        }
        boolean bl = false;
        for (bmi bmi2 : this.kzl) {
            if (!SFGamelogicInfo.sby().adz(bmi2.dxr().dyx(), n) || bmi2.dyi() == null || !bmi2.dyi().isEnabled()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    public nhz ebo() {
        if (this.kzl == null) {
            return null;
        }
        for (bmi bmi2 : this.kzl) {
            if (!SFGamelogicInfo.sby().adz(bmi2.dxr().dyx(), SFResourceConstants.uum) || bmi2.dyi() == null || !bmi2.dyi().isEnabled()) continue;
            nhz nhz2 = new nhz(bmi2.kwc.getPosition(), bmi2.kwc.dyx());
            return nhz2;
        }
        return null;
    }

    protected void ebp() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().hik();
        }
        this.kzg.clear();
    }

    public nhz ebq() {
        if (this.kzl == null) {
            return null;
        }
        int n = 0;
        int n2 = 0;
        for (bmi bmi2 : this.kzl) {
            if (!SFGamelogicInfo.sby().adz(bmi2.dxr().dyx(), SFResourceConstants.uxz)) continue;
            ++n;
            if (bmi2.dyi() == null || !bmi2.dyi().isEnabled()) continue;
            ++n2;
        }
        return new nhz(n, n2);
    }

    private evh[] ebr() {
        evh[] evhArray;
        Object object2;
        ArrayList arrayList = ner.dwb(this.kzl.size());
        for (Object object2 : this.kzl) {
            if (!((bmi)object2).dxw()) continue;
            evhArray = new evh();
            evhArray.ResourceType = ((bmi)object2).dxr().dyx();
            evhArray.kwu = ((bmi)object2).dxr().dyx();
            evhArray.kwv = ((bmi)object2).dxr().dza();
            evhArray.agea = ((bmi)object2).dxr().dzl();
            evhArray.kwz = ((bmi)object2).dxx();
            evhArray.zhi = ((bmi)object2).dxr().dyw().ordinal();
            evhArray.kvh = ((bmi)object2).dyg();
            evhArray.agdz = ((bmi)object2).dyc();
            evhArray.Enabled = ((bmi)object2).isEnabled();
            evhArray.agdy = ((bmi)object2).dyh();
            evhArray.agec = ((bmi)object2).dyj();
            evhArray.ageb = ((bmi)object2).getMaxHealth();
            arrayList.add(evhArray);
        }
        bmi bmi2 = this.kzk;
        object2 = new evh();
        ((evh)object2).ResourceType = bmi2.dxr().dyx();
        ((evh)object2).kwu = bmi2.dxr().dyx();
        ((evh)object2).kwv = bmi2.dxr().dza();
        ((evh)object2).agea = bmi2.dxr().dzl();
        ((evh)object2).kwz = bmi2.dxx();
        ((evh)object2).zhi = bmi2.dxr().dyw().ordinal();
        ((evh)object2).kvh = bmi2.dyg();
        ((evh)object2).agdz = bmi2.dyc();
        ((evh)object2).Enabled = bmi2.isEnabled();
        ((evh)object2).agdy = bmi2.dyh();
        ((evh)object2).agec = bmi2.dyj();
        ((evh)object2).ageb = bmi2.getMaxHealth();
        arrayList.add(object2);
        evhArray = new evh[arrayList.size()];
        arrayList.toArray(evhArray);
        return evhArray;
    }

    public long ebs() {
        return this.kzq.ebs();
    }

    public Set ebt() {
        return this.kzh;
    }

    public Set ebu() {
        return this.kzi;
    }

    public Set ebv() {
        return this.kzg;
    }

    public SFGuardTowerKOSPolicy ebw() {
        return this.kzj;
    }

    public void ahh(SFGUID sFGUID) {
        this.fid = sFGUID;
    }

    public SFGUID bol() {
        return this.fid;
    }

    public static boolean ebx() {
        return kyp;
    }

    public static void ahz(boolean bl) {
        kyp = bl;
    }

    public void aaa(float f, SFGUID sFGUID, boolean bl) {
    }

    public boolean eby() {
        boolean bl = this.kzq.eby();
        nhv.aav(0, "SFCityServer", "getInvulnerableStartTime() areInvulnerabilityTimersConfigured: " + bl);
        return bl;
    }

    public SFCityServer$InvulnerableState ebz() {
        if (this.kzq == null) {
            return SFCityServer$InvulnerableState.Invulnerable;
        }
        return this.kzq.ecx();
    }

    public boolean wqr() {
        return this.ebz() != SFCityServer$InvulnerableState.Invulnerable;
    }

    public boolean aak(dqd dqd2) {
        return false;
    }

    public boolean eca() {
        return this.kzq.eca();
    }

    public boolean ecb() {
        return this.kza;
    }

    public void ecc() {
        if (this.kys == null) {
            return;
        }
        this.kys.fbo();
    }

    public long ecd() {
        return this.kzc;
    }

    public dqa ece() {
        return this.kys;
    }

    @Override
    public void aha(int n) {
        if (n == 0) {
            if (this.kys.ehs() == null) {
                return;
            }
            this.aad(this.kzp);
            this.kzp = null;
            this.kzn.stop();
            this.kzn = null;
        } else if (n == 1) {
            if (this.kys == null) {
                return;
            }
            if (!this.kys.isEnabled()) {
                return;
            }
            if (this.kzn != null) {
                return;
            }
            this.kzo.stop();
            this.kzo = null;
            this.eam();
        } else if (n == 2 && this.kze != null) {
            this.kze.vtp();
        }
    }

    protected abstract void aad(mbk var1);

    public float ecf() {
        return this.kzu;
    }

    public void afs(float f) {
        this.kzu = f;
    }

    public float ecg() {
        return this.kzv;
    }

    public void aft(float f) {
        this.kzv = f;
    }
}

