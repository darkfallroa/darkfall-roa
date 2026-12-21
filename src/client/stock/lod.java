// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.input.gamelogic.SFCameraManager;
import spenefett.input.gamelogic.SFCameraManager$CameraControllerTypes;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.input.gamelogic.SFGamelogicActionHandler$States;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class lod
extends cgf
implements cuj {
    public static final int beba = 1;
    public static final int bebb = 2;
    public static final int bebc = 3;
    public static final int bebd = 4;
    private final SFCameraManager bebe;
    private final SFGamelogicActionHandler bebf;
    private cuv oxy = null;
    private final loc bebg;
    private final SFListItemTree bebh = SFGamelogicInfo.sbz();
    private boolean bebi = true;

    public lod(SFGamelogicActionHandler sFGamelogicActionHandler, SFCameraManager sFCameraManager) {
        this.bebe = sFCameraManager;
        this.bebf = sFGamelogicActionHandler;
        this.bebg = new loc(this.bebf);
    }

    public final cuv qje() {
        return this.oxy;
    }

    public final void aao(cuv cuv2) {
        this.oxy = cuv2;
    }

    public final loc qjf() {
        return this.bebg;
    }

    public final SFGUID qjg() {
        return ((cuc)this.oxy.haq()).hdp();
    }

    public final int qjh() {
        return ((cuc)this.oxy.haq()).hdv();
    }

    public final cnw qji() {
        if (this.oxy == null) {
            return null;
        }
        return this.oxy.hfk().goy();
    }

    public final void qjj() {
        float f;
        SFVector3 sFVector3 = null;
        if (this.bebg.qjc()) {
            f = lob.beaj;
            if (this.bebg.qjd()) {
                if (this.bebg.beav) {
                    f = lob.beak;
                } else {
                    assert (this.bebg.beaw);
                    f = lob.beai;
                }
            } else {
                f = lob.beaj;
            }
            f *= (float)this.MessageDelegator.fcs().FrameTime;
            sFVector3 = new SFVector3();
            if (this.bebg.qjl[0]) {
                sFVector3.x += f;
            }
            if (this.bebg.qjl[1]) {
                sFVector3.x -= f;
            }
            if (this.bebg.qjl[2]) {
                sFVector3.y -= f;
            }
            if (this.bebg.qjl[3]) {
                sFVector3.y += f;
            }
            if (this.bebg.qjl[4]) {
                sFVector3.z += f;
            }
            if (this.bebg.qjl[5]) {
                sFVector3.z -= f;
            }
        }
        if (sFVector3 != null) {
            f = sFVector3.x;
            float f2 = sFVector3.y;
            float f3 = sFVector3.z;
            sFVector3.x = -f2;
            sFVector3.y = f3;
            sFVector3.z = -f;
        } else {
            sFVector3 = SFVector3.ZERO;
        }
        if (this.oxy.gdz() != null && !this.oxy.hgd()) {
            SFVector3 sFVector32 = this.oxy.gdz().gax().akc(sFVector3);
            SFVector3 sFVector33 = this.oxy.gdz().gav();
            sFVector33.add(sFVector32);
            this.oxy.gdz().ado(sFVector33);
        }
    }

    public final void qjk() {
        boolean[] blArray = new boolean[6];
        System.arraycopy(this.bebg.qjl, 0, blArray, 0, blArray.length);
        if (this.bebg.beap) {
            blArray[5] = true;
        }
        if (this.bebg.bear) {
            this.bebg.beav = true;
        }
        if (this.bebg.beas) {
            // empty if block
        }
        if (this.bebg.beaq && !this.bebg.beaz.aib(this.MessageDelegator.fcs().TotalTime) && !this.bebg.beay.aia(this.MessageDelegator.fcs().TotalTime)) {
            blArray[0] = true;
        }
        if (blArray[0] && blArray[1]) {
            blArray[0] = false;
            blArray[1] = false;
        }
        if (blArray[2] && blArray[3]) {
            blArray[2] = false;
            blArray[3] = false;
        }
        if (blArray[4] && blArray[5]) {
            blArray[4] = false;
            blArray[5] = false;
        }
        int n = this.qjh();
        cnw cnw2 = this.qji();
        if (this.gpn()) {
            this.bebg.beaz.bdxp = false;
            this.bebg.beay.bdxp = false;
        } else if (cnw2.dpb() && n != 1 && n != 5) {
            this.bebg.beaz.bdxp = false;
            this.bebg.beay.bdxp = false;
        } else if (cnw2.goc()) {
            this.aal(blArray);
            this.bebg.beaz.bdxp = false;
            this.bebg.beay.bdxp = false;
        } else {
            this.aak(blArray);
            int n2 = this.bebg.beaz.qjq();
            if (n2 >= 0 && this.bebg.beaz.bdxp) {
                this.bebf.qix();
                this.bebg.beaz.bdxp = false;
                this.oxy.bin(n2);
            }
            if (this.bebg.beay.bdxp) {
                if (this.oxy.haf().jbw()) {
                    this.bebf.etu();
                    this.oxy.hau();
                }
                this.bebg.beay.bdxp = false;
            }
        }
        this.bebg.bean = this.bebg.beal;
        this.bebg.beao = this.bebg.beam;
        this.bebg.beas = false;
        this.bebg.beat = false;
    }

    private boolean aab(boolean[] blArray, int n) {
        for (int i = 0; i < n; ++i) {
            if (!blArray[i]) continue;
            return true;
        }
        return false;
    }

    private int qjl() {
        if (this.qji().goe()) {
            return SFSkillConstants.vyt;
        }
        return SFSkillConstants.vym;
    }

    private boolean aan(cnw cnw2) {
        if (cnw2.goe()) {
            return true;
        }
        int n = cnw2.gni();
        if (n != 5 && n != 1) {
            return true;
        }
        return this.bebg.beay.bdxp;
    }

    private int dkr(int n) {
        cnw cnw2 = this.qji();
        assert (!cnw2.goc());
        switch (cnw2.gnm()) {
            case 1: {
                int n2 = this.qjh();
                if (n2 == 1) {
                    return SFSkillConstants.vyy;
                }
                if (n2 == 5) {
                    return SFSkillConstants.vzd;
                }
                return -1;
            }
            case 2: {
                return SFSkillConstants.vyj;
            }
            case 3: {
                return SFSkillConstants.vyk;
            }
            case 4: {
                switch (n) {
                    case 2: {
                        return SFSkillConstants.vyw;
                    }
                    case 3: 
                    case 4: {
                        if (this.oxy.hab()) {
                            return SFSkillConstants.vyw;
                        }
                        if (this.oxy.hac()) {
                            return SFSkillConstants.vyw;
                        }
                        return SFSkillConstants.vyu;
                    }
                }
                return -1;
            }
            case 6: {
                switch (n) {
                    case 2: {
                        return SFSkillConstants.vzc;
                    }
                    case 3: {
                        return SFSkillConstants.vyx;
                    }
                    case 4: {
                        return SFSkillConstants.vyx;
                    }
                }
                return -1;
            }
        }
        return -1;
    }

    private int dks(int n) {
        cnw cnw2 = this.qji();
        assert (cnw2.goc());
        switch (cnw2.gnm()) {
            case 1: {
                int n2 = this.qjh();
                if (n2 == 1) {
                    return SFSkillConstants.vyy;
                }
                return -1;
            }
            case 2: {
                return SFSkillConstants.vyj;
            }
            case 4: {
                switch (n) {
                    case 2: 
                    case 3: 
                    case 4: {
                        return SFSkillConstants.vyn;
                    }
                }
                return -1;
            }
            case 7: {
                switch (n) {
                    case 2: 
                    case 3: 
                    case 4: {
                        return SFSkillConstants.vza;
                    }
                }
                return -1;
            }
        }
        return -1;
    }

    private void aak(boolean[] blArray) {
        assert (blArray != null);
        boolean bl = false;
        if (this.aab(blArray, 6)) {
            boolean bl2;
            boolean bl3;
            if (blArray[5]) {
                this.bebg.beal = 2;
            } else if (blArray[1]) {
                this.bebg.beal = 2;
            } else if (blArray[2] || blArray[3]) {
                this.bebg.beal = this.bebg.beaw ? 2 : 3;
            } else {
                if (this.qji() != null && this.qji().goe()) {
                    if (this.bebi) {
                        this.bebg.beav = false;
                        this.bebg.beaw = false;
                        this.bebi = false;
                    }
                } else {
                    this.bebi = true;
                }
                if (this.bebg.qjd()) {
                    assert (this.bebg.beav != this.bebg.beaw);
                    this.bebg.beal = this.bebg.beav ? 4 : 2;
                } else {
                    this.bebg.beal = 3;
                }
            }
            boolean bl4 = true;
            if (this.bebg.beas) {
                bl4 = true;
            } else if (!this.bebg.beax) {
                bl4 = true;
            } else if (this.bebg.beat) {
                bl4 = true;
            } else if (this.bebg.beal == this.bebg.bean) {
                bl4 = false;
            } else {
                bl3 = this.bebg.bean == 4 || this.bebg.bean == 3;
                bl2 = this.bebg.beal == 4 || this.bebg.beal == 3;
                bl4 = !bl3 || !bl2;
            }
            this.bebg.beam = this.dkr(this.bebg.beal);
            bl3 = this.bebg.beal == 4;
            bl2 = this.aac(blArray, 4);
            boolean bl5 = this.aac(blArray, 5);
            if (bl4) {
                if (!bl2 && !bl5) {
                    this.aaa(this.bebg.beam, blArray, bl3);
                    ActionObservers$EVENT.handleMovementActions(this.bebg.qjl, bl3);
                }
            } else {
                this.aab(this.bebg.beam, blArray, bl3);
                if (blArray[0]) {
                    ActionObservers$EVENT.handleMovementActions(this.bebg.qjl, bl3);
                }
            }
            cnw cnw2 = this.qji();
            if (this.bebg.qjl[4]) {
                if (cnw2.gnm() == 2) {
                    this.aaa(this.bebg.beam, blArray, bl3);
                } else if (this.aan(cnw2)) {
                    int n = this.qjl();
                    this.dkp(n);
                    ActionObservers$EVENT.JUMP.triggerEvent();
                }
                this.bebg.qjl[4] = false;
                bl = true;
            } else if (this.bebg.qjl[5]) {
                if (!this.bebg.bdxl && !cnw2.goe()) {
                    this.qjn();
                }
            } else {
                bl = true;
            }
            this.bebg.beax = !bl5;
        } else if (this.bebg.beax) {
            bl = true;
            this.bdv(this.bebg.beao);
            this.bebg.beax = false;
            this.bebg.beal = 1;
            this.bebg.beam = 0;
        } else {
            bl = true;
        }
        if (bl && this.bebg.bdxl && !this.bebg.beap) {
            this.qjo();
        }
    }

    private void aal(boolean[] blArray) {
        assert (blArray != null);
        if (this.aab(blArray, 6)) {
            this.bebg.beal = blArray[4] || blArray[5] ? 3 : (blArray[2] || blArray[3] ? 3 : (blArray[1] ? 3 : (this.bebg.beav ? 4 : 3)));
            boolean bl = !this.bebg.beax;
            this.bebg.beam = this.dks(this.bebg.beal);
            if (this.bebg.beam >= 0) {
                boolean bl2;
                boolean bl3 = bl2 = this.bebg.beal == 4;
                if (bl) {
                    this.aaa(this.bebg.beam, blArray, bl2);
                } else {
                    this.aab(this.bebg.beam, blArray, bl2);
                }
                this.bebg.beax = true;
            }
        } else if (this.bebg.beax) {
            this.bdv(this.bebg.beao);
            this.bebg.beax = false;
            this.bebg.beal = 1;
            this.bebg.beam = 0;
        }
    }

    private boolean gpn() {
        if (this.oxy == null) {
            return true;
        }
        return this.oxy.hfw().gpn();
    }

    private boolean qjm() {
        cnw cnw2 = this.oxy.hfk().goy();
        switch (cnw2.gno()) {
            case 1: 
            case 3: {
                return true;
            }
            case 2: {
                return !this.ldq();
            }
            case 4: {
                return false;
            }
        }
        nhv.aav(5, "SFPlayerMovementHandler", "isCreateFirstPersonCameraController() Unhandled weaponmode provided: '" + cnw2.gnw() + "'");
        return false;
    }

    private boolean ldq() {
        return this.oxy.haf().jbv();
    }

    private boolean aac(boolean[] blArray, int n) {
        for (int i = 0; i < 6; ++i) {
            if (!(i == n ? !blArray[i] : blArray[i])) continue;
            return false;
        }
        return true;
    }

    private void aaa(boolean bl, boolean[] blArray, int n) {
        StringBuilder stringBuilder = new StringBuilder();
        if (bl) {
            stringBuilder.append("Start [");
        } else {
            stringBuilder.append("Update [");
        }
        if (blArray[0]) {
            stringBuilder.append(" Forward");
        }
        if (blArray[1]) {
            stringBuilder.append(" Backward");
        }
        if (blArray[2]) {
            stringBuilder.append(" Left");
        }
        if (blArray[3]) {
            stringBuilder.append(" Right");
        }
        switch (n) {
            case 2: {
                stringBuilder.append(" ] Slow");
                break;
            }
            case 3: {
                stringBuilder.append(" ] Normal");
                break;
            }
            case 4: {
                stringBuilder.append(" ] Fast");
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaj(SFGUID sFGUID, int n, int n2) {
        assert (sFGUID != null);
        assert (n > 0);
        assert (n2 > 0);
        fsp fsp2 = (fsp)this.MessageDelegator.aap(2822, this.GUID, sFGUID);
        fsp2.hdp = n;
        fsp2.hdt = n2;
        this.MessageDelegator.abd(fsp2);
    }

    private void dkp(int n) {
        assert (n > 0);
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.oxy.getGUID());
        grh2.SkillType = n;
        this.MessageDelegator.abd(grh2);
    }

    private void bdv(int n) {
        assert (n > 0);
        grj grj2 = (grj)this.MessageDelegator.aap(4618, this.GUID, this.oxy.getGUID());
        grj2.SkillType = n;
        grj2.ajry = false;
        grj2.ajrz = false;
        this.MessageDelegator.abd(grj2);
    }

    private void qjn() {
        assert (!this.bebg.bdxl);
        this.aaj(this.oxy.getGUID(), 5, 3);
        this.bebg.bdxl = true;
        ActionObservers$EVENT.CROUCH.triggerEvent();
    }

    private void aaa(int n, boolean[] blArray, boolean bl) {
        assert (blArray != null);
        if (n <= 0) {
            return;
        }
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.oxy.getGUID());
        grh2.SkillType = n;
        grh2.ConfigType = 3;
        grh2.qjl = blArray;
        grh2.xoj = bl;
        this.MessageDelegator.abd(grh2);
    }

    private void qjo() {
        assert (this.bebg.bdxl);
        this.aaj(this.oxy.getGUID(), 5, 6);
        this.bebg.bdxl = false;
        ActionObservers$EVENT.CROUCH_STOP.triggerEvent();
    }

    private void qjp() {
        assert (this.bebg.beax);
        assert (this.bebg.beao > 0);
        this.bdv(this.bebg.beao);
        this.bebg.beax = false;
        this.bebg.beal = 1;
        this.bebg.beam = 0;
    }

    private void aab(int n, boolean[] blArray, boolean bl) {
        assert (blArray != null);
        if (n <= 0) {
            nhv.aav(5, "SFPlayerMovementHandler", "updateMovementSkill() SkillType is invalid.");
            return;
        }
        grl grl2 = (grl)this.MessageDelegator.aap(4619, this.GUID, this.oxy.getGUID());
        grl2.SkillType = n;
        grl2.ConfigType = 3;
        grl2.qjl = blArray;
        grl2.xoj = bl;
        this.MessageDelegator.abd(grl2);
    }

    @Override
    public void hfa() {
        this.bebg.beas = true;
    }

    @Override
    public void hfb() {
        this.bebg.beat = true;
    }

    @Override
    public final void bjo(int n) {
        switch (n) {
            case 1: 
            case 2: {
                break;
            }
            case 3: {
                if (this.bebe == null) break;
                this.bebe.abp(0.0f, 0.0f);
                break;
            }
            case 4: 
            case 5: {
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerMovementHandler", "notifyFlyingModeChanged() Unhandled flyingmode provided: '" + SFObjectStateConstants.bfy(n) + "'");
                return;
            }
        }
    }

    @Override
    public final void bij(int n) {
        switch (n) {
            case 1: {
                this.bebf.bid(this.qjm());
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                this.bebe.aaa(SFCameraManager$CameraControllerTypes.DEATH);
                break;
            }
            case 4: {
                break;
            }
            case 5: {
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerMovementHandler", "notifyLifeModeChanged() Unhandled lifemode provided: '" + SFObjectStateConstants.bga(n) + "'");
                return;
            }
        }
    }

    @Override
    public final void aab(int n, int n2, SFGUID sFGUID, int n3) {
        cnw cnw2 = this.qji();
        if (cnw2 == null) {
            nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged() ObjectState is null.");
            return;
        }
        if (this.bebg.beax) {
            this.qjp();
        }
        block0 : switch (n2) {
            case 1: {
                if (sFGUID == null) {
                    nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged(ATTACHED) ExternalObjectGUID is null.");
                    return;
                }
                switch (n3) {
                    case 1: {
                        this.bebe.aaa(SFCameraManager$CameraControllerTypes.BOAT);
                        this.bebe.bld(sFGUID);
                        break block0;
                    }
                    case 3: {
                        this.bebe.aaa(SFCameraManager$CameraControllerTypes.CANNON);
                        break block0;
                    }
                    case 5: {
                        this.bebe.aaa(SFCameraManager$CameraControllerTypes.GUNTANK_ALTERNATIVE_VIEW);
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged(ATTACHED) Invalid ExternalObjectType provided: " + n3);
                assert (false);
                return;
            }
            case 2: {
                break;
            }
            case 3: {
                this.bebe.bhw(true);
                break;
            }
            case 4: {
                if (sFGUID == null) {
                    nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged(MOUNTED) ExternalObjectGUID is null.");
                    return;
                }
                switch (n3) {
                    case 4: {
                        this.bebe.aaa(SFCameraManager$CameraControllerTypes.MOUNT);
                        break;
                    }
                    default: {
                        nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged(MOUNTED) Invalid ExternalObjectType provided: " + n3);
                        assert (false);
                        return;
                    }
                }
                this.bebe.bld(sFGUID);
                break;
            }
            case 5: {
                this.bebf.aaa(SFGamelogicActionHandler$States.RESTING);
                this.bebe.aaa(SFCameraManager$CameraControllerTypes.GANKMODE);
                break;
            }
            case 6: {
                if (cnw2.dpb()) {
                    assert (sFGUID != null);
                    n3 = 0;
                    sFGUID = null;
                } else if (cnw2.goe()) {
                    assert (sFGUID != null);
                    n3 = 0;
                    sFGUID = null;
                } else if (n == 5) {
                    this.bebf.aaa(SFGamelogicActionHandler$States.NORMAL);
                }
                boolean bl = this.qjm();
                if (bl) {
                    this.bebe.qhv();
                    break;
                }
                this.bebe.qhw();
                break;
            }
            case 7: {
                if (n != 4) break;
                boolean bl = this.qjm();
                if (bl) {
                    this.bebe.qhv();
                    break;
                }
                this.bebe.qhw();
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerMovementHandler", "notifyPostureModeChanged() Unhandled posturemode provided: '" + SFObjectStateConstants.bgc(n2) + "'");
                return;
            }
        }
        if (n == 3 || n2 == 7) {
            this.bebe.bhw(false);
        }
    }

    @Override
    public final void adk(int n, int n2) {
        cnw cnw2 = this.qji();
        if (cnw2 == null) {
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        switch (n) {
            case 3: 
            case 4: {
                bl2 = true;
            }
        }
        switch (n2) {
            case 1: {
                if (!bl2) break;
                bl = true;
                break;
            }
            case 2: {
                if (!bl2) break;
                bl = true;
                break;
            }
            case 3: {
                if (bl2) break;
                bl = true;
                break;
            }
            case 4: {
                if (bl2) break;
                bl = true;
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerMovementHandler", "notifyWaterContactModeChanged() Unhandled watercontactmode provided: '" + SFObjectStateConstants.bgd(n2) + "'");
                return;
            }
        }
        if (bl && this.bebg.beax) {
            assert (this.bebg.beao > 0);
            this.bdv(this.bebg.beao);
            this.bebg.beax = false;
            this.bebg.beal = 1;
            this.bebg.beam = 0;
        }
    }

    @Override
    public final void bjp(int n) {
        cnw cnw2 = this.qji();
        if (!cnw2.fnf()) {
            return;
        }
        if (this.bebf.qip() == SFGamelogicActionHandler$States.GANKMODE) {
            return;
        }
        block0 : switch (n) {
            case 1: 
            case 3: {
                switch (cnw2.gnm()) {
                    case 2: 
                    case 6: {
                        this.bebe.qhv();
                        break block0;
                    }
                    case 3: {
                        this.bebe.qhv();
                        this.bebe.bhw(true);
                        break block0;
                    }
                    case 4: {
                        break block0;
                    }
                    case 7: {
                        this.bebe.qhv();
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerMovementHandler", "notifyWeaponModeChanged() Unhandled posturemode provided in spell mode: " + cnw2.gnu());
                return;
            }
            case 2: {
                switch (cnw2.gnm()) {
                    case 2: 
                    case 3: 
                    case 6: {
                        if (this.ldq()) {
                            this.bebe.qhw();
                            break block0;
                        }
                        this.bebe.qhv();
                        break block0;
                    }
                    case 4: {
                        break block0;
                    }
                    case 7: {
                        if (this.ldq()) {
                            this.bebe.qhw();
                            break block0;
                        }
                        this.bebe.qhv();
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerMovementHandler", "notifyWeaponModeChanged() Unhandled posturemode provided in combat mode: " + cnw2.gnu());
                return;
            }
            case 4: {
                switch (cnw2.gnm()) {
                    case 3: 
                    case 6: {
                        this.bebe.qhw();
                        break block0;
                    }
                    case 4: {
                        break block0;
                    }
                    case 7: {
                        this.bebe.qhw();
                        break block0;
                    }
                }
                nhv.aav(5, "SFPlayerMovementHandler", "notifyWeaponModeChanged() Unhandled posturemode provided in tool mode: " + cnw2.gnu());
                return;
            }
            default: {
                nhv.aav(5, "SFPlayerMovementHandler", "notifyWeaponModeChanged() Unhandled weaponmode provided: '" + SFObjectStateConstants.bgg(n) + "'");
                return;
            }
        }
    }

    private nir blg(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            return null;
        }
        return ((SFPhysicalObject)sFObject).gdz().gax();
    }
}

