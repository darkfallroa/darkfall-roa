// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

class khd
implements ndk {
    final /* synthetic */ khb aygl;

    khd(khb khb2) {
        this.aygl = khb2;
    }

    @Override
    public void observeEvent() {
        String string;
        String string2 = string = this.aygl.ayfb == null ? "" : this.aygl.ayfb.pvj().mvl();
        if (string == null) {
            string = "";
        }
        this.aygl.ayfk = string.trim().toLowerCase(Locale.ROOT);
        this.aygl.pfd();
        this.aygl.nxh();
    }
}

