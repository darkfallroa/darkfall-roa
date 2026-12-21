// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class cmd
extends clz {
    private static final boolean qdr = false;
    private cnk qds = null;

    public cmd(cnk cnk2) {
        super(cnk2);
        this.qds = cnk2;
    }

    @Override
    public cnx gld() {
        return this.qds;
    }

    public void bgf() {
        if (!this.qdf) {
            return;
        }
        this.qdf = false;
        this.qds.gmy();
        cnw cnw2 = this.qds.goy();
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
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.aaa(sFObjectStateConstants$ControllerTypes, this.qds.gou());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        if (sFObjectStateConstants$ActiveDirectionTypes == SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE && cnw2.gnl() != 1) {
            return;
        }
        int n = this.aaa(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (n <= 0) {
            return;
        }
        this.bff(n);
    }

    private SFObjectStateConstants$ControllerTypes glf() {
        cnw cnw2 = this.qds.goy();
        switch (cnw2.gnm()) {
            case 1: {
                return SFObjectStateConstants$ControllerTypes.ATTACHED;
            }
            case 2: {
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: {
                        return SFObjectStateConstants$ControllerTypes.CLIMBING;
                    }
                }
                return null;
            }
            case 3: {
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT;
                    }
                }
                return null;
            }
            case 4: {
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
                if (cnw2.goc()) {
                    switch (cnw2.gno()) {
                        case 1: 
                        case 3: {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_SWIMMING;
                        }
                        case 2: {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_SWIMMING;
                        }
                    }
                    return null;
                }
                switch (cnw2.gno()) {
                    case 1: 
                    case 3: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MOUNTED_RUN;
                    }
                    case 2: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN;
                    }
                }
                return null;
            }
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
                switch (cnw2.gno()) {
                    case 1: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.UNARMED_RUN;
                    }
                    case 2: {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qds.gmw().haf().jbr();
                        if (sFInventoryConstants$WeaponTypes == null) {
                            return null;
                        }
                        switch (sFInventoryConstants$WeaponTypes) {
                            case AXE: 
                            case BOW: 
                            case CLUB: 
                            case KNIVES: 
                            case SITHRA: 
                            case SWORD: 
                            case THROWABLE_WEAPON: {
                                if (bl) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN;
                            }
                            case GREATAXE: 
                            case GREATCLUB: 
                            case GREATSWORD: 
                            case NATURAL_BOW: 
                            case NATURAL_MAGIC_STAFF: 
                            case NATURAL_MELEE: 
                            case SIEGE_WEAPON: {
                                if (bl) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN;
                            }
                            case POLEARM: {
                                if (bl) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN;
                            }
                        }
                        return null;
                    }
                    case 3: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MAGIC_RUN;
                    }
                    case 4: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN;
                    }
                }
                return null;
            }
            case 7: {
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return SFObjectStateConstants$ControllerTypes.SWIMMING_NORMAL;
                    }
                    case 4: {
                        return SFObjectStateConstants$ControllerTypes.SWIMMING_FAST;
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override
    public void aaa(fdz fdz2) {
        if (fdz2.glg <= 0) {
            return;
        }
        this.bff(fdz2.glg);
        if (!this.qds.ano()) {
            fdz2.aal(this.GUID);
            fdz2.bfa(this.qds.gmw().hbf().itt());
            this.MessageDelegator.abd(fdz2);
        }
    }

    public int glg() {
        return 16777336;
    }

    public int glh() {
        return 16777414;
    }

    public int gli() {
        return 16777310;
    }

    public int glj() {
        return 16777315;
    }

    public void ada(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        cnw cnw2 = this.qds.goy();
        block0 : switch (cnw2.gnm()) {
            case 3: {
                break;
            }
            case 4: {
                switch (n2) {
                    case 1: {
                        this.bff(262384);
                        break block0;
                    }
                    case 2: {
                        this.bff(262385);
                        break block0;
                    }
                    case 3: {
                        this.glb();
                        break block0;
                    }
                }
                break;
            }
            case 6: {
                switch (n2) {
                    case 1: {
                        this.bff(262384);
                        break block0;
                    }
                    case 2: {
                        this.bff(262385);
                        break block0;
                    }
                    case 3: {
                        this.gle();
                        break block0;
                    }
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    public void glk() {
        this.bff(this.gll());
    }

    private int gll() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qds.gmw().haf().jbr();
        if (sFInventoryConstants$WeaponTypes == null) {
            return -1;
        }
        if (this.qds.goy().goe()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440541;
            }
            nhv.aav(5, "SFAnimationManagerGroundedMonster", "getUnsheatheAnimationState() Invalid weapontype found while mounted: " + String.valueOf(sFInventoryConstants$WeaponTypes));
            return -1;
        }
        return cmd.aaa(sFInventoryConstants$WeaponTypes);
    }

    @Override
    protected final void aah(int n, String string, String string2) {
    }
}

