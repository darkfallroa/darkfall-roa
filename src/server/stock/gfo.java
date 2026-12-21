// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;

public class gfo
extends jcn {
    private static final boolean Xi = false;
    private lyl hiJ = null;
    private boolean hiK = false;
    private int bnB = -1;
    private boolean hiL = false;

    public gfo(lyl lyl2) {
        super(lyl2);
        this.hiJ = lyl2;
    }

    @Override
    public bga qf() {
        return this.hiJ;
    }

    public void kd(boolean bl2) {
        this.hiK = bl2;
        if (this.hiK) {
            this.bOy();
        }
    }

    public void vW(int n2) {
        this.bnB = n2;
        if (this.bnB == -1) {
            this.hiL = false;
        }
    }

    public void xc() {
        keb keb2;
        if (!this.jvW) {
            return;
        }
        this.jvW = false;
        if (this.jvX) {
            this.jvX = false;
            return;
        }
        if (this.hiJ.vK().eS()) {
            this.hiJ.ph();
        }
        if (!((keb2 = this.hiJ.LI()).Xa() || keb2.bXY() || keb2.bXH() == 3 || this.bnB != -1 || this.hiK)) {
            return;
        }
        if (keb2.bYb()) {
            return;
        }
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.bdi();
        if (sFObjectStateConstants$ControllerTypes == null) {
            return;
        }
        if (sFObjectStateConstants$ControllerTypes == SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING) {
            this.bdv();
            return;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.a(sFObjectStateConstants$ControllerTypes, this.hiJ.LE());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        int n2 = this.a(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (n2 <= 0) {
            return;
        }
        if (this.hiK) {
            n2 = 590254;
        }
        if (this.bnB >= 0 && keb2.isAlive() && keb2.aYH() == 6) {
            if (this.hiL) {
                return;
            }
            int n3 = this.vX(this.bnB);
            if (n3 > 0) {
                n2 = n3;
                this.hiL = true;
            }
        }
        this.hiK = false;
        this.bnB = -1;
        this.BJ(n2);
    }

    private SFObjectStateConstants$ControllerTypes bdi() {
        keb keb2 = this.hiJ.LI();
        switch (keb2.bBF()) {
            case 2: {
                return SFObjectStateConstants$ControllerTypes.GANKMODE;
            }
            case 3: 
            case 4: {
                return SFObjectStateConstants$ControllerTypes.DEAD;
            }
        }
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
                dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Climbing) Unhandled movementmode found: '" + keb2.bXP() + "'");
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
                dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Crouch) Unhandled movementmode found: '" + keb2.bXP() + "'");
                return null;
            }
            case 4: {
                if (keb2.bXI() != 3) {
                    return SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING;
                }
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
                        dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted) Unhandled movementmode found: '" + keb2.bXP() + "'");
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
                    dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted Water) Invalid weaponmode found: '" + keb2.bXK() + "'");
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
                dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted Land) Invalid weaponmode found: '" + keb2.bXK() + "'");
                return null;
            }
            case 6: {
                boolean bl3 = false;
                boolean bl4 = false;
                switch (keb2.aYG()) {
                    case 1: 
                    case 2: {
                        bl3 = true;
                        break;
                    }
                    case 3: {
                        bl3 = false;
                        break;
                    }
                    case 4: {
                        bl4 = true;
                        break;
                    }
                    default: {
                        dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Unhandled movementmode found: '" + keb2.bXP() + "'");
                        return null;
                    }
                }
                switch (keb2.bXK()) {
                    case 1: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_WALK;
                        }
                        if (bl4) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.UNARMED_RUN;
                    }
                    case 2: {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                        if (sFInventoryConstants$WeaponTypes == null) {
                            dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) WeaponType is null.");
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
                                if (bl4) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT;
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
                                if (bl4) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN;
                            }
                            case POLEARM: {
                                if (bl3) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK;
                                }
                                if (bl4) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN;
                            }
                        }
                        dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Invalid WeaponType found: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                        return null;
                    }
                    case 3: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_WALK;
                        }
                        if (bl4) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.MAGIC_RUN;
                    }
                    case 4: {
                        if (bl3) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK;
                        }
                        if (bl4) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Invalid weaponmode found: '" + keb2.bXK() + "'");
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
                dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType(Swimming) Unhandled movementmode found: '" + keb2.bXP() + "'");
                return null;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "determineControllerType() Unhandled posturemode provided: '" + keb2.bXQ() + "'");
        return null;
    }

    @Override
    public void a(eyq eyq2) {
        if (eyq2.UL <= 0) {
            dkh.c(5, "SFAnimationManagerPlayer", "handleEmoteAnimationMessage() AnimationState is invalid.");
            return;
        }
        this.BJ(eyq2.UL);
        if (!this.hiJ.isServerObject()) {
            eyq2.l(this.GUID);
            eyq2.hD(this.hiJ.vK().atT().cjD());
            this.MessageDelegator.w(eyq2);
        }
    }

    public int bdj() {
        switch (this.hiJ.LI().bXK()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        return 218103931;
                    }
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        return 218103932;
                    }
                    case KNIVES: {
                        return 0xD0000D8;
                    }
                    case POLEARM: {
                        return 0xD00007D;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Invalid WeaponType provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Invalid weaponmode found: '" + this.hiJ.LI().bXS() + "'");
        dkh.c(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Can't block in the current weaponmode.");
        return -1;
    }

    public int bdk() {
        switch (this.hiJ.LI().bXK()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        return 1245520;
                    }
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        return 1245524;
                    }
                    case KNIVES: {
                        return 1245528;
                    }
                    case POLEARM: {
                        return 1245526;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Invalid WeaponType provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Invalid weaponmode found: '" + this.hiJ.LI().bXS() + "'");
        dkh.c(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Can't gank in the current weaponmode.");
        return -1;
    }

    public int bdl() {
        switch (this.hiJ.LI().bXK()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        return 1245519;
                    }
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        return 1245523;
                    }
                    case KNIVES: {
                        return 1245527;
                    }
                    case POLEARM: {
                        return 1245525;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Invalid WeaponType provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Invalid weaponmode found: '" + this.hiJ.LI().bXS() + "'");
        dkh.c(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Can't gank in the current weaponmode.");
        return -1;
    }

    public int bdm() {
        if (this.hiJ.vK().atw()) {
            return 16777630;
        }
        return 16777336;
    }

    public int bdn() {
        if (this.hiJ.vK().atw()) {
            return 16777631;
        }
        return 16777414;
    }

    public int bdo() {
        switch (this.hiJ.LI().bXK()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case KNIVES: {
                        return 16777650;
                    }
                    case POLEARM: {
                        return 0x10001B1;
                    }
                }
                if (SFInventoryConstants$WeaponTypes.isOneHandedWeapon(sFInventoryConstants$WeaponTypes)) {
                    return 16777647;
                }
                if (SFInventoryConstants$WeaponTypes.isTwoHandedWeapon(sFInventoryConstants$WeaponTypes)) {
                    return 0x10001B0;
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() Invalid weapontype provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() Invalid weaponmode found: '" + this.hiJ.LI().bXS() + "'");
        return -1;
    }

    public int bdp() {
        if (this.bdt()) {
            return 852222;
        }
        if (this.hiJ.LI().aYG() == 1) {
            return 852223;
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getMountAttackAnimationState() Wrong state to get mount attack.");
        return 852223;
    }

    public int bdq() {
        keb keb2 = this.hiJ.LI();
        if (keb2.aYH() == 4) {
            switch (keb2.bXI()) {
                case 1: {
                    return 0x1000107;
                }
                case 2: {
                    return 0x1000106;
                }
                case 3: {
                    return 0x1000060;
                }
            }
            dkh.c(5, "SFAnimationManagerPlayer", "getSinglehandAnimationState() Invalid leaningmode provided: '" + keb2.bXI() + "'");
            assert (false);
            return 16777310;
        }
        if (this.hiJ.vK().atw()) {
            return 16777628;
        }
        return 16777310;
    }

    public int bdr() {
        if (this.hiJ.vK().atw()) {
            return 16777629;
        }
        return 16777315;
    }

    public int bds() {
        switch (this.hiJ.LI().bXK()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case BOW: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        return 16777443;
                    }
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        return 0x10000DD;
                    }
                    case KNIVES: {
                        return 16777434;
                    }
                    case POLEARM: {
                        return 0x10000E0;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Invalid WeaponType provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Invalid weaponmode found: " + this.hiJ.LI().bXK());
        dkh.c(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Can't do whirlwind attack in the current weaponmode.");
        return -1;
    }

    public boolean bdt() {
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.bdi();
        if (sFObjectStateConstants$ControllerTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "isMountMovingBackwards() ControllerType is null.");
            return false;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.a(sFObjectStateConstants$ControllerTypes, this.hiJ.LE());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "isMountMovingBackwards() ActiveDirectionType is null.");
            return false;
        }
        switch (sFObjectStateConstants$ActiveDirectionTypes) {
            case ADT_BACKWARD: 
            case ADT_BACKWARD_AND_LEFT: 
            case ADT_BACKWARD_AND_RIGHT: {
                return true;
            }
        }
        return false;
    }

    public boolean bdu() {
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.bdi();
        if (sFObjectStateConstants$ControllerTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "isMountMovingForwards() ControllerType is null.");
            return false;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.a(sFObjectStateConstants$ControllerTypes, this.hiJ.LE());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "isMountMovingForwards() ActiveDirectionType is null.");
            return false;
        }
        switch (sFObjectStateConstants$ActiveDirectionTypes) {
            case ADT_FORWARD: 
            case ADT_FORWARD_AND_LEFT: 
            case ADT_FORWARD_AND_RIGHT: {
                return true;
            }
        }
        return false;
    }

    public void bdv() {
        keb keb2 = this.hiJ.LI();
        int n2 = keb2.bXI();
        block0 : switch (keb2.aYH()) {
            case 3: {
                break;
            }
            case 4: {
                switch (n2) {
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
                dkh.c(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid leaningmode while mounted: '" + bwm.jN(n2) + "'");
                assert (false);
                break;
            }
            case 6: {
                switch (n2) {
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
                dkh.c(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid leaningmode while standing: '" + bwm.jN(n2) + "'");
                assert (false);
                break;
            }
            default: {
                dkh.c(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid posturemode provided: '" + keb2.bXQ() + "'");
                return;
            }
        }
    }

    public void bdw() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
        if (sFInventoryConstants$WeaponTypes == null) {
            return;
        }
        int n2 = 0;
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case BOW: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                n2 = 0x10001C0;
                break;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                n2 = 16777662;
                break;
            }
            case KNIVES: {
                n2 = 16777661;
                break;
            }
            case POLEARM: {
                n2 = 16777663;
                break;
            }
            default: {
                dkh.c(5, "SFAnimationManagerPlayer", "startMeleeComboAnimation() Invalid weapontype provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return;
            }
        }
        this.EQ(n2);
    }

    public void bdx() {
        this.BJ(this.bdz());
    }

    public void bdy() {
        this.BJ(this.bdA());
    }

    private int vX(int n2) {
        keb keb2 = this.hiJ.LI();
        switch (this.hiJ.LI().bXK()) {
            case 1: 
            case 3: 
            case 4: {
                switch (n2) {
                    case 0: {
                        return 590242;
                    }
                    case 1: {
                        return 590243;
                    }
                    case 2: {
                        return 590244;
                    }
                    case 3: {
                        return 590245;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(UNARMED) Invalid directiontype provided: " + n2);
                return -1;
            }
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
                if (sFInventoryConstants$WeaponTypes == null) {
                    dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case BOW: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        switch (n2) {
                            case 0: {
                                return 590242;
                            }
                            case 1: {
                                return 590243;
                            }
                            case 2: {
                                return 590244;
                            }
                            case 3: {
                                return 590245;
                            }
                        }
                        dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(SINGLEHAND) Invalid directiontype provided: " + n2);
                        return -1;
                    }
                    case KNIVES: 
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        switch (n2) {
                            case 0: {
                                return 590246;
                            }
                            case 1: {
                                return 590247;
                            }
                            case 2: {
                                return 590248;
                            }
                            case 3: {
                                return 590249;
                            }
                        }
                        dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(2HANDED) Invalid directiontype provided: " + n2);
                        return -1;
                    }
                    case POLEARM: {
                        switch (n2) {
                            case 0: {
                                return 590250;
                            }
                            case 1: {
                                return 590251;
                            }
                            case 2: {
                                return 590252;
                            }
                            case 3: {
                                return 590253;
                            }
                        }
                        dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(HALBERD) Invalid directiontype provided: " + n2);
                        return -1;
                    }
                }
                dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() Invalid WeaponType provided: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        dkh.c(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() Invalid weaponmode found: " + this.hiJ.LI().bXK());
        return -1;
    }

    private int bdz() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGi();
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() WeaponType is null.");
            return -1;
        }
        if (this.hiJ.LI().bXY()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440965;
            }
            dkh.c(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() Invalid weapontype found while mounted: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
            return -1;
        }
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
        dkh.c(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() Invalid weapontype found: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }

    private int bdA() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.hiJ.vK().atA().bGh();
        if (sFInventoryConstants$WeaponTypes == null) {
            dkh.c(5, "SFAnimationManagerPlayer", "getUnsheatheAnimationState() WeaponType is null.");
            return -1;
        }
        if (this.hiJ.LI().bXY()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440541;
            }
            dkh.c(5, "SFAnimationManagerPlayer", "getUnsheatheAnimationState() Invalid weapontype found while mounted: " + (Object)((Object)sFInventoryConstants$WeaponTypes));
            return -1;
        }
        return gfo.a(sFInventoryConstants$WeaponTypes);
    }

    @Override
    protected final void c(int n2, String string, String string2) {
    }
}

