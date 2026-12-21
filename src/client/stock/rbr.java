// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import spenefett.input.gamelogic.camera.SFCameraKeyframePath;
import spenefett.input.gamelogic.camera.SFCameraKeyframePath$Easing;
import spenefett.util.SFVector3;

public class rbr {
    public static final String ckxl = "camera_paths";
    public static final String ckxm = "DirectorCameraPath";
    public static final String ckxn = "Key";
    private static final Pattern ckxo = Pattern.compile("[A-Za-z0-9_\\-]{1,64}");

    public static File wcz() {
        String string = System.getenv("APPDATA");
        if (string != null && !string.isEmpty()) {
            return new File(string, "DarkfallRoA");
        }
        return new File(".");
    }

    public static File aab(File file, String string) {
        if (string == null || !ckxo.matcher(string).matches()) {
            return null;
        }
        return new File(new File(file, ckxl), string + ".xml");
    }

    public static List aaj(File file) {
        ArrayList arrayList = ner.rzj();
        File[] fileArray = new File(file, ckxl).listFiles();
        if (fileArray == null) {
            return arrayList;
        }
        for (File file2 : fileArray) {
            String string;
            String string2 = file2.getName();
            if (!file2.isFile() || !string2.endsWith(".xml") || !ckxo.matcher(string = string2.substring(0, string2.length() - 4)).matches()) continue;
            arrayList.add(string);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void aaa(SFCameraKeyframePath sFCameraKeyframePath, File file) {
        try {
            Object object;
            Object object2;
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            Element element = document.createElement(ckxm);
            element.setAttribute("Version", "1");
            element.setAttribute("Duration", Float.toString(sFCameraKeyframePath.getDuration()));
            element.setAttribute("Ease", sFCameraKeyframePath.wcu().name().toLowerCase());
            element.setAttribute("Loop", Boolean.toString(sFCameraKeyframePath.lhl()));
            document.appendChild(element);
            for (int i = 0; i < sFCameraKeyframePath.size(); ++i) {
                object2 = sFCameraKeyframePath.eru(i);
                object = document.createElement(ckxn);
                object.setAttribute("X", Float.toString(((rbq)object2).ckws.x));
                object.setAttribute("Y", Float.toString(((rbq)object2).ckws.y));
                object.setAttribute("Z", Float.toString(((rbq)object2).ckws.z));
                object.setAttribute("QX", Float.toString(((rbq)object2).ckwt.getX()));
                object.setAttribute("QY", Float.toString(((rbq)object2).ckwt.getY()));
                object.setAttribute("QZ", Float.toString(((rbq)object2).ckwt.getZ()));
                object.setAttribute("QW", Float.toString(((rbq)object2).ckwt.qan()));
                object.setAttribute("Fov", Float.toString(((rbq)object2).ckwu));
                object.setAttribute("Hold", Float.toString(((rbq)object2).ckwv));
                element.appendChild((Node)object);
            }
            File file2 = file.getParentFile();
            if (file2 != null && !file2.isDirectory() && !file2.mkdirs()) {
                throw new IOException("could not create " + String.valueOf(file2));
            }
            object2 = TransformerFactory.newInstance().newTransformer();
            ((Transformer)object2).setOutputProperty("indent", "yes");
            object = new FileOutputStream(file);
            try {
                ((Transformer)object2).transform(new DOMSource(document), new StreamResult((OutputStream)object));
            }
            finally {
                ((OutputStream)object).close();
            }
        }
        catch (IOException iOException) {
            throw iOException;
        }
        catch (Exception exception) {
            throw new IOException("could not write " + String.valueOf(file) + ": " + exception.getMessage(), exception);
        }
    }

    public static SFCameraKeyframePath aak(File file) {
        if (file == null || !file.isFile()) {
            throw new IOException("no such file: " + String.valueOf(file));
        }
        try {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file);
            Element element = document.getDocumentElement();
            if (element == null || !ckxm.equals(element.getTagName())) {
                throw new IOException("not a DirectorCameraPath file: " + String.valueOf(file));
            }
            SFCameraKeyframePath sFCameraKeyframePath = new SFCameraKeyframePath();
            sFCameraKeyframePath.setDuration(rbr.aeq(element.getAttribute("Duration"), "Duration"));
            String string = element.getAttribute("Ease");
            sFCameraKeyframePath.aaa("linear".equalsIgnoreCase(string) ? SFCameraKeyframePath$Easing.LINEAR : SFCameraKeyframePath$Easing.SMOOTH);
            sFCameraKeyframePath.axr(Boolean.parseBoolean(element.getAttribute("Loop")));
            NodeList nodeList = element.getElementsByTagName(ckxn);
            for (int i = 0; i < nodeList.getLength(); ++i) {
                Element element2 = (Element)nodeList.item(i);
                SFVector3 sFVector3 = new SFVector3(rbr.aeq(element2.getAttribute("X"), "X"), rbr.aeq(element2.getAttribute("Y"), "Y"), rbr.aeq(element2.getAttribute("Z"), "Z"));
                nir nir2 = new nir(rbr.aeq(element2.getAttribute("QX"), "QX"), rbr.aeq(element2.getAttribute("QY"), "QY"), rbr.aeq(element2.getAttribute("QZ"), "QZ"), rbr.aeq(element2.getAttribute("QW"), "QW"));
                if (nir2.shk() < 1.0E-6f) {
                    throw new IOException("zero rotation in key " + i);
                }
                nir2.normalize();
                float f = rbr.aeq(element2.getAttribute("Fov"), "Fov");
                float f2 = element2.hasAttribute("Hold") ? rbr.aeq(element2.getAttribute("Hold"), "Hold") : 0.0f;
                sFCameraKeyframePath.aaa(new rbq(sFVector3, nir2, f, f2));
            }
            return sFCameraKeyframePath;
        }
        catch (IOException iOException) {
            throw iOException;
        }
        catch (Exception exception) {
            throw new IOException("could not read " + String.valueOf(file) + ": " + exception.getMessage(), exception);
        }
    }

    private static float aeq(String string, String string2) {
        float f;
        if (string == null || string.isEmpty()) {
            throw new IOException("missing " + string2);
        }
        try {
            f = Float.parseFloat(string);
        }
        catch (NumberFormatException numberFormatException) {
            throw new IOException("bad number for " + string2 + ": " + string);
        }
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            throw new IOException("non-finite " + string2);
        }
        return f;
    }
}

