// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfMasteryAbilities {
    private static final Skill[] SKILLS = Skill.values();
    static final int RANK_CHOICE = 4842;
    private static final int HP = 352;
    private static final int MANA = 384;
    private static final int STAMINA = 400;
    private static final int SPELL_MANA_COST = 1284;
    private static final ThreadLocal<kor> baseSpellCost = new ThreadLocal();
    private static final String[] PURIFY_ROOTS = new String[]{"Infliction", "Physical Attack", "Malediction", "Mental Status Attack"};
    private static final String[] PURIFY_EXCLUSIONS = new String[]{"Parry Disabled", "Transformation", "Visibility", "Suppress Magic"};
    private static final float AURA_RANGE = 20.0f;
    private static final Map<Integer, State> states = new HashMap<Integer, State>();
    private static List<beo> online = Collections.emptyList();
    private static long prune;
    private static long nextHitTrace;
    private static final Map<gcu, Map<String, Float>> breaches;
    private static final Map<gcu, Map<String, Long>> breachExpiry;

    private static State state(beo beo2) {
        return states.get(DfTalismanCombat.character(beo2));
    }

    private static State state(beo beo2, long l) {
        State state = states.computeIfAbsent(DfTalismanCombat.character(beo2), n -> new State());
        state.seen = l;
        return state;
    }

    private static boolean live(beo beo2) {
        return beo2 != null && beo2.Kw() != null && beo2.bu() != null && beo2.iH() != null && beo2.iH().LI() != null && beo2.iH().LI().isAlive() && beo2.aup().q(352) > 0.0f;
    }

    private static boolean sameParty(beo beo2, beo beo3) {
        if (beo2 == beo3) {
            return true;
        }
        SFGUID sFGUID = DfPartyInfo.partyGuid((Object)beo2.Kw());
        return sFGUID != null && sFGUID.equals((Object)DfPartyInfo.partyGuid((Object)beo3.Kw()));
    }

    private static SFVector3 position(beo beo2) {
        return beo2.bu().getPosition();
    }

    private static boolean within(SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        return sFVector3 != null && sFVector32 != null && SFVector3.distance((SFVector3)sFVector3, (SFVector3)sFVector32) <= f;
    }

    private static float maxHealth(gcu gcu2) {
        efr efr2 = gcu2.aup().jt(352);
        return efr2 instanceof cbw ? ((cbw)efr2).abn() : 0.0f;
    }

    private static void gain(beo beo2, int n, float f) {
        float f2;
        if (!(f > 0.0f)) {
            return;
        }
        efr efr2 = beo2.aup().jt(n);
        if (efr2 instanceof cbw && (f2 = ((cbw)efr2).abn() - efr2.OX()) > 0.0f) {
            beo2.aup().j(n, Math.min(f2, f));
        }
    }

    static boolean unlocked(int n, Skill skill) {
        return n >= skill.level;
    }

    private static int rank(beo beo2, int n, int n2) {
        return Math.max(0, DfMasteryRules.rank(DfSlayer.getText(beo2, 4842), n, n2, DfSlayerTrials.level(beo2, n)));
    }

    static void selectRank(beo beo2, int n, int n2, int n3) {
        long l = System.currentTimeMillis();
        State state = DfMasteryAbilities.state(beo2, l);
        if (l < state.nextRank) {
            return;
        }
        state.nextRank = l + 1000L;
        if (!DfSlayerTrials.known(beo2, n) || n3 < 0 || n3 > DfMasteryRules.unlockedRank(n2, DfSlayerTrials.level(beo2, n))) {
            DfSlayer.say(beo2, "That mastery rank is not unlocked.");
            return;
        }
        int n4 = DfMasteryRules.unlockedRank(n2, DfSlayerTrials.level(beo2, n));
        DfSlayer.text(beo2, 4842, DfMasteryRules.select(DfSlayer.getText(beo2, 4842), n, n2, n3 == n4 ? -1 : n3));
        DfSlayer.publish(beo2);
        DfSlayer.say(beo2, "Mastery rank saved.");
    }

    static void tick(beo beo2, List<beo> list, long l) {
        online = list;
        if (l >= prune) {
            prune = l + 60000L;
            Iterator<State> iterator = states.values().iterator();
            while (iterator.hasNext()) {
                if (l - iterator.next().seen <= 3660000L) continue;
                iterator.remove();
            }
        }
        if (!DfMasteryAbilities.live(beo2) || DfTalismanCombat.character(beo2) <= 0) {
            return;
        }
        int n = DfSlayerTrials.active(beo2);
        if (n == 0) {
            return;
        }
        State state = DfMasteryAbilities.state(beo2, l);
        if (state.sessionBody != beo2) {
            state.sessionBody = beo2;
            Arrays.fill(state.lastSession, 0);
            state.sentBuffs = null;
        }
        if (l >= state.nextUnlock) {
            state.nextUnlock = l + 3000L;
            for (Skill skill : SKILLS) {
                if (!DfMasteryAbilities.unlocked(DfSlayerTrials.level(beo2, skill.path), skill) || DfSlayer.learnSkill(beo2, skill.id, 100) || state.nextUnlock >= l + 30000L) continue;
                state.nextUnlock = l + 30000L;
                HostBridge.hostLog("slayer skill: unable to train " + skill.id + " (server catalog name=" + hsj.bvK().getName(skill.id) + ")");
            }
        }
        if (DfTalismanCombat.suppressed(beo2)) {
            state.capEnd = 0L;
            state.wardEnd = 0L;
            state.shelterEnd = 0L;
            state.arrows = 0;
            state.drawStacks = 0;
            state.knifeHits = 0;
            state.wounds.clear();
            DfMasteryAbilities.publishBuffs(beo2, state, l);
            return;
        }
        DfMasteryAbilities.publishBuffs(beo2, state, l);
        if (n == 2) {
            DfMasteryAbilities.wounds(beo2, state, l);
        } else {
            state.wounds.clear();
        }
        if (state.auraPath == 5 && state.auraEnd > l && n == 5) {
            float f = DfMasteryAbilities.auraValue(beo2, 5);
            for (beo beo3 : list) {
                Skill skill;
                if (!DfMasteryAbilities.live(beo3) || !DfMasteryAbilities.sameParty(beo2, beo3) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), DfMasteryAbilities.position(beo3), 20.0f) || DfTalismanCombat.suppressed(beo3) || !((skill = beo3.aup().jt(384)) instanceof cbw)) continue;
                DfMasteryAbilities.gain(beo3, 384, ((cbw)skill).abn() * f * 0.005f);
            }
        }
        if (n != 5) {
            state.wardEnd = 0L;
            state.shelterEnd = 0L;
            return;
        }
        if (state.shelterEnd > l) {
            for (beo beo4 : list) {
                if (!DfMasteryAbilities.live(beo4) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo4), state.shelter, 3.0f) || !DfTalismanCombat.suppressed(beo4)) continue;
                state.shelterEnd = 0L;
                break;
            }
        }
        if (state.shelterEnd > l && l >= state.nextShelter) {
            state.nextShelter += 2000L;
            for (beo beo5 : list) {
                if (!DfMasteryAbilities.live(beo5) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo5), state.shelter, 3.0f)) continue;
                DfMasteryAbilities.gain(beo5, 384, DfMasteryRules.SHELTER[state.shelterRank]);
                DfMasteryAbilities.gain(beo5, 400, DfMasteryRules.SHELTER[state.shelterRank]);
            }
        }
        if (state.wardEnd > l && l >= state.nextWard) {
            state.nextWard += 2000L;
            DfMasteryAbilities.visual(beo2, 4, null, state.ward);
            for (beo beo6 : list) {
                if (!DfMasteryAbilities.live(beo6) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo6), state.ward, 9.0f) || DfTalismanCombat.suppressed(beo6)) continue;
                DfMasteryAbilities.gain(beo6, 352, 7.5f * (DfMasteryAbilities.sameParty(beo2, beo6) ? 2.0f + 0.25f * (float)state.wardRank : 1.0f));
            }
        }
    }

    private static void wounds(beo beo2, State state, long l) {
        boolean bl = state.capPath == 2 && state.capEnd > l;
        Iterator<Wound> iterator = state.wounds.values().iterator();
        while (iterator.hasNext()) {
            Wound wound = iterator.next();
            cgv cgv2 = wound.target;
            if (!cgv2.atE() || cgv2.aup().q(352) <= 0.0f || cgv2.bu() == null || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), cgv2.bu().getPosition(), 30.0f)) {
                iterator.remove();
                continue;
            }
            if (!bl && l >= wound.expiry) {
                wound.stacks = 0;
            }
            if (l >= wound.ruptureEnd) {
                wound.ruptures = 0;
                wound.ruptureDamage = 0.0f;
            }
            if (wound.stacks == 0 && wound.ruptures == 0 && l >= wound.opening) {
                iterator.remove();
                continue;
            }
            if (l < wound.tick) continue;
            wound.tick = l + (long)(bl ? 500 : 1000);
            if (bl) {
                wound.expiry = Math.max(wound.expiry, state.capEnd + 1000L);
            }
            float f = wound.hit * DfMasteryRules.GORE[DfMasteryAbilities.rank(beo2, 2, 1)] * (float)wound.stacks + wound.ruptureDamage;
            if (bl) {
                f *= 1.0f + 0.125f * (float)state.capRank;
            }
            if (!(f > 0.0f)) continue;
            DfMasteryAbilities.secondaryDamage(beo2, cgv2, wound.skill, wound.effect, f);
            if (l < wound.nextFx) continue;
            DfMasteryAbilities.visual(beo2, 5, (gcu)cgv2, cgv2.bu().getPosition());
            wound.nextFx = l + 1000L;
        }
    }

    private static void secondaryDamage(beo beo2, cgv cgv2, int n, int n2, float f) {
        if (!cgv2.isServerObject() || f <= 0.0f || cgv2.aup().q(352) <= 0.0f) {
            return;
        }
        fsm fsm2 = new fsm();
        fsm2.Type = 2;
        fsm2.kjk = cgv2.getMessageDelegator().yx().TotalTime;
        fsm2.IW = beo2.getGUID();
        fsm2.TargetObjectGUID = cgv2.getGUID();
        fsm2.NG = beo2.br();
        fsm2.TargetResourceType = cgv2.br();
        fsm2.AttributeType = 352;
        fsm2.IY = n;
        fsm2.EffectType = n2;
        fsm2.Magnitude = -f;
        cgv2.dDQ.a(fsm2.Type, fsm2);
        cgv2.aup().j(352, fsm2.Magnitude);
    }

    static void killed(beo beo2) {
        State state = DfMasteryAbilities.state(beo2);
        long l = System.currentTimeMillis();
        if (state != null && state.capPath == 2 && state.capEnd > l && DfSlayerTrials.active(beo2) == 2 && !DfTalismanCombat.suppressed(beo2)) {
            state.capEnd = l + 10000L;
        }
    }

    private static boolean weapon(beo beo2, int n) {
        imm imm2 = beo2.atA();
        if (imm2 == null || !imm2.bGo()) {
            return false;
        }
        SFInventoryConstants.WeaponTypes weaponTypes = imm2.bGh();
        if (weaponTypes == null) {
            return false;
        }
        switch (n) {
            case 1: {
                return weaponTypes == SFInventoryConstants.WeaponTypes.GREATSWORD || weaponTypes == SFInventoryConstants.WeaponTypes.GREATAXE || weaponTypes == SFInventoryConstants.WeaponTypes.GREATCLUB || weaponTypes == SFInventoryConstants.WeaponTypes.POLEARM;
            }
            case 2: {
                return weaponTypes == SFInventoryConstants.WeaponTypes.KNIVES;
            }
            case 3: {
                if (!imm2.bGj() || beo2.eR() == null || !(beo2.eR().rK() instanceof jua)) {
                    return false;
                }
                gan gan2 = (gan)((jua)beo2.eR().rK()).bUF().get((Object)SFPaperdollConstants$LayerTypes.LAYER_SHIELD);
                kgb kgb2 = gan2 == null ? null : gan2.uZ(0);
                return kgb2 != null && kgb2.kqF != null;
            }
            case 5: {
                return weaponTypes == SFInventoryConstants.WeaponTypes.MAGIC_STAFF;
            }
            case 7: {
                return weaponTypes == SFInventoryConstants.WeaponTypes.BOW;
            }
        }
        return false;
    }

    private static long activeAuraEnd(beo beo2, beo beo3, int n, long l) {
        State state = DfMasteryAbilities.state(beo3);
        return state != null && state.auraPath == n && state.auraEnd > l && DfMasteryAbilities.live(beo3) && DfMasteryAbilities.sameParty(beo2, beo3) && (beo2 == beo3 || DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), DfMasteryAbilities.position(beo3), 20.0f)) && DfSlayerTrials.active(beo3) == n && !DfTalismanCombat.suppressed(beo3) ? state.auraEnd : 0L;
    }

    private static void publishBuffs(beo beo2, State state, long l) {
        int n = DfSlayerTrials.active(beo2);
        boolean bl = DfMasteryAbilities.live(beo2) && !DfTalismanCombat.suppressed(beo2);
        float f = bl && n == 7 ? DfMasteryAbilities.rankedDraw(beo2, state, l) : 0.0f;
        StringBuilder stringBuilder = new StringBuilder().append(Math.round(f * 1000.0f));
        StringBuilder stringBuilder2 = new StringBuilder(stringBuilder);
        for (Skill skill : SKILLS) {
            long l2 = 0L;
            if (bl) {
                if (skill.aura()) {
                    l2 = DfMasteryAbilities.activeAuraEnd(beo2, beo2, skill.path, l);
                    for (beo beo3 : online) {
                        if (beo3 == beo2) continue;
                        l2 = Math.max(l2, DfMasteryAbilities.activeAuraEnd(beo2, beo3, skill.path, l));
                    }
                } else if (skill == Skill.WARD || skill == Skill.SANCTUARY) {
                    if (skill == Skill.SANCTUARY) {
                        for (beo beo3 : online) {
                            State state2 = DfMasteryAbilities.state(beo3);
                            if (state2 == null || state2.shelterEnd <= l || !DfMasteryAbilities.live(beo3) || DfSlayerTrials.active(beo3) != 5 || DfTalismanCombat.suppressed(beo3) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), state2.shelter, 3.0f)) continue;
                            l2 = Math.max(l2, state2.shelterEnd);
                        }
                    }
                } else if (skill.level == 10 && state.capPath == n && n == skill.path && state.capEnd > l) {
                    l2 = state.capEnd;
                }
            }
            if (l2 <= l) continue;
            stringBuilder.append('|').append(skill.id).append(':').append(l2 - l);
            stringBuilder2.append('|').append(skill.id).append(':').append(l2);
        }
        if (f > 0.0f) {
            stringBuilder.append("|1:").append(Math.max(1L, 6000L - (l - state.lastArrow)));
            stringBuilder2.append("|1:").append(state.lastArrow);
        }
        if (!stringBuilder2.toString().equals(state.sentBuffs)) {
            DfFigurinePlacement.say((Object)beo2, "[slayer-buffs] " + DfTalismanCombat.character(beo2) + "|" + stringBuilder);
            if (Boolean.getBoolean("dfhost.mastery.hitTrace")) {
                HostBridge.hostLog("mastery buff snapshot: character=" + DfTalismanCombat.character(beo2) + " " + stringBuilder);
            }
            state.sentBuffs = stringBuilder2.toString();
        }
    }

    private static void stop(beo beo2, cgs cgs2) {
        if (beo2.atU() == null) {
            return;
        }
        SFGUID sFGUID = new SFGUID(beo2.getGUID().getNodeID(), cgs2.cC().getObjectSpaceGUID(), cgs2.cC().getObjectGUID());
        aow aow2 = (aow)beo2.getMessageDelegator().a(4618, sFGUID, beo2.atU().boz());
        aow2.SkillType = cgs2.SkillType;
        aow2.hQ = cgs2.hQ;
        aow2.aNl = true;
        aow2.aNm = true;
        beo2.getMessageDelegator().w((SFMessageBase)aow2);
    }

    public static boolean receive(kcf kcf2, cgs cgs2) {
        Skill skill = Skill.find(cgs2.SkillType);
        if (skill == null || !DfSlayer.enabled()) {
            return false;
        }
        if (!kcf2.isServerObject()) {
            return false;
        }
        jis jis2 = DfOwnership.psoOf(cgs2.alC());
        if (jis2 == null || cgs2.cC() == null || !DfOwnership.owns(cgs2.cC().getNodeID(), DfOwnership.clientNodeOf(jis2))) {
            return true;
        }
        beo beo2 = DfChatCommands.body(jis2);
        if (beo2 == null || kcf2.bWI() != beo2 || cgs2.hQ <= 0) {
            return true;
        }
        long l = System.currentTimeMillis();
        State state = DfMasteryAbilities.state(beo2, l);
        if (state.sessionBody != beo2) {
            state.sessionBody = beo2;
            Arrays.fill(state.lastSession, 0);
            state.sentBuffs = null;
        }
        if (state.lastSession[skill.ordinal()] == cgs2.hQ) {
            DfMasteryAbilities.stop(beo2, cgs2);
            return true;
        }
        state.lastSession[skill.ordinal()] = cgs2.hQ;
        String string = DfMasteryAbilities.cast(beo2, skill, cgs2.TargetPosition, l);
        if (string != null) {
            DfSlayer.say(beo2, skill.title + ": " + string);
        }
        DfMasteryAbilities.stop(beo2, cgs2);
        return true;
    }

    private static String cast(beo beo2, Skill skill, SFVector3 sFVector3, long l) {
        int n;
        if (!DfMasteryAbilities.live(beo2) || beo2.iH().LI().bXY()) {
            return "you must be alive and on foot.";
        }
        if (DfSlayerTrials.active(beo2) != skill.path) {
            return "activate this mastery first.";
        }
        if (!DfMasteryAbilities.unlocked(DfSlayerTrials.level(beo2, skill.path), skill) || beo2.aty().Gx(skill.id) <= 0.0f) {
            return "not unlocked yet.";
        }
        if (DfTalismanCombat.suppressed(beo2)) {
            return "unavailable during PvP combat.";
        }
        State state = DfMasteryAbilities.state(beo2, l);
        if (skill.aura() && state.auraPath == skill.path && state.auraEnd > l) {
            state.auraEnd = 0L;
            DfMasteryAbilities.publishBuffs(beo2, state, l);
            DfSlayer.say(beo2, skill.title + " ended.");
            return null;
        }
        if (l < state.ready[skill.ordinal()]) {
            return "ready in " + (state.ready[skill.ordinal()] - l + 999L) / 1000L + " seconds.";
        }
        if (!skill.aura() && !DfMasteryAbilities.weapon(beo2, skill.path)) {
            return "equip this mastery's weapon first.";
        }
        int n2 = skill.aura() ? 5 : (skill == Skill.WARD ? 3 : (skill == Skill.PROVOKE ? 0 : 4));
        int n3 = DfMasteryAbilities.rank(beo2, skill.path, n2);
        int n4 = DfSlayer.get(beo2, 4112);
        int n5 = n = skill.aura() || skill.level == 10 ? DfMasteryRules.cost(skill.aura(), n3) : 0;
        if (n4 < n) {
            return "requires " + n + " Essence.";
        }
        if (!(skill != Skill.PROVOKE && skill != Skill.LINE || DfMasteryTaunt.send(beo2, skill == Skill.PROVOKE, l, n3))) {
            return "the AI relay is unavailable.";
        }
        if (skill == Skill.SANCTUARY || skill == Skill.WARD) {
            if (!DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), sFVector3, 30.0f)) {
                return "aim at a point within 30 metres.";
            }
            if (skill == Skill.SANCTUARY) {
                state.shelter = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
                state.shelterRank = n3;
                state.shelterEnd = l + 1000L * (long)DfMasteryRules.duration(5, n3);
                state.nextShelter = l;
            } else {
                state.ward = new SFVector3(sFVector3.x, sFVector3.y, sFVector3.z);
                state.wardRank = n3;
                state.wardEnd = l + 10000L;
                state.nextWard = l;
            }
        }
        if (skill.aura()) {
            state.auraPath = skill.path;
            state.auraRank = n3;
            state.auraEnd = l + 3600000L;
        } else if (skill != Skill.WARD && skill != Skill.SANCTUARY && skill != Skill.PROVOKE) {
            state.capPath = skill.path;
            state.capRank = n3;
            state.capEnd = l + 1000L * (long)DfMasteryRules.duration(skill.path, n3);
            if (skill == Skill.VOLLEY) {
                state.drawStacks = 10;
                state.lastArrow = l;
            }
        }
        state.ready[skill.ordinal()] = l + (skill.level == 10 ? 1000L * (long)DfMasteryRules.cooldown(n3) : skill.cooldown());
        if (n > 0) {
            DfSlayer.set(beo2, 4112, n4 - n);
            DfFigurinePlacement.say((Object)beo2, "[slayer-soul] " + (n4 - n) + "|0");
        }
        DfMasteryAbilities.publishBuffs(beo2, state, l);
        boolean bl = skill == Skill.WARD || skill == Skill.SANCTUARY;
        DfMasteryAbilities.visual(beo2, skill.id, (gcu)((Object)(bl ? null : beo2)), bl ? sFVector3 : DfMasteryAbilities.position(beo2), skill == Skill.SANCTUARY ? DfMasteryRules.duration(5, n3) : (skill == Skill.WARD ? 10 : 0));
        if (skill == Skill.DEADEYE) {
            state.nextRangedReport = 0L;
            DfSlayer.say(beo2, skill.title + " active: +" + DfMasteryAbilities.oneDecimal(100.0f * DfMasteryAbilities.auraValue(beo2, 7)) + "% bow damage against monsters for 1 hour (you and party within 20m).");
        } else if (skill == Skill.VOLLEY) {
            state.nextRangedReport = 0L;
            DfSlayer.say(beo2, skill.title + " active: full Second Nature stacks and spectral hits for " + DfMasteryRules.duration(7, n3) + " seconds.");
        } else {
            DfSlayer.say(beo2, skill.title + " active.");
        }
        return null;
    }

    private static void visual(beo beo2, int n, gcu gcu2, SFVector3 sFVector3) {
        DfMasteryAbilities.visual(beo2, n, gcu2, sFVector3, 0);
    }

    private static void visual(beo beo2, int n, gcu gcu2, SFVector3 sFVector3, int n2) {
        if (sFVector3 == null) {
            return;
        }
        SFGUID sFGUID = gcu2 == null ? null : gcu2.cp();
        String string = n + "|" + (sFGUID == null ? "0|0|0|0" : sFGUID.getNodeID() + "|" + sFGUID.getObjectSpaceGUID() + "|" + sFGUID.getObjectGUID() + "|" + gcu2.br()) + "|" + sFVector3.x + "|" + sFVector3.y + "|" + sFVector3.z + "|" + n2;
        DfFigurinePlacement.say((Object)beo2, "[slayer-fx] " + (gcu2 == beo2 ? 1 : 0) + "|" + string);
        for (beo beo3 : online) {
            if (beo3 == beo2 || beo3.Kw() == null || beo3.bu() == null || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo3), sFVector3, 60.0f)) continue;
            DfFigurinePlacement.say((Object)beo3, "[slayer-fx] 0|" + string);
        }
    }

    static float aura(int n, int n2) {
        float f = n == 5 ? 0.25f : 0.1f;
        return n2 <= 0 ? 0.0f : Math.min(f, 0.02f + (f - 0.02f) * (float)(n2 - 1) / 49.0f);
    }

    private static float auraValue(beo beo2, int n) {
        State state = DfMasteryAbilities.state(beo2);
        return state == null ? 0.0f : DfMasteryAbilities.aura(n, DfMasteryRules.auraLevel(DfSlayerTrials.level(beo2, n), state.auraRank));
    }

    private static float nearbyAura(beo beo2, int n, long l) {
        float f = DfMasteryAbilities.activeAuraEnd(beo2, beo2, n, l) > 0L ? DfMasteryAbilities.auraValue(beo2, n) : 0.0f;
        for (beo beo3 : online) {
            if (beo3 == beo2 || DfMasteryAbilities.activeAuraEnd(beo2, beo3, n, l) <= 0L) continue;
            f = Math.max(f, DfMasteryAbilities.auraValue(beo3, n));
        }
        return f;
    }

    public static float meleeTime(float f, kor kor2) {
        float f2;
        if (!DfSlayer.enabled() || !(kor2.aty().bWI() instanceof beo)) {
            return f;
        }
        beo beo2 = (beo)((Object)kor2.aty().bWI());
        if (!DfMasteryAbilities.live(beo2) || DfTalismanCombat.suppressed(beo2)) {
            return f;
        }
        float f3 = DfMasteryAbilities.nearbyAura(beo2, 1, System.currentTimeMillis());
        if (DfSlayerTrials.active(beo2) == 1 && DfMasteryAbilities.weapon(beo2, 1) && (f2 = DfMasteryAbilities.maxHealth((gcu)((Object)beo2))) > 0.0f) {
            f3 += DfMasteryRules.FRENZY[DfMasteryAbilities.rank(beo2, 1, 0)] * Math.max(0.0f, 1.0f - beo2.aup().q(352) / f2);
        }
        return f * Math.max(0.7f, 1.0f - f3);
    }

    public static float bowTime(float f, kor kor2) {
        if (!DfSlayer.enabled() || !DfRoa64SkillTiming.playerBow(kor2)) {
            return f;
        }
        beo beo2 = (beo)((Object)kor2.aty().bWI());
        if (DfSlayerTrials.active(beo2) != 7 || DfTalismanCombat.suppressed(beo2)) {
            return f;
        }
        State state = DfMasteryAbilities.state(beo2);
        if (state == null) {
            return f;
        }
        long l = System.currentTimeMillis();
        return f * (1.0f - DfMasteryAbilities.rankedDraw(beo2, state, l));
    }

    public static float bowStamina(float f, kor kor2) {
        if (!DfSlayer.enabled() || kor2 == null || !(kor2.aty().bWI() instanceof beo) || f <= 0.0f || !hsj.bvK().isDescendant(kor2.gQ(), arc.aRE)) {
            return f;
        }
        beo beo2 = (beo)((Object)kor2.aty().bWI());
        if (DfSlayerTrials.active(beo2) != 7 || DfSlayerTrials.level(beo2, 7) < 6 || DfTalismanCombat.suppressed(beo2)) {
            return f;
        }
        return f * (1.0f - DfMasteryRules.DRAW[DfMasteryAbilities.rank(beo2, 7, 2)]);
    }

    public static void projectileResult(SFGUID sFGUID, int n, int n2, int n3) {
        State state;
        if (!DfSlayer.enabled() || sFGUID == null || jej.gcl == null || n2 == 2 && DfSlayerSouls.monster(n3)) {
            return;
        }
        kof kof2 = jej.gcl.br(sFGUID);
        if (kof2 instanceof kor && n <= 0) {
            n = ((kor)kof2).gQ();
        }
        if (n <= 0 || !hsj.bvK().isDescendant(n, arc.aRE)) {
            return;
        }
        drx drx2 = kof2 instanceof kor ? ((kor)kof2).aty().bWI() : (kof2 instanceof drx ? (drx)kof2 : null);
        beo beo2 = drx2 instanceof beo ? (beo)((Object)drx2) : DfChatCommands.body(DfOwnership.psoOf(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 50)));
        State state2 = state = beo2 == null ? null : DfMasteryAbilities.state(beo2);
        if (state != null) {
            state.arrows = 0;
            state.drawStacks = 0;
            state.lastArrow = 0L;
        }
    }

    private static float rankedDraw(beo beo2, State state, long l) {
        return DfMasteryAbilities.drawBonus(state.drawStacks, state.lastArrow, l) * (DfMasteryRules.DRAW[DfMasteryAbilities.rank(beo2, 7, 1)] / 0.2f);
    }

    static float drawBonus(int n, long l, long l2) {
        return l2 - l > 6000L ? 0.0f : 0.02f * (float)Math.min(10, Math.max(0, n));
    }

    private static boolean monster(gcu gcu2) {
        return DfTalismanCombat.monster(gcu2) && DfSlayerSouls.monster(gcu2.br());
    }

    static boolean rangedHit(gsx gsx2) {
        if (gsx2 == null) {
            return false;
        }
        if (gsx2.IY > 0 && (hsj.bvK().isDescendant(gsx2.IY, arc.aRE) || gsx2.IY == hsj.bvK().getType("s_Archery_1") || gsx2.IY == hsj.bvK().getType("s_Disabling Shot"))) {
            return true;
        }
        int n = hsj.bvG().getType("Arrow Damage");
        return n > 0 && (gsx2.EffectType == n || hsj.bvG().isDescendant(gsx2.EffectType, n));
    }

    private static boolean skill(gsx gsx2, String string) {
        return DfMasteryAbilities.skill(gsx2.IY, string);
    }

    private static boolean skill(int n, String string) {
        if (n <= 0) {
            return false;
        }
        String string2 = hsj.bvK().getName(n);
        return string2 != null && (string2.equals(string) || string2.startsWith(string + "_"));
    }

    private static long sanctuary(beo beo2, long l) {
        long l2 = 0L;
        for (beo beo3 : online) {
            State state = DfMasteryAbilities.state(beo3);
            if (state == null || state.shelterEnd <= l || !DfMasteryAbilities.live(beo3) || DfSlayerTrials.active(beo3) != 5 || DfTalismanCombat.suppressed(beo3) || !DfMasteryAbilities.within(DfMasteryAbilities.position(beo2), state.shelter, 3.0f)) continue;
            l2 = Math.max(l2, state.shelterEnd);
        }
        return l2;
    }

    private static float missingHealth(beo beo2) {
        float f = DfMasteryAbilities.maxHealth((gcu)((Object)beo2));
        return f > 0.0f ? Math.max(0.0f, Math.min(1.0f, 1.0f - beo2.aup().q(352) / f)) : 0.0f;
    }

    private static boolean oracle(beo beo2, int n) {
        return DfMasteryAbilities.live(beo2) && DfSlayerTrials.active(beo2) == 5 && DfSlayerTrials.level(beo2, 5) >= n && DfMasteryAbilities.weapon(beo2, 5) && !DfTalismanCombat.suppressed(beo2);
    }

    public static float oracleSpellCost(float f, kor kor2) {
        if (!DfSlayer.enabled() || f <= 0.0f || kor2 == null || !(kor2.aty().bWI() instanceof beo)) {
            return f;
        }
        beo beo2 = (beo)((Object)kor2.aty().bWI());
        if (DfMasteryAbilities.skill(kor2.gQ(), "s_Sacrifice") && baseSpellCost.get() != kor2 && DfMasteryAbilities.oracle(beo2, 6)) {
            return 0.0f;
        }
        if (DfMasteryAbilities.skill(kor2.gQ(), "s_Healing Chant") && DfMasteryAbilities.oracle(beo2, 8)) {
            return f * (2.0f + 0.25f * (float)DfMasteryAbilities.rank(beo2, 5, 3));
        }
        return f;
    }

    static boolean purifiable(int n, int n2) {
        if (n <= 0) {
            return false;
        }
        dux dux2 = hsj.bvG();
        for (String string : PURIFY_EXCLUSIONS) {
            if (n != dux2.getType(string)) continue;
            return false;
        }
        for (int i = 0; i < n2; ++i) {
            int n3 = dux2.getType(PURIFY_ROOTS[i]);
            if (n3 <= 0 || n != n3 && !dux2.isDescendant(n, n3)) continue;
            return true;
        }
        return false;
    }

    private static void purify(beo beo2, int n) {
        if (!(beo2.aup() instanceof evm)) {
            return;
        }
        evm evm2 = (evm)beo2.aup();
        for (int i = DfMasteryRules.PURIFY_COUNT[n]; i > 0; --i) {
            klw klw2 = null;
            for (Object v : evm2.getAttributeMap().values()) {
                List list;
                if (!(v instanceof bka) || (list = ((bka)v).Pa()) == null) continue;
                for (Object e : list) {
                    klw klw3;
                    dsr dsr2;
                    if (!(e instanceof dsr) || !DfSlayerSouls.monster((dsr2 = (dsr)e).bDD()) || !DfMasteryAbilities.purifiable(dsr2.es(), DfMasteryRules.PURIFY_CATEGORIES[n]) || (klw3 = evm2.aIQ().ih(dsr2.getGUID())) == null || klw2 != null && !(klw3.StartTime > klw2.StartTime)) continue;
                    klw2 = klw3;
                }
            }
            if (klw2 == null) break;
            evm2.gu(klw2.eta.getGUID());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void afterOracleEffect(epa epa2, gcu gcu2, gsx gsx2) {
        boolean bl;
        if (!DfSlayer.enabled() || !(gcu2 instanceof beo) || gsx2.hQ <= 0) {
            return;
        }
        boolean bl2 = DfMasteryAbilities.skill(gsx2, "s_Sacrifice");
        boolean bl3 = bl = DfMasteryAbilities.skill(gsx2, "s_Bless Other") || DfMasteryAbilities.skill(gsx2, "s_Adept");
        if (!bl2 && !bl) {
            return;
        }
        gcu gcu3 = DfMasteryAbilities.combatSource(epa2, gsx2);
        if (!(gcu3 instanceof beo)) {
            return;
        }
        beo beo2 = (beo)((Object)gcu3);
        beo beo3 = (beo)((Object)gcu2);
        if (!DfMasteryAbilities.oracle(beo2, bl2 ? 6 : 4) || !DfMasteryAbilities.live(beo3) || DfTalismanCombat.suppressed(beo3)) {
            return;
        }
        long l = System.currentTimeMillis();
        State state = DfMasteryAbilities.state(beo2, l);
        if (bl2) {
            float f;
            if (state.bindingSession == gsx2.hQ && state.bindingUntil > l) {
                return;
            }
            kor kor2 = beo2.aty().jm(hsj.bvK().getType("s_Sacrifice"));
            if (kor2 == null) {
                return;
            }
            state.bindingSession = gsx2.hQ;
            state.bindingUntil = l + 30000L;
            baseSpellCost.set(kor2);
            try {
                f = djw.c(kor2, 1284);
            }
            finally {
                baseSpellCost.remove();
            }
            DfMasteryAbilities.gain(beo2, 352, f * DfMasteryRules.BINDING[DfMasteryAbilities.rank(beo2, 5, 2)]);
        } else if (DfMasteryAbilities.sameParty(beo2, beo3)) {
            state.purified.values().removeIf(l2 -> l - (l2 >>> 32) * 1000L > 15000L);
            long l3 = state.purified.getOrDefault(beo3.getGUID(), 0L);
            if ((int)l3 == gsx2.hQ) {
                return;
            }
            if (state.purified.size() >= 32) {
                return;
            }
            state.purified.put(beo3.getGUID(), l / 1000L << 32 | (long)gsx2.hQ & 0xFFFFFFFFL);
            DfMasteryAbilities.purify(beo3, DfMasteryAbilities.rank(beo2, 5, 1));
        }
    }

    static boolean convertOracleHit(epa epa2, gcu gcu2, gsx gsx2) {
        if (!DfSlayer.enabled()) {
            return false;
        }
        boolean bl = DfMasteryAbilities.skill(gsx2, "s_Mana Blast");
        boolean bl2 = DfMasteryAbilities.skill(gsx2, "s_Healing Chant");
        if (!bl && !bl2) {
            return false;
        }
        gcu gcu3 = DfMasteryAbilities.combatSource(epa2, gsx2);
        if (!(gcu3 instanceof beo)) {
            return false;
        }
        beo beo2 = (beo)((Object)gcu3);
        if (bl2) {
            return DfMasteryAbilities.monster(gcu2) && DfMasteryAbilities.oracle(beo2, 8);
        }
        if (!(gcu2 instanceof beo) || !DfMasteryAbilities.oracle(beo2, 1)) {
            return false;
        }
        beo beo3 = (beo)((Object)gcu2);
        if (!DfMasteryAbilities.live(beo3) || !DfMasteryAbilities.sameParty(beo2, beo3) || DfTalismanCombat.suppressed(beo3)) {
            return false;
        }
        DfMasteryAbilities.gain(beo3, 352, Math.max(0.0f, gsx2.Magnitude) * (0.4f + 0.15f * (float)DfMasteryAbilities.rank(beo2, 5, 0)));
        return true;
    }

    private static String protectionKind(gsx gsx2) {
        fcv fcv2 = hsj.bvG().pi(gsx2.EffectType);
        return fcv2 instanceof bei ? ((bei)fcv2).Ko() : null;
    }

    static float arrowProtection(float f, epa epa2, gcu gcu2, gsx gsx2) {
        if (!DfSlayer.enabled() || !DfMasteryAbilities.monster(gcu2) || !DfMasteryAbilities.rangedHit(gsx2) || f <= 0.0f) {
            return f;
        }
        Map<String, Long> map2 = breachExpiry.get((Object)gcu2);
        if (map2 == null) {
            return f;
        }
        String string = DfMasteryAbilities.protectionKind(gsx2);
        if (string == null || map2.getOrDefault(string, 0L) <= System.currentTimeMillis()) {
            return f;
        }
        gcu gcu3 = DfMasteryAbilities.combatSource(epa2, gsx2);
        if (!(gcu3 instanceof beo) || DfTalismanCombat.suppressed((beo)((Object)gcu3))) {
            return f;
        }
        return Math.max(0.0f, f - breaches.get((Object)gcu2).getOrDefault(string, Float.valueOf(0.0f)).floatValue());
    }

    static void afterHit(epa epa2, gcu gcu3, gsx gsx2, float f) {
        if (!DfSlayer.enabled() || f >= 0.0f || !DfMasteryAbilities.monster(gcu3) || !DfMasteryAbilities.skill(gsx2, "s_Disabling Shot")) {
            return;
        }
        gcu gcu4 = DfMasteryAbilities.combatSource(epa2, gsx2);
        if (!(gcu4 instanceof beo)) {
            return;
        }
        beo beo2 = (beo)((Object)gcu4);
        if (!DfMasteryAbilities.live(beo2) || DfSlayerTrials.active(beo2) != 7 || DfSlayerTrials.level(beo2, 7) < 8 || DfTalismanCombat.suppressed(beo2) || !DfMasteryAbilities.weapon(beo2, 7)) {
            return;
        }
        String string = DfMasteryAbilities.protectionKind(gsx2);
        if (string == null) {
            return;
        }
        breaches.computeIfAbsent(gcu3, gcu2 -> new HashMap()).put(string, Float.valueOf(DfMasteryRules.BREACH[DfMasteryAbilities.rank(beo2, 7, 3)]));
        breachExpiry.computeIfAbsent(gcu3, gcu2 -> new HashMap()).put(string, System.currentTimeMillis() + 30000L);
        if (gcu3.bu() != null) {
            DfMasteryAbilities.visual(beo2, 2, gcu3, gcu3.bu().getPosition());
        }
    }

    public static kcj aiThreat(kcj kcj2, SFGUID sFGUID) {
        beo beo2;
        if (!DfSlayer.enabled() || !(kcj2 instanceof fsm) || sFGUID == null || sFGUID.getNodeID() != Integer.getInteger("dfhost.gmSpawnNode", 400).intValue() || jej.gcl == null) {
            return kcj2;
        }
        fsm fsm2 = (fsm)kcj2;
        if (fsm2.IW == null || fsm2.AttributeType != 352 || fsm2.Magnitude >= 0.0f || !DfParryDisable.isDisablingBlow(fsm2.IY)) {
            return kcj2;
        }
        kof kof2 = jej.gcl.br(fsm2.IW);
        beo beo3 = beo2 = kof2 instanceof beo ? (beo)kof2 : null;
        if (!DfMasteryAbilities.live(beo2) || DfSlayerTrials.active(beo2) != 3 || DfSlayerTrials.level(beo2, 3) < 6 || DfTalismanCombat.suppressed(beo2) || !DfMasteryAbilities.weapon(beo2, 3)) {
            return kcj2;
        }
        fsm fsm3 = (fsm)fsm2.bWV();
        fsm3.Magnitude *= 3.0f;
        return fsm3;
    }

    private static gcu combatSource(epa epa2, gsx gsx2) {
        gcu gcu2 = DfTalismanCombat.source(epa2, gsx2);
        if (gcu2 != null || gsx2.IW == null) {
            return gcu2;
        }
        SFGUID sFGUID = new SFGUID(gsx2.IW.getNodeID(), gsx2.IW.getObjectSpaceGUID(), 50);
        return DfChatCommands.body(DfOwnership.psoOf(sFGUID));
    }

    static float rangedDamage(float f, float f2, boolean bl, boolean bl2) {
        return f * (1.0f + f2) * (float)(bl ? 2 : 1) * (bl2 ? 1.5f : 1.0f);
    }

    private static String oneDecimal(float f) {
        return String.format(Locale.ROOT, "%.1f", Float.valueOf(f));
    }

    static void reportRangedHit(epa epa2, gcu gcu2, gsx gsx2, float f, float f2) {
        boolean bl;
        gcu gcu3 = DfMasteryAbilities.combatSource(epa2, gsx2);
        if (!(gcu3 instanceof beo) || !DfMasteryAbilities.monster(gcu2)) {
            return;
        }
        beo beo2 = (beo)((Object)gcu3);
        State state = DfMasteryAbilities.state(beo2);
        long l = System.currentTimeMillis();
        if (state == null) {
            return;
        }
        float f3 = DfMasteryAbilities.nearbyAura(beo2, 7, l);
        boolean bl2 = bl = state.capPath == 7 && state.capEnd > l && DfSlayerTrials.active(beo2) == 7 && DfMasteryAbilities.weapon(beo2, 7);
        if (bl && gcu2.bu() != null) {
            DfMasteryAbilities.visual(beo2, 1, gcu2, gcu2.bu().getPosition());
        }
        if (l < state.nextRangedReport) {
            return;
        }
        if (f3 <= 0.0f && !bl) {
            return;
        }
        state.nextRangedReport = l + 8000L;
        String string = f3 > 0.0f ? (bl ? "Deadeye Aura + Phantom Quiver" : "Deadeye Aura") : "Phantom Quiver";
        String string2 = "bow hit on " + gcu2.getResourceName() + ": " + DfMasteryAbilities.oneDecimal(-f) + " -> " + DfMasteryAbilities.oneDecimal(-f2) + " damage";
        DfSlayer.say(beo2, string + " applied: " + string2 + ".");
        HostBridge.hostLog("slayer mastery hit: " + string + " " + string2);
    }

    static float delta(float f, epa epa2, gcu gcu2, gsx gsx2, int n) {
        beo beo2;
        if (n == 352) {
            f = DfEnhancement.damage(gcu2, f);
        }
        if (n == 352 && f < 0.0f) {
            DfMountRecovery.damage(gcu2);
        }
        if (!DfSlayer.enabled() || n != 352 || f == 0.0f) {
            return f;
        }
        if (f > 0.0f) {
            gcu gcu3;
            if (gcu2 instanceof beo && DfMasteryAbilities.skill(gsx2, "s_Healing Chant") && (gcu3 = DfMasteryAbilities.combatSource(epa2, gsx2)) instanceof beo && DfMasteryAbilities.oracle((beo)((Object)gcu3), 8) && DfMasteryAbilities.live((beo)((Object)gcu2)) && DfMasteryAbilities.sameParty((beo)((Object)gcu3), (beo)((Object)gcu2)) && !DfTalismanCombat.suppressed((beo)((Object)gcu2))) {
                return f * (2.0f + 0.25f * (float)DfMasteryAbilities.rank((beo)((Object)gcu3), 5, 3));
            }
            return f;
        }
        gcu gcu4 = DfMasteryAbilities.combatSource(epa2, gsx2);
        long l = System.currentTimeMillis();
        if (Boolean.getBoolean("dfhost.mastery.hitTrace") && DfMasteryAbilities.rangedHit(gsx2) && l >= nextHitTrace) {
            nextHitTrace = l + 4000L;
            beo2 = gcu4 instanceof beo ? (beo)((Object)gcu4) : null;
            HostBridge.hostLog("mastery ranged route: skill=" + gsx2.IY + " effect=" + gsx2.EffectType + " source=" + (gcu4 == null ? "missing" : ((Object)((Object)gcu4)).getClass().getSimpleName()) + " target=" + gcu2.br() + " monster=" + DfMasteryAbilities.monster(gcu2) + " alive=" + DfMasteryAbilities.live(beo2) + " aura=" + (beo2 == null ? 0.0f : DfMasteryAbilities.nearbyAura(beo2, 7, l)));
        }
        if (gcu4 instanceof beo && DfMasteryAbilities.monster(gcu2)) {
            beo2 = (beo)((Object)gcu4);
            if (!DfMasteryAbilities.live(beo2) || DfTalismanCombat.suppressed(beo2)) {
                return f;
            }
            int n2 = DfSlayerTrials.active(beo2);
            int n3 = DfSlayerTrials.level(beo2, n2);
            boolean bl = hsj.bvK().isDescendant(gsx2.IY, arc.aRQ);
            boolean bl2 = DfMasteryAbilities.rangedHit(gsx2);
            State state = DfMasteryAbilities.state(beo2);
            if (bl) {
                f *= 1.0f + DfMasteryAbilities.nearbyAura(beo2, 2, l);
                if (n2 == 1 && DfMasteryAbilities.weapon(beo2, 1)) {
                    float f2 = DfMasteryAbilities.maxHealth(gcu2);
                    if (n3 >= 4 && f2 > 0.0f) {
                        f *= 1.0f + DfMasteryRules.onslaught(gcu2.aup().q(352) / f2, DfMasteryAbilities.rank(beo2, 1, 1));
                    }
                    if (n3 >= 8 && state != null && DfMasteryAbilities.skill(gsx2, "s_Whirlwind Attack")) {
                        state.recentAttackers.values().removeIf(l2 -> l - l2 > 5000L);
                        f *= 1.0f + 0.08f * (float)Math.min(2 + DfMasteryAbilities.rank(beo2, 1, 3), state.recentAttackers.size());
                    }
                    float f3 = DfMasteryRules.FRENZY_HEAL[DfMasteryAbilities.rank(beo2, 1, 0)];
                    if (n3 >= 6 && DfMasteryAbilities.skill(gsx2, "s_Power Attack")) {
                        f3 += DfMasteryRules.BLOODTHIRST[DfMasteryAbilities.rank(beo2, 1, 2)];
                    }
                    float f4 = Math.min(-f, gcu2.aup().q(352)) * f3 * DfMasteryAbilities.missingHealth(beo2);
                    DfMasteryAbilities.gain(beo2, 352, f4);
                    if (f4 > 0.0f && state != null && l >= state.nextMeleeFx) {
                        state.nextMeleeFx = l + 800L;
                        DfMasteryAbilities.visual(beo2, 6, (gcu)((Object)beo2), DfMasteryAbilities.position(beo2));
                    }
                }
                if (state != null && n2 == 2 && DfMasteryAbilities.weapon(beo2, 2)) {
                    boolean bl3;
                    SFGUID sFGUID = gcu2.getGUID();
                    Wound wound = state.wounds.get(sFGUID);
                    boolean bl4 = gsx2.bjk() == SFSkillConstants.HitLocationTypes.HIT_IN_THE_BACK;
                    boolean bl5 = DfParryDisable.isDisablingBlow(gsx2.IY);
                    boolean bl6 = bl3 = wound != null && wound.opening > l;
                    if (bl3 && !bl4) {
                        f *= 1.4f;
                    }
                    if (n3 >= 6) {
                        if (!gcu2.getGUID().equals((Object)state.knifeTarget) || l - state.lastKnife > 6000L) {
                            state.knifeHits = 0;
                        }
                        f *= 1.0f + Math.min(DfMasteryRules.MOMENTUM[DfMasteryAbilities.rank(beo2, 2, 2)], 0.02f * (float)state.knifeHits);
                        state.knifeHits = Math.min(15, state.knifeHits + 1);
                        state.lastKnife = l;
                        state.knifeTarget = sFGUID;
                    }
                    if (gcu2.isServerObject() && (bl5 || n3 >= 4 && (bl4 || bl3))) {
                        if (wound == null && state.wounds.size() < 32) {
                            wound = new Wound((cgv)gcu2, l);
                            state.wounds.put(sFGUID, wound);
                        }
                        if (wound != null) {
                            if (bl5) {
                                wound.opening = l + 4000L;
                                if (gcu2.bu() != null) {
                                    DfMasteryAbilities.visual(beo2, 7, gcu2, gcu2.bu().getPosition());
                                }
                            }
                            if (n3 >= 8 && (bl4 || bl3) && wound.stacks >= 10 && DfMasteryAbilities.skill(gsx2, "s_Power Attack") && wound.ruptures <= DfMasteryAbilities.rank(beo2, 2, 3)) {
                                ++wound.ruptures;
                                wound.ruptureDamage += -f * 0.06f * (float)wound.stacks;
                                wound.ruptureEnd = l + 120000L;
                                wound.stacks = 0;
                            } else {
                                wound.stacks = Math.min(10, wound.stacks + (bl5 ? 1 + DfMasteryAbilities.rank(beo2, 2, 0) : 1));
                            }
                            wound.expiry = l + 10000L;
                            wound.hit = -f;
                            wound.skill = gsx2.IY;
                            wound.effect = gsx2.EffectType;
                        }
                    }
                }
                if (n2 == 3 && n3 >= 6 && DfMasteryAbilities.weapon(beo2, 3) && DfParryDisable.isDisablingBlow(gsx2.IY)) {
                    f -= 30.0f + 7.5f * (float)DfMasteryAbilities.rank(beo2, 3, 2);
                    if (gcu2.bu() != null) {
                        DfMasteryAbilities.visual(beo2, 8, gcu2, gcu2.bu().getPosition());
                    }
                }
            }
            if (bl2) {
                boolean bl7 = false;
                boolean bl8 = false;
                if (state != null && n2 == 7 && DfMasteryAbilities.weapon(beo2, 7)) {
                    int n4;
                    if (l - state.lastArrow > 6000L) {
                        state.arrows = 0;
                        state.drawStacks = 0;
                    }
                    boolean bl9 = bl7 = ++state.arrows >= (n4 = 9 - DfMasteryAbilities.rank(beo2, 7, 0));
                    if (bl7) {
                        state.arrows = 0;
                    }
                    if (n3 >= 4) {
                        state.drawStacks = Math.min(10, state.drawStacks + 1);
                    }
                    state.lastArrow = l;
                    bl8 = state.capPath == 7 && state.capEnd > l;
                }
                f = DfMasteryAbilities.rangedDamage(f, DfMasteryAbilities.nearbyAura(beo2, 7, l), bl7, bl8);
            }
        } else if (gcu2 instanceof beo && DfMasteryAbilities.monster(gcu4)) {
            beo2 = (beo)((Object)gcu2);
            if (!DfMasteryAbilities.live(beo2) || DfTalismanCombat.suppressed(beo2)) {
                return f;
            }
            int n5 = DfSlayerTrials.active(beo2);
            State state = DfMasteryAbilities.state(beo2);
            if ((DfMasteryAbilities.rangedHit(gsx2) || hsj.bvK().isDescendant(gsx2.IY, arc.aSL)) && DfMasteryAbilities.sanctuary(beo2, l) > 0L) {
                DfMasteryAbilities.visual(beo2, 9, (gcu)((Object)beo2), DfMasteryAbilities.position(beo2));
                return 0.0f;
            }
            if (state != null && n5 == 1) {
                state.recentAttackers.values().removeIf(l2 -> l - l2 > 5000L);
                if (state.recentAttackers.size() < 32) {
                    state.recentAttackers.put(gcu4.getGUID(), l);
                }
            }
            if (state != null && n5 == 3 && DfMasteryAbilities.weapon(beo2, 3) && beo2.aty().Gq(arc.aST) && gsx2.bjk() != SFSkillConstants.HitLocationTypes.HIT_IN_THE_BACK) {
                int n6;
                int n7 = DfSlayerTrials.level(beo2, 3);
                if (n7 >= 8 && gcu4.isServerObject() && (n6 = hsj.bvG().getType("Arrow Damage")) > 0) {
                    DfMasteryAbilities.secondaryDamage(beo2, (cgv)gcu4, gsx2.IY, n6, Math.min((float)(6 + 3 * DfMasteryAbilities.rank(beo2, 3, 3)), DfMasteryAbilities.maxHealth(gcu4) * 0.1f));
                }
                if (n7 >= 4 && l >= state.nextAegis && hsj.bvK().isDescendant(gsx2.IY, arc.aSL)) {
                    state.nextAegis = l + 1000L * (long)(20 - 2 * DfMasteryAbilities.rank(beo2, 3, 1));
                    DfMasteryAbilities.visual(beo2, 3, (gcu)((Object)beo2), DfMasteryAbilities.position(beo2));
                    return 0.0f;
                }
            }
            f *= 1.0f - DfMasteryAbilities.nearbyAura(beo2, 3, l);
            if (state != null && state.capPath == n5 && state.capEnd > l && DfMasteryAbilities.weapon(beo2, n5)) {
                if (n5 == 1) {
                    return Math.min(0.0f, Math.max(f, 1.0f - gcu2.aup().q(352)));
                }
                if (n5 == 3) {
                    return f * (1.0f - DfMasteryRules.LINE[state.capRank]);
                }
            }
        }
        return f;
    }

    private DfMasteryAbilities() {
    }

    static /* synthetic */ Skill[] access$000() {
        return SKILLS;
    }

    static {
        breaches = new WeakHashMap<gcu, Map<String, Float>>();
        breachExpiry = new WeakHashMap<gcu, Map<String, Long>>();
    }

    static enum Skill {
        PROVOKE(2, 3, 1, "Provoke"),
        LINE(4, 3, 10, "Unbroken Line"),
        VANGUARD(6, 3, 2, "Vanguard Aura"),
        HARVEST(8, 2, 10, "Red Harvest"),
        CUTTHROAT(10, 2, 2, "Cutthroat Aura"),
        DEADEYE(14, 7, 2, "Deadeye Aura"),
        VOLLEY(16, 7, 10, "Phantom Quiver"),
        SANCTUARY(19, 5, 10, "Sanctuary"),
        ORACLE(22, 5, 2, "Oracle Aura"),
        WARD(38, 5, 8, "Healing Ward"),
        ENRAGE(40, 1, 10, "Enrage"),
        BERSERKER(42, 1, 2, "Berserker Aura");

        final int id;
        final int path;
        final int level;
        final String title;

        private Skill(int n2, int n3, int n4, String string2) {
            this.id = 910000000 + n2;
            this.path = n3;
            this.level = n4;
            this.title = string2;
        }

        boolean aura() {
            return this.level == 2;
        }

        int cost() {
            return this.aura() || this.level == 10 ? 20 : 0;
        }

        long cooldown() {
            return this.aura() ? 0L : (this == WARD ? 20000L : (this == PROVOKE ? 15000L : 180000L));
        }

        static Skill find(int n) {
            switch (n) {
                case 910000002: {
                    return PROVOKE;
                }
                case 910000004: {
                    return LINE;
                }
                case 910000006: {
                    return VANGUARD;
                }
                case 910000008: {
                    return HARVEST;
                }
                case 910000010: {
                    return CUTTHROAT;
                }
                case 910000014: {
                    return DEADEYE;
                }
                case 910000016: {
                    return VOLLEY;
                }
                case 910000019: {
                    return SANCTUARY;
                }
                case 910000022: {
                    return ORACLE;
                }
                case 910000038: {
                    return WARD;
                }
                case 910000040: {
                    return ENRAGE;
                }
                case 910000042: {
                    return BERSERKER;
                }
            }
            return null;
        }
    }

    private static final class State {
        final long[] ready = new long[DfMasteryAbilities.access$000().length];
        final int[] lastSession = new int[DfMasteryAbilities.access$000().length];
        final Map<SFGUID, Wound> wounds = new HashMap<SFGUID, Wound>();
        final Map<SFGUID, Long> recentAttackers = new HashMap<SFGUID, Long>();
        beo sessionBody;
        long seen;
        long nextUnlock;
        long auraEnd;
        long capEnd;
        long nextWard;
        long wardEnd;
        long nextShelter;
        long shelterEnd;
        long lastArrow;
        long lastKnife;
        long nextRangedReport;
        long nextRank;
        long nextAegis;
        long bindingUntil;
        long nextMeleeFx;
        int bindingSession;
        final Map<SFGUID, Long> purified = new HashMap<SFGUID, Long>();
        int auraPath;
        int auraRank;
        int capPath;
        int capRank;
        int wardRank;
        int shelterRank;
        int arrows;
        int drawStacks;
        int knifeHits;
        String sentBuffs;
        SFVector3 ward;
        SFVector3 shelter;
        SFGUID knifeTarget;

        private State() {
        }
    }

    private static final class Wound {
        final cgv target;
        int stacks;
        int effect;
        int skill;
        int ruptures;
        long expiry;
        long tick;
        long opening;
        long ruptureEnd;
        long nextFx;
        float hit;
        float ruptureDamage;

        Wound(cgv cgv2, long l) {
            this.target = cgv2;
            this.tick = l + 1000L;
        }
    }
}

