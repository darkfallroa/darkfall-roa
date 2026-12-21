// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Node;

public class lre {
    private jtz eCX;
    private Document pf;

    public boolean dq() {
        return this.A(hip.igT + "xml-files/server/persistence/" + "dflauncher df" + "/" + "character.xml");
    }

    public boolean A(String string) {
        this.eCX = new jtz(string);
        try {
            this.pf = jqv.al(this.eCX);
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
        }
        return this.pf != null;
    }

    public void sc(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFResource", this.pf);
        if (node == null) assert (false);
        Node node2 = jqv.f("SFResourceName", node);
        if (node2 != null) {
            if ((node2 = kqo.m(node2)) == null) {
                assert (false);
                return;
            }
            node2.setNodeValue(string);
        }
    }

    public void br(String string) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFResource", this.pf);
        if (node == null) assert (false);
        List list = jqv.h("SFStringAttribute", node);
        if (list == null || list.isEmpty()) {
            return;
        }
        for (Node node2 : list) {
            Node node3 = jqv.f("SFAttributeName", node2);
            if (node3 == null) {
                assert (false);
                continue;
            }
            if (!kqo.m(node3).getNodeValue().equals(nc.bg(1328))) continue;
            node3 = jqv.f("SFValue", node2);
            if (node3 == null) {
                assert (false);
                continue;
            }
            if ((node3 = kqo.m(node3)) == null) {
                assert (false);
                return;
            }
            node3.setNodeValue(string);
        }
    }

    public void ki(float f2) {
        String string = nc.bg(352);
        this.a(f2, string, "SFValue");
        this.a(f2, string, "SFMaxValue");
    }

    public void kj(float f2) {
        String string = nc.bg(384);
        this.a(f2, string, "SFValue");
        this.a(f2, string, "SFMaxValue");
    }

    public void kk(float f2) {
        String string = nc.bg(400);
        this.a(f2, string, "SFValue");
        this.a(f2, string, "SFMaxValue");
    }

    private void a(float f2, String string, String string2) {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        Node node = jqv.f("SFResource", this.pf);
        if (node == null) assert (false);
        List list = jqv.h("SFFloatAttribute", node);
        if (list == null || list.isEmpty()) {
            assert (false);
            return;
        }
        for (Node node2 : list) {
            Node node3 = jqv.f("SFAttributeName", node2);
            if (node3 == null) {
                assert (false);
                continue;
            }
            if (!kqo.m(node3).getNodeValue().equals(string)) continue;
            node3 = jqv.f(string2, node2);
            if (node3 == null) {
                assert (false);
                continue;
            }
            if ((node3 = kqo.eE(node3)) == null) {
                assert (false);
                return;
            }
            node3.setNodeValue(Float.toString(f2));
        }
    }

    public void cqB() {
        if (this.pf == null || this.eCX == null) assert (false) : "Document not parsed, or ConfigFile == null !";
        gbw.b(this.pf, this.eCX);
    }
}

