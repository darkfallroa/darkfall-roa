// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;

public class bxi
extends bvy {
    private final int[] nok = new int[]{416, 448, 464};
    private static final float nol = 2.0f;
    private foo nll = null;
    private SFGUID[] nlw = null;

    public bxi() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.PERFORM_RESTING_EFFECT;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        assert (foo2.lbv());
        this.nll = foo2;
        this.nlw = new SFGUID[this.nok.length];
        css css2 = (css)this.apq(foo2.TargetObjectGUID);
        if (css2 == null) {
            nhv.aav(5, "SFPerformRestingEffectFO", "doFunction() TargetObject " + String.valueOf(foo2.TargetObjectGUID) + " was not found.");
            this.fdb();
            return;
        }
        SFActiveSkill sFActiveSkill = css2.had().bzi(SFSkillConstants.vyp);
        if (sFActiveSkill == null) {
            this.fdb();
            return;
        }
        int n2 = sFActiveSkill.ciu();
        int n3 = this.nok.length;
        for (int i = 0; i < n3; ++i) {
            this.aaa((SFPhysicalObject)css2, i, n2);
        }
        if (foo2.lbw()) {
            this.aaa(foo2, true, css2.getGUID());
        }
    }

    @Override
    protected void fda() {
        assert (this.nlw != null);
        this.aqc(this.nll.TargetObjectGUID);
        this.fdb();
        css css2 = (css)this.apq(this.nll.TargetObjectGUID);
        if (css2 != null) {
            css2.bes().add(false);
        }
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, int n, int n2) {
        assert (sFPhysicalObject != null);
        assert (n >= 0);
        assert (n2 > 0);
        if (sFPhysicalObject instanceof cux) {
            ((cux)sFPhysicalObject).bes().add(true);
        }
        afu afu2 = sFPhysicalObject.gvx().adb(this.nok[n]);
        float f = afu2.aom() * 2.0f;
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(-2.0);
        azz2.aou(4);
        azz2.aov(0);
        azz2.aot(afu2.getType());
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aiv(this.nll.hjk);
        azz2.aox(this.nll.hjl);
        azz2.aoy(this.nll.hjm);
        azz2.aoz(bsb.mqm);
        azz2.apa(n2);
        azz2.aiw(this.GUID);
        this.nlw[n] = azz2.cik();
        sFPhysicalObject.aaa(azz2, sFPhysicalObject.gdz().gav());
    }

    private void aqc(SFGUID sFGUID) {
        assert (sFGUID != null);
        assert (this.nlw != null);
        assert (this.nlw.length > 0);
        gbh gbh2 = (gbh)this.MessageDelegator.aap(5379, this.GUID, sFGUID);
        gbh2.acom = false;
        gbh2.airo = true;
        gbh2.nlw = this.nlw;
        this.MessageDelegator.abd(gbh2);
    }
}

