// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class pue
extends cgf {
    private static final String cbnn = SFDarkfallConfig.bprh + "/xml-files/server/vendor/vendors/";
    private Map cbno = ner.rzk();
    private final pki cbnp = new pki();
    private final nea cbnq = ner.rzp();

    private void uel() {
        for (Integer n : ahe.dgw.keySet()) {
            cfv cfv2 = null;
            Object var4_4 = null;
            lqo lqo2 = null;
            String string = null;
            puf puf2 = null;
            List list = (List)ahe.dgw.get(n);
            for (int i = 0; i < list.size(); ++i) {
                cfv2 = (cfv)list.get(i);
                string = cfv2.fum();
                lqo2 = new lqo(cbnn + string);
                this.cbnp.abv(lqo2);
                puf2 = new puf(this);
                puf2.Name = this.cbnp.fge();
                puf2.Position = cfv2.getPosition();
                puf2.FileName = string;
                this.cbnq.put(n, puf2);
            }
        }
    }

    private void uem() {
        for (String string : ahe.dhd.keySet()) {
            cgb cgb2 = (cgb)ahe.dhd.get(string);
            List list = cgb2.fux();
            for (int i = 0; i < list.size(); ++i) {
                cfp cfp2 = (cfp)list.get(i);
                String string2 = cfp2.fuc();
                if (string2.contains("/")) {
                    string2 = string2.substring(string2.indexOf("/") + 1, string2.length());
                }
                string2 = string2.replace(".lvl", "");
                this.cbno.put(string2, cfp2.fud());
            }
        }
    }

    public void uen() {
        this.uem();
        this.uel();
    }

    public SFVector3 bxt(String string) {
        SFVector3 sFVector3 = null;
        Set set2 = this.cbno.entrySet();
        for (Map.Entry entry : set2) {
            String string2 = (String)entry.getKey();
            Integer n = (Integer)this.cbno.get(string2.toLowerCase());
            ArrayList arrayList = this.cbnq.abp(n);
            if (arrayList == null) continue;
            for (puf puf2 : arrayList) {
                if (!puf2.Name.equalsIgnoreCase(string)) continue;
                sFVector3 = puf2.Position;
                return sFVector3;
            }
        }
        return null;
    }
}

