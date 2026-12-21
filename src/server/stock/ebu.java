// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ebu
extends awl {
    @Override
    public void initialize() {
        boolean bl2;
        super.initialize();
        String string = (String)this.bmO.get("enable");
        if (string == null) {
            this.cU("Required parameter: enable=true or false");
            return;
        }
        if (string.toLowerCase().equals("true")) {
            bl2 = true;
        } else if (string.toLowerCase().equals("false")) {
            bl2 = false;
        } else {
            this.cU("Required parameter: enable=true or false");
            return;
        }
        bmz bmz2 = (bmz)this.MessageDelegator.a(1807, this.GUID, bvd.cYK);
        bmz2.Sk = bl2;
        bmz2.cFh = 1;
        this.MessageDelegator.w(bmz2);
        this.FS();
    }
}

