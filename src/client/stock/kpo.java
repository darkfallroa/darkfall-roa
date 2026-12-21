// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;

class kpo
implements ndk {
    final /* synthetic */ kph azoi;
    final /* synthetic */ SFGlyphRule azoj;
    final /* synthetic */ kpn azok;

    kpo(kpn kpn2, kph kph2, SFGlyphRule sFGlyphRule) {
        this.azok = kpn2;
        this.azoi = kph2;
        this.azoj = sFGlyphRule;
    }

    @Override
    public void observeEvent() {
        this.azok.aac(this.azoj);
    }
}

