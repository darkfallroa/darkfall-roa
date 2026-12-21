// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForInventory$CommandTypes;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class SFChatProxyForInventory
extends bkm {
    private boolean Initialized = false;
    private SFGUID jva = null;

    public SFChatProxyForInventory() {
        super(new bbf(SFChatProxyForInventory.class, bja.jtu, "ChatProxyForInventory", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.jva == null) {
            return;
        }
        SFChatProxyForInventory$CommandTypes[] sFChatProxyForInventory$CommandTypesArray = (SFChatProxyForInventory$CommandTypes[])SFChatProxyForInventory$CommandTypes.class.getEnumConstants();
        SFChatProxyForInventory$CommandTypes sFChatProxyForInventory$CommandTypes = sFChatProxyForInventory$CommandTypesArray[n];
        switch (sFChatProxyForInventory$CommandTypes.ordinal()) {
            case 0: {
                this.afm(objectArray);
                break;
            }
            case 1: {
                this.afn(objectArray);
                break;
            }
            case 2: {
                this.afo(objectArray);
                break;
            }
            case 3: {
                this.afp(objectArray);
                break;
            }
            case 4: {
                this.afq(objectArray);
                break;
            }
            case 5: {
                this.aaa(1, false, objectArray);
                break;
            }
            case 6: {
                this.aaa(2, false, objectArray);
                break;
            }
            case 7: {
                this.aaa(2, true, objectArray);
                break;
            }
            case 8: {
                this.aaa(3, false, objectArray);
                break;
            }
            case 9: {
                this.aaa(3, true, objectArray);
                break;
            }
            case 10: {
                this.aaa(1, true, objectArray);
                break;
            }
            case 11: {
                this.aab(1, false, objectArray);
                break;
            }
            case 12: {
                this.aab(1, true, objectArray);
                break;
            }
            case 13: {
                this.afl(objectArray);
                break;
            }
            case 14: {
                this.afr(objectArray);
                break;
            }
            case 15: {
                this.afs(objectArray);
                break;
            }
            case 16: {
                this.afv(objectArray);
                break;
            }
            case 17: {
                this.dul();
                break;
            }
            case 18: {
                this.dum();
                break;
            }
            case 19: {
                this.duo();
                break;
            }
            case 20: {
                this.dup();
                break;
            }
            case 21: {
                this.duq();
                break;
            }
            case 22: {
                this.afu(objectArray);
                break;
            }
            case 23: {
                this.aft(objectArray);
                break;
            }
            case 24: {
                this.dur();
                break;
            }
            case 25: {
                this.dun();
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_ENCHANTING_INGREDIENTS, new nmc("creates the crafting ingredients for a specified resource using a specified craftingenchanting skill"), new SFChatCommandParameter[]{new SFChatCommandParameter("skill_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the craftingenchanting skill to use")), new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource specifying the crafting recipe to use"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_CRAFTING_INGREDIENTS, new nmc("creates the crafting ingredients for a specified resource"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource specifying the crafting recipe to use"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_AT_POSITION, new nmc("creates a teleport rune with a specified position"), new SFChatCommandParameter[]{new SFChatCommandParameter("position", SFChatCommandParameter$TYPE.STRING, false, new nmc("the position to set in the teleport rune"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_TELEPORT_RUNE_FOR_TILE, new nmc("creates a teleport rune with the predefined position for a specified tile"), new SFChatCommandParameter[]{new SFChatCommandParameter("tile_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("name of the tile to use to get the position to set in the teleport rune"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.CREATE_THAUMATURGY_INGREDIENTS, new nmc("creates the ingredients needed to test a specified thaumaturgy recipe"), new SFChatCommandParameter[]{new SFChatCommandParameter("recipe_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the recipe to test"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForInventory$CommandTypes.EQUIP, new nmc("creates a specified set of equipment for a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_BANK, new nmc("creates a specified set of equipment for a bank"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_BANK_CONTAINER, new nmc("creates a specified set of equipment put in a container for a bank"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT, new nmc("creates a specified set of equipment for a clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_CLANVAULT_CONTAINER, new nmc("creates a specified set of equipment put in a container for a clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForInventory$CommandTypes.EQUIP_CONTAINER, new nmc("creates a specified set of equipment put in a container for a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE, new nmc("creates a specified set of equipment for a player where the equipment exists in a remote objectspace"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.EQUIP_REMOTE_CONTAINER, new nmc("creates a specified set of equipment put in a container for a player where the equipment exists in a remote objectspace"), new SFChatCommandParameter[]{new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, false, new nmc("the set of equipment to create"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_ADD, new nmc("adds a specified feature to your player"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resourcename of the feature to add"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_REMOVE, new nmc("removes a specified feature from your player"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resourcename of the feature to remove"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_SET_HAIRCOLOR, new nmc("sets the haircolor of your player"), new SFChatCommandParameter[]{new SFChatCommandParameter("hair_color", SFChatCommandParameter$TYPE.STRING, false, new nmc("the haircolor"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.FEATURE_SET_SKINCOLOR, new nmc("sets the skincolor of your player"), new SFChatCommandParameter[]{new SFChatCommandParameter("skin_color", SFChatCommandParameter$TYPE.STRING, false, new nmc("the skincolor"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForInventory$CommandTypes.INVENTORY_BACKPACK_CLEAR, new nmc("removes all the items from the backpack"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForInventory$CommandTypes.INVENTORY_CLEAR, new nmc("removes all the items from the inventory"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_CLIENT_CONTENT, new nmc("prints the content of the client inventory"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_DUMP_SERVER_CONTENT, new nmc("prints the content of the server inventory"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_PRINT_MAX_WEIGHT, new nmc("prints the max weight of an inventory"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_SET_ITEM_DURABILITY, new nmc("sets the durability of all items in the backpack that are descendants of the specified resource"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource name that specifies the items to select")), new SFChatCommandParameter("durability", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new durability of the items"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_SET_MAX_WEIGHT, new nmc("set the max weight of an inventory"), new SFChatCommandParameter[]{new SFChatCommandParameter("max_weight", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the max weight of an inventory"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.INVENTORY_VALIDATE_CLIENT_ITEMS, new nmc("validates all the items in a client inventory"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForInventory$CommandTypes.PAPERDOLL_CONTAINER_CLEAR, new nmc("detaches all the items in the paperdoll container"), new SFChatCommandParameter[0]);
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            nhv.aav(5, "SFChatProxyForInventory", "handleChatGUIDInfoMessage() PlayerObjectServerGUID is null.");
            return;
        }
        this.jva = ett2.jva;
    }

    private int aih(String string) {
        try {
            int n = Integer.parseInt(string);
            if (n < 0) {
                nhv.aav(5, "SFChatProxyForInventory", "parseQuantityString() QuantityString '" + string + "' is invalid.");
                return 0;
            }
            return n;
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForInventory", "parseQuantityString() " + String.valueOf(numberFormatException));
            return 0;
        }
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForInventory$CommandTypes sFChatProxyForInventory$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForInventory$CommandTypes.ordinal(), sFChatProxyForInventory$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void afl(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "addFeature() ResourceName '" + string + "' is invalid.");
            return;
        }
        foz foz2 = (foz)this.MessageDelegator.aap(9241, this.GUID, this.jva.getOSGUID());
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.jva;
        foz2.TargetObjectGUID = this.jva;
        foz2.rjq = 1;
        foz2.ResourceType = n;
        this.aad(this.jva, foz2);
    }

    private int atr(int n) {
        ngx ngx2 = this.ResourceTree.dxj(n);
        List list = this.ResourceTree.aaa(ngx2, false, false);
        int n2 = (int)(niu.six().siy() * (float)list.size());
        return ((ngx)list.get(n2)).getType();
    }

    private void dul() {
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, this.jva);
        fwo2.rjq = 1;
        this.aad(this.jva, fwo2);
    }

    private void dum() {
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, this.jva);
        fwo2.rjq = 2;
        this.aad(this.jva, fwo2);
    }

    private void dun() {
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, this.jva);
        fwo2.rjq = 3;
        this.aad(this.jva, fwo2);
    }

    private void afm(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.kps.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() SkillName '" + string + "' is invalid.");
            return;
        }
        if (!this.kps.adz(n, SFSkillConstants.wdc)) {
            nhv.aav(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() Skill '" + string + "' is not a crafting skill.");
            return;
        }
        String string2 = (String)objectArray[1];
        int n2 = this.ResourceTree.arm(string2);
        if (n2 <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "createCraftingEnchantingIngredients() ResourceName '" + string2 + "' is invalid.");
            return;
        }
        fdy fdy2 = (fdy)this.MessageDelegator.aap(16658, this.GUID, this.jva);
        fdy2.agvk = 1;
        fdy2.SkillType = n;
        fdy2.ResourceType = n2;
        this.MessageDelegator.abd(fdy2);
    }

    private void afn(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "createCraftingIngredients() ResourceName '" + string + "' is invalid.");
            return;
        }
        deh deh2 = dhc.aeb(SFSkillConstants.wgv, n);
        if (deh2 == null) {
            nhv.aav(5, "SFChatProxyForInventory", "createCraftingIngredients() Could not find crafting recipe for '" + string + "'");
            return;
        }
        ddz[] ddzArray = deh2.Ingredients;
        ddr[] ddrArray = new ddr[ddzArray.length];
        int n2 = ddzArray.length;
        for (int i = 0; i < n2; ++i) {
            ddrArray[i] = new ddr();
            ddrArray[i].ResourceType = ddzArray[i].ResourceType;
            ddrArray[i].gjm = ddzArray[i].gjm;
        }
        fef fef2 = (fef)this.MessageDelegator.aap(16644, this.GUID, this.jva);
        fef2.ConfigType = 1;
        fef2.nra = ddrArray;
        fef2.agxe = false;
        fef2.agxf = false;
        this.MessageDelegator.abd(fef2);
    }

    private void aaa(int n, boolean bl, Object[] objectArray) {
        List list = this.aiz((String)objectArray[0]);
        if (list.isEmpty()) {
            return;
        }
        ddr[] ddrArray = new ddr[list.size()];
        list.toArray(ddrArray);
        for (ddr ddr2 : ddrArray) {
            int n2 = ddr2.ResourceType;
            if (!SFGamelogicInfo.sby().adz(n2, SFResourceConstants.ueb)) continue;
            return;
        }
        fef fef2 = (fef)this.MessageDelegator.aap(16644, this.GUID, this.jva);
        fef2.ConfigType = n;
        fef2.nra = ddrArray;
        fef2.agxe = bl;
        fef2.agxf = false;
        this.MessageDelegator.abd(fef2);
    }

    private void aab(int n, boolean bl, Object[] objectArray) {
        List list = this.aiz((String)objectArray[0]);
        if (list.isEmpty()) {
            return;
        }
        ddr[] ddrArray = new ddr[list.size()];
        list.toArray(ddrArray);
        fef fef2 = (fef)this.MessageDelegator.aap(16644, this.GUID, this.jva);
        fef2.ConfigType = n;
        fef2.nra = ddrArray;
        fef2.agxe = bl;
        fef2.agxf = true;
        this.MessageDelegator.abd(fef2);
    }

    private void afo(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFVector3.fromString(string);
        if (sFVector3 == null) {
            nhv.aav(5, "SFChatProxyForInventory", "createTeleportRuneAtPosition() Invalid position provided: '" + string + "'");
            return;
        }
        agj agj2 = new agj();
        agj2.setType(9648);
        agj2.aat(sFVector3);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = SFResourceConstants.vaj;
        ddr2.gjm = 1;
        ddr2.caq = new afm[]{agj2};
        fef fef2 = (fef)this.MessageDelegator.aap(16644, this.GUID, this.jva);
        fef2.ConfigType = 1;
        fef2.nra = new ddr[]{ddr2};
        fef2.agxe = false;
        fef2.agxf = false;
        this.MessageDelegator.abd(fef2);
    }

    private void afp(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        if (sFVector3 == null) {
            nhv.aav(5, "SFChatProxyForInventory", "createTeleportRuneForTile() Invalid tilename provided: '" + string + "'");
            return;
        }
        sFVector3.x += 480.0f;
        sFVector3.y += 500.0f;
        sFVector3.z += 480.0f;
        agj agj2 = new agj();
        agj2.setType(9648);
        agj2.aat(sFVector3);
        ddr ddr2 = new ddr();
        ddr2.ResourceType = SFResourceConstants.vaj;
        ddr2.gjm = 1;
        ddr2.caq = new afm[]{agj2};
        fef fef2 = (fef)this.MessageDelegator.aap(16644, this.GUID, this.jva);
        fef2.ConfigType = 1;
        fef2.nra = new ddr[]{ddr2};
        fef2.agxe = false;
        fef2.agxf = false;
        this.MessageDelegator.abd(fef2);
    }

    private void afq(Object[] objectArray) {
        String string = (String)objectArray[0];
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "SFChatProxyForInventory", "createThaumaturgyIngredients() RecipeName is null.");
            return;
        }
        fdy fdy2 = (fdy)this.MessageDelegator.aap(16658, this.GUID, this.jva);
        fdy2.agvk = 2;
        fdy2.agvl = string;
        this.MessageDelegator.abd(fdy2);
    }

    private void duo() {
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, sFGUID);
        fwo2.rjq = 4;
        this.MessageDelegator.abd(fwo2);
    }

    private void dup() {
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, this.jva);
        fwo2.rjq = 5;
        this.aad(this.jva, fwo2);
    }

    private void duq() {
        nly nly2 = new nly("InventoryMaxWeight=" + SFInventoryConstants.omf);
        this.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nly2);
    }

    private void afr(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "removeFeature() ResourceName '" + string + "' is invalid.");
            return;
        }
        foz foz2 = (foz)this.MessageDelegator.aap(9241, this.GUID, this.jva.getOSGUID());
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.jva;
        foz2.TargetObjectGUID = this.jva;
        foz2.rjq = 2;
        foz2.ResourceType = n;
        this.aad(this.jva, foz2);
    }

    private void afs(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFColorRGBA sFColorRGBA = null;
        try {
            sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(string);
            if (sFColorRGBA == null) {
                nhv.aav(5, "SFChatProxyForInventory", "setHairColor() '" + string + "' is invalid color.");
                return;
            }
            sFColorRGBA = new SFColorRGBA(sFColorRGBA.getColor());
        }
        catch (Exception exception) {
            nhv.aav(5, "SFChatProxyForInventory", "setHairColor() Invalid colorstring provided: '" + string + "'");
            return;
        }
        foz foz2 = (foz)this.MessageDelegator.aap(9241, this.GUID, this.jva.getOSGUID());
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.jva;
        foz2.TargetObjectGUID = this.jva;
        foz2.rjq = 3;
        foz2.Color = sFColorRGBA;
        this.aad(this.jva, foz2);
    }

    private void aft(Object[] objectArray) {
        float f;
        SFInventoryConstants.omf = f = ((nfu)objectArray[0]).sbe();
        feo feo2 = (feo)this.MessageDelegator.aap(16650, this.GUID, this.jva);
        feo2.pti = 2;
        feo2.afnf = f;
        this.MessageDelegator.abd(feo2);
    }

    private void afu(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForInventory", "setItemDurability() ResourceName '" + string + "' is invalid.");
            return;
        }
        float f = ((nfu)objectArray[1]).sbe();
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, this.jva);
        fwo2.rjq = 6;
        fwo2.ResourceType = n;
        fwo2.hik = f;
        this.aad(this.jva, fwo2);
    }

    private void afv(Object[] objectArray) {
        String string = (String)objectArray[0];
        SFColorRGBA sFColorRGBA = SFColorRGBA.parseColorRGBA_NoException(string);
        if (sFColorRGBA == null) {
            nhv.aav(5, "SFChatProxyForInventory", "setSkinColor() '" + string + "' is invalid color.");
            return;
        }
        sFColorRGBA = new SFColorRGBA(sFColorRGBA.getColor());
        foz foz2 = (foz)this.MessageDelegator.aap(9241, this.GUID, this.jva.getOSGUID());
        foz2.hig = SFFunctionConstants.nik;
        foz2.SourceObjectGUID = this.jva;
        foz2.TargetObjectGUID = this.jva;
        foz2.rjq = 4;
        foz2.Color = sFColorRGBA;
        this.aad(this.jva, foz2);
    }

    private void dur() {
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        fwo fwo2 = (fwo)this.MessageDelegator.aap(7976, this.GUID, sFGUID);
        fwo2.rjq = 7;
        this.MessageDelegator.abd(fwo2);
    }
}

