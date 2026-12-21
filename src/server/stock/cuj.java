// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import spenefett.util.SFColor;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;

public class cuj {
    protected dkh Ua = dkh.aqz();

    public Document ajB() {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
    }

    public Element a(Document document, String string, hhc hhc2) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, hhc2));
        return element;
    }

    public Element j(Document document, String string) {
        Element element = document.createElement("SFString");
        element.setAttribute("Value", string);
        return element;
    }

    public Element a(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.appendChild(this.j(document, string));
        return element;
    }

    public Element b(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.setTextContent(string);
        return element;
    }

    public Element c(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.appendChild(this.k(document, string));
        return element;
    }

    private CDATASection k(Document document, String string) {
        CDATASection cDATASection = document.createCDATASection("#cdata-section");
        cDATASection.setNodeValue(string);
        cDATASection.setTextContent(string);
        return cDATASection;
    }

    public Element a(Document document, float f2) {
        Element element = document.createElement("SFFloat");
        element.setAttribute("Value", Float.toString(f2));
        return element;
    }

    public Element a(Document document, float f2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, f2));
        return element;
    }

    public Element a(Document document, double d2) {
        Element element = document.createElement("SFDouble");
        element.setAttribute("Value", Double.toString(d2));
        return element;
    }

    public Element a(Document document, double d2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, d2));
        return element;
    }

    public Element d(Document document, int n2) {
        Element element = document.createElement("SFInteger");
        element.setAttribute("Value", Integer.toString(n2));
        return element;
    }

    public Element c(Document document, int n2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.d(document, n2));
        return element;
    }

    public Element a(Document document, boolean bl2) {
        Element element = document.createElement("SFBool");
        if (bl2) {
            element.setAttribute("Value", "TRUE");
        } else {
            element.setAttribute("Value", "FALSE");
        }
        return element;
    }

    public Element a(Document document, boolean bl2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, bl2));
        return element;
    }

    public Element a(Document document, long l2) {
        Element element = document.createElement("SFLong");
        element.setAttribute("Value", Long.toString(l2));
        return element;
    }

    public Element a(Document document, long l2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, l2));
        return element;
    }

    public Element a(Document document, SFVector3 sFVector3) {
        Element element = document.createElement("SFVector3");
        element.setAttribute("X", Float.toString(sFVector3.x));
        element.setAttribute("Y", Float.toString(sFVector3.y));
        element.setAttribute("Z", Float.toString(sFVector3.z));
        return element;
    }

    public Element a(Document document, SFVector3 sFVector3, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, sFVector3));
        return element;
    }

    public Element a(Document document, SFVector2 sFVector2) {
        Element element = document.createElement("SFVector2");
        element.setAttribute("X", Float.toString(sFVector2.x));
        element.setAttribute("Y", Float.toString(sFVector2.y));
        return element;
    }

    public Element a(Document document, SFVector2 sFVector2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, sFVector2));
        return element;
    }

    public Element a(Document document, o o2) {
        Element element = document.createElement("SFInteger2");
        element.setAttribute("X", Integer.toString(o2.getX()));
        element.setAttribute("Y", Integer.toString(o2.getY()));
        return element;
    }

    public Element a(Document document, o o2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, o2));
        return element;
    }

    public Element a(Document document, n n2) {
        Element element = document.createElement("SFInteger3");
        element.setAttribute("X", Integer.toString(n2.X));
        element.setAttribute("Y", Integer.toString(n2.Y));
        element.setAttribute("Z", Integer.toString(n2.D));
        return element;
    }

    public Element a(Document document, n n2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, n2));
        return element;
    }

    public Element a(Document document, SFColor sFColor) {
        Element element = document.createElement("SFColor");
        element.setAttribute("B", Float.toString(sFColor.B));
        element.setAttribute("G", Float.toString(sFColor.G));
        element.setAttribute("R", Float.toString(sFColor.R));
        return element;
    }

    public Element a(Document document, SFColor sFColor, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, sFColor));
        return element;
    }

    public Element a(Document document, SFColorRGBA sFColorRGBA) {
        Element element = document.createElement("SFColor");
        element.setAttribute("A", Float.toString(sFColorRGBA.a));
        element.setAttribute("B", Float.toString(sFColorRGBA.b));
        element.setAttribute("G", Float.toString(sFColorRGBA.g));
        element.setAttribute("R", Float.toString(sFColorRGBA.r));
        return element;
    }

    public Element a(Document document, SFColorRGBA sFColorRGBA, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, sFColorRGBA));
        return element;
    }

    public Element a(Document document, SFGUID sFGUID) {
        return this.a(document, sFGUID, "Guid");
    }

    public Element a(Document document, SFGUID sFGUID, String string) {
        String string2;
        Element element = document.createElement(string);
        element.appendChild(this.d(document, sFGUID.getObjectGUID()));
        SFGUID sFGUID2 = (SFGUID)act.ahE.get(sFGUID);
        if (sFGUID2 != null) {
            element.setAttribute("GroupOS", String.valueOf(sFGUID2.getObjectSpaceGUID()));
            element.setAttribute("GroupID", String.valueOf(sFGUID2.getObjectGUID()));
        }
        if ((string2 = (String)act.ahF.get(sFGUID)) != null) {
            element.setAttribute("Category", string2);
        }
        return element;
    }

    public Element b(Document document, SFGUID sFGUID) {
        Element element = document.createElement("ObjectSpaceGuid");
        element.appendChild(this.d(document, sFGUID.getObjectSpaceGUID()));
        return element;
    }

    public Element c(Document document, SFGUID sFGUID) {
        return this.b(document, sFGUID, "SFGUID");
    }

    public Element b(Document document, SFGUID sFGUID, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFGUID");
        element2.setAttribute("NodeID", new Integer(sFGUID.getNodeID()).toString());
        element2.setAttribute("ObjectSpaceGuid", new Integer(sFGUID.getObjectSpaceGUID()).toString());
        element2.setAttribute("ObjectGuid", new Integer(sFGUID.getObjectGUID()).toString());
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, hhc hhc2) {
        Element element = document.createElement("VersionInformation");
        element.setAttribute("Incremental", Integer.toString(hhc2.bpP()));
        element.setAttribute("Minor", Integer.toString(hhc2.getMinor()));
        element.setAttribute("Major", Integer.toString(hhc2.getMajor()));
        return element;
    }

    public Element a(Document document, SFGameTime sFGameTime) {
        return this.a(document, sFGameTime, "SFTime");
    }

    public Element a(Document document, SFGameTime sFGameTime, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFTime");
        element2.setAttribute("TotalTime", Double.toString(sFGameTime.TotalTime));
        element2.setAttribute("FrameTime", Double.toString(sFGameTime.FrameTime));
        element2.setAttribute("TickCount", Integer.toString(sFGameTime.TickCount));
        element.appendChild(element2);
        return element;
    }

    public Element a(Document document, SFSize sFSize, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.a(document, sFSize));
        return element;
    }

    public Element a(Document document, SFSize sFSize) {
        Element element = document.createElement("SFDimension");
        element.setAttribute("Width", Integer.toString(sFSize.W));
        element.setAttribute("Height", Integer.toString(sFSize.H));
        return element;
    }

    public Element a(Document document, jei jei2) {
        return this.a(document, jei2, "SFQuaternion");
    }

    public Element a(Document document, jei jei2, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFQuaternion");
        element2.setAttribute("X", Float.toString(jei2.x));
        element2.setAttribute("Y", Float.toString(jei2.y));
        element2.setAttribute("Z", Float.toString(jei2.z));
        element2.setAttribute("W", Float.toString(jei2.jxk));
        element.appendChild(element2);
        return element;
    }
}

