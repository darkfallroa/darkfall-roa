// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;

public class htt {
    dkh Ua = dkh.aqz();
    Document pf = null;

    public Document ac(jtz jtz2) {
        Document document = null;
        try {
            document = jqv.al(jtz2);
        }
        catch (kfc kfc2) {
            dkh.c(5, this.getClass().getName(), "Document Parse Exception: " + kfc2);
        }
        return document;
    }
}

