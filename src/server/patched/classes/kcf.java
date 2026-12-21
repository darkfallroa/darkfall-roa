// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public abstract class kcf {
    private final Map csv = kvs.cgz();
    private final Map kiT = kvs.cgz();
    private final Map kiU = kvs.cgz();
    private final List kiV = kvs.Il((int)2);
    protected final List kiW = kvs.Il((int)2);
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
        int n = this.kiV.size();
        for (int i = 0; i < n; ++i) {
            hcm hcm2 = (hcm)this.kiV.get(i);
            if (arc.fe(hcm2.SkillType) || hcm2.SkillType == arc.aQG || hcm2.SkillType == arc.aQJ) continue;
            return false;
        }
        return true;
    }

    public abstract boolean isServerObject();

    public void bWO() {
        assert (this.kiY.getGUID() != null);
        this.kjc = new gxh(this);
        int n = this.kiY.br();
        dux dux2 = hsj.bvJ();
        boolean bl = dux2.isDescendant(n, lft.kYd);
        boolean bl2 = dux2.isDescendant(n, lft.kYg);
        if (!bl && !bl2) {
            return;
        }
        cex cex2 = (cex)dux2.pi(n);
        String string = lft.Jv(n);
        Map map2 = ezk.iG((String)string);
        if (map2 == null) {
            return;
        }
        this.kjf = this.g(map2, "AttachPoint Character Chest Center");
        this.kjg = this.g(map2, "AttachPoint Character Eye Center");
        if (dux2.isDescendant(n, lft.kYg)) {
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
        float f = dqc2.kD().y;
        if (f <= 0.0f || f >= 10.0f) {
            return 1.5f;
        }
        return f;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(kor kor2, boolean bl) {
        if (kor2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"addSkill() Skill is null.");
            return;
        }
        if (kor2.gQ() <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"addSkill() Skill has invalid skilltype.");
            return;
        }
        Integer n = new Integer(kor2.gQ());
        if (this.kiT.containsKey(n)) {
            Integer n2 = (Integer)this.kiT.get(n);
            this.kiT.put(n, new Integer(n2 + 1));
            if (this.kiY != null && !this.kiY.isServerObject()) {
                // empty if block
            }
        } else {
            Object object;
            kor2.a(this, bl);
            if (kor2 instanceof loa && (object = this.Gu(kor2.gQ())) != null) {
                ((loa)kor2).a((lfn[])object);
            }
            if (this.isServerObject() && kor2 instanceof bib) {
                object = (bib)kor2;
                fgx[] fgxArray = ((bib)((Object)object)).Nb();
                int n3 = fgxArray.length;
                for (int i = 0; i < n3; ++i) {
                    fgxArray[i].a(this, bl);
                }
            }
            this.csv.put(n, kor2);
            this.kiT.put(n, 1);
            if (!this.isServerObject() && this.kiY.isInitialized()) {
                this.bp(kor2);
            }
        }
        this.a(SFPhysicalObject.Aspects.ASPECT_SKILLS);
    }

    public final boolean oG(int n) {
        if (n <= 0) {
            return false;
        }
        return this.csv.containsKey(n);
    }

    public final boolean lu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        return this.ly(sFGUID) != null;
    }

    public final loa Go(int n) {
        kor kor2 = this.jm(n);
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

    public final kor jm(int n) {
        return (kor)this.csv.get(n);
    }

    public final kor ly(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (kor kor2 : this.csv.values()) {
            if (!kor2.getGUID().equals((Object)sFGUID)) continue;
            return kor2;
        }
        return null;
    }

    public final Map bWP() {
        return this.csv;
    }

    public final kor Gp(int n) {
        if (n <= 0) {
            return null;
        }
        if (!this.csv.containsKey(n)) {
            return null;
        }
        Integer n2 = new Integer(n);
        Integer n3 = (Integer)this.kiT.get(n2);
        assert (n3 != null) : "No RefCount mapped to Skill '" + Xl.getName(n) + "'";
        if (n3 > 1) {
            this.kiT.put(n2, new Integer(n3 - 1));
            return null;
        }
        kor kor2 = (kor)this.csv.remove(n2);
        assert (kor2 != null) : "No skill mapped to skilltype " + n;
        this.kiT.remove(n2);
        this.a(SFPhysicalObject.Aspects.ASPECT_SKILLS);
        if (this.kiY != null) {
            // empty if block
        }
        return kor2;
    }

    protected void bp(kor kor2) {
    }

    public final int BO() {
        int n = this.aPE++;
        if (this.aPE > 1000000) {
            this.aPE = 1;
        }
        return n;
    }

    public final void a(aeh aeh2) {
        Object object;
        if (aeh2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillNotificationMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && aeh2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillNotificationMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(aeh2.SkillType);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotificationMessage() Skill '" + Xl.getName(aeh2.SkillType) + "' was not found."));
            return;
        }
        if (this.isServerObject() && loa2.BO() != aeh2.hQ) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotificationMessage() Mismatching sessionIDs found for " + (Object)((Object)loa2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotificationMessage() Skill.SessionID=" + loa2.BO()));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotificationMessage() Message.SessionID=" + aeh2.hQ));
            return;
        }
        if (aeh2.SkillType == arc.aQT) {
            object = null;
            object = this.isServerObject() ? ((gyl)loa2).anD() : ((dbn)loa2).anD();
            int n = ((lmt[])object).length;
            for (int i = 0; i < n; ++i) {
                if (!(object[i] instanceof ehg)) continue;
                ehg ehg2 = (ehg)object[i];
                if (ehg2.aCO()) {
                    return;
                }
                ehg2.startTimer();
            }
        } else {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotificationMessage() Notification for invalid skill provided: '" + loa2.getName() + "'"));
        }
        if (!this.isServerObject()) {
            object = (lai)this;
            aeh2.l(this.kiY.getGUID());
            aeh2.hD(object.cjD());
            aeh2.hQ = loa2.BO();
            this.kiY.getMessageDelegator().w((SFMessageBase)aeh2);
        }
    }

    public final void a(ikw ikw2) {
        if (ikw2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillNotStartedMessage() SkillType is invalid.");
            return;
        }
        if (ikw2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillNotStartedMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(ikw2.SkillType);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotStartedMessage() Skill '" + Xl.getName(ikw2.SkillType) + "' was not found."));
            return;
        }
        if (!loa2.coc()) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotStartedMessage() " + loa2.jK() + " is not running."));
            return;
        }
        if (loa2.BO() != ikw2.hQ) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotStartedMessage() Mismatching sessionIDs found for " + (Object)((Object)loa2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotStartedMessage() Skill.SessionID=" + loa2.BO()));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillNotStartedMessage() Message.SessionID=" + ikw2.hQ));
            return;
        }
        loa2.col();
    }

    public final void d(cgs cgs2) {
        if (DfMasteryAbilities.receive(this, cgs2)) {
            return;
        }
        if (cgs2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStartMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && cgs2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStartMessage() SessionID is invalid.");
            return;
        }
        boolean bl = this.a(cgs2.SkillType, cgs2);
        if (this.isServerObject() && !bl) {
            SFGUID sFGUID = ((hdb)this).boz();
            ikw ikw2 = (ikw)this.kiY.getMessageDelegator().a(4628, this.kiY.getGUID(), sFGUID);
            ikw2.SkillType = cgs2.SkillType;
            ikw2.hQ = cgs2.hQ;
            DfCombatTuning.skillRefused(this.kiY.getMessageDelegator(), (SFMessageBase)ikw2, this, cgs2);
        }
    }

    public final void a(es es2) {
        if (es2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStateChangeMessage() SkillType is invalid.");
            return;
        }
        if (es2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStateChangeMessage() SessionID is invalid.");
            return;
        }
        if (es2.hR < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStateChangeMessage() SkillState is invalid.");
            return;
        }
        loa loa2 = this.Go(es2.SkillType);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillStateChangeMessage() Skill '" + Xl.getName(es2.SkillType) + "' was not found."));
            return;
        }
        if (!loa2.aIG()) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillStateChangeMessage() " + loa2.jK() + " can't handle message."));
            return;
        }
        if (loa2.BO() != es2.hQ) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillStateChangeMessage() Mismatching sessionIDs found for " + (Object)((Object)loa2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillStateChangeMessage() Skill.SessionID=" + loa2.BO()));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillStateChangeMessage() Message.SessionID=" + es2.hQ));
            return;
        }
        loa2.b(es2);
    }

    public final void b(aow aow2) {
        if (aow2.SkillType <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillStopMessage() SkillType is invalid.");
            return;
        }
        this.a(aow2.SkillType, aow2);
    }

    public final void b(kfh kfh2) {
        int n = kfh2.SkillType;
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillUpdateMessage() SkillType is invalid.");
            return;
        }
        if (this.isServerObject() && kfh2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleSkillUpdateMessage() SessionID is invalid.");
            return;
        }
        loa loa2 = this.Go(n);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillUpdateMessage() Skill '" + Xl.getName(n) + "' was not found."));
            return;
        }
        if (!loa2.isEnabled()) {
            return;
        }
        if (!loa2.cok()) {
            return;
        }
        if (this.isServerObject() && loa2.BO() != kfh2.hQ) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillUpdateMessage() Mismatching sessionIDs found for " + (Object)((Object)loa2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillUpdateMessage() Skill.SessionID=" + loa2.BO()));
            dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillUpdateMessage() Message.SessionID=" + kfh2.hQ));
            return;
        }
        loa2.c(kfh2);
    }

    public final boolean Gq(int n) {
        loa loa2 = this.Go(n);
        if (loa2 == null) {
            return false;
        }
        return loa2.coc();
    }

    public final void a(String string, boolean bl, lfn lfn2) {
        assert (string != null);
        assert (lfn2 != null);
        SFChatConstants.ChatNotificationType chatNotificationType = lfn2.Ch();
        if (chatNotificationType == null) {
            return;
        }
        if (this.kiY.KL()) {
            return;
        }
        if (lfn2.ckV().gQ() == arc.cJH) {
            if (lfn2 instanceof z) {
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NO_NEED_TO_PRAY, new hbe[0]);
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_NO_NEED_TO_PRAY, new hbe[0]);
                return;
            }
            if (lfn2 instanceof fx) {
                vv vv2 = new vv(((fx)lfn2).eo());
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_NOT_ENOUGH_GOLD, new hbe[0]);
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_NOT_ENOUGH_GOLD, new hbe[]{vv2});
                return;
            }
            if (lfn2 instanceof mbq) {
                fsj fsj2 = new fsj(lfn2.ckW()[0].h());
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_WAIT, new hbe[0]);
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_WAIT, new hbe[]{fsj2});
                return;
            }
            if (lfn2 instanceof car) {
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNSUCCESSFULL, new hbe[0]);
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_UNSUCCESSFULL, new hbe[0]);
                return;
            }
            if (lfn2 instanceof kmj) {
                kmj kmj2 = (kmj)lfn2;
                lns lns2 = kmj2.getAttributeName() != null ? new lns(kmj2.getAttributeName()) : new lns("");
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_ATTRIBUTE_LOW, new hbe[0]);
                this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_ATTRIBUTE_LOW, new hbe[]{lns2});
                return;
            }
            if (lfn2 instanceof lys) {
                switch (((lys)lfn2).ll()) {
                    case 4: 
                    case 5: {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_STAND_STILL, new hbe[0]);
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_STAND_STILL, new hbe[0]);
                        break;
                    }
                    case 7: {
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_ONLY_ON_SCREEN_TEMPLE_UNARMED, new hbe[0]);
                        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_TEMPLE_UNARMED, new hbe[0]);
                    }
                }
                return;
            }
            return;
        }
        if (bl) {
            this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_NOT_STARTED, new hbe[]{new lns(string)});
        } else {
            this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_STOPPED, new hbe[]{new lns(string)});
        }
        this.d(chatNotificationType, lfn2.ckW());
    }

    public final void l(loa loa2) {
        if (this.kiY.KL()) {
            return;
        }
        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_FAILURE, new hbe[]{new lns(loa2.cdz())});
    }

    public final void m(loa loa2) {
        if (this.kiY.KL()) {
            return;
        }
        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_SKILL_SUCCESS, new hbe[]{new lns(loa2.cdz())});
    }

    public final boolean a(int n, cgs cgs2) {
        dll dll2;
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"startSkill() SkillType is invalid.");
            return false;
        }
        if (this.isServerObject() && cgs2.hQ <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"startSkill() SessionID is invalid.");
            return false;
        }
        if (this.kiY.bu() == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"startSkill() MeshObject is null for skillowner.");
            return false;
        }
        loa loa2 = this.Go(n);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("startSkill() Skill '" + Xl.getName(n) + "' was not found."));
            return false;
        }
        if (!loa2.isEnabled()) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("startSkill() " + loa2.jK() + " is disabled."));
            return false;
        }
        if (this.Gs(n)) {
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

    public final void a(int n, aow aow2) {
        loa loa2;
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"stopSkill(2) SkillType is invalid.");
            return;
        }
        if (aow2 != null) {
            if (this.isServerObject() && aow2.hQ <= 0) {
                dkh.c((int)5, (String)"SFSkillManager", (String)"stopSkill(2) SessionID is invalid.");
                return;
            }
            if (aow2.aNl && aow2.hQ <= 0) {
                dkh.c((int)5, (String)"SFSkillManager", (String)"stopSkill(2) SessionID from server is invalid.");
                return;
            }
        }
        if ((loa2 = this.Go(n)) == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(2) Skill '" + Xl.getName(n) + "' was not found."));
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
                dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(2) Mismatching sessionIDs found for " + (Object)((Object)loa2)));
                dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(2) Skill.SessionID=" + loa2.BO()));
                dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(2) Message.SessionID=" + aow2.hQ));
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
            dkh.c((int)5, (String)"SFSkillManager", (String)"stopSkill(1) SkillGUID is invalid.");
            return;
        }
        loa loa2 = this.lv(sFGUID);
        if (loa2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(1) Skill " + sFGUID + " was not found."));
            return;
        }
        if (loa2.gQ() == arc.aSW || Xl.isDescendant(loa2.gQ(), arc.aSD)) {
            if (!loa2.coc()) {
                dkh.c((int)5, (String)"SFSkillManager", (String)("stopSkill(1) " + loa2.jK() + " is not running."));
                return;
            }
            exv exv2 = this.kiY.getMessageDelegator();
            kas kas2 = (kas)exv2.a(4625, loa2.getGUID(), loa2.atT().cjD());
            kas2.SkillType = loa2.gQ();
            kas2.hQ = loa2.BO();
            kas2.jYc = false;
            exv2.d((SFMessageBase)kas2);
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

    public final void a(int n, SFSkillConstants.BlockingTypes blockingTypes) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerSessionBlocking() SkillType is invalid.");
            return;
        }
        if (blockingTypes == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerSessionBlocking() BlockingType is null.");
            return;
        }
        hcm hcm2 = new hcm(n, blockingTypes);
        int n2 = this.c(n, blockingTypes);
        if (n2 >= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerSessionBlocking() Session blockingitem is already registered.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerSessionBlocking() Old: " + this.kiV.get(n2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerSessionBlocking() New: " + hcm2));
            return;
        }
        if (SFSkillConstants.BlockingTypes.canExistOnlyOne((SFSkillConstants.BlockingTypes)blockingTypes) && (n2 = this.a(blockingTypes)) >= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerSessionBlocking() Session blockingitem is already registered.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerSessionBlocking() Old: " + this.kiV.get(n2)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerSessionBlocking() New: " + hcm2));
            return;
        }
        this.kiV.add(hcm2);
    }

    public final void b(int n, SFSkillConstants.BlockingTypes blockingTypes) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterSessionBlocking() SkillType is invalid.");
            return;
        }
        if (blockingTypes == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterSessionBlocking() BlockingType is null.");
            return;
        }
        int n2 = this.c(n, blockingTypes);
        if (n2 < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterSessionBlocking() Could not find session blockingitem.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("unregisterSessionBlocking() '" + Xl.getName(n) + "' " + blockingTypes));
            return;
        }
        hcm hcm2 = (hcm)this.kiV.remove(n2);
    }

    protected final boolean Gr(int n) {
        if (this.kiV.isEmpty()) {
            return false;
        }
        int n2 = this.kiV.size();
        for (int i = 0; i < n2; ++i) {
            hcm hcm2 = (hcm)this.kiV.get(i);
            if (!DfCombatTuning.blocks(hcm2, n, this)) continue;
            return true;
        }
        return false;
    }

    private int a(SFSkillConstants.BlockingTypes blockingTypes) {
        assert (blockingTypes != null);
        return this.c(0, blockingTypes);
    }

    private int c(int n, SFSkillConstants.BlockingTypes blockingTypes) {
        assert (blockingTypes != null);
        int n2 = this.kiV.size();
        for (int i = 0; i < n2; ++i) {
            hcm hcm2 = (hcm)this.kiV.get(i);
            if (hcm2.hTj != blockingTypes || n <= 0 || hcm2.SkillType != n) continue;
            return i;
        }
        return -1;
    }

    public final void a(int n, double d, double d2, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() TimeStart is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() Timeout is invalid.");
            return;
        }
        if (d >= d2) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() TimeStart >= Timeout.");
            return;
        }
        if (n2 < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants.BlockingGroupTypes blockingGroupTypes = SFSkillConstants.BlockingGroupTypes.getBlockingGroupType((int)n2);
        hkq hkq2 = new hkq(n, d, d2, blockingGroupTypes);
        int n3 = this.b(n, blockingGroupTypes);
        if (n3 >= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedGroup() Timed blockingitem is already registered.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("createBlockingItemTimedGroup() Old: " + this.kiW.get(n3)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("createBlockingItemTimedGroup() New: " + hkq2));
            return;
        }
        this.kiW.add(hkq2);
        this.a((hoz)hkq2);
    }

    public final void b(int n, double d, double d2, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() TimeStart is invalid.");
            return;
        }
        if (d2 <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() Timeout is invalid.");
            return;
        }
        if (d >= d2) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() TimeStart >= Timeout.");
            return;
        }
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() BlockingSkillType is invalid.");
            return;
        }
        cda cda2 = new cda(n, d, d2, n2);
        int n3 = this.bS(n, n2);
        if (n3 >= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"createBlockingItemTimedSingle() Timed blockingitem is already registered.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("createBlockingItemTimedSingle() Old: " + this.kiW.get(n3)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("createBlockingItemTimedSingle() New: " + cda2));
            return;
        }
        this.kiW.add(cda2);
        this.a((hoz)cda2);
    }

    public final void a(int n, double d, SFSkillConstants.BlockingGroupTypes blockingGroupTypes, boolean bl) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedGroupBlocking() TimerLength is invalid.");
            return;
        }
        if (blockingGroupTypes == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        double d2 = this.kiY.getMessageDelegator().yx().TotalTime;
        double d3 = d2 + d;
        hkq hkq2 = new hkq(n, d2, d3, blockingGroupTypes, bl);
        int n2 = this.b(n, blockingGroupTypes);
        if (n2 >= 0) {
            hkq hkq3 = (hkq)this.kiW.remove(n2);
            this.b((hoz)hkq3);
        }
        this.kiW.add(hkq2);
        this.a((hoz)hkq2);
    }

    public final void a(int n, double d, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (d <= 0.0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedSingleBlocking() TimerLength is invalid.");
            return;
        }
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        double d2 = this.kiY.getMessageDelegator().yx().TotalTime;
        double d3 = d2 + d;
        cda cda2 = new cda(n, d2, d3, n2);
        int n3 = this.bS(n, n2);
        if (n3 >= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"registerTimedSingleBlocking() Timed blockingitem is already registered.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerTimedSingleBlocking() Old: " + this.kiW.get(n3)));
            dkh.c((int)5, (String)"SFSkillManager", (String)("registerTimedSingleBlocking() New: " + cda2));
            return;
        }
        this.kiW.add(cda2);
        this.a((hoz)cda2);
    }

    public final void bQ(int n, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"removeBlockingItemTimedGroup() SkillType is invalid.");
            return;
        }
        if (n2 < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"removeBlockingItemTimedGroup() BlockingGroupTypeOrdinal is invalid.");
            return;
        }
        SFSkillConstants.BlockingGroupTypes blockingGroupTypes = SFSkillConstants.BlockingGroupTypes.getBlockingGroupType((int)n2);
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n || !(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.emb != blockingGroupTypes) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    public final void a(int n, SFSkillConstants.BlockingGroupTypes blockingGroupTypes) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterTimedGroupBlocking() SkillType is invalid.");
            return;
        }
        if (blockingGroupTypes == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterTimedGroupBlocking() BlockingGroupType is null.");
            return;
        }
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n || !(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.emb != blockingGroupTypes) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    public final void bR(int n, int n2) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterTimedSingleBlocking() SkillType is invalid.");
            return;
        }
        if (n2 <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"unregisterTimedSingleBlocking() BlockingSkillType is invalid.");
            return;
        }
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.SkillType != n || !(hoz2 instanceof cda)) continue;
            cda cda2 = (cda)hoz2;
            if (cda2.dyO != n2) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    protected final hoz a(hoz hoz2, int n) {
        assert (hoz2 != null);
        assert (n > 0);
        if (this.kiW.isEmpty()) {
            return null;
        }
        hoz hoz3 = null;
        int n2 = this.kiW.size();
        for (int i = 0; i < n2; ++i) {
            hoz hoz4 = (hoz)this.kiW.get(i);
            if (hoz4 == hoz2 || !hoz4.kU(n)) continue;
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

    protected final boolean Gs(int n) {
        if (this.Gr(n)) {
            return true;
        }
        return this.Gt(n);
    }

    protected final boolean Gt(int n) {
        if (this.kiW.isEmpty()) {
            return false;
        }
        int n2 = this.kiW.size();
        for (int i = 0; i < n2; ++i) {
            hoz hoz2 = (hoz)this.kiW.get(i);
            if (!hoz2.kU(n)) continue;
            if (hoz2 instanceof hkq) {
                // empty if block
            }
            return true;
        }
        return false;
    }

    private void bE(double d) {
        Iterator iterator = this.kiW.iterator();
        while (iterator.hasNext()) {
            hoz hoz2 = (hoz)iterator.next();
            if (hoz2.mM > d) continue;
            iterator.remove();
            this.b(hoz2);
        }
    }

    private int b(int n, SFSkillConstants.BlockingGroupTypes blockingGroupTypes) {
        assert (n > 0);
        assert (blockingGroupTypes != null);
        int n2 = this.kiW.size();
        for (int i = 0; i < n2; ++i) {
            hoz hoz2 = (hoz)this.kiW.get(i);
            if (!(hoz2 instanceof hkq)) continue;
            hkq hkq2 = (hkq)hoz2;
            if (hkq2.SkillType != n || hkq2.emb != blockingGroupTypes) continue;
            return i;
        }
        return -1;
    }

    private int bS(int n, int n2) {
        assert (n > 0);
        assert (n2 > 0);
        int n3 = this.kiW.size();
        for (int i = 0; i < n3; ++i) {
            hoz hoz2 = (hoz)this.kiW.get(i);
            if (!(hoz2 instanceof cda)) continue;
            cda cda2 = (cda)hoz2;
            if (cda2.SkillType != n || cda2.dyO != n2) continue;
            return i;
        }
        return -1;
    }

    private void bWQ() {
        while (!this.kiW.isEmpty()) {
            hkq hkq2;
            hoz hoz2 = (hoz)this.kiW.get(0);
            if (hoz2 instanceof hkq) {
                hkq2 = (hkq)hoz2;
                this.a(hkq2.SkillType, hkq2.emb);
                continue;
            }
            hkq2 = (cda)hoz2;
            this.bR(hkq2.SkillType, hkq2.dyO);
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

    public final lfn[] Gu(int n) {
        int n2 = this.kiX.size();
        for (int i = 0; i < n2; ++i) {
            cmp cmp2 = (cmp)this.kiX.get(i);
            if (!Xl.isDescendant(n, cmp2.SkillType)) continue;
            return cmp2.dMO;
        }
        cmp cmp3 = lji.KS((int)n);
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
            dkh.c((int)5, (String)"SFSkillManager", (String)"addSkillExtension() Extension contains duplicate extensiontypes.");
            dkh.c((int)5, (String)"SFSkillManager", (String)("addSkillExtension() " + efc2));
            return;
        }
        efc efc3 = (efc)this.kiU.get(efc2.SkillType);
        if (efc3 == null) {
            this.kiU.put(efc2.SkillType, efc2);
            if (this.isServerObject()) {
                this.a(3, efc2);
                ((beo)((Object)this.kiY)).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
            return;
        }
        if (efc3.fil.length > efc2.fil.length) {
            assert (efc3.fil.length == 2);
            assert (efc2.fil.length == 1);
            int n = efc2.qe(0);
            int n2 = efc3.qd(n);
            SFSkillExtension.ExtensionType extensionType = efc3.fil[n2];
            efc3.fil[n2] = efc2.fil[0];
            if (this.isServerObject()) {
                efc efc4 = new efc(efc2.SkillType, extensionType);
                this.a(4, efc3);
                ((beo)((Object)this.kiY)).Ky().b(efc4);
                ((beo)((Object)this.kiY)).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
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
                ((beo)((Object)this.kiY)).Ky().b(efc3);
                ((beo)((Object)this.kiY)).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
        } else if (efc3.qe(0) == efc2.qe(0)) {
            this.kiU.put(efc2.SkillType, efc2);
            if (this.isServerObject()) {
                this.a(4, efc2);
                ((beo)((Object)this.kiY)).Ky().b(efc3);
                ((beo)((Object)this.kiY)).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc2)) {
                    this.bWT();
                }
            }
        } else {
            SFSkillExtension.ExtensionType[] extensionTypeArray = new SFSkillExtension.ExtensionType[]{efc3.fil[0], efc2.fil[0]};
            efc efc5 = new efc(efc2.SkillType, extensionTypeArray);
            this.kiU.put(efc2.SkillType, efc5);
            if (this.isServerObject()) {
                this.a(4, efc5);
                ((beo)((Object)this.kiY)).Ky().a(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc3, efc5)) {
                    this.bWT();
                }
            }
        }
    }

    public final boolean e(int n, SFSkillExtension.ExtensionType extensionType) {
        efc efc2 = (efc)this.kiU.get(n);
        if (efc2 == null) {
            return false;
        }
        return efc2.d(extensionType);
    }

    public final void e(int n, int[] nArray) {
        assert (n > 0);
        assert (nArray != null);
        assert (nArray.length > 0);
        SFSkillExtension.ExtensionType[] extensionTypeArray = new SFSkillExtension.ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            extensionTypeArray[i] = SFSkillExtension.ExtensionType.getExtensionType((int)nArray[i]);
            if (extensionTypeArray[i] != null) continue;
            dkh.c((int)5, (String)"SFSkillManager", (String)("createSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]));
            return;
        }
        this.c(new efc(n, extensionTypeArray));
    }

    public final jgj[] Gv(int n) {
        if (n < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"getSkillExtensionData() SkillType is invalid.");
            return null;
        }
        ArrayList arrayList = kvs.Il((int)2);
        int n2 = n;
        while (n2 != 0) {
            efc efc2 = (efc)this.kiU.get(n2);
            if (efc2 != null) {
                int n3 = efc2.fil.length;
                for (int i = 0; i < n3; ++i) {
                    arrayList.add(new jgj(efc2.SkillType, efc2.fil[i]));
                }
            }
            n2 = Xl.ph(n2);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList.toArray(new jgj[arrayList.size()]);
    }

    public final Map bWS() {
        return this.kiU;
    }

    public final int[] Gw(int n) {
        kpw kpw2 = this.kiY.oI(n);
        if (kpw2 == null || kpw2.iXp == null) {
            return null;
        }
        int[] nArray = new int[kpw2.iXp.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            nArray[i] = kpw2.iXp[i].fmD.ordinal();
        }
        return nArray;
    }

    public final void b(int n, SFSkillExtension.ExtensionType[] extensionTypeArray) {
        assert (n > 0);
        assert (extensionTypeArray != null);
        assert (extensionTypeArray.length == 1 || extensionTypeArray.length == 2) : extensionTypeArray.length;
        efc efc2 = (efc)this.kiU.get(n);
        if (efc2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("removeSkillExtension() Could not find skillextension for skill '" + Xl.getName(n) + "'"));
            return;
        }
        if (extensionTypeArray.length == 2) {
            this.kiU.remove(n);
            if (this.isServerObject()) {
                this.a(5, efc2);
                ((beo)((Object)this.kiY)).Ky().b(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.d(efc2)) {
                    this.bWT();
                }
            }
            return;
        }
        SFSkillExtension.ExtensionType[] extensionTypeArray2 = efc2.e(extensionTypeArray[0]);
        if (extensionTypeArray2.length == 0) {
            this.kiU.remove(n);
            if (this.isServerObject()) {
                this.a(5, efc2);
                ((beo)((Object)this.kiY)).Ky().b(efc2);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.d(efc2)) {
                    this.bWT();
                }
            }
        } else {
            efc efc3 = new efc(n, extensionTypeArray2);
            this.kiU.put(efc3.SkillType, efc3);
            efc efc4 = new efc(n, extensionTypeArray[0]);
            if (this.isServerObject()) {
                this.a(4, efc3);
                ((beo)((Object)this.kiY)).Ky().b(efc4);
            } else {
                this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
                if (this.a(efc2, efc3)) {
                    this.bWT();
                }
            }
        }
    }

    public final void f(int n, int[] nArray) {
        assert (!this.isServerObject());
        assert (n > 0);
        assert (nArray != null);
        SFSkillExtension.ExtensionType[] extensionTypeArray = new SFSkillExtension.ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            extensionTypeArray[i] = SFSkillExtension.ExtensionType.getExtensionType((int)nArray[i]);
            if (extensionTypeArray[i] != null) continue;
            dkh.c((int)5, (String)"SFSkillManager", (String)("removeSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]));
            return;
        }
        this.b(n, extensionTypeArray);
    }

    public final efc f(int n, SFSkillExtension.ExtensionType extensionType) {
        if (n < 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"searchForSkillExtension() SkillType is invalid.");
            return null;
        }
        int n2 = n;
        while (n2 > 0) {
            efc efc2 = (efc)this.kiU.get(n2);
            if (efc2 != null) {
                int n3 = efc2.fil.length;
                for (int i = 0; i < n3; ++i) {
                    if (efc2.fil[i] != extensionType) continue;
                    return efc2;
                }
            }
            n2 = Xl.ph(n2);
        }
        return null;
    }

    public final void c(int n, SFSkillExtension.ExtensionType[] extensionTypeArray) {
        assert (!this.isServerObject());
        assert (n > 0);
        assert (extensionTypeArray != null);
        assert (extensionTypeArray.length == 1 || extensionTypeArray.length == 2) : extensionTypeArray.length;
        efc efc2 = (efc)this.kiU.get(n);
        if (efc2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)("updateSkillExtension() Could not find skillextension for skill '" + Xl.getName(n) + "'"));
            return;
        }
        efc efc3 = new efc(n, extensionTypeArray);
        this.kiU.put(n, efc3);
        this.a(SFPhysicalObject.Aspects.ASPECT_SKILL_EXTENSIONS);
        if (this.a(efc2, efc3)) {
            this.bWT();
        }
    }

    public final void g(int n, int[] nArray) {
        assert (!this.isServerObject());
        assert (n > 0);
        assert (nArray != null);
        SFSkillExtension.ExtensionType[] extensionTypeArray = new SFSkillExtension.ExtensionType[nArray.length];
        int n2 = nArray.length;
        for (int i = 0; i < n2; ++i) {
            extensionTypeArray[i] = SFSkillExtension.ExtensionType.getExtensionType((int)nArray[i]);
            if (extensionTypeArray[i] != null) continue;
            dkh.c((int)5, (String)"SFSkillManager", (String)("updateSkillExtension() Invalid ExtensionTypeOrdinal provided: " + nArray[i]));
            return;
        }
        this.c(n, extensionTypeArray);
    }

    private boolean d(efc efc2) {
        assert (efc2 != null);
        return efc2.SkillType == arc.aRg;
    }

    private boolean a(efc efc2, efc efc3) {
        boolean bl;
        assert (efc3 != null);
        if (efc3.SkillType != arc.aRg) {
            return false;
        }
        boolean bl2 = false;
        if (efc2 != null) {
            bl2 = efc2.d(SFSkillExtension.ExtensionType.MASTER_SCOUT);
        }
        return bl2 != (bl = efc3.d(SFSkillExtension.ExtensionType.MASTER_SCOUT));
    }

    private void bWT() {
        if (this.kiY == null || !this.kiY.isInitialized()) {
            return;
        }
        exv exv2 = this.kiY.getMessageDelegator();
        brw brw2 = (brw)exv2.a(4632, this.kiY.getGUID(), bvd.cWV);
        brw2.cOj = 1;
        exv2.w((SFMessageBase)brw2);
    }

    private void a(int n, efc efc2) {
        if (this.kiY == null || !this.kiY.isInitialized()) {
            return;
        }
        exv exv2 = this.kiY.getMessageDelegator();
        avi avi2 = (avi)exv2.a(12038, this.kiY.getGUID(), bvd.cVY);
        avi2.RV = 8;
        avi2.aGI = n;
        avi2.bkG = efc2;
        exv2.w((SFMessageBase)avi2);
    }

    public final float Gx(int n) {
        kor kor2 = this.jm(n);
        if (kor2 != null) {
            return kor2.cdw();
        }
        return 0.0f;
    }

    public final float Gy(int n) {
        kor kor2 = this.jm(n);
        if (kor2 != null) {
            return kor2.NM();
        }
        return 0.0f;
    }

    public final float bT(int n, int n2) {
        kor kor2 = this.jm(n);
        if (kor2 != null) {
            return kor2.D(n2);
        }
        return 0.0f;
    }

    public final SFGUID b(SFSkillConstants.TargetObjectTypes targetObjectTypes) {
        if (targetObjectTypes == null) {
            return null;
        }
        switch (ktq.Zl[targetObjectTypes.ordinal()]) {
            case 1: 
            case 2: {
                if (this.kiY.bu() == null) {
                    return null;
                }
                return this.kiY.bu().getGUID();
            }
        }
        return null;
    }

    public final double a(int n, SFSkillConstants.SkillPartTypes skillPartTypes) {
        assert (this.kiY.isInitialized());
        if (n <= 0) {
            return 0.0;
        }
        if (skillPartTypes == null) {
            return 0.0;
        }
        loa loa2 = this.Go(n);
        if (loa2 == null) {
            return 0.0;
        }
        return loa2.h(skillPartTypes);
    }

    public final SFVector3 Gz(int n) {
        assert (this.kiY.bu() != null);
        assert (this.kjg > 0.0f);
        assert (n > 0);
        SFVector3 sFVector3 = this.kiY.bu().getPosition();
        keb keb2 = this.kiY.iH().LI();
        if (keb2 == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"getTargetingPosition() ObjectState is null.");
            return null;
        }
        block0 : switch (keb2.aYH()) {
            case 3: {
                assert (this.kjd > 0.0f);
                assert (this.kje > 0.0f);
                if (Xl.isDescendant(n, arc.aRQ)) {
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
                        if (Xl.isDescendant(n, arc.aRQ)) {
                            sFVector3.y += this.kjf;
                            break block0;
                        }
                        if (Xl.isDescendant(n, arc.aRS)) {
                            sFVector3.y += this.kjf;
                            break block0;
                        }
                        sFVector3.y += this.kjg;
                        break block0;
                    }
                }
                dkh.c((int)5, (String)"SFSkillManager", (String)("getTargetingPosition() Invalid leaningmode found: '" + keb2.bXN() + "'"));
                return sFVector3;
            }
            case 7: {
                if (Xl.isDescendant(n, arc.aRQ)) {
                    sFVector3.y += this.kjf;
                    break;
                }
                sFVector3.y += this.kjg;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSkillManager", (String)("getTargetingPosition() Invalid posturemode found: '" + keb2.bXQ() + "'"));
                return sFVector3;
            }
        }
        return sFVector3;
    }

    public SFGUID c(SFSkillConstants.TargetObjectTypes targetObjectTypes) {
        if (targetObjectTypes == null) {
            return null;
        }
        switch (ktq.Zl[targetObjectTypes.ordinal()]) {
            case 1: 
            case 2: {
                if (this.kiY.bu() == null) {
                    return null;
                }
                return this.kiY.bu().getGUID();
            }
            case 3: {
                return this.bWJ().cde().QD();
            }
        }
        return null;
    }

    public jei zY(int n) {
        loa loa2 = (loa)this.jm(n);
        if (loa2 == null) {
            return null;
        }
        return loa2.cnW().brW;
    }

    public final void a(dgb dgb2) {
        if (dgb2.SkillType <= 0) {
            return;
        }
        SFGUID sFGUID = bvd.i((SFGUID)bvd.cXO, (int)dgb2.cC().getNodeID());
        lns lns2 = null;
        kor kor2 = this.jm(dgb2.SkillType);
        lns2 = kor2 == null ? new lns("You don't have skill '" + arc.eY(dgb2.SkillType) + "'") : new lns("Level of skill '" + kor2.cdz() + "' for " + this.kiY.getGUID() + " is " + kor2.cdw());
        this.d(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{lns2});
    }

    public void a(hhh hhh2) {
        assert (hhh2.ConfigType > 0);
        switch (hhh2.ConfigType) {
            case 4: {
                this.bWQ();
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillConfigMessage() Invalid ConfigType provided: " + hhh2.ConfigType));
                return;
            }
        }
    }

    public final void b(lqp lqp2) {
        assert (this.kiY != null);
        ksz ksz2 = (ksz)this.kiY.getMessageDelegator().a(4614, this.kiY.getGUID(), lqp2.cC());
        ksz2.kJR = lqp2.kJR;
        boolean bl = false;
        if (lqp2.kJR == 1) {
            efc[] efcArray = new efc[this.kiU.values().size()];
            int n = 0;
            Iterator iterator = this.kiU.values().iterator();
            while (iterator.hasNext()) {
                efcArray[n++] = (efc)iterator.next();
            }
            ksz2.kJS = efcArray;
        } else if (lqp2.kJR == 2) {
            kor[] korArray = new kor[this.csv.values().size()];
            int n = 0;
            Iterator iterator = this.csv.values().iterator();
            while (iterator.hasNext()) {
                korArray[n++] = (kor)iterator.next();
            }
            ksz2.fUl = korArray;
            bl = true;
        } else if (lqp2.kJR == 3) {
            imm imm2 = this.kiY.atA();
            ksz2.fmA = imm2.fmA > 0 ? imm2.fmA : -1;
        }
        this.kiY.getMessageDelegator().w((SFMessageBase)ksz2);
        if (!this.isServerObject() && !this.kiY.KL() && bl) {
            if (this.kiY.aqJ().YB() == null) {
                dkh.c((int)5, (String)"SFSkillManager", (String)("handleSkillInfoRequest() ProgressListenerGUID is not set for " + (Object)((Object)this.kiY)));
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
                int n = 0;
                for (kor kor2 : this.csv.values()) {
                    jolArray[n] = kor2.cdB();
                    ++n;
                }
                break;
            }
            case 2: {
                int[] nArray = djj2.aCq;
                if (nArray == null || nArray.length == 0) break;
                jolArray = new jol[nArray.length];
                int n = nArray.length;
                for (int i = 0; i < n; ++i) {
                    kor kor3 = this.jm(nArray[i]);
                    jolArray[i] = kor3 == null ? new jol(nArray[i], 0.0f) : kor3.cdB();
                }
                break;
            }
        }
        kqm kqm2 = (kqm)this.kiY.getMessageDelegator().a(4616, this.kiY.getGUID(), djj2.cC());
        kqm2.kHo = jolArray;
        this.kiY.getMessageDelegator().w((SFMessageBase)kqm2);
    }

    public final void a(baj baj2) {
        if (baj2.iW <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleAddObserverMessage() Unable to add observer. EventID is invalid.");
            return;
        }
        if (baj2.bsq <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleAddObserverMessage() Unable to add observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)baj2.bsq);
        if (aspects == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleAddObserverMessage() AspectID is invalid.");
            return;
        }
        switch (ktq.icJ[aspects.ordinal()]) {
            case 1: {
                if (this.kiZ != null) {
                    dkh.c((int)5, (String)"SFSkillManager", (String)"handleAddObserverMessage() An observer has already been added for the SkillExtensions aspect.");
                    return;
                }
                this.kiZ = new dsi();
                this.kiZ.NP = baj2.cC();
                this.kiZ.iW = baj2.iW;
                break;
            }
            case 2: {
                if (this.kja != null) {
                    dkh.c((int)5, (String)"SFSkillManager", (String)"handleAddObserverMessage() An observer has already been added for the Skills aspect.");
                    return;
                }
                this.kja = new dsi();
                this.kja.NP = baj2.cC();
                this.kja.iW = baj2.iW;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSkillManager", (String)("handleAddObserverMessage() AspectID=" + baj2.bsq + " is invalid."));
                return;
            }
        }
    }

    public final void a(csd csd2) {
        if (csd2.bsq <= 0) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleRemoveObserverMessage() Unable to remove observer. AspectID is invalid.");
            return;
        }
        SFPhysicalObject.Aspects aspects = SFPhysicalObject.Aspects.getAspect((int)csd2.bsq);
        if (aspects == null) {
            dkh.c((int)5, (String)"SFSkillManager", (String)"handleRemoveObserverMessage() AspectID is invalid.");
            return;
        }
        switch (ktq.icJ[aspects.ordinal()]) {
            case 1: {
                if (this.kiZ == null) {
                    dkh.c((int)5, (String)"SFSkillManager", (String)"handleRemoveObserverMessage() Unable to remove the SkillExtensionMap observer. Eventsink is null.");
                    return;
                }
                this.kiZ = null;
                break;
            }
            case 2: {
                if (this.kja == null) {
                    dkh.c((int)5, (String)"SFSkillManager", (String)"handleRemoveObserverMessage() Unable to remove the Skills observer. Eventsink is null.");
                    return;
                }
                this.kja = null;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSkillManager", (String)("handleRemoveObserverMessage() AspectID=" + csd2.bsq + " is invalid."));
                return;
            }
        }
    }

    public final void a(SFPhysicalObject.Aspects aspects) {
        if (this.kiY == null || this.kiY.isServerObject() || !this.kiY.isInitialized()) {
            return;
        }
        SFGameTime sFGameTime = this.kiY.getMessageDelegator().yx();
        switch (ktq.icJ[aspects.ordinal()]) {
            case 1: {
                if (this.kiZ == null || this.kiZ.eCG >= sFGameTime.TickCount) break;
                this.a(this.kiZ.NP, this.kiZ.iW, aspects);
                this.kiZ.eCG = sFGameTime.TickCount;
                break;
            }
            case 2: {
                if (this.kja == null || this.kja.eCG >= sFGameTime.TickCount) break;
                this.a(this.kja.NP, this.kja.iW, aspects);
                this.kja.eCG = sFGameTime.TickCount;
                break;
            }
            default: {
                dkh.c((int)5, (String)"SFSkillManager", (String)("notifyObservers() AspectChanged is invalid: " + aspects));
                return;
            }
        }
    }

    protected final void d(SFChatConstants.ChatNotificationType chatNotificationType, hbe ... hbeArray) {
        assert (chatNotificationType != null);
        heu heu2 = (heu)this.kiY.getMessageDelegator().a(2305, this.kiY.getGUID(), this.boA());
        heu2.a(chatNotificationType);
        heu2.aKO = hbeArray;
        this.kiY.getMessageDelegator().w((SFMessageBase)heu2);
    }

    private void a(SFGUID sFGUID, int n, SFPhysicalObject.Aspects aspects) {
        ghz ghz2 = (ghz)this.kiY.getMessageDelegator().a(12291, this.kiY.getGUID(), sFGUID);
        ghz2.iW = n;
        this.kiY.getMessageDelegator().w((SFMessageBase)ghz2);
    }

    public void a(mw mw2) {
        this.kji = mw2;
    }
}

