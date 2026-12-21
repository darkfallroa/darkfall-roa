// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

public class jlh
implements ndf {
    static final /* synthetic */ boolean ausv;
    final /* synthetic */ SFManagerForCharacter ausw;

    public jlh(SFManagerForCharacter sFManagerForCharacter) {
        this.ausw = sFManagerForCharacter;
    }

    public void aab(fjg fjg2) {
        if (!ausv && fjg2.ahna == null) {
            throw new AssertionError();
        }
        if (this.ausw.auqq != null && this.ausw.auqq.aogf != null && this.ausw.auqq.aogf.aac(fjg2)) {
            return;
        }
        this.ausw.auqn = fjg2.ahna;
        this.ausw.auni.say();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fjg)object);
    }

    static {
        ausv = !SFManagerForCharacter.class.desiredAssertionStatus();
    }
}

