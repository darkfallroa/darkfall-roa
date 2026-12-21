// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.util.SFPersistence;
import spenefett.util.SFPersistentStore$Direction;

public class fbp
extends dmn {
    protected static final djs Out = djs.esX;
    private lkq aOD = new lkq();

    public static boolean a(djv djv2, SFPersistentStore$Direction sFPersistentStore$Direction, String string, String string2, boolean bl2) {
        fbp fbp2 = new fbp();
        boolean bl3 = true;
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.INPUT) {
            bl3 &= fbp2.e(string, string2, true);
        }
        SFPersistence sFPersistence = fbp2.c(sFPersistentStore$Direction);
        if (bl2) {
            sFPersistence = new dol(sFPersistence);
        }
        djv2.persistentPersist(sFPersistence);
        if (sFPersistentStore$Direction == SFPersistentStore$Direction.OUTPUT) {
            bl3 &= fbp2.y(string, string2);
        }
        return bl3;
    }

    @Override
    protected SFPersistence d(SFPersistentStore$Direction sFPersistentStore$Direction) {
        switch (sFPersistentStore$Direction) {
            case INPUT: {
                return new aqe(this.aOD);
            }
            case OUTPUT: {
                return new lte(this.aOD);
            }
        }
        assert (false);
        return null;
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        if (sFPersistence instanceof aqe) {
            aqe aqe2 = (aqe)sFPersistence;
            this.aOD = (lkq)aqe2.aOD.arB();
            assert (this.aOD.arC() == aqe2.aOD.arC());
            return true;
        }
        if (sFPersistence.isWriting()) {
            fbp.a(sFPersistence, this.aOD);
            return false;
        }
        assert (false) : sFPersistence;
        return false;
    }

    public String toString() {
        return null;
    }

    private boolean e(String string, String string2, boolean bl2) {
        try {
            enq enq2 = new enq();
            enq2.a(string, string2, this.aOD);
            return true;
        }
        catch (Exception exception) {
            Out.j(bl2 ? 4 : 5, "loading '" + string + "' failed: " + exception.toString());
            this.y(string, string2);
            return false;
        }
    }

    public boolean y(String string, String string2) {
        try {
            Object object2;
            cuj cuj2 = new cuj();
            Document document = cuj2.ajB();
            hhc hhc2 = new hhc(0, 1, 0);
            Element element = cuj2.a(document, string2, hhc2);
            document.appendChild(element);
            for (Object object2 : this.aOD) {
                this.a((lkq)object2, element, document);
            }
            object2 = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream((OutputStream)object2);
            if (!gbw.a(document, printStream)) {
                throw new iyg("Error writing " + string);
            }
            printStream.flush();
            ((OutputStream)object2).flush();
            Object object3 = ((ByteArrayOutputStream)object2).toByteArray();
            object2 = cze.ams();
            if (!((cze)object2).writeConfigurationFile(string, false, (byte[])object3)) {
                throw new iyg("Error writing " + string);
            }
        }
        catch (Exception exception) {
            return false;
        }
        return true;
    }

    private void a(lkq lkq2, Node node, Document document) {
        assert (eoq.ij(lkq2.bD));
        if (lkq2.isLeaf()) {
            return;
        }
        Element element = document.createElement(lkq2.bD);
        node.appendChild(element);
        if (lkq2.size() == 1 && ((lkq)lkq2.get(0)).isLeaf()) {
            Attr attr = document.createAttribute("Value");
            attr.setNodeValue(((lkq)lkq2.get((int)0)).bD);
            element.setAttributeNode(attr);
        } else {
            for (lkq lkq3 : lkq2) {
                this.a(lkq3, element, document);
            }
        }
    }

    private static void a(SFPersistence sFPersistence, lkq lkq2) {
        for (lkq lkq3 : lkq2) {
            Object object;
            if (lkq3.size() == 1 && ((lkq)lkq3.get(0)).size() == 0) {
                object = (lkq)lkq3.get(0);
                String string = ((lkq)object).bD;
                String string2 = sFPersistence.persist(lkq3.bD, string);
                assert (string2.equals(string));
                continue;
            }
            object = sFPersistence.newScope(lkq3.bD);
            fbp.a((SFPersistence)object, lkq3);
        }
    }
}

