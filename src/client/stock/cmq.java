// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;

public class cmq
extends cmo {
    private static final boolean qfa = false;
    private cod qer = null;
    private cod qes = null;

    public cmq(cya cya2) {
        super(cya2);
    }

    @Override
    public cod gmk() {
        return this.qer;
    }

    @Override
    public boolean ano() {
        return false;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qer = new cod();
    }

    @Override
    public final void aab(cod cod2) {
        assert (cod2 != null);
        if (this.qer.equals(cod2)) {
            return;
        }
        this.qes = this.qer;
        this.qer = cod2;
        if (this.qes.qkl != this.qer.qkl) {
            switch (this.qer.qkl) {
                case 0: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LEFT_THE_WATER);
                    break;
                }
                case 1: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_WADING);
                    break;
                }
                case 2: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STARTED_SWIMMING);
                    break;
                }
                case 3: {
                    this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_DIVED);
                    break;
                }
            }
        }
        if (this.qer.qkh != this.qes.qkh) {
            if (this.qer.qkh) {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GAINED_CONTACT);
            } else {
                this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_LOST_CONTACT);
            }
        }
        if (this.qer.qkj != this.qes.qkj && !this.qes.qkj) {
            this.aab(SFObjectStateConstants$EventTypes.EVENT_OBJECT_STOPPED_MOVING);
        }
    }

    public final void gmo() {
        this.qjj.goy().setDefaultValues();
        this.qer = new cod();
        this.qes = null;
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case UPDATE_MAXCONTACTVELOCITY: {
                float f = this.dmi();
                this.qex.agb(f);
                break;
            }
            default: {
                super.aaa(sFObjectStateConstants$OperationTypes, coa2);
            }
        }
    }

    @Override
    protected void aah(int n, String string, String string2) {
    }

    private float dmi() {
        return 10.0f;
    }
}

