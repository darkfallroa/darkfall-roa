// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fcv
implements Comparable {
    public static final int fWK = 1;
    public static final int fWL = 2;
    public static final int fWM = 3;
    public static final int fWN = 4;
    public static final int fWO = 5;
    public static final int fWP = 6;
    protected int Type = -1;
    private String Name = null;
    protected int fWQ = 0;
    protected String cIj = null;
    private hbe fWR = null;
    private hbe fWS = null;

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
        this.fWR = !this.Name.toLowerCase().startsWith("s_") ? new lns(this.Name) : new lns(this.Name.substring(2).replace('_', ' '));
    }

    public int aNa() {
        return this.fWQ;
    }

    public void sC(int n2) {
        this.fWQ = n2;
    }

    public String getDescription() {
        return this.cIj;
    }

    public hbe KR() {
        return this.fWS;
    }

    public void setDescription(String string) {
        this.cIj = string;
        this.fWS = new fsj(this.cIj);
    }

    public int compareTo(Object object) {
        if (object instanceof fcv) {
            fcv fcv2 = (fcv)object;
            if (this.fWQ < fcv2.aNa()) {
                return -1;
            }
            if (this.fWQ == fcv2.aNa()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFListItem! It's a " + object.getClass().getName();
        return -1;
    }

    public hbe KQ() {
        return this.fWR;
    }

    public String getTypeName() {
        if (this instanceof fdk) {
            return "ActionListItem";
        }
        if (this instanceof bei) {
            return "EffectListItem";
        }
        if (this instanceof kwd) {
            return "FunctionListItem";
        }
        if (this instanceof gdj) {
            return "ObjectListItem";
        }
        if (this instanceof cex) {
            return "ResourceListItem";
        }
        if (this instanceof big) {
            return "SkillListItem";
        }
        return "Undefined ListItem";
    }

    public String toString() {
        return this.getTypeName() + ": Name='" + this.Name + "' Type=" + this.Type + " ChildOrder=" + this.fWQ;
    }
}

