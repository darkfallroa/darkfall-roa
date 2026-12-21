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

class ono
implements FilePane.FileChooserUIAccessor {
    final /* synthetic */ onl bxso;

    ono(onl onl2) {
        this.bxso = onl2;
    }

    @Override
    public JFileChooser getFileChooser() {
        return this.bxso.getFileChooser();
    }

    @Override
    public BasicDirectoryModel getModel() {
        return this.bxso.getModel();
    }

    @Override
    public JPanel createList() {
        return this.bxso.aaa(this.getFileChooser());
    }

    @Override
    public JPanel createDetailsView() {
        return this.bxso.aab(this.getFileChooser());
    }

    @Override
    public boolean isDirectorySelected() {
        return onl.aaa(this.bxso);
    }

    public lqo toa() {
        File file = onl.aab(this.bxso);
        if (file == null) {
            return null;
        }
        return new lqo(file.getAbsolutePath());
    }

    @Override
    public Action getChangeToParentDirectoryAction() {
        return this.bxso.getChangeToParentDirectoryAction();
    }

    @Override
    public Action getApproveSelectionAction() {
        return this.bxso.getApproveSelectionAction();
    }

    @Override
    public Action getNewFolderAction() {
        return this.bxso.getNewFolderAction();
    }

    @Override
    public MouseListener createDoubleClickListener(JList jList) {
        return new BasicFileChooserUI.DoubleClickListener(this.bxso, jList);
    }

    @Override
    public ListSelectionListener createListSelectionListener() {
        return this.bxso.createListSelectionListener(this.getFileChooser());
    }

    public boolean tob() {
        return false;
    }

    @Override
    public /* synthetic */ File getDirectory() {
        return this.toa();
    }
}

