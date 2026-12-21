// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class ehc
extends ebw {
    private static final String accp = "^[a-zA-Z0-9_]+$";
    private String duf;
    private String accq;
    private String ablx;

    public ehc(Map map2) {
        super(map2);
    }

    public String azv() {
        if (this.duf == null && this.kla().containsKey(ebs.atr("UserName"))) {
            this.duf = (String)this.kla().get(ebs.atr("UserName"));
        }
        return this.aud(this.duf);
    }

    public String knr() {
        if (this.accq == null && this.kla().containsKey(ebs.atr("Password"))) {
            this.accq = (String)this.kla().get(ebs.atr("Password"));
        }
        return this.accq;
    }

    public String aud(String string) {
        if (string != null && string.matches(accp)) {
            return string;
        }
        return null;
    }

    public String klf() {
        if (this.ablx == null && this.kla().containsKey(ebs.atr("SessionKey"))) {
            this.ablx = (String)this.kla().get(ebs.atr("SessionKey"));
        }
        return this.ablx;
    }
}

