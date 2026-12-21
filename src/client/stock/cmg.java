// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ActiveDirectionTypes;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$ControllerTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.util.instrument.SFInstrumentType;

public class cmg
extends clz {
    private static final boolean qdx = false;
    private cog qdy = null;
    private boolean qdz = false;
    private int qea = -1;
    private boolean qeb = false;
    private final sno cnnp = new sno();
    private static final double cnnq = 0.25;
    private static final double cnnr = 1.0;
    private static final double cnns = 2.5;
    private static final double cnnt = 3.0;
    private double cnnu = -10.0;
    private volatile double cnnv = -10.0;
    private volatile boolean cnnw = false;
    private volatile SFInstrumentType cnnx = null;
    private volatile double cnny = -10.0;
    private volatile int cnnz = 0;
    private double clka = -3.0;
    private double clkb = -3.0;
    private double cmhr = -1.0;

    public cmg(cog cog2) {
        super(cog2);
        this.qdy = cog2;
    }

    @Override
    public cnx gld() {
        return this.qdy;
    }

    public void anp(boolean bl) {
        this.qdz = bl;
        if (this.qdz) {
            this.glb();
        }
    }

    public void bfi(int n) {
        this.qea = n;
        if (this.qea == -1) {
            this.qeb = false;
        }
    }

    public void bgf() {
        cnw cnw2;
        if (!this.qdf) {
            return;
        }
        this.qdf = false;
        if (this.qdg) {
            this.qdg = false;
            return;
        }
        if (this.qdy.gpr().hal()) {
            this.qdy.gmy();
        }
        if (!((cnw2 = this.qdy.goy()).dpb() || cnw2.goe() || cnw2.gni() == 3 || this.qea != -1 || this.qdz)) {
            return;
        }
        if (cnw2.goh()) {
            return;
        }
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.glf();
        if (sFObjectStateConstants$ControllerTypes == null) {
            return;
        }
        if (sFObjectStateConstants$ControllerTypes == SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING) {
            this.glw();
            return;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.aaa(sFObjectStateConstants$ControllerTypes, this.qdy.gou());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            return;
        }
        int n = this.aaa(sFObjectStateConstants$ControllerTypes, sFObjectStateConstants$ActiveDirectionTypes);
        if (n <= 0) {
            return;
        }
        if (this.qdz) {
            n = 590254;
        }
        if (this.qea >= 0 && cnw2.fnf() && cnw2.gnm() == 6) {
            if (this.qeb) {
                return;
            }
            int n2 = this.bfj(this.qea);
            if (n2 > 0) {
                n = n2;
                this.qeb = true;
            }
        }
        this.qdz = false;
        this.qea = -1;
        this.bff(n);
    }

    private SFObjectStateConstants$ControllerTypes glf() {
        cnw cnw2 = this.qdy.goy();
        switch (cnw2.gnk()) {
            case 2: {
                return SFObjectStateConstants$ControllerTypes.GANKMODE;
            }
            case 3: 
            case 4: {
                return SFObjectStateConstants$ControllerTypes.DEAD;
            }
        }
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
                nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Climbing) Unhandled movementmode found: '" + cnw2.gnt() + "'");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Crouch) Unhandled movementmode found: '" + cnw2.gnt() + "'");
                return null;
            }
            case 4: {
                if (cnw2.gnj() != 3) {
                    return SFObjectStateConstants$ControllerTypes.MOUNTED_LEANING;
                }
                boolean bl = false;
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        bl = true;
                        break;
                    }
                    case 4: {
                        bl = false;
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted) Unhandled movementmode found: '" + cnw2.gnt() + "'");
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
                    nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted Water) Invalid weaponmode found: '" + cnw2.gno() + "'");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Mounted Land) Invalid weaponmode found: '" + cnw2.gno() + "'");
                return null;
            }
            case 6: {
                boolean bl = false;
                boolean bl2 = false;
                switch (cnw2.gnl()) {
                    case 1: 
                    case 2: {
                        bl = true;
                        break;
                    }
                    case 3: {
                        bl = false;
                        break;
                    }
                    case 4: {
                        bl2 = true;
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Unhandled movementmode found: '" + cnw2.gnt() + "'");
                        return null;
                    }
                }
                switch (cnw2.gno()) {
                    case 1: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_WALK;
                        }
                        if (bl2) {
                            return SFObjectStateConstants$ControllerTypes.UNARMED_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.UNARMED_RUN;
                    }
                    case 2: {
                        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                        if (sFInventoryConstants$WeaponTypes == null) {
                            nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) WeaponType is null.");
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
                                if (bl2) {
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
                                if (bl) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_WALK;
                                }
                                if (bl2) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_SPRINT;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_TWO_HANDED_RUN;
                            }
                            case POLEARM: {
                                if (bl) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_WALK;
                                }
                                if (bl2) {
                                    return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_SPRINT;
                                }
                                return SFObjectStateConstants$ControllerTypes.MELEE_HALBERD_RUN;
                            }
                        }
                        nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Invalid WeaponType found: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                        return null;
                    }
                    case 3: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_WALK;
                        }
                        if (bl2) {
                            return SFObjectStateConstants$ControllerTypes.MAGIC_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.MAGIC_RUN;
                    }
                    case 4: {
                        if (bl) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_WALK;
                        }
                        if (bl2) {
                            return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_SPRINT;
                        }
                        return SFObjectStateConstants$ControllerTypes.MELEE_ONE_HANDED_RUN;
                    }
                }
                nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Standing) Invalid weaponmode found: '" + cnw2.gno() + "'");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType(Swimming) Unhandled movementmode found: '" + cnw2.gnt() + "'");
                return null;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "determineControllerType() Unhandled posturemode provided: '" + cnw2.gnu() + "'");
        return null;
    }

    private boolean ezb(int n) {
        Collection collection = SFGamelogicInfo.sdf().values();
        String string = rcs.aab(collection, n);
        if (string == null || string.length() == 0) {
            return false;
        }
        rct rct2 = rcq.cgq(string);
        if (rct2 != null ? rct2.cljo : rcq.wft().length == 0) {
            return false;
        }
        nlg nlg2 = null;
        if (rct2 != null) {
            nlg2 = new nmc(rct2.cljl);
        } else {
            for (Object v : collection) {
                if (((nfm)v).bsyu != n) continue;
                nlg2 = new nly("/" + ((nfm)v).bsyt);
            }
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nfb.cxpr.aad(nlg2)};
        this.MessageDelegator.abd(euj2);
        return true;
    }

    @Override
    public void aaa(fdz fdz2) {
        if (this.qdy.ano()) {
            cux cux2 = (cux)this.qdy.gpr();
            double d = this.MessageDelegator.fcs().TotalTime;
            SFInstrumentType sFInstrumentType = SFInstrumentType.fromPlayAnimState(fdz2.glg);
            SFInstrumentType sFInstrumentType2 = SFInstrumentType.fromHoldAnimState(fdz2.glg);
            if (sFInstrumentType2 != null) {
                if (!cmg.aaa(sFInstrumentType2, this.wxj(), this.cnnw, this.cnnx, this.cnny, this.cnnv, d)) {
                    return;
                }
            } else if (sFInstrumentType != null) {
                if (sFInstrumentType != this.wxj() || d < this.cnnv + 1.0) {
                    return;
                }
            } else if (rcs.esu(fdz2.glg)) {
                if (d < this.clkb + 1.0) {
                    return;
                }
                this.clkb = d;
            } else {
                String string = rcs.aab(SFGamelogicInfo.sdf().values(), fdz2.glg);
                if (string == null || string.length() > 0 && (cux2.bes() == null || !cux2.bes().wfs().ack(string, fdz2.glg))) {
                    return;
                }
                if (!cux2.had().iti() || d < this.clka + 3.0) {
                    return;
                }
                this.clka = d;
            }
        } else if (!fdz2.agvn && this.ezb(fdz2.glg)) {
            return;
        }
        if (fdz2.glg <= 0) {
            nhv.aav(5, "SFAnimationManagerPlayer", "handleEmoteAnimationMessage() AnimationState is invalid.");
            return;
        }
        this.bff(fdz2.glg);
        this.cnnz = cmg.ank(this.cnnz, fdz2.glg);
        if (SFInstrumentType.fromPlayAnimState(fdz2.glg) != null) {
            this.cnnv = this.MessageDelegator.fcs().TotalTime;
        } else if (SFInstrumentType.fromHoldAnimState(fdz2.glg) != null) {
            this.cnnx = SFInstrumentType.fromHoldAnimState(fdz2.glg);
            this.cnny = this.MessageDelegator.fcs().TotalTime;
            this.cnnw = true;
        }
        if (fdz2.agvn) {
            return;
        }
        if (this.qdy.ano()) {
            this.ezd(fdz2.glg);
        }
        if (!this.qdy.ano()) {
            fdz2.aal(this.GUID);
            fdz2.bfa(this.qdy.gpr().hbf().itt());
            this.MessageDelegator.abd(fdz2);
        }
    }

    @Override
    public void aaa(rsl rsl2) {
        if (rsl2.NoteIndex < 0) {
            if (!this.qdy.ano()) {
                if (rsl2.agvn) {
                    return;
                }
                if (rsl2.NoteIndex == -2) {
                    this.wxo();
                }
                rsl2.aal(this.GUID);
                rsl2.bfa(this.qdy.gpr().hbf().itt());
                this.MessageDelegator.abd(rsl2);
                return;
            }
            this.aab(rsl2);
            return;
        }
        SFInstrumentType sFInstrumentType = SFInstrumentType.fromId(rsl2.InstrumentId);
        if (sFInstrumentType == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "handlePlayNoteMessage() Unknown InstrumentId: " + rsl2.InstrumentId);
            return;
        }
        int n = rsl2.NoteIndex;
        if (!this.qdy.ano()) {
            if (this.wxj() != sFInstrumentType) {
                return;
            }
            SFVector3 sFVector3 = this.qdy.gpr().gdz().gav();
            rog.aaa(this.MessageDelegator, sFInstrumentType, n, sFVector3);
            if (rsl2.agvn) {
                return;
            }
            rsl2.aal(this.GUID);
            rsl2.bfa(this.qdy.gpr().hbf().itt());
            this.MessageDelegator.abd(rsl2);
            return;
        }
        if (!this.aaa(sFInstrumentType, n)) {
            return;
        }
        this.aab(sFInstrumentType, n);
    }

    private boolean aaa(SFInstrumentType sFInstrumentType, int n) {
        if (!this.cnnp.aot(this.MessageDelegator.fcs().TotalTime)) {
            return false;
        }
        if (!sng.aae(sFInstrumentType, n)) {
            nhv.aav(5, "SFAnimationManagerPlayer", "serverValidateNote() Note " + n + " is not playable on " + String.valueOf((Object)sFInstrumentType) + ".");
            return false;
        }
        SFInstrumentType sFInstrumentType2 = this.wxj();
        if (sFInstrumentType2 != sFInstrumentType) {
            nhv.aav(5, "SFAnimationManagerPlayer", "serverValidateNote() Note for " + String.valueOf((Object)sFInstrumentType) + " but the performer is playing " + String.valueOf((Object)sFInstrumentType2) + ".");
            return false;
        }
        return true;
    }

    public SFInstrumentType wxj() {
        if (this.qdy.gpr().hcb() == null) {
            return null;
        }
        return snh.aaa(this.qdy.gpr().hcb().wxs(), this.qdy.goy().fnf());
    }

    public double wxk() {
        return this.cnnv;
    }

    public void anj(int n, int n2) {
        if (this.wxj() == null) {
            this.wxo();
        }
    }

    public void wxl() {
        if (cmg.aaa(this.wxj(), this.cnnx)) {
            this.wxo();
        }
    }

    public static void afg(Object object) {
        if (!(object instanceof cuu)) {
            return;
        }
        cog cog2 = ((cuu)object).hfk();
        if (cog2 != null && cog2.gps() != null) {
            cog2.gps().wxl();
        }
    }

    public static boolean aaa(SFInstrumentType sFInstrumentType, SFInstrumentType sFInstrumentType2) {
        return sFInstrumentType == null || sFInstrumentType2 != null && sFInstrumentType != sFInstrumentType2;
    }

    public void ezc(int n) {
        if (n != 1) {
            this.wxo();
        }
    }

    public boolean wxm() {
        return this.wxn() != null;
    }

    public SFInstrumentType wxn() {
        if (this.qdy.gpr().hcb() == null) {
            return null;
        }
        cqd cqd2 = this.qdy.gpr().hcb().wxs();
        return cqd2 == null ? null : snh.fsp(cqd2.ResourceType);
    }

    public void wxo() {
        if (!cmg.aaa(this.cnnw, this.MessageDelegator.fcs().TotalTime, this.cnnv)) {
            return;
        }
        this.cnnw = false;
        this.cnnx = null;
        this.cnny = -10.0;
        this.cnnv = -10.0;
        int n = this.cnnz;
        this.cnnz = 0;
        this.eza(n);
    }

    public static int ank(int n, int n2) {
        if (SFInstrumentType.fromPlayAnimState(n2) != null || SFInstrumentType.fromHoldAnimState(n2) != null) {
            return n2;
        }
        return n;
    }

    public static boolean aaa(boolean bl, double d, double d2) {
        return bl || d < d2 + 2.5;
    }

    public static boolean aaa(SFInstrumentType sFInstrumentType, SFInstrumentType sFInstrumentType2, boolean bl, SFInstrumentType sFInstrumentType3, double d, double d2, double d3) {
        if (sFInstrumentType == null || sFInstrumentType != sFInstrumentType2) {
            return false;
        }
        boolean bl2 = bl && sFInstrumentType == sFInstrumentType3 && d >= d2;
        return !bl2 || d3 >= d + 3.0;
    }

    private void aab(rsl rsl2) {
        cdb cdb2 = this.qdy.gpr().hag().fgb();
        if (!(cdb2 instanceof cdx)) {
            return;
        }
        cdx cdx2 = (cdx)cdb2;
        if (rsl2.NoteIndex == -1) {
            double d = this.MessageDelegator.fcs().TotalTime;
            if (d < this.cnnu + 0.25) {
                return;
            }
            this.cnnu = d;
            if (!this.qdy.goy().fnf() || !this.wxm()) {
                return;
            }
            cqd cqd2 = this.qdy.gpr().hcb().wxs();
            if (cqd2 != null && cqd2.gph) {
                cdx2.wvy();
            }
        } else if (rsl2.NoteIndex == -2) {
            if (this.wxj() != null) {
                cdx2.fpv();
            } else {
                this.wxo();
            }
        }
    }

    private void aab(SFInstrumentType sFInstrumentType, int n) {
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.qdy.gpr().getGUID(), net.bpfx);
        gsk2.SpecialEffectType = SFSpecialEffectConstants.ago("se_instrument_note");
        gsk2.TargetObjectGUID = this.qdy.gpr().gdz().getGUID();
        gsk2.TargetPosition = this.qdy.gpr().gdz().gav();
        gsk2.InstrumentId = sFInstrumentType.smp();
        gsk2.NoteIndex = n;
        gsk2.bis(this.qdy.gpr().has().asi());
        this.MessageDelegator.abd(gsk2);
    }

    private void ezd(int n) {
        if (!(this.qdy.gpr() instanceof cux)) {
            return;
        }
        cux cux2 = (cux)this.qdy.gpr();
        aiq aiq2 = cux2.bes();
        if (aiq2 == null || aiq2.gxi() == null || cux2.gdz() == null || cux2.gdz().gav() == null) {
            return;
        }
        String string = aiq2.gxi().wmi();
        if (!rlp.clb(string)) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        int n2 = rlp.ezr(n);
        if (n2 == 0 && d >= this.cmhr) {
            return;
        }
        this.cmhr = n2 == 0 ? -1.0 : d + (double)rlp.ezs(n2);
        qbu.aab(aiq2.getGUID(), string, cux2.gdz().gav(), rlp.ezt(n2), this.MessageDelegator);
    }

    public int gln() {
        switch (this.qdy.goy().gno()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() WeaponType is null.");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Invalid WeaponType provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Invalid weaponmode found: '" + this.qdy.goy().gnw() + "'");
        nhv.aav(5, "SFAnimationManagerPlayer", "getBlockingAnimationState() Can't block in the current weaponmode.");
        return -1;
    }

    public int glo() {
        switch (this.qdy.goy().gno()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() WeaponType is null.");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Invalid WeaponType provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Invalid weaponmode found: '" + this.qdy.goy().gnw() + "'");
        nhv.aav(5, "SFAnimationManagerPlayer", "getGankAttackAnimationState() Can't gank in the current weaponmode.");
        return -1;
    }

    public int glp() {
        return 655443;
    }

    public int glq() {
        switch (this.qdy.goy().gno()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() WeaponType is null.");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Invalid WeaponType provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Invalid weaponmode found: '" + this.qdy.goy().gnw() + "'");
        nhv.aav(5, "SFAnimationManagerPlayer", "getGankChargeAnimationState() Can't gank in the current weaponmode.");
        return -1;
    }

    public int glg() {
        if (this.qdy.gpr().haa()) {
            return 16777630;
        }
        return 16777336;
    }

    public int glh() {
        if (this.qdy.gpr().haa()) {
            return 16777631;
        }
        return 16777414;
    }

    public int glr() {
        switch (this.qdy.goy().gno()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() WeaponType is null.");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() Invalid weapontype provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getMeleePowerAnimationState() Invalid weaponmode found: '" + this.qdy.goy().gnw() + "'");
        return -1;
    }

    public int gls() {
        if (this.glu()) {
            return 852222;
        }
        if (this.qdy.goy().gnl() == 1) {
            return 852223;
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getMountAttackAnimationState() Wrong state to get mount attack.");
        return 852223;
    }

    public int gli() {
        cnw cnw2 = this.qdy.goy();
        if (cnw2.gnm() == 4) {
            switch (cnw2.gnj()) {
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
            nhv.aav(5, "SFAnimationManagerPlayer", "getSinglehandAnimationState() Invalid leaningmode provided: '" + cnw2.gnj() + "'");
            assert (false);
            return 16777310;
        }
        if (this.qdy.gpr().haa()) {
            return 16777628;
        }
        return 16777310;
    }

    public int glj() {
        if (this.qdy.gpr().haa()) {
            return 16777629;
        }
        return 16777315;
    }

    public int glt() {
        switch (this.qdy.goy().gno()) {
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() WeaponType is null.");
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Invalid WeaponType provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Invalid weaponmode found: " + this.qdy.goy().gno());
        nhv.aav(5, "SFAnimationManagerPlayer", "getWhirlwindAnimationState() Can't do whirlwind attack in the current weaponmode.");
        return -1;
    }

    public boolean glu() {
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.glf();
        if (sFObjectStateConstants$ControllerTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "isMountMovingBackwards() ControllerType is null.");
            return false;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.aaa(sFObjectStateConstants$ControllerTypes, this.qdy.gou());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "isMountMovingBackwards() ActiveDirectionType is null.");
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

    public boolean glv() {
        SFObjectStateConstants$ControllerTypes sFObjectStateConstants$ControllerTypes = this.glf();
        if (sFObjectStateConstants$ControllerTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "isMountMovingForwards() ControllerType is null.");
            return false;
        }
        SFObjectStateConstants$ActiveDirectionTypes sFObjectStateConstants$ActiveDirectionTypes = this.aaa(sFObjectStateConstants$ControllerTypes, this.qdy.gou());
        if (sFObjectStateConstants$ActiveDirectionTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "isMountMovingForwards() ActiveDirectionType is null.");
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

    public void glw() {
        cnw cnw2 = this.qdy.goy();
        int n = cnw2.gnj();
        block0 : switch (cnw2.gnm()) {
            case 3: {
                break;
            }
            case 4: {
                switch (n) {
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
                nhv.aav(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid leaningmode while mounted: '" + SFObjectStateConstants.bfz(n) + "'");
                assert (false);
                break;
            }
            case 6: {
                switch (n) {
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
                nhv.aav(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid leaningmode while standing: '" + SFObjectStateConstants.bfz(n) + "'");
                assert (false);
                break;
            }
            default: {
                nhv.aav(5, "SFAnimationManagerPlayer", "startLeaningAnimation() Invalid posturemode provided: '" + cnw2.gnu() + "'");
                return;
            }
        }
    }

    public void glx() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
        if (sFInventoryConstants$WeaponTypes == null) {
            return;
        }
        int n = 0;
        switch (sFInventoryConstants$WeaponTypes) {
            case AXE: 
            case BOW: 
            case CLUB: 
            case SITHRA: 
            case SWORD: {
                n = 0x10001C0;
                break;
            }
            case GREATAXE: 
            case GREATCLUB: 
            case GREATSWORD: 
            case SIEGE_WEAPON: {
                n = 16777662;
                break;
            }
            case KNIVES: {
                n = 16777661;
                break;
            }
            case POLEARM: {
                n = 16777663;
                break;
            }
            default: {
                nhv.aav(5, "SFAnimationManagerPlayer", "startMeleeComboAnimation() Invalid weapontype provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return;
            }
        }
        this.bfg(n);
    }

    public void gly() {
        this.bff(this.glz());
    }

    public void glk() {
        this.bff(this.gll());
    }

    private int bfj(int n) {
        cnw cnw2 = this.qdy.goy();
        switch (this.qdy.goy().gno()) {
            case 1: 
            case 3: 
            case 4: {
                switch (n) {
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
                nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(UNARMED) Invalid directiontype provided: " + n);
                return -1;
            }
            case 2: {
                SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
                if (sFInventoryConstants$WeaponTypes == null) {
                    nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() WeaponType is null.");
                    return -1;
                }
                switch (sFInventoryConstants$WeaponTypes) {
                    case AXE: 
                    case BOW: 
                    case CLUB: 
                    case SITHRA: 
                    case SWORD: {
                        switch (n) {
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
                        nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(SINGLEHAND) Invalid directiontype provided: " + n);
                        return -1;
                    }
                    case KNIVES: 
                    case GREATAXE: 
                    case GREATCLUB: 
                    case GREATSWORD: 
                    case SIEGE_WEAPON: {
                        switch (n) {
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
                        nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(2HANDED) Invalid directiontype provided: " + n);
                        return -1;
                    }
                    case POLEARM: {
                        switch (n) {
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
                        nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState(HALBERD) Invalid directiontype provided: " + n);
                        return -1;
                    }
                }
                nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() Invalid WeaponType provided: " + String.valueOf(sFInventoryConstants$WeaponTypes));
                return -1;
            }
        }
        nhv.aav(5, "SFAnimationManagerPlayer", "getSideStepAnimationState() Invalid weaponmode found: " + this.qdy.goy().gno());
        return -1;
    }

    private int glz() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbs();
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() WeaponType is null.");
            return -1;
        }
        if (this.qdy.goy().goe()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440965;
            }
            nhv.aav(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() Invalid weapontype found while mounted: " + String.valueOf(sFInventoryConstants$WeaponTypes));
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
        nhv.aav(5, "SFAnimationManagerPlayer", "getSheatheAnimationState() Invalid weapontype found: " + String.valueOf(sFInventoryConstants$WeaponTypes));
        assert (false);
        return -1;
    }

    private int gll() {
        SFInventoryConstants$WeaponTypes sFInventoryConstants$WeaponTypes = this.qdy.gpr().haf().jbr();
        if (sFInventoryConstants$WeaponTypes == null) {
            nhv.aav(5, "SFAnimationManagerPlayer", "getUnsheatheAnimationState() WeaponType is null.");
            return -1;
        }
        if (this.qdy.goy().goe()) {
            if (SFInventoryConstants$WeaponTypes.isAllowedWhileMounted(sFInventoryConstants$WeaponTypes)) {
                return 117440541;
            }
            nhv.aav(5, "SFAnimationManagerPlayer", "getUnsheatheAnimationState() Invalid weapontype found while mounted: " + String.valueOf(sFInventoryConstants$WeaponTypes));
            return -1;
        }
        return cmg.aaa(sFInventoryConstants$WeaponTypes);
    }

    @Override
    protected final void aah(int n, String string, String string2) {
    }
}

