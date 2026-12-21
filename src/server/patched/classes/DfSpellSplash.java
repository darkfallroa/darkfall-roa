// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfSpellSplash {
    static final Set<String> SPELLS = new HashSet<String>(Arrays.asList("s_Acid Arrow", "s_Ball Lightning", "s_Blast", "s_Blizzard", "s_Corrosive Blast", "s_Cursed Bolt", "s_Disintegrate", "s_Eldritch Sphere", "s_Exploding Charge", "s_Fireball", "s_Firebolt", "s_Icicle", "s_Impulse", "s_Inferno", "s_Lightning Strike", "s_Magma Storm", "s_Mana Missile", "s_Meteor Strike", "s_Missile Fury", "s_Needles", "s_Rend", "s_Sacred Missile", "s_Shards", "s_Unholy Flames", "s_Venom", "s_Virtuous Wrath"));

    static float falloff(float f, float f2, float f3, boolean bl) {
        if (bl || !Float.isFinite(f2) || f2 <= 0.0f || !Float.isFinite(f3) || f3 < 0.0f) {
            return f;
        }
        float f4 = 0.5f - 0.25f * Math.min(1.0f, f3 / f2);
        return Math.min(f, f4);
    }

    public static float scale(float f, jic jic2, SFGUID sFGUID, SFVector3 sFVector3) {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile")) || jic2 == null || sFGUID == null || sFVector3 == null || jic2.Position == null || !lft.Kn(jic2.NG) || sFGUID.equals((Object)jic2.IU) || !SPELLS.contains(hsj.bvK().getName(jic2.IY))) {
            return f;
        }
        String string = hsj.bvG().getName(jic2.EffectType);
        if (string == null || !string.endsWith(" Damage")) {
            return f;
        }
        return DfSpellSplash.falloff(f, jic2.Radius, SFVector3.distance((SFVector3)jic2.Position, (SFVector3)sFVector3), false);
    }

    private DfSpellSplash() {
    }
}

