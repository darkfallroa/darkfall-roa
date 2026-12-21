// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;
import spenefett.util.SFGUID;

public abstract class jcn
extends esw {
    protected static Map jvU = new EnumMap(SFObjectStateConstants$ControllerTypes.class);
    protected static Map jvV = kvs.cgz();
    protected boolean jvW = false;
    protected boolean jvX = false;

    public jcn(bga bga2) {
    }

    public static final Map bOw() {
        return jvU;
    }

    public static final Map bOx() {
        return jvV;
    }

    public final void bOy() {
        this.jvW = true;
    }

    public final void bOz() {
        this.jvX = true;
    }

    public abstract bga qf();

    public void a(eyq eyq2) {
        dkh.c(5, "SFAnimationManager", "handleEmoteAnimationMessage() Nothing done in superclass: " + this.getClass().getSimpleName());
    }

    public final void BJ(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessage() AnimationState is invalid.");
            return;
        }
        if (this.qf().pY() == null) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessage() OwnerObject is null.");
            return;
        }
        if (this.qf().pY().bu() == null) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessage() OwnerObject's meshobject is null.");
            return;
        }
        SFGUID sFGUID = this.qf().pY().bu().getGUID();
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID);
        jgp2.jzv = n2;
        this.MessageDelegator.x(jgp2);
    }

    public final void EQ(int n2) {
        assert (this.qf().isServerObject());
        if (n2 <= 0) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() AnimationState is invalid.");
            return;
        }
        if (this.qf().pY() == null) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() OwnerObject is null.");
            return;
        }
        if (this.qf().pY().bu() == null) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() OwnerObject's meshobject is null.");
            return;
        }
        SFGUID sFGUID = this.qf().pY().bu().getGUID();
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID);
        jgp2.jzv = n2;
        this.MessageDelegator.x(jgp2);
        sFGUID = ((drx)this.qf().pY()).atU().boz();
        jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, sFGUID);
        jgp2.jzv = n2;
        this.MessageDelegator.w(jgp2);
    }

    public final void bBG() {
        assert (this.qf().pY() != null);
        if (this.qf().pY().bu() == null) {
            dkh.c(5, "SFAnimationManager", "sendAnimationStopMessage() OwnerObject's meshobject is null.");
            return;
        }
        glv glv2 = (glv)this.MessageDelegator.a(7426, this.GUID, this.qf().pY().bu().getGUID());
        this.MessageDelegator.x(glv2);
    }

    protected final SFObjectStateConstants$ActiveDirectionTypes a(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes, boolean[] blArray) {
        assert (sFObjectStateConstants$ControllerTypes != null);
        faz faz2 = (faz)jvV.get((Object)sFObjectStateConstants$ControllerTypes);
        return faz2.a(blArray);
    }

    protected final int a(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes, SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes) {
        assert (sFObjectStateConstants$ControllerTypes != null);
        assert (sFObjectStateConstants$ActiveDirectionTypes != null);
        ktu ktu2 = (ktu)jvU.get((Object)sFObjectStateConstants$ControllerTypes);
        if (ktu2 == null) {
            dkh.c(5, "SFAnimationManager", "getAnimationState() No AnimationStateController mapped to ControllerType " + (Object)((Object)sFObjectStateConstants$ControllerTypes));
            assert (false);
            return -1;
        }
        vz vz2 = ktu2.a(sFObjectStateConstants$ActiveDirectionTypes);
        if (vz2 == null) {
            return -1;
        }
        return vz2.oG();
    }

    protected abstract void c(int var1, String var2, String var3);

    protected final void K(SFGUID sFGUID, int n2) {
        assert (sFGUID != null);
        assert (n2 > 0);
        cdw cdw2 = (cdw)this.MessageDelegator.a(20481, this.GUID, sFGUID);
        cdw2.UL = n2;
        this.MessageDelegator.w(cdw2);
    }

    public static final int a(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                return 117440541;
            }
            case BOW: {
                return 117440741;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                return 117440557;
            }
            case KNIVES: {
                return 117440740;
            }
            case MAGIC_STAFF: {
                return 0x70000E7;
            }
            case POLEARM: {
                return 0x7000070;
            }
            case NATURAL_BOW: 
            case NATURAL_MAGIC_STAFF: 
            case NATURAL_MELEE: {
                return 65539;
            }
            case THROWABLE_WEAPON: {
                return 117440742;
            }
            case TOOL: {
                return 117440541;
            }
        }
        dkh.c(5, "SFAnimationManager", "getUnsheatheAnimationState() Invalid weapontype found: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }

    public static final int b(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                return 117440965;
            }
            case BOW: {
                return 117440969;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                return 117440966;
            }
            case KNIVES: {
                return 117440968;
            }
            case MAGIC_STAFF: {
                return 117440971;
            }
            case POLEARM: {
                return 117440967;
            }
            case NATURAL_BOW: 
            case NATURAL_MAGIC_STAFF: 
            case NATURAL_MELEE: {
                return 65539;
            }
            case THROWABLE_WEAPON: {
                return 117440970;
            }
            case TOOL: {
                return 117440965;
            }
        }
        dkh.c(5, "SFAnimationManager", "getSheatheAnimationState() Invalid weapontype found: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }
}

