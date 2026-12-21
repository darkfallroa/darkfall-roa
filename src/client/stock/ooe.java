// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import javax.swing.JDesktopPane;
import javax.swing.filechooser.FileFilter;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class ooe
extends nzd {
    private nwx bxul = null;
    private Dimension bwny = new Dimension(550, 350);
    private nvt bwdk = null;

    public ooe(JDesktopPane jDesktopPane, String string, int n) {
        this(jDesktopPane, string, true, n);
    }

    public ooe(JDesktopPane jDesktopPane, String string) {
        this(jDesktopPane, string, true, 5);
    }

    public ooe(JDesktopPane jDesktopPane, String string, boolean bl, int n) {
        super(false);
        FileFilter[] fileFilterArray = null;
        if (bl) {
            fileFilterArray = new FileFilter[]{new oof(this)};
        }
        if (string == null) {
            string = SFWorldbuilderGlobals.bvyd == null ? System.getProperty("user.dir") : SFWorldbuilderGlobals.bvyd.getAbsolutePath();
            nhv.aav(0, this.getClass().getSimpleName(), "SFExplorerDialog() : BasePath was null. Now set to = " + string);
        }
        this.aaa(jDesktopPane, string, fileFilterArray, false, n);
    }

    public ooe(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray) {
        super(false);
        this.aaa(jDesktopPane, string, fileFilterArray, false, 5);
    }

    public ooe(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray, boolean bl) {
        super(false);
        this.aaa(jDesktopPane, string, fileFilterArray, bl, 5);
    }

    private void aaa(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray, boolean bl, int n) {
        this.setClosable(true);
        try {
            this.bxul = new nwx(string, true, n);
            this.bxul.setFileSelectionMode(0);
            this.bxul.setControlButtonsAreShown(false);
            if (bl) {
                this.bxul.setMultiSelectionEnabled(true);
            }
            if (fileFilterArray != null) {
                for (int i = 0; i < fileFilterArray.length; ++i) {
                    this.bxul.addChoosableFileFilter(fileFilterArray[i]);
                }
            }
            this.setSize(this.bwny);
            this.setMinimumSize(this.bwny);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + String.valueOf(exception));
            this.dispose();
            return;
        }
        this.setTitle("File Explorer");
        this.bwhv.add(this.bxul);
    }

    public void aaa(nxt nxt2) {
        if (this.bxul != null) {
            this.bxul.aaa(nxt2);
        } else {
            nhv.aav(5, this.getClass().getName(), "setWBDesktop() : myFileDialog is null!");
            assert (false);
        }
    }

    public nwx too() {
        return this.bxul;
    }

    public String rsq() {
        return this.bxul.tfb().getAbsolutePath();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
        if (this.bxul != null) {
            this.bxul.aaa(this.bwdk);
        }
    }
}

