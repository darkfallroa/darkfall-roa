// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class aex {
    private final cuj bB = new cuj();

    public Element a(Document document, dsy dsy2) {
        switch (dsy2.getDataType()) {
            case 0: {
                return this.a(document, (exf)dsy2);
            }
            case 1: {
                return this.a(document, (bee)dsy2);
            }
            case 2: {
                return this.a(document, (efr)dsy2);
            }
            case 3: {
                return this.a(document, (biu)dsy2);
            }
            case 4: {
                return this.a(document, (jeh)dsy2);
            }
            case 5: {
                return this.a(document, (bkh)dsy2);
            }
            case 6: {
                return this.a(document, (avv)dsy2);
            }
            case 7: {
                return this.a(document, (eme)dsy2);
            }
        }
        return null;
    }

    public Element a(Document document, dsy dsy2, gcu gcu2) {
        switch (dsy2.getDataType()) {
            case 2: {
                return this.a(document, (efr)dsy2, gcu2);
            }
        }
        return this.a(document, dsy2);
    }

    public Element a(Document document, int n2) {
        return this.bB.a(document, nc.bg(n2), "SFAttributeName");
    }

    public Element a(Document document, int n2, String string) {
        return this.bB.a(document, nc.bg(n2), string);
    }

    private Element a(Document document, exf exf2) {
        Element element = document.createElement("SFBooleanAttribute");
        element.appendChild(this.a(document, exf2.getType()));
        element.appendChild(this.bB.a(document, exf2.getBooleanValue(), "SFValue"));
        return element;
    }

    private Element a(Document document, bee bee2) {
        Element element = document.createElement("SFEnchantmentAttribute");
        element.appendChild(this.a(document, bee2.getType()));
        element.appendChild(this.bB.a(document, bee2.getEnchantmentName(), "SFEnchantmentName"));
        element.appendChild(this.bB.a(document, bee2.Kf(), "SFEnchantmentStrength"));
        return element;
    }

    private Element a(Document document, efr efr2) {
        Element element = document.createElement("SFFloatAttribute");
        element.appendChild(this.a(document, efr2.getType()));
        element.appendChild(this.bB.a(document, efr2.OX(), "SFValue"));
        return element;
    }

    private Element a(Document document, efr efr2, gcu gcu2) {
        Element element = document.createElement("SFFloatAttribute");
        element.appendChild(this.a(document, efr2.getType()));
        if (nc.bl(efr2.getType())) {
            bka bka2 = (bka)efr2;
            element.appendChild(this.bB.a(document, bka2.aBS(), "SFValue"));
            int n2 = nc.k(efr2.getType(), 4);
            efr efr3 = gcu2.aup().jt(n2);
            element.appendChild(this.bB.a(document, efr3.OX(), "SFMaxMaxValue"));
            n2 = nc.k(efr2.getType(), 2);
            efr3 = gcu2.aup().jt(n2);
            element.appendChild(this.bB.a(document, ((bka)efr3).aBS(), "SFMaxValue"));
            n2 = nc.k(efr2.getType(), 1);
            efr3 = gcu2.aup().jt(n2);
            element.appendChild(this.bB.a(document, efr3.OX(), "SFMinValue"));
        } else {
            element.appendChild(this.bB.a(document, efr2.OX(), "SFValue"));
        }
        return element;
    }

    private Element a(Document document, jeh jeh2) {
        Element element = document.createElement("SFGUIDAttribute");
        element.appendChild(this.a(document, jeh2.getType()));
        if (jeh2.bOW() != null) {
            element.appendChild(this.bB.a(document, jeh2.bOW().toString(), "SFValue"));
        } else {
            element.appendChild(this.bB.a(document, "NULL", "SFValue"));
        }
        return element;
    }

    private Element a(Document document, biu biu2) {
        Element element = document.createElement("SFIntegerAttribute");
        element.appendChild(this.a(document, biu2.getType()));
        element.appendChild(this.bB.c(document, biu2.NS(), "SFValue"));
        return element;
    }

    private Element a(Document document, bkh bkh2) {
        Element element = document.createElement("SFPositionalInfoAttribute");
        element.appendChild(this.a(document, bkh2.getType()));
        return element;
    }

    private Element a(Document document, eme eme2) {
        Element element = document.createElement("SFStringAttribute");
        element.appendChild(this.a(document, eme2.getType()));
        if (eme2.getStringValue() != null) {
            element.appendChild(this.bB.a(document, eme2.getStringValue(), "SFValue"));
        } else {
            element.appendChild(this.bB.a(document, "NULL", "SFValue"));
        }
        return element;
    }

    private Element a(Document document, avv avv2) {
        if (avv2.FD() == null) {
            // empty if block
        }
        Element element = document.createElement("SFVector3Attribute");
        element.appendChild(this.a(document, avv2.getType()));
        if (avv2.FD() != null) {
            element.appendChild(this.bB.a(document, avv2.FD(), "SFValue"));
        } else {
            element.appendChild(this.bB.a(document, "NULL", "SFVector3"));
        }
        return element;
    }
}

