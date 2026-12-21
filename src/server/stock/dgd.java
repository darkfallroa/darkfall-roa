// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class dgd {
    private Node VF;
    private Document pf = null;

    public List gx(String string) {
        ArrayList arrayList = kvs.cgy();
        jtz jtz2 = new jtz(string);
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f("SFInteractionInventory", this.pf);
            if (this.VF != null) {
                List list = jqv.h("SFItemRepresentation", this.VF);
                for (int i2 = 0; i2 < list.size(); ++i2) {
                    Node node = jqv.f("SFResourceName", (Node)list.get(i2));
                    String string2 = jqv.dJ(node);
                    arrayList.add(string2);
                }
            }
        }
        catch (kfc kfc2) {
            // empty catch block
        }
        return arrayList;
    }

    public boolean H(jtz jtz2) {
        try {
            this.pf = jqv.al(jtz2);
            this.VF = jqv.f("SFResource", this.pf);
            if (this.VF != null) {
                return true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return false;
    }
}

