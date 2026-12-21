












import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

final class DfAttributesCommand {
    private DfAttributesCommand() {
    }


    static final String[] NAMES = {"Strength", "Dexterity", "Vitality", "Quickness", "Intelligence", "Wisdom", "Willpower"};
    static final int[] IDS = {208, 160, 224, 192, 176, 240, 592};
    static final int HEALTH = 352, MANA = 384, STAMINA = 400;

    static final String[] DETAILS = {
            "/attributes                      your current attribute values",
            "/attributes <value>              sets Strength, Dexterity, Vitality, Quickness, Intelligence, Wisdom and Willpower to <value>",
            "/attributes max | min            each attribute's own maximum / minimum",
            "/attributes <value> First Last   the same for another online player ",
            "/attributes show [First Last]    shows the values (of another player too)",
            "Values are clamped to each attribute's min..max. Same effect as /attribute_set <name> <value> seven times."};

    static void run(DfChatCommands.Ctx c) {
        int others = DfChatCommands.minLevel("attributes.others", DfChatCommands.GM);
        String[] a = c.args;
        boolean show = a.length == 0 || a[0].equalsIgnoreCase("show") || a[0].equalsIgnoreCase("get") || a[0].equalsIgnoreCase("list");
        String who = show ? c.rest(a.length == 0 ? 0 : 1) : c.rest(1);
        int mode = 0;
        float value = 0f;
        if (!show) {
            String v = a[0].toLowerCase();
            if (v.equals("max")) mode = 1;
            else if (v.equals("min")) mode = 2;
            else {
                try {
                    value = Float.parseFloat(v);
                } catch (NumberFormatException e) {
                    c.error("'" + a[0] + "' is not a number. Usage: /attributes <value|max|min> [First Last]   (see /gmhelp attributes)");
                    return;
                }
                if (Float.isNaN(value) || Float.isInfinite(value) || Math.abs(value) > 1000000f) {
                    c.error("The value must be an ordinary number (it is clamped to each attribute's own range), not '" + a[0] + "'.");
                    return;
                }
            }
        }
        jis target = c.pso;
        if (who.length() > 0 && !DfChatCommands.norm(who).equalsIgnoreCase(DfChatCommands.norm(c.pso.kQ()))) {
            if (c.level < others) {
                c.error("Changing or reading another player's attributes needs " + DfChatCommands.needs(others) + ".");
                return;
            }
            target = DfChatCommands.findPlayer(who);
            if (target == null) {
                c.error("No player '" + (who.length() > 40 ? who.substring(0, 40) : who) + "' is online on this server node (spell the name as First Last).");
                return;
            }
        }
        beo body = DfChatCommands.body(target);
        if (body == null || body.aup() == null) {
            c.error(target.kQ() + " is not in the world right now (no character body).");
            return;
        }
        boolean other = target != c.pso;
        String name = other ? target.kQ() : "You";
        if (show) {
            report(c, body, target.kQ(), true);
            DfChatCommands.audit("/attributes show by " + c.pso.kQ() + " (level " + c.level + ") target=" + target.kQ() + " " + dump(body));
            return;
        }
        dxl m = body.aup();
        String before = dump(body);
        java.util.LinkedHashMap<String, StringBuilder> limits = new java.util.LinkedHashMap<String, StringBuilder>();
        StringBuilder missing = new StringBuilder();
        for (int i = 0; i < IDS.length; i++) {
            efr e = m.jt(IDS[i]);
            if (e == null) {
                missing.append(missing.length() > 0 ? ", " : "").append(NAMES[i]);
                continue;
            }
            float hi = e instanceof cbw ? ((cbw) e).abn() : 0f, lo = e instanceof cbw ? ((cbw) e).abo() : 0f;
            boolean ranged = e instanceof cbw && (hi > 0f || lo > 0f);
            float v = mode == 1 ? hi : mode == 2 ? lo : value;
            if (ranged && v > hi) {
                v = hi;
                if (mode == 0) limit(limits, "max " + fmt(hi), NAMES[i]);
            } else if (ranged && v < lo) {
                v = lo;
                if (mode == 0) limit(limits, "min " + fmt(lo), NAMES[i]);
            }
            e.cL(v);
        }
        if (missing.length() > 0) c.error("These attributes do not exist on the character and were skipped: " + missing + ".");
        String after = dump(body);
        String capped = limitText(limits);
        DfChatCommands.audit("/attributes " + (mode == 1 ? "max" : mode == 2 ? "min" : fmt(value)) + " by " + c.pso.kQ() + " (level " + c.level + ", M="
                + c.pso.getGUID().getObjectSpaceGUID() + ") target=" + target.kQ() + " (M=" + target.getGUID().getObjectSpaceGUID() + ") before=[" + before + "] after=["
                + after + "]" + (capped.length() > 0 ? " clamped: " + capped : ""));
        String what = mode == 1 ? "their maximum" : mode == 2 ? "their minimum" : fmt(value);
        c.say((other ? "Attributes of " + target.kQ() : "Your attributes") + " set to " + what + (capped.length() > 0 ? " (limited: " + capped + ")" : "") + ".");
        report(c, body, target.kQ(), false);
        if (other) DfChatCommands.say(target, c.pso.kQ() + " set your attributes to " + what + ".", false);
        final DfChatCommands.Ctx cc = c;
        final beo fb = body;
        final String fn = target.kQ();
        DfChatCommands.later(1200, new DfChatCommands.Pending() {
            void run() {
                vitals(cc, fb, fn);
            }
        });
    }

