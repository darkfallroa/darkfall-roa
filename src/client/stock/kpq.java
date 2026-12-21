// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;

class kpq
implements ndk {
    final /* synthetic */ kph azoo;
    final /* synthetic */ SFGlyphRule azop;
    final /* synthetic */ kpn azoq;

    kpq(kpn kpn2, kph kph2, SFGlyphRule sFGlyphRule) {
        this.azoq = kpn2;
        this.azoo = kph2;
        this.azop = sFGlyphRule;
    }

    @Override
    public void observeEvent() {
        this.azoq.aad(this.azop);
    }
}

