// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class brb
extends ehx {
    private static final boolean Xi = false;
    private azt WI = null;
    private azt WJ = null;

    public brb(gvv gvv2) {
        super(gvv2);
        this.cpt = new iod(this);
    }

    @Override
    public azt pg() {
        return this.WI;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.cpt.LJ()) {
            assert (this.buo.bu() != null);
            assert (this.cpt != null);
            this.cpt.bHS();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.WI = new azt();
    }

    public void di(float f2) {
        assert (!this.isServerObject());
        assert (this.cpt != null);
        this.cpt.di(f2);
    }

    @Override
    public final void c(azt azt2) {
        gvv gvv2;
        SFGUID sFGUID;
        assert (azt2 != null);
        if (this.WI.equals(azt2)) {
            return;
        }
        this.WJ = this.WI;
        this.WI = azt2;
        if (this.WJ.brS != this.WI.brS) {
            switch (this.WI.brS) {
                case 0: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
            }
        }
        boolean bl2 = this.WI.Hh();
        boolean bl3 = this.WJ.Hh();
        if (bl3 != bl2 && this.pY() != null && (sFGUID = (gvv2 = (gvv)this.pY()).iR()) != null) {
            kog kog2 = (kog)this.MessageDelegator.a(6403, this.GUID, sFGUID);
            kog2.brT = this.WI.brT;
            this.MessageDelegator.w(kog2);
        }
        if (this.WI.brO != this.WJ.brO) {
            if (this.WI.brO) {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.WI.brQ != this.WJ.brQ && !this.WJ.brQ) {
            this.b(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    public final void Vu() {
        this.cpp.LI().bYf();
        this.WI = new azt();
        this.WJ = null;
    }

    @Override
    protected void a(ikp ikp2) {
        assert (this.cpt != null);
        if (!this.LI().isAlive()) {
            return;
        }
        this.cpt.bI(ikp2.aOE, ikp2.JL);
    }

    @Override
    protected void a(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, ikp ikp2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_POSTUREMODE_CHANGED: {
                this.b(ikp2);
                break;
            }
            case UPDATE_MAXCONTACTVELOCITY: {
                float f2 = this.LL();
                this.buo.K(f2);
                break;
            }
            default: {
                super.a(sFObjectStateConstants$OperationTypes, ikp2);
            }
        }
    }

    @Override
    protected void c(int n2, String string, String string2) {
    }

    private float LL() {
        float f2 = 0.0f;
        keb keb2 = this.LI();
        block0 : switch (keb2.aYH()) {
            case 6: {
                switch (keb2.aYG()) {
                    case 1: {
                        f2 = arc.fr(this.buo != null ? this.buo.br() : 0);
                        break block0;
                    }
                    case 2: 
                    case 3: {
                        f2 = arc.fr(this.buo != null ? this.buo.br() : 0);
                        break block0;
                    }
                    case 4: {
                        f2 = arc.fs(this.buo != null ? this.buo.br() : 0);
                        break block0;
                    }
                }
                return 0.0f;
            }
            case 7: {
                return arc.ft(this.buo != null ? this.buo.br() : 0);
            }
            default: {
                return 0.0f;
            }
        }
        return f2;
    }

    private void b(ikp ikp2) {
        boolean bl2 = true;
        boolean bl3 = false;
        switch (ikp2.JL) {
            case 6: {
                if (ikp2.aOE != 7) break;
                ((gvv)this.buo).xI(2);
                break;
            }
            case 7: {
                ((gvv)this.buo).xI(10);
                break;
            }
            default: {
                return;
            }
        }
    }
}

