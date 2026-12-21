// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public abstract class kud
extends bga
implements od {
    protected final jnb kKN;
    protected boolean kKO = false;
    protected boolean kKP = false;

    public kud(jnb jnb2) {
        assert (jnb2 != null);
        this.kKN = jnb2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public final jcn pW() {
        return null;
    }

    @Override
    public final gcu pY() {
        return this.kKN;
    }

    @Override
    public final void a(int n2, boolean[] blArray) {
        if (n2 <= 0) {
            return;
        }
        if (blArray == null) {
            return;
        }
        boolean bl2 = false;
        for (int i2 = 0; i2 < blArray.length; ++i2) {
            if (!blArray[i2]) continue;
            bl2 = true;
            break;
        }
        if (!bl2) {
            return;
        }
        assert (this.aYJ.length == blArray.length);
        if (this.cpr != n2) {
            this.cpr = n2;
            this.b(blArray);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STARTED);
        }
    }

    @Override
    public final void bz(int n2) {
        if (n2 <= 0) {
            return;
        }
        if (this.cpr == n2) {
            this.cpr = 0;
            this.b(new boolean[6]);
            this.b(SFObjectStateConstants$EventTypes.EVENT_MOVEMENTSKILL_STOPPED);
        }
    }

    @Override
    public final void a(keb keb2, boolean bl2) {
        this.kKN.b(keb2, bl2);
    }

    protected abstract void a(ikp var1);

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                break;
            }
            case HANDLE_FLYINGMODE_CHANGED: {
                this.a(ikp2);
                break;
            }
            case HANDLE_LIFEMODE_CHANGED: {
                this.p(ikp2.aOE, ikp2.JL);
                break;
            }
            case HANDLE_WATERCONTACTMODE_CHANGED: {
                if (this.isServerObject()) break;
                ((fth)this.kKN).uo(ikp2.JL);
                break;
            }
            case UPDATE_MAXCONTACTVELOCITY: {
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    private void p(int n2, int n3) {
        block0 : switch (n3) {
            case 3: {
                assert (n2 == 1);
                break;
            }
            case 4: {
                switch (n2) {
                    case 3: {
                        if (!this.isServerObject() || !this.kKO) break block0;
                        this.kKP = true;
                        break;
                    }
                }
                break;
            }
            default: {
                return;
            }
        }
    }
}

