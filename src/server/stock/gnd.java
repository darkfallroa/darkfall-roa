// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;

public class gnd {
    public String huq = "default";
    public int Type = 0;
    public ArrayList hur = kvs.cgy();
    public ArrayList hus = kvs.cgy();

    public Object clone() {
        gnd gnd2 = new gnd();
        gnd2.huq = this.huq;
        gnd2.Type = this.Type;
        gnd2.hur.addAll(this.hur);
        for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : this.hus) {
            gnd2.hus.add((SFSpecialEffectAudio3DAtom)sFSpecialEffectAudio3DAtom.clone());
        }
        return gnd2;
    }
}

