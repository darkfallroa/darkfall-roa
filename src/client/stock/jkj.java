// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkj
implements ndf {
    final /* synthetic */ SFManagerForCharacter aurx;

    public jkj(SFManagerForCharacter sFManagerForCharacter) {
        this.aurx = sFManagerForCharacter;
    }

    public void aad(fay fay2) {
        this.aurx.oct();
        if (this.aurx.aurm.bszv != null && this.aurx.aurm.bszw != null && (Integer)this.aurx.aurm.bszv > 0) {
            int n = (Integer)this.aurx.aurm.bszv;
            int n2 = (Integer)this.aurx.aurm.bszw / n + 1;
            this.aurx.aaa(n, n2, (String)this.aurx.aurm.bszx, SFClanRole.MEMBER);
        }
        this.aurx.odm();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aad((fay)object);
    }
}

