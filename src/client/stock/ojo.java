// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class ojo
extends MouseAdapter {
    final /* synthetic */ ojl bxio;

    ojo(ojl ojl2) {
        this.bxio = ojl2;
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {
        Component component = (Component)mouseEvent.getSource();
        if (mouseEvent.getModifiers() == 16) {
            if (component.equals(this.bxio.bxik.tfn())) {
                int n = this.bxio.bxik.tfl();
                nhv.aav(0, "SFMouseHandler.mousePressed()", "List Index[" + n + "] !");
                ojp ojp2 = (ojp)this.bxio.bxil.get(n);
                if (ojp2 != null) {
                    Object object = ojp2.getTextureName();
                    int n2 = ((String)object).lastIndexOf(".");
                    if (n2 == -1) {
                        object = (String)object + ".dds";
                    }
                    SFWorldbuilderGlobals.bvwp = object;
                } else {
                    nhv.aav(0, "SFMouseHandler.mousePressed()", "RegionMaterial is null.");
                }
            }
        } else {
            nhv.aav(0, "spenefett.worldbuilder.gui.component.animation.convert.SFAnimationConvertDialog", "actionPerformed() : somthing? Comp = " + String.valueOf(component));
        }
    }
}

