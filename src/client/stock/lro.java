// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Stack;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class lro
extends DefaultHandler {
    private nkg beno;
    private nkg benp;
    private Stack benq = new Stack();
    private Stack benr = new Stack();

    protected lro(nkg nkg2) {
        this.beno = nkg2;
        this.benp = nkg2;
    }

    @Override
    public void startElement(String string, String string2, String string3, Attributes attributes) {
        this.benq.push(string3);
        if (string3 == null) {
            return;
        }
        if (string3.equals("GuiPersistence")) {
            return;
        }
        if (string3.equals("VersionInformation")) {
            return;
        }
        nkg nkg2 = new nkg(string3);
        if (this.benr.isEmpty()) {
            this.beno.add(nkg2);
        } else if (string3.equals("Chat") || string3.equals("WindowFactories_Predefined") || string3.equals("FramelessWindowFactories_Predefined") || string3.equals("WindowFactories_Dynamic") || string3.equals("PinnedSkills")) {
            this.benp.add(nkg2);
        } else {
            this.beno = (nkg)this.benr.peek();
            this.beno.add(nkg2);
        }
        this.benr.push(nkg2);
        this.aaa(attributes);
    }

    @Override
    public void endElement(String string, String string2, String string3) {
        this.benq.pop();
        if (string3 == null) {
            return;
        }
        if (string3.equals("GuiPersistence")) {
            this.benr.clear();
            return;
        }
        if (string3.equals("VersionInformation")) {
            return;
        }
        if (string3.equals("GuiOptions")) {
            return;
        }
        if (!this.benr.isEmpty()) {
            this.benr.pop();
        }
        if (this.benr.isEmpty()) {
            this.beno = this.benp;
        }
    }

    @Override
    public void characters(char[] cArray, int n, int n2) {
        String string = new String(cArray, n, n2).trim();
        if (string.length() == 0) {
            return;
        }
    }

    private void aaa(Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); ++i) {
            nkg nkg2;
            nkg nkg3;
            String string = attributes.getQName(i);
            String string2 = attributes.getValue(i);
            if (string.equals("Value") && attributes.getLength() == 1) {
                nkg3 = new nkg(string2);
                if (this.benr.isEmpty()) continue;
                nkg2 = (nkg)this.benr.peek();
                nkg2.add(nkg3);
                continue;
            }
            nkg3 = new nkg(string);
            nkg2 = new nkg(string2);
            nkg nkg4 = (nkg)this.benr.peek();
            if (nkg4 == null) continue;
            nkg4.add(nkg3);
            nkg4.add(nkg2);
        }
    }
}

