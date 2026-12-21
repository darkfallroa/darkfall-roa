// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;

public class luq
extends lrq {
    public SFPhysicalObject bil(String string) {
        SFPhysicalObject sFPhysicalObject = new SFPhysicalObject(true);
        Document document = this.bim(string);
        if (document != null) {
            nmk nmk2 = luq.aab(document);
            if (nmk2 == null || nmk2.smh() != 0 || nmk2.smi() == 1) {
                // empty if block
            }
        }
        return sFPhysicalObject;
    }

    public Document bim(String string) {
        Document document = luq.bfx("xml-files/object/physicalobject/" + string);
        return document;
    }
}

