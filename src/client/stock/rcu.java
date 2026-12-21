// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class rcu
extends cgf
implements cgj {
    private final aiq cljp;
    private Map cljq = new LinkedHashMap();
    private boolean jcl;
    private int def = 1;
    private int cljr;
    private int cljs;
    private int cmeb;
    private double chwy;
    private double cljt;
    private double clju;
    private boolean aoxe;
    private String cljg = "";
    private cec cljv;
    private SFGUID cljw;
    private ngg cljx;
    private String cmec;
    private int cmed;
    private int cmee;
    private SFGUID cmef;
    private String cmeg;
    private int cmeh;
    private static final double cmei = 1.0;
    private double cmej;
    private boolean cmek;
    private rct[] cmdy = new rct[0];
    private static final int cmel = 11;
    private static final int cmem = 8;
    private final ArrayList cmen = new ArrayList(2);
    private double cmeo;
    private boolean cmep;
    private static final Set cmeq = Collections.synchronizedSet(new HashSet());

    public rcu(aiq aiq2) {
        this.cljp = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cljr == 0 && this.cljp.awu() && sFGameTime.TotalTime >= this.clju) {
            this.bvn(false);
        }
        if (this.cljr != 0 && sFGameTime.TotalTime >= this.chwy) {
            if (this.cljs == 2) {
                nhv.aav(5, "SFCosmeticManagerServer", "Scroll redemption unanswered after 30s: account " + this.cljp.aei() + " cosmetic " + this.cmed + " token " + this.cmec + " item " + String.valueOf(this.cljw) + "; the scroll is kept.");
                this.cmee = this.cljr;
                this.cmef = this.cljw;
                this.cmeg = this.cmec;
                this.cmeh = this.cmeb;
            }
            if (this.cljs == 1 && this.cmep) {
                this.cmep = false;
                nhv.aav(5, "SFCosmeticManagerServer", "Catalog load for /mount_skin_examples unanswered after 30s: account " + this.cljp.aei() + ".");
                this.cljp.aaa("[Dev] The cosmetic catalog did not answer within 30 seconds, so no example mount skins are shown - try /mount_skin_examples on again.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            }
            this.cljr = 0;
            this.clju = sFGameTime.TotalTime + 60.0;
            this.jcl = false;
            this.wfu();
            if (this.aoxe) {
                this.cgu(rcu.aco("cosmetic_error_retry", this.cmeb));
            }
        }
        if (!this.cmen.isEmpty() && (this.jcl || this.cljr == 0 || sFGameTime.TotalTime >= this.cmeo)) {
            this.bvw(false);
        }
    }

    @Override
    public void cleanUp() {
        if (this.cljr != 0 && this.cljs == 2) {
            nhv.aav(5, "SFCosmeticManagerServer", "Session ended mid-redemption: account " + this.cljp.aei() + " cosmetic " + this.cmed + " token " + this.cmec + " item " + String.valueOf(this.cljw) + "; if cosmetic_redemption holds the token, the scroll in the saved pack is spent.");
        }
        this.cljr = 0;
        this.cmek = false;
        this.cmep = false;
        this.cmdy = new rct[0];
        this.setActive(false);
        this.wfu();
        this.bvw(true);
        super.cleanUp();
    }

    public boolean aaa(rer rer2, double d) {
        if (this.jcl || rer2 == null || this.cmen.size() >= 8) {
            return false;
        }
        if (this.cljr == 0) {
            this.bvn(false);
        }
        if (this.cljr == 0) {
            return false;
        }
        if (this.cmen.isEmpty()) {
            this.cmeo = this.MessageDelegator.fcs().TotalTime + d;
        }
        this.cmen.add(rer2);
        return true;
    }

    private void bvw(boolean bl) {
        if (this.cmen.isEmpty()) {
            return;
        }
        rer[] rerArray = this.cmen.toArray(new rer[this.cmen.size()]);
        this.cmen.clear();
        for (rer rer2 : rerArray) {
            try {
                rer2.bvx(bl);
            }
            catch (RuntimeException runtimeException) {
                nhv.aav(5, "SFCosmeticManagerServer", "A catalog waiter failed: " + String.valueOf(runtimeException));
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n;
        if (!(sFMessageBase instanceof rcx)) {
            super.receiveMessage(sFMessageBase);
            return;
        }
        rcx rcx2 = (rcx)sFMessageBase;
        if (this.cljr != 0 || !this.cljp.awu()) {
            if (this.cljr != 0 && this.cljp.awu() && rcx2.ajyf != 0) {
                rct rct2 = (rct)this.cljq.get(rcx2.clkp);
                this.cgu(rcu.aco("cosmetic_error_retry", rct2 == null ? 0 : rct2.ccrg));
            }
            return;
        }
        if (rcx2.ajyf == 0) {
            if (this.MessageDelegator.fcs().TotalTime >= this.cljt) {
                this.bvn(true);
            }
            return;
        }
        rct rct3 = (rct)this.cljq.get(rcx2.clkp);
        if (rct3 == null && this.jcl) {
            boolean bl = this.evm(rcx2.clkp) != null;
            nhv.aav(3, "SFCosmeticManagerServer", "Cosmetic request (action " + rcx2.ajyf + ") for id " + rcx2.clkp + " from account " + this.cljp.aei() + " refused: " + (bl ? "an unreleased mount skin (catalog Enabled=0) - examples are preview only" : "no released catalog row has that id") + ".");
            this.cgu(rcu.aco("cosmetic_error_locked", bl ? 3 : 0));
            return;
        }
        int n2 = n = rct3 == null ? 0 : rct3.ccrg;
        if (!this.jcl || n != 1 && n != 3 || rcx2.ajyf != 1 && rcx2.ajyf != 2 || rcx2.ajyf == 1 && !rct3.cljo) {
            this.cgu(rcu.aco("cosmetic_error_locked", n));
            return;
        }
        if (rcx2.ajyf == 2 && !rct3.Active) {
            this.cgu("");
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime;
        if (d < this.cmej) {
            this.cgu(rcu.aco("cosmetic_error_retry", n));
            return;
        }
        this.cmej = d + 1.0;
        this.aab("CALL " + (n == 3 ? "selectCosmetic(" : "selectSpellCosmetic(") + this.cljp.aei() + "," + this.cljp.getGUID().getObjectSpaceGUID() + "," + rct3.ID + "," + (rcx2.ajyf == 1 ? 1 : 0) + ")", 3, true, n);
    }

    public void bvn(boolean bl) {
        this.aal(bl, 0);
    }

    private void aal(boolean bl, int n) {
        if (this.cljr != 0 || this.cljp.axi() == null || SFResourceConstants.clkc <= 0 && SFResourceConstants.clkd <= 0 && SFResourceConstants.conj <= 0) {
            return;
        }
        this.cljt = this.MessageDelegator.fcs().TotalTime + 2.0;
        this.clju = this.MessageDelegator.fcs().TotalTime + 60.0;
        this.aab("SELECT c.ID,CONVERT(c.Name USING utf8) COLLATE utf8_general_ci AS Name,c.Kind,c.TargetName,c.AnimationName,c.DisplayNameKey,c.DescriptionKey,IF(u.AccountID IS NULL,0,1),IF(s.CosmeticID IS NULL,0,1),COALESCE(e.BaseEffectName,''),COALESCE(e.SkinEffectName,''),IF(c.Enabled=1,1,0) FROM cosmetic_catalog c LEFT JOIN cosmetic_unlock u ON u.CosmeticID=c.ID AND u.AccountID=" + this.cljp.aei() + " LEFT JOIN cosmetic_selection s ON s.CosmeticID=c.ID AND s.AccountID=" + this.cljp.aei() + " AND s.CharacterID=" + this.cljp.getGUID().getObjectSpaceGUID() + " LEFT JOIN cosmetic_effect e ON e.CosmeticID=c.ID WHERE " + res.bvy(this.cmek && this.wna()) + " ORDER BY c.ID,e.BaseEffectName", 1, bl, n);
    }

    private boolean wna() {
        SFPlayerAccessLevelType sFPlayerAccessLevelType = this.cljp.azx();
        return sFPlayerAccessLevelType != null && sFPlayerAccessLevelType.isGM() && sFPlayerAccessLevelType.ordinal() >= SFPlayerAccessLevelType.requiredForGameMasterOperation(138).ordinal();
    }

    public void evl(int n) {
        boolean bl;
        if (!this.wna()) {
            nhv.aav(3, "SFCosmeticManagerServer", "showExampleMountSkins() refused for account " + this.cljp.aei() + ": below the operation's tier (ADMIN).");
            this.cljp.aaa("[Dev] Example mount skins are an ADMIN preview; this account may not show them.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        boolean bl2 = bl = n == 1 || n != 2 && !this.cmek;
        if (bl && this.cljr != 0) {
            this.cljp.aaa("[Dev] The cosmetic catalog is busy with another request - run /mount_skin_examples on again in a moment.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        this.cmek = bl;
        if (!bl) {
            this.cmdy = new rct[0];
            this.cljp.aaa("[Dev] Example mount skins hidden: the Mount Skins tab shows released skins only.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.cgu("");
            return;
        }
        this.cmep = true;
        this.bvn(false);
        if (this.cljr == 0) {
            this.cmep = false;
            this.cljp.aaa("[Dev] Example mount skins are on, but the catalog cannot be read now (no character loaded, or no cosmetic scroll in this data) - they show once it loads.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
    }

    private rct evm(int n) {
        for (rct rct2 : this.cmdy) {
            if (rct2.ID != n) continue;
            return rct2;
        }
        return null;
    }

    public String cij(String string) {
        if (!this.jcl) {
            this.bvn(false);
        }
        return res.aaa(this.jcl, this.jcl ? this.cgt(string) : null, string);
    }

    public void btf(SFGUID sFGUID) {
        ngg ngg2;
        rct rct2;
        int n;
        cec cec2 = this.cljp.axi() == null ? null : (cec)this.cljp.axi().hag().fgb();
        cdi cdi2 = cec2 == null ? null : cec2.ase(sFGUID);
        int n2 = n = cdi2 == null ? 0 : rcu.evn(cdi2.getResourceType());
        if (this.cljr != 0 || !this.jcl || cec2 == null) {
            this.cgu(rcu.aco("cosmetic_error_retry", n));
            this.bvn(false);
            return;
        }
        if (cdi2 == null || cdi2.byd() != 1 || cdi2.fnz()) {
            this.cgu(rcu.aco("cosmetic_error_scroll", n));
            return;
        }
        agi agi2 = cdi2.adl(3079);
        rct rct3 = rct2 = agi2 == null ? null : this.cgt(agi2.aqc());
        if (n == 0 || rct2 == null || rct2.ccrg != n) {
            if (n == 3) {
                nhv.aav(3, "SFCosmeticManagerServer", "activateScroll() mount skin scroll " + String.valueOf(sFGUID) + " of account " + this.cljp.aei() + " names '" + (agi2 == null ? "" : agi2.aqc()) + "', " + (rct2 == null ? "which is not a released mount skin (its catalog row is Enabled=0, or there is none)" : "a cosmetic of another kind") + " - refused, the scroll is kept.");
            }
            this.cgu(rcu.aco("cosmetic_error_scroll", n));
            return;
        }
        agi agi3 = cdi2.adl(3082);
        if (agi3 == null || !rcw.cgx(agi3.aqc())) {
            this.cgu(rcu.aco("cosmetic_error_scroll", n));
            return;
        }
        ngg ngg3 = ngg2 = bxs.aaa(cec2, cdi2) ? null : cec2.fmj().aax(sFGUID, true);
        if (ngg2 == null) {
            nhv.aav(3, "SFCosmeticManagerServer", "activateScroll() item " + String.valueOf(sFGUID) + " of account " + this.cljp.aei() + " is held by another operation (a trade, bank, container or vendor transfer); not redeemed.");
            this.cljp.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
            return;
        }
        this.cljv = cec2;
        this.cljw = sFGUID;
        this.cljx = ngg2;
        this.cmec = agi3.aqc();
        this.cmed = rct2.ID;
        if (n == 3) {
            this.aab("CALL redeemMountSkinScroll(" + this.cljp.aei() + "," + rct2.ID + ",'" + this.cmec + "')", 2, true, n);
        } else {
            this.aab("CALL redeemCosmeticScroll(" + this.cljp.aei() + "," + rct2.ID + "," + n + ",'" + this.cmec + "')", 2, true, n);
        }
    }

    private boolean abr(SFGUID sFGUID, String string) {
        ngg ngg2;
        agi agi2;
        cec cec2 = this.cljp.axi() == null || this.cljp.axi().hag() == null ? null : (cec)this.cljp.axi().hag().fgb();
        cdi cdi2 = cec2 == null || sFGUID == null ? null : cec2.ase(sFGUID);
        agi agi3 = agi2 = cdi2 == null ? null : cdi2.adl(3082);
        if (agi2 == null || string == null || !string.equals(agi2.aqc())) {
            return false;
        }
        boolean bl = cec2 == this.cljv && sFGUID.equals(this.cljw) && this.cljx != null && cec2.fmj().aab(sFGUID, this.cljx);
        ngg ngg3 = ngg2 = bl ? this.cljx : cec2.fmj().aax(sFGUID, true);
        if (ngg2 == null) {
            return false;
        }
        boolean bl2 = cec2.abh(cdi2);
        cec2.fmj().aaa(sFGUID, ngg2);
        if (bl) {
            this.cljx = null;
        }
        return bl2;
    }

    private void aam(noo noo2) {
        int n = -1;
        try {
            if (noo2 != null && noo2.lrj() == 0 && noo2.sql() != null) {
                n = noo2.sql().length == 0 ? 0 : rcu.aaj(noo2.sql()[0].sqn()[0]);
            }
        }
        catch (RuntimeException runtimeException) {
            n = -1;
        }
        boolean bl = n == 1 || n == 2;
        boolean bl2 = bl && this.abr(this.cmef, this.cmeg);
        nhv.aav(5, "SFCosmeticManagerServer", "Scroll redemption answered late: account " + this.cljp.aei() + " token " + this.cmeg + " item " + String.valueOf(this.cmef) + " status " + n + (bl ? (bl2 ? "; the scroll was taken now." : "; the scroll could not be taken - this account's next use consumes it.") : "."));
        if (bl) {
            this.cgu(rcu.aco("cosmetic_unlocked", this.cmeh));
        }
        this.cmee = 0;
        this.cmef = null;
        this.cmeg = null;
        this.bvn(false);
    }

    public static int evn(int n) {
        if (SFResourceConstants.esv(n)) {
            return 1;
        }
        if (SFResourceConstants.esw(n)) {
            return 2;
        }
        if (SFResourceConstants.fdn(n)) {
            return 3;
        }
        return 0;
    }

    public String evo(int n) {
        if (!this.jcl || n <= 0) {
            return null;
        }
        rct rct2 = res.aab(this.cljq.values().toArray(new rct[this.cljq.size()]), n);
        return rct2 == null ? null : res.acl(n, rct2.Name);
    }

    static String aco(String string, int n) {
        if (n == 3 && string.startsWith("cosmetic_")) {
            return "cosmetic_mount_" + string.substring("cosmetic_".length());
        }
        return string;
    }

    public rct cgt(String string) {
        string = rcv.cgv(string);
        for (rct rct2 : this.cljq.values()) {
            if (!rct2.Name.equals(string)) continue;
            return rct2;
        }
        return null;
    }

    public Boolean cik(String string) {
        if (!this.jcl) {
            return null;
        }
        rct rct2 = this.cgt(string);
        return rct2 != null && rct2.cljo;
    }

    public boolean ack(String string, int n) {
        rct rct2 = this.cgt(string);
        return this.jcl && rct2 != null && rct2.cljo && rct2.ccrg == 2 && rct2.glg == n;
    }

    public int[] est(int n) {
        if (this.jcl) {
            for (rct rct2 : this.cljq.values()) {
                if (rct2.ccrg != 1 || rct2.cljk != n || !rct2.cljo || !rct2.Active) continue;
                return (int[])rct2.cljn.clone();
            }
        }
        return new int[0];
    }

    private void aab(String string, int n, boolean bl, int n2) {
        this.setActive(true);
        this.cljr = this.def++;
        if (this.def <= 0) {
            this.def = 1;
        }
        this.cljs = n;
        this.cmeb = n2;
        this.aoxe = bl;
        this.chwy = this.MessageDelegator.fcs().TotalTime + 30.0;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(this.cljr);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        block20: {
            if (!(sFMiddlewareMessage instanceof man)) {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
                return;
            }
            man man2 = (man)sFMiddlewareMessage;
            if (this.cljr == 0 || man2.qqw() != this.cljr) {
                if (this.cmee != 0 && man2.qqw() == this.cmee) {
                    this.aam(man2.qrc());
                }
                return;
            }
            int n = this.cljs;
            int n2 = this.cmeb;
            this.cljr = 0;
            noo noo2 = man2.qrc();
            if (noo2 == null || noo2.lrj() != 0 || noo2.sql() == null) {
                this.jcl = false;
                nhv.aav(5, "SFCosmeticManagerServer", "Cosmetic database operation failed" + (String)(n == 2 ? " (scroll redemption: account " + this.cljp.aei() + " token " + this.cmec + ", scroll kept)." : "."));
                if (n == 1 && this.cmep) {
                    this.cmep = false;
                    this.cljp.aaa("[Dev] The cosmetic catalog could not be read, so no example mount skins are shown - try /mount_skin_examples on again.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                }
                this.wfu();
                if (this.aoxe) {
                    this.cgu(rcu.aco("cosmetic_error_retry", n2));
                }
                return;
            }
            try {
                if (n == 1) {
                    this.aav(noo2);
                    this.cgu(this.cljg);
                    this.cljg = "";
                    return;
                }
                int n3 = noo2.sql().length == 0 ? 0 : rcu.aaj(noo2.sql()[0].sqn()[0]);
                this.cljg = rcu.aco("cosmetic_error_retry", n2);
                if (n == 2) {
                    if (n3 == 1 || n3 == 2) {
                        this.cljg = rcu.aco("cosmetic_unlocked", n2);
                        if (!this.abr(this.cljw, this.cmec)) {
                            nhv.aav(5, "SFCosmeticManagerServer", "Scroll redeemed (status " + n3 + ") but not taken: account " + this.cljp.aei() + " cosmetic " + this.cmed + " token " + this.cmec + " item " + String.valueOf(this.cljw) + " - not in the live pack (logged out?). This account's next use consumes it; any other account is told it is spent.");
                        }
                    } else if (n3 == 3) {
                        this.cljg = rcu.aco("cosmetic_already_owned", n2);
                    } else if (n3 == 4) {
                        this.cljg = rcu.aco("cosmetic_error_scroll", n2);
                        nhv.aav(3, "SFCosmeticManagerServer", "Spent scroll used: account " + this.cljp.aei() + " cosmetic " + this.cmed + " token " + this.cmec + " item " + String.valueOf(this.cljw) + " - the token was redeemed by another account or for another cosmetic; the scroll is kept.");
                    } else if (n3 == 0 && n2 == 3) {
                        this.cljg = rcu.aco("cosmetic_error_scroll", n2);
                        nhv.aav(3, "SFCosmeticManagerServer", "Mount skin redemption refused by the database (status 0): account " + this.cljp.aei() + " cosmetic " + this.cmed + " - its row is not an enabled kind-3 row; the scroll is kept.");
                    }
                    this.wfu();
                } else if (n3 == 1) {
                    this.cljg = rcu.aco("cosmetic_selection_saved", n2);
                }
                this.aal(true, n2);
            }
            catch (RuntimeException runtimeException) {
                this.jcl = false;
                this.wfu();
                nhv.aav(5, "SFCosmeticManagerServer", "Invalid cosmetic database result: " + runtimeException.getClass().getName() + ": " + runtimeException.getMessage());
                if (!this.aoxe) break block20;
                this.cgu(rcu.aco("cosmetic_error_retry", n2));
            }
        }
    }

    private void aav(noo noo2) {
        LinkedHashMap<Integer, rct> linkedHashMap = new LinkedHashMap<Integer, rct>();
        LinkedHashMap<Integer, rct> linkedHashMap2 = new LinkedHashMap<Integer, rct>();
        if (noo2.sql().length > 4096) {
            throw new IllegalArgumentException("Cosmetic catalog exceeds limit");
        }
        for (nop nop2 : noo2.sql()) {
            String string;
            Object object;
            noj[] nojArray = nop2.sqn();
            int n = rcu.aaj(nojArray[0]);
            rct rct2 = (rct)linkedHashMap.get(n);
            if (rct2 == null) {
                boolean bl;
                rct2 = new rct();
                rct2.ID = n;
                rct2.Name = rcu.aak(nojArray[1]);
                rct2.ccrg = rcu.aaj(nojArray[2]);
                rct2.cljl = rcu.aak(nojArray[5]);
                rct2.cljm = rcu.aak(nojArray[6]);
                rct2.cljo = rcu.aaj(nojArray[7]) == 1;
                boolean bl2 = rct2.Active = rct2.cljo && rcu.aaj(nojArray[8]) == 1;
                if (rct2.ccrg == 1) {
                    rct2.cljk = SFGamelogicInfo.sbz().arm(rcu.aak(nojArray[3]));
                    if (rct2.cljk <= 0 || !SFGamelogicInfo.sbz().adz(rct2.cljk, SFSkillConstants.wdl)) {
                        throw new IllegalArgumentException("Invalid cosmetic skill '" + rcu.aak(nojArray[3]) + "' on cosmetic " + n + " '" + rct2.Name + "'");
                    }
                } else if (rct2.ccrg == 2) {
                    rct2.glg = nnk.btt(rcu.aak(nojArray[4]));
                    bl = false;
                    for (Object v : SFGamelogicInfo.sdf().values()) {
                        object = (nfm)v;
                        if (!object.bsyt.equals(rcu.aak(nojArray[3])) || object.bsyu != rct2.glg || !object.clld.equals(rct2.Name)) continue;
                        bl = true;
                    }
                    if (!bl || rct2.glg <= 0) {
                        throw new IllegalArgumentException("Invalid cosmetic emote: no emote command '" + rcu.aak(nojArray[3]) + "' with animation '" + rcu.aak(nojArray[4]) + "' requiring cosmetic " + n + " '" + rct2.Name + "'");
                    }
                } else if (rct2.ccrg == 3) {
                    rct2.cljk = SFGamelogicInfo.sby().arm(rcu.aak(nojArray[3]));
                    Object object2 = null;
                    if (!res.cil(rct2.Name)) {
                        object2 = "Name is not a template key [a-z0-9_]{1,50}";
                    } else if (!res.evq(rct2.cljk)) {
                        object2 = "TargetName '" + rcu.aak(nojArray[3]) + "' is not a mount under r_Mounts";
                    } else if (!res.evs(rct2.cljk)) {
                        object2 = "TargetName '" + rcu.aak(nojArray[3]) + "' is a swift mount - a skin row names its family's base mount '" + SFGamelogicInfo.sby().dww(res.evr(rct2.cljk)) + "', and the swift one wears it too";
                    } else if (res.afb(res.evp(rct2.cljk), rct2.Name) == null) {
                        object2 = "Name is not the base mount's template '" + res.evp(rct2.cljk) + "' + _<skin> - no other family member could wear it";
                    } else if (n <= 0 || rct2.cljl.length() == 0 || rct2.cljm.length() == 0) {
                        object2 = "missing ID or text keys";
                    }
                    if (object2 != null) {
                        rcu.abb(n, rct2.Name, (String)object2 + " - row left out, every other cosmetic still loads");
                        continue;
                    }
                } else {
                    throw new IllegalArgumentException("Invalid cosmetic kind " + rct2.ccrg + " on cosmetic " + n + " '" + rct2.Name + "'");
                }
                if (n <= 0 || !rct2.Name.matches("[A-Za-z0-9_ -]{1,50}") || rct2.cljl.length() == 0 || rct2.cljm.length() == 0) {
                    throw new IllegalArgumentException("Invalid cosmetic metadata on cosmetic " + n + " '" + rct2.Name + "' (name/display key/description key)");
                }
                boolean bl3 = bl = nojArray.length > 11 && rcu.aaj(nojArray[11]) == 1;
                if (!bl) {
                    if (rct2.ccrg != 3) continue;
                    linkedHashMap2.put(n, rct2);
                    continue;
                }
                linkedHashMap.put(n, rct2);
            }
            if ((string = rcu.aak(nojArray[9])).length() > 0 && rct2.ccrg == 3) {
                rcu.abb(n, rct2.Name, "has cosmetic_effect rows, which only spell skins use - effects ignored");
                continue;
            }
            if (string.length() <= 0) continue;
            int n2 = SFSpecialEffectConstants.ago(string);
            int n3 = SFSpecialEffectConstants.ago(rcu.aak(nojArray[10]));
            if (rct2.ccrg != 1 || n2 <= 0 || n3 <= 0) {
                throw new IllegalArgumentException("Invalid cosmetic effect '" + string + "' -> '" + rcu.aak(nojArray[10]) + "' on cosmetic " + rct2.ID + " '" + rct2.Name + "'");
            }
            object = new int[rct2.cljn.length + 2];
            System.arraycopy(rct2.cljn, 0, object, 0, rct2.cljn.length);
            object[((int[])object).length - 2] = n2;
            object[((int[])object).length - 1] = n3;
            rct2.cljn = object;
        }
        for (rct rct3 : linkedHashMap.values()) {
            if (rct3.ccrg != 1 || rct3.cljn.length != 0) continue;
            throw new IllegalArgumentException("Empty spell cosmetic " + rct3.ID + " '" + rct3.Name + "' (no cosmetic_effect rows)");
        }
        HashSet hashSet = new HashSet();
        for (rct rct4 : linkedHashMap.values()) {
            if (rct4.ccrg != 3 || !rct4.Active || hashSet.add(rct4.cljk)) continue;
            rct4.Active = false;
        }
        this.cljq = linkedHashMap;
        this.jcl = true;
        rct[] rctArray = this.cmdy = this.cmek ? linkedHashMap2.values().toArray(new rct[linkedHashMap2.size()]) : new rct[]{};
        if (this.cmep) {
            this.cmep = false;
            this.cljp.aaa("[Dev] Example mount skins on: " + this.cmdy.length + " unreleased skin(s) (catalog rows with Enabled=0) now show in your Mount Skins tab, marked Example - preview only. /mount_skin_examples off hides them; relogging does too.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        }
        if (this.cljp.axt() > 0) {
            this.cgu("");
        } else {
            this.clju = this.MessageDelegator.fcs().TotalTime + 2.0;
        }
    }

    private static void abb(int n, String string, String string2) {
        if (cmeq.add(n + "|" + string + "|" + string2)) {
            nhv.aav(5, "SFCosmeticManagerServer", "Mount skin catalog row " + n + " '" + string + "': " + string2 + ".");
        }
    }

    private static int aaj(noj noj2) {
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof non) {
            long l = ((non)noj2).sqj();
            if (l < Integer.MIN_VALUE || l > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Cosmetic number exceeds range");
            }
            return (int)l;
        }
        return Integer.parseInt(rcu.aak(noj2));
    }

    private static String aak(noj noj2) {
        if (noj2 == null || noj2.sqi()) {
            return "";
        }
        return ((noq)noj2).exk();
    }

    private void wfu() {
        if (this.cljv != null && this.cljw != null && this.cljx != null) {
            this.cljv.fmj().aaa(this.cljw, this.cljx);
        }
        this.cljv = null;
        this.cljw = null;
        this.cljx = null;
        this.cmec = null;
        this.cmed = 0;
    }

    private void cgu(String string) {
        if (this.cljp.axt() <= 0) {
            return;
        }
        if (string.length() > 0) {
            this.cljp.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string));
        }
        rcy rcy2 = (rcy)this.MessageDelegator.aap(12859, this.GUID, net.aal(net.bpct, this.cljp.axt(), this.cljp.getGUID().getObjectSpaceGUID()));
        rcy2.clje = res.aaa(this.jcl ? this.cljq.values().toArray(new rct[this.cljq.size()]) : new rct[]{}, this.cmdy, this.cmek && this.wna());
        rcy2.cljg = string;
        this.MessageDelegator.abd(rcy2);
    }
}

