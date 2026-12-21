// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileSystemView;

public class nxo
extends FileSystemView {
    private lqo bwex = null;
    private lqo[] bwey = null;

    public nxo(nwx nwx2) {
    }

    public lqo[] aaf(lqo lqo2, boolean bl) {
        if (this.bwex != null && this.bwey != null && lqo2.equals(this.bwex)) {
            return this.bwey;
        }
        this.bwex = lqo2;
        this.bwey = lqo2.qlt();
        return this.bwey;
    }

    public boolean abo(lqo lqo2) {
        return nxo.getFileSystemView().isRoot(lqo2);
    }

    @Override
    public File createNewFolder(File file) {
        return nxo.getFileSystemView().createNewFolder(file);
    }

    public boolean abp(lqo lqo2) {
        return nxo.getFileSystemView().isHiddenFile(lqo2);
    }

    @Override
    public File[] getRoots() {
        return nxo.getFileSystemView().getRoots();
    }
}

