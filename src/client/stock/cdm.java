// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$DropTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$ActivatableActions;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.SFItemInteractionDispatcher$InteractionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cdm
extends cdl {
    private cdc ogt = null;
    private boolean ooq = false;
    private Map oor = ner.rzk();
    private int def = 1;
    private SFGUID nwj = null;
    private fus oos;

    public SFGUID fgp() {
        return this.nwj;
    }

    public void aqk(SFGUID sFGUID) {
        this.nwj = sFGUID;
    }

    @Override
    public final cdb fgb() {
        return this.ogt;
    }

    @Override
    public final void aab(cdb cdb2) {
        if (this.ogt == null) {
            assert (cdb2 != null);
            assert (cdb2 instanceof cdc);
            this.ogt = (cdc)cdb2;
        } else {
            assert (cdb2 == null);
            this.ogt = (cdc)cdb2;
        }
    }

    public final void ald(boolean bl) {
        this.ooq = bl;
    }

    public final void aaa(fup fup2) {
        int gkb2;
        int[] nArray = dho.bzb(SFResourceConstants.uqq);
        if (nArray == null || nArray.length <= 0) {
            nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) craftingSkills is invalid for Multi Tool");
            return;
        }
        cuv cuv2 = (cuv)this.oid;
        ArrayList arrayList = ner.rzj();
        if (!cuv2.hfv().aaa(SFSessionConstants$SessionTypes.SESSION_CRAFTING)) {
            nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) A crafting session can not be started.");
            return;
        }
        int[] object = nArray;
        int nArray2 = object.length;
        for (gkb2 = 0; gkb2 < nArray2; ++gkb2) {
            int n = object[gkb2];
            arrayList.add(n);
        }
        SFGUID sFGUID = ((cuv)this.oid).hbf().itt();
        if (sFGUID == null) {
            nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) ServerSkillOwnerGUID is null.");
            return;
        }
        if (arrayList.isEmpty()) {
            return;
        }
        int[] nArray3 = new int[arrayList.size()];
        for (gkb2 = 0; gkb2 < arrayList.size(); ++gkb2) {
            nArray3[gkb2] = (Integer)arrayList.get(gkb2);
        }
        gkb gkb3 = (gkb)this.MessageDelegator.aap(4867, this.GUID, sFGUID);
        gkb3.vqp = false;
        gkb3.vqq = nArray3;
        gkb3.vqr = new int[0];
        gkb3.vkw = SFResourceConstants.uqq;
        if (this.nwj == null) {
            nhv.aav(5, "SFInteractionManagerClient", "activateGUI() DynamicContainerGUID is null.");
        } else {
            gkb3.nwj = this.nwj;
        }
        this.MessageDelegator.abd(gkb3);
    }

    public final void aau(cdi cdi2) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
        if (njb2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "activateAlternateUse() ListItem was not found for resource '" + cdi2.getResourceName() + "' with GUID " + String.valueOf(cdi2.getGUID()));
            return;
        }
        if (this.aaa(njb2)) {
            if (this.ooq) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ACTIVATION_NOT_ALLOWED, new nlg[0]);
            }
            return;
        }
        switch (njb2.sje()) {
            case ACTIVATABLE_ACTION_NONE: {
                break;
            }
            case ACTIVATABLE_ACTION_BIND: {
                if (cdi2.getResourceType() != SFResourceConstants.vaj) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateAlternateUse(BIND) Invalid resource having '" + String.valueOf((Object)njb2.sjd()) + "': '" + cdi2.getResourceName() + "'");
                    return;
                }
                int n = SFSkillConstants.weg;
                css css2 = (css)this.oid;
                if (!css2.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg2 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg2, cdi2.fnw());
                    }
                    return;
                }
                grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh2.SkillType = SFSkillConstants.weg;
                grh2.ConfigType = 4;
                grh2.TargetObjectGUID = cdi2.getGUID();
                css2.had().aaf(grh2);
                break;
            }
            case ACTIVATABLE_ACTION_TELEPORT: {
                if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.urt)) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(TELEPORT) Invalid resource having '" + String.valueOf((Object)njb2.sjd()) + "': '" + cdi2.getResourceName() + "'");
                    return;
                }
                int n = SFSkillConstants.wef;
                css css3 = (css)this.oid;
                if (!css3.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg3 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg3, cdi2.fnw());
                    }
                    return;
                }
                grh grh3 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh3.SkillType = n;
                grh3.ConfigType = 4;
                grh3.TargetObjectGUID = cdi2.getGUID();
                css3.had().aaf(grh3);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryManagerClient", "activateAlternateUse() Resource '" + njb2.getName() + "' has invalid Alternate Action.");
                nhv.aav(5, "SFInventoryManagerClient", "activateAlternateUse() " + String.valueOf((Object)njb2.sje()));
                return;
            }
        }
    }

    public final void aav(cdi cdi2) {
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(cdi2.getResourceType());
        if (njb2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() ListItem was not found for resource '" + cdi2.getResourceName() + "' with GUID " + String.valueOf(cdi2.getGUID()));
            return;
        }
        if (this.aab(njb2)) {
            if (this.ooq) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_ACTIVATION_NOT_ALLOWED, new nlg[0]);
            }
            return;
        }
        SFInventoryConstants$ActivatableActions sFInventoryConstants$ActivatableActions = njb2.sjd();
        if (sFInventoryConstants$ActivatableActions.equals((Object)SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_USE) && SFResourceConstants.bqy(cdi2.getResourceType()) && !cdi2.dpb()) {
            sFInventoryConstants$ActivatableActions = SFInventoryConstants$ActivatableActions.ACTIVATABLE_ACTION_ATTACH;
        }
        switch (sFInventoryConstants$ActivatableActions) {
            case ACTIVATABLE_ACTION_NONE: {
                break;
            }
            case ACTIVATABLE_ACTION_MOUNT_CONSUME: {
                break;
            }
            case ACTIVATABLE_ACTION_ATTACH: {
                if (cdi2.fny()) {
                    return;
                }
                fvw fvw2 = (fvw)this.MessageDelegator.aap(7960, this.GUID, this.GUID);
                fvw2.zbe = cdi2.cbp();
                fvw2.ahxo = cdi2.getGUID();
                fvw2.aigv = this.ogt.getGUID();
                if (cdi2.dpb()) {
                    if (cdi2.foa()) {
                        return;
                    }
                    if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ugx) && !SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ulo)) {
                        SFGUID sFGUID = cdi2.fqp();
                        fvw2.zbf = sFGUID != null && this.ogt.arx(sFGUID) ? sFGUID : this.ogt.getGUID();
                    }
                } else {
                    cew cew2 = this.ogt.fmi().frg();
                    if (cew2 == null) {
                        return;
                    }
                    fvw2.zbf = cew2.getGUID();
                    fvw2.ork = -1;
                }
                if (this.aat(cdi2) && !cdi2.foa()) {
                    this.oom = this.MessageDelegator.fcs().TotalTime;
                }
                this.aaf(fvw2);
                break;
            }
            case ACTIVATABLE_ACTION_BIND: {
                if (cdi2.getResourceType() != SFResourceConstants.vai) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(BIND) Invalid resource having '" + String.valueOf((Object)njb2.sjd()) + "': '" + cdi2.getResourceName() + "'");
                    return;
                }
                int n = SFSkillConstants.weg;
                css css2 = (css)this.oid;
                if (!css2.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg2 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg2, cdi2.fnw());
                    }
                    return;
                }
                grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh2.SkillType = SFSkillConstants.weg;
                grh2.ConfigType = 4;
                grh2.TargetObjectGUID = cdi2.getGUID();
                css2.had().aaf(grh2);
                break;
            }
            case ACTIVATABLE_ACTION_OPEN_PACKAGE: {
                int n = SFSkillConstants.vxv;
                css css3 = (css)this.oid;
                if (!css3.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg3 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg3, cdi2.fnw());
                    }
                    return;
                }
                grh grh3 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh3.SkillType = n;
                grh3.ConfigType = 4;
                grh3.TargetObjectGUID = cdi2.getGUID();
                css3.had().aaf(grh3);
                break;
            }
            case ACTIVATABLE_ACTION_CONSUME: {
                int n = 0;
                if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ukd)) {
                    n = SFSkillConstants.vxw;
                } else if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ukq) || SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ukr)) {
                    n = SFSkillConstants.vxx;
                } else {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(CONSUME) Invalid consumable resource provided: '" + cdi2.getResourceName() + "'");
                    return;
                }
                css css4 = (css)this.oid;
                if (!css4.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg4 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg4, cdi2.fnw());
                    }
                    return;
                }
                grh grh4 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh4.SkillType = n;
                grh4.ConfigType = 4;
                grh4.TargetObjectGUID = cdi2.getGUID();
                if (n == SFSkillConstants.vxx || n == SFSkillConstants.vxw) {
                    grh4.ajrv = cdi2.getResourceType();
                }
                css4.had().aaf(grh4);
                break;
            }
            case ACTIVATABLE_ACTION_OPEN: {
                if (!cdi2.fnx()) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(OPEN) Resource '" + cdi2.getResourceName() + "' with GUID " + String.valueOf(cdi2.getGUID()) + " is not a container.");
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(OPEN) It should not have '" + njb2.sjd().name() + "'");
                    return;
                }
                this.ogt.ash(cdi2.getGUID());
                break;
            }
            case ACTIVATABLE_ACTION_VIEW: {
                if (cdi2.getResourceType() == SFResourceConstants.uef) {
                    fpn fpn2 = (fpn)this.MessageDelegator.aap(2582, this.getGUID(), net.bpct);
                    fpn2.gpb = cdi2.cbp();
                    fpn2.ili = cdi2.getGUID();
                    this.MessageDelegator.abc(fpn2);
                    break;
                }
                if (cdi2.getResourceType() == SFResourceConstants.ueg) {
                    fpw fpw2 = (fpw)this.MessageDelegator.aap(2583, this.getGUID(), net.bpct);
                    fpw2.gpb = cdi2.cbp();
                    fpw2.ili = cdi2.getGUID();
                    this.MessageDelegator.abc(fpw2);
                    break;
                }
                if (cdi2.getResourceType() == SFResourceConstants.ueh) {
                    fpp fpp2 = (fpp)this.MessageDelegator.aap(2585, this.getGUID(), net.bpct);
                    fpp2.gpb = cdi2.cbp();
                    fpp2.ili = cdi2.getGUID();
                    this.MessageDelegator.abc(fpp2);
                    break;
                }
                if (SFResourceConstants.bur(cdi2.getResourceType())) {
                    afm afm2 = cdi2.acx(10976);
                    if (afm2 == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(): Map doesn't have a position attribute");
                        break;
                    }
                    if (!(afm2 instanceof agj)) {
                        nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(): Map position isn't a vector3");
                        assert (false);
                        break;
                    }
                    fqd fqd2 = (fqd)this.MessageDelegator.aap(2580, this.getGUID(), net.bpct);
                    fqd2.gpb = cdi2.cbp();
                    fqd2.ili = cdi2.getGUID();
                    fqd2.Position = ((agj)afm2).aqe();
                    this.MessageDelegator.abc(fqd2);
                    break;
                }
                nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(): Don't know how to view a " + cdi2.getResourceName());
                assert (false);
                break;
            }
            case ACTIVATABLE_ACTION_READ: {
                int n = SFSkillConstants.vxz;
                css css5 = (css)this.oid;
                if (!css5.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg5 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg5, cdi2.fnw());
                    }
                    return;
                }
                grh grh5 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh5.SkillType = n;
                grh5.ConfigType = 4;
                grh5.TargetObjectGUID = cdi2.getGUID();
                css5.had().aaf(grh5);
                break;
            }
            case ACTIVATABLE_ACTION_CONQUER_GLYPH: {
                if (cdi2.getResourceType() != SFResourceConstants.val) {
                    return;
                }
                cgk cgk2 = (cgk)this.MessageDelegator.kbw().kbs().aad(net.bpbq);
                if (cgk2 == null) {
                    return;
                }
                cgk2.abq(cdi2);
                break;
            }
            case ACTIVATABLE_ACTION_START_CONQUEST: {
                if (cdi2.getResourceType() != SFResourceConstants.vam && cdi2.getResourceType() != SFResourceConstants.cook) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CONQUEST) Invalid resourcetype of item: '" + cdi2.getResourceName() + "'");
                    return;
                }
                cgs cgs2 = (cgs)this.MessageDelegator.kbw().kbs().aad(net.bpbu);
                if (cgs2 == null) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CONQUEST) Could not find ClanStoneManagement.");
                    return;
                }
                cgs2.abr(cdi2);
                break;
            }
            case ACTIVATABLE_ACTION_EXTEND_CONQUEST_TIMER: {
                if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vav)) {
                    nhv.aav(5, this.getClass().getSimpleName(), "activateInventoryItem(EXTEND_CONQUEST_TIMER) : Invalid Item ResourceType!!!... ResourceType = " + cdi2.getResourceType() + "... ResourceName = " + cdi2.getResourceName());
                    assert (false);
                    return;
                }
                cgs cgs3 = (cgs)this.MessageDelegator.kbw().kbs().aad(net.bpbu);
                if (cgs3 == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "activateInventoryItem(EXTEND_CONQUEST_TIMER) : Clan Stone Management Cannot Be Located!!!");
                    assert (false);
                    return;
                }
                cgs3.abt(cdi2);
                break;
            }
            case ACTIVATABLE_ACTION_PROTECT_CITY_FROM_CONQUEST: {
                if (!SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vas)) {
                    nhv.aav(5, this.getClass().getSimpleName(), "activateInventoryItem(PROTECT_CITY_FROM_CONQUEST) : Invalid Item ResourceType!!!... ResourceType = " + cdi2.getResourceType() + "... ResourceName = " + cdi2.getResourceName());
                    assert (false);
                    return;
                }
                cgs cgs4 = (cgs)this.MessageDelegator.kbw().kbs().aad(net.bpbu);
                if (cgs4 == null) {
                    nhv.aav(5, this.getClass().getSimpleName(), "activateInventoryItem(PROTECT_CITY_FROM_CONQUEST) : Clan Stone Management Cannot Be Located!!!");
                    assert (false);
                    return;
                }
                cgs4.abs(cdi2);
                break;
            }
            case ACTIVATABLE_ACTION_START_CRAFTING: {
                int gkb2;
                boolean bl = SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.urn);
                if (!bl) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) Invalid resource having '" + String.valueOf((Object)njb2.sjd()) + "': '" + cdi2.getResourceName() + "'");
                    return;
                }
                int[] nArray = dho.bzb(cdi2.getResourceType());
                if (nArray == null || nArray.length <= 0) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) craftingSkills is invalid for resource '" + cdi2.getResourceName() + "'");
                    return;
                }
                cuv cuv2 = (cuv)this.oid;
                ArrayList arrayList = ner.rzj();
                if (!cuv2.hfv().aaa(SFSessionConstants$SessionTypes.SESSION_CRAFTING)) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) A crafting session can not be started.");
                    return;
                }
                int[] object = nArray;
                int nArray2 = object.length;
                for (gkb2 = 0; gkb2 < nArray2; ++gkb2) {
                    int n = object[gkb2];
                    if (!cuv2.had().bzh(n)) continue;
                    arrayList.add(n);
                }
                SFGUID sFGUID = ((cuv)this.oid).hbf().itt();
                if (sFGUID == null) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(START_CRAFTING) ServerSkillOwnerGUID is null.");
                    return;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                int[] nArray3 = new int[arrayList.size()];
                for (gkb2 = 0; gkb2 < arrayList.size(); ++gkb2) {
                    nArray3[gkb2] = (Integer)arrayList.get(gkb2);
                }
                gkb gkb3 = (gkb)this.MessageDelegator.aap(4867, this.GUID, sFGUID);
                gkb3.vqp = false;
                gkb3.vqq = nArray3;
                gkb3.vqr = new int[0];
                gkb3.vkw = cdi2.getResourceType();
                if (this.nwj == null) {
                    nhv.aav(5, "SFInteractionManagerClient", "activateGUI() DynamicContainerGUID is null.");
                } else {
                    gkb3.nwj = this.nwj;
                }
                this.MessageDelegator.abd(gkb3);
                break;
            }
            case ACTIVATABLE_ACTION_TELEPORT: {
                if (cdi2.getResourceType() != SFResourceConstants.vaj) {
                    nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem(TELEPORT) Invalid resource having '" + String.valueOf((Object)njb2.sjd()) + "': '" + cdi2.getResourceName() + "'");
                    return;
                }
                int n = SFSkillConstants.wee;
                css css6 = (css)this.oid;
                if (!css6.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg6 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg6, cdi2.fnw());
                    }
                    return;
                }
                grh grh6 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh6.SkillType = n;
                grh6.ConfigType = 4;
                grh6.TargetObjectGUID = cdi2.getGUID();
                css6.had().aaf(grh6);
                break;
            }
            case ACTIVATABLE_ACTION_USE: {
                int n = SFSkillConstants.vye;
                css css7 = (css)this.oid;
                if (!css7.had().bzh(n)) {
                    if (this.ooq) {
                        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_MISSING;
                        nlg nlg7 = SFSkillConstants.bwp(n);
                        this.aaa(sFChatConstants$ChatNotificationType, nlg7, cdi2.fnw());
                    }
                    return;
                }
                grh grh7 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                grh7.SkillType = n;
                grh7.ConfigType = 4;
                grh7.TargetObjectGUID = cdi2.getGUID();
                grh7.TargetResourceType = cdi2.getResourceType();
                css7.had().aaf(grh7);
                break;
            }
            case ACTIVATABLE_ACTION_INTERACT: {
                SFGUID sFGUID = cdi2.getGUID();
                int n = cdi2.getResourceType();
                fps fps2 = (fps)this.MessageDelegator.aap(2581, this.GUID, net.bpct);
                fps2.ahxo = sFGUID;
                fps2.ahxp = n;
                fps2.ahxq = SFItemInteractionDispatcher$InteractionType.CLICK;
                this.MessageDelegator.abd(fps2);
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() Resource '" + njb2.getName() + "' has invalid ActivatableAction.");
                nhv.aav(5, "SFInventoryManagerClient", "activateInventoryItem() " + String.valueOf((Object)njb2.sjd()));
                return;
            }
        }
    }

    @Override
    public final void cleanUp() {
        super.cleanUp();
    }

    public final SFGUID ale(boolean bl) {
        assert (this.Initialized);
        assert (this.ogt != null);
        return this.ogt.aav(this.ogt.getGUID(), bl);
    }

    @Override
    public final cdi ase(SFGUID sFGUID) {
        assert (this.Initialized);
        assert (this.ogt != null);
        return this.ogt.ase(sFGUID);
    }

    @Override
    public final boolean ano() {
        return false;
    }

    public final void fpb() {
        if (this.ogt != null) {
            this.ogt.fmv();
        }
    }

    @Override
    protected void aaa(fwj fwj2) {
        switch (fwj2.kor()) {
            case 8009: {
                this.aaa((fup)fwj2);
                break;
            }
            case 7959: {
                this.aaa((fvo)fwj2);
                break;
            }
            case 8007: {
                this.aab((fus)fwj2);
                break;
            }
            case 8008: {
                this.aaa((fut)fwj2);
                break;
            }
            case 8012: {
                this.aab((fuv)fwj2);
                break;
            }
            case 8013: {
                this.aaa((fuw)fwj2);
                break;
            }
            case 7960: {
                this.aaf((fvw)fwj2);
                break;
            }
            case 8014: {
                this.aaa((fvl)fwj2);
                break;
            }
            case 7961: {
                this.aaa((fvx)fwj2);
                break;
            }
            case 7969: {
                this.aaa((fwb)fwj2);
                break;
            }
            case 7970: {
                this.aaa((fwc)fwj2);
                break;
            }
            case 7985: {
                this.aaa((fvb)fwj2);
                break;
            }
            case 7986: {
                this.aaa((fvc)fwj2);
                break;
            }
            case 8010: {
                this.aaa((fuz)fwj2);
                break;
            }
            case 8011: {
                this.aaa((fxb)fwj2);
                break;
            }
            case 7999: {
                this.aaa((fux)fwj2);
                break;
            }
            case 8000: {
                this.aaa((fuy)fwj2);
                break;
            }
            default: {
                super.aaa(fwj2);
            }
        }
    }

    private SFGUID asb(SFGUID sFGUID) {
        return net.acu(sFGUID, this.GUID.getNodeID());
    }

    private void aaa(fuz fuz2) {
        if (fuz2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeRuneSlotPositionRequest() ItemGUID is null");
            return;
        }
        if (fuz2.aigx < 0) {
            return;
        }
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeRuneSlotPositionRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            cdi cdi2 = this.ogt.ase(fuz2.ili);
            if (cdi2 == null) {
                nhv.aav(5, "SFInventoryManagerClient", "handleChangeRuneSlotPositionRequest() Could not find item " + String.valueOf(fuz2.ili));
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            }
        }
        if (bl) {
            fuz2.aal(this.GUID);
            fuz2.bfa(((cdt)this.oid).fpd());
            this.MessageDelegator.abd(fuz2);
        } else if (this.ooq && sFChatConstants$ChatNotificationType != null) {
            this.aaa(sFChatConstants$ChatNotificationType, new nlg[0]);
        }
    }

    private void aaa(fxb fxb2) {
        switch (fxb2.aikx) {
            case 1: {
                this.aad(fxb2);
                break;
            }
            case 2: {
                this.aac(fxb2);
                break;
            }
            case 4: {
                this.aab(fxb2);
            }
        }
    }

    private void aab(fxb fxb2) {
        if (fxb2.czd == null || fxb2.czd.equals(SFVector3.ZERO)) {
            nhv.aav(5, "SFInventoryManagerClient", "handleEditRuneBookSlotLabel() position is invalid");
            return;
        }
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleEditRuneBookSlotLabel() ItemGUID is null.");
            return;
        }
        cdi cdi2 = this.ogt.ase(fxb2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleEditRuneBookSlotLabel() runebook could not be found.");
            return;
        }
        fxb2.aal(this.GUID);
        fxb2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fxb2);
    }

    private void aac(fxb fxb2) {
        if (fxb2.czd == null || fxb2.czd.equals(SFVector3.ZERO)) {
            nhv.aav(5, "SFInventoryManagerClient", "handleRemoveEntryToRuneBook() position is invalid");
            return;
        }
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleRemoveEntryToRuneBook() ItemGUID is null.");
            return;
        }
        cdi cdi2 = this.ogt.ase(fxb2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleRemoveRuneBookEntry() runebook could not be found.");
            return;
        }
        fxb2.aal(this.GUID);
        fxb2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fxb2);
    }

    private void aad(fxb fxb2) {
        if (fxb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleAddChargesToRuneBookRequest() ItemGUID is null.");
            return;
        }
        if (fxb2.aiky <= 0) {
            nhv.aav(5, "SFInventoryManagerClient", "handleAddChargesToRuneBookRequest() No charges being added.");
            return;
        }
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        cdi cdi2 = this.ogt.ase(fxb2.ili);
        if (cdi2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleAddChargesToRuneBookRequest() Could not find item " + String.valueOf(fxb2.ili));
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
        }
        if (bl) {
            afx afx2 = cdi2.adi(1248);
            if (afx2 == null) {
                return;
            }
            int n = afx2.aop();
            int n2 = SFResourceConstants.ubv;
            afx afx3 = cdi2.adi(1266);
            if (afx3 != null) {
                n2 = afx3.aop();
            }
            if (n + fxb2.aiky > n2) {
                nhv.aav(5, "SFInventoryManagerClient", "handleAddChargesToRuneBookRequest() Will exceed max charges for book " + cdi2.getDisplayName());
                return;
            }
            fxb2.aal(this.GUID);
            fxb2.bfa(((cdt)this.oid).fpd());
            this.MessageDelegator.abd(fxb2);
        }
    }

    private void aaa(fux fux2) {
        Object object;
        if (fux2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ItemGUID is null.");
            return;
        }
        if (fux2.onu == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ContainerLabelName is null.");
            return;
        }
        if (fux2.onu.length() > 100) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() ContainerLabelName is too long.");
            return;
        }
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh || !this.ooi) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.ogt.ase(fux2.ili);
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameRequest() Could not find item " + String.valueOf(fux2.ili));
                bl = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CONTAINER_ITEM_NOT_FOUND;
            }
        }
        if (bl) {
            fux2.aal(this.GUID);
            fux2.bfa(((cdt)this.oid).fpd());
            this.MessageDelegator.abd(fux2);
        } else {
            object = (fuy)this.MessageDelegator.aap(8000, this.GUID, fux2.aej());
            ((fuy)object).aigw = false;
            ((fuy)object).ili = fux2.ili;
            ((fuy)object).onu = fux2.onu;
            this.MessageDelegator.abd((SFMessageBase)object);
            if (this.ooq && sFChatConstants$ChatNotificationType != null) {
                this.aaa(sFChatConstants$ChatNotificationType, new nlg[0]);
            }
        }
    }

    private void aaa(fuy fuy2) {
        if (fuy2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameResponse() ItemGUID is null.");
            return;
        }
        if (fuy2.onu == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeContainerLabelNameResponse() ContainerLabelName is null.");
            return;
        }
        fuy2.ili = this.asb(fuy2.ili);
        if (this.ooq) {
            fuy2.aal(this.GUID);
            fuy2.bfa(net.bpct);
            this.MessageDelegator.abd(fuy2);
            if (!fuy2.aigw && fuy2.cen() != null) {
                this.aaa(fuy2.cen(), new nlg[0]);
            }
        }
    }

    private void aaa(fvb fvb2) {
        Object object;
        if (fvb2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() ItemGUID is null.");
            return;
        }
        if (fvb2.ork < 0) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() SlotNumber is invalid.");
            return;
        }
        boolean bl = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() CanPerformInventoryOperations is false.");
            bl = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else {
            object = this.ogt.ase(fvb2.ili);
            if (object == null) {
                nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Could not find item " + String.valueOf(fvb2.ili));
                bl = false;
            } else if (((cdi)object).dpb()) {
                if (((cdi)object).cbj() == fvb2.ork) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Item " + String.valueOf(fvb2.ili) + " is already attached to slot " + fvb2.ork);
                    bl = false;
                } else if (this.foy()) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Paperdoll inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                } else {
                    this.ool = this.MessageDelegator.fcs().TotalTime;
                    this.adw(this.ool);
                }
            } else if (((cdi)object).fny()) {
                if (((cdi)object).cbk() == fvb2.ork) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() Item " + String.valueOf(fvb2.ili) + " is already deposited to slot " + fvb2.ork);
                    bl = false;
                } else if (this.fox()) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotRequest() General inventory operation is blocked.");
                    bl = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.ook = this.MessageDelegator.fcs().TotalTime;
                }
            }
        }
        if (bl) {
            fvb2.aal(this.GUID);
            fvb2.bfa(((cdt)this.oid).fpd());
            this.MessageDelegator.abd(fvb2);
        } else {
            object = (fvc)this.MessageDelegator.aap(7986, this.GUID, fvb2.aej());
            ((fvc)object).aigw = false;
            ((fvc)object).ili = fvb2.ili;
            this.MessageDelegator.abd((SFMessageBase)object);
            if (this.ooq && sFChatConstants$ChatNotificationType != null) {
                this.aaa(sFChatConstants$ChatNotificationType, new nlg[0]);
            }
        }
    }

    private void aaa(fvc fvc2) {
        if (fvc2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleChangeSlotResponse() ItemGUID is null.");
            return;
        }
        fvc2.ili = this.asb(fvc2.ili);
        if (this.ooq) {
            cdi cdi2 = this.ogt.ase(fvc2.ili);
            fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, net.bpct);
            fvx2.aigw = fvc2.aigw;
            fvx2.zbe = cdi2.cbp();
            fvx2.ahxo = fvc2.ili;
            fvx2.zbf = fvx2.zbe;
            this.MessageDelegator.abd(fvx2);
            if (!fvc2.aigw && fvc2.cen() != null) {
                this.aaa(fvc2.cen(), new nlg[0]);
            }
        }
    }

    private void aaa(fvo fvo2) {
        if (fvo2.ili == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() ItemGUID is null.");
            return;
        }
        if (fvo2.ili.equals(this.ogt.getGUID())) {
            this.ogt.ash(fvo2.ili);
            return;
        }
        ceh ceh2 = this.fgb().ary(fvo2.ili);
        if (ceh2 == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleInventoryItemActivateMessage() Item " + String.valueOf(fvo2.ili) + " was not found.");
            return;
        }
        if (ceh2 instanceof cdi) {
            if (fvo2.xoi) {
                this.aau((cdi)ceh2);
            } else {
                this.aav((cdi)ceh2);
            }
        } else if (ceh2 instanceof cct) {
            this.ogt.asi(ceh2.getGUID());
        } else {
            this.ogt.ash(ceh2.getGUID());
        }
    }

    private void aaa(fut fut2) {
        if (fut2.agf && this.oos != null) {
            this.oof.aaa(this.oos);
        }
        this.oos = null;
    }

    private void aab(fus fus2) {
        this.oos = fus2;
        fus2.aal(this.GUID);
        fus2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fus2);
    }

    private void aaa(fvl fvl2) {
        if (fvl2.aigv == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleGlobalCurrencyMoveRequest() target inventory guid is null");
            return;
        }
        if (fvl2.aihk == null || fvl2.aihk.equals("")) {
            nhv.aav(5, "SFInventoryManagerClient", "handleGlobalCurrencyMoveRequest() Invalid amount");
            return;
        }
        this.aar(fvl2);
        fvl2.aal(this.GUID);
        fvl2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fvl2);
    }

    private boolean aaa(fuv fuv2) {
        if (fuv2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerClient", "failBatchVerification() SourceContainerItemGUID is null.");
            return true;
        }
        if (fuv2.aigu == null) {
            nhv.aav(5, "SFInventoryManagerClient", "failBatchVerification() SourceItemGUID is null.");
            return true;
        }
        if (fuv2.aigu.length == 0) {
            nhv.aav(5, "SFInventoryManagerClient", "failBatchVerification() SourceItemGUID is empty.");
            return true;
        }
        for (int i = 0; i < fuv2.aigu.length; ++i) {
            if (fuv2.aigu[i] != null) continue;
            nhv.aav(5, "SFInventoryManagerClient", "failBatchVerification() SourceItemGUIDs[index: " + i + "] is null.");
            return true;
        }
        if (fuv2.aigv != null && fuv2.zbf == null) {
            nhv.aav(5, "SFInventoryManagerClient", "failBatchVerification() TargetContainerItemGUID is null.");
            return true;
        }
        return false;
    }

    private void aab(fuv fuv2) {
        if (this.aaa(fuv2)) {
            return;
        }
        this.aar(fuv2);
        fuv2.aal(this.GUID);
        fuv2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fuv2);
    }

    private void aaf(fvw fvw2) {
        Object object;
        ceh ceh2;
        if (this.oof != null && this.oof.aad(fvw2)) {
            return;
        }
        if (fvw2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceContainerItemGUID is null.");
            return;
        }
        if (fvw2.ahxo == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItemGUID is null.");
            return;
        }
        if (fvw2.aigv != null && fvw2.zbf == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerItemGUID is null.");
            return;
        }
        boolean bl = false;
        boolean bl2 = false;
        cdi cdi2 = null;
        ceh ceh3 = null;
        boolean bl3 = true;
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = null;
        if (!this.ooh) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() CanPerformInventoryOperations is false.");
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        } else if (fvw2.aiib) {
            cdi2 = this.ogt.ase(fvw2.ahxo);
            bl3 = cdi2 == null ? false : (this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK) || this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) && cdi2.getResourceType() == SFResourceConstants.ukv;
        } else if (fvw2.aiia) {
            bl3 = this.asv(fvw2.ahxo);
            if (bl3) {
                ceh2 = this.ase(fvw2.ahxo);
                SFAttributeTypes$DropTypes sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.FULL_DROP;
                object = ((cdi)ceh2).adm(4100);
                if (object != null) {
                    sFAttributeTypes$DropTypes = SFAttributeTypes$DropTypes.valueOf(((String)object).toUpperCase());
                }
                if (sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_NO_TRADE) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_DEATH) || sFAttributeTypes$DropTypes.equals((Object)SFAttributeTypes$DropTypes.NO_DROP_ON_EQUIP)) {
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_NOT_ALLOWED;
                }
            }
            if (fvw2.aihz && this.fou()) {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Drop item operation is blocked");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_BLOCKED;
            } else if (fvw2.aihz && this.fov()) {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Drop item limit reached.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_LIMIT_EXCEDED;
            } else {
                this.oon = this.MessageDelegator.fcs().TotalTime;
                boolean bl4 = this.abr(fvw2.zbe, fvw2.zbf);
                if (bl4) {
                    cdi2 = this.ogt.ase(fvw2.ahxo);
                    if (cdi2 == null) {
                        bl3 = false;
                    } else if (SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.ujb)) {
                        bl3 = false;
                    }
                }
            }
        } else if (fvw2.aigv == null) {
            bl3 = this.asv(fvw2.ahxo);
            if (!bl3) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (fvw2.aihz && this.fot()) {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Delete inventory operation is blocked.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
            } else {
                this.ooj = this.MessageDelegator.fcs().TotalTime;
            }
        } else if (fvw2.aigv.equals(this.ogt.getGUID())) {
            int n;
            if (fvw2.zbe.equals(fvw2.zbf)) {
                if (this.ogt.fmi().abt(fvw2.zbe, fvw2.ahxo)) {
                    fvb fvb2 = (fvb)this.MessageDelegator.aap(7985, this.GUID, this.GUID);
                    fvb2.ili = fvw2.ahxo;
                    fvb2.ork = fvw2.ork;
                    this.aaa(fvb2);
                    return;
                }
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceContainerItemGUID == TargetContainerItemGUID.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NEVER_MOVED;
            } else if (this.ogt.abp(fvw2.zbf, fvw2.ahxo)) {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItem is child of TargetContainerItem.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CYCLIC_TREE_NOT_ALLOWED;
            } else {
                int n2;
                cdi2 = this.ogt.ase(fvw2.ahxo);
                ceh3 = this.ogt.ary(fvw2.zbf);
                if (cdi2 == null) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() SourceItem " + String.valueOf(fvw2.ahxo) + " was not found.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else if (ceh3 == null) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerItem " + String.valueOf(fvw2.zbf) + " was not found.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else if (cdi2.fnx() && (n = ceh3.fqo().fsb()) + (n2 = cdi2.fqo().fsc()) > 5) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Max depth of subtree is exceeded.");
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() TargetContainerDepth=" + n + " DepthOfSubTree=" + n2);
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_DEPTH_EXCEEDED;
                }
            }
            if (bl3) {
                n = this.abr(fvw2.zbe, fvw2.zbf);
                if (n != 0) {
                    if (this.aas(cdi2)) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Paperdoll inventory operation is blocked.");
                        bl3 = false;
                        sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_PAPERDOLL_BLOCKED;
                    } else {
                        this.ool = this.MessageDelegator.fcs().TotalTime;
                        this.adw(this.ool);
                        if (this.aaa(cdi2, ceh3)) {
                            this.oom = this.ool;
                            this.adx(this.oom);
                        }
                        if (this.oof != null && cdi2 != null && SFResourceConstants.bvd(cdi2.getResourceType())) {
                            if (cdi2.dpb()) {
                                if (this.oof.aan(cdi2)) {
                                    bl2 = true;
                                } else {
                                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Item can't be detached.");
                                    bl3 = false;
                                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DETACH_ARMOR_BLOCKED;
                                }
                            } else if (ceh3 instanceof cew) {
                                if (this.oof.aam(cdi2)) {
                                    this.oof.aab(fvw2);
                                    bl = true;
                                } else if (this.oof.fnf() && !this.oof.aam(cdi2)) {
                                    this.oof.aab(fvw2);
                                    bl3 = false;
                                } else {
                                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Item can't be attached.");
                                    bl3 = false;
                                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_ATTACH_ARMOR_BLOCKED;
                                }
                            }
                        }
                    }
                } else if (fvw2.aihz && this.fox()) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() General inventory operation is blocked.");
                    bl3 = false;
                    sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                } else {
                    this.ook = this.MessageDelegator.fcs().TotalTime;
                }
            }
        } else {
            boolean bl5 = bl3 = this.asv(fvw2.ahxo) || this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK) || this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION);
            if (!bl3) {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NON_LOOTABLE;
            } else if (fvw2.aihz && this.fox()) {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() General inventory operation is blocked.");
                bl3 = false;
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
            } else {
                this.ook = this.MessageDelegator.fcs().TotalTime;
            }
        }
        cdi2 = this.ogt.ase(fvw2.ahxo);
        ceh2 = this.ogt.ary(fvw2.zbe);
        if (cdi2 == null) {
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
        } else if ((ceh2 instanceof cdi || cdi2.fnx()) && !this.ooi) {
            bl3 = false;
            sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
        }
        ceh3 = this.ogt.ary(fvw2.zbf);
        if (ceh3 instanceof cdi) {
            int n = ((cdi)ceh3).getResourceType();
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.urt) && cdi2 != null) {
                bl3 = SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.vaj);
            }
        }
        if (bl || bl2) {
            boolean bl6 = ((cuu)this.oid).hfl().ijq();
            object = ((cuu)this.oid).gvx().acz(4102);
            boolean bl7 = false;
            if (object != null) {
                bl7 = ((afs)object).aoa();
            }
            if (!bl7 && bl6) {
                bl = false;
                bl2 = false;
                this.oof.aac(fvw2);
            }
        }
        if (bl) {
            this.oof.aaa(fvw2, cdi2);
        } else if (bl2) {
            this.oof.aab(fvw2, cdi2);
        }
        if (!bl3) {
            fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, fvw2.aej());
            fvx2.aigw = false;
            fvx2.zbe = fvw2.zbe;
            fvx2.ahxo = fvw2.ahxo;
            fvx2.zbf = fvw2.zbf;
            fvx2.nhn = fvw2.nhn;
            this.MessageDelegator.abd(fvx2);
            if (this.ooq && sFChatConstants$ChatNotificationType != null) {
                if (sFChatConstants$ChatNotificationType == SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_LIMIT_EXCEDED) {
                    object = SFGameTime.getFormattedDateStringFromSeconds(this.fow());
                    this.aaa(sFChatConstants$ChatNotificationType, new nly((String)object + " remaining"));
                    return;
                }
                this.aaa(sFChatConstants$ChatNotificationType, new nlg[0]);
            }
            return;
        }
        this.aar(fvw2);
        fvw2.aal(this.GUID);
        fvw2.bfa(((cdt)this.oid).fpd());
        this.MessageDelegator.abd(fvw2);
    }

    private void aaa(fuw fuw2) {
        if (fuw2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleBatchMoveResponse() SourceContainerItemGUID is null.");
            return;
        }
        if (fuw2.aigu == null || fuw2.aigu.length == 0) {
            nhv.aav(5, "SFInventoryManagerClient", "handleBatchMoveResponse() SourceItems Array is null or empty.");
            return;
        }
        fuw2.zbe = this.asb(fuw2.zbe);
        for (int i = 0; i < fuw2.aigu.length; ++i) {
            fuw2.aigu[i] = this.asb(fuw2.aigu[i]);
        }
        if (fuw2.zbf != null) {
            fuw2.zbf = this.asb(fuw2.zbf);
        }
        if (this.aas(fuw2)) {
            fuw2.aal(this.GUID);
            this.MessageDelegator.abd(fuw2);
        }
        if (this.ooq && !fuw2.aigw && fuw2.cen() != null) {
            this.aaa(fuw2.cen(), new nlg[0]);
        }
    }

    private void aaa(fvx fvx2) {
        if (fvx2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveResponse() SourceContainerItemGUID is null.");
            return;
        }
        if (fvx2.ahxo == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveResponse() SourceItemGUID is null.");
            return;
        }
        fvx2.zbe = this.asb(fvx2.zbe);
        fvx2.ahxo = this.asb(fvx2.ahxo);
        if (fvx2.zbf != null) {
            fvx2.zbf = this.asb(fvx2.zbf);
        }
        if (this.aas(fvx2)) {
            fvx2.aal(this.GUID);
            this.MessageDelegator.abd(fvx2);
        }
        if (this.ooq && !fvx2.aigw && fvx2.cen() != null) {
            this.aaa(fvx2.cen(), new nlg[0]);
        }
        if (fvx2.aigw && this.oof != null && !this.oof.oni.isEmpty()) {
            Iterator iterator = this.oof.oni.iterator();
            while (iterator.hasNext()) {
                fvw fvw2 = (fvw)iterator.next();
                if (!fvx2.ahxo.equals(fvw2.ahxo)) continue;
                iterator.remove();
            }
            if (!this.oof.oni.isEmpty()) {
                this.aaf((fvw)this.oof.oni.remove(0));
            }
        }
        this.ogt.fmi().frn();
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private void aaa(fwb var1_1) {
        block68: {
            block66: {
                block64: {
                    block67: {
                        block65: {
                            if (var1_1.zbe == null) {
                                nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceContainerItemGUID is null.");
                                return;
                            }
                            if (var1_1.ahxo == null && var1_1.aiin == null) {
                                nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceItemGUID is null.");
                                return;
                            }
                            var2_2 = null;
                            var3_3 = true;
                            var4_4 = null;
                            if (var1_1.rjq == 32) break block64;
                            var2_2 = (cdi)this.ogt.ary(var1_1.ahxo);
                            if (this.ooh) break block65;
                            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
                            var3_3 = false;
                            var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                            break block66;
                        }
                        if (var2_2 != null) break block67;
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() SourceItem " + String.valueOf(var1_1.ahxo) + " was not found.");
                        var3_3 = false;
                        break block66;
                    }
                    if (var2_2.fnz()) break block66;
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Item " + String.valueOf(var1_1.ahxo) + " is not stackable.");
                    var3_3 = false;
                    break block66;
                }
                if (!this.ooh) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() CanPerformInventoryOperations is false.");
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                } else if (var1_1.aiin == null) {
                    var3_3 = false;
                } else {
                    for (var5_5 = 0; var5_5 < var1_1.aiin.length; ++var5_5) {
                        var6_8 = var1_1.aiin[var5_5];
                        var2_2 = (cdi)this.ogt.ary(var6_8);
                        if (var2_2 == null) {
                            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) SourceItem " + String.valueOf(var1_1.ahxo) + " was not found.");
                            var3_3 = false;
                            continue;
                        }
                        if (var2_2.fnz()) continue;
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) Item " + String.valueOf(var1_1.ahxo) + " is not stackable.");
                        var3_3 = false;
                    }
                }
            }
            if (!var3_3) break block68;
            switch (var1_1.rjq) {
                case 1: {
                    if (var1_1.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetInventoryGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetContainerItemGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) TargetItemGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (!var1_1.aiip.equals(var1_1.ahxo)) break;
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE) SourceItem and TargetItem are the same.");
                    var3_3 = false;
                    break;
                }
                case 32: {
                    if (var1_1.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetInventoryGUID is null.");
                        var3_3 = false;
                    } else if (var1_1.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetContainerItemGUID is null.");
                        var3_3 = false;
                    } else if (var1_1.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) TargetItemGUID is null.");
                        var3_3 = false;
                    }
                    if (!var3_3) break;
                    var5_6 = var1_1.aiin;
                    var6_9 = var5_6.length;
                    for (var7_11 = 0; var7_11 < var6_9; ++var7_11) {
                        var8_12 = var5_6[var7_11];
                        if (!var1_1.aiip.equals(var8_12)) continue;
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(MERGE_ALL) sourceItemGUIDs contains TargetItemGUID.");
                        var3_3 = false;
                    }
                    break;
                }
                case 16: {
                    var3_3 = this.asv(var1_1.ahxo);
                    if (var1_1.aiio > 0) ** GOTO lbl95
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity is invalid.");
                    var3_3 = false;
                    ** GOTO lbl110
lbl95:
                    // 1 sources

                    if (var1_1.aiio < var2_2.byd()) ** GOTO lbl99
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity >= SourceItem.Quantity.");
                    var3_3 = false;
                    ** GOTO lbl110
lbl99:
                    // 1 sources

                    if (!this.fou()) ** GOTO lbl104
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Drop item operation is blocked");
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_BLOCKED;
                    ** GOTO lbl110
lbl104:
                    // 1 sources

                    if (this.fov()) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemMoveRequest() Drop item limit reached.");
                        var3_3 = false;
                        var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_LIMIT_EXCEDED;
                    } else {
                        this.oon = this.MessageDelegator.fcs().TotalTime;
                    }
                }
