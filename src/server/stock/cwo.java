// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class cwo
extends KeyAdapter {
    final /* synthetic */ frh aNM;

    cwo(frh frh2) {
        this.aNM = frh2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n2 = keyEvent.getKeyCode();
        switch (n2) {
            case 66: {
                if (!keyEvent.isControlDown()) break;
                frh.c(this.aNM);
                break;
            }
            case 83: {
                if (!keyEvent.isControlDown()) break;
                this.aNM.aVB();
                break;
            }
            case 85: {
                if (!keyEvent.isControlDown()) break;
                frh.d(this.aNM);
                break;
            }
            case 9: {
                frh.e(this.aNM);
                break;
            }
            case 36: {
                frh.f(this.aNM);
                break;
            }
            case 90: {
                if (!keyEvent.isControlDown()) break;
                this.aNM.undo();
                break;
            }
            case 89: {
                if (!keyEvent.isControlDown()) break;
                this.aNM.redo();
                break;
            }
            case 32: {
                if (!keyEvent.isControlDown()) break;
                frh.g(this.aNM);
                break;
            }
            case 123: {
                for (Component component : frh.h(this.aNM).getComponents()) {
                    if (!(component instanceof jah)) continue;
                    jah jah2 = (jah)component;
                    jah2.bNu();
                }
                break;
            }
            case 69: {
                if (!keyEvent.isControlDown()) break;
                frh.i(this.aNM);
                break;
            }
            case 70: {
                if (keyEvent.isControlDown() && keyEvent.isShiftDown()) {
                    this.aNM.aVE();
                    break;
                }
                if (!keyEvent.isControlDown()) break;
                this.aNM.aVG();
                break;
            }
            case 77: {
                if (!keyEvent.isControlDown()) break;
                frh.j(this.aNM);
                break;
            }
            case 87: {
                if (!keyEvent.isControlDown()) break;
                this.aNM.aVF();
                break;
            }
        }
        if (act.agq == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            bnn bnn2 = bnn.Tr();
            if (n2 == 83) {
                bnn2.iG(2);
            } else if (n2 == 65) {
                bnn2.iG(0);
            } else if (n2 == 70) {
                bnn2.iG(1);
            } else if (n2 == 77) {
                bnn2.iG(3);
            } else if (n2 == 68) {
                bnn2.iG(4);
            } else if (n2 == 85) {
                bnn2.iG(5);
            } else if (n2 == 87) {
                bnn2.TB();
            }
        }
    }
}

