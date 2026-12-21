// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ger
extends esw
implements lct {
    private final izz cIM;
    private boolean hgQ = false;
    private Map hgR = kvs.cgz();
    private Map hgS = kvs.cgz();

    public ger(izz izz2) {
        this.cIM = izz2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hgQ) {
            return;
        }
        if (this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.cIM.bMT().isEmpty()) {
            this.bcv();
            this.hgQ = true;
        }
    }

    public boolean hO(SFGUID sFGUID) {
        lnn lnn2 = (lnn)this.hgS.get(sFGUID);
        if (lnn2 == null) {
            return false;
        }
        return lnn2.cnI();
    }

    private void bcv() {
        bor bor2 = new bor();
        List list = bor2.Ug();
        if (list.isEmpty()) {
            return;
        }
        for (bjq bjq2 : list) {
            for (int i2 = 0; i2 < bjq2.Ov(); ++i2) {
                lnn lnn2 = new lnn(this, bjq2);
                lnn2.setGUID(this.MessageDelegator.DT());
                this.MessageDelegator.a(lnn2);
                this.hgR.put(lnn2.getGUID(), lnn2);
            }
        }
    }

    protected int Ua() {
        return this.cIM.Ua();
    }

    protected void a(SFGUID sFGUID, lnn lnn2) {
        this.hgS.put(sFGUID, lnn2);
    }

    protected void b(SFGUID sFGUID, lnn lnn2) {
        assert (this.hgS.containsKey(sFGUID));
        this.hgS.remove(sFGUID);
    }
}

