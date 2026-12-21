// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bxn
extends bvy {
    public static final float noq = 10.0f;
    private static final float nor = 25.0f;
    private static final float nos = 100.0f;
    private static final float not = 75.0f;

    public bxn() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CONSUME_DRINK;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        if (foo2 == null) {
            nhv.aav(5, "SFConsumeDrinkFO", "doFunction() FunctionMessage is null.");
            this.fdb();
            return;
        }
        fnm fnm2 = (fnm)foo2;
        if (fnm2.hjo <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "doFunction() SessionID is invalid.");
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.MessageDelegator.aad(foo2.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            nhv.aav(5, "SFConsumeDrinkFO", "doFunction() Could not find targetobject " + String.valueOf(foo2.TargetObjectGUID));
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        if (!SFResourceConstants.buv(sFPhysicalObject.getResourceType())) {
            nhv.aav(5, "SFConsumeDrinkFO", "doFunction() Resource '" + sFPhysicalObject.gwa() + "' is not stackable.");
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        if (ResourceTree.adz(sFPhysicalObject.getResourceType(), SFResourceConstants.ukf)) {
            nhv.aav(5, "SFConsumeDrinkFO", "doFunction() We should not be here for elixirs anymore!!");
            this.aaa(foo2, false);
            return;
        }
        Map map2 = sFPhysicalObject.gvz().anq();
        block3: for (afm afm2 : map2.values()) {
            azz azz2;
            if (afm2.ane() != 2 || !SFAttributeTypes.adq(afm2.getType()) || afm2.getType() == 1104) continue;
            switch (afm2.getType()) {
                case 352: 
                case 384: 
                case 400: {
                    azz2 = this.aac((afu)afm2, fnm2);
                    this.aaa(foo2.SourceObjectGUID, azz2);
                    continue block3;
                }
            }
            if (!SFGamelogicInfo.sbv().dxh(afm2.getType())) {
                nhv.aav(5, "SFConsumeDrinkFO", "doFunction() Attribute '" + afm2.anh() + "' is not an effect.");
                assert (false);
                continue;
            }
            if (bsb.aya(afm2.getType())) {
                this.abg(foo2.SourceObjectGUID, afm2.getType());
                continue;
            }
            azz2 = this.aab((afu)afm2, fnm2);
            this.aaa(foo2.SourceObjectGUID, azz2);
        }
        if (foo2.lbw()) {
            this.aaa(foo2, true);
        }
        this.fdb();
    }

    private azz aaa(afu afu2, fnm fnm2) {
        assert (afu2 != null);
        assert (fnm2 != null);
        int n = this.aad(afu2);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "createImmediateModifier() EffectType is invalid for attribute '" + afu2.anh() + "'");
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(-3.0);
        azz2.aou(2);
        azz2.aov(0);
        azz2.aiv(fnm2.hjk);
        azz2.aox(fnm2.hjl);
        azz2.aoy(fnm2.hjm);
        azz2.aoz(n);
        azz2.apa(fnm2.hjo);
        azz2.aiw(this.GUID);
        azz2.aot(afu2.getType());
        azz2.aow(0);
        azz2.acl(0.0f);
        azz2.ack(afu2.aom());
        azz2.acm(afu2.aom());
        return azz2;
    }

    private azz aab(afu afu2, fnm fnm2) {
        assert (afu2 != null);
        assert (fnm2 != null);
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(afu2.aom());
        azz2.aou(2);
        azz2.aov(5);
        azz2.aiv(fnm2.hjk);
        azz2.aox(fnm2.hjl);
        azz2.aoy(fnm2.hjm);
        azz2.aoz(afu2.getType());
        azz2.apa(fnm2.hjo);
        azz2.aiw(this.GUID);
        azz2.aot(afu2.getType());
        int n = (int)azz2.cil() * 1;
        float f = 25.0f / (float)n;
        azz2.aow(n);
        azz2.acl(f);
        azz2.ack(0.0f);
        azz2.acm(25.0f);
        return azz2;
    }

    private azz aac(afu afu2, fnm fnm2) {
        assert (afu2 != null);
        assert (fnm2 != null);
        int n = this.aad(afu2);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "createTimedModifier() EffectType is invalid for attribute '" + afu2.anh() + "'");
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(10.0);
        azz2.aou(2);
        azz2.aov(5);
        azz2.aiv(fnm2.hjk);
        azz2.aox(fnm2.hjl);
        azz2.aoy(fnm2.hjm);
        azz2.aoz(n);
        azz2.apa(fnm2.hjo);
        azz2.aiw(this.GUID);
        azz2.aot(afu2.getType());
        int n2 = (int)azz2.cil() * 1;
        float f = afu2.aom() / (float)n2;
        azz2.aow(n2);
        azz2.acl(f);
        azz2.ack(0.0f);
        azz2.acm(afu2.aom());
        return azz2;
    }

    private int aad(afu afu2) {
        String string = afu2.anh() + " Bonus";
        int n = SFGamelogicInfo.sbv().arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeDrinkFO", "getEffectType() Could not find effect '" + string + "'");
            assert (false);
        }
        return n;
    }

    private void abg(SFGUID sFGUID, int n) {
        gbg gbg2 = (gbg)this.MessageDelegator.aap(5378, this.GUID, sFGUID);
        gbg2.EffectType = n;
        this.MessageDelegator.abd(gbg2);
    }
}

