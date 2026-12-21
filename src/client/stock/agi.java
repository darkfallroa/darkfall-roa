// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class agi
extends afm {
    private String Value = "";
    private nlg czh = null;

    public agi() {
        super(7);
    }

    public String aqc() {
        return this.aqd();
    }

    private String aqd() {
        if (SFAttributeTypes.aem(this.Type) && this.czh == null && this.Value != null) {
            this.czh = new nmc(this.Value);
        }
        if (this.czh != null) {
            return this.czh.fjh();
        }
        return this.Value;
    }

    public void ach(String string) {
        if (nle.aaj(this.Value, string)) {
            return;
        }
        this.Value = string;
        this.czh = SFAttributeTypes.aem(this.Type) && this.Value != null ? new nmc(this.Value) : null;
        if (this.cap != null) {
            this.cap.aae(this);
        }
    }

    @Override
    public afm anj() {
        agi agi2 = new agi();
        this.aaa(agi2);
        return agi2;
    }

    @Override
    public afm ank() {
        return this.anj();
    }

    @Override
    public Object anl() {
        return this.aqd();
    }

    @Override
    public void aae(Object object) {
        if (object == null) {
            this.ach(null);
        } else if (object instanceof String) {
            this.ach((String)object);
        } else {
            nhv.aav(5, "SFStringAttribute", "setValue() Value is not a String, it is: " + object.getClass().getName());
        }
    }

    public String toString() {
        if (this.Value == null) {
            return "null";
        }
        return this.Value;
    }

    @Override
    protected void aaa(afm afm2) {
        super.aaa(afm2);
        agi agi2 = (agi)afm2;
        agi2.ach(this.Value);
    }

    @Override
    public final String ang() {
        return this.aqc();
    }

    @Override
    public final boolean acd(String string) {
        this.ach(string);
        return true;
    }
}

