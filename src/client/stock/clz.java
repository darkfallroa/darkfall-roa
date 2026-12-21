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

public abstract class clz
extends cgf {
    protected static Map qdd = new EnumMap(SFObjectStateConstants$ControllerTypes.class);
    protected static Map qde = ner.rzk();
    protected boolean qdf = false;
    protected boolean qdg = false;

    public clz(cnx cnx2) {
    }

    public static final Map gkz() {
        return qdd;
    }

    public static final Map gla() {
        return qde;
    }

    public final void glb() {
        this.qdf = true;
    }

    public final void glc() {
        this.qdg = true;
    }

    public abstract cnx gld();

    public void aaa(fdz fdz2) {
        nhv.aav(5, "SFAnimationManager", "handleEmoteAnimationMessage() Nothing done in superclass: " + this.getClass().getSimpleName());
    }

    public void aaa(rsl rsl2) {
        nhv.aav(5, "SFAnimationManager", "handlePlayNoteMessage() Nothing done in superclass: " + this.getClass().getSimpleName());
    }

    public final void bff(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessage() AnimationState is invalid.");
            return;
        }
        if (this.gld().gmj() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessage() OwnerObject is null.");
            return;
        }
        if (this.gld().gmj().gdz() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessage() OwnerObject's meshobject is null.");
            return;
        }
        SFGUID sFGUID = this.gld().gmj().gdz().getGUID();
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, sFGUID);
        enh2.pou = n;
        this.MessageDelegator.abf(enh2);
    }

    public final void bfg(int n) {
        assert (this.gld().ano());
        if (n <= 0) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() AnimationState is invalid.");
            return;
        }
        if (this.gld().gmj() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() OwnerObject is null.");
            return;
        }
        if (this.gld().gmj().gdz() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStartMessageToClientAndServer() OwnerObject's meshobject is null.");
            return;
        }
        SFGUID sFGUID = this.gld().gmj().gdz().getGUID();
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, sFGUID);
        enh2.pou = n;
        this.MessageDelegator.abf(enh2);
        sFGUID = ((css)this.gld().gmj()).hbg().ity();
        enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, sFGUID);
        enh2.pou = n;
        this.MessageDelegator.abd(enh2);
    }

    public final void gle() {
        assert (this.gld().gmj() != null);
        if (this.gld().gmj().gdz() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStopMessage() OwnerObject's meshobject is null.");
            return;
        }
        eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.gld().gmj().gdz().getGUID());
        this.MessageDelegator.abf(eni2);
    }

    public final void eza(int n) {
        if (this.gld().gmj() == null || this.gld().gmj().gdz() == null) {
            nhv.aav(5, "SFAnimationManager", "sendAnimationStopMessage() OwnerObject or its meshobject is null.");
            return;
        }
        eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.gld().gmj().gdz().getGUID());
        eni2.afpz = n;
        this.MessageDelegator.abf(eni2);
    }

    protected final SFObjectStateConstants$ActiveDirectionTypes aaa(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes, boolean[] blArray) {
        assert (sFObjectStateConstants$ControllerTypes != null);
        cmt cmt2 = (cmt)qde.get((Object)sFObjectStateConstants$ControllerTypes);
        return cmt2.aab(blArray);
    }

    protected final int aaa(SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes, SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes) {
        assert (sFObjectStateConstants$ControllerTypes != null);
        assert (sFObjectStateConstants$ActiveDirectionTypes != null);
        cmi cmi2 = (cmi)qdd.get((Object)sFObjectStateConstants$ControllerTypes);
        if (cmi2 == null) {
            nhv.aav(5, "SFAnimationManager", "getAnimationState() No AnimationStateController mapped to ControllerType " + String.valueOf((Object)sFObjectStateConstants$ControllerTypes));
            assert (false);
            return -1;
        }
        cmj cmj2 = cmi2.aaa(sFObjectStateConstants$ActiveDirectionTypes);
        if (cmj2 == null) {
            return -1;
        }
        return cmj2.gmb();
    }

    protected abstract void aah(int var1, String var2, String var3);

    protected final void abr(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        assert (n > 0);
        gcf gcf2 = (gcf)this.MessageDelegator.aap(20481, this.GUID, sFGUID);
        gcf2.glg = n;
        this.MessageDelegator.abd(gcf2);
    }

    public static final int aaa(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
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
        nhv.aav(5, "SFAnimationManager", "getUnsheatheAnimationState() Invalid weapontype found: " + String.valueOf(sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }

    public static final int aab(SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes) {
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
        nhv.aav(5, "SFAnimationManager", "getSheatheAnimationState() Invalid weapontype found: " + String.valueOf(sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }
}

