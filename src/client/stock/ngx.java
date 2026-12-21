// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ngx
implements Comparable {
    public static final int bthb = 1;
    public static final int bthc = 2;
    public static final int bthd = 3;
    public static final int bthe = 4;
    public static final int bthf = 5;
    public static final int bthg = 6;
    protected int Type = -1;
    private String Name = null;
    private nlg DisplayName = null;
    protected int bthh = 0;
    private nlg bthi = null;
    private nlg DescriptionUtterance = null;

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
        this.bthi = new nmc(this.Name);
    }

    public String getDisplayName() {
        if (this.DisplayName != null) {
            return this.DisplayName.fjh();
        }
        return null;
    }

    public nlg fnw() {
        return this.DisplayName;
    }

    public void setDisplayName(String string) {
        this.DisplayName = new nmc(string);
    }

    public int sgd() {
        return this.bthh;
    }

    public void dxg(int n) {
        this.bthh = n;
    }

    public String getDescription() {
        return this.DescriptionUtterance.fjh();
    }

    public nlg getDescriptionUtterance() {
        return this.DescriptionUtterance;
    }

    public void abg(String string) {
        this.DescriptionUtterance = new nmc(string);
    }

    public int compareTo(Object object) {
        if (object instanceof ngx) {
            ngx ngx2 = (ngx)object;
            if (this.bthh < ngx2.sgd()) {
                return -1;
            }
            if (this.bthh == ngx2.sgd()) {
                return 0;
            }
            return 1;
        }
        assert (false) : "Object is not a SFListItem! It's a " + object.getClass().getName();
        return -1;
    }

    public nlg getNameUtterance() {
        return this.bthi;
    }

    public String getTypeName() {
        if (this instanceof ned) {
            return "ActionListItem";
        }
        if (this instanceof nfl) {
            return "EffectListItem";
        }
        if (this instanceof nfy) {
            return "FunctionListItem";
        }
        if (this instanceof nht) {
            return "ObjectListItem";
        }
        if (this instanceof njb) {
            return "ResourceListItem";
        }
        if (this instanceof njq) {
            return "SkillListItem";
        }
        return "Undefined ListItem";
    }

    public String toString() {
        return this.getTypeName() + ": Name='" + this.Name + "' Type=" + this.Type + " ChildOrder=" + this.bthh;
    }
}

