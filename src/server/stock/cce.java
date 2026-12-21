// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import javax.swing.filechooser.FileSystemView;

public class cce
extends FileSystemView {
    private jtz dxy = null;
    private jtz[] dxz = null;
    final /* synthetic */ krn aOg;

    public cce(krn krn2) {
        this.aOg = krn2;
    }

    public jtz[] b(jtz jtz2, boolean bl2) {
        if (this.dxy != null && this.dxz != null && jtz2.equals(this.dxy)) {
            return this.dxz;
        }
        this.dxy = jtz2;
        this.dxz = jtz2.bUB();
        return this.dxz;
    }

    public boolean A(jtz jtz2) {
        return cce.getFileSystemView().isRoot(jtz2);
    }

    @Override
    public File createNewFolder(File file) {
        return cce.getFileSystemView().createNewFolder(file);
    }

    public boolean B(jtz jtz2) {
        return cce.getFileSystemView().isHiddenFile(jtz2);
    }

    @Override
    public File[] getRoots() {
        return cce.getFileSystemView().getRoots();
    }
}

