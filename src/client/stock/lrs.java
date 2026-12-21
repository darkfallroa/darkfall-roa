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
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class lrs {
    protected nhv ajf = nhv.sgx();

    public Document qnj() {
        try {
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        }
        catch (ParserConfigurationException parserConfigurationException) {
            parserConfigurationException.printStackTrace();
            assert (false);
            return null;
        }
    }

    public Element aaa(Document document, String string, nmk nmk2) {
        Element element = document.createElement(string);
        element.appendChild(this.aab(document, nmk2));
        return element;
    }

    public Element aab(Document document, String string) {
        Element element = document.createElement("SFString");
        element.setAttribute("Value", string);
        return element;
    }

    public Element aaa(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.appendChild(this.aab(document, string));
        return element;
    }

    public Element aab(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.setTextContent(string);
        return element;
    }

    public Element aac(Document document, String string, String string2) {
        Element element = document.createElement(string2);
        element.appendChild(this.aac(document, string));
        return element;
    }

    private CDATASection aac(Document document, String string) {
        CDATASection cDATASection = document.createCDATASection("#cdata-section");
        cDATASection.setNodeValue(string);
        cDATASection.setTextContent(string);
        return cDATASection;
    }

    public Element aaa(Document document, float f) {
        Element element = document.createElement("SFFloat");
        element.setAttribute("Value", Float.toString(f));
        return element;
    }

    public Element aaa(Document document, float f, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, f));
        return element;
    }

    public Element aaa(Document document, double d) {
        Element element = document.createElement("SFDouble");
        element.setAttribute("Value", Double.toString(d));
        return element;
    }

    public Element aaa(Document document, double d, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, d));
        return element;
    }

    public Element aaa(Document document, int n) {
        Element element = document.createElement("SFInteger");
        element.setAttribute("Value", Integer.toString(n));
        return element;
    }

    public Element aaa(Document document, int n, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, n));
        return element;
    }

    public Element aaa(Document document, boolean bl) {
        Element element = document.createElement("SFBool");
        if (bl) {
            element.setAttribute("Value", "TRUE");
        } else {
            element.setAttribute("Value", "FALSE");
        }
        return element;
    }

    public Element aaa(Document document, boolean bl, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, bl));
        return element;
    }

    public Element aaa(Document document, long l) {
        Element element = document.createElement("SFLong");
        element.setAttribute("Value", Long.toString(l));
        return element;
    }

    public Element aaa(Document document, long l, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, l));
        return element;
    }

    public Element aaa(Document document, SFVector3 sFVector3) {
        Element element = document.createElement("SFVector3");
        element.setAttribute("X", Float.toString(sFVector3.x));
        element.setAttribute("Y", Float.toString(sFVector3.y));
        element.setAttribute("Z", Float.toString(sFVector3.z));
        return element;
    }

    public Element aaa(Document document, SFVector3 sFVector3, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFVector3));
        return element;
    }

    public Element aaa(Document document, SFVector2 sFVector2) {
        Element element = document.createElement("SFVector2");
        element.setAttribute("X", Float.toString(sFVector2.x));
        element.setAttribute("Y", Float.toString(sFVector2.y));
        return element;
    }

    public Element aaa(Document document, SFVector2 sFVector2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFVector2));
        return element;
    }

    public Element aaa(Document document, ngk ngk2) {
        Element element = document.createElement("SFInteger2");
        element.setAttribute("X", Integer.toString(ngk2.qdc()));
        element.setAttribute("Y", Integer.toString(ngk2.qdd()));
        return element;
    }

    public Element aaa(Document document, ngk ngk2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, ngk2));
        return element;
    }

    public Element aaa(Document document, ngl ngl2) {
        Element element = document.createElement("SFInteger3");
        element.setAttribute("X", Integer.toString(ngl2.X));
        element.setAttribute("Y", Integer.toString(ngl2.Y));
        element.setAttribute("Z", Integer.toString(ngl2.btfs));
        return element;
    }

    public Element aaa(Document document, ngl ngl2, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, ngl2));
        return element;
    }

    public Element aaa(Document document, SFColor sFColor) {
        Element element = document.createElement("SFColor");
        element.setAttribute("B", Float.toString(sFColor.B));
        element.setAttribute("G", Float.toString(sFColor.G));
        element.setAttribute("R", Float.toString(sFColor.R));
        return element;
    }

    public Element aaa(Document document, SFColor sFColor, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFColor));
        return element;
    }

    public Element aaa(Document document, SFColorRGBA sFColorRGBA) {
        Element element = document.createElement("SFColor");
        element.setAttribute("A", Float.toString(sFColorRGBA.a));
        element.setAttribute("B", Float.toString(sFColorRGBA.b));
        element.setAttribute("G", Float.toString(sFColorRGBA.g));
        element.setAttribute("R", Float.toString(sFColorRGBA.r));
        return element;
    }

    public Element aaa(Document document, SFColorRGBA sFColorRGBA, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFColorRGBA));
        return element;
    }

    public Element aaa(Document document, SFGUID sFGUID) {
        return this.aaa(document, sFGUID, "Guid");
    }

    public Element aaa(Document document, SFGUID sFGUID, String string) {
        String string2;
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFGUID.getObjectGUID()));
        SFGUID sFGUID2 = (SFGUID)SFWorldbuilderGlobals.bvyx.get(sFGUID);
        if (sFGUID2 != null) {
            element.setAttribute("GroupOS", String.valueOf(sFGUID2.getObjectSpaceGUID()));
            element.setAttribute("GroupID", String.valueOf(sFGUID2.getObjectGUID()));
        }
        if ((string2 = (String)SFWorldbuilderGlobals.bvyy.get(sFGUID)) != null) {
            element.setAttribute("Category", string2);
        }
        return element;
    }

    public Element aab(Document document, SFGUID sFGUID) {
        Element element = document.createElement("ObjectSpaceGuid");
        element.appendChild(this.aaa(document, sFGUID.getObjectSpaceGUID()));
        return element;
    }

    public Element aac(Document document, SFGUID sFGUID) {
        return this.aab(document, sFGUID, "SFGUID");
    }

    public Element aab(Document document, SFGUID sFGUID, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFGUID");
        element2.setAttribute("NodeID", new Integer(sFGUID.getNodeID()).toString());
        element2.setAttribute("ObjectSpaceGuid", new Integer(sFGUID.getObjectSpaceGUID()).toString());
        element2.setAttribute("ObjectGuid", new Integer(sFGUID.getObjectGUID()).toString());
        element.appendChild(element2);
        return element;
    }

    public Element aab(Document document, nmk nmk2) {
        Element element = document.createElement("VersionInformation");
        element.setAttribute("Incremental", Integer.toString(nmk2.smj()));
        element.setAttribute("Minor", Integer.toString(nmk2.smi()));
        element.setAttribute("Major", Integer.toString(nmk2.smh()));
        return element;
    }

    public Element aaa(Document document, SFGameTime sFGameTime) {
        return this.aaa(document, sFGameTime, "SFTime");
    }

    public Element aaa(Document document, SFGameTime sFGameTime, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFTime");
        element2.setAttribute("TotalTime", Double.toString(sFGameTime.TotalTime));
        element2.setAttribute("FrameTime", Double.toString(sFGameTime.FrameTime));
        element2.setAttribute("TickCount", Integer.toString(sFGameTime.TickCount));
        element.appendChild(element2);
        return element;
    }

    public Element aaa(Document document, SFSize sFSize, String string) {
        Element element = document.createElement(string);
        element.appendChild(this.aaa(document, sFSize));
        return element;
    }

    public Element aaa(Document document, SFSize sFSize) {
        Element element = document.createElement("SFDimension");
        element.setAttribute("Width", Integer.toString(sFSize.W));
        element.setAttribute("Height", Integer.toString(sFSize.H));
        return element;
    }

    public Element aaa(Document document, nir nir2) {
        return this.aaa(document, nir2, "SFQuaternion");
    }

    public Element aaa(Document document, nir nir2, String string) {
        Element element = document.createElement(string);
        Element element2 = document.createElement("SFQuaternion");
        element2.setAttribute("X", Float.toString(nir2.x));
        element2.setAttribute("Y", Float.toString(nir2.y));
        element2.setAttribute("Z", Float.toString(nir2.z));
        element2.setAttribute("W", Float.toString(nir2.btms));
        element.appendChild(element2);
        return element;
    }
}

