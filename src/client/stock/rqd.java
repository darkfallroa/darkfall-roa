// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public final class rqd {
    public static final String cprt = "setting";
    public static final String cpru = "id";
    public static final String cprv = "live";
    public static final String cprw = "debug";
    private static final String cprx = "SFRuneConquestConfigParser";
    private int cpry;
    private int cprz;
    private int cpsa;

    public void aaa(Document document, boolean bl, rqc rqc2) {
        Object object;
        int n;
        this.cpry = 0;
        this.cprz = 0;
        this.cpsa = 0;
        if (document == null || rqc2 == null) {
            nhv.aav(4, cprx, "no document or no target; nothing applied");
            return;
        }
        String string = bl ? cprw : cprv;
        HashSet<String> hashSet = new HashSet<String>();
        NodeList nodeList = document.getElementsByTagName(cprt);
        for (n = 0; n < nodeList.getLength(); ++n) {
            double d;
            object = (Element)nodeList.item(n);
            String string2 = object.getAttribute(cpru).trim();
            String string3 = object.getAttribute(string).trim();
            if (!rqc.cnf(string2)) {
                nhv.aav(4, cprx, "unknown setting id '" + string2 + "' skipped");
                ++this.cprz;
                continue;
            }
            hashSet.add(string2);
            try {
                d = Double.parseDouble(string3);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(4, cprx, string2 + ": " + string + " value '" + string3 + "' is not a number; skipped, keeping " + rqc2.cng(string2));
                ++this.cprz;
                continue;
            }
            if (!rqc2.aae(string2, d)) {
                nhv.aav(4, cprx, string2 + ": " + string + " value '" + string3 + "' is out of range; skipped, keeping " + rqc2.cng(string2));
                ++this.cprz;
                continue;
            }
            ++this.cpry;
        }
        for (n = 0; n < rqc.cpqo.size(); ++n) {
            object = (String)rqc.cpqo.get(n);
            if (hashSet.contains(object)) continue;
            nhv.aav(4, cprx, (String)object + " is not in the file; keeping " + rqc2.cng((String)object));
            ++this.cpsa;
        }
    }

    public int xll() {
        return this.cpry;
    }

    public int xlm() {
        return this.cprz;
    }

    public int xln() {
        return this.cpsa;
    }
}

