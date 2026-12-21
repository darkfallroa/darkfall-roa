// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;

public class lrr {
    private static final boolean benv = false;
    private static Transformer benw = null;

    protected lrr() {
    }

    private static void qni() {
        if (benw == null) {
            try {
                benw = TransformerFactory.newInstance().newTransformer();
            }
            catch (TransformerConfigurationException transformerConfigurationException) {
                transformerConfigurationException.printStackTrace();
                assert (false);
                return;
            }
        }
        benw.setOutputProperty("indent", "yes");
        benw.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        benw.setOutputProperty("encoding", "UTF-8");
        benw.setOutputProperty("omit-xml-declaration", "no");
    }

    public static boolean aaa(Document document, OutputStream outputStream) {
        if (benw == null) {
            lrr.qni();
        }
        lrr.qni();
        DOMSource dOMSource = new DOMSource(document);
        StreamResult streamResult = new StreamResult(outputStream);
        try {
            benw.transform(dOMSource, streamResult);
            benw.reset();
            outputStream.flush();
            return true;
        }
        catch (TransformerException transformerException) {
            benw.reset();
            nhv.aav(5, "SFXMLFileWriter", "writeToStream: Transformer Exception = " + String.valueOf(transformerException));
            return false;
        }
        catch (IOException iOException) {
            nhv.aav(5, "SFXMLFileWriter", "writeToStream: IO Exception = " + String.valueOf(iOException));
            return false;
        }
    }

    public static void aaa(Document document, String string) {
        lrr.aaa(document, string, false);
    }

    public static void aaa(Document document, String string, boolean bl) {
        lrr.aaa(document, new lqo(string), bl);
    }

    public static String aac(Document document) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (lrr.aaa(document, byteArrayOutputStream)) {
            return new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
        }
        return null;
    }

    public static boolean aaa(Document document, lqo lqo2) {
        return lrr.aaa(document, lqo2, false);
    }

    public static boolean aab(Document document, lqo lqo2) {
        return lrr.aaa(document, lqo2, false);
    }

    private static boolean aaa(Document document, lqo lqo2, boolean bl) {
        String string = lqo2.getParent();
        String string2 = lqo2.getName().toLowerCase();
        string2 = lrr.bfz(string2);
        if (string == null) {
            nhv.aav(5, "SFXMLFileWriter", "writeNodeToFile() Can't write node to tile. [" + String.valueOf(lqo2) + "] is NULL parentdir!");
        }
        lqo2 = new lqo(string + "/" + string2);
        if (bl) {
            lrr.aao(lqo2);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(lqo2);
            boolean bl2 = lrr.aaa(document, fileOutputStream);
            fileOutputStream.close();
            return bl2;
        }
        catch (IOException iOException) {
            nhv.aav(5, "SFXMLFileWriter", "writeNodeToFile() : IO Exception = " + String.valueOf(iOException));
            return false;
        }
    }

    private static lqo aao(lqo lqo2) {
        lqo lqo3 = null;
        if (lqo2.exists()) {
            boolean bl;
            String string = lqo2.getParent();
            String string2 = lqo2.getName();
            Object object = string + "/wb-backup/";
            lqo lqo4 = new lqo((String)object);
            if (!lqo4.exists() && !(bl = lqo4.mkdir())) {
                nhv.aav(5, "spenefett.io.xml.SFXMLFileWriter", "backupTheOldFile() : Could not make backup directory [" + String.valueOf(lqo4) + "] !");
                object = string;
            }
            lqo lqo5 = new lqo((String)object + string2);
            lqo3 = lqo2;
            while (lqo3.exists()) {
                lqo3 = new lqo(lqo5.getAbsolutePath() + "." + Long.toString(System.currentTimeMillis()));
            }
            boolean bl2 = lqo2.renameTo(lqo3);
            if (!bl2) {
                nhv.aav(5, "spenefett.io.xml.SFXMLFileWriter", "backupTheOldFile() : Could not rename SFFile: [" + String.valueOf(lqo2) + "] to [" + String.valueOf(lqo3) + "]");
            }
        }
        return lqo3;
    }

    private static String bfz(String object) {
        int n = ((String)object).lastIndexOf(".");
        if (n != -1) {
            if (!((String)object).substring(n).equalsIgnoreCase(".xml")) {
                object = (String)object + ".xml";
            }
        } else {
            object = (String)object + ".xml";
        }
        return object;
    }
}

