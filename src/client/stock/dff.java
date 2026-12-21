// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dff
extends cgf
implements cgj {
    private final ddl vnc;
    private boolean vnd = false;
    private Map vne = ner.rzk();
    private Map vnf = ner.rzk();
    private double vng = 0.0;
    public static List vnh = new dfe().iia();
    public static List vni = new dfe().ihz();

    public dff(ddl ddl2) {
        this.vnc = ddl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vnd) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.vnc.ifd().isEmpty() && this.vng < sFGameTime.TotalTime) {
            this.iib();
            this.vng = sFGameTime.TotalTime + 30.0;
        }
    }

    public static dfd aqn(String string) {
        for (dfd dfd2 : vni) {
            if (!dfd2.erb().toLowerCase().equals(string.toLowerCase())) continue;
            return dfd2;
        }
        return null;
    }

    public boolean baa(SFGUID sFGUID) {
        dfc dfc2 = (dfc)this.vnf.get(sFGUID);
        if (dfc2 == null) {
            return false;
        }
        return dfc2.ihg();
    }

    private void iib() {
        if (vnh.isEmpty()) {
            return;
        }
        this.vnd = true;
        for (dfd dfd2 : vnh) {
            int n = dfd2.ihs();
            if (n <= 0) continue;
            this.vnd = false;
            for (int i = 0; i < n; ++i) {
                dfc dfc2 = new dfc(this, dfd2);
                dfc2.setGUID(this.MessageDelegator.kbu());
                this.MessageDelegator.aaa(dfc2);
                this.vne.put(dfc2.getGUID(), dfc2);
            }
        }
    }

    protected int bsb() {
        return this.vnc.bsb();
    }

    protected void aaa(SFGUID sFGUID, dfc dfc2) {
        this.vnf.put(sFGUID, dfc2);
    }

    protected void aab(SFGUID sFGUID, dfc dfc2) {
        assert (this.vnf.containsKey(sFGUID));
        this.vnf.remove(sFGUID);
    }
}

