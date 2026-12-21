// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Toolkit;
import java.io.File;
import javax.swing.ImageIcon;
import spenefett.util.SFVector3;

public class cpp {
    dkh Ua = dkh.aqz();
    private float dSE = 0.0f;
    private float dSF = 10000.0f;
    private int dSG = 100;
    private double dSH = Math.PI * 2;
    private float dSI = 10.0f;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private n dSJ = null;
    private Color dSK = new Color(1.0f, 0.0f, 1.0f);
    private String dSL = null;
    private boolean dSM = false;
    private final String aOc = ".jpg";
    private ImageIcon dSN;

    public cpp() {
    }

    private void aiz() {
        String string = kqo.qM(this.dSL);
        int n2 = (string = kqo.qR(string) + ".xml").lastIndexOf(".");
        if (n2 > 0) {
            File file = null;
            String string2 = hip.igT + "worldbuilder/thumbnails/" + string.substring(0, n2);
            if (!string.substring(n2).equalsIgnoreCase(".jpg")) {
                file = new jtz(string2 + ".jpg");
            }
            if (file != null && file.exists()) {
                this.dSN = new ImageIcon(Toolkit.getDefaultToolkit().getImage(file.getAbsolutePath()));
            } else {
                dkh.c(0, "SFScatterObjectDialog", "initDialog() File does not exist = " + file);
            }
        }
    }

    public cpp(cpp cpp2) {
        if (cpp2 != null) {
            this.dSE = cpp2.aiA();
            this.dSF = cpp2.aiB();
            this.dSG = cpp2.aiG();
            this.dSI = cpp2.aiE();
            this.dSH = cpp2.aiC();
            this.Position = new SFVector3(cpp2.getPosition());
            this.Rotation = new SFVector3(cpp2.getRotation());
            this.dSK = new Color(cpp2.aiF().getRGB());
            this.dSL = cpp2.aiD();
            this.dSM = cpp2.dSM;
        }
    }

    public float aiA() {
        return this.dSE;
    }

    public void dJ(float f2) {
        this.dSE = f2;
    }

    public float aiB() {
        return this.dSF;
    }

    public void dK(float f2) {
        this.dSF = f2;
    }

    public double aiC() {
        return this.dSH;
    }

    public String aiD() {
        return this.dSL;
    }

    public void fC(String string) {
        this.dSL = string;
        this.aiz();
    }

    public float aiE() {
        return this.dSI;
    }

    public void dL(float f2) {
        this.dSI = f2;
    }

    public Color aiF() {
        return this.dSK;
    }

    public void d(Color color) {
        this.dSK = color;
    }

    public int aiG() {
        return this.dSG;
    }

    public void me(int n2) {
        this.dSG = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public n aiH() {
        return this.dSJ;
    }

    public void a(n n2) {
        this.dSJ = n2;
    }

    public String toString() {
        return "ScatterObj. Position [" + this.Position + "] , MinDistanceToNextObject[" + this.dSI + "], SFFile [" + this.dSL + "]";
    }

    public boolean aiI() {
        return this.dSM;
    }

    public void eK(boolean bl2) {
        this.dSM = bl2;
    }

    public ImageIcon aiJ() {
        return this.dSN;
    }
}

