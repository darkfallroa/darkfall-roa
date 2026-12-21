// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Method;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class hcr
extends iwn {
    private int EffectClassType = 0;
    private bqk hTF = null;

    public hcr(String string, int n2, bqk bqk2) {
        super(string);
        this.EffectClassType = n2;
        this.hTF = bqk2;
        this.bom();
        this.bKS();
    }

    public void a(SFSpecialEffect sFSpecialEffect) {
        assert (this.EffectClassType > 0);
        assert (this.hTF != null);
        assert (sFSpecialEffect != null);
        if (!this.hTF.Vg().equals(sFSpecialEffect.getEffectClassName())) {
            dkh.c(5, "SFXMLEffectPropertyPane", "setEffect() ConstantName='" + this.hTF.Vg() + "' EffectClassName='" + sFSpecialEffect.getEffectClassName() + "'");
            return;
        }
        gor[] gorArray = this.hTF.Vh();
        Object object = null;
        bed bed2 = null;
        for (int i2 = 0; i2 < gorArray.length; ++i2) {
            object = hcr.a(gorArray[i2], sFSpecialEffect);
            if (object == null && gorArray[i2].JV() != 1) {
                dkh.c(5, "SFXMLEffectPropertyPane", "setEffect() FieldValue is null.");
                return;
            }
            bed2 = this.oC(gorArray[i2].getName());
            if (bed2 == null) {
                dkh.c(5, "SFXMLEffectPropertyPane", "setEffect() Property for field '" + gorArray[i2].getName() + "' was not found.");
                return;
            }
            bed2.setValue(object);
        }
    }

    public void b(SFSpecialEffect sFSpecialEffect) {
        assert (this.EffectClassType > 0);
        assert (this.hTF != null);
        assert (sFSpecialEffect != null);
        if (!this.hTF.Vg().equals(sFSpecialEffect.getEffectClassName())) {
            dkh.c(5, "SFXMLEffectPropertyPane", "updateEffect() ConstantName='" + this.hTF.Vg() + "' EffectClassName='" + sFSpecialEffect.getEffectClassName() + "'");
            return;
        }
        gor[] gorArray = this.hTF.Vh();
        Object object = null;
        bed bed2 = null;
        for (int i2 = 0; i2 < gorArray.length; ++i2) {
            bed2 = this.oC(gorArray[i2].getName());
            if (bed2 == null) {
                dkh.c(5, "SFXMLEffectPropertyPane", "updateEffect() Property for field '" + gorArray[i2].getName() + "' was not found.");
                return;
            }
            object = bed2.getValue();
            if (object == null && gorArray[i2].JV() != 1) {
                dkh.c(5, "SFXMLEffectPropertyPane", "updateEffect() FieldValue is null.");
                return;
            }
            hcr.a(gorArray[i2], sFSpecialEffect, object);
        }
    }

    public final void a(bqk bqk2) {
        if (!this.hTF.getName().equals(bqk2.getName())) {
            dkh.c(5, "SFXMLEffectPropertyPane", "updateProperties() Name='" + this.hTF.getName() + "' Class.Name='" + bqk2.getName() + "'");
            return;
        }
        if (!this.hTF.Vg().equals(bqk2.Vg())) {
            dkh.c(5, "SFXMLEffectPropertyPane", "updateProperties() ConstantName='" + this.hTF.Vg() + "' Class.ConstantName='" + bqk2.Vg() + "'");
        }
        this.hTF = bqk2;
        dkh.c(0, "SFXMLEffectPropertyPane", "updateProperties() Updated propertypane for class '" + this.hTF.getName() + "'");
        this.removeAll();
        this.jkt.clear();
        this.bom();
        this.bKS();
        this.validate();
    }

    private Object yL(int n2) {
        switch (n2) {
            case 1: 
            case 4: {
                return new Integer(0);
            }
            case 2: {
                return false;
            }
            case 3: {
                return new Double(0.0);
            }
            case 5: {
                return new Float(0.0f);
            }
            case 6: {
                return new Integer(0);
            }
            case 7: {
                return new Long(0L);
            }
            case 8: {
                return SFColorRGBA.BRIGHT_WHITE;
            }
            case 9: {
                return new SFVector3();
            }
            case 11: {
                return new SFVector2();
            }
            case 10: {
                return "";
            }
        }
        dkh.c(5, "SFXMLEffectPropertyPane", "createInitialFieldValue() Invalid ValueType provided: " + n2);
        assert (false);
        return null;
    }

    private static Class yM(int n2) {
        switch (n2) {
            case 1: 
            case 4: {
                return Integer.TYPE;
            }
            case 2: {
                return Boolean.TYPE;
            }
            case 3: {
                return Double.TYPE;
            }
            case 5: {
                return Float.TYPE;
            }
            case 6: {
                return Integer.TYPE;
            }
            case 7: {
                return Long.TYPE;
            }
            case 8: {
                return SFColorRGBA.class;
            }
            case 9: {
                return SFVector3.class;
            }
            case 11: {
                return SFVector2.class;
            }
            case 10: {
                return String.class;
            }
        }
        dkh.c(5, "SFXMLEffectPropertyPane", "getClassForValueType() Invalid ValueType provided: " + n2);
        assert (false);
        return null;
    }

    private void bom() {
        assert (this.jkt != null);
        assert (this.jkt.isEmpty());
        assert (this.hTF != null);
        gor[] gorArray = this.hTF.Vh();
        Object object = null;
        bed bed2 = null;
        for (int i2 = 0; i2 < gorArray.length; ++i2) {
            object = this.yL(gorArray[i2].vp());
            if (object == null) {
                dkh.c(5, "SFXMLEffectPropertyPane", "createPropertyComponents() InitialFieldValue is null.");
                return;
            }
            bed2 = new bed(gorArray[i2], object);
            this.a(bed2);
        }
    }

    public static Object a(gor gor2, Object object) {
        String string = "get" + gor2.getName();
        if (gor2.vp() == 2) {
            string = "is" + gor2.getName();
        }
        try {
            Class<?> clazz = object.getClass();
            Method method = clazz.getMethod(string, new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            return object2;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            dkh.c(5, "SFXMLEffectPropertyPane", "getFieldValue() Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            dkh.c(5, "SFXMLEffectPropertyPane", "getFieldValue() Invocation of method '" + string + "' failed.");
            dkh.log("SFXMLEffectPropertyPane", exception);
        }
        return null;
    }

    public static void a(gor gor2, Object object, Object object2) {
        String string = "set" + gor2.getName();
        try {
            Class<?> clazz = object.getClass();
            Method method = clazz.getMethod(string, hcr.yM(gor2.vp()));
            method.invoke(object, object2);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            dkh.c(5, "SFXMLEffectPropertyPane", "setFieldValue() Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            dkh.c(5, "SFXMLEffectPropertyPane", "setFieldValue() Invocation of method '" + string + "' failed.");
            dkh.log("SFXMLEffectPropertyPane", exception);
        }
    }
}

