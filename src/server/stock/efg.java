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

public class efg {
    protected cuj bB = new cuj();

    protected final void a(Document document, bqk bqk2, Object object, Element element) {
        assert (bqk2 != null);
        assert (object != null);
        assert (element != null);
        gor[] gorArray = bqk2.Vh();
        int n2 = gorArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object2 = this.a(gorArray[i2], object);
            if (object2 == null && gorArray[i2].JV() != 1) {
                throw new iyg("FieldValue is null for field '" + gorArray[i2].getName() + "'");
            }
            Element element2 = this.a(document, gorArray[i2], object2);
            element.appendChild(element2);
        }
    }

    private Element a(Document document, gor gor2, Object object) {
        String string = "SF" + gor2.getName();
        switch (gor2.vp()) {
            case 1: 
            case 4: {
                return this.bB.c(document, (Integer)object, string);
            }
            case 2: {
                return this.bB.a(document, (Boolean)object, string);
            }
            case 3: {
                return this.bB.a(document, (Double)object, string);
            }
            case 5: {
                return this.bB.a(document, ((Float)object).floatValue(), string);
            }
            case 6: {
                return this.bB.c(document, (Integer)object, string);
            }
            case 7: {
                return this.bB.a(document, (Long)object, string);
            }
            case 8: {
                return this.bB.a(document, (SFColorRGBA)object, string);
            }
            case 9: {
                return this.bB.a(document, (SFVector3)object, string);
            }
            case 11: {
                return this.bB.a(document, (SFVector2)object, string);
            }
            case 10: {
                return this.bB.a(document, (String)object, string);
            }
        }
        dkh.c(5, "SFReflectionWriter", "createElementForField() Field '" + gor2.getName() + "' has invalid ValueType: " + gor2.vp());
        return null;
    }

    private Object a(gor gor2, Object object) {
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
            throw new iyg("Method '" + string + "' was not found.");
        }
        catch (Exception exception) {
            throw new iyg("Invocation of method '" + string + "' failed.", exception);
        }
    }
}

