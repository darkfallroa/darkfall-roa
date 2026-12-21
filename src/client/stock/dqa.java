// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dqa
extends dqd
implements bss {
    private cra yqu = null;
    private Map yqv = ner.rzk();
    private int dah = 0;
    private Map yqw = ner.rzk();
    private Map yqx = ner.rzk();
    private int yqy = 0;
    private List yqz = ner.rzj();
    private List yra = ner.rzj();
    private SFStructureStatus cpgu = SFStructureStatus.ENABLED;

    public Set gxb() {
        return this.yqu.gxb();
    }

    @Override
    public void jii() {
        if (this.yqu == null) {
            return;
        }
        if (this.kwf.dxi().isFaction()) {
            crj crj2 = (crj)this.yqu;
            crj2.aad(this.kwf.eae());
            crj2.aev(this.kwf.dxa());
            crj2.abs(this.kwf.dxc());
            crj2.abo(this.kwf.dxb());
            crj2.als(this.kwf.getGUID());
            this.jkf();
            crj2.bhv(SFDarkfallAlignmentRules.acp());
        } else if (this.kwf.dxi().isClan()) {
            crh crh2 = (crh)this.yqu;
            crh2.aew(this.kwf.dxh());
            crh2.aev(this.kwf.dxa());
            crh2.abs(this.kwf.dxc());
            crh2.abo(this.kwf.dxb());
            crh2.als(this.kwf.getGUID());
        }
    }

    public SFGUID ehs() {
        if (this.yqu == null) {
            return null;
        }
        return this.yqu.getGUID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        this.jij();
    }

    private void jij() {
        if (this.yqu == null) {
            return;
        }
        if (!this.yqz.isEmpty()) {
            for (epb epb2 : this.yqz) {
                this.aaa((eoo)epb2);
            }
            this.yqz.clear();
        }
        if (!this.yra.isEmpty()) {
            for (epb epb2 : this.yra) {
                this.aab((eos)epb2);
            }
            this.yra.clear();
        }
    }

    public void aig(boolean bl) {
        this.aad(this.yqu, !bl);
        if (bl) {
            this.fbp();
        }
    }

    @Override
    public void fbo() {
        this.fbp();
        if (this.yqu == null) {
            return;
        }
        ((aga)this.yqu.gvz().adb(352)).aoy();
    }

    @Override
    public boolean aaa(SFMessageBase sFMessageBase, cgf cgf2) {
        if (sFMessageBase.kov() == 18688) {
            this.kwf.receiveMessage(sFMessageBase);
            return true;
        }
        switch (sFMessageBase.kor()) {
            case 17415: {
                this.aaa((eom)sFMessageBase);
                return true;
            }
            case 17409: {
                this.aab((eoj)sFMessageBase);
                return true;
            }
            case 17417: {
                this.aaa((eoi)sFMessageBase);
                return true;
            }
            case 17424: {
                this.aaa((eoo)sFMessageBase);
                return true;
            }
            case 17432: {
                this.aaa((eol)sFMessageBase);
                return true;
            }
            case 17433: {
                this.aaa((eos)sFMessageBase);
                return true;
            }
            case 17416: {
                eon eon2 = (eon)sFMessageBase;
                if (eon2.hqo() != 3210330) {
                    return false;
                }
                this.aan(eon2);
                return true;
            }
        }
        return false;
    }

    private void aan(eon eon2) {
        if (this.kwf instanceof bnh) {
            this.kwf.receiveMessage(eon2);
            return;
        }
        if (eon2.aej() == null) {
            return;
        }
        eon eon3 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), eon2.aej());
        rov.aaa(eon3, rov.aav(eon2), 13, 0, this.kwf != null ? this.kwf.dxa() : null);
        this.MessageDelegator.abd(eon3);
    }

    private void aae(eok eok2) {
        eos eos2 = (eos)this.yqx.remove(eok2.hqo());
        if (eos2 == null) {
            nhv.acz("SFBindStoneStructure", "handleBindStoneBindResponseMessage(): No faction bind restore request found!");
            return;
        }
        this.yqu.aaa(eos2, eok2.afsc, this.kwf.getGUID());
    }

    private void aaa(eol eol2) {
        if (this.yqu == null) {
            return;
        }
        if (this.dxv().dxi().isFaction()) {
            ((crj)this.yqu).aaa(eol2);
        }
    }

    @Override
    public void jik() {
        super.jik();
    }

    @Override
    protected void afg(int n, int n2) {
        eoq eoq2 = (eoq)this.MessageDelegator.aap(17411, this.getGUID(), net.bpaa);
        eoq2.aai(n);
        eoq2.blt(n2);
        eoq2.avn(true);
        eoq2.setPosition(this.kwc.getPosition());
        eoq2.setRotation(this.kwc.getRotation());
        eoq2.bgf(this.getGUID());
        eoq2.aeo(this.kwf.dxa());
        this.MessageDelegator.abd(eoq2);
    }

    @Override
    protected void aaw(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cra);
        cra cra2 = (cra)sFPhysicalObject;
        epe epe2 = (epe)this.MessageDelegator.aap(17414, this.getGUID(), net.bpaa);
        epe2.alr(cra2.getGUID());
        epe2.avp(true);
        this.MessageDelegator.abd(epe2);
        this.MessageDelegator.aoi(cra2.getGUID());
        super.aaw(sFPhysicalObject);
    }

    @Override
    public void dyf() {
        this.yqu.aab(this);
        this.yqu = null;
        super.dyf();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17412: {
                this.aac((eor)sFMessageBase);
                break;
            }
            case 13860: {
                this.aaa((eyy)sFMessageBase);
                break;
            }
            case 17410: {
                this.aae((eok)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(eor eor2) {
        if (eor2.hqo() < yso) {
            assert (false);
            return;
        }
        this.ysl = true;
        if (eor2.kqi() == null) {
            return;
        }
        if (eor2.hqo() == ysp) {
            assert (false);
            return;
        }
        if (eor2.hqo() == yso) {
            this.aaw(this.yqu);
            if (this.yqu != null) {
                this.yqu.aab(this);
            }
            this.yqu = null;
            this.aaa((SFPhysicalObject)null);
        }
        this.yqu = eor2.kqi();
        this.aaa(this.yqu);
        this.yqu.aaa(this);
        this.yqu.aaa(this);
        this.yqu.aaa(this);
        this.jii();
        if (eor2.hqo() == ysr) {
            this.jjp();
        } else {
            this.hkp();
        }
        this.yqu.gxe();
        this.aad(this.gbc(), true);
    }

    private void aaa(eom eom2) {
        eon eon2 = (eon)this.MessageDelegator.aap(17416, this.getGUID(), eom2.aej());
        this.MessageDelegator.aab(eom2, eon2);
        assert (this.kwf != null);
        eon2.als(this.kwf.getGUID());
        eon2.ahp(this.kwf.dxf());
        eon2.avm(true);
        eon2.aev(this.kwf.dxa());
        eon2.atu(this.kwf.dxg());
        if (this.yqu != null && this.yqu.gdz() != null) {
            eon2.abs(this.yqu.gdz().gaw());
        } else {
            eon2.abs(new SFVector3());
        }
        eon2.ark(this.kwf.dxb());
        nhz nhz2 = this.kwf.ebq();
        eon2.cis((Integer)nhz2.bszv);
        eon2.cit((Integer)nhz2.bszw);
        eon2.aaa(this.kwf.dxi());
        eon2.aad(this.kwf.eae());
        this.MessageDelegator.abd(eon2);
    }

    private void aaa(eoi eoi2) {
        assert (this.yqu != null);
        if (!this.yqu.awe(eoi2.dbz)) {
            return;
        }
        this.aun(eoi2.dbz);
    }

    public int acl(SFGUID sFGUID, int n) {
        if (this.yqu == null) {
            return 21;
        }
        if (!this.yqu.awe(sFGUID)) {
            return 20;
        }
        int n2 = this.yqu.abt(sFGUID, n);
        this.kwf.ebm();
        this.abe(sFGUID, false);
        return n2;
    }

    public int acm(SFGUID sFGUID, int n) {
        if (this.yqu == null) {
            return 21;
        }
        if (!(this.yqu instanceof crh)) {
            return 11;
        }
        crh crh2 = (crh)this.yqu;
        List list = crh2.awk(sFGUID);
        if (list == null || list.isEmpty()) {
            return 25;
        }
        for (SFGUID sFGUID2 : list) {
            int n2 = crh2.abt(sFGUID2, n);
            if (n2 != 13) continue;
            this.abe(sFGUID2, false);
        }
        this.kwf.ebm();
        return 23;
    }

    private void aaa(eoo eoo2) {
        if (this.yqu == null) {
            this.yqz.add(eoo2);
            return;
        }
        if (this.yqu instanceof crh) {
            if (this.kwf.dxf() == null) {
                nhv.aav(5, "SFBindStoneStructure", "handleBindStoneClanStoneBindRestoreRequestMessage() No City. Debying: " + String.valueOf(eoo2.afry));
                this.yqu.aaa(eoo2, 11, this.kwf.getGUID());
                return;
            }
            if (this.kwf.dxf().equals(eoo2.abny)) {
                this.abx(eoo2.afry, eoo2.abny);
                this.yqu.aaa(eoo2, 1, this.kwf.getGUID());
                return;
            }
            this.yqw.put(this.yqy, eoo2);
            eyx eyx2 = (eyx)this.MessageDelegator.aap(13859, this.getGUID(), this.kwf.dxf());
            eyx2.nhn = this.yqy++;
            eyx2.afrz = eoo2.afrz;
            eyx2.abny = eoo2.abny;
            eyx2.afry = eoo2.afry;
            this.MessageDelegator.abd(eyx2);
            return;
        }
        this.yqu.abx(eoo2.afry, eoo2.abny);
        this.yqu.aaa(eoo2, 1, this.kwf.getGUID());
    }

    private void aaa(eos eos2) {
        if (!this.kwf.dxi().isFaction()) {
            nhv.acz("SFBindStoneStructure", "handleBindStoneFactionStoneBindRestoreRequestMessage(): Received a faction stone bind restore message, but city type is not faction! City type: " + this.kwf.dxi().name());
        }
        if (this.yqu == null) {
            this.yra.add(eos2);
            return;
        }
        this.aab(eos2);
    }

    private void aab(eos eos2) {
        this.yqx.put(this.yqy, eos2);
        eoj eoj2 = (eoj)this.MessageDelegator.aap(17409, this.getGUID(), this.getGUID());
        eoj2.nhn = this.yqy++;
        eoj2.abny = eos2.esz;
        eoj2.afry = eos2.dbz;
        eoj2.aauz = eos2.aauz;
        eoj2.afsa = eos2.fxx;
        eoj2.afsb = eos2.afsb;
        eoj2.afrz = eos2.dak;
        this.aac(eoj2);
    }

    private void aab(eoj eoj2) {
        if (this.yqu == null) {
            assert (false);
            eok eok2 = (eok)this.MessageDelegator.aap(17410, this.getGUID(), eoj2.aej());
            this.MessageDelegator.aab(eoj2, eok2);
            eok2.afsc = 12;
            eok2.jmx = null;
            eok2.qvt = false;
            eok2.gao = "";
            eok2.gan = -1;
            this.MessageDelegator.abd(eok2);
            return;
        }
        int n = -1;
        if (this.kwf.dxi().isFaction()) {
            this.aac(eoj2);
            return;
        }
        if (this.kwf.dxf() == null) {
            this.yqu.aaa(eoj2, 12, this.kwf.getGUID());
            return;
        }
        n = this.yqu.aaa(eoj2);
        if (n != 1) {
            this.yqu.aaa(eoj2, n, this.kwf.getGUID());
            return;
        }
        if (this.yqu instanceof crh) {
            if (this.kwf.dxf().equals(eoj2.abny)) {
                this.abx(eoj2.afry, eoj2.abny);
                this.yqu.aaa(eoj2, n, this.kwf.getGUID());
                return;
            }
            this.yqv.put(this.dah, eoj2);
            eyx eyx2 = (eyx)this.MessageDelegator.aap(13859, this.getGUID(), this.kwf.dxf());
            eyx2.nhn = this.dah++;
            eyx2.afrz = eoj2.afrz;
            eyx2.abny = eoj2.abny;
            eyx2.afry = eoj2.afry;
            this.MessageDelegator.abd(eyx2);
            return;
        }
        this.yqu.aaa(eoj2, n, this.kwf.getGUID());
    }

    private void aac(eoj eoj2) {
        if (!this.kwf.eaf()) {
            nhv.acv("SFBindStoneStructure", "handleRaceAllianceCityBindStoneBindRequestMessage() BindStone Not Active");
            this.yqu.aaa(eoj2, 12, this.kwf.getGUID());
            return;
        }
        int n = this.yqu.aaa(eoj2);
        if (n != 1) {
            nhv.acv("SFBindStoneStructure", "handleRaceAllianceCityBindStoneBindRequestMessage() Bindstone bindrequest not OK: " + n);
            this.yqu.aaa(eoj2, n, this.kwf.getGUID());
            return;
        }
        if (!eoj2.afsa) {
            this.yqu.aaa(eoj2, 33, this.kwf.getGUID());
            return;
        }
        if (!SFDarkfallAlignmentRules.aaa(this.kwf.eae(), eoj2.aauz, eoj2.afsa, eoj2.afsb, this.coi())) {
            this.yqu.aaa(eoj2, 11, this.kwf.getGUID());
            return;
        }
        this.abx(eoj2.afry, eoj2.abny);
        this.yqu.aaa(eoj2, n, this.kwf.getGUID());
    }

    private void aaa(eyy eyy2) {
        eoj eoj2 = (eoj)this.yqv.remove(eyy2.hqo());
        if (eoj2 != null) {
            if (this.yqu == null) {
                assert (false);
                eok eok2 = (eok)this.MessageDelegator.aap(17410, this.getGUID(), eoj2.aej());
                this.MessageDelegator.aab(eoj2, eok2);
                eok2.afsc = 12;
                eok2.jmx = null;
                eok2.qvt = false;
                eok2.gao = "";
                eok2.gan = -1;
                this.MessageDelegator.abd(eok2);
                return;
            }
            int n = -1;
            if (!eyy2.aej().equals(this.kwf.dxf())) {
                this.yqu.aaa(eoj2, 10, this.kwf.getGUID());
                return;
            }
            n = this.yqu.aaa(eoj2);
            if (n != 1) {
                this.yqu.aaa(eoj2, n, this.kwf.getGUID());
                return;
            }
            if (eyy2.afsc != 1) {
                this.yqu.aaa(eoj2, eyy2.afsc, this.kwf.getGUID());
                return;
            }
            this.abx(eoj2.afry, eoj2.abny);
            this.yqu.aaa(eoj2, eyy2.afsc, this.kwf.getGUID());
            return;
        }
        eoo eoo2 = (eoo)this.yqw.remove(eyy2.hqo());
        if (eoo2 != null) {
            if (this.yqu == null) {
                assert (false);
                eok eok3 = (eok)this.MessageDelegator.aap(17410, this.getGUID(), eoo2.aej());
                this.MessageDelegator.aab(eoo2, eok3);
                eok3.afsc = 12;
                eok3.jmx = null;
                eok3.qvt = false;
                eok3.gao = "";
                eok3.gan = -1;
                this.MessageDelegator.abd(eok3);
                return;
            }
            if (!eyy2.aej().equals(this.kwf.dxf())) {
                this.yqu.aaa(eoo2, 10, this.kwf.getGUID());
                return;
            }
            if (eyy2.afsc != 1) {
                this.yqu.aaa(eoo2, eyy2.afsc, this.kwf.getGUID());
                return;
            }
            this.abx(eoo2.afry, eoo2.abny);
            this.yqu.aaa(eoo2, eyy2.afsc, this.kwf.getGUID());
            return;
        }
    }

    private void abx(SFGUID sFGUID, SFGUID sFGUID2) {
        this.yqu.abx(sFGUID, sFGUID2);
        this.kwf.ebm();
        this.abe(sFGUID, true);
    }

    private void aun(SFGUID sFGUID) {
        this.yqu.awf(sFGUID);
        this.kwf.ebm();
        this.abe(sFGUID, false);
    }

    private void abe(SFGUID sFGUID, boolean bl) {
        if (this.kwf.dxf() != null) {
            evt evt2 = (evt)this.MessageDelegator.aap(18706, this.getGUID(), this.kwf.dxf());
            evt2.agft = bl;
            evt2.lms = this.kwf.getGUID();
            evt2.mvx = sFGUID;
            this.MessageDelegator.abd(evt2);
        }
    }

    @Override
    public void aad(SFPhysicalObject sFPhysicalObject) {
        assert (sFPhysicalObject instanceof cra);
        assert (sFPhysicalObject == this.yqu);
        this.kwf.eay();
    }

    @Override
    public boolean aab(SFPhysicalObject sFPhysicalObject, afu afu2) {
        return true;
    }

    public void ccw(int n) {
        int n2 = this.yqu.gwr() + n;
        if (n2 < 0) {
            assert (false);
            n2 = 0;
        }
        this.yqu.bhs(n2);
    }

    public void ebk() {
        if (this.yqu != null) {
            this.yqu.bhy(10);
        }
    }

    public int jil() {
        if (this.yqu == null) {
            return 0;
        }
        return this.yqu.gwq();
    }

    public int gwr() {
        if (this.yqu == null) {
            return 0;
        }
        return this.yqu.gwr();
    }

    @Override
    public bbl gwy() {
        return this.yqu.gwy();
    }

    @Override
    public void aaa(SFPhysicalObject sFPhysicalObject, afu afu2) {
        nhv.acw("SFBindStoneStructure", "handleFloatAttributeChanged() Attrib changed!");
        super.aaa(sFPhysicalObject, afu2);
    }

    @Override
    public void aac(float f, SFGUID sFGUID, boolean bl) {
        if (this.kwf != null) {
            this.kwf.aaa(f, sFGUID, bl);
        }
    }

    public cra jim() {
        return this.yqu;
    }

    public void aaf(cra cra2) {
        this.yqu = cra2;
    }

    public SFStructureStatus xjg() {
        return this.cpgu;
    }

    public void aab(SFStructureStatus sFStructureStatus) {
        this.cpgu = sFStructureStatus;
        this.afh(12816, sFStructureStatus.ordinal());
        if (!sFStructureStatus.hasFactionVulnerabilityCountdown()) {
            this.aom(-1.0f);
        }
    }

    public boolean etj(int n) {
        SFPhysicalObject sFPhysicalObject = this.gbc();
        if (sFPhysicalObject == null || !sFPhysicalObject.isInitialized()) {
            return false;
        }
        this.afh(12864, n);
        return true;
    }

    @Override
    protected void afh(int n, int n2) {
        super.afh(n, n2);
    }
}

