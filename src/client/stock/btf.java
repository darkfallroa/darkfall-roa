// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class btf
extends bte {
    public static bsz dgg = null;

    @Override
    protected void ezk() {
        super.ezk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void akq(String string) {
        super.akq(string);
    }

    @Override
    protected void ezj() {
        super.ezj();
    }

    @Override
    protected void aal(Map map2) {
        super.aal(map2);
    }

    void apf(SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        boolean bl;
        super.initialize();
        assert (dgg != null);
        String string = (String)this.naq.get("true");
        if (string == null) {
            string = (String)this.naq.get("false");
            if (string == null) {
                this.akq("Required parameter is missing (must be either true or false)");
                return;
            }
            bl = false;
        } else {
            bl = true;
        }
        int n = ele.aug(string);
        if (n == 0) {
            this.akq("Invalid parameter value");
            return;
        }
        Set set2 = ner.rzl();
        Map map2 = dgg.eyv();
        for (Map.Entry entry : map2.entrySet()) {
            Object object = (bsy)entry.getValue();
            if (((bsy)object).getType() != 2) continue;
            set2.add(((SFGUID)entry.getKey()).getNodeID());
        }
        for (Object object : set2) {
            SFGUID sFGUID = new SFGUID((Integer)object, 15000 + net.bowd.getObjectSpaceGUID(), net.bowd.getObjectGUID());
            ele ele2 = (ele)this.MessageDelegator.aap(13322, dgg.getGUID(), sFGUID);
            ele2.ConfigType = n;
            ele2.afmx = bl;
            this.MessageDelegator.abd(ele2);
        }
        this.ezk();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

