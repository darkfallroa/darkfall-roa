// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bat {
    private eph bte = null;

    public bat() {
        try {
            this.start();
        }
        catch (iyg iyg2) {
            dkh.log("SFInventoryTester", iyg2);
        }
    }

    private void start() {
        this.bte = new eph();
        jsn jsn2 = new jsn();
        jsn2.R();
        this.HF();
        this.HG();
    }

    private void HF() {
        String string = "xml-files/server/resourcecontainers/shop inventory/inv_simple.xml";
        this.bte.j(string, true);
    }

    private void HG() {
        String string = "paperdoll_inventory2.xml";
        this.bte.il(string);
    }
}

