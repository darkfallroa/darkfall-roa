// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$OperationTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class cnr
extends cnp {
    private static final boolean qga = false;
    private cod qer = null;
    private cod qes = null;

    public cnr(cyq cyq2) {
        super(cyq2);
        this.qjn = new cnv(this);
    }

    @Override
    public cod gmk() {
        return this.qer;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qjn.gmz()) {
            assert (this.qfw.gdz() != null);
            assert (this.qjn != null);
            this.qjn.gnf();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.qer = new cod();
    }

    public void ajb(float f) {
        assert (!this.ano());
        assert (this.qjn != null);
        this.qjn.ajb(f);
    }

    @Override
    public final void aab(cod cod2) {
        cyq cyq2;
        SFGUID sFGUID;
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
        boolean bl = this.qer.gpm();
        boolean bl2 = this.qes.gpm();
        if (bl2 != bl && this.gmj() != null && (sFGUID = (cyq2 = (cyq)this.gmj()).htw()) != null) {
            gjo gjo2 = (gjo)this.MessageDelegator.aap(6403, this.GUID, sFGUID);
            gjo2.qkm = this.qer.qkm;
            this.MessageDelegator.abd(gjo2);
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

    public final void gnc() {
        this.qjj.goy().gol();
        this.qer = new cod();
        this.qes = null;
    }

    @Override
    protected void aaa(coa coa2) {
        assert (this.qjn != null);
        if (!this.goy().fnf()) {
            return;
        }
        this.qjn.adc(coa2.qjs, coa2.qjt);
    }

    @Override
    protected void aaa(SFObjectStateConstants$OperationTypes sFObjectStateConstants$OperationTypes, coa coa2) {
        switch (sFObjectStateConstants$OperationTypes) {
            case HANDLE_POSTUREMODE_CHANGED: {
                this.aac(coa2);
                break;
            }
            case UPDATE_MAXCONTACTVELOCITY: {
                float f = this.dmi();
                this.qfw.agb(f);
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
        float f = 0.0f;
        cnw cnw2 = this.goy();
        block0 : switch (cnw2.gnm()) {
            case 6: {
                switch (cnw2.gnl()) {
                    case 1: {
                        f = SFSkillConstants.bxm(this.qfw != null ? this.qfw.getResourceType() : 0);
                        break block0;
                    }
                    case 2: {
                        f = SFSkillConstants.bxm(this.qfw != null ? this.qfw.getResourceType() : 0);
                        break block0;
                    }
                    case 3: {
                        f = SFSkillConstants.bxn(this.qfw != null ? this.qfw.getResourceType() : 0);
                        break block0;
                    }
                    case 4: {
                        f = SFSkillConstants.bxn(this.qfw != null ? this.qfw.getResourceType() : 0);
                        break block0;
                    }
                }
                return 0.0f;
            }
            case 7: {
                return SFSkillConstants.bxo(this.qfw != null ? this.qfw.getResourceType() : 0);
            }
            default: {
                return 0.0f;
            }
        }
        return f;
    }

    private void aac(coa coa2) {
        boolean bl = true;
        boolean bl2 = false;
        switch (coa2.qjt) {
            case 6: {
                if (coa2.qjs != 7) break;
                ((cyq)this.qfw).bil(2);
                break;
            }
            case 7: {
                ((cyq)this.qfw).bil(10);
                break;
            }
            default: {
                return;
            }
        }
    }
}

