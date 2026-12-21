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

public class gbw {
    private static final boolean bX = false;
    private static Transformer hcW = null;

    protected gbw() {
    }

    private static void baF() {
        if (hcW == null) {
            try {
                hcW = TransformerFactory.newInstance().newTransformer();
            }
            catch (TransformerConfigurationException transformerConfigurationException) {
                transformerConfigurationException.printStackTrace();
                assert (false);
                return;
            }
        }
        hcW.setOutputProperty("indent", "yes");
        hcW.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
        hcW.setOutputProperty("encoding", "UTF-8");
        hcW.setOutputProperty("omit-xml-declaration", "no");
    }

    public static boolean a(Document document, OutputStream outputStream) {
        if (hcW == null) {
            gbw.baF();
        }
        gbw.baF();
        DOMSource dOMSource = new DOMSource(document);
        StreamResult streamResult = new StreamResult(outputStream);
        try {
            hcW.transform(dOMSource, streamResult);
            hcW.reset();
            outputStream.flush();
            return true;
        }
        catch (TransformerException transformerException) {
            hcW.reset();
            dkh.c(5, "SFXMLFileWriter", "writeToStream: Transformer Exception = " + transformerException);
            return false;
        }
        catch (IOException iOException) {
            dkh.c(5, "SFXMLFileWriter", "writeToStream: IO Exception = " + iOException);
            return false;
        }
    }

    public static void p(Document document, String string) {
        gbw.a(document, string, false);
    }

    public static void a(Document document, String string, boolean bl2) {
        gbw.a(document, new jtz(string), bl2);
    }

    public static String p(Document document) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (gbw.a(document, byteArrayOutputStream)) {
            return new String(byteArrayOutputStream.toByteArray(), Charset.forName("UTF-8"));
        }
        return null;
    }

    public static boolean b(Document document, jtz jtz2) {
        return gbw.a(document, jtz2, false);
    }

    public static boolean c(Document document, jtz jtz2) {
        return gbw.a(document, jtz2, false);
    }

    private static boolean a(Document document, jtz jtz2, boolean bl2) {
        String string = jtz2.getParent();
        String string2 = jtz2.getName().toLowerCase();
        string2 = gbw.kf(string2);
        if (string == null) {
            dkh.c(5, "SFXMLFileWriter", "writeNodeToFile() Can't write node to tile. [" + jtz2 + "] is NULL parentdir!");
        }
        jtz2 = new jtz(string + "/" + string2);
        if (bl2) {
            gbw.V(jtz2);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(jtz2);
            boolean bl3 = gbw.a(document, fileOutputStream);
            fileOutputStream.close();
            return bl3;
        }
        catch (IOException iOException) {
            dkh.c(5, "SFXMLFileWriter", "writeNodeToFile() : IO Exception = " + iOException);
            return false;
        }
    }

    private static jtz V(jtz jtz2) {
        jtz jtz3 = null;
        if (jtz2.exists()) {
            boolean bl2;
            String string = jtz2.getParent();
            String string2 = jtz2.getName();
            String string3 = string + "/" + "wb-backup/";
            jtz jtz4 = new jtz(string3);
            if (!jtz4.exists() && !(bl2 = jtz4.mkdir())) {
                dkh.c(5, "spenefett.io.xml.SFXMLFileWriter", "backupTheOldFile() : Could not make backup directory [" + jtz4 + "] !");
                string3 = string;
            }
            jtz jtz5 = new jtz(string3 + string2);
            jtz3 = jtz2;
            while (jtz3.exists()) {
                jtz3 = new jtz(jtz5.getAbsolutePath() + "." + Long.toString(System.currentTimeMillis()));
            }
            boolean bl3 = jtz2.renameTo(jtz3);
            if (!bl3) {
                dkh.c(5, "spenefett.io.xml.SFXMLFileWriter", "backupTheOldFile() : Could not rename SFFile: [" + jtz2 + "] to [" + jtz3 + "]");
            }
        }
        return jtz3;
    }

    private static String kf(String string) {
        int n2 = string.lastIndexOf(".");
        if (n2 != -1) {
            if (!string.substring(n2).equalsIgnoreCase(".xml")) {
                string = string + ".xml";
            }
        } else {
            string = string + ".xml";
        }
        return string;
    }
}

