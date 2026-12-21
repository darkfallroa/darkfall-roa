// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.io.SFIOManager;
import spenefett.util.SFGameTime;

public class cvn {
    SFIOManager JM = null;
    private final hhc bi = new hhc(0, 2);
    private boolean ecS = false;
    private final List ecT = kvs.cgy();
    private List ecU = null;
    private final boolean bX = false;

    public boolean B(SFGameTime sFGameTime) {
        if (!this.ecT.isEmpty()) {
            String string = (String)this.ecT.remove(0);
            ktd ktd2 = new ktd();
            ktd2.b(this.JM);
            ktd2.qW(string);
            return true;
        }
        return false;
    }

    public void fQ(String string) {
        ktd ktd2 = new ktd();
        ktd2.b(this.JM);
        double d2 = System.currentTimeMillis();
        this.fR(string);
        if (this.ecU != null && !this.ecU.isEmpty()) {
            for (String string2 : this.ecU) {
                if (this.ecS) {
                    this.ecT.add(string2);
                    continue;
                }
                double d3 = System.currentTimeMillis();
                ktd2.qW(string2);
            }
        }
    }

    private void fR(String string) {
        String string2;
        Node node;
        int n2;
        double d2 = System.currentTimeMillis();
        assert (string != null);
        this.ecU = null;
        Document document = null;
        try {
            document = jqv.pK(string);
        }
        catch (kfc kfc2) {
            return;
        }
        Node node2 = jqv.f("SFWorldData", document);
        if (node2 == null) {
            assert (false);
            return;
        }
        hhc hhc2 = jqv.t(document);
        if (!this.bi.b(hhc2)) {
            assert (false);
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFWorldDataReference");
        String string3 = null;
        this.ecU = kvs.cgy();
        cvn cvn2 = null;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            string3 = "DescriptionFilename";
            node = jqv.f(string3, nodeList.item(n2));
            if (node == null) {
                assert (false);
                continue;
            }
            string2 = jqv.dJ(node);
            if (string2 == null) {
                assert (false);
                continue;
            }
            if (cvn2 == null) {
                cvn2 = new cvn();
                cvn2.b(this.JM);
                cvn2.eV(true);
            }
            cvn2.fQ("xml-files/worlddata/" + string2);
            List list = cvn2.akc();
            if (list == null) continue;
            this.ecU.addAll(list);
        }
        nodeList = document.getElementsByTagName("SFObjectSpace");
        string3 = null;
        for (n2 = 0; n2 < nodeList.getLength(); ++n2) {
            string3 = "DescriptionFilename";
            node = jqv.f(string3, nodeList.item(n2));
            if (node == null) {
                assert (false);
                continue;
            }
            string2 = jqv.dJ(node);
            if (string2 == null) {
                assert (false);
                continue;
            }
            this.ecU.add(string2);
        }
    }

    public Map c(jtz jtz2, boolean bl2) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        assert (string != null);
        Map map2 = kvs.cgz();
        ktd ktd2 = new ktd();
        ktd2.b(this.JM);
        this.fR(string);
        if (this.ecU != null && !this.ecU.isEmpty()) {
            for (String string2 : this.ecU) {
                map2.put(string2, ktd2.c(jtz2, string2, bl2));
            }
        }
        return map2;
    }

    public void b(jtz jtz2, Map map2) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        assert (string != null);
        ktd ktd2 = new ktd();
        ktd2.b(this.JM);
        this.fR(string);
        if (this.ecU != null && !this.ecU.isEmpty()) {
            for (String string2 : this.ecU) {
                map2.put(string2, ktd2.h(jtz2, string2));
            }
        }
    }

    public Map a(jtz jtz2, boolean bl2, boolean bl3) {
        String string = kqo.qO(jtz2.getAbsolutePath());
        assert (string != null);
        Map map2 = kvs.cgz();
        ktd ktd2 = new ktd();
        ktd2.b(this.JM);
        this.fR(string);
        if (this.ecU != null && !this.ecU.isEmpty()) {
            for (String string2 : this.ecU) {
                ktd2.oh(bl3);
                map2.putAll(ktd2.c(jtz2, string2, bl2));
            }
        }
        return map2;
    }

    public List akc() {
        return this.ecU;
    }

    public void b(SFIOManager sFIOManager) {
        this.JM = sFIOManager;
    }

    public String[] fS(String string) {
        this.fR("xml-files/worlddata/" + string);
        if (this.ecU != null && !this.ecU.isEmpty()) {
            return this.ecU.toArray(new String[this.ecU.size()]);
        }
        return null;
    }

    public final boolean akd() {
        return this.ecS;
    }

    public final void eV(boolean bl2) {
        this.ecS = bl2;
    }
}

