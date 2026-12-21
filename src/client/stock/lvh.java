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

public class lvh {
    SFIOManager beml = null;
    private final nmk bigc = new nmk(0, 2);
    private boolean bigd = false;
    private final List bige = ner.rzj();
    private List bigf = null;
    private final boolean bigg = false;

    public boolean acs(SFGameTime sFGameTime) {
        if (!this.bige.isEmpty()) {
            String string = (String)this.bige.remove(0);
            luo luo2 = new luo();
            luo2.aab(this.beml);
            luo2.bik(string);
            return true;
        }
        return false;
    }

    public void bfl(String string) {
        luo luo2 = new luo();
        luo2.aab(this.beml);
        double d = System.currentTimeMillis();
        this.bjc(string);
        if (this.bigf != null && !this.bigf.isEmpty()) {
            for (String string2 : this.bigf) {
                if (this.bigd) {
                    this.bige.add(string2);
                    continue;
                }
                double d2 = System.currentTimeMillis();
                luo2.bik(string2);
            }
        }
    }

    private void bjc(String string) {
        String string2;
        Node node;
        int n;
        double d = System.currentTimeMillis();
        assert (string != null);
        this.bigf = null;
        Document document = null;
        try {
            document = lrq.bfw(string);
        }
        catch (acn acn2) {
            return;
        }
        Node node2 = lrq.aaa("SFWorldData", (Node)document);
        if (node2 == null) {
            assert (false);
            return;
        }
        nmk nmk2 = lrq.aab(document);
        if (!this.bigc.aab(nmk2)) {
            assert (false);
            return;
        }
        NodeList nodeList = document.getElementsByTagName("SFWorldDataReference");
        String string3 = null;
        this.bigf = ner.rzj();
        lvh lvh2 = null;
        for (n = 0; n < nodeList.getLength(); ++n) {
            string3 = "DescriptionFilename";
            node = lrq.aaa(string3, nodeList.item(n));
            if (node == null) {
                assert (false);
                continue;
            }
            string2 = lrq.aay(node);
            if (string2 == null) {
                assert (false);
                continue;
            }
            if (lvh2 == null) {
                lvh2 = new lvh();
                lvh2.aab(this.beml);
                lvh2.bjf(true);
            }
            lvh2.bfl("xml-files/worlddata/" + string2);
            List list = lvh2.qpn();
            if (list == null) continue;
            this.bigf.addAll(list);
        }
        nodeList = document.getElementsByTagName("SFObjectSpace");
        string3 = null;
        for (n = 0; n < nodeList.getLength(); ++n) {
            string3 = "DescriptionFilename";
            node = lrq.aaa(string3, nodeList.item(n));
            if (node == null) {
                assert (false);
                continue;
            }
            string2 = lrq.aay(node);
            if (string2 == null) {
                assert (false);
                continue;
            }
            this.bigf.add(string2);
        }
    }

    public Map aad(lqo lqo2, boolean bl) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        assert (string != null);
        Map map2 = ner.rzk();
        luo luo2 = new luo();
        luo2.aab(this.beml);
        this.bjc(string);
        if (this.bigf != null && !this.bigf.isEmpty()) {
            for (String string2 : this.bigf) {
                map2.put(string2, luo2.aab(lqo2, string2, bl));
            }
        }
        return map2;
    }

    public void aaa(lqo lqo2, Map map2) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        assert (string != null);
        luo luo2 = new luo();
        luo2.aab(this.beml);
        this.bjc(string);
        if (this.bigf != null && !this.bigf.isEmpty()) {
            for (String string2 : this.bigf) {
                map2.put(string2, luo2.aag(lqo2, string2));
            }
        }
    }

    public Map aaa(lqo lqo2, boolean bl, boolean bl2) {
        String string = lqq.bfg(lqo2.getAbsolutePath());
        assert (string != null);
        Map map2 = ner.rzk();
        luo luo2 = new luo();
        luo2.aab(this.beml);
        this.bjc(string);
        if (this.bigf != null && !this.bigf.isEmpty()) {
            for (String string2 : this.bigf) {
                luo2.bje(bl2);
                map2.putAll(luo2.aab(lqo2, string2, bl));
            }
        }
        return map2;
    }

    public List qpn() {
        return this.bigf;
    }

    public void aab(SFIOManager sFIOManager) {
        this.beml = sFIOManager;
    }

    public String[] bjd(String string) {
        this.bjc("xml-files/worlddata/" + string);
        if (this.bigf != null && !this.bigf.isEmpty()) {
            return this.bigf.toArray(new String[this.bigf.size()]);
        }
        return null;
    }

    public final boolean qpo() {
        return this.bigd;
    }

    public final void bjf(boolean bl) {
        this.bigd = bl;
    }
}

