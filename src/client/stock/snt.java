// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.SwingUtilities;

class snt
implements Runnable {
    final /* synthetic */ File cyov;
    final /* synthetic */ File cyow;
    final /* synthetic */ String cyox;
    final /* synthetic */ snq cyoy;

    snt(snq snq2, File file, File file2, String string) {
        this.cyoy = snq2;
        this.cyov = file;
        this.cyow = file2;
        this.cyox = string;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        StringBuilder stringBuilder = new StringBuilder();
        File file = null;
        try {
            if (this.cyoy.cyoq.isSelected()) {
                file = this.cyoy.aab(stringBuilder);
            }
            this.cyoy.aaa(this.cyov, this.cyow, this.cyox, stringBuilder);
            this.cyoy.aaa(this.cyow, this.cyox, stringBuilder);
            if (file != null) {
                this.cyoy.aaa(file, stringBuilder);
            }
        }
        catch (Exception exception) {
            try {
                stringBuilder.append("Bake failed to run: ").append(exception).append('\n');
                if (file != null) {
                    this.cyoy.aaa(file, stringBuilder);
                }
            }
            catch (Throwable throwable) {
                if (file != null) {
                    this.cyoy.aaa(file, stringBuilder);
                }
                throw throwable;
            }
        }
        SwingUtilities.invokeLater(new snu(this, stringBuilder));
    }
}

