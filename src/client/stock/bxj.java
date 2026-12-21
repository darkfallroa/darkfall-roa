// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bxj
extends bvy {
    private fnp nnk = null;
    private SFGUID[] nlw = null;

    public bxj() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_SIMPLE_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        cux cux2;
        aiq aiq2;
        assert (foo2 != null);
        if (foo2.kor() != 9227) {
            nhv.aav(5, "SFPerformSimpleEffectFO", "doFunction() FunctionMessage is not SFFunctionEffectMessage.");
            nhv.aav(5, "SFPerformSimpleEffectFO", "doFunction() FromGUID=" + String.valueOf(foo2.aej()) + " Message is: " + foo2.getClass().getName());
            this.fdb();
            return;
        }
        this.nnk = (fnp)foo2;
        if (this.nnk.Magnitude == 0.0f) {
            nhv.aav(5, "SFPerformSimpleEffectFO", "doFunction() Magnitude is 0.");
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.apq(foo2.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFPerformSimpleEffectFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            return;
        }
        if (bsb.clww > 0 && this.nnk.EffectType == bsb.clww && sFPhysicalObject instanceof cux && (aiq2 = (cux2 = (cux)sFPhysicalObject).bes()) != null && aiq2.vin() != null) {
            if (!this.aaa(sFPhysicalObject, this.nnk, false)) {
                this.fdb();
                return;
            }
            if (aiq2.vin().wiz()) {
                if (cux2.gwl() instanceof bsk) {
                    ((bsk)cux2.gwl()).aao(this.nnk.hjk, this.nnk.hjm, this.nnk.hjo);
                }
                this.fdb();
                return;
            }
            aiq2.vin().amn(this.nnk.SourcePosition);
        }
        if (this.nnk.cmae > 0.0f && this.aab(sFPhysicalObject, this.nnk)) {
            this.nnk.Magnitude *= 1.0f + this.nnk.cmae;
        }
        this.aaa(this.nnk, sFPhysicalObject);
        if (this.nnk.lbv()) {
            return;
        }
        this.fdb();
    }

    @Override
    protected void fda() {
        assert (this.nlw != null);
        this.aaa(this.nnk.TargetObjectGUID, this.nlw);
        this.fdb();
    }

    private void aaa(fnp fnp2, SFPhysicalObject sFPhysicalObject) {
        assert (fnp2 != null);
        assert (sFPhysicalObject != null);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(fnp2.EffectType);
        if (nfl2 == null) {
            nhv.aav(5, "SFPerformSimpleEffectFO", "performEffect() ListItem is null for effecttype=" + fnp2.EffectType);
            return;
        }
        if (!nfl2.saw()) {
            nhv.aav(5, "SFPerformSimpleEffectFO", "performEffect() Effect '" + nfl2.getName() + "' contains no AttributeAlterations.");
            return;
        }
        if (kps.adz(fnp2.hjm, SFSkillConstants.wdl)) {
            if (fnp2.Magnitude > 65.0f) {
                fnp2.Magnitude = 65.0f;
            }
        } else if (fnp2.Magnitude > 55.0f) {
            fnp2.Magnitude = 55.0f;
        }
        boolean bl = false;
        neh[] nehArray = nfl2.sau();
        this.nlw = new SFGUID[nehArray.length];
        int n = nehArray.length;
        for (int i = 0; i < n; ++i) {
            float f = fnp2.Magnitude;
            if (nehArray[i].bopc < 0.0f) {
                f *= -1.0f;
            }
            azz azz2 = new azz();
            azz2.aiu(this.MessageDelegator.kbu());
            azz2.abc(fnp2.EffectDuration);
            azz2.aou(fnp2.xku);
            azz2.aov(fnp2.hji);
            azz2.aot(nehArray[i].AttributeType);
            if (azz2.cil() > 0.0 && azz2.cjf()) {
                int n2 = (int)azz2.cil() * 1;
                float f2 = f / (float)n2;
                azz2.aow(n2);
                azz2.acl(f2);
                azz2.ack(0.0f);
                azz2.acm(f);
            } else if (azz2.cjg() && azz2.cjf()) {
                azz2.aow(1);
                azz2.acl(f);
                azz2.ack(0.0f);
                azz2.acm(0.0f);
            } else {
                azz2.aow(0);
                azz2.acl(0.0f);
                azz2.ack(f);
                azz2.acm(f);
            }
            azz2.aiv(fnp2.hjk);
            azz2.aox(fnp2.hjl);
            azz2.aoy(fnp2.hjm);
            azz2.adc(fnp2.drr);
            azz2.aoz(fnp2.EffectType);
            azz2.apa(fnp2.hjo);
            azz2.aiw(this.GUID);
            this.nlw[i] = azz2.cik();
            if (!sFPhysicalObject.aaa(azz2, fnp2.SourcePosition)) continue;
            bl = true;
        }
        if (bl && fnp2.lbu()) {
            assert (sFPhysicalObject.gdz() != null);
            foa foa2 = (foa)this.MessageDelegator.aap(9220, this.GUID, fnp2.aej());
            foa2.nhn = fnp2.nhn;
            foa2.ahvq = sFPhysicalObject.getGUID();
            foa2.njt = sFPhysicalObject.gdz().getGUID();
            foa2.nlw = this.nlw;
            foa2.ahvr = fnp2.Magnitude;
            this.MessageDelegator.abd(foa2);
        }
        if (fnp2.lbw()) {
            this.aaa(fnp2, bl, fnp2.TargetObjectGUID);
        }
    }

    private void aaa(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        assert (sFGUID != null);
        assert (sFGUIDArray != null);
        assert (sFGUIDArray.length > 0);
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.avf(false);
        gbh2.airo = true;
        gbh2.nlw = sFGUIDArray;
        this.MessageDelegator.abd(gbh2);
    }
}

