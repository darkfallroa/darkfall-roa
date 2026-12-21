// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;

public class pzv
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("sub");
        if (string == null || string.trim().isEmpty()) {
            string = "status";
        }
        string = string.trim().toLowerCase();
        TreeMap treeMap = ner.rzt();
        if ("status".equals(string)) {
            pzz pzz2 = pzz.uqs();
            treeMap.put("Status", pzz2 != null ? pzz2.uqz() : "SFNodeVaultManager not initialized");
            this.aal(treeMap);
            this.ezk();
            return;
        }
        if ("open".equals(string)) {
            qan qan2 = (qan)this.MessageDelegator.aap(6171, this.getGUID(), net.ccta);
            qan2.ccrn = "open";
            qan2.ccoz = (String)this.naq.get("vault");
            this.MessageDelegator.abc(qan2);
            treeMap.put("Open", "requested" + (String)(qan2.ccoz != null ? " for '" + qan2.ccoz + "'" : ""));
            this.aal(treeMap);
            this.ezk();
            return;
        }
        if ("fill".equals(string)) {
            double d = 0.0;
            String string2 = (String)this.naq.get("amount");
            if (string2 != null) {
                try {
                    d = Double.parseDouble(string2.trim());
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            qan qan3 = (qan)this.MessageDelegator.aap(6171, this.getGUID(), net.ccta);
            qan3.ccrn = "fill";
            qan3.ccoz = (String)this.naq.get("vault");
            qan3.ccro = d;
            this.MessageDelegator.abc(qan3);
            treeMap.put("Fill", "requested " + d);
            this.aal(treeMap);
            this.ezk();
            return;
        }
        treeMap.put("Error", "Unknown nodevault subcommand '" + string + "'");
        this.aal(treeMap);
        this.ezk();
    }
}

