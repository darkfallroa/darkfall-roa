// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class cyy
extends huy {
    private static final String ehQ = "^[a-zA-Z0-9_]+$";
    private String ehR;
    private String ehS;
    private String ehT;

    public cyy(Map map2) {
        super(map2);
    }

    public String getUserName() {
        if (this.ehR == null && this.bxX().containsKey(fin.iW("UserName"))) {
            this.ehR = (String)this.bxX().get(fin.iW("UserName"));
        }
        return this.gh(this.ehR);
    }

    public String amj() {
        if (this.ehS == null && this.bxX().containsKey(fin.iW("Password"))) {
            this.ehS = (String)this.bxX().get(fin.iW("Password"));
        }
        return this.ehS;
    }

    public String gh(String string) {
        if (string != null && string.matches(ehQ)) {
            return string;
        }
        return null;
    }

    public String amk() {
        if (this.ehT == null && this.bxX().containsKey(fin.iW("SessionKey"))) {
            this.ehT = (String)this.bxX().get(fin.iW("SessionKey"));
        }
        return this.ehT;
    }
}

