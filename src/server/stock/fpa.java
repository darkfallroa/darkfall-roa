// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.MouseListener;
import java.io.File;
import javax.swing.Action;
import javax.swing.JFileChooser;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.event.ListSelectionListener;
import javax.swing.plaf.basic.BasicDirectoryModel;
import javax.swing.plaf.basic.BasicFileChooserUI;
import sun.swing.FilePane;

class fpa
implements FilePane.FileChooserUIAccessor {
    final /* synthetic */ bil enY;

    private fpa(bil bil2) {
        this.enY = bil2;
    }

    @Override
    public JFileChooser getFileChooser() {
        return this.enY.getFileChooser();
    }

    @Override
    public BasicDirectoryModel getModel() {
        return this.enY.getModel();
    }

    @Override
    public JPanel createList() {
        return this.enY.createList(this.getFileChooser());
    }

    @Override
    public JPanel createDetailsView() {
        return this.enY.createDetailsView(this.getFileChooser());
    }

    @Override
    public boolean isDirectorySelected() {
        return bil.a(this.enY);
    }

    public jtz aSt() {
        File file = bil.b(this.enY);
        if (file == null) {
            return null;
        }
        return new jtz(file.getAbsolutePath());
    }

    @Override
    public Action getChangeToParentDirectoryAction() {
        return this.enY.getChangeToParentDirectoryAction();
    }

    @Override
    public Action getApproveSelectionAction() {
        return this.enY.getApproveSelectionAction();
    }

    @Override
    public Action getNewFolderAction() {
        return this.enY.getNewFolderAction();
    }

    @Override
    public MouseListener createDoubleClickListener(JList jList) {
        return new BasicFileChooserUI.DoubleClickListener(this.enY, jList);
    }

    @Override
    public ListSelectionListener createListSelectionListener() {
        return this.enY.createListSelectionListener(this.getFileChooser());
    }

    public boolean usesShellFolder() {
        return false;
    }

    /* synthetic */ fpa(bil bil2, dci dci2) {
        this(bil2);
    }
}

