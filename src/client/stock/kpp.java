// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.glyph.SFGlyphRule;

class kpp
implements ndk {
    final /* synthetic */ kph azol;
    final /* synthetic */ SFGlyphRule azom;
    final /* synthetic */ kpn azon;

    kpp(kpn kpn2, kph kph2, SFGlyphRule sFGlyphRule) {
        this.azon = kpn2;
        this.azol = kph2;
        this.azom = sFGlyphRule;
    }

    @Override
    public void observeEvent() {
        this.azon.aab(this.azom);
    }
}

