// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class rln
extends cgf
implements cgj {
    private static final int cnte = 1;
    private static final int cntf = 2;
    private static final int cntg = 3;
    private final aiq cnth;
    private Map cljq = new LinkedHashMap();
    private boolean jcl;
    private int def = 1;
    private int cljr;
    private int cljs;
    private double chwy;
    private double cljt;
    private double clju;
    private boolean aoxe;
    private String cljg = "";
    private String cnti = "";
    private String cntj = "";
    private static final int cntk = 4;
    private final Map cntl = new LinkedHashMap();

    public rln(aiq aiq2) {
        this.cnth = aiq2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cljr == 0 && this.cnth.awu() && sFGameTime.TotalTime >= this.clju) {
            this.bvn(false);
        }
        if (this.cljr != 0 && sFGameTime.TotalTime >= this.chwy) {
            rlo rlo2 = (rlo)this.cntl.get(this.cljr);
            this.cljr = 0;
            this.clju = sFGameTime.TotalTime + 60.0;
            this.jcl = false;
            if (rlo2 != null) {
                nhv.aav(5, "SFPetCollectionManagerServer", "collectPetToy unanswered after 30s: account " + this.cnth.aei() + " pet '" + rlo2.cntc + "' toy " + String.valueOf(rlo2.cntn) + " (" + rlo2.cntm + ") is out of the pack and waits for the answer.");
                this.cgu("pet_collect_pending");
            } else if (this.aoxe) {
                this.cgu("pet_error_retry");
            }
        }
    }

    @Override
    public void cleanUp() {
        this.cljr = 0;
        this.setActive(false);
        for (rlo rlo2 : this.cntl.values()) {
            nhv.aav(5, "SFPetCollectionManagerServer", "collectPetToy never answered: account " + this.cnth.aei() + " pet '" + rlo2.cntc + "' toy " + String.valueOf(rlo2.cntn) + " (" + rlo2.cntm + ") was consumed. If pet_collection has no such row, refund the toy.");
        }
        this.cntl.clear();
        super.cleanUp();
    }

    public boolean cgr(String string) {
        return this.jcl && string != null && this.cljq.containsKey(string);
    }

    public String ckv(String string) {
        String string2 = string == null ? null : (String)this.cljq.get(string);
        return string2 == null ? "" : string2;
    }

    public void bvn(boolean bl) {
        if (this.cljr != 0 || this.cnth.axi() == null) {
            return;
        }
        this.cljt = this.MessageDelegator.fcs().TotalTime + 2.0;
        this.clju = this.MessageDelegator.fcs().TotalTime + 60.0;
        this.aac("SELECT CONVERT(PetName USING utf8) COLLATE utf8_general_ci AS PetName,CONVERT(Nickname USING utf8) COLLATE utf8_general_ci AS Nickname FROM pet_collection WHERE AccountID=" + this.cnth.aei() + " ORDER BY PetName", 1, bl);
    }

    public void bvx(SFGUID sFGUID) {
        ngg ngg2;
        String string;
        if (this.cljr != 0 || !this.jcl || this.cnth.axi() == null) {
            this.cgu("pet_error_retry");
            this.bvn(false);
            return;
        }
        cec cec2 = (cec)this.cnth.axi().hag().fgb();
        cdi cdi2 = cec2.ase(sFGUID);
        if (cdi2 == null || cdi2.byd() != 1 || cdi2.fnz()) {
            this.cgu("pet_error_toy");
            return;
        }
        String string2 = qbt.egd(cdi2.getResourceType());
        if (string2 == null) {
            nhv.aav(3, "SFPetCollectionManagerServer", "collectToy() owner " + String.valueOf(this.cnth.getGUID()) + " used toy type " + cdi2.getResourceType() + " which has no pet mapped in SFPetConstants; nothing to collect.");
            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_TOY_NOT_READY, SFResourceConstants.brs(cdi2.getResourceType()));
            return;
        }
        if (this.cljq.containsKey(string2)) {
            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_ALREADY_COLLECTED, rln.cky(string2));
            return;
        }
        agi agi2 = cdi2.adl(10368);
        String string3 = string = agi2 == null ? "" : agi2.aqc();
        if (string == null || string.length() == 0 || SFCharacterCreatorUtility.aaa(string, null) != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            string = "";
        }
        if (this.cntl.size() >= 4) {
            nhv.aav(5, "SFPetCollectionManagerServer", "collectToy() refused for account " + this.cnth.aei() + ": " + this.cntl.size() + " earlier collects are still unanswered by the database.");
            this.cgu("pet_error_retry");
            return;
        }
        ngg ngg3 = ngg2 = bxs.aaa(cec2, cdi2) ? null : cec2.fmj().aax(sFGUID, true);
        if (ngg2 == null) {
            nhv.aav(3, "SFPetCollectionManagerServer", "collectToy() could not lock item " + String.valueOf(sFGUID) + " for account " + this.cnth.aei() + "; nothing collected.");
            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
            return;
        }
        boolean bl = cec2.abh(cdi2);
        cec2.fmj().aaa(sFGUID, ngg2);
        if (!bl) {
            nhv.aav(5, "SFPetCollectionManagerServer", "collectToy() toy " + String.valueOf(sFGUID) + " of account " + this.cnth.aei() + " would not come out of the pack; nothing collected.");
            this.cgu("pet_error_toy");
            return;
        }
        rlo rlo2 = new rlo();
        rlo2.cntm = cdi2.getResourceType();
        rlo2.cntn = sFGUID;
        rlo2.cntc = string2;
        rlo2.cnto = agi2 == null ? null : agi2.anj();
        this.cnti = string2;
        this.aac("CALL collectPetToy(" + this.cnth.aei() + ",'" + dzm.atb(string2) + "','" + dzm.atb(string) + "')", 2, true);
        this.cntl.put(this.cljr, rlo2);
    }

    private void aaa(rlo rlo2, String string) {
        nhv.aav(3, "SFPetCollectionManagerServer", "Handing toy " + String.valueOf(rlo2.cntn) + " (" + rlo2.cntm + ") back to account " + this.cnth.aei() + ": " + string + ".");
        fww fww2 = (fww)this.MessageDelegator.aap(7955, this.GUID, this.cnth.getGUID());
        fww2.ResourceTypes = new int[]{rlo2.cntm};
        fww2.ahtg = new int[]{1};
        if (rlo2.cnto != null) {
            fww2.aiko = new afn[]{new afn(new afm[]{rlo2.cnto})};
        }
        fww2.acom = true;
        this.cnth.receiveMessage(fww2);
    }

    private void aaa(rlo rlo2, noo noo2) {
        int n = -1;
        try {
            if (noo2 != null && noo2.lrj() == 0 && noo2.sql() != null) {
                n = noo2.sql().length == 0 ? 0 : rln.aaj(noo2.sql()[0].sqn()[0]);
            }
        }
        catch (RuntimeException runtimeException) {
            n = -1;
        }
        nhv.aav(5, "SFPetCollectionManagerServer", "collectPetToy answered late for account " + this.cnth.aei() + " pet '" + rlo2.cntc + "': status " + n + ".");
        if (n == 1) {
            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_COLLECTED, rln.cky(rlo2.cntc));
        } else {
            this.aaa(rlo2, n == 0 ? "already collected (late answer)" : "the late answer was an error");
            if (n == 0) {
                this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_ALREADY_COLLECTED, rln.cky(rlo2.cntc));
            }
        }
        this.bvn(true);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        String string;
        if (sFMessageBase instanceof fwx) {
            fwx fwx2 = (fwx)sFMessageBase;
            if (!fwx2.aikq) {
                nhv.aav(5, "SFPetCollectionManagerServer", "A toy handed back to account " + this.cnth.aei() + " was NOT created (resource " + (fwx2.ResourceTypes == null || fwx2.ResourceTypes.length == 0 ? "?" : String.valueOf(fwx2.ResourceTypes[0])) + "); refund it by hand.");
            }
            return;
        }
        if (!(sFMessageBase instanceof rsh)) {
            super.receiveMessage(sFMessageBase);
            return;
        }
        rsh rsh2 = (rsh)sFMessageBase;
        if (!this.cnth.awu()) {
            return;
        }
        if (rsh2.ajyf == 0) {
            if (this.MessageDelegator.fcs().TotalTime >= this.cljt) {
                this.bvn(true);
            }
            return;
        }
        if (rsh2.ajyf == 2) {
            if (this.cnth.gxi() != null) {
                this.cnth.gxi().ums();
            }
            if (this.jcl) {
                this.cgu("");
            } else {
                this.bvn(true);
            }
            return;
        }
        String string2 = string = rsh2.cntc == null ? "" : rsh2.cntc;
        if (!this.jcl) {
            this.cgu("pet_error_retry");
            this.bvn(false);
            return;
        }
        if (!this.cgr(string)) {
            this.cgu("pet_error_locked");
            return;
        }
        if (rsh2.ajyf == 1) {
            if (this.cnth.gxi() != null) {
                this.cnth.gxi().aez(string, this.ckv(string));
            }
            this.cgu("");
            return;
        }
        if (rsh2.ajyf == 3) {
            String string3;
            if (this.cljr != 0) {
                this.cgu("pet_error_retry");
                return;
            }
            String string4 = string3 = rsh2.cntd == null ? "" : rsh2.cntd.trim();
            if (string3.length() > 0 && SFCharacterCreatorUtility.aaa(string3, null) != SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
                this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_NICKNAME_INVALID, new nly(string3));
                return;
            }
            this.cnti = string;
            this.cntj = string3;
            this.aac("CALL renamePet(" + this.cnth.aei() + ",'" + dzm.atb(string) + "','" + dzm.atb(string3) + "')", 3, true);
            return;
        }
        nhv.aav(3, "SFPetCollectionManagerServer", "Unrecognised pet collection action " + rsh2.ajyf + " from account " + this.cnth.aei() + "; ignored.");
    }

    private void aac(String string, int n, boolean bl) {
        this.setActive(true);
        this.cljr = this.def++;
        if (this.def <= 0) {
            this.def = 1;
        }
        this.cljs = n;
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
        block18: {
            if (!(sFMiddlewareMessage instanceof man)) {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
                return;
            }
            man man2 = (man)sFMiddlewareMessage;
            if (this.cljr == 0 || man2.qqw() != this.cljr) {
                rlo rlo2 = (rlo)this.cntl.remove(man2.qqw());
                if (rlo2 != null) {
                    this.aaa(rlo2, man2.qrc());
                }
                return;
            }
            int n = this.cljs;
            this.cljr = 0;
            rlo rlo3 = (rlo)this.cntl.remove(man2.qqw());
            noo noo2 = man2.qrc();
            if (noo2 == null || noo2.lrj() != 0 || noo2.sql() == null) {
                this.jcl = false;
                if (rlo3 != null) {
                    this.aaa(rlo3, "the database refused the collect");
                }
                nhv.aav(5, "SFPetCollectionManagerServer", "Pet collection database operation failed.");
                if (this.aoxe) {
                    this.cgu("pet_error_retry");
                }
                return;
            }
            try {
                if (n == 1) {
                    this.aaz(noo2);
                    this.cgu(this.cljg);
                    this.cljg = "";
                    return;
                }
                this.cljg = "pet_error_retry";
                if (n == 2) {
                    int n2 = noo2.sql().length == 0 ? 0 : rln.aaj(noo2.sql()[0].sqn()[0]);
                    rlo rlo4 = rlo3;
                    rlo3 = null;
                    if (n2 == 1) {
                        this.cljg = "";
                        this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_COLLECTED, rln.cky(this.cnti));
                    } else if (rlo4 != null) {
                        this.aaa(rlo4, (String)(n2 == 0 ? "already collected" : "collectPetToy answered status " + n2));
                        if (n2 == 0) {
                            this.cljg = "";
                            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PET_ALREADY_COLLECTED, rln.cky(this.cnti));
                        }
                    }
                } else if (n == 3) {
                    this.cljg = "";
                    if (this.cnth.gxi() != null) {
                        this.cnth.gxi().afa(this.cnti, this.cntj);
                    }
                }
                this.bvn(true);
            }
            catch (RuntimeException runtimeException) {
                this.jcl = false;
                if (rlo3 != null) {
                    this.aaa(rlo3, "the collect's answer could not be read");
                }
                nhv.aav(5, "SFPetCollectionManagerServer", "Invalid pet collection database result: " + runtimeException.getClass().getName());
                if (!this.aoxe) break block18;
                this.cgu("pet_error_retry");
            }
        }
    }

    private void aaz(noo noo2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        if (noo2.sql().length > 4096) {
            throw new IllegalArgumentException("Pet collection exceeds limit");
        }
        for (nop nop2 : noo2.sql()) {
            noj[] nojArray = nop2.sqn();
            String string = rln.aak(nojArray[0]);
            if (string.length() == 0) continue;
            linkedHashMap.put(string, rln.aak(nojArray[1]));
        }
        this.cljq = linkedHashMap;
        this.jcl = true;
        if (this.cnth.axt() > 0) {
            this.cgu("");
        } else {
            this.clju = this.MessageDelegator.fcs().TotalTime + 2.0;
        }
    }

    private static int ckx(String string) {
        if (string == null || SFGamelogicInfo.sby() == null) {
            return 0;
        }
        return SFGamelogicInfo.sby().arm(string);
    }

    private static nlg cky(String string) {
        nlg nlg2;
        int n = rln.ckx(string);
        nlg nlg3 = nlg2 = n > 0 ? SFResourceConstants.brs(n) : null;
        if (nlg2 != null) {
            return nlg2;
        }
        nhv.aav(5, "SFPetCollectionManagerServer", "Pet '" + string + "' has no resource in the tree; naming it raw in the owner's chat line.");
        return new nly(string == null ? "" : string);
    }

    private static int aaj(noj noj2) {
        if (noj2 instanceof nom) {
            return ((nom)noj2).getValue();
        }
        if (noj2 instanceof non) {
            long l = ((non)noj2).sqj();
            if (l < Integer.MIN_VALUE || l > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Pet collection number exceeds range");
            }
            return (int)l;
        }
        return Integer.parseInt(rln.aak(noj2));
    }

    private static String aak(noj noj2) {
        if (noj2 == null || noj2.sqi()) {
            return "";
        }
        return ((noq)noj2).exk();
    }

    private void cgu(String string) {
        if (this.cnth.axt() <= 0) {
            return;
        }
        if (string.length() > 0) {
            this.cnth.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmc(string));
        }
        rsi rsi2 = (rsi)this.MessageDelegator.aap(12861, this.GUID, net.aal(net.bpct, this.cnth.axt(), this.cnth.getGUID().getObjectSpaceGUID()));
        rlm[] rlmArray = new rlm[this.jcl ? this.cljq.size() : 0];
        if (this.jcl) {
            int n = 0;
            for (Map.Entry entry : this.cljq.entrySet()) {
                rlmArray[n++] = rlm.afj((String)entry.getKey(), (String)entry.getValue());
            }
        }
        rsi2.cnsz = rlmArray;
        rsi2.cnta = this.cnth.gxi() == null ? "" : this.cnth.gxi().wmi();
        rsi2.cljg = string;
        this.MessageDelegator.abd(rsi2);
    }
}

