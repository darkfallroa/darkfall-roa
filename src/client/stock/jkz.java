// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkz
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausn;

    public jkz(SFManagerForCharacter sFManagerForCharacter) {
        this.ausn = sFManagerForCharacter;
    }

    public void aaa(qen qen2) {
        this.ausn.cfri = qen2.aglz;
        if (qen2.cewj != null) {
            EnumSet<SFClanTag> enumSet = EnumSet.noneOf(SFClanTag.class);
            for (int n : qen2.cewj) {
                SFClanTag sFClanTag = SFClanTag.getValueByOrdinal(n);
                if (sFClanTag == null) continue;
                enumSet.add(sFClanTag);
            }
            this.ausn.cfrh = enumSet;
        }
        this.ausn.cfrj.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((qen)object);
    }
}

