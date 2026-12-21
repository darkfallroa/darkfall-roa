// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.bigpicturegames.loader.NativeClassLoader;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;
import spenefett.util.SFDarkfallConfig;

public abstract class nzz
extends JDialog {
    public static final int bwjp = 0;
    public static final int bwjq = 1;
    public static final int bwjr = 2;
    public static final String bwjs = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/lawlesstiles.xml";
    public static final String bwjt = SFDarkfallConfig.bprh + "xml-files/gamelogicinfo/newbietiles.xml";
    public static final String bwju = SFDarkfallConfig.bprh + "xml-files/server/gamelogicinfo/";
    public static final String bwjv = "Law Less Exporter Dialog";
    public static final String bwjw = "";
    public static final String bwjx = "";
    private final int bwjy;
    private final String bwjz;
    protected final String bwka;
    private final Class bwkb;
    private final oac bwkc;
    protected JButton bwkd = new JButton("Export");
    protected JButton bojf = new JButton("Cancel");
    protected XStream bwke = null;

    public nzz(JFrame jFrame, int n, oac oac2) {
        super(jFrame);
        this.bwjy = n;
        this.bwkc = oac2;
        switch (this.bwjy) {
            case 0: {
                this.bwka = bwjs;
                this.bwjz = bwjv;
                this.bwkb = SFLawLessTilesConfig.class;
                break;
            }
            case 1: {
                this.bwka = bwjt;
                this.bwjz = "";
                this.bwkb = List.class;
                break;
            }
            case 2: {
                this.bwka = bwju;
                this.bwjz = "";
                this.bwkb = List.class;
                break;
            }
            default: {
                this.bwka = null;
                this.bwjz = null;
                this.bwkb = null;
                assert (false);
                break;
            }
        }
        this.setTitle(this.bwjz);
        this.tgl();
        this.bwkd.addActionListener(new oaa(this));
        this.bojf.addActionListener(new oab(this));
    }

    private void tgl() {
        this.bwke = new XStream(new DomDriver());
        this.bwke.setClassLoader(NativeClassLoader.Instance);
        this.bwke.allowTypes(new Class[]{this.bwkb});
        this.bwke.processAnnotations(this.bwkb);
    }

    void tgm() {
        int n = JOptionPane.showConfirmDialog(this, "Do you want to save any changes before exit;");
        if (n == 0) {
            this.tfy();
        }
        this.dispose();
    }

    protected abstract void bvj(String var1);

    protected abstract void bvk(String var1);

    protected abstract void tfy();

    protected abstract void tfz();

    protected abstract void tga();

    public final oac tgn() {
        return this.bwkc;
    }
}

