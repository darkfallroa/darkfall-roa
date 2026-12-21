// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFGUID;

public class wz
extends esw {
    public static final hhc bA = new hhc(0, 0, 1);
    private final cuj VE = new cuj();
    private Node VF = null;
    private Document pf = null;
    public static final String VG = "Browser/";
    public static final String VH = "Browser/Login/";
    public static final String VI = "Browser/Characters/";
    public static final String VJ = "Browser/Sections/";
    public static final String VK = "Login";
    public static final String VL = "SFDarkfallCharactersPage";
    public static final String VM = "Sections";
    public static final String VN = "/../static/gamebrowser/";
    public static final String VO = "xsl/";
    public static final String VP = "clan_start_page";
    public static final String VQ = "political_start_page";
    public static final String VR = "journal_start_page";

    public void a(String string, String string2, String string3, String string4, String string5) {
        this.pf = this.VE.ajB();
        this.VF = this.VE.a(this.pf, "RootNode", bA);
        this.pf.appendChild(this.VF);
        Element element = this.pf.createElement("RequestID");
        element.setAttribute("Value", string3);
        this.VF.appendChild(element);
        this.b(string4, "RequestURI", true);
        if (string5 != null) {
            this.b(string5, "SessionKey", true);
        }
        this.b(string, "WebGateRequest", true);
        this.b(string2, "RequestOwner", true);
    }

    public void bh(String string) {
        Element element = this.pf.createElement("XSLName");
        element.setAttribute("Value", string);
        this.VF.appendChild(element);
    }

    public void s(Node node) {
        if (node != null) {
            Node node2 = this.pf.importNode(node, true);
            this.VF.appendChild(node2);
        }
    }

    public void a(Document document, String string, String string2, Integer n2, boolean bl2, gms ... gmsArray) {
        if (bl2) {
            Object object;
            this.pf = (Document)document.cloneNode(true);
            String string3 = gbw.p(this.pf);
            if (gmsArray != null && gmsArray.length == 1 && (object = gmsArray[0]) != null) {
                String string4 = ((gms)object).fGI.toString();
                String string5 = ((gms)object).fGJ.toString();
                if (string4 != null && string4.equals("RefID") && string5 != null) {
                    string3 = string3.replaceAll("-RefID-", string5);
                }
            }
            string3 = string3.replaceAll("-id-", this.a(string2, n2));
            this.pf = jqv.pM(string3);
            this.VF = jqv.f("RootNode", this.pf);
            object = this.pf.createElement("RequestID");
            object.setAttribute("Value", string);
            this.VF.appendChild((Node)object);
        } else {
            this.pf = this.VE.ajB();
            this.VF = this.VE.a(this.pf, "RootNode", bA);
            this.pf.appendChild(this.VF);
            Element element = this.pf.createElement("RequestID");
            element.setAttribute("Value", string);
            this.VF.appendChild(element);
            this.b("ObjectData", true);
        }
    }

    public String a(String string, Integer n2) {
        String string2 = string;
        if (n2 != null) {
            string2 = string2 + n2;
        }
        return string2;
    }

    public void bi(String string) {
        this.pf = this.VE.ajB();
        this.VF = this.VE.a(this.pf, "RootNode", bA);
        this.pf.appendChild(this.VF);
        Element element = this.pf.createElement("RequestID");
        element.setAttribute("Value", string);
        this.VF.appendChild(element);
    }

    public Element b(String string, boolean bl2) {
        Element element = this.pf.createElement(fin.iW(string));
        if (bl2) {
            this.VF.appendChild(element);
        }
        return element;
    }

    public Element b(String string, String string2, boolean bl2) {
        try {
            Element element = this.VE.b(this.pf, string, fin.iW(string2));
            if (bl2) {
                this.VF.appendChild(element);
            }
            return element;
        }
        catch (DOMException dOMException) {
            dkh.c(5, "SFWebgateXmlManager", "createTextElement() UNKNOWN TYPE " + string2 + "      " + fin.iW(string2));
            return null;
        }
    }

    public Element c(String string, String string2, boolean bl2) {
        Element element = this.VE.c(this.pf, string, fin.iW(string2));
        if (bl2) {
            this.VF.appendChild(element);
        }
        return element;
    }

    public void a(Node node, int n2, int n3, int n4) {
        node.appendChild(this.b(String.valueOf(n2 + 1), "GridCurrentStartRow", false));
        node.appendChild(this.b(String.valueOf(20), "GridRowPerPage", false));
        node.appendChild(this.b(String.valueOf(n3), "GridCurrentPageRows", false));
        node.appendChild(this.b(String.valueOf(n4), "GridTotalRows", false));
    }

    public void b(Node node, int n2, int n3, int n4) {
        node.appendChild(this.b(String.valueOf(n2 + 1), "GridCurrentStartRow", false));
        node.appendChild(this.b(String.valueOf(28), "GridRowPerPage", false));
        node.appendChild(this.b(String.valueOf(n3), "GridCurrentPageRows", false));
        node.appendChild(this.b(String.valueOf(n4), "GridTotalRows", false));
    }

    public void c(Node node, int n2, int n3, int n4) {
        node.appendChild(this.b(String.valueOf(n2 + 1), "GridCurrentStartRow", false));
        node.appendChild(this.b(String.valueOf(17), "GridRowPerPage", false));
        node.appendChild(this.b(String.valueOf(n3), "GridCurrentPageRows", false));
        node.appendChild(this.b(String.valueOf(n4), "GridTotalRows", false));
    }

    public Element b(SFGUID sFGUID, boolean bl2) {
        if (sFGUID != null) {
            return this.b(String.valueOf(this.au(sFGUID)), "ClanID", bl2);
        }
        return null;
    }

    private int au(SFGUID sFGUID) {
        Integer n2 = hdg.iN(sFGUID);
        if (n2 == null) {
            hdg.iM(sFGUID);
            n2 = hdg.iN(sFGUID);
        }
        return n2;
    }

    public Element d(int n2, boolean bl2) {
        return this.b(String.valueOf(this.cs(n2)), "CharacterID", bl2);
    }

    public int cs(int n2) {
        Integer n3 = hdg.yY(n2);
        if (n3 == null) {
            hdg.yW(n2);
            n3 = hdg.yY(n2);
        }
        return n3;
    }

    public Element c(SFGUID sFGUID, boolean bl2) {
        return this.b(String.valueOf(this.av(sFGUID)), "CityID", bl2);
    }

    private int av(SFGUID sFGUID) {
        Integer n2 = hdg.iP(sFGUID);
        if (n2 == null) {
            hdg.iO(sFGUID);
            n2 = hdg.iP(sFGUID);
        }
        return n2;
    }

    public Node oT() {
        Node node;
        Node node2;
        if (this.pf == null) {
            this.bi("Invalid");
            this.b("GameBrowserObject", true);
            this.b("ObjectData", true);
        }
        if ((node2 = jqv.g("ObjectData", node = jqv.f("RootNode", this.pf))) == null) {
            node2 = this.b("ObjectData", false);
            node.appendChild(node2);
        }
        return node2;
    }

    public void a(String string, boolean bl2, String string2) {
        this.bi(string);
        Element element = this.b("ResultNode", true);
        Element element2 = this.b("Result", false);
        element2.appendChild(this.b(string2, "Message", false));
        element.appendChild(element2);
        if (bl2) {
            this.b(Boolean.TRUE.toString(), "ReloadPage", true);
        }
    }

    public void f(String string, String string2) {
        this.bi(string);
        this.b(string2, "Data", true);
    }

    public Node oU() {
        Node node;
        Node node2;
        Node node3;
        if (this.pf == null) {
            this.bi("Invalid");
            this.b("GameBrowserObject", true);
            node3 = this.b("ResultNode", true);
            node2 = this.b("Result", false);
            node3.appendChild(node2);
        }
        if ((node2 = jqv.f("ResultNode", node3 = jqv.f("RootNode", this.pf))) == null) {
            node2 = this.b("ResultNode", true);
        }
        if ((node = jqv.f("Result", node2)) == null) {
            node = this.b("Result", false);
            node2.appendChild(node);
        }
        return node;
    }

    public String oV() {
        if (this.pf != null) {
            return gbw.p(this.pf);
        }
        return "";
    }
}

