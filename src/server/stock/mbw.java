// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class mbw
extends liu {
    private kqx lIa = null;
    private Map lIb = kvs.cgz();

    public mbw() {
        super(SFPersistenceWorkerType.MEDITATION_SCAN);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.lIa = (kqx)this.c(new kqx());
    }

    @Override
    protected void y() {
        this.lIa.a(false, true, "Call scanMeditationPollTable(" + hip.bba + "," + hip.bbb + ")");
        this.d(this.lIa);
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.pI("Child error");
            return;
        }
        if (this.lIa.ceJ().getErrorCode() != 0) {
            this.pI("Query error:" + this.lIa.ceJ().getErrorCode());
            return;
        }
        for (int i2 = 0; i2 < this.lIa.ceJ().bxb().length; ++i2) {
            int n2 = ((cwa)this.lIa.ceJ().bxb()[i2].bqM()[0]).getValue();
            int n3 = ((cwa)this.lIa.ceJ().bxb()[i2].bqM()[1]).getValue();
            this.lIb.put(n2, n3);
        }
        if (!this.lIb.isEmpty()) {
            for (Map.Entry entry : this.lIb.entrySet()) {
                SFGUID sFGUID = bvd.jH((Integer)entry.getKey());
                crt crt2 = (crt)this.MessageDelegator.a(27395, this.getGUID(), sFGUID);
                crt2.ia = 4;
                crt2.dYh = (Integer)entry.getValue();
                this.MessageDelegator.w(crt2);
            }
        }
        this.pI(null);
    }

    @Override
    protected void x() {
        this.lIb.clear();
    }

    @Override
    public void cleanUp() {
        this.b(this.lIa);
        this.lIb.clear();
        super.cleanUp();
    }
}

