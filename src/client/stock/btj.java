// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class btj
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
        flf flf2 = (flf)this.MessageDelegator.aap(1807, this.GUID, net.bpff);
        flf2.zwd = bl;
        flf2.ahpb = 1;
        this.MessageDelegator.abd(flf2);
        this.ezk();
    }
}

