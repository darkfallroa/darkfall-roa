// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;

public class dos
extends awl {
    private int so = 0;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("doit");
        if (string == null) {
            this.cU("Required parameter: doit=true");
            return;
        }
        if (!string.toLowerCase().equals("true")) {
            this.cU("Required parameter: doit=true");
            return;
        }
        this.Active = true;
        hrg hrg2 = (hrg)this.MessageDelegator.a(7175, this.getGUID(), bvd.cEh);
        hrg2.hxu = true;
        this.MessageDelegator.d(hrg2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7176: {
                this.b((bqt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void b(bqt bqt2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("SaveResult", bqt2.fm ? "OK" : "Failed");
        if (bqt2.ml != null) {
            treeMap.put("Reason", bqt2.ml);
        }
        this.c(treeMap);
        this.FS();
    }
}

