// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;
import spenefett.util.SFGUID;

public class knl
extends jcn {
    private static final boolean Xi = false;
    private ehx kBF = null;

    public knl(ehx ehx2) {
        super(ehx2);
        this.kBF = ehx2;
    }

    @Override
    public bga qf() {
        return this.kBF;
    }

    public void xc() {
        if (!this.jvW) {
            return;
        }
        this.jvW = false;
        keb keb2 = this.kBF.LI();
        if (keb2.bXH() != 3 && !keb2.Hi()) {
            return;
        }
        if (!keb2.isAlive()) {
            return;
        }
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.bdi();
        if (sFObjectStateConstants$ControllerTypes == null) {
            return;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.a(sFObjectStateConstants$ControllerTypes, this.kBF.LE());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        if (!keb2.Hi() && sFObjectStateConstants$ActiveDirectionTypes == SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE && keb2.aYG() != 1) {
            return;
        }
        int n2 = this.a(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (n2 <= 0) {
            return;
        }
        this.BJ(n2);
        if (!this.kBF.isServerObject()) {
            SFGUID sFGUID = ((gvv)this.kBF.pY()).iR();
            this.K(sFGUID, n2);
        }
    }

    private SFObjectStateConstants$ControllerTypes bdi() {
        keb keb2 = this.kBF.LI();
        switch (keb2.aYH()) {
            case 6: {
                boolean bl2 = false;
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        bl2 = true;
                        break;
                    }
                    case 4: {
                        bl2 = false;
                        break;
                    }
                    default: {
                        return null;
                    }
                }
                if (bl2) {
                    return SFObjectStateConstants$ControllerTypes.MOUNT_WALK;
                }
                return SFObjectStateConstants$ControllerTypes.MOUNT_RUN;
            }
            case 7: {
                switch (keb2.aYG()) {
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
    protected final void c(int n2, String string, String string2) {
    }
}

