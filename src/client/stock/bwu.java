// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

public class bwu {
    public void aaa(cux cux2, SFPhysicalObject sFPhysicalObject, float f, deo deo2) {
        Object object;
        assert (cux2 != null);
        assert (sFPhysicalObject != null);
        assert (f > 0.0f);
        if (deo2.getName() != null && !deo2.getName().equals("") && (object = sFPhysicalObject.gvx().adl(1328)) != null) {
            SFResourceConstants.aaa((agi)object, deo2, sFPhysicalObject.getResourceType());
        }
        object = dhc.vuz;
        afu afu2 = sFPhysicalObject.gvx().adb(((ddj)object).AttributeType);
        if (afu2 != null) {
            afu afu3 = sFPhysicalObject.gvx().adb(1232);
            float f2 = cuq.aaa(sFPhysicalObject.getResourceType(), afu3.aom(), deo2);
            if (f2 > 0.0f) {
                afu2.aaj(f2);
            }
            afu3.aak(afu2.aom());
        }
        object = dhc.vvb;
        afu2 = sFPhysicalObject.gvx().adb(((ddj)object).AttributeType);
        if (afu2 != null) {
            afu2.aak(afu2.aom() * deo2.eyh());
        }
        for (afm afm2 : sFPhysicalObject.gvx().anq().values()) {
            float f3;
            afu afu4;
            if (!SFAttributeTypes.aeh(afm2.getType())) continue;
            if (SFAttributeTypes.aei(afm2.getType())) {
                afu4 = (afu)afm2;
                f3 = afu4.aom() * deo2.ign();
                afu4.aak(f3);
                continue;
            }
            if (!SFAttributeTypes.aej(afm2.getType())) continue;
            afu4 = (afu)afm2;
            f3 = afu4.aom() * deo2.igo();
            afu4.aak(f3);
        }
    }

    public void aaa(SFPhysicalObject sFPhysicalObject, SFPhysicalObject sFPhysicalObject2, float f) {
        afu afu2;
        Object object;
        assert (sFPhysicalObject != null);
        assert (sFPhysicalObject2 != null);
        assert (f >= 0.0f);
        if (sFPhysicalObject.gvx().acw(1232)) {
            object = sFPhysicalObject.gvx().acz(12592);
            if (object != null && ((afs)object).aoa()) {
                afu2 = sFPhysicalObject2.gvx().adb(1234);
                afu afu3 = sFPhysicalObject2.gvx().adb(1232);
                if (afu2 != null && afu3 != null) {
                    deo deo2 = SFResourceConstants.bqm(SFResourceConstants.vir);
                    float f2 = cuq.aaa(sFPhysicalObject2.getResourceType(), afu3.aom(), deo2);
                    if (f2 > 0.0f) {
                        afu2.aaj(f2);
                        afu3.aak(afu2.aom());
                    }
                }
            }
            this.aaa(sFPhysicalObject, sFPhysicalObject2, 1232);
            this.aaa(sFPhysicalObject, sFPhysicalObject2, 1234);
            this.aaa(sFPhysicalObject, sFPhysicalObject2, 1236);
        }
        object = SFEnchantmentConstants.hgo;
        afu2 = sFPhysicalObject2.gvx().adb(((ddj)object).AttributeType);
        if (afu2 != null) {
            this.aaa(afu2, sFPhysicalObject2, (ddj)object, f);
        }
        this.aaa(sFPhysicalObject2, SFEnchantmentConstants.hgn, f);
    }

    private float aaa(float f, float f2, ddj ddj2) {
        float f3 = (ddj2.tvp - ddj2.tvo) * f2 / 100.0f + ddj2.tvo;
        float f4 = (ddj2.tvr - ddj2.tvq) * f2 / 100.0f + ddj2.tvq;
        float f5 = f3 - f4;
        float f6 = ddj2.tvs ? f3 : niu.six().dxw(1) * f5 + f4;
        return f + f6;
    }

    private float aab(float f, float f2, ddj ddj2) {
        float f3 = (ddj2.tvp - ddj2.tvo) * f2 / 100.0f + ddj2.tvo + 1.0f;
        float f4 = (ddj2.tvr - ddj2.tvq) * f2 / 100.0f + ddj2.tvq + 1.0f;
        float f5 = f3 - f4;
        float f6 = ddj2.tvs ? f3 : niu.six().dxw(1) * f5 + f4;
        return f * f6;
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, ddj ddj2, float f) {
        assert (sFPhysicalObject != null);
        assert (ddj2 != null);
        assert (f >= 0.0f);
        for (afm afm2 : sFPhysicalObject.gvx().anq().values()) {
            if (!SFAttributeTypes.aeh(afm2.getType())) continue;
            this.aaa((afu)afm2, sFPhysicalObject, ddj2, f);
        }
    }

    private void aaa(afu afu2, SFPhysicalObject sFPhysicalObject, ddj ddj2, float f) {
        assert (afu2 != null);
        assert (sFPhysicalObject != null);
        assert (ddj2 != null);
        assert (f >= 0.0f);
        float f2 = afu2.aom();
        float f3 = 0.0f;
        f3 = ddj2.tvn ? this.aaa(f2, f, ddj2) : this.aab(f2, f, ddj2);
        if (SFAttributeTypes.aec(afu2.getType())) {
            float f4 = sFPhysicalObject.gvx().adf(SFAttributeTypes.aan(afu2.getType(), 2));
            if (f3 > f4) {
                return;
            }
            float f5 = sFPhysicalObject.gvx().adf(SFAttributeTypes.aan(afu2.getType(), 1));
            if (f3 < f5) {
                return;
            }
        }
        afu2.aak(f3);
    }

    private void aaa(SFPhysicalObject sFPhysicalObject, SFPhysicalObject sFPhysicalObject2, int n) {
        afu afu2 = sFPhysicalObject.gvx().adb(n);
        afu afu3 = sFPhysicalObject2.gvx().adb(n);
        float f = afu2.aom();
        float f2 = afu3.aom();
        float f3 = (f + f2) / 2.0f;
        afu3.aak(f3);
    }
}

