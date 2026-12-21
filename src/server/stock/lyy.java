// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lyy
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
        SFGUID sFGUID = new SFGUID(65534, bvd.cXB.getObjectSpaceGUID(), bvd.cXB.getObjectGUID());
        dbv dbv2 = (dbv)this.MessageDelegator.a(11089, this.getGUID(), sFGUID);
        dbv2.FO = 1;
        dbv2.emF = bl2;
        this.MessageDelegator.w(dbv2);
        this.FS();
    }
}

