// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class avn
extends liu {
    private int bkN = -1;
    private man bkO;
    private LinkedList bkP = kvs.cgD();
    private ejs bkQ;
    private boolean ba;
    private int bkR;

    public avn() {
        super(SFPersistenceWorkerType.LOAD_SPAWNABLE_COLLECTION);
    }

    @Override
    public void initialize() {
        super.initialize();
        this.bkO = (man)this.c(new man());
        for (int i2 = 0; i2 < 5; ++i2) {
            this.bkP.add(this.c(new aor()));
        }
    }

    @Override
    public void cleanUp() {
        this.b(this.bkO);
        for (aor aor2 : this.bkP) {
            this.b(aor2);
        }
        this.bkP.clear();
        super.cleanUp();
    }

    public void gd(int n2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadSpawnableCollection", "setSpawnableTypeIdentifier(): Can't set Identifier while working");
            assert (false);
            return;
        }
        this.bkN = n2;
    }

    @Override
    protected void a(jqk jqk2, boolean bl2) {
        if (jqk2 == this.bkO) {
            if (bl2) {
                this.pI("Child Error");
                return;
            }
            this.bkQ = (ejs)this.bkO.cuP();
            this.z();
        } else {
            if (bl2) {
                this.ba = true;
            }
            this.bkP.add((aor)jqk2);
            this.z();
        }
    }

    @Override
    protected void x() {
        this.bkQ = null;
        this.ba = false;
        this.bkR = 0;
    }

    @Override
    protected void y() {
        switch (this.bkN) {
            case 1: {
                for (aor aor2 : this.bkP) {
                    aor2.bA(bvd.cWy);
                }
                break;
            }
            case 2: {
                for (aor aor3 : this.bkP) {
                    aor3.bA(bvd.cWt);
                }
                break;
            }
            case 3: {
                for (aor aor4 : this.bkP) {
                    aor4.bA(bvd.cWx);
                }
                break;
            }
            default: {
                this.pI("Invalid Type Identifier");
                return;
            }
        }
        this.bkO.a(ejs.class, SFPersistenceStorableCategory.SPAWNABLE.getPersistenceGUID(this.getGUID().getNodeID(), this.bkN));
        this.bkO.pS(true);
        this.d(this.bkO);
    }

    private void z() {
        while (true) {
            if (this.ba) {
                if (this.bkP.size() == 5) {
                    this.pI("Child Error");
                }
                return;
            }
            if (this.bkQ == null || this.bkQ.foM == null || this.bkR == this.bkQ.foM.length) break;
            if (this.bkP.isEmpty()) {
                return;
            }
            qa qa2 = this.bkQ.foM[this.bkR];
            ++this.bkR;
            aor aor2 = (aor)this.bkP.pollFirst();
            aor2.a(qa2, SFGUID.RESERVED_GUID);
            this.d(aor2);
        }
        if ((this.bkQ == null || this.bkQ.foM == null || this.bkR == this.bkQ.foM.length) && this.bkP.size() == 5) {
            this.pI(this.ba ? "Child Error" : null);
        }
    }
}

