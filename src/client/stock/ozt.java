// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import javax.swing.AbstractListModel;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

class ozt
extends AbstractListModel {
    final /* synthetic */ ozk bzgs;

    ozt(ozk ozk2) {
        this.bzgs = ozk2;
    }

    @Override
    public Object getElementAt(int n) {
        return SFSpecialEffectConstants.cch((Integer)this.bzgs.bzgb.get(n)) + "*";
    }

    @Override
    public int getSize() {
        return this.bzgs.bzgb.size();
    }
}

