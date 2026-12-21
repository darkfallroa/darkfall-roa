// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$HitLocationTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class bwb
extends bwh {
    private fnj njj = null;
    private boolean InfiniteDuration = false;
    private Map njk = null;
    private final Set cnit = new HashSet();
    private int dah = 1;
    private boolean cniu = false;
    private double cniv = 0.0;
    private int cniw = 0;
    private static final double cnix = 1.0;
    private boolean cniy = false;
    private boolean cniz = false;
    private double cnja = 0.0;
    private SFGUID cnjb = null;
    private int cnjc = -1;
    private static final double cnjd = 0.25;
    private static final float cnje = 1.0f;
    private double cnjf = -1.0;
    private SFVector3 cnjg = null;
    private static SFListItemTree caw = SFGamelogicInfo.sbv();

    public bwb() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.AREA_DURATION_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        if (foo2.kor() != 9224) {
            nhv.aav(5, "SFAreaDurationEffectFO", "doFunction() FunctionMessage is not a SFFunctionAreaEffectMessage.");
            nhv.aav(5, "SFAreaDurationEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.icy = this.MessageDelegator.fcs().TotalTime;
        this.njj = (fnj)foo2;
        this.setRadius(this.njj.Radius);
        rkj.aaa(this.njj.SourceObjectGUID, this.njj.Radius, this.njj.Position, this.njj.hjm);
        this.adc(this.njj.Position);
        this.apw(this.njj.nkl);
        this.aax(this.njj.nkm);
        this.ajq(this.njj.nkn);
        if (this.njj.Duration == -2.0) {
            this.InfiniteDuration = true;
            this.ads(this.njj.Duration);
        } else {
            if (this.njj.Duration <= 0.0) {
                nhv.aav(5, "SFAreaDurationEffectFO", "doFunction() Duration is invalid.");
                this.fdb();
                return;
            }
            this.ads(this.icy + this.njj.Duration);
            this.njk = ner.rzk();
        }
        if (!this.InfiniteDuration && SFSkillConstants.copy > 0 && this.njj.hjm == SFSkillConstants.copy) {
            this.cniu = true;
            this.cniv = this.icy;
            this.cniy = true;
            this.wvc();
        }
        if (bsb.clww > 0 && this.njj.EffectType == bsb.clww) {
            this.wir();
        }
        this.bwl(true);
        this.cnja = this.icy;
        this.fdi();
    }

    private void wir() {
        if (this.njj.SourceObjectGUID == null || this.MessageDelegator == null || this.MessageDelegator.kbw() == null) {
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.njj.SourceObjectGUID);
        if (sFObject instanceof cux && ((cux)sFObject).bes() != null && ((cux)sFObject).bes().vin() != null) {
            ((cux)sFObject).bes().vin().aac(this.GUID, this.njj.Position, true);
            this.cniz = true;
            return;
        }
        bsc bsc2 = new bsc();
        bsc2.Type = 19;
        bsc2.mrz = this.MessageDelegator.fcs().TotalTime;
        bsc2.hjk = this.njj.SourceObjectGUID;
        bsc2.TargetObjectGUID = this.GUID;
        fme fme2 = (fme)this.MessageDelegator.aap(12548, this.GUID, this.njj.SourceObjectGUID);
        fme2.ahsd = bsc2;
        fme2.Position = this.njj.Position != null ? this.njj.Position : new SFVector3();
        this.MessageDelegator.abd(fme2);
    }

    @Override
    public final void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if ((this.cniy || this.cniz) && this.icy - this.cnja > 1.0) {
            this.wvd();
        }
        if (this.cniu) {
            this.wvc();
        }
        if (this.njk == null || this.njk.isEmpty()) {
            return;
        }
        assert (!this.InfiniteDuration);
        Iterator iterator = this.njk.values().iterator();
        while (iterator.hasNext()) {
            bwc bwc2 = (bwc)iterator.next();
            if (!(bwc2.njm < this.icy)) continue;
            bwt bwt2 = this.apx(bwc2.dho);
            if (bwt2 == null) {
                iterator.remove();
                continue;
            }
            if (this.njo) {
                this.aal(bwt2.nhn, bwc2.dho);
                if (this.cniu) {
                    this.aaa(bwc2, bwc2.cnjh + 1);
                    continue;
                }
                bwc2.njm = this.icy + this.njj.EffectDuration;
                continue;
            }
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void aaa(fnl fnl2) {
        if (fnl2.hig <= 0) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() FunctionType is invalid.");
            return;
        }
        if (fnl2.TargetObjectGUID == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() TargetObjectGUID is null.");
            return;
        }
        if (!fnl2.ahuc) {
            bwt bwt2 = this.ays(fnl2.nhn);
            if (bwt2 == null) {
                nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionCompletionResultMessage() No sensoredobjectinfo is mapped to messagetag " + fnl2.nhn);
                return;
            } else {
                this.apy(bwt2.dho);
            }
            return;
        }
        if (this.InfiniteDuration) {
            assert (this.njk == null);
            bwt bwt3 = this.ays(fnl2.nhn);
            if (bwt3 == null) return;
        }
        if (!this.njk.containsKey(fnl2.TargetObjectGUID)) return;
        this.njk.remove(fnl2.TargetObjectGUID);
    }

    @Override
    protected void aaa(foa foa2) {
        if (foa2.ahvq == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetPhysicalObjectGUID is null.");
            return;
        }
        if (foa2.njt == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() TargetMeshObjectGUID is null.");
            return;
        }
        if (foa2.nlw == null || foa2.nlw.length == 0) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() ModifierGUIDs array is null or empty.");
            return;
        }
        bwt bwt2 = this.ays(foa2.nhn);
        if (bwt2 == null) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleFunctionObjectDataMessage() No sensoredobjectinfo mapped to messagetag " + foa2.nhn);
            return;
        }
        assert (bwt2.nlz);
        assert (bwt2.nla == null);
        bwt2.nlz = false;
        bwt2.nla = foa2.ahvq;
        bwt2.nlw = foa2.nlw;
        if (!bwt2.nkz) {
            this.aaa(bwt2.nla, bwt2.nlw);
            this.apy(bwt2.dho);
        }
    }

    @Override
    protected final void fda() {
        if (!this.InfiniteDuration) {
            this.njo = false;
            this.wvg();
            if (this.dhk != null) {
                this.fdk();
                this.dhk = null;
            }
            this.fdb();
            return;
        }
        assert (this.InfiniteDuration);
        assert (this.fdh() == -2.0);
        this.njo = false;
        this.wvg();
        if (this.dhk == null) {
            return;
        }
        this.fdk();
        this.dhk = null;
        if (this.fdj().isEmpty()) {
            return;
        }
        Iterator iterator = this.fdj().values().iterator();
        while (iterator.hasNext()) {
            bwt bwt2 = (bwt)iterator.next();
            bwt2.nkz = false;
            if (bwt2.nlz) continue;
            assert (bwt2.nla != null);
            assert (bwt2.nlw != null);
            this.aaa(bwt2.nla, bwt2.nlw);
            iterator.remove();
        }
    }

    @Override
    protected void aac(int n, int n2, SFGUID sFGUID, SFGUID sFGUID2) {
        super.aac(n, n2, sFGUID, sFGUID2);
        if (n2 != 9227) {
            nhv.aav(5, "SFAreaDurationEffectFO", "handleSendingErrorMessage() Invalid failedmessagetype provided: " + n2);
            return;
        }
        assert (sFGUID.equals(this.GUID));
        bwt bwt2 = this.apx(sFGUID2);
        if (bwt2 != null) {
            this.apy(sFGUID2);
        }
        if (!this.InfiniteDuration && this.njk.containsKey(sFGUID2)) {
            this.njk.remove(sFGUID2);
        }
    }

    @Override
    protected void aaa(bwt bwt2) {
        assert (bwt2 != null);
        if (this.InfiniteDuration) {
            bwt2.nlz = true;
            bwt2.nhn = this.dah++;
        } else {
            bwc bwc2 = (bwc)this.njk.get(bwt2.dho);
            if (bwc2 != null) {
                return;
            }
            bwc2 = new bwc(this);
            bwc2.dho = bwt2.dho;
            bwc2.njm = this.icy + this.njj.EffectDuration;
            boolean bl = false;
            if (this.cniu) {
                double d = 2.0;
                int n = Math.max(0, (int)Math.floor((this.icy - this.cniv) / d));
                bl = n >= 5 || this.icy - (this.cniv + (double)n * d) > 0.5;
                this.aaa(bwc2, n + 1);
            }
            this.njk.put(bwc2.dho, bwc2);
            if (bl) {
                return;
            }
        }
        this.aal(bwt2.nhn, bwt2.dho);
    }

    @Override
    protected void aaa(bwt bwt2, Iterator iterator) {
        assert (bwt2 != null);
        if (bwt2.nlz) {
            assert (bwt2.nla == null);
            assert (bwt2.nlw == null);
        } else {
            if (this.InfiniteDuration) {
                this.aaa(bwt2.nla, bwt2.nlw);
            }
            if (iterator != null) {
                iterator.remove();
            }
        }
    }

    @Override
    protected final void fdc() {
        if (this.njj.lbw()) {
            this.aaa(this.njj, false);
        }
        this.njo = false;
    }

    private void aal(int n, SFGUID sFGUID) {
        bwt bwt2;
        Object object;
        assert (sFGUID != null);
        if (this.njj.cmae > 0.0f && (object = this.apx(sFGUID)) != null && !SFResourceConstants.buq(((bwt)object).ResourceType) && !qsz.etr(((bwt)object).ResourceType)) {
            return;
        }
        object = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.InfiniteDuration) {
            ((fnp)object).ahvp |= 2;
            ((fnp)object).ahvp |= 8;
            ((fnp)object).nhn = n;
        }
        SFSkillConstants$HitLocationTypes sFSkillConstants$HitLocationTypes = SFSkillConstants$HitLocationTypes.NO_HIT;
        ((fnp)object).hig = this.njj.xki;
        ((fnp)object).SourceObjectGUID = this.njj.SourceObjectGUID;
        ((fnp)object).TargetObjectGUID = sFGUID;
        ((fnp)object).hjk = this.njj.hjk;
        ((fnp)object).drr = this.njj.drr;
        ((fnp)object).hjl = this.njj.hjl;
        ((fnp)object).hjm = this.njj.hjm;
        ((fnp)object).xsw = this.njj.xsw;
        ((fnp)object).Magnitude = this.njj.Magnitude;
        if (this.njj.cqua > 0.0f && (bwt2 = this.apx(sFGUID)) != null && SFResourceConstants.emt(bwt2.ResourceType) && this.cnit.add(sFGUID)) {
            ((fnp)object).Magnitude += this.njj.cqua;
        }
        ((fnp)object).Duration = this.njj.Duration;
        ((fnp)object).ahui = this.njj.ahui;
        ((fnp)object).aaa(sFSkillConstants$HitLocationTypes);
        ((fnp)object).hjo = this.njj.hjo;
        ((fnp)object).EffectType = this.njj.EffectType;
        ((fnp)object).cmae = this.njj.cmae;
        ((fnp)object).hji = this.njj.hji;
        ((fnp)object).xku = this.njj.xku;
        ((fnp)object).EffectDuration = this.njj.EffectDuration;
        ((fnp)object).ahul = this.njj.ahul;
        ((fnp)object).ahum = this.njj.ahum;
        ((fnp)object).ahun = this.njj.ahun;
        ((fnp)object).xsx = this.njj.xsx;
        ((fnp)object).xsy = this.njj.xsy;
        ((fnp)object).lgd = this.njj.lgd;
        ((fnp)object).CauseObjectAlignmentSuspicious = this.njj.CauseObjectAlignmentSuspicious;
        ((fnp)object).CauseObjectRaceAlliance = this.njj.CauseObjectRaceAlliance;
        ((fnp)object).xsz = this.njj.xsz;
        ((fnp)object).CauseObjectLawful = this.njj.CauseObjectLawful;
        ((fnp)object).CauseObjectDuelData = this.njj.CauseObjectDuelData;
        ((fnp)object).egp = this.njj.egp;
        ((fnp)object).SourcePosition = null;
        if (bsb.clww > 0 && this.njj.EffectType == bsb.clww) {
            ((fnp)object).SourcePosition = this.wve();
            ((fnp)object).EffectDuration = -3.0;
        }
        if (this.cniu) {
            ((fnp)object).EffectDuration = -3.0;
        }
        this.MessageDelegator.abd((SFMessageBase)object);
        if (this.njj.ahuk <= 0) {
            return;
        }
        object = (fnp)this.MessageDelegator.aap(9227, this.GUID, this.MessageDelegator.getGUID());
        if (this.InfiniteDuration) {
            ((fnp)object).ahvp |= 2;
            ((fnp)object).ahvp |= 8;
            ((fnp)object).nhn = n;
        }
        ((fnp)object).hig = this.njj.xki;
        ((fnp)object).SourceObjectGUID = this.njj.SourceObjectGUID;
        ((fnp)object).TargetObjectGUID = sFGUID;
        ((fnp)object).hjk = this.njj.hjk;
        ((fnp)object).drr = this.njj.drr;
        ((fnp)object).hjl = this.njj.hjl;
        ((fnp)object).hjm = this.njj.hjm;
        ((fnp)object).xsw = this.njj.xsw;
        ((fnp)object).Magnitude = this.njj.Magnitude;
        ((fnp)object).Duration = this.njj.Duration;
        ((fnp)object).ahui = this.njj.ahui;
        ((fnp)object).aaa(sFSkillConstants$HitLocationTypes);
        ((fnp)object).hjo = this.njj.hjo;
        ((fnp)object).EffectType = this.njj.ahuk;
        ((fnp)object).cmae = this.njj.cmae;
        ((fnp)object).hji = this.njj.hji;
        ((fnp)object).xku = this.njj.xku;
        ((fnp)object).EffectDuration = this.njj.EffectDuration;
        ((fnp)object).ahul = this.njj.ahul;
        ((fnp)object).ahum = this.njj.ahum;
        ((fnp)object).ahun = this.njj.ahun;
        ((fnp)object).xsx = this.njj.xsx;
        ((fnp)object).xsy = this.njj.xsy;
        ((fnp)object).lgd = this.njj.lgd;
        ((fnp)object).CauseObjectAlignmentSuspicious = this.njj.CauseObjectAlignmentSuspicious;
        ((fnp)object).CauseObjectRaceAlliance = this.njj.CauseObjectRaceAlliance;
        ((fnp)object).xsz = this.njj.xsz;
        ((fnp)object).CauseObjectLawful = this.njj.CauseObjectLawful;
        ((fnp)object).CauseObjectDuelData = this.njj.CauseObjectDuelData;
        ((fnp)object).egp = this.njj.egp;
        ((fnp)object).SourcePosition = null;
        if (bsb.clww > 0 && this.njj.EffectType == bsb.clww) {
            ((fnp)object).SourcePosition = this.wve();
            ((fnp)object).EffectDuration = -3.0;
        }
        if (this.cniu) {
            ((fnp)object).EffectDuration = -3.0;
        }
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.airo = true;
        gbh2.nlw = sFGUIDArray;
        this.MessageDelegator.abd(gbh2);
    }

    private void wvc() {
        if (!this.njo && this.cniw > 0) {
            return;
        }
        double d = 2.0;
        int n = (int)Math.floor((this.icy - this.cniv) / d) + 1;
        if (this.cniw >= (n = Math.min(n, 5))) {
            return;
        }
        this.cniw = n;
        rki.aaa(this.MessageDelegator, this.GUID, this.wve(), this.cnjb, this.cnjc);
    }

    @Override
    protected void adm(SFGUID sFGUID, int n) {
        this.cnjb = sFGUID;
        this.cnjc = n;
        this.wvd();
    }

    @Override
    protected void amt(SFVector3 sFVector3) {
        SFObject sFObject;
        SFVector3 sFVector32;
        if (this.njj == null || sFVector3 == null || bsb.clww <= 0 || this.njj.EffectType != bsb.clww) {
            return;
        }
        if (this.cnjf >= 0.0 && this.icy - this.cnjf < 0.25) {
            return;
        }
        SFVector3 sFVector33 = sFVector32 = this.cnjg != null ? this.cnjg : this.njj.Position;
        if (sFVector32 != null && SFVector3.distance(sFVector32, sFVector3) < 1.0f) {
            return;
        }
        SFObject sFObject2 = sFObject = this.njj.SourceObjectGUID == null || this.MessageDelegator == null || this.MessageDelegator.kbw() == null ? null : this.MessageDelegator.kbw().kbs().aad(this.njj.SourceObjectGUID);
        if (sFObject instanceof cux && ((cux)sFObject).bes() != null && ((cux)sFObject).bes().vin() != null) {
            ((cux)sFObject).bes().vin().aar(this.GUID, sFVector3);
            this.cnjf = this.icy;
            this.cnjg = new SFVector3(sFVector3);
        }
    }

    private void wvd() {
        if (this.cniy) {
            this.cniy = false;
            float f = (float)(this.fdh() - this.icy);
            if (f > 0.0f && this.njo) {
                rki.aaa(this.MessageDelegator, this.GUID, this.wve(), f, this.cnjb, this.cnjc);
                rki.aab(this.MessageDelegator, this.GUID, this.wve(), f, this.cnjb, this.cnjc);
            }
        }
        if (this.cniz) {
            SFObject sFObject;
            this.cniz = false;
            SFObject sFObject2 = sFObject = this.njj == null || this.njj.SourceObjectGUID == null || this.MessageDelegator == null || this.MessageDelegator.kbw() == null ? null : this.MessageDelegator.kbw().kbs().aad(this.njj.SourceObjectGUID);
            if (this.njo && sFObject instanceof cux && ((cux)sFObject).bes() != null && ((cux)sFObject).bes().vin() != null) {
                ((cux)sFObject).bes().vin().aaa(this.GUID, this.wve(), this.cnjb, this.cnjc);
            }
        }
    }

    private void aaa(bwc bwc2, int n) {
        bwc2.cnjh = n;
        bwc2.njm = n < 5 ? this.cniv + (double)n * 2.0 : Double.MAX_VALUE;
    }
}

