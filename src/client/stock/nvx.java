// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderGlobals$WorldbuilderModes;

class nvx
extends KeyAdapter {
    final /* synthetic */ nvt bwbg;

    nvx(nvt nvt2) {
        this.bwbg = nvt2;
    }

    @Override
    public void keyPressed(KeyEvent keyEvent) {
        int n = keyEvent.getKeyCode();
        switch (n) {
            case 66: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tei();
                break;
            }
            case 83: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tds();
                break;
            }
            case 85: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.teh();
                break;
            }
            case 9: {
                this.bwbg.syw();
                break;
            }
            case 36: {
                this.bwbg.syy();
                break;
            }
            case 90: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tee();
                break;
            }
            case 89: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tef();
                break;
            }
            case 32: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.syz();
                break;
            }
            case 123: {
                for (Component component : this.bwbg.bvzi.getComponents()) {
                    if (!(component instanceof ozk)) continue;
                    ozk ozk2 = (ozk)component;
                    ozk2.tvq();
                }
                break;
            }
            case 69: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.syx();
                break;
            }
            case 70: {
                if (keyEvent.isControlDown() && keyEvent.isShiftDown()) {
                    this.bwbg.tdw();
                    break;
                }
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tdy();
                break;
            }
            case 77: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.teg();
                break;
            }
            case 87: {
                if (!keyEvent.isControlDown()) break;
                this.bwbg.tdx();
                break;
            }
        }
        if (SFWorldbuilderGlobals.bvwl == SFWorldbuilderGlobals$WorldbuilderModes.TERRAIN_EDIT_MESH) {
            ovg ovg2 = ovg.tsg();
            if (n == 83) {
                ovg2.edc(2);
            } else if (n == 65) {
                ovg2.edc(0);
            } else if (n == 70) {
                ovg2.edc(1);
            } else if (n == 77) {
                ovg2.edc(3);
            } else if (n == 68) {
                ovg2.edc(4);
            } else if (n == 85) {
                ovg2.edc(5);
            } else if (n == 87) {
                ovg2.trz();
            }
        }
    }
}

