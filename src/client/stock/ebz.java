// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class ebz
extends cgf {
    public static final nmk abms = new nmk(0, 0, 1);
    private final lrs abmt = new lrs();
    private Node abmu = null;
    private Document abh = null;
    public static final String abmv = "Browser/";
    public static final String abmw = "Browser/Login/";
    public static final String abmx = "Browser/Characters/";
    public static final String abmy = "Browser/Sections/";
    public static final String abmz = "Login";
    public static final String abna = "SFDarkfallCharactersPage";
    public static final String abnb = "Sections";
    public static final String abnc = "/../static/gamebrowser/";
    public static final String abnd = "xsl/";
    public static final String abne = "clan_start_page";
    public static final String abnf = "political_start_page";
    public static final String abng = "journal_start_page";

    public void aaa(String string, String string2, String string3, String string4, String string5) {
        this.abh = this.abmt.qnj();
        this.abmu = this.abmt.aaa(this.abh, "RootNode", abms);
        this.abh.appendChild(this.abmu);
        Element element = this.abh.createElement("RequestID");
        element.setAttribute("Value", string3);
        this.abmu.appendChild(element);
        this.aac(string4, "RequestURI", true);
        if (string5 != null) {
            this.aac(string5, "SessionKey", true);
        }
        this.aac(string, "WebGateRequest", true);
        this.aac(string2, "RequestOwner", true);
    }

    public void aua(String string) {
        Element element = this.abh.createElement("XSLName");
        element.setAttribute("Value", string);
        this.abmu.appendChild(element);
    }

    public void aap(Node node) {
        if (node != null) {
            Node node2 = this.abh.importNode(node, true);
            this.abmu.appendChild(node2);
        }
    }

    public void aaa(Document document, String string, String string2, Integer n, boolean bl, nhz ... nhzArray) {
        if (bl) {
            Object object;
            this.abh = (Document)document.cloneNode(true);
            String string3 = lrr.aac(this.abh);
            if (nhzArray != null && nhzArray.length == 1 && (object = nhzArray[0]) != null) {
                String string4 = ((nhz)object).bszv.toString();
                String string5 = ((nhz)object).bszw.toString();
                if (string4 != null && string4.equals("RefID") && string5 != null) {
                    string3 = string3.replaceAll("-RefID-", string5);
                }
            }
            string3 = string3.replaceAll("-id-", this.aaa(string2, n));
            this.abh = lrq.bfy(string3);
            this.abmu = lrq.aaa("RootNode", (Node)this.abh);
            object = this.abh.createElement("RequestID");
            object.setAttribute("Value", string);
            this.abmu.appendChild((Node)object);
        } else {
            this.abh = this.abmt.qnj();
            this.abmu = this.abmt.aaa(this.abh, "RootNode", abms);
            this.abh.appendChild(this.abmu);
            Element element = this.abh.createElement("RequestID");
            element.setAttribute("Value", string);
            this.abmu.appendChild(element);
            this.aal("ObjectData", true);
        }
    }

    public String aaa(String string, Integer n) {
        Object object = string;
        if (n != null) {
            object = (String)object + n;
        }
        return object;
    }

    public void aub(String string) {
        this.abh = this.abmt.qnj();
        this.abmu = this.abmt.aaa(this.abh, "RootNode", abms);
        this.abh.appendChild(this.abmu);
        Element element = this.abh.createElement("RequestID");
        element.setAttribute("Value", string);
        this.abmu.appendChild(element);
    }

    public Element aal(String string, boolean bl) {
        Element element = this.abh.createElement(ebs.atr(string));
        if (bl) {
            this.abmu.appendChild(element);
        }
        return element;
    }

    public Element aac(String string, String string2, boolean bl) {
        try {
            Element element = this.abmt.aab(this.abh, string, ebs.atr(string2));
            if (bl) {
                this.abmu.appendChild(element);
            }
            return element;
        }
        catch (DOMException dOMException) {
            nhv.aav(5, "SFWebgateXmlManager", "createTextElement() UNKNOWN TYPE " + string2 + "      " + ebs.atr(string2));
            return null;
        }
    }

    public Element aad(String string, String string2, boolean bl) {
        Element element = this.abmt.aac(this.abh, string, ebs.atr(string2));
        if (bl) {
            this.abmu.appendChild(element);
        }
        return element;
    }

    public void aaa(Node node, int n, int n2, int n3) {
        node.appendChild(this.aac(String.valueOf(n + 1), "GridCurrentStartRow", false));
        node.appendChild(this.aac(String.valueOf(20), "GridRowPerPage", false));
        node.appendChild(this.aac(String.valueOf(n2), "GridCurrentPageRows", false));
        node.appendChild(this.aac(String.valueOf(n3), "GridTotalRows", false));
    }

    public void aab(Node node, int n, int n2, int n3) {
        node.appendChild(this.aac(String.valueOf(n + 1), "GridCurrentStartRow", false));
        node.appendChild(this.aac(String.valueOf(28), "GridRowPerPage", false));
        node.appendChild(this.aac(String.valueOf(n2), "GridCurrentPageRows", false));
        node.appendChild(this.aac(String.valueOf(n3), "GridTotalRows", false));
    }

    public void aac(Node node, int n, int n2, int n3) {
        node.appendChild(this.aac(String.valueOf(n + 1), "GridCurrentStartRow", false));
        node.appendChild(this.aac(String.valueOf(17), "GridRowPerPage", false));
        node.appendChild(this.aac(String.valueOf(n2), "GridCurrentPageRows", false));
        node.appendChild(this.aac(String.valueOf(n3), "GridTotalRows", false));
    }

    public Element abj(SFGUID sFGUID, boolean bl) {
        if (sFGUID != null) {
            return this.aac(String.valueOf(this.bfx(sFGUID)), "ClanID", bl);
        }
        return null;
    }

    private int bfx(SFGUID sFGUID) {
        Integer n = ebr.bfq(sFGUID);
        if (n == null) {
            ebr.bfp(sFGUID);
            n = ebr.bfq(sFGUID);
        }
        return n;
    }

    public Element aax(int n, boolean bl) {
        return this.aac(String.valueOf(this.chp(n)), "CharacterID", bl);
    }

    public int chp(int n) {
        Integer n2 = ebr.cho(n);
        if (n2 == null) {
            ebr.chm(n);
            n2 = ebr.cho(n);
        }
        return n2;
    }

    public Element abk(SFGUID sFGUID, boolean bl) {
        return this.aac(String.valueOf(this.bfy(sFGUID)), "CityID", bl);
    }

    private int bfy(SFGUID sFGUID) {
        Integer n = ebr.bfs(sFGUID);
        if (n == null) {
            ebr.bfr(sFGUID);
            n = ebr.bfs(sFGUID);
        }
        return n;
    }

    public Node klo() {
        Node node;
        Node node2;
        if (this.abh == null) {
            this.aub("Invalid");
            this.aal("GameBrowserObject", true);
            this.aal("ObjectData", true);
        }
        if ((node2 = lrq.aab("ObjectData", node = lrq.aaa("RootNode", (Node)this.abh))) == null) {
            node2 = this.aal("ObjectData", false);
            node.appendChild(node2);
        }
        return node2;
    }

    public void aab(String string, boolean bl, String string2) {
        this.aub(string);
        Element element = this.aal("ResultNode", true);
        Element element2 = this.aal("Result", false);
        element2.appendChild(this.aac(string2, "Message", false));
        element.appendChild(element2);
        if (bl) {
            this.aac(Boolean.TRUE.toString(), "ReloadPage", true);
        }
    }

    public void abe(String string, String string2) {
        this.aub(string);
        this.aac(string2, "Data", true);
    }

    public Node klp() {
        Node node;
        Node node2;
        Node node3;
        if (this.abh == null) {
            this.aub("Invalid");
            this.aal("GameBrowserObject", true);
            node3 = this.aal("ResultNode", true);
            node2 = this.aal("Result", false);
            node3.appendChild(node2);
        }
        if ((node2 = lrq.aaa("ResultNode", node3 = lrq.aaa("RootNode", (Node)this.abh))) == null) {
            node2 = this.aal("ResultNode", true);
        }
        if ((node = lrq.aaa("Result", node2)) == null) {
            node = this.aal("Result", false);
            node2.appendChild(node);
        }
        return node;
    }

    public String klq() {
        if (this.abh != null) {
            return lrr.aac(this.abh);
        }
        return "";
    }
}

