// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class irs
extends liu {
    private int dXV;
    private LinkedList jeS;
    private LinkedList jeT = kvs.cgD();
    private Set jeU;
    private boolean ba;
    private fau jeV;

    public irs() {
        super(SFPersistenceWorkerType.LOAD_ALL_PSO);
    }

    public void so(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerInitialPSOLoad", "setServerIndex: Can't set while working");
            assert (false);
            return;
        }
        this.dXV = n2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.jeV = (fau)this.c(new fau());
        if (this.jeT.isEmpty()) {
            for (int i2 = 0; i2 < 20; ++i2) {
                this.jeT.add(this.c(new kta()));
            }
        }
    }

    @Override
    public void cleanUp() {
        this.b(this.jeV);
        for (kta kta2 : this.jeT) {
            this.b(kta2);
        }
        super.cleanUp();
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (bl2) {
            this.ba = true;
        }
        if (!this.ba) {
            if (jqk2 == this.jeV) {
                for (SFGUID sFGUID : this.jeV.aLJ()) {
                    this.jeS.add(sFGUID.getObjectSpaceGUID());
                }
            } else {
                this.a((kta)jqk2);
                this.jeT.add((kta)jqk2);
            }
            this.z();
        }
        if (!this.cms()) {
            this.pI(this.ba ? "Child error" : null);
        }
    }

    @Override
    protected void x() {
        this.ba = false;
        this.jeS = kvs.cgD();
        this.jeU = kvs.cgK();
    }

    @Override
    protected void y() {
        this.jeV.so(this.dXV);
        this.d(this.jeV);
    }

    private final void z() {
        while (!this.jeS.isEmpty() && !this.jeT.isEmpty()) {
            int n2 = (Integer)this.jeS.pollFirst();
            kta kta2 = (kta)this.jeT.pollFirst();
            kta2.gW(n2);
            this.d(kta2);
        }
    }

    private final void a(kta kta2) {
        jis jis2 = kta2.cga();
        this.jeU.add(kta2.yc());
    }

    public Set bIH() {
        return this.jeU;
    }
}

