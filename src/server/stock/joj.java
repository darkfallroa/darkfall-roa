// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class joj
extends jcn {
    private static final boolean Xi = false;
    private xt jMU = null;

    public joj(xt xt2) {
        super(xt2);
        this.jMU = xt2;
    }

    @Override
    public bga qf() {
        return this.jMU;
    }

    public void xc() {
        if (!this.jvW) {
            return;
        }
        this.jvW = false;
        this.jMU.ph();
        keb keb2 = this.jMU.LI();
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
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.a(sFObjectStateConstants$ControllerTypes, this.jMU.LE());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        if (sFObjectStateConstants$ActiveDirectionTypes == SFObjectStateConstants$ActiveDirectionTypes.ADT_NONE && keb2.aYG() != 1) {
            return;
        }
        int n2 = this.a(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (n2 <= 0) {
            return;
        }
        this.BJ(n2);
    }

    private SFObjectStateConstants$ControllerTypes bdi() {
        keb keb2 = this.jMU.LI();
        switch (keb2.aYH()) {
            case 1: {
                return SFObjectStateConstants$ControllerTypes.ATTACHED;
            }
            case 2: {
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: {
                        return SFObjectStateConstants$ControllerTypes.CLIMBING;
                    }
                }
                return null;
            }
            case 3: {
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return SFObjectStateConstants$ControllerTypes.CROUCH_MOVEMENT;
                    }
                }
                return null;
            }
            case 4: {
                boolean bl2 = false;
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: {
                        bl2 = true;
                        break;
                    }
                    case 3: 
                    case 4: {
                        bl2 = false;
                        break;
                    }
                    default: {
                        return null;
                    }
                }
                if (keb2.Hi()) {
                    switch (keb2.bXK()) {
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
                switch (keb2.bXK()) {
                    case 1: 
                    case 3: {
                        if (bl2) {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MOUNTED_RUN;
                    }
                    case 2: {
                        if (bl2) {
                            return SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MOUNTED_MELEE_RUN;
                    }
                }
                return null;
            }
            case 6: {
                boolean bl3 = false;
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: {
                        bl3 = true;
                        break;
                    }
                    case 3: 
                    case 4: {
                        bl3 = false;
                        break;
                    }
                    default: {
                        return null;
                    }
                }
                switch (keb2.bXK()) {
                    case 1: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.UNARMED_RUN;
                    }
                    case 2: {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.jMU.pV().atA().bGh();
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
                                if (bl3) {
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
                                if (bl3) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN;
                            }
                            case POLEARM: {
                                if (bl3) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN;
                            }
                        }
                        return null;
                    }
                    case 3: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MAGIC_RUN;
                    }
                    case 4: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK;
                        }
                        return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN;
                    }
                }
                return null;
            }
            case 7: {
                switch (keb2.aYG()) {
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
    public void a(eyq eyq2) {
        if (eyq2.UL <= 0) {
            return;
        }
        this.BJ(eyq2.UL);
        if (!this.jMU.isServerObject()) {
            eyq2.l(this.GUID);
            eyq2.hD(this.jMU.pV().atT().cjD());
            this.MessageDelegator.w(eyq2);
        }
    }

    public int bdm() {
        return 16777336;
    }

    public int bdn() {
        return 16777414;
    }

    public int bdq() {
        return 16777310;
    }

    public int bdr() {
        return 16777315;
    }

    public void bM(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        keb keb2 = this.jMU.LI();
        block0 : switch (keb2.aYH()) {
            case 3: {
                break;
            }
            case 4: {
                switch (n3) {
                    case 1: {
                        this.BJ(262384);
                        break block0;
                    }
                    case 2: {
                        this.BJ(262385);
                        break block0;
                    }
                    case 3: {
                        this.bOy();
                        break block0;
                    }
                }
                break;
            }
            case 6: {
                switch (n3) {
                    case 1: {
                        this.BJ(262384);
                        break block0;
                    }
                    case 2: {
                        this.BJ(262385);
                        break block0;
                    }
                    case 3: {
                        this.bBG();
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

    public void bdy() {
        this.BJ(this.bdA());
    }

    private int bdA() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.jMU.pV().atA().bGh();
        if (sFInventoryConstants$WeaponTypes == null) {
            return -1;
        }
        if (this.jMU.LI().bXY()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440541;
            }
            dkh.c(5, "SFAnimationManagerGroundedMonster", "getUnsheatheAnimationState() Invalid weapontype found while mounted: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
            return -1;
        }
        return joj.a(sFInventoryConstants$WeaponTypes);
    }

    @Override
    protected final void c(int n2, String string, String string2) {
    }
}

