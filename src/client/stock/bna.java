// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.city.SFCityElementAddOnAdditionValidationResult;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bna
extends SFCityServer {
    private bsr lbl = null;
    private bmy lbm;
    private boolean lbn = false;
    private int lbo = -1;
    private Double lbp;
    private Map lbq = ner.rzk();

    public bna(SFCityType sFCityType) {
        this.aaa(sFCityType);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.lbl = new bsr(this.GUID);
        this.lbl.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lbl);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 18696: {
                this.aaa((ewc)sFMessageBase);
                break;
            }
            case 12549: {
                if (this.lbl == null) break;
                this.lbl.receiveMessage(sFMessageBase);
                break;
            }
            case 18745: 
            case 18748: 
            case 18754: {
                this.aal(sFMessageBase);
                break;
            }
            case 18707: {
                this.aaa((evw)sFMessageBase);
                break;
            }
            case 18708: {
                this.aaa((evv)sFMessageBase);
                break;
            }
            case 19984: {
                this.aaa((ffi)sFMessageBase);
                break;
            }
            case 18724: {
                this.aaa((exc)sFMessageBase);
                break;
            }
            case 18698: {
                this.aaa((exw)sFMessageBase);
                break;
            }
            case 13945: {
                this.aaa(this.kzq, sFMessageBase, "handleInvulnerabilityMessage()");
                break;
            }
            case 18690: {
                this.aaa((exp)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 11034: {
                this.aae((gxy)sFMessageBase);
                break;
            }
            case 13849: {
                this.aaa((fcq)sFMessageBase);
                break;
            }
            case 18710: {
                this.aaa((evy)sFMessageBase);
                break;
            }
            case 18709: {
                this.aaa((evz)sFMessageBase);
                break;
            }
            case 18711: {
                this.aaa((evr)sFMessageBase);
                break;
            }
            case 18739: {
                this.aaa((ewa)sFMessageBase);
                break;
            }
            case 18712: {
                this.aaa((evu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(evu evu2) {
        if (!evu2.aej().equals(this.dxf())) {
            return;
        }
        this.kzj = SFGuardTowerKOSPolicy.getValueByOrdinal(evu2.kma());
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null || !(bmi2.dyi() instanceof dqb)) continue;
            dqb dqb2 = (dqb)bmi2.dyi();
            dqb2.aac(this.ebw());
        }
    }

    private void aaa(evr evr2) {
        if (!evr2.aej().equals(this.dxf())) {
            if (evr2.aoi) {
                this.aaa(evr2, 19);
            }
            return;
        }
        if (evr2.agfs == null) {
            return;
        }
        int n = this.kys.acl(evr2.agfs, evr2.afsp);
        if (evr2.aoi) {
            this.aaa(evr2, n);
        }
    }

    private void aaa(evr evr2, int n) {
        evs evs2 = (evs)this.MessageDelegator.aap(18727, this.getGUID(), evr2.aej());
        this.MessageDelegator.aab(evr2, evs2);
        evs2.ckd(n);
        evs2.aru(evr2.ksq());
        this.MessageDelegator.abd(evs2);
    }

    private void aaa(ewa ewa2) {
        if (!ewa2.aej().equals(this.dxf())) {
            if (ewa2.aoi) {
                this.aaa(ewa2, 10);
            }
            return;
        }
        if (ewa2.aggd == null) {
            return;
        }
        int n = this.kys.acm(ewa2.aggd, ewa2.afsp);
        if (ewa2.aoi) {
            this.aaa(ewa2, n);
        }
    }

    private void aaa(ewa ewa2, int n) {
        ewb ewb2 = (ewb)this.MessageDelegator.aap(18740, this.getGUID(), ewa2.aej());
        this.MessageDelegator.aab(ewa2, ewb2);
        ewb2.esz = ewa2.aggd;
        ewb2.agn = n;
        this.MessageDelegator.abd(ewb2);
    }

    private void aaa(evz evz2) {
        if (!evz2.aej().equals(this.dxf())) {
            return;
        }
        if (evz2.ksz() == null) {
            return;
        }
        if (!evz2.ksy()) {
            if (evz2.ksx()) {
                if (this.kzi.contains(evz2.ksz())) {
                    return;
                }
                this.kzi.add(evz2.ksz());
                for (bmi bmi2 : this.kzl) {
                    if (bmi2.dyi() == null) continue;
                    bmi2.dyi().axg(evz2.ksz());
                }
            } else {
                if (this.kzh.contains(evz2.ksz())) {
                    return;
                }
                this.kzh.add(evz2.ksz());
                for (bmi bmi3 : this.kzl) {
                    if (bmi3.dyi() == null) continue;
                    bmi3.dyi().axe(evz2.ksz());
                }
            }
        } else if (evz2.ksx()) {
            if (!this.kzi.contains(evz2.ksz())) {
                return;
            }
            this.kzi.remove(evz2.ksz());
            for (bmi bmi4 : this.kzl) {
                if (bmi4.dyi() == null) continue;
                bmi4.dyi().axh(evz2.ksz());
            }
        } else {
            if (!this.kzh.contains(evz2.ksz())) {
                return;
            }
            this.kzh.remove(evz2.ksz());
            for (bmi bmi5 : this.kzl) {
                if (bmi5.dyi() == null) continue;
                bmi5.dyi().axf(evz2.ksz());
            }
        }
    }

    private void aaa(evy evy2) {
        if (!evy2.aej().equals(this.dxf())) {
            return;
        }
        if (evy2.agfz == null || evy2.agga == null) {
            return;
        }
        if (evy2.agfz.length == 0 && evy2.agga.length == 0) {
            return;
        }
        for (SFGUID sFGUID : evy2.agfz) {
            this.kzh.add(sFGUID);
        }
        for (SFGUID sFGUID : evy2.agga) {
            this.kzi.add(sFGUID);
        }
        this.ecz();
    }

    private void ecz() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().aan(this.kzh);
            bmi2.dyi().aao(this.kzi);
        }
    }

    private void aaa(fxa fxa2) {
        this.aaa(fxa2, (exp)this.lbq.get(fxa2.hqo()));
    }

    private void aaa(exw exw2) {
        if (this.kyz == exw2.ehz()) {
            return;
        }
        if (!exw2.auz().equals(this.dxf())) {
            return;
        }
        if (!exw2.ehz()) {
            this.kys.fbo();
            if (this.lbl != null) {
                this.lbl.eyf();
            }
        }
        if (this.lbl != null) {
            this.lbl.aak(this.kys.dyj(), this.kys.getMaxHealth());
        }
        this.ahy(exw2.ehz());
    }

    private void aaa(exc exc2) {
        if (exc2.esz == null) {
            nhv.aav(5, "SFCityServer", "sendCityTakeOverResponse() ClanGUID == null");
            return;
        }
        if (!exc2.esz.equals(this.dxf())) {
            nhv.aav(5, "SFCityServer", "sendCityTakeOverResponse() ClanGUID(" + String.valueOf(exc2.esz) + ") != CityOwner(" + String.valueOf(this.dxf()) + ")");
            return;
        }
        this.ebk();
        this.ebp();
        this.edc();
        this.ajx(null);
        this.ajh(null);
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
        if (this.lbl != null) {
            this.lbl.eyf();
            this.lbl.aak(this.kys.dyj(), this.kys.getMaxHealth());
        }
        this.eak();
        this.eaj();
    }

    private void aaa(evv evv2) {
        if (!evv2.aej().equals(this.dxf())) {
            return;
        }
        if (evv2.kss() == null) {
            return;
        }
        if (evv2.kss().length == 0) {
            return;
        }
        for (SFGUID sFGUID : evv2.agfv) {
            this.kzg.add(sFGUID);
        }
        this.ebc();
    }

    @Override
    public void eam() {
        this.eda();
        super.eam();
    }

    @Override
    public void ean() {
        this.kzq = new bmx(this);
        this.kzq.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.kzq);
    }

    private void eda() {
        this.lbm = new bmy(this);
        this.lbm.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lbm);
        if (this.lbp != null) {
            this.lbm.acu(this.lbp);
            this.lbp = null;
        }
    }

    private void aal(SFMessageBase sFMessageBase) {
        this.aaa(this.lbm, sFMessageBase, "handleMaintenanceMessage()");
    }

    private void aaa(ewc ewc2) {
        if (ewc2.kta()) {
            if (this.dxf() != null) {
                if (this.dxf().equals(ewc2.auz())) assert (false);
                this.aaa(ewc2, false);
            } else {
                this.aal(ewc2.auz(), ewc2.awc());
                this.aaa(ewc2, true);
                this.kys.fbo();
                this.ahy(ewc2.ebl());
                this.kza = ewc2.ktb();
            }
        } else {
            assert (this.dxf() != null);
            this.aal(ewc2.auz(), ewc2.awc());
            this.aaa(ewc2, true);
            this.kys.fbo();
            this.ahy(ewc2.ebl());
            this.kza = ewc2.ktb();
            this.ebn();
            this.eat();
        }
        if (this.lbl != null) {
            this.lbl.eyf();
            this.lbl.aak(this.kys.dyj(), this.kys.getMaxHealth());
        }
        if (this.lbm != null) {
            this.lbm.aia(true);
        }
        this.ebd();
    }

    private void aal(SFGUID sFGUID, String string) {
        evx evx2 = (evx)this.MessageDelegator.aap(18700, this.getGUID(), sFGUID);
        evx2.alr(this.kys.ehs());
        evx2.als(this.getGUID());
        evx2.aev(this.gql);
        evx2.abs(this.gqn);
        evx2.abo(this.gqo);
        evx2.aln(0);
        evx2.avg(this.kys.gwr());
        evx2.afw(this.kzb);
        evx2.afx(this.dxg());
        evx2.aaa(this.kvk);
        evx2.avw(this.dxd());
        this.MessageDelegator.abd(evx2);
        if (this.dxf() != null && !this.dxf().equals(sFGUID)) {
            this.ebi();
            this.ebk();
            this.ebp();
            this.edc();
            if (pzk.ulb() != null) {
                pzk.ulb().aac(this);
            }
        }
        this.ajx(sFGUID);
        this.ajh(string);
        this.kys.jii();
        this.kze.dxj();
        for (bmi bmi2 : this.kzl) {
            bmi2.ajy(this.dxf());
            if (!(bmi2.dyi() instanceof dqj)) continue;
            dqj dqj2 = (dqj)bmi2.dyi();
            dqj2.asl(true);
        }
        this.eak();
    }

    private void aaa(evw evw2) {
        if (!evw2.aej().equals(this.dxf())) {
            return;
        }
        if (evw2.ksu() == null) {
            return;
        }
        if (evw2.kst()) {
            if (this.kzg.contains(evw2.ksu())) {
                return;
            }
            this.kzg.add(evw2.ksu());
            if (this.kys != null) {
                this.kys.acl(evw2.ksu(), 24);
            }
            for (bmi bmi2 : this.kzl) {
                if (bmi2.dyi() == null) continue;
                bmi2.dyi().axc(evw2.ksu());
            }
            return;
        }
        if (!this.kzg.remove(evw2.ksu())) {
            return;
        }
        for (bmi bmi3 : this.kzl) {
            if (bmi3.dyi() == null) continue;
            bmi3.dyi().axd(evw2.ksu());
        }
    }

    @Override
    public void ebg() {
        super.ebg();
        if (this.kys == null) {
            return;
        }
        this.edc();
        if (this.lbl != null) {
            this.lbl.eyf();
            this.lbl.aak(this.kys.dyj(), this.kys.getMaxHealth());
        }
    }

    @Override
    public void ebi() {
        if (this.dxf() != null) {
            this.edb();
        }
    }

    private void edb() {
        ewt ewt2 = (ewt)this.MessageDelegator.aap(18701, this.getGUID(), this.dxf());
        ewt2.als(this.getGUID());
        this.MessageDelegator.abd(ewt2);
    }

    private void aaa(ewc ewc2, boolean bl) {
        ewd ewd2 = (ewd)this.MessageDelegator.aap(18697, this.getGUID(), ewc2.aej());
        this.MessageDelegator.aab(ewc2, ewd2);
        ewd2.avm(bl);
        ewd2.als(this.getGUID());
        ewd2.aev(this.dxa());
        int n = this.kvk != null ? this.kvk.ordinal() : SFCityType.Unknown.ordinal();
        ewd2.aug(n);
        this.MessageDelegator.abd(ewd2);
    }

    public void acu(double d) {
        if (this.lbm != null) {
            this.lbm.acu(d);
        }
    }

    public double dzw() {
        if (this.lbm != null) {
            return this.lbm.dzw();
        }
        return 0.0;
    }

    private void edc() {
        for (bmi bmi2 : this.kzl) {
            if (bmi2.dyi() == null) continue;
            bmi2.dyi().hil();
        }
        this.kzh.clear();
        this.kzi.clear();
    }

    @Override
    public void aac(mbk mbk2) {
        super.aac(mbk2);
        mbk2.aggw.acu(this.dzw());
        nhv.acv(this.getClass().getSimpleName(), "fillInPersistenceData() : getNextMaintenancePaymentDue: " + this.dzw());
    }

    private void aaa(ffi ffi2) {
        this.lbn = ffi2.ahde;
        this.lbo = ffi2.ahdd;
        ffj ffj2 = (ffj)this.MessageDelegator.aap(19985, this.getGUID(), ffi2.aej());
        ffj2.ahdf = this.lbo;
        nhz nhz2 = this.ebq();
        ffj2.ahdg = (Integer)nhz2.bszv;
        ffj2.ahdh = (Integer)nhz2.bszw;
        this.MessageDelegator.abd(ffj2);
        if ((Integer)nhz2.bszw > 0 && this.lbl != null) {
            this.lbl.aak(this.kys.dyj(), this.kys.getMaxHealth());
        }
    }

    @Override
    public void aaa(float f, SFGUID sFGUID, boolean bl) {
        if (this.lbl != null) {
            this.lbl.aaa(f, sFGUID, bl, this.kys.getMaxHealth(), this.kys.dyj());
        }
    }

    @Override
    public void aad(mbk mbk2) {
        this.lbp = mbk2.aggw.dzw();
        this.aal(mbk2.ngk, mbk2.ngj);
    }

    @Override
    public void ahy(boolean bl) {
        super.ahy(bl);
        this.edd();
    }

    public void edd() {
        if (this.dxf() != null) {
            double d = this.dzw();
            exw exw2 = (exw)this.MessageDelegator.aap(18698, this.getGUID(), this.dxf());
            exw2.aig(this.kyz);
            exw2.ahp(this.dxf());
            exw2.acu(d);
            this.MessageDelegator.abd(exw2);
            if (this.lbm != null) {
                this.lbm.acv(d);
            }
        }
    }

    private void abx(int n, int n2) {
        int n3;
        exs exs2 = (exs)this.MessageDelegator.aap(18713, this.getGUID(), this.dxf());
        exs2.cjk(n);
        exs2.aai(n2);
        exs2.kxq = n3 = this.kvk != null ? this.kvk.ordinal() : SFCityType.Unknown.ordinal();
        this.MessageDelegator.abd(exs2);
    }

    @Override
    public void aaf(dqd dqd2) {
        if (this.dxf() == null) {
            return;
        }
        this.abx(1, dqd2.dxr().dyx());
    }

    @Override
    public void aag(dqd dqd2) {
        if (this.dxf() == null) {
            return;
        }
        this.abx(2, dqd2.dxr().dyx());
    }

    @Override
    public void aaa(dqd dqd2, int n, int n2) {
        if (this.dxf() == null) {
            return;
        }
        this.ede();
        if (n < 0) {
            this.abx(3, dqd2.dxr().dyx());
            if (this.dxf() != null && this.lbn && SFGamelogicInfo.sby().adz(dqd2.dxr().dyx(), SFResourceConstants.uxz)) {
                ffj ffj2 = (ffj)this.MessageDelegator.aap(19985, this.getGUID(), this.dxf());
                ffj2.ahdf = this.lbo;
                nhz nhz2 = this.ebq();
                ffj2.ahdg = (Integer)nhz2.bszv;
                ffj2.ahdh = (Integer)nhz2.bszw;
                this.MessageDelegator.abd(ffj2);
            }
            return;
        }
        if (n2 < 0) {
            this.abx(4, dqd2.dxr().dyx());
            if (this.dxf() != null && this.lbn && SFGamelogicInfo.sby().adz(dqd2.dxr().dyx(), SFResourceConstants.uxz)) {
                ffj ffj3 = (ffj)this.MessageDelegator.aap(19985, this.getGUID(), this.dxf());
                ffj3.ahdf = this.lbo;
                nhz nhz3 = this.ebq();
                ffj3.ahdg = (Integer)nhz3.bszv;
                ffj3.ahdh = (Integer)nhz3.bszw;
                this.MessageDelegator.abd(ffj3);
            }
            return;
        }
        if (n2 > n) {
            this.abx(5, dqd2.dxr().dyx());
            return;
        }
        if (n2 < n) {
            this.abx(6, dqd2.dxr().dyx());
            return;
        }
    }

    @Override
    public void ebm() {
        if (this.dxf() == null) {
            return;
        }
        ewe ewe2 = (ewe)this.MessageDelegator.aap(18699, this.getGUID(), this.dxf());
        ewe2.als(this.getGUID());
        ewe2.aln(this.kys.jil());
        ewe2.avg(this.kys.gwr());
        ewe2.ckf(4);
        this.MessageDelegator.abd(ewe2);
    }

    private void ede() {
        if (this.kzl == null) {
            return;
        }
        this.kzb = 0;
        for (bmi bmi2 : this.kzl) {
            if (bmi2 == null) {
                assert (false);
                continue;
            }
            if (bmi2.dyi() == null) continue;
            this.kzb += bmi2.dyi().dyg();
        }
        if (this.kzb < 0) {
            this.kzb = 0;
        }
        if (this.kzb > this.dxg()) {
            this.kzb = this.dxg();
        }
        this.edf();
    }

    private void edf() {
        if (this.dxf() == null) {
            return;
        }
        ewe ewe2 = (ewe)this.MessageDelegator.aap(18699, this.getGUID(), this.dxf());
        ewe2.afw(this.dyg());
        ewe2.als(this.getGUID());
        ewe2.ckf(1);
        this.MessageDelegator.abd(ewe2);
    }

    @Override
    public void aaa(mbk mbk2) {
        super.aaa(mbk2);
        this.ede();
    }

    @Override
    public boolean aab(mbk mbk2) {
        return mbk2.qsf();
    }

    @Override
    public void eay() {
        super.eay();
        if (!this.kyz) {
            return;
        }
        ffh ffh2 = (ffh)this.MessageDelegator.aap(19973, this.getGUID(), this.dxf());
        ffh2.als(this.getGUID());
        ffh2.atu(this.dxg());
        ffh2.aev(this.dxa());
        int n = this.kvk != null ? this.kvk.ordinal() : SFCityType.Unknown.ordinal();
        ffh2.aug(n);
        this.MessageDelegator.abd(ffh2);
    }

    private void aaa(exp exp2) {
        int n;
        exq exq2 = (exq)this.MessageDelegator.aap(18695, this.getGUID(), exp2.aej());
        this.MessageDelegator.aab(exp2, exq2);
        if (kyp && !this.aaa(exp2.auz(), exp2.kle(), SFClanRole.decode(exp2.ava(), SFClanRole.class), 1)) {
            exq2.cib(2);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (!this.kza) {
            exq2.cib(13);
            this.MessageDelegator.abd(exq2);
            return;
        }
        bmi bmi2 = this.auh(exp2.ktt());
        if (bmi2 == null) {
            exq2.cib(7);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (bmi2.dyb()) {
            exq2.cib(6);
            this.MessageDelegator.abd(exq2);
            return;
        }
        if (!bmi2.acr(this.MessageDelegator.fcs().TotalTime)) {
            float f = bmi2.acs(this.MessageDelegator.fcs().TotalTime);
            exq2.cib(4);
            exq2.arm(f);
            this.MessageDelegator.abd(exq2);
            return;
        }
        boolean bl = exp2.kty();
        if (exp2.ktu() == bmi2.dxx() && !bl) {
            exq2.cib(3);
            this.MessageDelegator.abd(exq2);
            return;
        }
        int n2 = bmi2.dxx();
        int n3 = bmi2.dya();
        boolean bl2 = true;
        int n4 = 0;
        switch (exp2.kkn()) {
            case 4: {
                if (n2 < 0) break;
                n4 = 9;
                bl2 = false;
                break;
            }
            case 1: {
                if (n2 < 0 || n2 != exp2.ktu() - 1 || n2 == n3) {
                    n4 = 9;
                    bl2 = false;
                }
                if (bmi2.isEnabled()) break;
                n4 = 11;
                bl2 = false;
                break;
            }
            case 2: {
                if (n2 >= 1 && n2 - 1 == exp2.ktu()) break;
                n4 = 9;
                bl2 = false;
                break;
            }
            case 3: {
                if (n2 >= 0) break;
                n4 = 9;
                bl2 = false;
                break;
            }
            case 5: {
                SFCityElementAddOnAdditionValidationResult sFCityElementAddOnAdditionValidationResult = this.aab(bmi2);
                if (sFCityElementAddOnAdditionValidationResult == SFCityElementAddOnAdditionValidationResult.OK) break;
                n4 = sFCityElementAddOnAdditionValidationResult.getCityStructureModifyResponseMessageResult();
                bl2 = false;
                break;
            }
            default: {
                n4 = 12;
                bl2 = false;
            }
        }
        int n5 = this.aaa(bl, exp2, bmi2);
        assert (n5 > 0);
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n5);
        if (njb2 == null) {
            assert (false);
            bl2 = false;
            n4 = 12;
        }
        if (!bl2) {
            exq2.cib(n4);
            exq2.arm(0.0f);
            this.MessageDelegator.abd(exq2);
            return;
        }
        boolean bl3 = false;
        if (kyq) {
            bl3 = this.edg();
        }
        float f = bl ? 1.0f : njb2.sjg();
        int n6 = n = bl ? exp2.getResourceType() : SFResourceConstants.vbc;
        if (!bl3 && (float)exp2.ktx() < f && kyp) {
            exq2.cib(10);
            exq2.arm(0.0f);
            this.MessageDelegator.abd(exq2);
            return;
        }
        bmi2.ahu(true);
        this.lbq.put(new Integer(this.dah), exp2);
        if (!bl3) {
            if (kyp) {
                fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), exp2.kle());
                fwz2.ResourceType = n;
                fwz2.gjm = (int)f;
                fwz2.blt(this.dah);
                if (bl) {
                    this.kzd.put(this.dah, exp2);
                }
                this.MessageDelegator.abd(fwz2);
            } else {
                fxa fxa2 = (fxa)this.MessageDelegator.aap(7982, this.getGUID(), this.getGUID());
                fxa2.blt(this.dah);
                fxa2.aikt = true;
                fxa2.gjm = (int)f;
                fxa2.ResourceType = n;
                this.MessageDelegator.abd(fxa2);
            }
        } else if (kyp) {
            fcp fcp2 = (fcp)this.MessageDelegator.aap(13848, this.getGUID(), this.dxf());
            fcp2.avf(true);
            fcp2.blt(this.dah);
            fcp2.akx((int)f);
            fcp2.aai(n);
            this.MessageDelegator.abd(fcp2);
        } else {
            fcq fcq2 = (fcq)this.MessageDelegator.aap(13849, this.getGUID(), this.getGUID());
            fcq2.cib(0);
            fcq2.blt(this.dah);
            this.receiveMessage(fcq2);
        }
        ++this.dah;
    }

    private boolean edg() {
        if (this.kzl == null) {
            return false;
        }
        boolean bl = false;
        for (bmi bmi2 : this.kzl) {
            if (!SFGamelogicInfo.sby().adz(bmi2.dxr().dyx(), SFResourceConstants.uxj) || bmi2.dyi() == null || !bmi2.dyi().isEnabled()) continue;
            bl = true;
            break;
        }
        return bl;
    }

    private int aaa(boolean bl, exp exp2, bmi bmi2) {
        return bl ? exp2.getResourceType() : bmi2.atv(exp2.ktu());
    }

    private void aae(gxy gxy2) {
        exp exp2 = (exp)this.lbq.remove(new Integer(gxy2.lpc()));
        if (exp2 == null) {
            assert (false);
            return;
        }
        exq exq2 = (exq)this.MessageDelegator.aap(18695, this.getGUID(), gxy2.aej());
        this.MessageDelegator.aab(exp2, exq2);
        exq2.cib(8);
        this.MessageDelegator.abd(exq2);
    }

    private void aaa(fcq fcq2) {
        exp exp2 = (exp)this.lbq.remove(fcq2.hqo());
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
        if (fcq2.kph() != 0) {
            bmi2.ahu(false);
            List list = this.eba();
            exx[] exxArray = new exx[list.size()];
            list.toArray(exxArray);
            exx exx2 = new exx();
            exx2.zhi = this.kzk.dxr().dyw().ordinal();
            exx2.kwz = this.kzk.dxx();
            exx2.kwd = this.kzk.dxq();
            exx2.kwu = this.kzk.dxr().dya();
            exx2.ResourceType = this.kzk.dxr().dyx();
            exx2.Position = this.kzk.dxr().getPosition();
            exx2.Rotation = this.kzk.dxr().getRotation();
            exq2.aaa(exxArray);
            exq2.aaa(exx2);
            exq2.cib(1);
            this.MessageDelegator.abd(exq2);
            return;
        }
        this.aad(bmi2);
        List list = this.eba();
        exx[] exxArray = new exx[list.size()];
        list.toArray(exxArray);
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

    public boolean edh() {
        return this.kvf != null && !this.kvf.isEmpty();
    }

    public double aav(long l) {
        if (this.lbm == null) {
            nhv.acz("SFClanCityServer", "adjustNextMaintenancePaymentDue() Maintenance manager is null, cannot adjust maintenance for holding " + this.gql);
            return this.dzw();
        }
        return this.lbm.aav(l);
    }
}