    static void limit(java.util.Map<String, StringBuilder> m, String key, String name) {
        StringBuilder b = m.get(key);
        if (b == null) m.put(key, b = new StringBuilder());
        b.append(b.length() > 0 ? ", " : "").append(name);
    }


    static String limitText(java.util.Map<String, StringBuilder> m) {
        StringBuilder r = new StringBuilder();
        for (java.util.Map.Entry<String, StringBuilder> e : m.entrySet()) r.append(r.length() > 0 ? "; " : "").append(e.getValue()).append(" at ").append(e.getKey());
        return r.toString();
    }


    static void report(DfChatCommands.Ctx c, beo body, String owner, boolean header) {
        dxl m = body.aup();
        StringBuilder b = new StringBuilder(header ? "Attributes of " + owner + ": " : "Now: ");
        for (int i = 0; i < IDS.length; i++) {
            efr e = m.jt(IDS[i]);
            b.append(i > 0 ? ", " : "").append(NAMES[i]).append(' ').append(e == null ? "?" : value(e));
        }
        c.say(b.toString());
        if (header) vitals(c, body, owner);
    }

    static void vitals(DfChatCommands.Ctx c, beo body, String owner) {
        dxl m = body.aup();
        if (m == null) return;
        c.say("Health " + pair(m.jt(HEALTH)) + ", Stamina " + pair(m.jt(STAMINA)) + ", Mana " + pair(m.jt(MANA)) + (owner == null ? "" : "  (" + owner + ")"));
    }

    static String value(efr e) {
        float base = e.aBS(), eff = e.OX();
        return fmt(base) + (Math.abs(eff - base) > 0.005f ? " (" + fmt(eff) + " with bonuses)" : "");
    }

    static String pair(efr e) {
        if (e == null) return "?";
        return fmt(e.OX()) + (e instanceof cbw ? "/" + fmt(((cbw) e).abn()) : "");
    }

    static String dump(beo body) {
        dxl m = body.aup();
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < IDS.length; i++) {
            efr e = m.jt(IDS[i]);
            b.append(i > 0 ? " " : "").append(NAMES[i]).append('=').append(e == null ? "?" : fmt(e.aBS()));
        }
        return b.toString();
    }

    static String fmt(float f) {
        if (f == Math.rint(f)) return String.valueOf((long) f);
        return String.valueOf(Math.round(f * 100f) / 100f);
    }
}
