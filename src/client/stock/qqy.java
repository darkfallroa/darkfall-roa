// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;

class qqy
implements ndk {
    final /* synthetic */ qqv chft;

    qqy(qqv qqv2) {
        this.chft = qqv2;
    }

    @Override
    public final void observeEvent() {
        if (this.chft.chff.isEmpty()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        int n = this.chft.chff.size();
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append('\n');
            }
            stringBuilder.append((String)this.chft.chff.get(i));
        }
        try {
            Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
            clipboard.setContents(new StringSelection(stringBuilder.toString()), null);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

