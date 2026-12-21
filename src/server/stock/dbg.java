// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Dimension;
import javax.swing.JDesktopPane;
import javax.swing.filechooser.FileFilter;

public class dbg
extends dqj {
    private krn emf = null;
    private Dimension dP = new Dimension(550, 350);
    private frh fx = null;

    public dbg(JDesktopPane jDesktopPane, String string, int n2) {
        this(jDesktopPane, string, true, n2);
    }

    public dbg(JDesktopPane jDesktopPane, String string) {
        this(jDesktopPane, string, true, 5);
    }

    public dbg(JDesktopPane jDesktopPane, String string, boolean bl2, int n2) {
        super(false);
        FileFilter[] fileFilterArray = null;
        if (bl2) {
            fileFilterArray = new FileFilter[]{new rh(this)};
        }
        if (string == null) {
            string = act.ahk == null ? System.getProperty("user.dir") : act.ahk.getAbsolutePath();
            dkh.c(0, this.getClass().getSimpleName(), "SFExplorerDialog() : BasePath was null. Now set to = " + string);
        }
        this.a(jDesktopPane, string, fileFilterArray, false, n2);
    }

    public dbg(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray) {
        super(false);
        this.a(jDesktopPane, string, fileFilterArray, false, 5);
    }

    public dbg(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray, boolean bl2) {
        super(false);
        this.a(jDesktopPane, string, fileFilterArray, bl2, 5);
    }

    private void a(JDesktopPane jDesktopPane, String string, FileFilter[] fileFilterArray, boolean bl2, int n2) {
        this.setClosable(true);
        try {
            this.emf = new krn(string, true, n2);
            this.emf.setFileSelectionMode(0);
            this.emf.setControlButtonsAreShown(false);
            if (bl2) {
                this.emf.setMultiSelectionEnabled(true);
            }
            if (fileFilterArray != null) {
                for (int i2 = 0; i2 < fileFilterArray.length; ++i2) {
                    this.emf.addChoosableFileFilter(fileFilterArray[i2]);
                }
            }
            this.setSize(this.dP);
            this.setMinimumSize(this.dP);
        }
        catch (Exception exception) {
            System.out.println("FileChooser exception: " + exception);
            this.dispose();
            return;
        }
        this.setTitle("File Explorer");
        this.ezQ.add(this.emf);
    }

    public void a(cfj cfj2) {
        if (this.emf != null) {
            this.emf.a(cfj2);
        } else {
            dkh.c(5, this.getClass().getName(), "setWBDesktop() : myFileDialog is null!");
            assert (false);
        }
    }

    public krn anC() {
        return this.emf;
    }

    public String bE() {
        return this.emf.cfs().getAbsolutePath();
    }

    public void a(frh frh2) {
        this.fx = frh2;
        if (this.emf != null) {
            this.emf.a(this.fx);
        }
    }
}

