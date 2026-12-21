// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGameTime;

public abstract class ehx
extends bga
implements od {
    protected final ber buo;
    private knl fmV = null;

    public ehx(ber ber2) {
        assert (ber2 != null);
        this.buo = ber2;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.fmV.getGUID());
    }

    public void doTick(SFGameTime sFGameTime) {
        assert (this.buo != null);
        this.fmV.xc();
    }

    @Override
    public final jcn pW() {
        return this.fmV;
    }

    @Override
    public final gcu pY() {
        return this.buo;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fmV = new knl(this);
        this.fmV.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.fmV);
    }

    @Override
    public final boolean isServerObject() {
        return this.buo.isServerObject();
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
        this.fmV.bOy();
        this.buo.b(keb2, bl2);
    }

    protected abstract void a(ikp var1);

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_OBJECT_STOPPED_MOVING: {
                this.fmV.bOy();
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
            case HANDLE_POSTUREMODE_CHANGED: {
                break;
            }
            case START_FLYING_ANIMATION: {
                this.d(ikp2);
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
        switch (n3) {
            case 4: {
                this.buo.KP();
                if (!this.isServerObject()) break;
                this.LM();
                break;
            }
            default: {
                return;
            }
        }
    }

    private void d(ikp ikp2) {
        assert (ikp2.JK == 1);
        switch (ikp2.JL) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                switch (ikp2.aOE) {
                    case 1: 
                    case 2: 
                    case 5: {
                        if (this.cpp.LI().bXY()) break;
                        this.fmV.BJ(262494);
                    }
                }
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                this.fmV.BJ(262493);
                break;
            }
            default: {
                return;
            }
        }
    }
}

