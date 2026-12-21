// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class gdc
extends awl {
    public static krk boi = null;

    @Override
    protected void FS() {
        super.FS();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void cU(String string) {
        super.cU(string);
    }

    @Override
    protected void FR() {
        super.FR();
    }

    @Override
    protected void c(Map map2) {
        super.c(map2);
    }

    void ck(SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        boolean bl2;
        super.initialize();
        assert (boi != null);
        String string = (String)this.bmO.get("true");
        if (string == null) {
            string = (String)this.bmO.get("false");
            if (string == null) {
                this.cU("Required parameter is missing (must be either true or false)");
                return;
            }
            bl2 = false;
        } else {
            bl2 = true;
        }
        int n2 = ah.b(string);
        if (n2 == 0) {
            this.cU("Invalid parameter value");
            return;
        }
        Set set = kvs.cgA();
        Map map2 = boi.ceZ();
        for (Map.Entry entry : map2.entrySet()) {
            Object object = (bmq)entry.getValue();
            if (((bmq)object).getType() != 2) continue;
            set.add(((SFGUID)entry.getKey()).getNodeID());
        }
        for (Object object : set) {
            SFGUID sFGUID = new SFGUID((Integer)object, 15000 + bvd.cUM.getObjectSpaceGUID(), bvd.cUM.getObjectGUID());
            ah ah2 = (ah)this.MessageDelegator.a(13322, boi.getGUID(), sFGUID);
            ah2.ConfigType = n2;
            ah2.aS = bl2;
            this.MessageDelegator.w(ah2);
        }
        this.FS();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