lbl110:
                // 6 sources

                case 2: 
                case 64: {
                    if (var1_1.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aiio >= var2_2.byd()) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SourceItemNewQuantity >= SourceItem.Quantity.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbi <= 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbi >= var2_2.byd()) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SplitQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) TargetInventoryGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) TargetContainerItemGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (!this.ogt.getGUID().equals(var1_1.aigv)) break;
                    if (this.ogt.fmi().atp(var1_1.zbf) && var1_1.ork < 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) SlotNumber is not specified.");
                        var3_3 = false;
                        break;
                    }
                    if (this.bcb(this.ogt.fmi().fqr().size())) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) Max number of items in inventory is reached.");
                        var3_3 = false;
                        var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_ITEMS_EXCEEDED;
                        break;
                    }
                    if (this.ogt.fmk().atb(var1_1.ahxo) < 999) break;
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT) Max number of equal items in inventory is reached.");
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_MAX_NUMBER_OF_EQUAL_ITEMS_EXCEEDED;
                    break;
                }
                case 4: {
                    if (var1_1.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aiio < var2_2.byd()) break;
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_DROP) SourceItemNewQuantity >= SourceItem.Quantity.");
                    var3_3 = false;
                    break;
                }
                case 8: {
                    if (var1_1.aiio <= 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aiio >= var2_2.byd()) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItemNewQuantity >= SourceItem.Quantity.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbi <= 0) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbi >= var2_2.byd()) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SplitQuantity is invalid.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aigv == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetInventoryGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetContainerItemGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (var1_1.aiip == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) TargetItemGUID is null.");
                        var3_3 = false;
                        break;
                    }
                    if (!var1_1.aiip.equals(var1_1.ahxo)) break;
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest(SPLIT_AND_MERGE) SourceItem and TargetItem are the same.");
                    var3_3 = false;
                    break;
                }
                default: {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + var1_1.rjq);
                    var3_3 = false;
                }
            }
        }
        switch (var1_1.rjq) {
            case 1: 
            case 2: 
            case 8: 
            case 32: 
            case 64: {
                if (this.fox()) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() General inventory operation is blocked.");
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_GENERAL_BLOCKED;
                    break;
                }
                this.ook = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            case 4: {
                if (this.fot()) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Delete inventory operation is blocked.");
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DELETE_BLOCKED;
                    break;
                }
                this.ooj = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            case 16: {
                this.oon = this.MessageDelegator.fcs().TotalTime;
                break;
            }
            default: {
                nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeRequest() Invalid operationtype provided: " + var1_1.rjq);
                var3_3 = false;
            }
        }
        if (var1_1.rjq == 32) {
            for (SFGUID var8_12 : var1_1.aiin) {
                var2_2 = this.ogt.ase(var8_12);
                var9_13 = this.ogt.ary(var1_1.zbe);
                if (var2_2 == null) {
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
                } else {
                    if (!(var9_13 instanceof cdi) && !var2_2.fnx() || this.ooi) continue;
                    var3_3 = false;
                    var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
                }
                break;
            }
        } else {
            var2_2 = this.ogt.ase(var1_1.ahxo);
            var5_7 /* !! */  = this.ogt.ary(var1_1.zbe);
            if (var2_2 == null) {
                var3_3 = false;
                var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_NOT_FOUND;
            } else if ((var5_7 /* !! */  instanceof cdi || var2_2.fnx()) && !this.ooi) {
                var3_3 = false;
                var4_4 = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NO_OPERATION_ALLOWED;
            }
        }
        if (var3_3) {
            var1_1.aal(this.GUID);
            var1_1.bfa(((cdt)this.oid).fpd());
            this.MessageDelegator.abd(var1_1);
        } else {
            if (var1_1.rjq != 32) {
                var5_7 /* !! */  = (fwc)this.MessageDelegator.aap(7970, this.GUID, var1_1.aej());
                this.MessageDelegator.aab(var1_1, (SFMessageBase)var5_7 /* !! */ );
                var5_7 /* !! */ .rjq = var1_1.rjq;
                var5_7 /* !! */ .aigw = false;
                var5_7 /* !! */ .zbe = var1_1.zbe;
                var5_7 /* !! */ .ahxo = var1_1.ahxo;
                var5_7 /* !! */ .zbf = var1_1.zbf;
                var5_7 /* !! */ .aiip = var1_1.aiip;
                this.MessageDelegator.abd((SFMessageBase)var5_7 /* !! */ );
            }
            if (this.ooq && var4_4 != null) {
                if (var4_4 == SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_DROP_LIMIT_EXCEDED) {
                    var5_7 /* !! */  = SFGameTime.getFormattedDateStringFromSeconds(this.fow());
                    this.aaa(var4_4, new nlg[]{new nly((String)var5_7 /* !! */  + " remaining")});
                    return;
                }
                this.aaa(var4_4, new nlg[0]);
            }
        }
    }

    private boolean bcb(int n) {
        int n2 = SFInventoryConstants.omm;
        if (this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK_EXTENSION)) {
            nhv.aav(5, "SFInventoryManagerClient", "exceedsQuantity() Need to identify the InventoryOwner");
            return true;
        }
        if (this.ogt.fmg().equals(SFInventoryConstants$InventoryType.INVENTORY_BANK)) {
            n2 = SFInventoryConstants.omn;
        }
        return n > n2;
    }

    private void aaa(fwc fwc2) {
        if (fwc2.rjq <= 0) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() OperationType is invalid.");
            return;
        }
        if (fwc2.zbe == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() SourceContainerItemGUID is null.");
            return;
        }
        if (fwc2.rjq != 32 && fwc2.ahxo == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() SourceItemGUID is null.");
            return;
        }
        if (fwc2.aigu == null) {
            nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() SourceItemGUIDs is null.");
            return;
        }
        fwc2.zbe = this.asb(fwc2.zbe);
        if (fwc2.rjq == 32) {
            fwc fwc3 = fwc2.lek();
            for (int i = 0; i < fwc2.aigu.length; ++i) {
                fwc3.ahxo = this.asb(fwc3.aigu[i]);
                if (fwc2.aiip != null) {
                    if (fwc2.zbf == null) {
                        nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() TargetContainerItemGUID is null.");
                        return;
                    }
                    fwc2.zbf = this.asb(fwc2.zbf);
                    fwc2.aiip = this.asb(fwc2.aiip);
                }
                if (!this.ooq) continue;
                fwc2.aal(this.GUID);
                fwc2.bfa(net.bpct);
                this.MessageDelegator.abd(fwc2);
                if (fwc2.aigw || fwc2.cen() == null) continue;
                this.aaa(fwc2.cen(), new nlg[0]);
            }
        } else {
            fwc2.ahxo = this.asb(fwc2.ahxo);
            if (fwc2.aiip != null) {
                if (fwc2.zbf == null) {
                    nhv.aav(5, "SFInventoryManagerClient", "handleItemSplitAndMergeResponse() TargetContainerItemGUID is null.");
                    return;
                }
                fwc2.zbf = this.asb(fwc2.zbf);
                fwc2.aiip = this.asb(fwc2.aiip);
            }
            if (fwc2.rjq == 64) {
                ceh ceh2 = this.fgb().ary(fwc2.aiip);
                if (ceh2 == null) {
                    return;
                }
                this.aav((cdi)ceh2);
                return;
            }
            if (this.ooq) {
                fwc2.aal(this.GUID);
                fwc2.bfa(net.bpct);
                this.MessageDelegator.abd(fwc2);
                if (!fwc2.aigw && fwc2.cen() != null) {
                    this.aaa(fwc2.cen(), new nlg[0]);
                }
            }
        }
    }

    private boolean aaa(njb njb2) {
        if (this.oog) {
            return false;
        }
        switch (njb2.sje()) {
            case ACTIVATABLE_ACTION_NONE: 
            case ACTIVATABLE_ACTION_OPEN: {
                return false;
            }
            case ACTIVATABLE_ACTION_BIND: 
            case ACTIVATABLE_ACTION_TELEPORT: 
            case ACTIVATABLE_ACTION_MOUNT_CONSUME: 
            case ACTIVATABLE_ACTION_ATTACH: 
            case ACTIVATABLE_ACTION_CONSUME: 
            case ACTIVATABLE_ACTION_READ: 
            case ACTIVATABLE_ACTION_START_CONQUEST: 
            case ACTIVATABLE_ACTION_START_CRAFTING: 
            case ACTIVATABLE_ACTION_USE: 
            case ACTIVATABLE_ACTION_INTERACT: {
                return true;
            }
        }
        nhv.aav(5, "SFInventoryManagerClient", "isAlternateActionBlocked() Resource '" + njb2.getName() + "' has invalid AlternateAction.");
        nhv.aav(5, "SFInventoryManagerClient", "isAlternateActionBlocked() " + String.valueOf((Object)njb2.sjd()));
        return true;
    }

    private boolean aab(njb njb2) {
        if (this.oog) {
            return false;
        }
        switch (njb2.sjd()) {
            case ACTIVATABLE_ACTION_NONE: 
            case ACTIVATABLE_ACTION_OPEN: {
                return false;
            }
            case ACTIVATABLE_ACTION_BIND: 
            case ACTIVATABLE_ACTION_TELEPORT: 
            case ACTIVATABLE_ACTION_MOUNT_CONSUME: 
            case ACTIVATABLE_ACTION_ATTACH: 
            case ACTIVATABLE_ACTION_CONSUME: 
            case ACTIVATABLE_ACTION_READ: 
            case ACTIVATABLE_ACTION_START_CONQUEST: 
            case ACTIVATABLE_ACTION_START_CRAFTING: 
            case ACTIVATABLE_ACTION_USE: 
            case ACTIVATABLE_ACTION_INTERACT: {
                return true;
            }
        }
        nhv.aav(5, "SFInventoryManagerClient", "isActivatableActionBlocked() Resource '" + njb2.getName() + "' has invalid ActivatableAction.");
        nhv.aav(5, "SFInventoryManagerClient", "isActivatableActionBlocked() " + String.valueOf((Object)njb2.sjd()));
        return true;
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        assert (sFChatConstants$ChatNotificationType != null);
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aar(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof ekp) {
            ++this.def;
            this.oor.put(this.def, new cdo(sFMessageBase.aej(), ((ekp)((Object)sFMessageBase)).hqo()));
            ((ekp)((Object)sFMessageBase)).blt(this.def);
        }
    }

    private cdo bcc(int n) {
        return (cdo)this.oor.remove(n);
    }

    private boolean aas(SFMessageBase sFMessageBase) {
        cdo cdo2;
        int n;
        if (sFMessageBase instanceof ekp && (n = ((ekp)((Object)sFMessageBase)).hqo()) != -1 && (cdo2 = (cdo)this.oor.remove(n)) != null) {
            sFMessageBase.bfa(cdo2.oov);
            ((ekp)((Object)sFMessageBase)).blt(cdo2.oow);
            return true;
        }
        return false;
    }

    private void adw(double d) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        SFGuiManagerDarkfall.aoff.mkz().mgw().aaj(d, 0.5);
    }

    private void adx(double d) {
        if (SFGuiManagerDarkfall.aoff == null || SFGuiManagerDarkfall.aoff.mkz() == null) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = SFGuiManagerDarkfall.aoff.mkz();
        sFGuiDarkfall.mgw().aaa(d, 0.75, sFGuiDarkfall.annr.amsi);
    }
}

