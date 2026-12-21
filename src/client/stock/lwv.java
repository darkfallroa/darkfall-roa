// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.lang.reflect.Method;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class lwv {
    protected lrs bhqy = new lrs();

    protected final void aaa(Document document, dyl dyl2, Object object, Element element) {
        assert (dyl2 != null);
        assert (object != null);
        assert (element != null);
        dyp[] dypArray = dyl2.kel();
        int n = dypArray.length;
        for (int i = 0; i < n; ++i) {
            Object object2 = this.aaa(dypArray[i], object);
            if (object2 == null && dypArray[i].keq() != 1) {
                throw new acf("FieldValue is null for field '" + dypArray[i].getName() + "'");
            }
            Element element2 = this.aaa(document, dypArray[i], object2);
            element.appendChild(element2);
        }
    }

    private Element aaa(Document document, dyp dyp2, Object object) {
        String string = "SF" + dyp2.getName();
        switch (dyp2.kem()) {
            case 1: 
            case 4: {
                return this.bhqy.aaa(document, (Integer)object, string);
            }
            case 2: {
                return this.bhqy.aaa(document, (Boolean)object, string);
            }
            case 3: {
                return this.bhqy.aaa(document, (Double)object, string);
            }
            case 5: {
                return this.bhqy.aaa(document, ((Float)object).floatValue(), string);
            }
            case 6: {
                return this.bhqy.aaa(document, (Integer)object, string);
            }
            case 7: {
                return this.bhqy.aaa(document, (Long)object, string);
            }
            case 8: {
                return this.bhqy.aaa(document, (SFColorRGBA)object, string);
            }
            case 9: {
                return this.bhqy.aaa(document, (SFVector3)object, string);
            }
            case 11: {
                return this.bhqy.aaa(document, (SFVector2)object, string);
            }
            case 10: {
                return this.bhqy.aaa(document, (String)object, string);
            }
        }
        nhv.aav(5, "SFReflectionWriter", "createElementForField() Field '" + dyp2.getName() + "' has invalid ValueType: " + dyp2.kem());
        return null;
    }

    private Object aaa(dyp dyp2, Object object) {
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
            throw new acf("Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            throw new acf("Invocation of method '" + string + "' failed.", exception);
        }
    }
}

