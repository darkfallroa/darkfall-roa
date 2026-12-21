// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class bxo
extends bvy {
    private static final float nov = 1.0f;
    private static final float now = 30.0f;
    private static final float nox = 30.0f;
    private static final float noy = 200.0f;
    private static final float noz = 0.5f;

    public bxo() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.CONSUME_FOOD;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        Object object;
        if (foo2 == null) {
            this.fdb();
            return;
        }
        fnm fnm2 = (fnm)foo2;
        boolean bl = true;
        if (fnm2.hjo <= 0) {
            bl = false;
        } else if (fnm2.ahud <= 0.0f) {
            bl = false;
        }
        if (!bl) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        SFPhysicalObject sFPhysicalObject = (SFPhysicalObject)this.MessageDelegator.aad(foo2.TargetObjectGUID);
        if (sFPhysicalObject == null) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(bsb.mqj);
        if (nfl2 == null) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        css css2 = (css)this.MessageDelegator.aad(foo2.SourceObjectGUID);
        if (css2 != null && foo2.lbw() && (object = css2.had().bzi(foo2.hjm)) != null) {
            ((SFActiveSkill)object).akq(fnm2.ahud * 0.5f);
        }
        this.abg(fnm2.SourceObjectGUID, bsb.mqj);
        object = sFPhysicalObject.gvz().anq();
        for (afm afm2 : object.values()) {
            if (afm2.ane() != 2 || !SFAttributeTypes.adq(afm2.getType()) || afm2.getType() == 1104 || afm2.getType() == 9856) continue;
            switch (afm2.getType()) {
                case 354: 
                case 386: 
                case 402: 
                case 416: 
                case 448: 
                case 464: 
                case 480: 
                case 496: 
                case 512: {
                    azz azz2 = this.aad((afu)afm2, fnm2);
                    this.aaa(fnm2.SourceObjectGUID, azz2, null);
                    break;
                }
                case 160: 
                case 176: 
                case 192: 
                case 208: 
                case 224: 
                case 240: 
                case 1680: 
                case 1744: 
                case 1936: 
                case 2096: 
                case 2704: 
                case 3248: 
                case 3280: 
                case 3536: 
                case 4464: 
                case 4496: 
                case 4912: 
                case 5536: 
                case 6416: {
                    azz azz3 = this.aae((afu)afm2, fnm2);
                    this.aaa(foo2.SourceObjectGUID, azz3);
                    break;
                }
            }
        }
        if (foo2.lbw()) {
            this.aaa(foo2, true);
        }
        this.fdb();
    }

    private azz aad(afu afu2, fnm fnm2) {
        assert (afu2.getType() > 0);
        assert (fnm2 != null);
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(fnm2.ahud);
        azz2.aou(4);
        azz2.aov(0);
        azz2.aiv(fnm2.hjk);
        azz2.aox(fnm2.hjl);
        azz2.aoy(fnm2.hjm);
        azz2.aoz(bsb.mqj);
        azz2.apa(fnm2.hjo);
        azz2.aiw(this.GUID);
        azz2.aot(afu2.getType());
        azz2.aow(0);
        azz2.acl(0.0f);
        if (afu2.getType() == 464) {
            azz2.ack(afu2.aom() / 30.0f * 1.0f);
            azz2.acm(afu2.aom() / 30.0f * 1.0f);
        }
        if (afu2.getType() == 416) {
            azz2.ack(afu2.aom() / 30.0f * 1.0f);
            azz2.acm(afu2.aom() / 30.0f * 1.0f);
        }
        if (afu2.getType() == 448) {
            azz2.ack(afu2.aom() / 200.0f * 1.0f);
            azz2.acm(afu2.aom() / 200.0f * 1.0f);
        }
        return azz2;
    }

    private azz aae(afu afu2, fnm fnm2) {
        assert (afu2 != null);
        assert (fnm2 != null);
        int n = this.aad(afu2);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeFoodFO", "createTimedModifier() EffectType is invalid for attribute '" + afu2.anh() + "'");
            return null;
        }
        azz azz2 = new azz();
        azz2.aiu(this.MessageDelegator.kbu());
        azz2.abc(fnm2.ahud);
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
        azz2.ack(afu2.aom() * 1.0f);
        azz2.acm(afu2.aom() * 1.0f);
        return azz2;
    }

    private int aad(afu afu2) {
        String string = afu2.anh() + " Bonus";
        int n = SFGamelogicInfo.sbv().arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFConsumeFoodFO", "getEffectType() Could not find effect '" + string + "'");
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

