import java.util.Locale;

final class LocalSpellMissiles {
    LocalSpellMissiles() {
    }

    static int type(String string) {
        if (string == null) {
            return 0;
        }
        return switch (string.toLowerCase(Locale.ROOT)) {
            case "s_acid arrow" -> 16;
            case "s_antitank spell" -> 89;
            case "s_ball lightning" -> 26;
            case "s_begone" -> 6;
            case "s_blast" -> 5;
            case "s_blizzard" -> 31;
            case "s_bludgeoning weakness" -> 56;
            case "s_burden" -> 32;
            case "s_confusion" -> 34;
            case "s_corrosive blast" -> 53;
            case "s_cursed bolt" -> 57;
            case "s_delayed shot" -> 65;
            case "s_desecration" -> 58;
            case "s_disease" -> 39;
            case "s_disintegrate" -> 16;
            case "s_dragon acid blast" -> 29;
            case "s_dragon cold blast" -> 29;
            case "s_dragon fire blast" -> 87;
            case "s_dragon lightning blast" -> 29;
            case "s_eldritch sphere" -> 88;
            case "s_elemental weakness" -> 25;
            case "s_evil eye" -> 59;
            case "s_exhaust" -> 40;
            case "s_exploding charge" -> 7;
            case "s_eye rot" -> 67;
            case "s_fireball" -> 2;
            case "s_firebolt" -> 8;
            case "s_flesh curse" -> 35;
            case "s_frailty" -> 36;
            case "s_guiding wind" -> 49;
            case "s_holy weakness" -> 51;
            case "s_icicle" -> 9;
            case "s_impulse" -> 4;
            case "s_inferno" -> 29;
            case "s_lightning strike" -> 50;
            case "s_lightning weakness" -> 25;
            case "s_magma storm" -> 30;
            case "s_mana drain" -> 69;
            case "s_mana missile" -> 3;
            case "s_mental weakness" -> 60;
            case "s_meteor strike" -> 68;
            case "s_missile fury" -> 37;
            case "s_needles" -> 41;
            case "s_ominous drain" -> 46;
            case "s_palsy" -> 42;
            case "s_pestilence" -> 43;
            case "s_physical weakness" -> 56;
            case "s_piercing weakness" -> 61;
            case "s_rend" -> 38;
            case "s_sacred missile" -> 15;
            case "s_shards" -> 18;
            case "s_slashing weakness" -> 62;
            case "s_slow" -> 64;
            case "s_sluggish" -> 44;
            case "s_spell curse" -> 11;
            case "s_stupidity" -> 45;
            case "s_tarnish" -> 55;
            case "s_tongue rot" -> 12;
            case "s_undeath" -> 63;
            case "s_unholy flames" -> 13;
            case "s_venom" -> 17;
            case "s_weakening blaze" -> 28;
            case "s_weakening chill" -> 66;
            default -> 0;
        };
    }

    static boolean bolt(int n) {
        return switch (n) {
            case 2, 3, 5, 7, 8, 9, 11, 12, 13, 15, 16, 17, 18, 25, 26, 28, 29, 30, 31, 32, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 49, 50, 51, 53, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 87, 88, 89 -> true;
            default -> false;
        };
    }

    static float speed(int n, float f) {
        return switch (n) {
            case 7 -> 55.0f;
            case 9 -> 60.0f;
            case 18 -> 60.0f;
            case 26 -> 50.0f;
            case 31 -> 40.0f;
            case 50 -> 50.0f;
            case 68 -> 70.0f;
            default -> f;
        };
    }

    static float range(int n, float f) {
        return switch (n) {
            case 29 -> 100.0f;
            default -> f;
        };
    }
}
