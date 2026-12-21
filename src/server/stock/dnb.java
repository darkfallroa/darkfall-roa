// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.util.SFGUICursor;
import spenefett.hid.gui.util.SFGUIHorizontalAlignment;
import spenefett.hid.gui.util.SFGUISpriteSizeMode;
import spenefett.hid.gui.util.SFGUIVerticalAlignment;
import spenefett.util.SFGameTime;

public class dnb
extends hog
implements lct {
    bpp ewD;
    jeb ewE;
    jeb ewF;
    kzi ewG;
    jti ewH;
    int ewI = -1;
    double ewJ = 0.0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.ewH != null) {
            this.ewE.b(this.ewH);
            this.ewH = null;
        }
    }

    @Override
    public void initialize() {
        this.ewD = new bpp();
        this.ewD.d(0.0f, 0.0f, 800.0f, 800.0f);
        this.LO.bjG().b(this.ewD);
        this.ewE = new jeb();
        this.ewE.setTexture("gui/main_menu/mainmenu_background.dds");
        this.ewE.d(10.0f, 10.0f, 400.0f, 400.0f);
        this.ewE.a(SFGUISpriteSizeMode.AUTOSIZE);
        this.ewE.a(SFGUIVerticalAlignment.VERTICAL_CENTRE);
        this.ewE.a(SFGUIHorizontalAlignment.HORIZONTAL_CENTRE);
        this.ewE.a(SFGUICursor.HAND);
        this.ewD.b(this.ewE);
    }
}

