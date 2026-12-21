// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class but
extends bte {
    @Override
    public void initialize() {
        boolean bl;
        super.initialize();
        String string = (String)this.naq.get("enable");
        if (string == null) {
            this.akq("Required parameter: enable=true or false");
            return;
        }
        if (string.toLowerCase().equals("true")) {
            bl = true;
        } else if (string.toLowerCase().equals("false")) {
            bl = false;
        } else {
            this.akq("Required parameter: enable=true or false");
            return;
        }
        SFGUID sFGUID = new SFGUID(65534, net.bpcn.getObjectSpaceGUID(), net.bpcn.getObjectGUID());
        gxk gxk2 = (gxk)this.MessageDelegator.aap(11089, this.getGUID(), sFGUID);
        gxk2.rjq = 1;
        gxk2.akbi = bl;
        this.MessageDelegator.abd(gxk2);
        this.ezk();
    }
}

