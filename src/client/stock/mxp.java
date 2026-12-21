// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Method;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class mxp
extends mzo {
    private int EffectClassType = 0;
    private dyl boao = null;

    public mxp(String string, int n, dyl dyl2) {
        super(string);
        this.EffectClassType = n;
        this.boao = dyl2;
        this.rvw();
        this.rxg();
    }

    public void aae(SFSpecialEffect sFSpecialEffect) {
        assert (this.EffectClassType > 0);
        assert (this.boao != null);
        assert (sFSpecialEffect != null);
        if (!this.boao.kek().equals(sFSpecialEffect.getEffectClassName())) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "setEffect() ConstantName='" + this.boao.kek() + "' EffectClassName='" + sFSpecialEffect.getEffectClassName() + "'");
            return;
        }
        dyp[] dypArray = this.boao.kel();
        Object object = null;
        mzn mzn2 = null;
        for (int i = 0; i < dypArray.length; ++i) {
            object = mxp.aaa(dypArray[i], sFSpecialEffect);
            if (object == null && dypArray[i].keq() != 1) {
                nhv.aav(5, "SFXMLEffectPropertyPane", "setEffect() FieldValue is null.");
                return;
            }
            mzn2 = this.bpk(dypArray[i].getName());
            if (mzn2 == null) {
                nhv.aav(5, "SFXMLEffectPropertyPane", "setEffect() Property for field '" + dypArray[i].getName() + "' was not found.");
                return;
            }
            mzn2.aae(object);
        }
    }

    public void aaf(SFSpecialEffect sFSpecialEffect) {
        assert (this.EffectClassType > 0);
        assert (this.boao != null);
        assert (sFSpecialEffect != null);
        if (!this.boao.kek().equals(sFSpecialEffect.getEffectClassName())) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "updateEffect() ConstantName='" + this.boao.kek() + "' EffectClassName='" + sFSpecialEffect.getEffectClassName() + "'");
            return;
        }
        dyp[] dypArray = this.boao.kel();
        Object object = null;
        mzn mzn2 = null;
        for (int i = 0; i < dypArray.length; ++i) {
            mzn2 = this.bpk(dypArray[i].getName());
            if (mzn2 == null) {
                nhv.aav(5, "SFXMLEffectPropertyPane", "updateEffect() Property for field '" + dypArray[i].getName() + "' was not found.");
                return;
            }
            object = mzn2.anl();
            if (object == null && dypArray[i].keq() != 1) {
                nhv.aav(5, "SFXMLEffectPropertyPane", "updateEffect() FieldValue is null.");
                return;
            }
            mxp.aaa(dypArray[i], sFSpecialEffect, object);
        }
    }

    public final void aaa(dyl dyl2) {
        if (!this.boao.getName().equals(dyl2.getName())) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "updateProperties() Name='" + this.boao.getName() + "' Class.Name='" + dyl2.getName() + "'");
            return;
        }
        if (!this.boao.kek().equals(dyl2.kek())) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "updateProperties() ConstantName='" + this.boao.kek() + "' Class.ConstantName='" + dyl2.kek() + "'");
        }
        this.boao = dyl2;
        nhv.aav(0, "SFXMLEffectPropertyPane", "updateProperties() Updated propertypane for class '" + this.boao.getName() + "'");
        this.removeAll();
        this.boft.clear();
        this.rvw();
        this.rxg();
        this.validate();
    }

    private Object dvs(int n) {
        switch (n) {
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
        nhv.aav(5, "SFXMLEffectPropertyPane", "createInitialFieldValue() Invalid ValueType provided: " + n);
        assert (false);
        return null;
    }

    private static Class dvt(int n) {
        switch (n) {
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
        nhv.aav(5, "SFXMLEffectPropertyPane", "getClassForValueType() Invalid ValueType provided: " + n);
        assert (false);
        return null;
    }

    private void rvw() {
        assert (this.boft != null);
        assert (this.boft.isEmpty());
        assert (this.boao != null);
        dyp[] dypArray = this.boao.kel();
        Object object = null;
        mzn mzn2 = null;
        for (int i = 0; i < dypArray.length; ++i) {
            object = this.dvs(dypArray[i].kem());
            if (object == null) {
                nhv.aav(5, "SFXMLEffectPropertyPane", "createPropertyComponents() InitialFieldValue is null.");
                return;
            }
            mzn2 = new mzn(dypArray[i], object);
            this.aaa(mzn2);
        }
    }

    public static Object aaa(dyp dyp2, Object object) {
        String string = "get" + dyp2.getName();
        if (dyp2.kem() == 2) {
            string = "is" + dyp2.getName();
        }
        try {
            Class<?> clazz = object.getClass();
            Method method = clazz.getMethod(string, new Class[0]);
            Object object2 = method.invoke(object, new Object[0]);
            return object2;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "getFieldValue() Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "getFieldValue() Invocation of method '" + string + "' failed.");
            nhv.aad("SFXMLEffectPropertyPane", exception);
        }
        return null;
    }

    public static void aaa(dyp dyp2, Object object, Object object2) {
        String string = "set" + dyp2.getName();
        try {
            Class<?> clazz = object.getClass();
            Method method = clazz.getMethod(string, mxp.dvt(dyp2.kem()));
            method.invoke(object, object2);
        }
        catch (NoSuchMethodException noSuchMethodException) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "setFieldValue() Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            nhv.aav(5, "SFXMLEffectPropertyPane", "setFieldValue() Invocation of method '" + string + "' failed.");
            nhv.aad("SFXMLEffectPropertyPane", exception);
        }
    }
}

