// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;

public class qdi
extends bte {
    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("character");
        if (string == null || string.trim().isEmpty()) {
            this.akq("Required parameter 'character'");
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.getGUID(), net.bozf);
        feg2.rjq = 8;
        feg2.dqb = string;
        amm amm2 = new amm();
        amm2.ehv = 3;
        amm2.fah = string;
        gec gec2 = (gec)this.MessageDelegator.aap(26886, this.getGUID(), net.bozf);
        gec2.dpi = amm2;
        gec2.aiwv = feg2;
        this.MessageDelegator.abd(gec2);
        TreeMap treeMap = ner.rzt();
        treeMap.put("Result", "OK");
        this.aal(treeMap);
        this.ezk();
    }
}

