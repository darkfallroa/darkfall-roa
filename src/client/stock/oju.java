// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Toolkit;
import java.io.File;
import javax.swing.ImageIcon;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class oju {
    nhv ajf = nhv.sgx();
    private float bxix = 0.0f;
    private float bxiy = 10000.0f;
    private int bxiz = 100;
    private double bxja = Math.PI * 2;
    private float bxjb = 10.0f;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private ngl bxjc = null;
    private Color bxjd = new Color(1.0f, 0.0f, 1.0f);
    private String bxje = null;
    private boolean bxjf = false;
    private final String bxjg = ".jpg";
    private ImageIcon bxjh;

    public oju() {
    }

    private void tlt() {
        Object object = lqq.bfe(this.bxje);
        int n = ((String)(object = lqq.bfj((String)object) + ".xml")).lastIndexOf(".");
        if (n > 0) {
            File file = null;
            String string = SFDarkfallConfig.bprh + "worldbuilder/thumbnails/" + ((String)object).substring(0, n);
            if (!((String)object).substring(n).equalsIgnoreCase(".jpg")) {
                file = new lqo(string + ".jpg");
            }
            if (file != null && file.exists()) {
                this.bxjh = new ImageIcon(Toolkit.getDefaultToolkit().getImage(file.getAbsolutePath()));
            } else {
                nhv.aav(0, "SFScatterObjectDialog", "initDialog() File does not exist = " + String.valueOf(file));
            }
        }
    }

    public oju(oju oju2) {
        if (oju2 != null) {
            this.bxix = oju2.tlu();
            this.bxiy = oju2.tlv();
            this.bxiz = oju2.tma();
            this.bxjb = oju2.tly();
            this.bxja = oju2.tlw();
            this.Position = new SFVector3(oju2.getPosition());
            this.Rotation = new SFVector3(oju2.getRotation());
            this.bxjd = new Color(oju2.tlz().getRGB());
            this.bxje = oju2.tlx();
            this.bxjf = oju2.bxjf;
        }
    }

    public float tlu() {
        return this.bxix;
    }

    public void bad(float f) {
        this.bxix = f;
    }

    public float tlv() {
        return this.bxiy;
    }

    public void bae(float f) {
        this.bxiy = f;
    }

    public double tlw() {
        return this.bxja;
    }

    public String tlx() {
        return this.bxje;
    }

    public void bwe(String string) {
        this.bxje = string;
        this.tlt();
    }

    public float tly() {
        return this.bxjb;
    }

    public void baf(float f) {
        this.bxjb = f;
    }

    public Color tlz() {
        return this.bxjd;
    }

    public void aac(Color color) {
        this.bxjd = color;
    }

    public int tma() {
        return this.bxiz;
    }

    public void ecp(int n) {
        this.bxiz = n;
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

    public ngl tmb() {
        return this.bxjc;
    }

    public void aan(ngl ngl2) {
        this.bxjc = ngl2;
    }

    public String toString() {
        return "ScatterObj. Position [" + String.valueOf(this.Position) + "] , MinDistanceToNextObject[" + this.bxjb + "], SFFile [" + this.bxje + "]";
    }

    public boolean tkl() {
        return this.bxjf;
    }

    public void brb(boolean bl) {
        this.bxjf = bl;
    }

    public ImageIcon tmc() {
        return this.bxjh;
    }
}

