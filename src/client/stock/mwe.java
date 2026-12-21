// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mwe {
    private lxd bnup = null;

    public mwe() {
        try {
            this.bmb();
        }
        catch (acf acf2) {
            nhv.aad("SFInventoryTester", acf2);
        }
    }

    private void bmb() {
        this.bnup = new lxd();
        lww lww2 = new lww();
        lww2.qoa();
        this.ruc();
        this.rud();
    }

    private void ruc() {
        String string = "xml-files/server/resourcecontainers/shop inventory/inv_simple.xml";
        this.bnup.aau(string, true);
    }

    private void rud() {
        String string = "paperdoll_inventory2.xml";
        this.bnup.bjq(string);
    }
}

