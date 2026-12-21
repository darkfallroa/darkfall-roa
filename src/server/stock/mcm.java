// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.annotations.Annotations;
import com.thoughtworks.xstream.io.xml.DomDriver;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import spenefett.gamelogic.framework.clientcontrol.lawlesstilemanager.SFLawLessTilesConfig;

public abstract class mcm
extends JDialog {
    public static final int lKP = 0;
    public static final int lKQ = 1;
    public static final int lKR = 2;
    public static final String lKS = hip.igT + "xml-files/server/gamelogicinfo/" + "lawlesstiles.xml";
    public static final String lKT = hip.igT + "xml-files/server/gamelogicinfo/";
    public static final String lKU = hip.igT + "xml-files/server/gamelogicinfo/";
    public static final String lKV = "Law Less Exporter Dialog";
    public static final String lKW = "";
    public static final String lKX = "";
    private final int lKY;
    private final String aaW;
    protected final String mZ;
    private final Class lKZ;
    private final jyb lLa;
    protected JButton lLb = new JButton("Export");
    protected JButton Ns = new JButton("Cancel");
    protected XStream lLc = null;

    public mcm(JFrame jFrame, int n2, jyb jyb2) {
        super(jFrame);
        this.lKY = n2;
        this.lLa = jyb2;
        switch (this.lKY) {
            case 0: {
                this.mZ = lKS;
                this.aaW = lKV;
                this.lKZ = SFLawLessTilesConfig.class;
                break;
            }
            case 1: {
                this.mZ = lKT;
                this.aaW = "";
                this.lKZ = List.class;
                break;
            }
            case 2: {
                this.mZ = lKU;
                this.aaW = "";
                this.lKZ = List.class;
                break;
            }
            default: {
                this.mZ = null;
                this.aaW = null;
                this.lKZ = null;
                assert (false);
                break;
            }
        }
        this.setTitle(this.aaW);
        this.cwE();
        this.lLb.addActionListener(new mco(this));
        this.Ns.addActionListener(new mcp(this));
    }

    private void cwE() {
        this.lLc = new XStream(new DomDriver());
        this.lLc.setClassLoader(igi.iQm);
        Annotations.configureAliases(this.lLc, this.lKZ);
    }

    private void bcg() {
        int n2 = JOptionPane.showConfirmDialog(this, "Do you want to save any changes before exit;");
        if (n2 == 0) {
            this.cwe();
        }
        this.dispose();
    }

    protected abstract void sw(String var1);

    protected abstract void sx(String var1);

    protected abstract void cwe();

    protected abstract void cwB();

    protected abstract void cwC();

    public final jyb cwF() {
        return this.lLa;
    }

    static /* synthetic */ void a(mcm mcm2) {
        mcm2.bcg();
    }
}

