// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.collections.MultiMap;
import spenefett.util.SFVector3;

public class kqi
extends esw {
    private static final String tv = hip.igT + "/" + "xml-files/server/vendor/" + "vendors/";
    private Map kGI = kvs.cgz();
    private final jq tz = new jq();
    private final MultiMap kGJ = kvs.cgE();

    private void cel() {
        for (Integer n2 : krb.kHT.keySet()) {
            git git2 = null;
            Object var4_4 = null;
            jtz jtz2 = null;
            String string = null;
            epp epp2 = null;
            List list = (List)krb.kHT.get(n2);
            for (int i2 = 0; i2 < list.size(); ++i2) {
                git2 = (git)list.get(i2);
                string = git2.bi();
                jtz2 = new jtz(tv + string);
                this.tz.j(jtz2);
                epp2 = new epp(this);
                epp2.Name = this.tz.getVendorName();
                epp2.Position = git2.getPosition();
                epp2.FileName = string;
                this.kGJ.put(n2, epp2);
            }
        }
    }

    private void cem() {
        for (String string : krb.iYS.keySet()) {
            fzs fzs2 = (fzs)krb.iYS.get(string);
            List list = fzs2.aZL();
            for (int i2 = 0; i2 < list.size(); ++i2) {
                kic kic2 = (kic)list.get(i2);
                String string2 = kic2.cbi();
                if (string2.contains("/")) {
                    string2 = string2.substring(string2.indexOf("/") + 1, string2.length());
                }
                string2 = string2.replace(".lvl", "");
                this.kGI.put(string2, kic2.cbj());
            }
        }
    }

    public void cen() {
        this.cem();
        this.cel();
    }

    public SFVector3 qB(String string) {
        SFVector3 sFVector3 = null;
        Set set = this.kGI.entrySet();
        for (Map.Entry entry : set) {
            String string2 = (String)entry.getKey();
            Integer n2 = (Integer)this.kGI.get(string2.toLowerCase());
            ArrayList arrayList = (ArrayList)this.kGJ.get(n2);
            if (arrayList == null) continue;
            for (epp epp2 : arrayList) {
                if (!epp2.Name.equalsIgnoreCase(string)) continue;
                sFVector3 = epp2.Position;
                return sFVector3;
            }
        }
        return null;
    }
}

