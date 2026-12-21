// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

class gel
extends MouseAdapter {
    final /* synthetic */ dl RG;

    gel(dl dl2) {
        this.RG = dl2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 16) {
            if (component.equals(dl.b(this.RG).getList())) {
                int n2 = dl.b(this.RG).coW();
                dkh.c(0, "SFMouseHandler.mousePressed()", "List Index[" + n2 + "] !");
                gsa gsa2 = (gsa)dl.c(this.RG).get(n2);
                if (gsa2 != null) {
                    String string = gsa2.getTextureName();
                    int n3 = string.lastIndexOf(".");
                    if (n3 == -1) {
                        string = string + ".dds";
                    }
                    act.agv = string;
                } else {
                    dkh.c(0, "SFMouseHandler.mousePressed()", "RegionMaterial is null.");
                }
            }
        } else {
            dkh.c(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : somthing? Comp = " + component);
        }
    }
}

