// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class obh
extends MouseAdapter {
    final /* synthetic */ obc bwok;

    obh(obc obc2) {
        this.bwok = obc2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 16 && component.equals(this.bwok.bwnz.tfn())) {
            String string = (String)this.bwok.bwnz.tfm();
            if (string == null) {
                nhv.aav(0, this.getClass().getSimpleName(), "mousePressed() : Nothing selected!");
                return;
            }
            List list = (List)SFWorldbuilderGlobals.bvxr.get(string);
            if (list != null) {
                this.bwok.bwnw.afz(list);
                ((obi)this.bwok.bwnw.getModel()).acd(0, (String)this.bwok.bwnz.tfm());
                ((obi)this.bwok.bwnw.getModel()).fireTableDataChanged();
            } else {
                nhv.aav(5, "SFMouseHandler.mousePressed()", "SetData is null!");
            }
        }
    }
}

