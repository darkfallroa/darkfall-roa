// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;

public class nms {
    public String buev = "default";
    public int Type = 0;
    public ArrayList buew = ner.rzj();
    public ArrayList buex = ner.rzj();

    public Object clone() {
        nms nms2 = new nms();
        nms2.buev = this.buev;
        nms2.Type = this.Type;
        nms2.buew.addAll(this.buew);
        for (SFSpecialEffectAudio3DAtom sFSpecialEffectAudio3DAtom : this.buex) {
            nms2.buex.add((SFSpecialEffectAudio3DAtom)sFSpecialEffectAudio3DAtom.clone());
        }
        return nms2;
    }
}

