// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Iterator;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore;
import spenefett.util.SFPersistentStore$Direction;

public class nie
extends SFPersistentStore {
    protected static final nhy btjy = nhy.btjl;
    static final boolean btjz = false;
    static final boolean btka = false;
    static final boolean btkb = false;
    private boolean btkc = true;
    private nkg btjq = new nkg();

    public static nie aaa(nie nie2, boolean bl, boolean bl2, boolean bl3) {
        for (int i = 0; i < nie2.btjq.size(); ++i) {
            Object object;
            nkg nkg2;
            String string;
            nkg nkg3;
            int n;
            nkg nkg4 = (nkg)nie2.btjq.get(i);
            String string2 = nkg4.btxs;
            if (string2.contains("WindowFactories_Dynamic")) {
                for (n = 0; n < nkg4.size(); ++n) {
                    nkg3 = (nkg)nkg4.get(n);
                    if (nkg3 == null || !(string = nkg3.btxs).contains("Entry") || (nkg2 = nie.aaa(nkg3, "NameOfRoot")) == null) continue;
                    object = ((nkg)nkg2.get((int)0)).btxs;
                    if (bl && ((String)object).equals("Bank")) {
                        nkg3.clear();
                    }
                    if (bl2 && ((String)object).equals("Clan Vault Root")) {
                        nkg3.clear();
                    }
                    if (!((String)object).equals("Trading_Own") && !((String)object).equals("Trading_Other")) continue;
                    nkg3.clear();
                }
            }
            if (!string2.contains("Chat")) continue;
            for (n = 0; n < nkg4.size(); ++n) {
                nkg3 = (nkg)nkg4.get(n);
                if (nkg3 == null) continue;
                string = nkg3.btxs;
                if (string.contains("View") && !string.contains("ViewCount")) {
                    nkg2 = (nkg)nie.aaa(nkg3, "Attached").get(0);
                    if (nkg2 == null) continue;
                    object = nkg2.btxs;
                    if (!((String)object).toLowerCase().equals("true")) {
                        nkg3.clear();
                    }
                }
                if (string.contains("Window") && !string.contains("WindowCount")) {
                    nkg2 = (nkg)nie.aaa(nkg3, "Editor").get(0);
                    if (nkg2 == null || (object = (nkg)nie.aaa(nkg3, "Visible").get(0)) == null) continue;
                    String string3 = ((nkg)object).btxs;
                    if (!string3.toLowerCase().equals("true")) {
                        nkg2.clear();
                        nkg nkg5 = new nkg("Length");
                        nkg5.add(0, new nkg("0"));
                        nkg2.add(0, new nkg());
                    }
                }
                if (!bl3 || !string.contains("History")) continue;
                nkg3.clear();
                nkg2 = new nkg("Length");
                nkg2.add(0, new nkg("0"));
                nkg3.add(0, new nkg());
            }
        }
        return nie2;
    }

    public static nkg aaa(nkg nkg2, String string) {
        for (int i = 0; i < nkg2.size(); ++i) {
            nkg nkg3 = (nkg)nkg2.get(i);
            if (!nkg3.btxs.contains(string)) continue;
            return nkg3;
        }
        return null;
    }

    public static boolean aaa(ndu ndu2, SFPersistentStore$Direction sFPersistentStore$Direction, String string, String string2, boolean bl) {
        nie nie2 = new nie();
        boolean bl2 = true;
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT) {
            bl2 &= nie2.aaj(string, string2, true);
        }
        SFPersistence sFPersistence = nie2.aae(sFPersistentStore$Direction);
        if (bl) {
            sFPersistence = new nib(sFPersistence);
        }
        ndu2.persistentPersist(sFPersistence);
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.OUTPUT) {
            if (string.equals("gui_persistence.xml")) {
                nie2 = nie.aaa(nie2, false, false, false);
            }
            bl2 &= nie2.ada(string, string2);
        }
        return bl2;
    }

    public static boolean aab(ndu ndu2, SFPersistentStore$Direction sFPersistentStore$Direction, String string, String string2, boolean bl) {
        nie nie2 = new nie();
        boolean bl2 = true;
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT) {
            bl2 &= nie2.abi(string, true);
        }
        SFPersistence sFPersistence = nie2.aae(sFPersistentStore$Direction);
        if (bl) {
            sFPersistence = new nib(sFPersistence);
        }
        ndu2.persistentPersist(sFPersistence);
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.OUTPUT) {
            bl2 &= nie2.aee(string, string2);
        }
        return bl2;
    }

    public void csa(String string) {
        Iterator iterator = this.btjq.iterator();
        while (iterator.hasNext()) {
            if (!string.equals(((nkg)iterator.next()).btxs)) continue;
            iterator.remove();
        }
    }

    @Override
    public SFPersistence aaf(SFPersistentStore$Direction sFPersistentStore$Direction) {
        switch (sFPersistentStore$Direction) {
            case INPUT: {
                return new nic(this.btjq);
            }
            case OUTPUT: {
                return new nid(this.btjq);
            }
        }
        assert (false);
        return null;
    }

    @Override
    public boolean aac(SFPersistence sFPersistence) {
        if (sFPersistence instanceof nic) {
            nic nic2 = (nic)sFPersistence;
            this.btjq = (nkg)nic2.btjq.slm();
            assert (this.btjq.sln() == nic2.btjq.sln());
            return true;
        }
        if (sFPersistence.isWriting()) {
            nie.aaa(sFPersistence, this.btjq);
            return false;
        }
        assert (false) : sFPersistence;
        return false;
    }

    public String toString() {
        return null;
    }

    private boolean aaj(String string, String string2, boolean bl) {
        lrt lrt2 = new lrt();
        try {
            if (string2.equals("GuiPersistence")) {
                lrt2.aaa(string, this.btjq);
            } else {
                lrt2.aaa(string, string2, this.btjq);
            }
            return true;
        }
        catch (Exception exception) {
            btjy.acc(bl ? 4 : 5, "loading '" + string + "' failed: " + exception.toString());
            if (nie.brv(string)) {
                btjy.acc(5, "REPLACE DEFAULTS SUCCESS: " + string);
                if (this.btkc) {
                    this.btkc = false;
                    this.aaj(string, string2, bl);
                }
                return true;
            }
            return false;
        }
    }

    public boolean ada(String string, String string2) {
        try {
            Object object2;
            lrs lrs2 = new lrs();
            Document document = lrs2.qnj();
            nmk nmk2 = new nmk(0, 1, 0);
            Element element = lrs2.aaa(document, string2, nmk2);
            document.appendChild(element);
            for (Object object2 : this.btjq) {
                this.aaa((nkg)object2, element, document);
            }
            object2 = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream((OutputStream)object2);
            if (!lrr.aaa(document, printStream)) {
                throw new acf("Error writing " + string);
            }
            printStream.flush();
            ((OutputStream)object2).flush();
            Object object3 = ((ByteArrayOutputStream)object2).toByteArray();
            object2 = nsf.sum();
            if (!((nsf)object2).writeConfigurationFile(string, false, (byte[])object3)) {
                throw new acf("Error writing " + string);
            }
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public boolean aee(String string, String string2) {
        try {
            Object object2;
            lrs lrs2 = new lrs();
            Document document = lrs2.qnj();
            nmk nmk2 = new nmk(0, 1, 0);
            Element element = lrs2.aaa(document, string2, nmk2);
            document.appendChild(element);
            for (Object object2 : this.btjq) {
                this.aaa((nkg)object2, element, document);
            }
            object2 = new ByteArrayOutputStream();
            Object object3 = new PrintStream((OutputStream)object2);
            if (!lrr.aaa(document, (OutputStream)object3)) {
                throw new acf("Error writing " + string);
            }
            ((PrintStream)object3).flush();
            ((OutputStream)object2).flush();
            Object object4 = ((ByteArrayOutputStream)object2).toByteArray();
            object2 = new File(string);
            object3 = ((File)object2).getParentFile();
            if (object3 != null && !((File)object3).exists()) {
                ((File)object3).mkdirs();
            }
            try (FileOutputStream fileOutputStream = new FileOutputStream((File)object2);){
                fileOutputStream.write((byte[])object4);
            }
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    public boolean abi(String string, boolean bl) {
        lrt lrt2 = new lrt();
        try {
            lrt2.aab(string, this.btjq);
            return true;
        }
        catch (Exception exception) {
            btjy.acc(bl ? 4 : 5, "loadAbsolute('" + string + "') failed: " + exception.toString());
            if (this.cgl(string)) {
                return true;
            }
            return bl;
        }
    }

    private boolean cgl(String string) {
        try {
            int n = Math.max(string.lastIndexOf(47), string.lastIndexOf(92));
            String string2 = n < 0 ? string : string.substring(n + 1);
            byte[] byArray = nsf.sum().readFile(SFDarkfallConfig.bptz + string2);
            if (byArray == null || byArray.length == 0) {
                return false;
            }
            new lrt().aaa(byArray, this.btjq);
            return true;
        }
        catch (Exception exception) {
            return false;
        }
    }

    public static boolean brv(String string) {
        try {
            nsf nsf2 = nsf.sum();
            String string2 = SFDarkfallConfig.bptz + string;
            nhv.aav(5, "SFPersistentStoreUsingTreeOfTextNode", "Filename: " + string2);
            byte[] byArray = nsf2.readFile(string2);
            if (!nsf2.writeConfigurationFile(string, false, byArray)) {
                throw new acf("Error writing default file " + string + " File Data: " + byArray.toString());
            }
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private void aaa(nkg nkg2, Node node, Document document) {
        Element element;
        assert (nle.btf(nkg2.btxs));
        if (nkg2.slo()) {
            return;
        }
        try {
            if (nkg2.btxs == null) {
                throw new DOMException(5, "null element name");
            }
            element = document.createElement(nkg2.btxs);
        }
        catch (DOMException dOMException) {
            btjy.brs("not a legal XML element name, skipping this branch: '" + nkg2.btxs + "'");
            return;
        }
        node.appendChild(element);
        if (nkg2.size() == 1 && ((nkg)nkg2.get(0)).slo()) {
            Attr attr = document.createAttribute("Value");
            attr.setNodeValue(((nkg)nkg2.get((int)0)).btxs);
            element.setAttributeNode(attr);
        } else {
            for (nkg nkg3 : nkg2) {
                this.aaa(nkg3, element, document);
            }
        }
    }

    private static void aaa(SFPersistence sFPersistence, nkg nkg2) {
        for (nkg nkg3 : nkg2) {
            Object object;
            if (nkg3.size() == 1 && ((nkg)nkg3.get(0)).size() == 0) {
                object = (nkg)nkg3.get(0);
                String string = ((nkg)object).btxs;
                String string2 = sFPersistence.persist(nkg3.btxs, string);
                assert (string2.equals(string));
                continue;
            }
            object = sFPersistence.newScope(nkg3.btxs);
            nie.aaa((SFPersistence)object, nkg3);
        }
    }
}

