// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jkx
implements ndf {
    final /* synthetic */ SFManagerForCharacter ausl;

    public jkx(SFManagerForCharacter sFManagerForCharacter) {
        this.ausl = sFManagerForCharacter;
    }

    public void aaa(kne kne2) {
        nhv.aav(0, "SFManagerForCharacter", "HandlerForClanMemberNoteResponse.consume() PlayerGUID=" + String.valueOf(kne2.dqd) + " ClanOperationsResult=" + kne2.aglz + " NoteLength=" + (kne2.bvqm == null ? -1 : kne2.bvqm.length()));
        this.ausl.cfqx = kne2.dqd;
        this.ausl.cfqy = kne2.bvqm;
        this.ausl.cfqz.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((kne)object);
    }
}

