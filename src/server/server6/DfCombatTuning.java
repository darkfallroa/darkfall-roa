


































public final class DfCombatTuning {
    public static final boolean SPELL_FIZZLE = Boolean.parseBoolean(System.getProperty("dfhost.combat.spellFizzle", "false"));
    public static final double PAPERDOLL_LOCK_S = clampMs("dfhost.combat.paperdollLockMs", 100, 0, 500) / 1000.0;
    public static final float SPELL_CAST_S = clampMs("dfhost.combat.spellCastMs", 200, 50, 750) / 1000f;
    public static final boolean REFUSAL_NOTICE = Boolean.parseBoolean(System.getProperty("dfhost.combat.refusalNotice", "true"));
    public static final boolean LOG = Boolean.getBoolean("dfhost.combat.log");
    private static final java.util.Map<String, Long> lastNotice = new java.util.HashMap<String, Long>();
    private static int refusals;
    private static int checks;

    private DfCombatTuning() {
    }

    private static int clampMs(String key, int def, int lo, int hi) {
        int v = def;
        try {
            v = Integer.parseInt(System.getProperty(key, String.valueOf(def)).trim());
        } catch (NumberFormatException e) {
            v = def;
        }
        return Math.max(lo, Math.min(hi, v));
    }


    public static boolean spellCheck(String skill, float chance, boolean rolled) {
        boolean result = SPELL_FIZZLE ? rolled : true;
        if (LOG) {
            log("spell check #" + (++checks) + " " + skill + " chance=" + chance + " roll=" + (rolled ? "pass" : "FIZZLE")
                    + " -> " + (result ? "cast" : "fizzled") + (SPELL_FIZZLE ? "" : " (fizzle off)"));
        }
        return result;
    }


    public static float spellCastSeconds(kor k) {
        try {
            if (k != null && k.aty() != null && k.aty().bWI() instanceof beo) {



                if (k instanceof loa) {
                    hda h = ((loa) k).k(spenefett.gamelogic.framework.object.skill.SFSkillConstants$SkillPartTypes.SKILLPART_ATTACK);
                    if (h instanceof bdk && !((bdk) h).JG()) return 0.75f;
                }
                return SPELL_CAST_S;
            }
        } catch (Throwable t) {

        }
        return 0.75f;
    }

    public static final boolean JUMP_WHILE_CASTING = Boolean.parseBoolean(System.getProperty("dfhost.combat.jumpWhileCasting", "true"));




    public static boolean blocks(hcm h, int n, kcf k) {
        if (JUMP_WHILE_CASTING && jumpFree(h, n)) return false;
        return h.a(n, k);
    }

    static boolean jumpFree(hcm h, int n) {
        try {
            if (n <= 0 || n != arc.aQQ) return false;
            spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes t = h.hTj;
            if (t != spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_EXCEPT_MOVEMENT_SKILLS
                    && t != spenefett.gamelogic.framework.object.skill.SFSkillConstants$BlockingTypes.BLOCK_ALL_SKILLS_AND_ROTATION_EXCEPT_MOVEMENT_SKILLS) return false;
            return arc.fg(h.SkillType);
        } catch (Throwable e) {
            return false;
        }
    }


    public static void skillRefused(exv d, spenefett.gamelogic.message.SFMessageBase ikw, kcf k, cgs c) {
        d.w(ikw);
        try {
            if (!REFUSAL_NOTICE || k == null || c == null || k.kiY == null || k.kiY.KL() || !(k.kiY instanceof beo)) return;
            loa skill = k.Go(c.SkillType);


            if ("roa64".equals(System.getProperty("dfhost.clientProfile"))
                    && skill != null && skill.coc() && arc.fj(c.SkillType)) return;
            String name = skill != null ? skill.cdz() : "?";
            String key = String.valueOf(k.kiY.getGUID()) + "/" + c.SkillType;
            long now = System.currentTimeMillis();
            Long last = lastNotice.get(key);
            if (LOG) log("skill start refused #" + (++refusals) + " " + name + " hQ=" + c.hQ + (last != null && now - last < 1500 ? " (notice suppressed)" : ""));
            if (last != null && now - last < 1500) return;
            if (lastNotice.size() > 5000) lastNotice.clear();
            lastNotice.put(key, now);
            k.d(spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType.NOTIFICATION_SKILL_NOT_STARTED, new hbe[] {new lns(name)});
        } catch (Throwable t) {
            log("refusal notice failed: " + t);
        }
    }

    public static void log(String s) {
        dkh.c(3, "DfCombatTuning", s);
    }

    static {
        dkh.c(3, "DfCombatTuning", "combat tuning: spellFizzle=" + SPELL_FIZZLE + " paperdollLock=" + (int) Math.round(PAPERDOLL_LOCK_S * 1000) + " ms"
                + " spellCast=" + Math.round(SPELL_CAST_S * 1000) + " ms (players) refusalNotice=" + REFUSAL_NOTICE + " jumpWhileCasting=" + JUMP_WHILE_CASTING);
    }
}
