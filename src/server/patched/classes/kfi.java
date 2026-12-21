// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.MultiMap;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.object.city.SFCityStructureActionType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class kfi
extends cpl
implements lct {
    private static boolean kop = true;
    private static boolean koq = false;
    private ifj kor = null;
    private ith kos = null;
    private MultiMap kot = kvs.cgE();
    private double kou = -1.7976931348623157E308;
    private double kov = -1.7976931348623157E308;
    private static final double kow = 86400.0;
    private static final double kox = 60.0;
    private boolean koy = true;
    private boolean gPD = false;
    private boolean koz = true;
    private int koA = 0;
    private int jV = 1;
    private Map koB = kvs.cgz();
    private Map koC = kvs.cgz();
    private bav koD = null;
    private Map jMy = kvs.cgz();
    private Set koE = kvs.cgA();
    private Set koF = kvs.cgA();
    private Set koG = kvs.cgA();
    private SFGuardTowerKOSPolicy jO = SFGuardTowerKOSPolicy.NeverAttack;
    protected kre koH = null;
    protected List koI = null;
    protected Set koJ = kvs.cgA();
    private boolean koK = false;
    private fdy koL = null;
    private SFGUID jR;
    private boolean koM = false;
    private int koN = -1;

    public void doTick(SFGameTime sFGameTime) {
        if (this.koK) {
            assert (this.koL != null);
            if (this.kos.AY() != null) {
                this.koK = false;
                this.n(this.koL.abX, this.koL.abW);
                this.koL = null;
            }
        }
    }

    public void bd(List list) {
        assert (list != null);
        int n = 0;
        this.koI = kvs.Il((int)list.size());
        for (gfh gfh2 : list) {
            gfh2.bcI();
            kre kre2 = null;
            if (gfh2.bcJ()) {
                kre2 = this.koH = new kre(gfh2);
            } else {
                kre kre3 = new kre(gfh2);
                this.koI.add(kre3);
                kre2 = kre3;
            }
            kre2.HP(n);
            ++n;
        }
        assert (this.koH != null) : "A Stone Element is REQUIRED for a city";
    }

    protected kre Ha(int n) {
        for (kre kre2 : this.koI) {
            if (kre2.ceQ() != n) continue;
            return kre2;
        }
        return null;
    }

    public void d(alr alr2) {
        this.fG = alr2.pe();
        this.eK(null);
        this.fy(null);
        this.aHc = alr2.zn();
        this.aHb = alr2.zl();
        this.a(SFCityType.getValueByOrdinal((int)alr2.pf()));
        this.ct(alr2.pd());
        this.bd(alr2.zk());
        this.bYE();
    }

    private void bYD() {
        this.bYM();
        for (kre kre2 : this.koI) {
            kre2.b(this);
            kre2.setMessageDelegator(this.MessageDelegator);
            kre2.bPp();
            this.kot.put((Object)kre2.bPr().bcL(), (Object)kre2);
        }
    }

    private void bYE() {
        for (kre kre2 : this.koI) {
            kre2.b(this);
            kre2.setMessageDelegator(this.MessageDelegator);
            kre2.ceR();
            this.kot.put((Object)kre2.bPr().bcL(), (Object)kre2);
        }
        this.bYM();
    }

    public boolean bYF() {
        return !this.koK;
    }

    public void b(fdy fdy2) {
        this.bp(fdy2.fXY.pe());
        this.E(fdy2.fXY.zl());
        this.bp(fdy2.fXY.zn());
        this.ct(fdy2.fXY.pd());
        this.bd(fdy2.fXY.zk());
        if (fdy2.eyG != null) {
            fxo fxo2 = new fxo();
            fxo2.gYP = fdy2.eyG.getObjectSpaceGUID();
            fxo2.gYN = 4;
            icx icx2 = (icx)this.MessageDelegator.a(26884, this.getGUID(), bvd.cWd);
            icx2.jse = true;
            icx2.dzq = fxo2;
            this.MessageDelegator.w((SFMessageBase)icx2);
        }
        this.bYD();
        if (fdy2.abX != null) {
            assert (fdy2.abW != null);
            this.koK = true;
            this.koL = fdy2;
        }
    }

    private void a(fgk fgk2) {
        fxo fxo2 = fgk2.dzq;
        if (fxo2 == null) {
            dkh.c((int)5, (String)"SFCityServer", (String)"handleObjectInfoManagerLookupPlayerResponseMessage : (Validate City Mayor) KEY IS NULL!");
            assert (false);
            return;
        }
        int n = fxo2.gYP;
        SFGUID sFGUID = bvd.jH((int)n);
        gtk[] gtkArray = fgk2.gbP;
        if (gtkArray == null || gtkArray.length == 0 || gtkArray[0] == null) {
            dkh.c((int)5, (String)"SFCityServer", (String)("handleObjectInfoManagerLookupPlayerResponseMessage :(Validate City Mayor) PSOGUID " + sFGUID + " has been expired so there is not city mayor anymore."));
            return;
        }
        this.lD(sFGUID);
    }

    private void c(fdy fdy2) {
        fdy2.jR = this.AV();
        gfh[] gfhArray = new gfh[this.koI.size() + 1];
        int n = 0;
        for (kre kre2 : this.koI) {
            kre2.ceO();
            gfhArray[n] = kre2.bPr();
            ++n;
        }
        this.koH.ceO();
        gfhArray[n] = this.koH.bPr();
        alr alr2 = new alr();
        alr2.a(gfhArray);
        alr2.bp(this.pe());
        alr2.E(this.zl());
        alr2.bp(this.zn());
        alr2.ct(this.pd());
        alr2.cu(this.Iq().ordinal());
        fdy2.fXY = alr2;
        fdy2.kb = this.getGUID();
        fdy2.abX = this.aiv();
        fdy2.eyG = this.bYG();
        fdy2.abW = this.aiw();
    }

    private SFGUID bYG() {
        if (this.koJ.isEmpty()) {
            return null;
        }
        Iterator iterator = this.koJ.iterator();
        return (SFGUID)iterator.next();
    }

    private void lD(SFGUID sFGUID) {
        this.koJ.clear();
        if (!this.koJ.isEmpty()) {
            return;
        }
        this.koJ.add(sFGUID);
    }

    private boolean lE(SFGUID sFGUID) {
        if (this.koJ.isEmpty()) {
            return false;
        }
        return this.koJ.remove(sFGUID);
    }

    public void initialize() {
        super.initialize();
        this.koD = new bav(this, this.MessageDelegator);
    }

    public void cleanUp() {
        super.cleanUp();
        if (this.koD != null) {
            this.koD.cleanUp();
        }
    }

    public boolean bYH() {
        if (!this.gPD) {
            return false;
        }
        return this.kou + 86400.0 <= this.MessageDelegator.yx().TotalTime;
    }

    private void bYI() {
        this.kou = -1.7976931348623157E308;
        this.kov = -1.7976931348623157E308;
    }

    private boolean bYJ() {
        return this.kov + 60.0 <= this.MessageDelegator.yx().TotalTime;
    }

    private float bYK() {
        return (float)(this.kou + 86400.0 - this.MessageDelegator.yx().TotalTime);
    }

    private float bYL() {
        return (float)(this.kov + 60.0 - this.MessageDelegator.yx().TotalTime);
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caF() == 17408) {
            assert (this.koH != null);
            assert (this.koH.ceY() != null);
            boolean bl = this.koH.ceY().a(sFMessageBase, (esw)this);
            assert (bl);
        }
        switch (sFMessageBase.caC()) {
            case 18691: {
                this.a((fpg)sFMessageBase);
                break;
            }
            case 18693: {
                this.a((auh)sFMessageBase);
                break;
            }
            case 18690: {
                this.a((ecj)sFMessageBase);
                break;
            }
            case 13849: {
                this.a((fvz)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            case 19984: {
                this.a((hmd)sFMessageBase);
                break;
            }
            case 11034: {
                this.f((lpv)sFMessageBase);
                break;
            }
            case 18696: {
                this.a((gaq)sFMessageBase);
                break;
            }
            case 18724: {
                this.a((ixd)sFMessageBase);
                break;
            }
            case 18698: {
                this.a((iki)sFMessageBase);
                break;
            }
            case 18732: {
                this.a((cab)sFMessageBase);
                break;
            }
            case 18704: {
                this.a((kao)sFMessageBase);
                break;
            }
            case 18707: {
                this.a((ljn)sFMessageBase);
                break;
            }
            case 18708: {
                this.a((ifz)sFMessageBase);
                break;
            }
            case 18710: {
                this.a((bih)sFMessageBase);
                break;
            }
            case 18709: {
                this.a((hdd)sFMessageBase);
                break;
            }
            case 18711: {
                this.a((bej)sFMessageBase);
                break;
            }
            case 18739: {
                this.a((mbi)sFMessageBase);
                break;
            }
            case 18712: {
                this.a((glk)sFMessageBase);
                break;
            }
            case 18718: {
                this.a((uq)sFMessageBase);
                break;
            }
            case 18720: {
                this.a((kpk)sFMessageBase);
                break;
            }
            case 18735: {
                this.a((kjf)sFMessageBase);
                break;
            }
            case 7193: {
                this.a((gpq)sFMessageBase);
                break;
            }
            case 7192: {
                this.a((inv)sFMessageBase);
                break;
            }
            case 26885: {
                this.a((fgk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gpq gpq2) {
        fdy fdy2 = new fdy();
        this.c(fdy2);
        fdt fdt2 = new fdt(fdy2);
        ab ab2 = (ab)this.MessageDelegator.a(7191, this.getGUID(), bvd.cEh);
        ab2.bu = this.jV;
        this.jMy.put(this.jV, gpq2);
        ab2.aG = fdy2.jR.getObjectSpaceGUID();
        ab2.Sequence = fdy2.jR.getObjectGUID();
        ab2.a(SFPersistenceStorableCategory.CITY);
        ab2.aH = fdt2;
        this.MessageDelegator.d((SFMessageBase)ab2);
        ++this.jV;
    }

    private void a(inv inv2) {
        gpq gpq2 = (gpq)this.jMy.remove(inv2.bu);
        if (gpq2 == null) {
            dkh.c((int)5, (String)"SFCityServer", (String)("handlePersistenceManagerStoreObjectResponseMessage: No SaveRequest found for tag " + inv2.bu));
            return;
        }
        kzv kzv2 = (kzv)this.MessageDelegator.a(7194, this.getGUID(), gpq2.cC());
        kzv2.bu = gpq2.bu;
        kzv2.fm = inv2.fm;
        this.MessageDelegator.d((SFMessageBase)kzv2);
    }

    private void a(kjf kjf2) {
        lfv lfv2 = (lfv)this.MessageDelegator.a(18736, this.getGUID(), kjf2.cC());
        gms gms2 = this.bZa();
        if (gms2 != null) {
            lfv2.gZv = (SFVector3)gms2.fGI;
            lfv2.gZA = (Integer)gms2.fGJ;
        }
        this.MessageDelegator.a((SFMessageBase)kjf2, (SFMessageBase)lfv2);
        this.MessageDelegator.w((SFMessageBase)lfv2);
    }

    private void a(kpk kpk2) {
        int n = kpk2.ia;
        dpf dpf2 = (dpf)this.MessageDelegator.a(18721, this.getGUID(), kpk2.cC());
        this.MessageDelegator.a((SFMessageBase)kpk2, (SFMessageBase)dpf2);
        switch (n) {
            case 0: {
                SFGUID sFGUID = this.bYG();
                if (sFGUID != null) {
                    dpf2.cW = 2;
                    this.MessageDelegator.w((SFMessageBase)dpf2);
                    break;
                }
                if (kpk2.kT == null) {
                    dpf2.cW = 3;
                    this.MessageDelegator.w((SFMessageBase)dpf2);
                    return;
                }
                this.lD(kpk2.kT);
                dpf2.cW = 0;
                this.MessageDelegator.w((SFMessageBase)dpf2);
                break;
            }
            case 2: {
                dpf2.cW = 0;
                dpf2.eyG = this.bYG();
                this.MessageDelegator.w((SFMessageBase)dpf2);
                break;
            }
            case 1: {
                SFGUID sFGUID = this.bYG();
                if (sFGUID == null) {
                    dpf2.cW = 4;
                    this.MessageDelegator.w((SFMessageBase)dpf2);
                    return;
                }
                if (!this.lE(kpk2.kT)) {
                    dpf2.cW = 5;
                    this.MessageDelegator.w((SFMessageBase)dpf2);
                    return;
                }
                dpf2.cW = 0;
                this.MessageDelegator.w((SFMessageBase)dpf2);
            }
        }
    }

    private void a(uq uq2) {
        ixc ixc2 = (ixc)this.MessageDelegator.a(18719, this.getGUID(), uq2.cC());
        SFGUID sFGUID = uq2.SR;
        SFGUID sFGUID2 = uq2.SS;
        int n = uq2.ST;
        SFGUID sFGUID3 = this.aiv();
        if (!sFGUID3.equals((Object)sFGUID2)) {
            ixc2.cW = 0;
            this.MessageDelegator.w((SFMessageBase)ixc2);
            return;
        }
        if (n < SFClanAccessLevelType.getRequiredRankToSeeCityPopulation().ordinal()) {
            ixc2.cW = 1;
            this.MessageDelegator.w((SFMessageBase)ixc2);
            return;
        }
        int n2 = uq2.SU;
        Set set = this.kos.bIU();
        if (n2 > set.size() || n2 < 0) {
            n2 = 0;
        }
        int n3 = 0;
        n3 = uq2.SV + n2 <= set.size() ? uq2.SV : uq2.SV - (uq2.SV - (set.size() - n2));
        SFGUID[] sFGUIDArray = new SFGUID[n3];
        SFGUID[] sFGUIDArray2 = set.toArray(new SFGUID[this.kos.bIU().size()]);
        System.arraycopy(sFGUIDArray2, n2, sFGUIDArray, 0, sFGUIDArray.length);
        ixc2.kd = sFGUIDArray;
        ixc2.jkN = set.size();
        ixc2.cW = 2;
        this.MessageDelegator.w((SFMessageBase)ixc2);
    }

    private void bYM() {
        assert (this.kos == null);
        assert (this.koH != null);
        if (this.Iq() == null || this.Iq() == SFCityType.Unknown) {
            if (this.koH.bPr().bcL() == lft.lcE) {
                this.a(SFCityType.ClanCity);
            } else if (this.koH.bPr().bcL() == lft.lcF) {
                this.a(SFCityType.ClanHamlet);
            } else {
                assert (false) : "Unknown city element";
                this.a(SFCityType.Unknown);
            }
        }
        this.koH.b(this);
        this.koH.setMessageDelegator(this.MessageDelegator);
        this.koH.ceR();
        this.b(this.koH);
        this.kos = (ith)this.koH.ceY();
        this.kot.put((Object)this.koH.bPr().bcL(), (Object)this.koH);
    }

    public void bYN() {
        assert (this.aiv() != null);
        assert (this.gPD);
        xh xh2 = (xh)this.MessageDelegator.a(19973, this.getGUID(), this.aiv());
        xh2.r(this.getGUID());
        xh2.ct(this.pd());
        xh2.bp(this.pe());
        int n = this.bwr != null ? this.bwr.ordinal() : SFCityType.Unknown.ordinal();
        xh2.cu(n);
        this.MessageDelegator.w((SFMessageBase)xh2);
    }

    public void a(ifj ifj2) {
        this.kor = ifj2;
    }

    private boolean a(SFGUID sFGUID, SFGUID sFGUID2, SFClanAccessLevelType sFClanAccessLevelType, int n) {
        return DfCityRights.check(this, sFGUID, sFGUID2, sFClanAccessLevelType, n);
    }

    private void a(fpg fpg2) {
        fre fre2 = (fre)this.MessageDelegator.a(18692, this.getGUID(), fpg2.cC());
        this.MessageDelegator.a((SFMessageBase)fpg2, (SFMessageBase)fre2);
        fre2.iX(this.gPD);
        fre2.ui(0);
        if (!SFClanAccessLevelType.isValidOrdinal((int)fpg2.EB())) {
            this.MessageDelegator.w((SFMessageBase)fre2);
            return;
        }
        if (this.gPD) {
            // empty if block
        }
        if (!this.koz) {
            // empty if block
        }
        if (this.a(fpg2.nu(), fpg2.EC(), SFClanAccessLevelType.values()[fpg2.EB()], 3) && this.koz) {
            fre2.uj(1);
        }
        if (this.a(fpg2.nu(), fpg2.EC(), SFClanAccessLevelType.values()[fpg2.EB()], 2)) {
            fre2.uj(2);
        }
        this.MessageDelegator.w((SFMessageBase)fre2);
    }

    private void a(kao kao2) {
        kbx[] kbxArray = this.cvX();
        kdh kdh2 = (kdh)this.MessageDelegator.a(18705, this.getGUID(), kao2.cC());
        this.MessageDelegator.a((SFMessageBase)kao2, (SFMessageBase)kdh2);
        kdh2.kkI = kbxArray;
        this.MessageDelegator.w((SFMessageBase)kdh2);
    }

    private void a(auh auh2) {
        if (!(kop || auh2.EB() >= 0 && auh2.EB() <= SFClanAccessLevelType.SupremeGeneral.ordinal())) {
            dty dty2 = (dty)this.MessageDelegator.a(18694, this.getGUID(), auh2.cC());
            this.MessageDelegator.a((SFMessageBase)auh2, (SFMessageBase)dty2);
            dty2.a(null);
            dty2.bp(this.fG);
            this.MessageDelegator.w((SFMessageBase)dty2);
            return;
        }
        if (kop && !this.a(auh2.nu(), auh2.EC(), SFClanAccessLevelType.values()[auh2.EB()], 4)) {
            dty dty3 = (dty)this.MessageDelegator.a(18694, this.getGUID(), auh2.cC());
            this.MessageDelegator.a((SFMessageBase)auh2, (SFMessageBase)dty3);
            dty3.a(null);
            dty3.bp(this.fG);
            this.MessageDelegator.w((SFMessageBase)dty3);
            return;
        }
        List list = this.bYO();
        dty dty4 = (dty)this.MessageDelegator.a(18694, this.getGUID(), auh2.cC());
        this.MessageDelegator.a((SFMessageBase)auh2, (SFMessageBase)dty4);
        dty4.bp(this.fG);
        if (list.isEmpty()) {
            dty4.a(null);
            dty4.a(null);
            this.MessageDelegator.w((SFMessageBase)dty4);
        } else {
            log[] logArray = new log[list.size()];
            list.toArray(logArray);
            log log2 = new log();
            log2.aF = this.koH.bPr().bcK().ordinal();
            log2.dvo = 0;
            log2.kIe = this.koH.ceQ();
            log2.dvl = this.koH.bPr().bcN();
            log2.ResourceType = this.koH.bPr().bcL();
            log2.Position = this.koH.bPr().getPosition();
            log2.Rotation = this.koH.bPr().getRotation();
            dty4.a(logArray);
            dty4.a(log2);
            this.MessageDelegator.w((SFMessageBase)dty4);
        }
    }

    private List bYO() {
        ArrayList arrayList = kvs.cgy();
        for (kre kre2 : this.koI) {
            if (kre2.ceT() && kre2.bda() == kre2.bcN()) continue;
            if (kre2.ceT()) {
                log log2 = new log();
                log2.aF = kre2.bPr().bcK().ordinal();
                log2.dvo = kre2.bda();
                log2.kIe = kre2.ceQ();
                log2.dvl = kre2.bPr().bcN();
                log2.ResourceType = kre2.bPr().bcL();
                log2.Position = kre2.bPr().getPosition();
                log2.Rotation = kre2.bPr().getRotation();
                arrayList.add(log2);
                continue;
            }
            boolean bl = true;
            for (gms gms2 : kre2.bPr().bcU()) {
                ArrayList arrayList2 = (ArrayList)this.kot.get(gms2.fGI);
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    bl = false;
                    break;
                }
                int n = Integer.MIN_VALUE;
                kre kre3 = null;
                for (kre kre4 : arrayList2) {
                    if (kre4.bda() <= n) continue;
                    n = kre4.bda();
                    kre3 = kre4;
                }
                assert (kre3 != null);
                if (kre3.bda() >= (Integer)gms2.fGJ) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            log log3 = new log();
            log3.aF = kre2.bPr().bcK().ordinal();
            log3.dvo = kre2.bda();
            log3.kIe = kre2.ceQ();
            log3.dvl = kre2.bPr().bcN();
            log3.ResourceType = kre2.bPr().bcL();
            log3.Position = kre2.bPr().getPosition();
            log3.Rotation = kre2.bPr().getRotation();
            arrayList.add(log3);
        }
        return arrayList;
    }

    private void a(ecj ecj2) {
        dkf dkf2 = (dkf)this.MessageDelegator.a(18695, this.getGUID(), ecj2.cC());
        this.MessageDelegator.a((SFMessageBase)ecj2, (SFMessageBase)dkf2);
        if (kop) {
            if (!SFClanAccessLevelType.isValidOrdinal((int)ecj2.uB())) {
                dkf2.aM(2);
                this.MessageDelegator.w((SFMessageBase)dkf2);
                return;
            }
            if (!this.a(ecj2.nu(), ecj2.EC(), SFClanAccessLevelType.values()[ecj2.uB()], 1)) {
                dkf2.aM(2);
                this.MessageDelegator.w((SFMessageBase)dkf2);
                return;
            }
        }
        if (!this.koz) {
            dkf2.aM(13);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        kre kre2 = this.Ha(ecj2.aAi());
        if (kre2 == null) {
            dkf2.aM(7);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        if (kre2.bcX()) {
            dkf2.aM(6);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        if (!kre2.bK(this.MessageDelegator.yx().TotalTime)) {
            float f = kre2.bL(this.MessageDelegator.yx().TotalTime);
            dkf2.aM(4);
            dkf2.eU(f);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        if (ecj2.aAj() == kre2.bda()) {
            dkf2.aM(3);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        int n = kre2.bda();
        int n2 = kre2.bcN();
        boolean bl = true;
        int n3 = 0;
        switch (ecj2.VA()) {
            case 4: {
                if (n < 0) break;
                n3 = 9;
                bl = false;
                break;
            }
            case 1: {
                if (n < 0 || n != ecj2.aAj() - 1 || n == n2) {
                    n3 = 9;
                    bl = false;
                }
                if (kre2.isEnabled()) break;
                n3 = 11;
                bl = false;
                break;
            }
            case 2: {
                if (n >= 1 && n - 1 == ecj2.aAj()) break;
                n3 = 9;
                bl = false;
                break;
            }
            case 3: {
                if (n >= 0) break;
                n3 = 9;
                bl = false;
                break;
            }
            default: {
                n3 = 12;
                bl = false;
            }
        }
        int n4 = kre2.HO(ecj2.aAj());
        assert (n4 > 0);
        cex cex2 = (cex)hsj.bvJ().pi(n4);
        if (cex2 == null) {
            assert (false);
            bl = false;
            n3 = 12;
        }
        if (!bl) {
            dkf2.aM(n3);
            dkf2.eU(0.0f);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        boolean bl2 = false;
        if (koq) {
            bl2 = this.bYZ();
        }
        if (!bl2 && (float)ecj2.aAk() < cex2.acZ() && kop) {
            dkf2.aM(10);
            dkf2.eU(0.0f);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        kre2.kc(true);
        this.koB.put(new Integer(this.jV), ecj2);
        if (!bl2) {
            if (kop) {
                kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), ecj2.EC());
                kja2.ResourceType = lft.lfe;
                kja2.jW = (int)cex2.acZ();
                kja2.j(this.jV);
                this.MessageDelegator.w((SFMessageBase)kja2);
            } else {
                dmz dmz2 = (dmz)this.MessageDelegator.a(7982, this.getGUID(), this.getGUID());
                dmz2.j(this.jV);
                dmz2.ewz = true;
                dmz2.jW = (int)cex2.acZ();
                dmz2.ResourceType = lft.lfe;
                this.MessageDelegator.w((SFMessageBase)dmz2);
            }
        } else if (kop) {
            jba jba2 = (jba)this.MessageDelegator.a(13848, this.getGUID(), this.aiv());
            jba2.mP(true);
            jba2.j(this.jV);
            jba2.aa((int)cex2.acZ());
            jba2.S(lft.lfe);
            this.MessageDelegator.w((SFMessageBase)jba2);
        } else {
            fvz fvz2 = (fvz)this.MessageDelegator.a(13849, this.getGUID(), this.getGUID());
            fvz2.aM(0);
            fvz2.j(this.jV);
            this.receiveMessage((SFMessageBase)fvz2);
        }
        ++this.jV;
    }

    private void a(ljn ljn2) {
        if (!ljn2.cC().equals((Object)this.aiv())) {
            return;
        }
        if (ljn2.cmI() == null) {
            return;
        }
        if (ljn2.cmH()) {
            if (this.koE.contains(ljn2.cmI())) {
                return;
            }
            this.koE.add(ljn2.cmI());
            if (this.kos != null) {
                this.kos.G(ljn2.cmI(), 24);
            }
            for (kre kre2 : this.koI) {
                if (kre2.ceY() == null) continue;
                kre2.ceY().kI(ljn2.cmI());
            }
            return;
        }
        if (!this.koE.remove(ljn2.cmI())) {
            return;
        }
        for (kre kre3 : this.koI) {
            if (kre3.ceY() == null) continue;
            kre3.ceY().kJ(ljn2.cmI());
        }
    }

    private void a(hdd hdd2) {
        if (!hdd2.cC().equals((Object)this.aiv())) {
            return;
        }
        if (hdd2.boH() == null) {
            return;
        }
        if (!hdd2.boG()) {
            if (hdd2.boF()) {
                if (this.koG.contains(hdd2.boH())) {
                    return;
                }
                this.koG.add(hdd2.boH());
                for (kre kre2 : this.koI) {
                    if (kre2.ceY() == null) continue;
                    kre2.ceY().kM(hdd2.boH());
                }
            } else {
                if (this.koF.contains(hdd2.boH())) {
                    return;
                }
                this.koF.add(hdd2.boH());
                for (kre kre3 : this.koI) {
                    if (kre3.ceY() == null) continue;
                    kre3.ceY().kK(hdd2.boH());
                }
            }
        } else if (hdd2.boF()) {
            if (!this.koG.contains(hdd2.boH())) {
                return;
            }
            this.koG.remove(hdd2.boH());
            for (kre kre4 : this.koI) {
                if (kre4.ceY() == null) continue;
                kre4.ceY().kN(hdd2.boH());
            }
        } else {
            if (!this.koF.contains(hdd2.boH())) {
                return;
            }
            this.koF.remove(hdd2.boH());
            for (kre kre5 : this.koI) {
                if (kre5.ceY() == null) continue;
                kre5.ceY().kL(hdd2.boH());
            }
        }
    }

    private void a(ifz ifz2) {
        if (!ifz2.cC().equals((Object)this.aiv())) {
            return;
        }
        if (ifz2.bDs() == null) {
            return;
        }
        if (ifz2.bDs().length == 0) {
            return;
        }
        for (SFGUID sFGUID : ifz2.iOI) {
            this.koE.add(sFGUID);
        }
        this.bYQ();
    }

    private void a(bih bih2) {
        if (!bih2.cC().equals((Object)this.aiv())) {
            return;
        }
        if (bih2.cue == null || bih2.cuf == null) {
            return;
        }
        if (bih2.cue.length == 0 && bih2.cuf.length == 0) {
            return;
        }
        for (SFGUID sFGUID : bih2.cue) {
            this.koF.add(sFGUID);
        }
        for (SFGUID sFGUID : bih2.cuf) {
            this.koG.add(sFGUID);
        }
        this.bYP();
    }

    private void bYP() {
        for (kre kre2 : this.koI) {
            if (kre2.ceY() == null) continue;
            kre2.ceY().s(this.koF);
            kre2.ceY().t(this.koG);
        }
    }

    private void bYQ() {
        for (kre kre2 : this.koI) {
            if (kre2.ceY() == null) continue;
            kre2.ceY().r(this.koE);
        }
    }

    private void a(kre kre2) {
        kre2.ceW();
    }

    private void b(kre kre2) {
        kre2.ceV();
    }

    private void b(dmz dmz2) {
        ecj ecj2 = (ecj)this.koB.remove(dmz2.ac());
        if (ecj2 == null) {
            assert (false);
            return;
        }
        kre kre2 = this.Ha(ecj2.aAi());
        if (kre2 == null) {
            assert (false);
            return;
        }
        dkf dkf2 = (dkf)this.MessageDelegator.a(18695, this.getGUID(), ecj2.cC());
        this.MessageDelegator.a((SFMessageBase)ecj2, (SFMessageBase)dkf2);
        if (!dmz2.ewz) {
            kre2.kc(false);
            List list = this.bYO();
            log[] logArray = new log[list.size()];
            list.toArray(logArray);
            log log2 = new log();
            log2.aF = this.koH.bPr().bcK().ordinal();
            log2.dvo = this.koH.bda();
            log2.kIe = this.koH.ceQ();
            log2.dvl = this.koH.bPr().bcN();
            log2.ResourceType = this.koH.bPr().bcL();
            log2.Position = this.koH.bPr().getPosition();
            log2.Rotation = this.koH.bPr().getRotation();
            dkf2.a(logArray);
            dkf2.a(log2);
            dkf2.aM(10);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        this.b(kre2);
        List list = this.bYO();
        log[] logArray = new log[list.size()];
        list.toArray(logArray);
        log log3 = new log();
        log3.aF = this.koH.bPr().bcK().ordinal();
        log3.dvo = this.koH.bda();
        log3.kIe = this.koH.ceQ();
        log3.dvl = this.koH.bPr().bcN();
        log3.ResourceType = this.koH.bPr().bcL();
        log3.Position = this.koH.bPr().getPosition();
        log3.Rotation = this.koH.bPr().getRotation();
        dkf2.a(logArray);
        dkf2.a(log3);
        dkf2.aM(0);
        this.MessageDelegator.w((SFMessageBase)dkf2);
    }

    private void a(fvz fvz2) {
        ecj ecj2 = (ecj)this.koB.remove(fvz2.ac());
        if (ecj2 == null) {
            assert (false);
            return;
        }
        kre kre2 = this.Ha(ecj2.aAi());
        if (kre2 == null) {
            assert (false);
            return;
        }
        dkf dkf2 = (dkf)this.MessageDelegator.a(18695, this.getGUID(), ecj2.cC());
        this.MessageDelegator.a((SFMessageBase)ecj2, (SFMessageBase)dkf2);
        if (fvz2.getResult() != 0) {
            kre2.kc(false);
            List list = this.bYO();
            log[] logArray = new log[list.size()];
            list.toArray(logArray);
            log log2 = new log();
            log2.aF = this.koH.bPr().bcK().ordinal();
            log2.dvo = this.koH.bda();
            log2.kIe = this.koH.ceQ();
            log2.dvl = this.koH.bPr().bcN();
            log2.ResourceType = this.koH.bPr().bcL();
            log2.Position = this.koH.bPr().getPosition();
            log2.Rotation = this.koH.bPr().getRotation();
            dkf2.a(logArray);
            dkf2.a(log2);
            dkf2.aM(1);
            this.MessageDelegator.w((SFMessageBase)dkf2);
            return;
        }
        this.b(kre2);
        List list = this.bYO();
        log[] logArray = new log[list.size()];
        list.toArray(logArray);
        log log3 = new log();
        log3.aF = this.koH.bPr().bcK().ordinal();
        log3.dvo = this.koH.bda();
        log3.kIe = this.koH.ceQ();
        log3.dvl = this.koH.bPr().bcN();
        log3.ResourceType = this.koH.bPr().bcL();
        log3.Position = this.koH.bPr().getPosition();
        log3.Rotation = this.koH.bPr().getRotation();
        dkf2.a(logArray);
        dkf2.a(log3);
        dkf2.aM(0);
        this.MessageDelegator.w((SFMessageBase)dkf2);
    }

    private void f(lpv lpv2) {
        ecj ecj2 = (ecj)this.koB.remove(new Integer(lpv2.cpb()));
        if (ecj2 == null) {
            assert (false);
            return;
        }
        dkf dkf2 = (dkf)this.MessageDelegator.a(18695, this.getGUID(), lpv2.cC());
        this.MessageDelegator.a((SFMessageBase)ecj2, (SFMessageBase)dkf2);
        dkf2.aM(8);
        this.MessageDelegator.w((SFMessageBase)dkf2);
    }

    private void a(gaq gaq2) {
        assert (gaq2.nu() != null);
        if (gaq2.bac()) {
            if (this.aiv() != null) {
                if (this.aiv().equals((Object)gaq2.nu())) assert (false);
                this.a(gaq2, false);
            } else {
                this.n(gaq2.nu(), gaq2.oP());
                this.a(gaq2, true);
                this.kos.ty();
                this.jU(gaq2.bad());
                this.koz = gaq2.bae();
            }
        } else {
            assert (this.aiv() != null);
            this.n(gaq2.nu(), gaq2.oP());
            this.a(gaq2, true);
            this.kos.ty();
            this.jU(gaq2.bad());
            this.koz = gaq2.bae();
            this.bYY();
            this.bYI();
        }
    }

    private void a(hmd hmd2) {
        this.koM = hmd2.ipl;
        this.koN = hmd2.ipk;
        jcq jcq2 = (jcq)this.MessageDelegator.a(19985, this.getGUID(), hmd2.cC());
        jcq2.eip = this.koN;
        gms gms2 = this.bZb();
        jcq2.eiq = (Integer)gms2.fGI;
        jcq2.eir = (Integer)gms2.fGJ;
        this.MessageDelegator.w((SFMessageBase)jcq2);
    }

    public void bYR() {
        if (this.aiv() != null) {
            this.bYU();
        }
        this.bIX();
        this.bYT();
        this.bYS();
        this.eK(null);
        this.fy(null);
        this.kos.bIV();
        this.kos.ty();
        this.jU(false);
        for (kre kre2 : this.koI) {
            kre2.hh(null);
            if (!(kre2.ceY() instanceof pb)) continue;
            pb pb2 = (pb)kre2.ceY();
            pb2.T(true);
        }
        this.bYY();
        this.bYI();
    }

    private void a(ixd ixd2) {
        if (ixd2.L == null) {
            dkh.c((int)5, (String)"SFCityServer", (String)"sendCityTakeOverResponse() ClanGUID == null");
            return;
        }
        if (!ixd2.L.equals((Object)this.aiv())) {
            dkh.c((int)5, (String)"SFCityServer", (String)("sendCityTakeOverResponse() ClanGUID(" + ixd2.L + ") != CityOwner(" + this.aiv() + ")"));
            return;
        }
        this.bIX();
        this.bYT();
        this.bYS();
        this.eK(null);
        this.fy(null);
        this.kos.bIV();
        this.kos.ty();
        this.jU(false);
        for (kre kre2 : this.koI) {
            kre2.hh(null);
            if (!(kre2.ceY() instanceof pb)) continue;
            pb pb2 = (pb)kre2.ceY();
            pb2.T(true);
        }
        this.bYY();
        this.bYI();
    }

    private void a(gaq gaq2, boolean bl) {
        kqb kqb2 = (kqb)this.MessageDelegator.a(18697, this.getGUID(), gaq2.cC());
        this.MessageDelegator.a((SFMessageBase)gaq2, (SFMessageBase)kqb2);
        kqb2.bu(bl);
        kqb2.r(this.getGUID());
        kqb2.bp(this.pe());
        int n = this.bwr != null ? this.bwr.ordinal() : SFCityType.Unknown.ordinal();
        kqb2.cu(n);
        this.MessageDelegator.w((SFMessageBase)kqb2);
    }

    private void a(bej bej2) {
        if (!bej2.cC().equals((Object)this.aiv())) {
            if (bej2.cmn) {
                this.a(bej2, 19);
            }
            return;
        }
        if (bej2.cml == null) {
            return;
        }
        int n = this.kos.G(bej2.cml, bej2.cmm);
        if (bej2.cmn) {
            this.a(bej2, n);
        }
    }

    private void a(bej bej2, int n) {
        kgs kgs2 = (kgs)this.MessageDelegator.a(18727, this.getGUID(), bej2.cC());
        this.MessageDelegator.a((SFMessageBase)bej2, (SFMessageBase)kgs2);
        kgs2.Hh(n);
        kgs2.as(bej2.Kp());
        this.MessageDelegator.w((SFMessageBase)kgs2);
    }

    private void a(mbi mbi2) {
        if (!mbi2.cC().equals((Object)this.aiv())) {
            if (mbi2.cmn) {
                this.a(mbi2, 10);
            }
            return;
        }
        if (mbi2.lGT == null) {
            return;
        }
        int n = this.kos.aa(mbi2.lGT, mbi2.cmm);
        if (mbi2.cmn) {
            this.a(mbi2, n);
        }
    }

    private void a(mbi mbi2, int n) {
        mbe mbe2 = (mbe)this.MessageDelegator.a(18740, this.getGUID(), mbi2.cC());
        this.MessageDelegator.a((SFMessageBase)mbi2, (SFMessageBase)mbe2);
        mbe2.L = mbi2.lGT;
        mbe2.cW = n;
        this.MessageDelegator.w((SFMessageBase)mbe2);
    }

    private void a(glk glk2) {
        if (!glk2.cC().equals((Object)this.aiv())) {
            return;
        }
        this.jO = SFGuardTowerKOSPolicy.getValueByOrdinal((int)glk2.aEk());
        for (kre kre2 : this.koI) {
            if (kre2.ceY() == null || !(kre2.ceY() instanceof lml)) continue;
            lml lml2 = (lml)kre2.ceY();
            lml2.a(this.ec());
        }
    }

    private void n(SFGUID sFGUID, String string) {
        krh krh2 = (krh)this.MessageDelegator.a(18700, this.getGUID(), sFGUID);
        krh2.bB(this.kos.AY());
        krh2.r(this.getGUID());
        krh2.bp(this.fG);
        krh2.E(this.aHb);
        krh2.bp(this.aHc);
        krh2.gR(0);
        krh2.gU(this.kos.tc());
        krh2.bW((float)this.koA);
        krh2.bX((float)this.pd());
        this.MessageDelegator.w((SFMessageBase)krh2);
        if (this.aiv() != null && !this.aiv().equals((Object)sFGUID)) {
            this.bYU();
            this.bIX();
            this.bYT();
            this.bYS();
        }
        this.eK(sFGUID);
        this.fy(string);
        this.kos.bIV();
        this.koD.HH();
        for (kre kre2 : this.koI) {
            kre2.hh(this.aiv());
            if (!(kre2.ceY() instanceof pb)) continue;
            pb pb2 = (pb)kre2.ceY();
            pb2.T(true);
        }
    }

    private void bYS() {
        for (kre kre2 : this.koI) {
            if (kre2.ceY() == null) continue;
            kre2.ceY().bPA();
        }
        this.koF.clear();
        this.koG.clear();
    }

    private void bYT() {
        for (kre kre2 : this.koI) {
            if (kre2.ceY() == null) continue;
            kre2.ceY().bPz();
        }
        this.koE.clear();
    }

    private void bYU() {
        bjv bjv2 = (bjv)this.MessageDelegator.a(18701, this.getGUID(), this.aiv());
        bjv2.r(this.getGUID());
        this.MessageDelegator.w((SFMessageBase)bjv2);
    }

    private void bIX() {
        this.kos.bIX();
    }

    private void a(iki iki2) {
        if (this.gPD == iki2.Io()) {
            return;
        }
        if (!iki2.nu().equals((Object)this.aiv())) {
            return;
        }
        if (!iki2.Io()) {
            this.kos.ty();
        }
        this.jU(iki2.Io());
    }

    private void a(cab cab2) {
        if (this.koz == cab2.dsm) {
            return;
        }
        if (!cab2.L.equals((Object)this.aiv())) {
            // empty if block
        }
        this.koz = cab2.dsm;
    }

    private void jU(boolean bl) {
        this.gPD = bl;
        this.kos.cb(bl);
        if (this.aiv() != null) {
            iki iki2 = (iki)this.MessageDelegator.a(18698, this.getGUID(), this.aiv());
            iki2.cb(bl);
            iki2.ai(this.aiv());
            this.MessageDelegator.w((SFMessageBase)iki2);
        }
    }

    public SFCityStructureActionType a(jfm jfm2, int n) {
        if (hsj.bvJ().isDescendant(jfm2.ho(), lft.leD) || hsj.bvJ().isDescendant(jfm2.ho(), lft.lez) || hsj.bvJ().isDescendant(jfm2.ho(), lft.lcX)) {
            return SFCityStructureActionType.DESTROY_BUILDING;
        }
        if (this.bYH()) {
            return SFCityStructureActionType.DESTROY_BUILDING;
        }
        return SFCityStructureActionType.DISABLE_BUILDING;
    }

    public boolean b(jfm jfm2) {
        if (jfm2.Jv() == null) {
            assert (false);
            return false;
        }
        float f = jfm2.Jv().baZ().ps(352);
        float f2 = jfm2.Jv().baZ().q(352);
        if (f2 <= 0.0f) {
            return false;
        }
        float f3 = f2 / f;
        return f3 > 0.25f;
    }

    public void x(int n, float f) {
        if (n == 9824) {
            int n2 = -((int)f);
            if (n2 == 0) {
                return;
            }
            this.kos.DK(n2);
            this.bYV();
        }
    }

    public void y(int n, float f) {
        if (n == 9824) {
            int n2 = (int)f;
            if (n2 == 0) {
                return;
            }
            this.kos.DK(n2);
            this.bYV();
        }
    }

    public void bYV() {
        if (this.aiv() == null) {
            return;
        }
        iew iew2 = (iew)this.MessageDelegator.a(18699, this.getGUID(), this.aiv());
        iew2.r(this.getGUID());
        iew2.gR(this.kos.bIY());
        iew2.gU(this.kos.tc());
        iew2.BQ(4);
        this.MessageDelegator.w((SFMessageBase)iew2);
    }

    private void bYW() {
        if (this.aiv() == null) {
            return;
        }
        iew iew2 = (iew)this.MessageDelegator.a(18699, this.getGUID(), this.aiv());
        iew2.bW((float)this.bPn());
        iew2.r(this.getGUID());
        iew2.BQ(1);
        this.MessageDelegator.w((SFMessageBase)iew2);
    }

    public void b(jfm jfm2, List list) {
        this.koD.a(jfm2, list);
    }

    public void c(jfm jfm2) {
        this.koD.a(jfm2);
    }

    public void d(jfm jfm2) {
        if (hsj.bvJ().isDescendant(jfm2.ho(), lft.leD) || hsj.bvJ().isDescendant(jfm2.ho(), lft.lez) || hsj.bvJ().isDescendant(jfm2.ho(), lft.lcX)) {
            return;
        }
        this.kou = this.MessageDelegator.yx().TotalTime;
    }

    public void e(jfm jfm2) {
        if (this.aiv() == null) {
            return;
        }
        this.bU(1, jfm2.bPr().bcL());
    }

    public void f(jfm jfm2) {
        if (this.aiv() == null) {
            return;
        }
        this.bU(2, jfm2.bPr().bcL());
    }

    public void a(jfm jfm2, int n, int n2) {
        if (this.aiv() == null) {
            return;
        }
        this.bYX();
        if (n < 0) {
            this.bU(3, jfm2.bPr().bcL());
            if (this.aiv() != null && this.koM && hsj.bvJ().isDescendant(jfm2.bPr().bcL(), lft.leD)) {
                jcq jcq2 = (jcq)this.MessageDelegator.a(19985, this.getGUID(), this.aiv());
                jcq2.eip = this.koN;
                gms gms2 = this.bZb();
                jcq2.eiq = (Integer)gms2.fGI;
                jcq2.eir = (Integer)gms2.fGJ;
                this.MessageDelegator.w((SFMessageBase)jcq2);
            }
            return;
        }
        if (n2 < 0) {
            this.bU(4, jfm2.bPr().bcL());
            if (this.aiv() != null && this.koM && hsj.bvJ().isDescendant(jfm2.bPr().bcL(), lft.leD)) {
                jcq jcq3 = (jcq)this.MessageDelegator.a(19985, this.getGUID(), this.aiv());
                jcq3.eip = this.koN;
                gms gms3 = this.bZb();
                jcq3.eiq = (Integer)gms3.fGI;
                jcq3.eir = (Integer)gms3.fGJ;
                this.MessageDelegator.w((SFMessageBase)jcq3);
            }
            return;
        }
        if (n2 > n) {
            this.bU(5, jfm2.bPr().bcL());
            return;
        }
        if (n2 < n) {
            this.bU(6, jfm2.bPr().bcL());
            return;
        }
    }

    private void bYX() {
        if (this.koI == null) {
            return;
        }
        this.koA = 0;
        for (kre kre2 : this.koI) {
            if (kre2 == null) {
                assert (false);
                continue;
            }
            if (kre2.ceY() == null) continue;
            this.koA += kre2.ceY().bPn();
        }
        if (this.koA < 0) {
            this.koA = 0;
        }
        if (this.koA > this.pd()) {
            this.koA = this.pd();
        }
        this.bYW();
    }

    public void g(jfm jfm2) {
    }

    private void bU(int n, int n2) {
        int n3;
        fj fj2 = (fj)this.MessageDelegator.a(18713, this.getGUID(), this.aiv());
        fj2.R(n);
        fj2.S(n2);
        fj2.iF = n3 = this.bwr != null ? this.bwr.ordinal() : SFCityType.Unknown.ordinal();
        this.MessageDelegator.w((SFMessageBase)fj2);
    }

    public int bPn() {
        return this.koA;
    }

    public void Hb(int n) {
        this.koA = n;
        if (this.koA < 0) {
            this.koA = 0;
        }
    }

    private void bYY() {
        if (this.koI == null) {
            return;
        }
        for (kre kre2 : this.koI) {
            if (!hsj.bvJ().isDescendant(kre2.bPr().bcL(), lft.let) || kre2.ceY() == null || !kre2.ceY().bPu()) continue;
            kre2.ceY().bPl();
        }
    }

    private boolean bYZ() {
        if (this.koI == null) {
            return false;
        }
        boolean bl = false;
        for (kre kre2 : this.koI) {
            if (!hsj.bvJ().isDescendant(kre2.bPr().bcL(), lft.let) || kre2.ceY() == null || !kre2.ceY().isEnabled()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    public boolean Hc(int n) {
        if (this.koI == null) {
            return false;
        }
        boolean bl = false;
        for (kre kre2 : this.koI) {
            if (!hsj.bvJ().isDescendant(kre2.bPr().bcL(), n) || kre2.ceY() == null || !kre2.ceY().isEnabled()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    public gms bZa() {
        if (this.koI == null) {
            return null;
        }
        for (kre kre2 : this.koI) {
            if (!hsj.bvJ().isDescendant(kre2.bPr().bcL(), lft.ldr) || kre2.ceY() == null || !kre2.ceY().isEnabled()) continue;
            gms gms2 = new gms((Object)kre2.jxW.getPosition(), (Object)kre2.jxW.bcL());
            return gms2;
        }
        return null;
    }

    public gms bZb() {
        if (this.koI == null) {
            return null;
        }
        int n = 0;
        int n2 = 0;
        for (kre kre2 : this.koI) {
            if (!hsj.bvJ().isDescendant(kre2.bPr().bcL(), lft.leD)) continue;
            ++n;
            if (kre2.ceY() == null || !kre2.ceY().isEnabled()) continue;
            ++n2;
        }
        return new gms((Object)n, (Object)n2);
    }

    private kbx[] cvX() {
        kbx[] kbxArray;
        kre kre22;
        ArrayList arrayList = kvs.Il((int)this.koI.size());
        for (kre kre22 : this.koI) {
            if (!kre22.ceT()) continue;
            kbxArray = new kbx();
            kbxArray.ResourceType = kre22.bPr().bcL();
            kbxArray.dvl = kre22.bPr().bcL();
            kbxArray.dvm = kre22.bPr().bcO();
            kbxArray.jYV = kre22.bPr().bcY();
            kbxArray.dvo = kre22.bda();
            kbxArray.aF = kre22.bPr().bcK().ordinal();
            kbxArray.WH = kre22.bPn();
            kbxArray.jYU = kre22.ceU();
            kbxArray.Enabled = kre22.isEnabled();
            kbxArray.jYT = kre22.ceX();
            kbxArray.jYX = kre22.bcZ();
            kbxArray.jYW = kre22.bPm();
            arrayList.add(kbxArray);
        }
        kre kre3 = this.koH;
        kre22 = new kbx();
        kre22.ResourceType = kre3.bPr().bcL();
        kre22.dvl = kre3.bPr().bcL();
        kre22.dvm = kre3.bPr().bcO();
        kre22.jYV = kre3.bPr().bcY();
        kre22.dvo = kre3.bda();
        kre22.aF = kre3.bPr().bcK().ordinal();
        kre22.WH = kre3.bPn();
        kre22.jYU = kre3.ceU();
        kre22.Enabled = kre3.isEnabled();
        kre22.jYT = kre3.ceX();
        kre22.jYX = kre3.bcZ();
        kre22.jYW = kre3.bPm();
        arrayList.add(kre22);
        kbxArray = new kbx[arrayList.size()];
        arrayList.toArray(kbxArray);
        return kbxArray;
    }

    public Set bZc() {
        return this.koF;
    }

    public Set bZd() {
        return this.koG;
    }

    public Set bZe() {
        return this.koE;
    }

    public SFGuardTowerKOSPolicy ec() {
        return this.jO;
    }

    public void aK(SFGUID sFGUID) {
        this.jR = sFGUID;
    }

    public SFGUID AV() {
        return this.jR;
    }

    public static boolean bZf() {
        return kop;
    }

    public static void nA(boolean bl) {
        kop = bl;
    }
}

