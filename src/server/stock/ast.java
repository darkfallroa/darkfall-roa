// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.webgate.external.SFWebGateExternalRequest;
import spenefett.util.SFGUID;

public abstract class ast
extends esw {
    protected static final int bba = hip.bba;
    protected static final int bbb = hip.bbb;
    protected boolean bbc = true;
    protected final boolean bbd;
    private final wz bbe = new wz();
    private int Type;
    private final SFGUID bbf;
    private final String bbg;
    private final String bbh;
    private final String bbi;

    public ast(cdn cdn2) {
        String string = (String)cdn2.dzA.get(fin.iW("WebGateRequest"));
        if (string == null || string.trim().equals("")) {
            this.Type = SFWebGateExternalRequest.Login.ordinal();
        } else {
            try {
                this.Type = Integer.parseInt((String)cdn2.dzA.get(fin.iW("WebGateRequest")));
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(5, "SFWebGateRequestHandler", "SFWebGateRequestHandler() Webgate request invalid :" + (String)cdn2.dzA.get(fin.iW("WebGateRequest")) + " From GUID " + cdn2.gO);
                this.Type = SFWebGateExternalRequest.Login.ordinal();
            }
        }
        this.bbf = cdn2.gO;
        this.bbg = (String)cdn2.dzA.get("RequestID");
        this.bbh = (String)cdn2.dzA.get("RequestURI");
        this.bbi = (String)cdn2.dzA.get("RequestOwner");
        String string2 = (String)cdn2.dzA.get("ogb");
        this.bbd = Boolean.parseBoolean(string2);
    }

    protected void Dt() {
        String string = this.Dv().oV();
        if (this.bbc) {
            string = this.cG(string);
        }
        khw khw2 = (khw)this.MessageDelegator.b(261, this.getGUID(), this.bbf);
        khw2.qk(string);
        if (string.length() < hip.idw) {
            this.MessageDelegator.b(khw2);
        } else {
            dkh.c(5, "SFWebGateRequestHandler", "sendXMLData() XML String Length:" + string.length());
        }
        this.e();
    }

    private String cG(String string) {
        string = this.cH(string);
        this.bbe.f(this.bbg, string);
        string = this.Dv().oV();
        return string;
    }

    public String cH(String string) {
        int n2 = 0;
        Map map2 = kvs.cgz();
        String string2 = "";
        StringBuffer stringBuffer = new StringBuffer();
        for (char c2 : string.toCharArray()) {
            String string3 = string2 + c2;
            if (!map2.containsKey(Character.valueOf(c2))) {
                map2.put("" + c2, String.valueOf((Object)c2));
            }
            if (map2.containsKey(string3)) {
                string2 = string3;
                continue;
            }
            stringBuffer.append((String)map2.get(string2) + ",");
            map2.put(string3, "_" + n2++);
            string2 = "" + c2;
        }
        if (string2 != "") {
            stringBuffer.append((String)map2.get(string2));
        }
        return stringBuffer.toString();
    }

    protected int Du() {
        return this.Type;
    }

    protected wz Dv() {
        return this.bbe;
    }

    protected String Dw() {
        return this.bbg;
    }

    protected String Dx() {
        return this.bbh;
    }

    protected abstract void e();

    public abstract void b();

    public String Dy() {
        return this.bbi;
    }
}

