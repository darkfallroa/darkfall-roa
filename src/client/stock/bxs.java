// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bxs
extends bvy
implements rer {
    private static final int npf = 1;
    private static final int npg = 2;
    private static final int nph = 3;
    private static final int npi = 4;
    private static final int npj = 5;
    private static final int npk = 1;
    private static final int npl = 2;
    private static final int cnke = 861337;
    public static final int cnkf = 9999;
    private String cnkg = null;
    private String cnkh = null;
    private static int[] npm = null;
    private fot npn = null;
    private fnv npo = null;
    private fvy npp = null;
    private int npq = 0;
    private int ggo = -1;
    private css npr;
    private cux npc = null;
    private static final double cnki = 3.0;
    private gcb cnkj = null;
    private double cnkk = 0.0;
    private static final float chse = 12.0f;
    private static final float chsf = 3.0f;

    public bxs() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.USE_OBJECT;
        npm = new int[5];
        bxs.npm[0] = 1328;
        bxs.npm[1] = 1360;
        bxs.npm[2] = 9472;
        bxs.npm[3] = 9488;
        bxs.npm[4] = 9504;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public final void aaa(int n, foo foo2) {
        ngg ngg2;
        if (foo2 == null) {
            this.fdb();
            return;
        }
        if (foo2.kor() != 9239) {
            this.fdb();
            return;
        }
        if (!foo2.SourceObjectGUID.equalsObjectSpace(this.GUID)) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        this.npn = (fot)foo2;
        this.npr = (css)this.MessageDelegator.aad(foo2.SourceObjectGUID);
        assert (this.npr != null);
        cdi cdi2 = this.npr.haj().ase(this.npn.ahws);
        if (cdi2 == null) {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vdl)) {
            if (this.npr instanceof cux) {
                cux cux2 = (cux)this.npr;
                if (!cux2.hgt() && cux2.bes() != null) {
                    cux2.bes().bae().aae(this.npn.TargetPosition, this.npn.ahwt);
                }
            } else assert (false);
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vfy)) {
            this.ggo = cdi2.getResourceType();
            this.aab(cdi2.getGUID(), 5, new int[]{4065});
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vaz)) {
            if (this.npr instanceof cux) {
                cux cux3 = (cux)this.npr;
                if (!cux3.hgt() && cux3.bes() != null) {
                    cux3.bes().baj().aah(this.npn.TargetPosition, this.npn.ahwt);
                }
            } else assert (false);
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vfn)) {
            cux cux4;
            if (this.npr instanceof cux && !(cux4 = (cux)this.npr).hgt() && cux4.bes() != null && cux4.bes().bap() != null) {
                cux4.bes().bap().akt(cdi2.getResourceType());
            }
            this.fdb();
            return;
        }
        if (SFGamelogicInfo.sck().containsKey(cdi2.getResourceType())) {
            if (this.npr instanceof cux) {
                cux cux5 = (cux)this.npr;
                if (!cux5.hgt()) {
                    fjn fjn2 = (fjn)this.MessageDelegator.aap(26372, this.getGUID(), cux5.getGUID());
                    fjn2.gdu = cdi2.getResourceType();
                    cux5.bes().receiveMessage(fjn2);
                }
            } else assert (false);
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vfa)) {
            cux cux6;
            if (this.npr instanceof cux && !(cux6 = (cux)this.npr).hgt() && cux6.bes() != null && cux6.bes().bah() != null) {
                cux6.bes().bah().aks(cdi2.getResourceType());
            }
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ule)) {
            cux cux7;
            if (this.npr instanceof cux && !(cux7 = (cux)this.npr).hgt() && cux7.bes() != null && cux7.bes().vmi() != null) {
                cux7.bes().vmi().bvx(cdi2.getGUID());
            }
            if (foo2.lbw()) {
                this.aaa(foo2, true);
            }
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vap)) {
            if (this.npr instanceof cux) {
                cux cux8 = (cux)this.npr;
                if (cux8.bes() != null && !cux8.hgt()) {
                    cux8.bes().azi().aii(cdi2.getResourceType());
                }
            } else assert (false);
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vdm)) {
            if (this.npr instanceof cux) {
                cux cux9 = (cux)this.npr;
                if (cux9.bes() != null && !cux9.hgt()) {
                    cux9.bes().bae().aac(cdi2.getResourceType(), this.npn.mvz);
                }
            } else assert (false);
            this.fdb();
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.vcz)) {
            cux cux10;
            aiq aiq2;
            if (this.npr instanceof cux && (aiq2 = (cux10 = (cux)this.npr).bes()) != null && !cux10.hgt()) {
                aiq2.bag().aaa(this.npn.TargetPosition, this.npn.ahwt, cdi2.getResourceType());
            }
            this.fdb();
            return;
        }
        if (SFResourceConstants.ern(cdi2.getResourceType())) {
            if (this.npr instanceof cux) {
                this.npr.bes().azk().bfo(cdi2.getGUID());
            }
            this.fdb();
            return;
        }
        if (rcu.evn(cdi2.getResourceType()) != 0) {
            if (this.npr instanceof cux) {
                this.npr.bes().wfs().btf(cdi2.getGUID());
            }
            this.fdb();
            return;
        }
        if (SFResourceConstants.ero(cdi2.getResourceType())) {
            if (this.npr instanceof cux) {
                this.npr.bes().azl().bfh(cdi2.getGUID());
            }
            this.fdb();
            return;
        }
        if (SFResourceConstants.fdm(cdi2.getResourceType())) {
            if (this.npr instanceof cux) {
                this.npr.bes().uwa().adl(cdi2.getGUID(), cdi2.getResourceType());
            }
            this.fdb();
            return;
        }
        if (rny.fge(cdi2.getResourceType()) && this.npr instanceof cux) {
            aiq aiq3 = this.npr.bes();
            if (aiq3 != null && !((cux)this.npr).hgt() && aiq3.uvx() != null && this.aab(cdi2, aiq3, "identify")) {
                boolean bl;
                try {
                    bl = aiq3.uvx().adf(cdi2);
                }
                catch (RuntimeException runtimeException) {
                    nhv.aav(5, "SFUseItemFO", "identify: identifyTalisman threw after the seal " + String.valueOf(cdi2.getGUID()) + " ('" + cdi2.getResourceName() + "') of account " + aiq3.aei() + " was taken; if no talisman arrived, refund the seal. " + String.valueOf(runtimeException));
                    aiq3.aaa("[Slayer] Something went wrong breaking the seal. Report this.", SFChatConstants$ChatNotificationType.NOTIFICATION_SLAYER);
                    bl = true;
                }
                if (!bl) {
                    this.aaa(aiq3, cdi2.getResourceType(), 1, "the seal was taken but identifyTalisman granted nothing");
                }
            }
            this.fdb();
            return;
        }
        if (cdi2.getResourceType() == SFResourceConstants.cifv && SFResourceConstants.cifv > 0) {
            ngg ngg3;
            aiq aiq4 = this.npr instanceof cux && !((cux)this.npr).hgt() ? this.npr.bes() : null;
            ngg ngg4 = ngg3 = aiq4 == null ? null : this.aaa(cdi2, aiq4, "attune");
            if (ngg3 != null) {
                try {
                    int n2 = aiq4.vin().elz(cdi2.byd());
                    if (n2 > 0 && !this.wvk().aaa(cdi2.getGUID(), ngg3, n2)) {
                        aiq4.vin().ema(n2);
                        nhv.aav(5, "SFUseItemFO", "attune: the stack " + String.valueOf(cdi2.getGUID()) + " of account " + aiq4.aei() + " would not give up " + n2 + " bottle(s); the credit was taken back.");
                        aiq4.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED);
                    }
                }
                finally {
                    this.wvk().fmj().aaa(cdi2.getGUID(), ngg3);
                }
            }
            this.fdb();
            return;
        }
        boolean bl = !ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.utb);
        cdb cdb2 = this.npr.hag().fgb();
        ngg ngg5 = ngg2 = bl && bxs.aaa(cdb2, cdi2) ? null : cdb2.fmj().aax(cdi2.getGUID(), bl);
        if (ngg2 == null) {
            nhv.aav(3, "SFUseItemFO", "doFunction() Item " + String.valueOf(cdi2.getGUID()) + " ('" + cdi2.getResourceName() + "') could not be locked - another operation holds it; not used.");
            if (this.npr.bes() != null) {
                this.npr.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
            }
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
            return;
        }
        SFGUID sFGUID = this.npr.hag().fgb().getGUID();
        if (cdi2.fnz() || cdi2.getResourceType() == SFResourceConstants.umg || SFResourceConstants.erm(cdi2.getResourceType()) || SFResourceConstants.fdl(cdi2.getResourceType()) || cdi2.getResourceType() == SFResourceConstants.ued || cdi2.getResourceType() == SFResourceConstants.uee || cdi2.getResourceType() == SFResourceConstants.uei) {
            this.npp = (fvy)this.MessageDelegator.aap(7953, this.GUID, sFGUID);
            this.npp.blt(cdi2.getResourceType());
            this.npp.ili = this.npn.ahws;
            this.npp.ord = ngg2;
            this.npp.aiic = 1;
            this.npp.aiid = false;
        } else {
            this.npo = (fnv)this.MessageDelegator.aap(9232, this.GUID, this.njg.getGUID());
            this.npo.blt(cdi2.getResourceType());
            this.npo.hig = SFFunctionConstants.nii;
            this.npo.ahvp = 8;
            this.npo.SourceObjectGUID = this.GUID;
            this.npo.TargetObjectGUID = this.npn.ahws;
            this.npo.ahvi = this.npr.getResourceType();
            this.npo.gpb = this.npo.odg = this.npr.hag().fgb().getGUID();
            this.npo.ili = this.npn.ahws;
            this.npo.ord = ngg2;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.ueb)) {
            String string;
            aiq aiq5;
            if (SFResourceConstants.erm(cdi2.getResourceType())) {
                aiq5 = this.npr.bes();
                string = "INSERT INTO storelog (GameID, WorldID, CharacterID, Handled) VALUES(" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", 1)";
                this.aaa(string, 2, "Accounts");
                String string2 = "UPDATE Accounts.user SET subend = GREATEST(IFNULL(subend, NOW()), NOW()) + INTERVAL 30 DAY WHERE AccountID = " + aiq5.aei();
                this.aaa(string2, 1, "Accounts");
                long l = System.currentTimeMillis();
                long l2 = Math.max(aiq5.bat(), l);
                aiq5.aai(l2 + 2592000000L);
            } else if (SFResourceConstants.fdl(cdi2.getResourceType())) {
                aiq5 = this.npr.bes();
                this.cnkg = "account " + aiq5.aei() + " character " + aiq5.getGUID().getObjectSpaceGUID() + " ('" + aiq5.awb() + "') item " + String.valueOf(cdi2.getGUID());
                this.cnkh = "INSERT INTO store_item_use_log(AccountID, CharacterID, Item, Notes) values(" + aiq5.aei() + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", " + ebq.aoj(cdi2.getResourceName()) + ", " + ebq.aoj("Lifetime access granted (9999 days of game time)") + ")";
                nhv.aav(3, "SFUseItemFO", "Lifetime Token use requested by " + this.cnkg + ".");
                string = "UPDATE Accounts.user SET subend = GREATEST(IFNULL(subend, NOW()), NOW()) + INTERVAL 9999 DAY WHERE AccountID = " + aiq5.aei();
                this.aaa(string, 1, "Accounts");
            } else if (cdi2.getResourceType() == SFResourceConstants.ued) {
                aiq5 = this.npr.bes();
                if (amf.aaa(aiq5, 10)) {
                    string = "INSERT INTO loadout_slot_token_log (AccountID, CharacterID, GameID, WorldID, SlotsAdded) VALUES(" + aiq5.aei() + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", " + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", 10)";
                    this.aaa(string, 0, "Darkfall");
                    if (this.npp != null) {
                        this.MessageDelegator.abf(this.npp);
                    }
                    aiq5.aaa("[Loadout] +10 loadout slots unlocked. Open the bank Loadout tab after your next load.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    if (foo2.lbw()) {
                        this.aaa(foo2, true);
                    }
                } else if (foo2.lbw()) {
                    this.aaa(foo2, false);
                }
                this.fdb();
            } else if (cdi2.getResourceType() == SFResourceConstants.uee) {
                aiq5 = this.npr.bes();
                if (amf.aaa(aiq5, 5)) {
                    string = "INSERT INTO loadout_slot_token_log (AccountID, CharacterID, GameID, WorldID, SlotsAdded) VALUES(" + aiq5.aei() + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", " + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", 5)";
                    this.aaa(string, 0, "Darkfall");
                    if (this.npp != null) {
                        this.MessageDelegator.abf(this.npp);
                    }
                    aiq5.aaa("[Loadout] +5 loadout slots unlocked. Open the bank Loadout tab after your next load.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    if (foo2.lbw()) {
                        this.aaa(foo2, true);
                    }
                } else if (foo2.lbw()) {
                    this.aaa(foo2, false);
                }
                this.fdb();
            } else if (cdi2.getResourceType() == SFResourceConstants.uei) {
                aiq5 = this.npr.bes();
                string = "UPDATE darkfall.player_aliases SET Active = 0 WHERE AccountID = " + aiq5.aei() + " AND CharacterID = " + aiq5.getGUID().getObjectSpaceGUID() + " AND Active = 1";
                this.aaa(string, 0, "Darkfall");
                gum gum2 = (gum)this.MessageDelegator.aap(28427, this.getGUID(), net.aagg);
                gum2.dfe = aiq5.getGUID().getObjectSpaceGUID();
                this.MessageDelegator.abd(gum2);
            } else if (cdi2.getResourceType() == SFResourceConstants.uej) {
                aiq5 = this.npr.bes();
                if (aiq5.agf(SFSpecialEffectConstants.ycy)) {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ALREADY_OWNS, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycy)));
                } else if (aiq5.acv(SFSpecialEffectConstants.ycy)) {
                    if (this.npo != null) {
                        this.MessageDelegator.abd(this.npo);
                    } else if (this.npp != null) {
                        this.MessageDelegator.abd(this.npp);
                    }
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ADD_SUCCESS, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycy)));
                } else {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ADD_FAIL, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycy)));
                }
                this.fdb();
            } else if (cdi2.getResourceType() == SFResourceConstants.uek) {
                aiq5 = this.npr.bes();
                if (aiq5.agf(SFSpecialEffectConstants.ycz)) {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ALREADY_OWNS, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycz)));
                } else if (aiq5.acv(SFSpecialEffectConstants.ycz)) {
                    if (this.npo != null) {
                        this.MessageDelegator.abd(this.npo);
                    } else if (this.npp != null) {
                        this.MessageDelegator.abd(this.npp);
                    }
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ADD_SUCCESS, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycz)));
                } else {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SPECIAL_EFFECT_ADD_FAIL, new nly(SFSpecialEffectConstants.cch(SFSpecialEffectConstants.ycz)));
                }
                this.fdb();
            } else if (cdi2.getResourceType() == SFResourceConstants.ubx) {
                aiq5 = this.npr.bes();
                if (!aiq5.awe()) {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_ADDITIONAL_BANK_SPACE_FULL);
                } else if (aiq5.awf()) {
                    if (this.npo != null) {
                        this.MessageDelegator.abd(this.npo);
                    } else if (this.npp != null) {
                        this.MessageDelegator.abd(this.npp);
                    }
                    string = "INSERT INTO bank_extension_log (AccountID, CharacterID, GameID, WorldID, SlotsAdded) VALUES(" + aiq5.aei() + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", " + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", 1)";
                    this.aaa(string, 0, "Darkfall");
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_ADDITIONAL_BANK_SPACE_ADD_SUCCESS);
                } else {
                    aiq5.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_ADDITIONAL_BANK_SPACE_ADD_FAIL);
                }
                this.fdb();
            } else {
                nhv.aav(3, "SFUseItemFO", "doFunction() store item " + String.valueOf(cdi2.getGUID()) + " ('" + cdi2.getResourceName() + "') has no use here; not used, not consumed.");
                if (this.npr.bes() != null) {
                    this.npr.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED);
                }
                if (foo2.lbw()) {
                    this.aaa(foo2, false);
                }
                this.fdb();
                return;
            }
            aiq5 = this.npr.bes();
            if (aiq5 != null && !SFResourceConstants.fdl(cdi2.getResourceType())) {
                string = "INSERT INTO store_item_use_log(AccountID, CharacterID, Item) values(" + aiq5.aei() + ", " + aiq5.getGUID().getObjectSpaceGUID() + ", " + ebq.aoj(cdi2.getResourceName()) + ")";
                this.ale(string);
            }
            return;
        }
        if (cdi2.getResourceType() == SFResourceConstants.umg) {
            aiq aiq6 = this.npr.bes();
            String string = "INSERT INTO special_items_activated (AccountID, ResourceType, ResourceName, Quantity) VALUES(" + aiq6.aei() + ", " + SFResourceConstants.umg + ", " + ebq.aoj(SFResourceConstants.brt(SFResourceConstants.umg)) + ", 1) ON DUPLICATE KEY UPDATE Quantity = Quantity + 1";
            this.aaa(string, 0, "Accounts");
            return;
        }
        if (ResourceTree.adz(cdi2.getResourceType(), SFResourceConstants.utb)) {
            this.npq = cdi2.getResourceType();
            this.ayz(cdi2.getResourceType());
        } else {
            if (foo2.lbw()) {
                this.aaa(foo2, false);
            }
            this.fdb();
        }
    }

    private void ale(String string) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(861337);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private cec wvk() {
        return (cec)this.npr.hag().fgb();
    }

    public static boolean aaa(cdb cdb2, cdi cdi2) {
        if (cdb2 == null || cdi2 == null) {
            return true;
        }
        for (cem cem2 = cdi2.fqo(); cem2 != null && cem2.fru() != null; cem2 = cem2.fru()) {
            cem cem3;
            cem cem4 = cem3 = cem2.frw() == null ? null : (cem)cdb2.fmj().fok().get(cem2.frw().getGUID());
            if (cem3 == null || !(cem3.frw() instanceof cek) || !((cek)cem3.frw()).frt()) continue;
            return true;
        }
        return false;
    }

    private ngg aaa(cdi cdi2, aiq aiq2, String string) {
        ngg ngg2;
        ngg ngg3 = ngg2 = bxs.aaa(this.wvk(), cdi2) ? null : this.wvk().fmj().aax(cdi2.getGUID(), true);
        if (ngg2 == null) {
            nhv.aav(3, "SFUseItemFO", string + " refused: item " + String.valueOf(cdi2.getGUID()) + " ('" + cdi2.getResourceName() + "') of account " + aiq2.aei() + " is held by another operation (a trade, bank, container or vendor transfer).");
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
        }
        return ngg2;
    }

    private boolean aab(cdi cdi2, aiq aiq2, String string) {
        cec cec2 = this.wvk();
        ngg ngg2 = this.aaa(cdi2, aiq2, string);
        if (ngg2 == null) {
            return false;
        }
        boolean bl = cec2.abh(cdi2);
        cec2.fmj().aaa(cdi2.getGUID(), ngg2);
        if (!bl) {
            nhv.aav(5, "SFUseItemFO", string + " refused: item " + String.valueOf(cdi2.getGUID()) + " ('" + cdi2.getResourceName() + "') of account " + aiq2.aei() + " would not come out of the pack; nothing was granted.");
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED);
        }
        return bl;
    }

    private void aaa(aiq aiq2, int n, int n2, String string) {
        nhv.aav(5, "SFUseItemFO", "Handing back " + n2 + " x '" + ResourceTree.dww(n) + "' to account " + aiq2.aei() + " character " + aiq2.getGUID().getObjectSpaceGUID() + ": " + string + ".");
        fww fww2 = (fww)aiq2.getMessageDelegator().aap(7955, aiq2.getGUID(), aiq2.getGUID());
        fww2.ResourceTypes = new int[]{n};
        fww2.ahtg = new int[]{n2};
        fww2.acom = true;
        aiq2.receiveMessage(fww2);
    }

    private void aah(man man2) {
        noo noo2 = man2.qrc();
        if (man2.qqw() == 2 || man2.qqw() == 861337) {
            if (noo2.lrj() != 0) {
                nhv.aav(5, "SFUseItemFO", "Store item audit INSERT " + man2.qqw() + " failed (non-fatal): " + noo2.lrj());
            }
            return;
        }
        if (this.cnkg != null && (noo2.lrj() != 0 || noo2.sqm() <= 0)) {
            nhv.aav(5, "SFUseItemFO", "Lifetime Token use by " + this.cnkg + " failed (SQL error " + noo2.lrj() + ", rows " + noo2.sqm() + "): nothing granted, token not consumed.");
        }
        if (noo2.lrj() != 0) {
            if (this.npn.lbw()) {
                this.aaa(this.npn, false);
            }
            this.fdb();
            return;
        }
        if (noo2.sqm() > 0) {
            int n = -1;
            if (this.npo != null) {
                this.MessageDelegator.abf(this.npo);
                n = this.npo.hqo();
            } else {
                this.MessageDelegator.abf(this.npp);
                n = this.npp.hqo();
            }
            if (this.cnkh != null) {
                nhv.aav(3, "SFUseItemFO", "Lifetime Token used by " + this.cnkg + ": 9999 days of game time granted.");
                this.ale(this.cnkh);
            }
            int n2 = 30;
            this.npr = (css)this.MessageDelegator.aad(this.npn.SourceObjectGUID);
            if (this.npr == null) {
                nhv.aav(5, "SFUseItemFO", "doFunction() the using creature " + String.valueOf(this.npn.SourceObjectGUID) + " is not on this node - the item was consumed and nothing was granted");
                this.fdb();
                return;
            }
            aiq aiq2 = this.npr.bes();
            if (aiq2 == null) {
                nhv.aav(5, "SFUseItemFO", "doFunction() creature " + String.valueOf(this.npn.SourceObjectGUID) + " has no session object - the item was consumed and nothing was granted");
                this.fdb();
                return;
            }
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC;
            if (SFResourceConstants.erm(n)) {
                aiq2.adc(false);
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ADDED_GAME_TIME;
                n2 = 30;
            } else if (SFResourceConstants.fdl(n)) {
                aiq2.adc(false);
                long l = System.currentTimeMillis();
                long l2 = Math.max(aiq2.bat(), l);
                aiq2.aai(l2 + 863913600000L);
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ADDED_LIFETIME_ACCESS;
            } else if (n == SFResourceConstants.uei) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_NAME_HISTORY_VEILED;
            } else if (n == SFResourceConstants.umg) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_USE_EASTER_EGGS;
                n2 = 1;
            }
            if (sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ADDED_LIFETIME_ACCESS) {
                aiq2.aac(sFChatConstants$ChatNotificationType);
            } else {
                aiq2.aac(sFChatConstants$ChatNotificationType, new nmc(String.valueOf(n2)));
            }
            if (this.npn.lbw()) {
                this.aaa(this.npn, true);
            }
        } else if (this.npn.lbw()) {
            this.aaa(this.npn, false);
        }
        this.fdb();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aah((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1037: {
                this.aaa((gcu)sFMessageBase);
                break;
            }
            case 5634: {
                this.aaa((gdr)sFMessageBase);
                break;
            }
            case 7946: {
                this.aaa((fwl)sFMessageBase);
                break;
            }
            case 9219: {
                this.aaa((fnl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void setScheduledForRemoval() {
        this.cnkj = null;
        if (this.npo != null && this.npo.ord != null) {
            this.aab(this.npo.odg, this.npo.ili, this.npo.ord);
        }
        if (this.npp != null && this.npp.ord != null) {
            this.aab(this.npp.ess(), this.npp.ili, this.npp.ord);
        }
    }

    @Override
    public void bvx(boolean bl) {
        gcb gcb2 = this.cnkj;
        this.cnkj = null;
        if (gcb2 == null) {
            return;
        }
        int n = (int)Math.round((this.MessageDelegator.fcs().TotalTime - this.cnkk) * 1000.0);
        rcu rcu2 = this.wvl();
        if (bl || rcu2 == null || this.npr.isScheduledForRemoval() || !this.npr.bes().awu() || !this.wvm()) {
            nhv.aav(3, "SFUseItemFO", "catalogSettled() Mount summon dropped after " + n + " ms waiting for the cosmetic catalog: the summoner left or the figurine lock was lost. The figurine is kept.");
            if (this.npn.lbw()) {
                this.aaa(this.npn, false);
            }
            this.fdb();
            return;
        }
        this.aaa(gcb2, rcu2);
        nhv.aav(3, "SFUseItemFO", "catalogSettled() Mount summoned after " + n + " ms waiting for the cosmetic catalog, " + (String)(gcb2.cqvj != null ? "wearing skin '" + gcb2.cqvj + "'" : "in the base look (no active skin, or the catalog did not load in time)") + ".");
    }

    private void aaa(gcb gcb2, rcu rcu2) {
        if (rcu2 != null) {
            gcb2.cqvj = rcu2.evo(gcb2.ResourceType);
        }
        this.MessageDelegator.abd(gcb2);
    }

    private rcu wvl() {
        if (!(this.npr instanceof cux) || this.npr.bes() == null) {
            return null;
        }
        return this.npr.bes().wfs();
    }

    private boolean cko(String string) {
        if (this.wvm()) {
            return false;
        }
        nhv.aav(3, "SFUseItemFO", "handleObjectInfoAttributeResponse(" + string + ") figurine " + String.valueOf(this.npn.ahws) + " lost its lock before the spawn - not spawned, the figurine is kept.");
        if (this.npr.bes() != null) {
            this.npr.bes().aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED);
        }
        if (this.npn.lbw()) {
            this.aaa(this.npn, false);
        }
        this.fdb();
        return true;
    }

    private boolean wvm() {
        ngg ngg2;
        SFGUID sFGUID;
        SFGUID sFGUID2 = this.npo != null ? this.npo.ili : (sFGUID = this.npp != null ? this.npp.ili : null);
        ngg ngg3 = this.npo != null ? this.npo.ord : (ngg2 = this.npp != null ? this.npp.ord : null);
        if (sFGUID == null || ngg2 == null || this.npr.hag() == null || this.npr.hag().fgb() == null) {
            return false;
        }
        return this.npr.hag().fgb().fmj().aab(sFGUID, ngg2);
    }

    private void ayz(int n) {
        assert (this.npn != null);
        assert (this.npn.TargetPosition != null);
        assert (this.npn.ahwt != null);
        if (ResourceTree.adz(n, SFResourceConstants.utc)) {
            this.aab(this.npn.ahws, 1, npm);
        } else if (ResourceTree.adz(n, SFResourceConstants.utf)) {
            this.aab(this.npn.ahws, 2, ddw.uai);
        } else if (ResourceTree.adz(n, SFResourceConstants.utg)) {
            int[] nArray = new int[]{1360, 9472, 9552, 12352};
            this.aab(this.npn.ahws, 3, nArray);
        } else if (ResourceTree.adz(n, SFResourceConstants.uth)) {
            int[] nArray = new int[]{1360, 9472, 9568};
            this.aab(this.npn.ahws, 4, nArray);
        } else {
            if (this.npn.lbw()) {
                this.aaa(this.npn, false);
            }
            this.fdb();
        }
    }

    private afm aab(int n, afm[] afmArray) {
        assert (n > 0);
        assert (afmArray != null);
        int n2 = afmArray.length;
        for (int i = 0; i < n2; ++i) {
            if (afmArray[i] == null || afmArray[i].getType() != n) continue;
            return afmArray[i];
        }
        return null;
    }

    private int aac(int n, afm[] afmArray) {
        afm afm2 = this.aab(n, afmArray);
        if (afm2 == null) {
            return -1;
        }
        switch (n) {
            case 9488: {
                afu afu2 = (afu)afm2;
                return (int)afu2.aom();
            }
            case 9504: {
                agi agi2 = (agi)afm2;
                return ResourceTree.arm(agi2.aqc());
            }
            case 9536: {
                agi agi3 = (agi)afm2;
                return ResourceTree.arm(agi3.aqc());
            }
            case 9520: {
                agi agi4 = (agi)afm2;
                return ResourceTree.arm(agi4.aqc());
            }
            case 9552: {
                agi agi5 = (agi)afm2;
                return ResourceTree.arm(agi5.aqc());
            }
            case 9568: {
                agi agi6 = (agi)afm2;
                return ResourceTree.arm(agi6.aqc());
            }
        }
        return -1;
    }

    private float aad(afm[] afmArray) {
        afu afu2 = (afu)this.aab(12352, afmArray);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }

    private float aae(afm[] afmArray) {
        afu afu2 = (afu)this.aab(9472, afmArray);
        if (afu2 == null) {
            return 0.0f;
        }
        return afu2.aom();
    }

    private String aaf(afm[] afmArray) {
        agi agi2 = (agi)this.aab(1360, afmArray);
        if (agi2 == null) {
            return null;
        }
        return agi2.aqc();
    }

    private void aaa(fnl fnl2) {
        if (fnl2.ahuc && this.npo != null) {
            this.npo.ord = null;
        }
        if (this.npn.lbw()) {
            this.aaa(this.npn, fnl2.ahuc);
        }
        this.fdb();
    }

    private void aaa(fwl fwl2) {
        if (fwl2.rjq == 7) {
            if (fwl2.agf) {
                // empty if block
            }
            if (this.npn.lbw()) {
                this.aaa(this.npn, fwl2.agf);
            }
        }
        this.fdb();
    }

    private void aaa(gcu gcu2) {
        assert (this.npo != null || this.npp != null);
        if (gcu2.eer == null) {
            this.fdb();
            return;
        }
        if (gcu2.aiti) {
            if (this.npo != null) {
                this.MessageDelegator.abf(this.npo);
            } else {
                this.MessageDelegator.abf(this.npp);
            }
            gtx gtx2 = (gtx)this.MessageDelegator.aap(3597, this.GUID, net.bpgk);
            gtx2.dbz = net.bmt(this.npn.SourceObjectGUID);
            gtx2.mvz = this.npn.mvz;
            gtx2.npq = this.npq;
            this.MessageDelegator.abd(gtx2);
        } else {
            if (this.npn.lbw()) {
                this.aaa(this.npn, false);
            }
            this.fdb();
        }
    }

    private SFVector3 abd(SFVector3 sFVector3, nir nir2) {
        SFVector3 sFVector32;
        if (sFVector3 == null || this.npr == null || this.npr.gdz() == null) {
            return sFVector3;
        }
        SFVector3 sFVector33 = this.npr.gdz().gav();
        if (sFVector33 == null) {
            return sFVector3;
        }
        float f = sFVector3.x - sFVector33.x;
        float f2 = sFVector3.z - sFVector33.z;
        float f3 = (float)Math.sqrt(f * f + f2 * f2);
        if (f3 >= 12.0f) {
            return sFVector3;
        }
        if (f3 < 3.0f) {
            if (nir2 == null) {
                return sFVector3;
            }
            sFVector32 = nir2.akc(new SFVector3(0.0f, 0.0f, 1.0f));
            f = sFVector32.x;
            f2 = sFVector32.z;
            f3 = (float)Math.sqrt(f * f + f2 * f2);
            if (f3 <= 1.0E-4f) {
                return sFVector3;
            }
        }
        sFVector32 = new SFVector3(sFVector3);
        sFVector32.x = sFVector33.x + f / f3 * 12.0f;
        sFVector32.z = sFVector33.z + f2 / f3 * 12.0f;
        return sFVector32;
    }

    private void aaa(gdr gdr2) {
        switch (gdr2.hqo()) {
            case 1: {
                afm[] afmArray = gdr2.caq;
                if (afmArray == null) {
                    this.fdb();
                    return;
                }
                String string = this.aaf(afmArray);
                int n = this.aac(9504, afmArray);
                int n2 = this.aac(9488, afmArray);
                float f = this.aae(afmArray);
                boolean bl = true;
                if (string == null) {
                    bl = false;
                } else if (n <= 0) {
                    bl = false;
                } else if (n2 < 0) {
                    bl = false;
                } else if (f < 0.0f) {
                    bl = false;
                }
                if (!bl) {
                    if (this.npn.lbw()) {
                        this.aaa(this.npn, false);
                    }
                    this.fdb();
                    return;
                }
                if (this.cko("BOAT")) {
                    return;
                }
                epw epw2 = (epw)this.MessageDelegator.aap(3073, this.GUID, net.bozu);
                epw2.ResourceType = n;
                epw2.nfb = n2;
                epw2.Position = this.abd(this.npn.TargetPosition, this.npn.ahwt);
                epw2.Rotation = this.npn.ahwt;
                epw2.ont = string;
                epw2.jhb = f;
                epw2.ste = net.bmt(this.getGUID());
                this.MessageDelegator.abd(epw2);
                break;
            }
            case 2: {
                afm[] afmArray = gdr2.caq;
                if (afmArray == null) {
                    this.fdb();
                    return;
                }
                String string = this.aaf(afmArray);
                int n = this.aac(9536, afmArray);
                int n3 = this.aac(9520, afmArray);
                float f = this.aae(afmArray);
                boolean bl = true;
                if (string == null) {
                    bl = false;
                } else if (n <= 0) {
                    bl = false;
                } else if (n3 <= 0) {
                    bl = false;
                } else if (f < 0.0f) {
                    bl = false;
                }
                if (!bl) {
                    if (this.npn.lbw()) {
                        this.aaa(this.npn, false);
                    }
                    this.fdb();
                    return;
                }
                fql fql2 = (fql)this.MessageDelegator.aap(8449, this.GUID, net.bozw);
                fql2.aai(n);
                fql2.cor(n3);
                fql2.setPosition(this.npn.TargetPosition);
                fql2.setRotation(this.npn.ahwt);
                fql2.and(true);
                fql2.axa(true);
                fql2.bgj(null);
                fql2.avn(false);
                fql2.ont = string;
                fql2.jhb = f;
                this.MessageDelegator.abd(fql2);
                break;
            }
            case 3: {
                afm[] afmArray = gdr2.caq;
                if (afmArray == null) {
                    this.fdb();
                    return;
                }
                String string = this.aaf(afmArray);
                int n = this.aac(9552, afmArray);
                float f = this.aae(afmArray);
                float f2 = this.aad(afmArray);
                String string2 = ResourceTree.dww(n);
                boolean bl = true;
                if (string == null) {
                    bl = false;
                } else if (n <= 0) {
                    bl = false;
                } else if (!ResourceTree.aak(n, SFResourceConstants.uco, false)) {
                    bl = false;
                } else if (f < 0.0f) {
                    bl = false;
                } else if (f2 < 0.0f) {
                    bl = false;
                }
                if (!bl) {
                    if (this.npn.lbw()) {
                        this.aaa(this.npn, false);
                    }
                    this.fdb();
                    return;
                }
                if (this.cko("MOUNT")) {
                    return;
                }
                gcb gcb2 = (gcb)this.MessageDelegator.aap(14593, this.GUID, net.bozz);
                gcb2.ResourceType = n;
                gcb2.Position = this.npn.TargetPosition;
                gcb2.Rotation = this.npn.ahwt;
                gcb2.ont = string;
                gcb2.jhb = f;
                gcb2.jia = f2;
                gcb2.ste = net.bmt(this.getGUID());
                rcu rcu2 = this.wvl();
                if (rcu2 != null && rcu2.aaa(this, 3.0)) {
                    this.cnkj = gcb2;
                    this.cnkk = this.MessageDelegator.fcs().TotalTime;
                    break;
                }
                this.aaa(gcb2, rcu2);
                break;
            }
            case 4: {
                afm[] afmArray = gdr2.caq;
                if (afmArray == null) {
                    this.fdb();
                    return;
                }
                String string = this.aaf(afmArray);
                int n = this.aac(9568, afmArray);
                float f = this.aae(afmArray);
                boolean bl = true;
                if (string == null) {
                    bl = false;
                } else if (n <= 0) {
                    bl = false;
                } else if (f < 0.0f) {
                    bl = false;
                }
                if (!bl) {
                    if (this.npn.lbw()) {
                        this.aaa(this.npn, false);
                    }
                    this.fdb();
                    return;
                }
                if (this.cko("WARHULK")) {
                    return;
                }
                hai hai2 = (hai)this.MessageDelegator.aap(17665, this.GUID, net.bozy);
                hai2.ResourceType = n;
                hai2.Position = this.npn.TargetPosition;
                hai2.Rotation = this.npn.ahwt;
                hai2.ont = string;
                hai2.jhb = f;
                hai2.ste = net.bmt(this.getGUID());
                this.MessageDelegator.abd(hai2);
                break;
            }
            case 5: {
                if (this.npr instanceof cux) {
                    afm[] afmArray = gdr2.caq;
                    if (afmArray == null) {
                        nhv.acy("SFUseItemFO", "handleObjectInfoAttributeResponse(OBELISK) Attributes array is null.");
                        this.fdb();
                        return;
                    }
                    afm afm2 = this.aab(4065, afmArray);
                    if (afm2 == null) {
                        nhv.acz("SFUseItemFO", "Obelisk GUID null");
                        this.fdb();
                        return;
                    }
                    SFGUID sFGUID = ((afw)afm2).aoo();
                    cux cux2 = (cux)this.npr;
                    if (!cux2.hgt() && cux2.bes() != null) {
                        cux2.bes().baf().aaa(this.npn.TargetPosition, this.npn.ahwt, this.ggo, sFGUID);
                    }
                } else assert (false);
                this.fdb();
                return;
            }
            default: {
                return;
            }
        }
    }

    private void aab(SFGUID sFGUID, SFGUID sFGUID2, ngg ngg2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (ngg2 != null);
        fvt fvt2 = (fvt)this.MessageDelegator.aap(7952, this.GUID, sFGUID);
        fvt2.aihv = new SFGUID[]{sFGUID2};
        fvt2.osj = new ngg[]{ngg2};
        this.MessageDelegator.abd(fvt2);
    }
}

