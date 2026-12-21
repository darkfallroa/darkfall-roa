// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.loot.TalismanCombatRules;
import dfhost.loot.TalismanRolls;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public final class DfTalismanCombatValidation {
    private static boolean verified;

    public static void verify() throws Exception {
        gsx gsx2;
        Object object;
        if (verified) {
            return;
        }
        beo beo2 = new beo();
        beo2.setGUID(new SFGUID(300, 999997, 1));
        beo beo3 = new beo();
        beo3.setGUID(new SFGUID(300, 999996, 1));
        jua jua2 = new jua();
        fba fba2 = new fba();
        fba2.a(jua2);
        beo2.a(fba2);
        SFPaperdollConstants$LayerTypes sFPaperdollConstants$LayerTypes = SFPaperdollConstants$LayerTypes.valueOf("LAYER_RUNE_BOOK");
        gan gan2 = new gan();
        gan2.br = sFPaperdollConstants$LayerTypes;
        gan2.hbX = new kgb[]{new kgb()};
        gan2.hbX[0].cRt = 0;
        jua2.bUF().put(sFPaperdollConstants$LayerTypes, gan2);
        buk buk2 = new buk();
        buk2.S(905574);
        buk2.aa(1);
        buk2.a(sFPaperdollConstants$LayerTypes);
        buk2.jq(0);
        gan2.hbX[0].kqF = buk2;
        for (int i = 31; i <= 59; ++i) {
            object = new efr();
            object.setType(TalismanRolls.TYPES[i]);
            object.cL(2.0f);
            buk2.c((dsy)object);
        }
        gcu gcu2 = new hdl(true).E(hsj.bvJ().getType("r_Goblin Fighter"), true);
        if (!DfTalismanCombat.monster(gcu2)) {
            throw new IllegalStateException("Combat audit needs the real monster resource class");
        }
        gcu2.setGUID(new SFGUID(300, 999995, 1));
        object = new HashMap();
        object.put(beo2.getGUID(), beo2);
        object.put(gcu2.getGUID(), gcu2);
        exv exv2 = (exv)Proxy.newProxyInstance(exv.class.getClassLoader(), new Class[]{exv.class}, (arg_0, arg_1, arg_2) -> DfTalismanCombatValidation.lambda$verify$0((Map)object, arg_0, arg_1, arg_2));
        jzj jzj2 = new jzj();
        jzj2.setMessageDelegator(exv2);
        int n = 0;
        int n2 = 0;
        for (int i = 0; i < 14; ++i) {
            int n3 = 0;
            for (Object v : hsj.bvG().awd().values()) {
                bei bei2;
                if (!(v instanceof bei) || !TalismanCombatRules.PROTECTIONS[i].equals((bei2 = (bei)v).Ko()) || !DfTalismanCombat.harmful(bei2.getType())) continue;
                n3 = bei2.getType();
                break;
            }
            if (n3 == 0) {
                throw new IllegalStateException("Missing native damage/protection branch: " + TalismanCombatRules.PROTECTIONS[i]);
            }
            if (DfTalismanCombat.typed(beo2, n3, 31) < 2.0f || DfTalismanCombat.typed(beo2, n3, 45) < 2.0f) {
                throw new IllegalStateException("Loaded talisman/effect mapping failed: " + i);
            }
            gsx2 = new gsx();
            gsx2.EffectType = n3;
            gsx2.IW = beo2.getGUID();
            float f = DfTalismanCombat.typed(beo2, n3, 45);
            float f2 = DfTalismanCombat.typed(beo2, n3, 31);
            if (DfTalismanCombat.magnitude(50.0f, jzj2, gcu2, gsx2) != 50.0f + f || DfTalismanCombat.magnitude(50.0f, jzj2, (gcu)((Object)beo2), gsx2) != 50.0f) {
                throw new IllegalStateException("Bane actor/target gating failed: " + i);
            }
            gsx2.IW = gcu2.getGUID();
            if (DfTalismanCombat.protection(12.0f, jzj2, (gcu)((Object)beo2), gsx2) != 12.0f + f2 || DfTalismanCombat.protection(12.0f, jzj2, gcu2, gsx2) != 12.0f) {
                throw new IllegalStateException("Ward actor/target gating failed: " + i);
            }
            n2 = n3;
            n += 2;
            n += 4;
        }
        SFGUID sFGUID = beo2.getGUID();
        gsx gsx3 = new gsx();
        gsx3.IW = sFGUID;
        gsx3.EffectType = hsj.bvG().getType("Health Bonus");
        if (gsx3.EffectType <= 0 || Math.abs(DfTalismanCombat.magnitude(50.0f, jzj2, (gcu)((Object)beo2), gsx3) - 51.0f) > 1.0E-4f) {
            throw new IllegalStateException("Mending did not alter authoritative heal magnitude");
        }
        ++n;
        gsx2 = new gsx();
        gsx2.IW = sFGUID;
        gsx2.EffectType = n2;
        if (DfTalismanCombat.magnitude(50.0f, jzj2, (gcu)((Object)beo3), gsx2) != 50.0f || !DfTalismanCombat.suppressed(beo2) || !DfTalismanCombat.suppressed(beo3) || DfTalismanCombat.stat(beo2, 31) != 0.0f || DfTalismanCombat.magnitude(50.0f, jzj2, (gcu)((Object)beo2), gsx3) != 50.0f) {
            throw new IllegalStateException("PvP failed to suppress talisman combat/healing bonuses");
        }
        verified = true;
        HostBridge.hostLog("talisman-combat audit: " + (n += 5) + " loaded-tree/equipment/heal/PvP checks passed; no world objects registered");
    }

    private DfTalismanCombatValidation() {
    }

    private static /* synthetic */ Object lambda$verify$0(Map map2, Object object, Method method, Object[] objectArray) throws Throwable {
        if (method.getName().equals("br") && map2.containsKey(objectArray[0])) {
            return map2.get(objectArray[0]);
        }
        throw new AssertionError((Object)("Combat audit attempted a real world operation: " + method));
    }
}

