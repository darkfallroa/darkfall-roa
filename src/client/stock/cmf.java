// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;
import spenefett.util.SFGUID;

public class cmf
extends clz {
    private static final boolean qdv = false;
    private cnp qdw = null;
    private int glg;

    public cmf(cnp cnp2) {
        super(cnp2);
        this.qdw = cnp2;
    }

    @Override
    public cnx gld() {
        return this.qdw;
    }

    public void bgf() {
        if (!this.qdf) {
            return;
        }
        this.qdf = false;
        cnw cnw2 = this.qdw.goy();
        if (cnw2.gni() != 3 && !cnw2.goc()) {
            return;
        }
        if (!cnw2.fnf()) {
            return;
        }
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.glf();
        if (sFObjectStateConstants$ControllerTypes == null) {
            return;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.aaa(sFObjectStateConstants$ControllerTypes, this.qdw.gou());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        if (!cnw2.goc() && sFObjectStateConstants$ActiveDirectionTypes == SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE && cnw2.gnl() != 1) {
            return;
        }
        this.glg = this.aaa(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (this.glg <= 0) {
            return;
        }
        this.bff(this.glg);
        if (!this.qdw.ano()) {
            SFGUID sFGUID = ((cyq)this.qdw.gmj()).htw();
            this.abr(sFGUID, this.glg);
        }
    }

    private SFObjectStateConstants$ControllerTypes glf() {
        cnw cnw2 = this.qdw.goy();
        switch (cnw2.gnm()) {
            case 6: {
                boolean bl = false;
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: {
                        bl = true;
                        break;
                    }
                    case 3: 
                    case 4: {
                        bl = false;
                        break;
                    }
                    default: {
                        return null;
                    }
                }
                if (bl) {
                    return SFObjectStateConstants$ControllerTypes.MOUNT_WALK;
                }
                return SFObjectStateConstants$ControllerTypes.MOUNT_RUN;
            }
            case 7: {
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return SFObjectStateConstants$ControllerTypes.MOUNT_SWIMMING;
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override
    protected final void aah(int n, String string, String string2) {
    }

    public String glm() {
        return nnk.dzk(this.glg);
    }
}

