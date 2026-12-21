// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject$Aspects;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingGroupTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$TargetObjectTypes;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class kcf {
    private final Map csv = kvs.cgz();
    private final Map kiT = kvs.cgz();
    private final Map kiU = kvs.cgz();
    private final List kiV = kvs.Il(2);
    protected final List kiW = kvs.Il(2);
    private List kiX = kvs.cgy();
    protected final drx kiY;
    private dsi kiZ = null;
    private dsi kja = null;
    private nu kjb = null;
    private gxh kjc = null;
    private int aPE = 1;
    private float kjd = 0.0f;
    private float kje = 0.0f;
    private float kjf = 0.0f;
    private float kjg = 0.0f;
    private boolean kjh = false;
    protected static dux Xl = hsj.bvK();
    mw kji = null;

    public kcf(drx drx2) {
        this.kiY = drx2;
    }

    public final drx bWI() {
        return this.kiY;
    }

    public final knc bWJ() {
        assert (this.kiY instanceof knc);
        return (knc)this.kiY;
    }

    public final gxh bWK() {
        return this.kjc;
    }

    public final float bWL() {
        return this.kje;
    }

    public final float bWM() {
        return this.kjg;
    }

    public final boolean bWN() {
        int n2 = this.kiV.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            hcm hcm2 = (hcm)this.kiV.get(i2);
            if (arc.fe(hcm2.SkillType) || hcm2.SkillType == arc.aQG || hcm2.SkillType == arc.aQJ) continue;
            return false;
        }
        return true;
    }

    public abstract boolean isServerObject();

    public void bWO() {
        assert (this.kiY.getGUID() != null);
        this.kjc = new gxh(this);
        int n2 = this.kiY.br();
        dux dux2 = hsj.bvJ();
        boolean bl2 = dux2.isDescendant(n2, lft.kYd);
        boolean bl3 = dux2.isDescendant(n2, lft.kYg);
        if (!bl2 && !bl3) {
            return;
        }
        cex cex2 = (cex)dux2.pi(n2);
        String string = lft.Jv(n2);
        Map map2 = ezk.iG(string);
        if (map2 == null) {
            return;
        }
        this.kjf = this.g(map2, "AttachPoint Character Chest Center");
        this.kjg = this.g(map2, "AttachPoint Character Eye Center");
        if (dux2.isDescendant(n2, lft.kYg)) {
            this.kjd = this.g(map2, "AttachPoint Character Crouch Chest Center");
            this.kje = this.g(map2, "AttachPoint Character Crouch Eye Center");
        }
    }

    private float g(Map map2, String string) {
        assert (map2 != null);
        assert (string != null);
        dqc dqc2 = (dqc)map2.get(string);
        if (dqc2 == null) {
            return 1.5f;
        }
        float f2 = dqc2.kD().y;
        if (f2 <= 0.0f || f2 >= 10.0f) {
            return 1.5f;
        }
        return f2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(kor kor2, boolean bl2) {
        if (kor2 == null) {
            dkh.c(5, "SFSkillManager", "addSkill() Skill is null.");
            return;
        }
        if (kor2.gQ() <= 0) {
            dkh.c(5, "SFSkillManager", "addSkill() Skill has invalid skilltype.");
            return;
        }
        Integer n2 = new Integer(kor2.gQ());
        if (this.kiT.containsKey(n2)) {
            Integer n3 = (Integer)this.kiT.get(n2);
            this.kiT.put(n2, new Integer(n3 + 1));
            if (this.kiY != null && !this.kiY.isServerObject()) {
                // empty if block
            }
        } else {
            lfn[] lfnArray;
            kor2.a(this, bl2);
            if (kor2 instanceof loa && (lfnArray = this.Gu(kor2.gQ())) != null) {
                ((loa)kor2).a(lfnArray);
            }
            if (this.isServerObject() && kor2 instanceof bib) {
                lfnArray = (bib)kor2;
                fgx[] fgxArray = lfnArray.Nb();
                int n4 = fgxArray.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    fgxArray[i2].a(this, bl2);
                }
            }
            this.csv.put(n2, kor2);
            this.kiT.put(n2, 1);
            if (!this.isServerObject() && this.kiY.isInitialized()) {
                this.bp(kor2);
            }
        }
        this.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
    }

    public final boolean oG(int n2) {
        if (n2 <= 0) {
            return false;
        }
        return this.csv.containsKey(n2);
    }

    public final boolean lu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.ly(sFGUID) != null;
    }

    public final loa Go(int n2) {
        kor kor2 = this.jm(n2);
        if (kor2 == null) {
            return null;
        }
        if (kor2 instanceof loa) {
            return (loa)kor2;
        }
        return null;
    }

    public final loa lv(SFGUID sFGUID) {
        kor kor2 = this.ly(sFGUID);
        if (kor2 == null) {
            return null;
        }
        if (kor2 instanceof loa) {
            return (loa)kor2;
        }
        return null;
    }

    public final bib lw(SFGUID sFGUID) {
        for (kor kor2 : this.csv.values()) {
            if (!kor2.cU(sFGUID)) continue;
            return (bib)kor2;
        }
        return null;
    }

    public final SFGUID lx(SFGUID sFGUID) {
        for (kor kor2 : this.csv.values()) {
            if (!kor2.cU(sFGUID)) continue;
            return kor2.getGUID();
        }
        return null;
    }

    public final kor jm(int n2) {
        return (kor)this.csv.get(n2);
    }

    public final kor ly(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (kor kor2 : this.csv.values()) {
            if (!kor2.getGUID().equals(sFGUID)) continue;
            return kor2;
        }
        return null;
    }

    public final Map bWP() {
        return this.csv;
    }

    public final kor Gp(int n2) {
        if (n2 <= 0) {
            return null;
        }
        if (!this.csv.containsKey(n2)) {
            return null;
        }
        Integer n3 = new Integer(n2);
        Integer n4 = (Integer)this.kiT.get(n3);
        assert (n4 != null) : "No RefCount mapped to Skill '" + Xl.getName(n2) + "'";
        if (n4 > 1) {
            this.kiT.put(n3, new Integer(n4 - 1));
            return null;
        }
        kor kor2 = (kor)this.csv.remove(n3);
        assert (kor2 != null) : "No skill mapped to skilltype " + n2;
        this.kiT.remove(n3);
        this.a(SFPhysicalObject$Aspects.ASPECT_SKILLS);
        if (this.kiY != null) {
            // empty if block
        }
        return kor2;
    }

    protected void bp(kor kor2) {
    }

    public final int BO() {
        int n2 = this.aPE++;
        if (this.aPE > 1000000) {
            this.aPE = 1;
        }
        return n2;
    }

    public final void a(aeh aeh2) {
        Object object;
        if (aeh2.SkillType <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && aeh2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(aeh2.SkillType);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() Skill '" + Xl.getName(aeh2.SkillType) + "' was not found.");
            return;
        }
        if (this.isServerObject() && loa2.BO() != aeh2.hQ) {
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() Mismatching sessionIDs found for " + loa2);
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() Skill.SessionID=" + loa2.BO());
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() Message.SessionID=" + aeh2.hQ);
            return;
        }
        if (aeh2.SkillType == arc.aQT) {
            object = null;
            object = this.isServerObject() ? ((gyl)loa2).anD() : ((dbn)loa2).anD();
            int n2 = ((lmt[])object).length;
            for (int i2 = 0; i2 < n2; ++i2) {
                if (!(object[i2] instanceof ehg)) continue;
                ehg ehg2 = (ehg)object[i2];
                if (ehg2.aCO()) {
                    return;
                }
                ehg2.startTimer();
            }
        } else {
            dkh.c(5, "SFSkillManager", "handleSkillNotificationMessage() Notification for invalid skill provided: '" + loa2.getName() + "'");
        }
        if (!this.isServerObject()) {
            object = (lai)this;
            aeh2.l(this.kiY.getGUID());
            aeh2.hD(((lai)object).cjD());
            aeh2.hQ = loa2.BO();
            this.kiY.getMessageDelegator().w(aeh2);
        }
    }

    public final void a(ikw ikw2) {
        if (ikw2.SkillType <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() SkillType is invalid.");
            return;
        }
        if (ikw2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(ikw2.SkillType);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() Skill '" + Xl.getName(ikw2.SkillType) + "' was not found.");
            return;
        }
        if (!loa2.coc()) {
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() " + loa2.jK() + " is not running.");
            return;
        }
        if (loa2.BO() != ikw2.hQ) {
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() Mismatching sessionIDs found for " + loa2);
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() Skill.SessionID=" + loa2.BO());
            dkh.c(5, "SFSkillManager", "handleSkillNotStartedMessage() Message.SessionID=" + ikw2.hQ);
            return;
        }
        loa2.col();
    }

    public final void d(cgs cgs2) {
        if (cgs2.SkillType <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStartMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && cgs2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStartMessage() SessionID is invalid.");
            return;
        }
        boolean bl2 = this.a(cgs2.SkillType, cgs2);
        if (this.isServerObject() && !bl2) {
            SFGUID sFGUID = ((hdb)this).boz();
            ikw ikw2 = (ikw)this.kiY.getMessageDelegator().a(4628, this.kiY.getGUID(), sFGUID);
            ikw2.SkillType = cgs2.SkillType;
            ikw2.hQ = cgs2.hQ;
            this.kiY.getMessageDelegator().w(ikw2);
        }
    }

    public final void a(es es2) {
        if (es2.SkillType <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (es2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (es2.hR < 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() SkillState is invalid.");
            return;
        }
        loa loa2 = this.Go(es2.SkillType);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() Skill '" + Xl.getName(es2.SkillType) + "' was not found.");
            return;
        }
        if (!loa2.aIG()) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() " + loa2.jK() + " can't handle message.");
            return;
        }
        if (loa2.BO() != es2.hQ) {
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() Mismatching sessionIDs found for " + loa2);
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() Skill.SessionID=" + loa2.BO());
            dkh.c(5, "SFSkillManager", "handleSkillStateChangeMessage() Message.SessionID=" + es2.hQ);
            return;
        }
        loa2.b(es2);
    }

    public final void b(aow aow2) {
        if (aow2.SkillType <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillStopMessage() SkillType is invalid.");
            return;
        }
        this.a(aow2.SkillType, aow2);
    }

    public final void b(kfh kfh2) {
        int n2 = kfh2.SkillType;
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && kfh2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() Skill '" + Xl.getName(n2) + "' was not found.");
            return;
        }
        if (!loa2.isEnabled()) {
            return;
        }
        if (!loa2.cok()) {
            return;
        }
        if (this.isServerObject() && loa2.BO() != kfh2.hQ) {
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() Mismatching sessionIDs found for " + loa2);
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() Skill.SessionID=" + loa2.BO());
            dkh.c(5, "SFSkillManager", "handleSkillUpdateMessage() Message.SessionID=" + kfh2.hQ);
            return;
        }
        loa2.c(kfh2);
    }

    public final boolean Gq(int n2) {
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            return false;
        }
        return loa2.coc();
    }

    public final void a(String string, boolean bl2, lfn lfn2) {
        assert (string != null);
        assert (lfn2 != null);
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = lfn2.Ch();
        if (sFChatConstants$ChatNotificationType == null) {
            return;
        }
        if (this.kiY.KL()) {
            return;
        }
        if (lfn2.ckV().gQ() == arc.cJH) {
            if (lfn2 instanceof z) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NO_NEED_TO_PRAY, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_NO_NEED_TO_PRAY, new hbe[0]);
                return;
            }
            if (lfn2 instanceof fx) {
                vv vv2 = new vv(((fx)lfn2).eo());
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NOT_ENOUGH_GOLD, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_NOT_ENOUGH_GOLD, vv2);
                return;
            }
            if (lfn2 instanceof mbq) {
                fsj fsj2 = new fsj(lfn2.ckW()[0].h());
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_WAIT, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_WAIT, fsj2);
                return;
            }
            if (lfn2 instanceof car) {
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNSUCCESSFULL, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_UNSUCCESSFULL, new hbe[0]);
                return;
            }
            if (lfn2 instanceof kmj) {
                kmj kmj2 = (kmj)lfn2;
                lns lns2 = kmj2.getAttributeName() != null ? new lns(kmj2.getAttributeName()) : new lns("");
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_ATTRIBUTE_LOW, new hbe[0]);
                this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_ATTRIBUTE_LOW, lns2);
                return;
            }
            if (lfn2 instanceof lys) {
                switch (((lys)lfn2).ll()) {
                    case 4: 
                    case 5: {
                        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_STAND_STILL, new hbe[0]);
                        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_STAND_STILL, new hbe[0]);
                        break;
                    }
                    case 7: {
                        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNARMED, new hbe[0]);
                        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_TEMPLE_UNARMED, new hbe[0]);
                    }
                }
                return;
            }
            return;
        }
        if (bl2) {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_NOT_STARTED, new lns(string));
        } else {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_STOPPED, new lns(string));
        }
        this.d(sFChatConstants$ChatNotificationType, lfn2.ckW());
    }

    public final void l(loa loa2) {
        if (this.kiY.KL()) {
            return;
        }
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new lns(loa2.cdz()));
    }

    public final void m(loa loa2) {
        if (this.kiY.KL()) {
            return;
        }
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_SUCCESS, new lns(loa2.cdz()));
    }

    public final boolean a(int n2, cgs cgs2) {
        dll dll2;
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "startSkill() SkillType is invalid.");
            return false;
        }
        if (this.isServerObject() && cgs2.hQ <= 0) {
            dkh.c(5, "SFSkillManager", "startSkill() SessionID is invalid.");
            return false;
        }
        if (this.kiY.bu() == null) {
            dkh.c(5, "SFSkillManager", "startSkill() MeshObject is null for skillowner.");
            return false;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "startSkill() Skill '" + Xl.getName(n2) + "' was not found.");
            return false;
        }
        if (!loa2.isEnabled()) {
            dkh.c(5, "SFSkillManager", "startSkill() " + loa2.jK() + " is disabled.");
            return false;
        }
        if (this.Gs(n2)) {
            return false;
        }
        if (!loa2.coi()) {
            return false;
        }
        if (this.kiY instanceof dll && (dll2 = (dll)this.kiY).aqG() != null && dll2.aqG().k(loa2)) {
            return false;
        }
        if (this.kji != null) {
            this.kji.a(loa2);
        }
        loa2.e(cgs2);
        return true;
    }

    public final void a(int n2, aow aow2) {
        loa loa2;
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "stopSkill(2) SkillType is invalid.");
            return;
        }
        if (aow2 != null) {
            if (this.isServerObject() && aow2.hQ <= 0) {
                dkh.c(5, "SFSkillManager", "stopSkill(2) SessionID is invalid.");
                return;
            }
            if (aow2.aNl && aow2.hQ <= 0) {
                dkh.c(5, "SFSkillManager", "stopSkill(2) SessionID from server is invalid.");
                return;
            }
        }
        if ((loa2 = this.Go(n2)) == null) {
            dkh.c(5, "SFSkillManager", "stopSkill(2) Skill '" + Xl.getName(n2) + "' was not found.");
            return;
        }
        if (!loa2.coc()) {
            return;
        }
        if (aow2 == null || !aow2.aNl) {
            if (!loa2.coj()) {
                return;
            }
            if (aow2 != null && (this.isServerObject() || aow2.aNl) && loa2.BO() != aow2.hQ) {
                dkh.c(5, "SFSkillManager", "stopSkill(2) Mismatching sessionIDs found for " + loa2);
                dkh.c(5, "SFSkillManager", "stopSkill(2) Skill.SessionID=" + loa2.BO());
                dkh.c(5, "SFSkillManager", "stopSkill(2) Message.SessionID=" + aow2.hQ);
                return;
            }
        }
        if (this.kji != null) {
            this.kji.b(loa2);
        }
        loa2.a(aow2);
    }

    public final void lz(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, "SFSkillManager", "stopSkill(1) SkillGUID is invalid.");
            return;
        }
        loa loa2 = this.lv(sFGUID);
        if (loa2 == null) {
            dkh.c(5, "SFSkillManager", "stopSkill(1) Skill " + sFGUID + " was not found.");
            return;
        }
        if (loa2.gQ() == arc.aSW || Xl.isDescendant(loa2.gQ(), arc.aSD)) {
            if (!loa2.coc()) {
                dkh.c(5, "SFSkillManager", "stopSkill(1) " + loa2.jK() + " is not running.");
                return;
            }
            exv exv2 = this.kiY.getMessageDelegator();
            kas kas2 = (kas)exv2.a(4625, loa2.getGUID(), loa2.atT().cjD());
            kas2.SkillType = loa2.gQ();
            kas2.hQ = loa2.BO();
            kas2.jYc = false;
            exv2.d(kas2);
            return;
        }
        if (!loa2.coj()) {
            return;
        }
        if (this.kji != null) {
            this.kji.b(loa2);
        }
        loa2.a((aow)null);
    }

    public final void bsj() {
        for (kor kor2 : this.csv.values()) {
            if (!(kor2 instanceof loa)) continue;
            ((loa)kor2).col();
        }
    }

    protected abstract SFGUID boA();

    public final void a(int n2, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingTypes == null) {
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() BlockingType is null.");
            return;
        }
        hcm hcm2 = new hcm(n2, sFSkillConstants$BlockingTypes);
        int n3 = this.c(n2, sFSkillConstants$BlockingTypes);
        if (n3 >= 0) {
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() Session blockingitem is already registered.");
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() Old: " + this.kiV.get(n3));
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() New: " + hcm2);
            return;
        }
        if (SFSkillConstants$BlockingTypes.canExistOnlyOne(sFSkillConstants$BlockingTypes) && (n3 = this.a(sFSkillConstants$BlockingTypes)) >= 0) {
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() Session blockingitem is already registered.");
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() Old: " + this.kiV.get(n3));
            dkh.c(5, "SFSkillManager", "registerSessionBlocking() New: " + hcm2);
            return;
        }
        this.kiV.add(hcm2);
    }

    public final void b(int n2, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "unregisterSessionBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingTypes == null) {
            dkh.c(5, "SFSkillManager", "unregisterSessionBlocking() BlockingType is null.");
            return;
        }
        int n3 = this.c(n2, sFSkillConstants$BlockingTypes);
        if (n3 < 0) {
            dkh.c(5, "SFSkillManager", "unregisterSessionBlocking() Could not find session blockingitem.");
            dkh.c(5, "SFSkillManager", "unregisterSessionBlocking() '" + Xl.getName(n2) + "' " + (Object)((Object)sFSkillConstants$BlockingTypes));
            return;
        }
        hcm hcm2 = (hcm)this.kiV.remove(n3);
    }

    protected final boolean Gr(int n2) {
        if (this.kiV.isEmpty()) {
            return false;
        }
        int n3 = this.kiV.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hcm hcm2 = (hcm)this.kiV.get(i2);
            if (!hcm2.a(n2, this)) continue;
            return true;
        }
        return false;
    }

    private int a(SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        assert (sFSkillConstants$BlockingTypes != null);
        return this.c(0, sFSkillConstants$BlockingTypes);
    }

    private int c(int n2, SFSkillConstants$BlockingTypes sFSkillConstants$BlockingTypes) {
        assert (sFSkillConstants$BlockingTypes != null);
        int n3 = this.kiV.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hcm hcm2 = (hcm)this.kiV.get(i2);
            if (hcm2.hTj != sFSkillConstants$BlockingTypes || n2 <= 0 || hcm2.SkillType != n2) continue;
            return i2;
        }
        return -1;
    }

    public final void a(int n2, double d2, double d3, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() TimeStart is invalid.");
            return;
        }
        if (d3 <= 0.0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() Timeout is invalid.");
            return;
        }
        if (d2 >= d3) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() TimeStart >= Timeout.");
            return;
        }
        if (n3 < 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(n3);
        hkq hkq2 = new hkq(n2, d2, d3, sFSkillConstants$BlockingGroupTypes);
        int n4 = this.b(n2, sFSkillConstants$BlockingGroupTypes);
        if (n4 >= 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() Timed blockingitem is already registered.");
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() Old: " + this.kiW.get(n4));
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedGroup() New: " + hkq2);
            return;
        }
        this.kiW.add(hkq2);
        this.a(hkq2);
    }

    public final void b(int n2, double d2, double d3, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() SkillType is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() TimeStart is invalid.");
            return;
        }
        if (d3 <= 0.0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() Timeout is invalid.");
            return;
        }
        if (d2 >= d3) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() TimeStart >= Timeout.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() BlockingSkillType is invalid.");
            return;
        }
        cda cda2 = new cda(n2, d2, d3, n3);
        int n4 = this.bS(n2, n3);
        if (n4 >= 0) {
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() Timed blockingitem is already registered.");
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() Old: " + this.kiW.get(n4));
            dkh.c(5, "SFSkillManager", "createBlockingItemTimedSingle() New: " + cda2);
            return;
        }
        this.kiW.add(cda2);
        this.a(cda2);
    }

    public final void a(int n2, double d2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes, boolean bl2) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "registerTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c(5, "SFSkillManager", "registerTimedGroupBlocking() TimerLength is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingGroupTypes == null) {
            dkh.c(5, "SFSkillManager", "registerTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        double d3 = this.kiY.getMessageDelegator().yx().TotalTime;
        double d4 = d3 + d2;
        hkq hkq2 = new hkq(n2, d3, d4, sFSkillConstants$BlockingGroupTypes, bl2);
        int n3 = this.b(n2, sFSkillConstants$BlockingGroupTypes);
        if (n3 >= 0) {
            hkq hkq3 = (hkq)this.kiW.remove(n3);
            this.b(hkq3);
        }
        this.kiW.add(hkq2);
        this.a(hkq2);
    }

    public final void a(int n2, double d2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() TimerLength is invalid.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        double d3 = this.kiY.getMessageDelegator().yx().TotalTime;
        double d4 = d3 + d2;
        cda cda2 = new cda(n2, d3, d4, n3);
        int n4 = this.bS(n2, n3);
        if (n4 >= 0) {
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() Timed blockingitem is already registered.");
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() Old: " + this.kiW.get(n4));
            dkh.c(5, "SFSkillManager", "registerTimedSingleBlocking() New: " + cda2);
            return;
        }
        this.kiW.add(cda2);
        this.a(cda2);
    }

    public final void bQ(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "removeBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (n3 < 0) {
            dkh.c(5, "SFSkillManager", "removeBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes = SFSkillConstants$BlockingGroupTypes.getBlockingGroupType(n3);
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n2 || !(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.emb != sFSkillConstants$BlockingGroupTypes) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    public final void a(int n2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "unregisterTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (sFSkillConstants$BlockingGroupTypes == null) {
            dkh.c(5, "SFSkillManager", "unregisterTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n2 || !(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.emb != sFSkillConstants$BlockingGroupTypes) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    public final void bR(int n2, int n3) {
        if (n2 <= 0) {
            dkh.c(5, "SFSkillManager", "unregisterTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (n3 <= 0) {
            dkh.c(5, "SFSkillManager", "unregisterTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n2 || !(hoz2 instanceof cda)) continue;
            cda cda2 = (cda)hoz2;
            if (cda2.dyO != n3) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    protected final hoz a(hoz hoz2, int n2) {
        assert (hoz2 != null);
        assert (n2 > 0);
        if (this.kiW.isEmpty()) {
            return null;
        }
        hoz hoz3 = null;
        int n3 = this.kiW.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hoz hoz4 = (hoz)this.kiW.get(i2);
            if (hoz4 == hoz2 || !hoz4.kU(n2)) continue;
            if (hoz3 == null) {
                hoz3 = hoz4;
                continue;
            }
            if (!(hoz3.mM < hoz4.mM)) continue;
            hoz3 = hoz4;
        }
        return hoz3;
    }

    protected void a(hoz hoz2) {
    }

    protected void b(hoz hoz2) {
    }

    protected final boolean Gs(int n2) {
        if (this.Gr(n2)) {
            return true;
        }
        return this.Gt(n2);
    }

    protected final boolean Gt(int n2) {
        if (this.kiW.isEmpty()) {
            return false;
        }
        int n3 = this.kiW.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hoz hoz2 = (hoz)this.kiW.get(i2);
            if (!hoz2.kU(n2)) continue;
            if (hoz2 instanceof hkq) {
                // empty if block
            }
            return true;
        }
        return false;
    }

    private void bE(double d2) {
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.mM > d2) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    private int b(int n2, SFSkillConstants$BlockingGroupTypes sFSkillConstants$BlockingGroupTypes) {
        assert (n2 > 0);
        assert (sFSkillConstants$BlockingGroupTypes != null);
        int n3 = this.kiW.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            hoz hoz2 = (hoz)this.kiW.get(i2);
            if (!(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.SkillType != n2 || hkq2.emb != sFSkillConstants$BlockingGroupTypes) continue;
            return i2;
        }
        return -1;
    }

    private int bS(int n2, int n3) {
        assert (n2 > 0);
        assert (n3 > 0);
        int n4 = this.kiW.size();
        for (int i2 = 0; i2 < n4; ++i2) {
            hoz hoz2 = (hoz)this.kiW.get(i2);
            if (!(hoz2 instanceof cda)) continue;
            cda cda2 = (cda)hoz2;
            if (cda2.SkillType != n2 || cda2.dyO != n3) continue;
            return i2;
        }
        return -1;
    }

    private void bWQ() {
        while (!this.kiW.isEmpty()) {
            hoz hoz2;
            hoz hoz3 = (hoz)this.kiW.get(0);
            if (hoz3 instanceof hkq) {
                hoz2 = (hkq)hoz3;
                this.a(hoz2.SkillType, hoz2.emb);
                continue;
            }
            hoz2 = (cda)hoz3;
            this.bR(((cda)hoz2).SkillType, ((cda)hoz2).dyO);
        }
    }

    public void cleanUp() {
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.kjb != null) {
            this.kjb.doTick(sFGameTime);
        }
        if (!this.kiW.isEmpty()) {
            this.bE(sFGameTime.TotalTime);
        }
    }

    public final nu bWR() {
        if (this.kjb == null) {
            this.kjb = new nu(this, this.kiY.getMessageDelegator().yx());
        }
        return this.kjb;
    }

    public final lfn[] Gu(int n2) {
        int n3 = this.kiX.size();
        for (int i2 = 0; i2 < n3; ++i2) {
            cmp cmp2 = (cmp)this.kiX.get(i2);
            if (!Xl.isDescendant(n2, cmp2.SkillType)) continue;
            return cmp2.dMO;
        }
        cmp cmp3 = lji.KS(n2);
        if (cmp3 == null) {
            return null;
        }
        cmp3 = cmp3.ahg();
        if (!this.isServerObject()) {
            cmp3.ahh();
        }
        this.kiX.add(cmp3);
        return cmp3.dMO;
    }

    public final void c(efc efc2) {
        assert (efc2 != null);
        if (efc2.aBD()) {
            dkh.c(5, "SFSkillManager", "addSkillExtension() Extension contains duplicate extensiontypes.");
            dkh.c(5, "SFSkillManager", "addSkillExtension() " + efc2);
            return;
        }
        efc efc3 = (efc)this.kiU.get(efc2.SkillType);
        if (efc3 == null) {
            this.kiU.put(efc2.SkillType, efc2);
            if (this.isServerObject()) {
                this.a(3, efc2);
                ((beo)this.kiY).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
            return;
        }
        if (efc3.fil.length > efc2.fil.length) {
            assert (efc3.fil.length == 2);
            assert (efc2.fil.length == 1);
            int n2 = efc2.qe(0);
            int n3 = efc3.qd(n2);
            SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType = efc3.fil[n3];
            efc3.fil[n3] = efc2.fil[0];
            if (this.isServerObject()) {
                efc efc4 = new efc(efc2.SkillType, sFSkillExtension$ExtensionType);
                this.a(4, efc3);
                ((beo)this.kiY).Ky().b(efc4);
                ((beo)this.kiY).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(null, efc2)) {
                    this.bWT();
                }
            }
        } else if (efc3.fil.length < efc2.fil.length) {
            assert (efc3.fil.length == 1);
            assert (efc2.fil.length == 2);
            this.kiU.put(efc2.SkillType, efc2);
            if (this.isServerObject()) {
                this.a(4, efc2);
                ((beo)this.kiY).Ky().b(efc3);
                ((beo)this.kiY).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
        } else if (efc3.qe(0) == efc2.qe(0)) {
            this.kiU.put(efc2.SkillType, efc2);
            if (this.isServerObject()) {
                this.a(4, efc2);
                ((beo)this.kiY).Ky().b(efc3);
                ((beo)this.kiY).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
        } else {
            SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[]{efc3.fil[0], efc2.fil[0]};
            efc efc5 = new efc(efc2.SkillType, sFSkillExtension$ExtensionTypeArray);
            this.kiU.put(efc2.SkillType, efc5);
            if (this.isServerObject()) {
                this.a(4, efc5);
                ((beo)this.kiY).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc5)) {
                    this.bWT();
                }
            }
        }
    }

    public final boolean e(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        efc efc2 = (efc)this.kiU.get(n2);
        if (efc2 == null) {
            return false;
        }
        return efc2.d(sFSkillExtension$ExtensionType);
    }

    public final void e(int n2, int[] nArray) {
        assert (n2 > 0);
        assert (nArray != null);
        assert (nArray.length > 0);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            sFSkillExtension$ExtensionTypeArray[i2] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i2]);
            if (sFSkillExtension$ExtensionTypeArray[i2] != null) continue;
            dkh.c(5, "SFSkillManager", "createSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i2]);
            return;
        }
        this.c(new efc(n2, sFSkillExtension$ExtensionTypeArray));
    }

    public final jgj[] Gv(int n2) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillManager", "getSkillExtensionData() SkillType is invalid.");
            return null;
        }
        ArrayList arrayList = kvs.Il(2);
        int n3 = n2;
        while (n3 != 0) {
            efc efc2 = (efc)this.kiU.get(n3);
            if (efc2 != null) {
                int n4 = efc2.fil.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    arrayList.add(new jgj(efc2.SkillType, efc2.fil[i2]));
                }
            }
            n3 = Xl.ph(n3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toArray(new jgj[arrayList.size()]);
    }

    public final Map bWS() {
        return this.kiU;
    }

    public final int[] Gw(int n2) {
        kpw kpw2 = this.kiY.oI(n2);
        if (kpw2 == null || kpw2.iXp == null) {
            return null;
        }
        int[] nArray = new int[kpw2.iXp.length];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            nArray[i2] = kpw2.iXp[i2].fmD.ordinal();
        }
        return nArray;
    }

    public final void b(int n2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length == 1 || sFSkillExtension$ExtensionTypeArray.length == 2) : sFSkillExtension$ExtensionTypeArray.length;
        efc efc2 = (efc)this.kiU.get(n2);
        if (efc2 == null) {
            dkh.c(5, "SFSkillManager", "removeSkillExtension() Could not find skillextension for skill '" + Xl.getName(n2) + "'");
            return;
        }
        if (sFSkillExtension$ExtensionTypeArray.length == 2) {
            this.kiU.remove(n2);
            if (this.isServerObject()) {
                this.a(5, efc2);
                ((beo)this.kiY).Ky().b(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.d(efc2)) {
                    this.bWT();
                }
            }
            return;
        }
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray2 = efc2.e(sFSkillExtension$ExtensionTypeArray[0]);
        if (sFSkillExtension$ExtensionTypeArray2.length == 0) {
            this.kiU.remove(n2);
            if (this.isServerObject()) {
                this.a(5, efc2);
                ((beo)this.kiY).Ky().b(efc2);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.d(efc2)) {
                    this.bWT();
                }
            }
        } else {
            efc efc3 = new efc(n2, sFSkillExtension$ExtensionTypeArray2);
            this.kiU.put(efc3.SkillType, efc3);
            efc efc4 = new efc(n2, sFSkillExtension$ExtensionTypeArray[0]);
            if (this.isServerObject()) {
                this.a(4, efc3);
                ((beo)this.kiY).Ky().b(efc4);
            } else {
                this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc2, efc3)) {
                    this.bWT();
                }
            }
        }
    }

    public final void f(int n2, int[] nArray) {
        assert (!this.isServerObject());
        assert (n2 > 0);
        assert (nArray != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            sFSkillExtension$ExtensionTypeArray[i2] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i2]);
            if (sFSkillExtension$ExtensionTypeArray[i2] != null) continue;
            dkh.c(5, "SFSkillManager", "removeSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i2]);
            return;
        }
        this.b(n2, sFSkillExtension$ExtensionTypeArray);
    }

    public final efc f(int n2, SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        if (n2 < 0) {
            dkh.c(5, "SFSkillManager", "searchForSkillExtension() SkillType is invalid.");
            return null;
        }
        int n3 = n2;
        while (n3 > 0) {
            efc efc2 = (efc)this.kiU.get(n3);
            if (efc2 != null) {
                int n4 = efc2.fil.length;
                for (int i2 = 0; i2 < n4; ++i2) {
                    if (efc2.fil[i2] != sFSkillExtension$ExtensionType) continue;
                    return efc2;
                }
            }
            n3 = Xl.ph(n3);
        }
        return null;
    }

    public final void c(int n2, SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray) {
        assert (!this.isServerObject());
        assert (n2 > 0);
        assert (sFSkillExtension$ExtensionTypeArray != null);
        assert (sFSkillExtension$ExtensionTypeArray.length == 1 || sFSkillExtension$ExtensionTypeArray.length == 2) : sFSkillExtension$ExtensionTypeArray.length;
        efc efc2 = (efc)this.kiU.get(n2);
        if (efc2 == null) {
            dkh.c(5, "SFSkillManager", "updateSkillExtension() Could not find skillextension for skill '" + Xl.getName(n2) + "'");
            return;
        }
        efc efc3 = new efc(n2, sFSkillExtension$ExtensionTypeArray);
        this.kiU.put(n2, efc3);
        this.a(SFPhysicalObject$Aspects.ASPECT_SKILL_EXTENSIONS);
        if (this.a(efc2, efc3)) {
            this.bWT();
        }
    }

    public final void g(int n2, int[] nArray) {
        assert (!this.isServerObject());
        assert (n2 > 0);
        assert (nArray != null);
        SFSkillExtension$ExtensionType[] sFSkillExtension$ExtensionTypeArray = new SFSkillExtension$ExtensionType[nArray.length];
        int n3 = nArray.length;
        for (int i2 = 0; i2 < n3; ++i2) {
            sFSkillExtension$ExtensionTypeArray[i2] = SFSkillExtension$ExtensionType.getExtensionType(nArray[i2]);
            if (sFSkillExtension$ExtensionTypeArray[i2] != null) continue;
            dkh.c(5, "SFSkillManager", "updateSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i2]);
            return;
        }
        this.c(n2, sFSkillExtension$ExtensionTypeArray);
    }

    private boolean d(efc efc2) {
        assert (efc2 != null);
        return efc2.SkillType == arc.aRg;
    }

    private boolean a(efc efc2, efc efc3) {
        boolean bl2;
        assert (efc3 != null);
        if (efc3.SkillType != arc.aRg) {
            return false;
        }
        boolean bl3 = false;
        if (efc2 != null) {
            bl3 = efc2.d(SFSkillExtension$ExtensionType.MASTER_SCOUT);
        }
        return bl3 != (bl2 = efc3.d(SFSkillExtension$ExtensionType.MASTER_SCOUT));
    }

    private void bWT() {
        if (this.kiY == null || !this.kiY.isInitialized()) {
            return;
        }
        exv exv2 = this.kiY.getMessageDelegator();
        brw brw2 = (brw)exv2.a(4632, this.kiY.getGUID(), bvd.cWV);
        brw2.cOj = 1;
        exv2.w(brw2);
    }

    private void a(int n2, efc efc2) {
        if (this.kiY == null || !this.kiY.isInitialized()) {
            return;
        }
        exv exv2 = this.kiY.getMessageDelegator();
        avi avi2 = (avi)exv2.a(12038, this.kiY.getGUID(), bvd.cVY);
        avi2.RV = 8;
        avi2.aGI = n2;
        avi2.bkG = efc2;
        exv2.w(avi2);
    }

    public final float Gx(int n2) {
        kor kor2 = this.jm(n2);
        if (kor2 != null) {
            return kor2.cdw();
        }
        return 0.0f;
    }

    public final float Gy(int n2) {
        kor kor2 = this.jm(n2);
        if (kor2 != null) {
            return kor2.NM();
        }
        return 0.0f;
    }

    public final float bT(int n2, int n3) {
        kor kor2 = this.jm(n2);
        if (kor2 != null) {
            return kor2.D(n3);
        }
        return 0.0f;
    }

    public final SFGUID b(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_MESH_EYE_POSITION: 
            case TARGETOBJECT_MESH_POSITION: {
                if (this.kiY.bu() == null) {
                    return null;
                }
                return this.kiY.bu().getGUID();
            }
        }
        return null;
    }

    public final double a(int n2, SFSkillConstants$SkillPartTypes sFSkillConstants$SkillPartTypes) {
        assert (this.kiY.isInitialized());
        if (n2 <= 0) {
            return 0.0;
        }
        if (sFSkillConstants$SkillPartTypes == null) {
            return 0.0;
        }
        loa loa2 = this.Go(n2);
        if (loa2 == null) {
            return 0.0;
        }
        return loa2.h(sFSkillConstants$SkillPartTypes);
    }

    public final SFVector3 Gz(int n2) {
        assert (this.kiY.bu() != null);
        assert (this.kjg > 0.0f);
        assert (n2 > 0);
        SFVector3 sFVector3 = this.kiY.bu().getPosition();
        keb keb2 = this.kiY.iH().LI();
        if (keb2 == null) {
            dkh.c(5, "SFSkillManager", "getTargetingPosition() ObjectState is null.");
            return null;
        }
        block0 : switch (keb2.aYH()) {
            case 3: {
                assert (this.kjd > 0.0f);
                assert (this.kje > 0.0f);
                if (Xl.isDescendant(n2, arc.aRQ)) {
                    sFVector3.y += this.kjd;
                    break;
                }
                sFVector3.y += this.kje;
                break;
            }
            case 1: 
            case 4: {
                sFVector3 = len.getCameraPosition();
                break;
            }
            case 6: {
                switch (keb2.bXI()) {
                    case 1: 
                    case 2: 
                    case 3: {
                        if (Xl.isDescendant(n2, arc.aRQ)) {
                            sFVector3.y += this.kjf;
                            break block0;
                        }
                        if (Xl.isDescendant(n2, arc.aRS)) {
                            sFVector3.y += this.kjf;
                            break block0;
                        }
                        sFVector3.y += this.kjg;
                        break block0;
                    }
                }
                dkh.c(5, "SFSkillManager", "getTargetingPosition() Invalid leaningmode found: '" + keb2.bXN() + "'");
                return sFVector3;
            }
            case 7: {
                if (Xl.isDescendant(n2, arc.aRQ)) {
                    sFVector3.y += this.kjf;
                    break;
                }
                sFVector3.y += this.kjg;
                break;
            }
            default: {
                dkh.c(5, "SFSkillManager", "getTargetingPosition() Invalid posturemode found: '" + keb2.bXQ() + "'");
                return sFVector3;
            }
        }
        return sFVector3;
    }

    public SFGUID c(SFSkillConstants$TargetObjectTypes sFSkillConstants$TargetObjectTypes) {
        if (sFSkillConstants$TargetObjectTypes == null) {
            return null;
        }
        switch (sFSkillConstants$TargetObjectTypes) {
            case TARGETOBJECT_MESH_EYE_POSITION: 
            case TARGETOBJECT_MESH_POSITION: {
                if (this.kiY.bu() == null) {
                    return null;
                }
                return this.kiY.bu().getGUID();
            }
            case TARGETOBJECT_MOUNT: {
                return this.bWJ().cde().QD();
            }
        }
        return null;
    }

    public jei zY(int n2) {
        loa loa2 = (loa)this.jm(n2);
        if (loa2 == null) {
            return null;
        }
        return loa2.cnW().brW;
    }

    public final void a(dgb dgb2) {
        if (dgb2.SkillType <= 0) {
            return;
        }
        SFGUID sFGUID = bvd.i(bvd.cXO, dgb2.cC().getNodeID());
        lns lns2 = null;
        kor kor2 = this.jm(dgb2.SkillType);
        lns2 = kor2 == null ? new lns("You don't have skill '" + arc.eY(dgb2.SkillType) + "'") : new lns("Level of skill '" + kor2.cdz() + "' for " + this.kiY.getGUID() + " is " + kor2.cdw());
        this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, lns2);
    }

    public void a(hhh hhh2) {
        assert (hhh2.ConfigType > 0);
        switch (hhh2.ConfigType) {
            case 4: {
                this.bWQ();
                break;
            }
            default: {
                dkh.c(5, "SFSkillManager", "handleSkillConfigMessage() Invalid ConfigType provided: " + hhh2.ConfigType);
                return;
            }
        }
    }

    public final void b(lqp lqp2) {
        assert (this.kiY != null);
        ksz ksz2 = (ksz)this.kiY.getMessageDelegator().a(4614, this.kiY.getGUID(), lqp2.cC());
        ksz2.kJR = lqp2.kJR;
        boolean bl2 = false;
        if (lqp2.kJR == 1) {
            efc[] efcArray = new efc[this.kiU.values().size()];
            int n2 = 0;
            Iterator iterator = this.kiU.values().iterator();
            while (iterator.hasNext()) {
                efcArray[n2++] = (efc)iterator.next();
            }
            ksz2.kJS = efcArray;
        } else if (lqp2.kJR == 2) {
            kor[] korArray = new kor[this.csv.values().size()];
            int n3 = 0;
            Iterator iterator = this.csv.values().iterator();
            while (iterator.hasNext()) {
                korArray[n3++] = (kor)iterator.next();
            }
            ksz2.fUl = korArray;
            bl2 = true;
        } else if (lqp2.kJR == 3) {
            imm imm2 = this.kiY.atA();
            ksz2.fmA = imm2.fmA > 0 ? imm2.fmA : -1;
        }
        this.kiY.getMessageDelegator().w(ksz2);
        if (!this.isServerObject() && !this.kiY.KL() && bl2) {
            if (this.kiY.aqJ().YB() == null) {
                dkh.c(5, "SFSkillManager", "handleSkillInfoRequest() ProgressListenerGUID is not set for " + this.kiY);
                return;
            }
            if (!this.kjh) {
                this.kjh = true;
                this.kiY.aqJ().YG();
            }
            this.kiY.aqJ().YC();
        }
    }

    public final void a(djj djj2) {
        assert (this.kiY != null);
        jol[] jolArray = null;
        switch (djj2.ia) {
            case 1: {
                jolArray = new jol[this.csv.size()];
                if (jolArray.length == 0) break;
                int n2 = 0;
                for (kor kor2 : this.csv.values()) {
                    jolArray[n2] = kor2.cdB();
                    ++n2;
                }
                break;
            }
            case 2: {
                int[] nArray = djj2.aCq;
                if (nArray == null || nArray.length == 0) break;
                jolArray = new jol[nArray.length];
                int n3 = nArray.length;
                for (int i2 = 0; i2 < n3; ++i2) {
                    kor kor3 = this.jm(nArray[i2]);
                    jolArray[i2] = kor3 == null ? new jol(nArray[i2], 0.0f) : kor3.cdB();
                }
                break;
            }
        }
        kqm kqm2 = (kqm)this.kiY.getMessageDelegator().a(4616, this.kiY.getGUID(), djj2.cC());
        kqm2.kHo = jolArray;
        this.kiY.getMessageDelegator().w(kqm2);
    }

    public final void a(baj baj2) {
        if (baj2.iW <= 0) {
            dkh.c(5, "SFSkillManager", "handleAddObserverMessage() Unable to add observer. EventID is invalid.");
            return;
        }
        if (baj2.bsq <= 0) {
            dkh.c(5, "SFSkillManager", "handleAddObserverMessage() Unable to add observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(baj2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            dkh.c(5, "SFSkillManager", "handleAddObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.kiZ != null) {
                    dkh.c(5, "SFSkillManager", "handleAddObserverMessage() An observer has already been added for the SkillExtensions aspect.");
                    return;
                }
                this.kiZ = new dsi();
                this.kiZ.NP = baj2.cC();
                this.kiZ.iW = baj2.iW;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.kja != null) {
                    dkh.c(5, "SFSkillManager", "handleAddObserverMessage() An observer has already been added for the Skills aspect.");
                    return;
                }
                this.kja = new dsi();
                this.kja.NP = baj2.cC();
                this.kja.iW = baj2.iW;
                break;
            }
            default: {
                dkh.c(5, "SFSkillManager", "handleAddObserverMessage() AspectID=" + baj2.bsq + " is invalid.");
                return;
            }
        }
    }

    public final void a(csd csd2) {
        if (csd2.bsq <= 0) {
            dkh.c(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject$Aspects sFPhysicalObject$Aspects = SFPhysicalObject$Aspects.getAspect(csd2.bsq);
        if (sFPhysicalObject$Aspects == null) {
            dkh.c(5, "SFSkillManager", "handleRemoveObserverMessage() AspectID is invalid.");
            return;
        }
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.kiZ == null) {
                    dkh.c(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove the SkillExtensionMap observer. Eventsink is null.");
                    return;
                }
                this.kiZ = null;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.kja == null) {
                    dkh.c(5, "SFSkillManager", "handleRemoveObserverMessage() Unable to remove the Skills observer. Eventsink is null.");
                    return;
                }
                this.kja = null;
                break;
            }
            default: {
                dkh.c(5, "SFSkillManager", "handleRemoveObserverMessage() AspectID=" + csd2.bsq + " is invalid.");
                return;
            }
        }
    }

    public final void a(SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        if (this.kiY == null || this.kiY.isServerObject() || !this.kiY.isInitialized()) {
            return;
        }
        SFGameTime sFGameTime = this.kiY.getMessageDelegator().yx();
        switch (sFPhysicalObject$Aspects) {
            case ASPECT_SKILL_EXTENSIONS: {
                if (this.kiZ == null || this.kiZ.eCG >= sFGameTime.TickCount) break;
                this.a(this.kiZ.NP, this.kiZ.iW, sFPhysicalObject$Aspects);
                this.kiZ.eCG = sFGameTime.TickCount;
                break;
            }
            case ASPECT_SKILLS: {
                if (this.kja == null || this.kja.eCG >= sFGameTime.TickCount) break;
                this.a(this.kja.NP, this.kja.iW, sFPhysicalObject$Aspects);
                this.kja.eCG = sFGameTime.TickCount;
                break;
            }
            default: {
                dkh.c(5, "SFSkillManager", "notifyObservers() AspectChanged is invalid: " + (Object)((Object)sFPhysicalObject$Aspects));
                return;
            }
        }
    }

    protected final void d(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        heu heu2 = (heu)this.kiY.getMessageDelegator().a(2305, this.kiY.getGUID(), this.boA());
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.kiY.getMessageDelegator().w(heu2);
    }

    private void a(SFGUID sFGUID, int n2, SFPhysicalObject$Aspects sFPhysicalObject$Aspects) {
        ghz ghz2 = (ghz)this.kiY.getMessageDelegator().a(12291, this.kiY.getGUID(), sFGUID);
        ghz2.iW = n2;
        this.kiY.getMessageDelegator().w(ghz2);
    }

    public void a(mw mw2) {
        this.kji = mw2;
    }
}

