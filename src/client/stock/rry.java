// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition;
import spenefett.util.SFDarkfallConfig;

public class rry {
    public static final String cqmn = "SFTriggerVolumeWriter";

    private rry() {
    }

    public static void aaa(Element element, SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        element.setAttribute("Name", sFTriggerVolumeDefinition.Name);
        element.setAttribute("Shape", sFTriggerVolumeDefinition.cqlc.name());
        element.setAttribute("X", rry.bfy(sFTriggerVolumeDefinition.Position.x));
        element.setAttribute("Y", rry.bfy(sFTriggerVolumeDefinition.Position.y));
        element.setAttribute("Z", rry.bfy(sFTriggerVolumeDefinition.Position.z));
        element.removeAttribute("Radius");
        element.removeAttribute("HalfWidth");
        element.removeAttribute("HalfHeight");
        element.removeAttribute("HalfDepth");
        element.removeAttribute("RotationX");
        element.removeAttribute("RotationY");
        element.removeAttribute("RotationZ");
        switch (sFTriggerVolumeDefinition.cqlc) {
            case SPHERE: {
                element.setAttribute("Radius", rry.bfy(sFTriggerVolumeDefinition.Radius));
                break;
            }
            case CYLINDER: {
                element.setAttribute("Radius", rry.bfy(sFTriggerVolumeDefinition.Radius));
                element.setAttribute("HalfHeight", rry.bfy(sFTriggerVolumeDefinition.cqld));
                rry.aab(element, sFTriggerVolumeDefinition);
                break;
            }
            case BOX: {
                element.setAttribute("HalfWidth", rry.bfy(sFTriggerVolumeDefinition.cqfx));
                element.setAttribute("HalfHeight", rry.bfy(sFTriggerVolumeDefinition.cqld));
                element.setAttribute("HalfDepth", rry.bfy(sFTriggerVolumeDefinition.cqle));
                rry.aab(element, sFTriggerVolumeDefinition);
                break;
            }
        }
        element.setAttribute("Cooldown", rry.bfy(sFTriggerVolumeDefinition.cqlf));
        if (!sFTriggerVolumeDefinition.Enabled) {
            element.setAttribute("Enabled", "false");
        } else {
            element.removeAttribute("Enabled");
        }
    }

    private static void aab(Element element, SFTriggerVolumeDefinition sFTriggerVolumeDefinition) {
        if (!sFTriggerVolumeDefinition.xqn()) {
            return;
        }
        if (Math.abs(sFTriggerVolumeDefinition.Rotation.x) > 1.0E-4f) {
            element.setAttribute("RotationX", rry.bfy((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.x)));
        }
        if (Math.abs(sFTriggerVolumeDefinition.Rotation.y) > 1.0E-4f) {
            element.setAttribute("RotationY", rry.bfy((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.y)));
        }
        if (Math.abs(sFTriggerVolumeDefinition.Rotation.z) > 1.0E-4f) {
            element.setAttribute("RotationZ", rry.bfy((float)Math.toDegrees(sFTriggerVolumeDefinition.Rotation.z)));
        }
    }

    public static String aix(List list) {
        Object object;
        Object object22;
        if (list == null || list.isEmpty()) {
            return "No trigger volumes in the loaded object spaces - nothing written.";
        }
        String string = "xml-files/server/triggervolume/triggervolumes.xml";
        Document document = null;
        try {
            document = lrq.bfw("xml-files/server/triggervolume/triggervolumes.xml");
        }
        catch (acf acf2) {
            nhv.aav(3, cqmn, "mergeAndWrite() No existing xml-files/server/triggervolume/triggervolumes.xml, creating one");
        }
        if (document == null) {
            return "Could not read xml-files/server/triggervolume/triggervolumes.xml - create it first, then write from here.";
        }
        Element element = document.getDocumentElement();
        if (element == null) {
            return "Could not read the root element of xml-files/server/triggervolume/triggervolumes.xml";
        }
        int n = 0;
        int n2 = 0;
        for (Object object22 : list) {
            if (((SFTriggerVolumeDefinition)object22).Name == null || ((SFTriggerVolumeDefinition)object22).Name.trim().isEmpty()) {
                nhv.aav(5, cqmn, "mergeAndWrite() Skipping a volume with no name");
                continue;
            }
            object = rry.aba(document, ((SFTriggerVolumeDefinition)object22).Name);
            if (object != null) {
                rry.aaa((Element)object, (SFTriggerVolumeDefinition)object22);
                ++n;
                continue;
            }
            object = document.createElement("TriggerVolume");
            rry.aaa((Element)object, (SFTriggerVolumeDefinition)object22);
            element.appendChild((Node)object);
            ++n2;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/triggervolume/triggervolumes.xml").qlw();
        object22 = rry.acz(lqo2);
        rry.anb(document.getDocumentElement());
        if (!lrr.aab(document, lqo2)) {
            return "FAILED to write " + lqo2.getPath();
        }
        object = new StringBuilder();
        ((StringBuilder)object).append("Wrote ").append(lqo2.getPath()).append(" - ").append(n).append(" updated, ").append(n2).append(" added.");
        if (object22 != null) {
            ((StringBuilder)object).append(" Previous version kept as ").append((String)object22).append('.');
        }
        if (n2 > 0) {
            ((StringBuilder)object).append(" A new volume has no conditions or actions yet and will be skipped at load until you add them here.");
        }
        ((StringBuilder)object).append(" Restart gamelogic to pick it up.");
        nhv.aav(3, cqmn, "mergeAndWrite() " + String.valueOf(object));
        return ((StringBuilder)object).toString();
    }

    private static Element aba(Document document, String string) {
        NodeList nodeList = document.getElementsByTagName("TriggerVolume");
        for (int i = 0; i < nodeList.getLength(); ++i) {
            String string2;
            Node node = nodeList.item(i);
            if (!(node instanceof Element) || (string2 = ((Element)node).getAttribute("Name")) == null || !string2.trim().equalsIgnoreCase(string.trim())) continue;
            return (Element)node;
        }
        return null;
    }

    private static String acz(lqo lqo2) {
        if (!lqo2.exists()) {
            return null;
        }
        String string = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        File file = new File(lqo2.getPath() + ".bak-wb" + string);
        try {
            Files.copy(new File(lqo2.getPath()).toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
            return file.getName();
        }
        catch (IOException iOException) {
            nhv.aav(5, cqmn, "backup() Could not back up " + lqo2.getPath() + ": " + String.valueOf(iOException));
            return null;
        }
    }

    private static void anb(Node node) {
        if (node == null) {
            return;
        }
        NodeList nodeList = node.getChildNodes();
        for (int i = nodeList.getLength() - 1; i >= 0; --i) {
            Node node2 = nodeList.item(i);
            if (node2.getNodeType() == 3) {
                String string = node2.getNodeValue();
                if (string != null && !string.trim().isEmpty()) continue;
                node.removeChild(node2);
                continue;
            }
            rry.anb(node2);
        }
    }

    private static String bfy(float f) {
        if (f == (float)((long)f)) {
            return String.valueOf((long)f);
        }
        return String.valueOf((float)Math.round(f * 1000.0f) / 1000.0f);
    }
}

