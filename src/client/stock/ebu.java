// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public abstract class ebu
extends cgf {
    protected static final int abkw = SFDarkfallConfig.abkw;
    protected static final int abkx = SFDarkfallConfig.abkx;
    protected boolean abky = true;
    protected final boolean abkz;
    private final ebz abla = new ebz();
    private int Type;
    private final SFGUID ablb;
    private final String ablc;
    private final String abld;
    private final String able;

    public ebu(ebv ebv2) {
        String string = (String)ebv2.ablf.get(ebs.atr("WebGateRequest"));
        if (string == null || string.trim().equals("")) {
            this.Type = SFWebGateExternalRequest.Login.ordinal();
        } else {
            try {
                this.Type = Integer.parseInt((String)ebv2.ablf.get(ebs.atr("WebGateRequest")));
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFWebGateRequestHandler", "SFWebGateRequestHandler() Webgate request invalid :" + (String)ebv2.ablf.get(ebs.atr("WebGateRequest")) + " From GUID " + String.valueOf(ebv2.aok));
                this.Type = SFWebGateExternalRequest.Login.ordinal();
            }
        }
        this.ablb = ebv2.aok;
        this.ablc = (String)ebv2.ablf.get("RequestID");
        this.abld = (String)ebv2.ablf.get("RequestURI");
        this.able = (String)ebv2.ablf.get("RequestOwner");
        String string2 = (String)ebv2.ablf.get("ogb");
        this.abkz = Boolean.parseBoolean(string2);
    }

    protected void kjz() {
        String string = this.kka().klq();
        if (this.abky) {
            string = this.ats(string);
        }
        mat mat2 = (mat)this.MessageDelegator.aaq(261, this.getGUID(), this.ablb);
        mat2.bli(string);
        if (string.length() < SFDarkfallConfig.bpjp) {
            this.MessageDelegator.aab(mat2);
        } else {
            nhv.aav(5, "SFWebGateRequestHandler", "sendXMLData() XML String Length:" + string.length());
        }
        this.kiy();
    }

    private String ats(String string) {
        string = this.att(string);
        this.abla.abe(this.ablc, string);
        string = this.kka().klq();
        return string;
    }

    public String att(String string) {
        int n = 0;
        Map map2 = ner.rzk();
        Object object = "";
        StringBuffer stringBuffer = new StringBuffer();
        for (char c : string.toCharArray()) {
            String string2 = (String)object + c;
            if (!map2.containsKey(Character.valueOf(c))) {
                map2.put("" + c, String.valueOf((Object)c));
            }
            if (map2.containsKey(string2)) {
                object = string2;
                continue;
            }
            stringBuffer.append((String)map2.get(object) + ",");
            map2.put(string2, "_" + n++);
            object = "" + c;
        }
        if (object != "") {
            stringBuffer.append((String)map2.get(object));
        }
        return stringBuffer.toString();
    }

    protected int fin() {
        return this.Type;
    }

    protected ebz kka() {
        return this.abla;
    }

    protected String kkb() {
        return this.ablc;
    }

    protected String kkc() {
        return this.abld;
    }

    protected abstract void kiy();

    public abstract void eck();

    public String kkd() {
        return this.able;
    }
}

