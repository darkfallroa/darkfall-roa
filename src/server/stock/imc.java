// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;

public class imc
extends jqv {
    public gcu nQ(String string) {
        gcu gcu2 = new gcu(true);
        Document document = this.nR(string);
        if (document != null) {
            hhc hhc2 = imc.t(document);
            if (hhc2 == null || hhc2.getMajor() != 0 || hhc2.getMinor() == 1) {
                // empty if block
            }
        }
        return gcu2;
    }

    public Document nR(String string) {
        Document document = imc.pL("xml-files/object/physicalobject/" + string);
        return document;
    }
}

