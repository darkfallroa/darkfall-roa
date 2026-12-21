// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import java.net.ServerSocket;
import javax.swing.JFrame;
import spenefett.util.SFGameTime;

public class abg
extends JFrame {
    private aar aew = null;
    public static String aex = null;
    private static ServerSocket aey;

    void initialize() {
        nva nva2 = new nva();
        this.getContentPane().setLayout(new FlowLayout(0, 5, 5));
        nva2.setBounds(0, 0, 0, 0);
        this.getContentPane().add(nva2);
        this.setBackground(Color.black);
        this.setBounds(0, 0, 800, 600);
        this.setVisible(true);
        aay aay2 = new aay();
        this.aew = aay2;
        aay2.initialize();
    }

    void run() {
        this.aew.aat();
    }

    void abg() {
        this.aew.aab((SFGameTime)null);
    }

    public static void main(String[] stringArray) {
        if (stringArray != null && stringArray.length == 1 && stringArray[0].startsWith("DFDataDir=")) {
            aex = stringArray[0].trim().substring(10, stringArray[0].length());
        }
        int n = 9999;
        try {
            aey = new ServerSocket(n);
        }
        catch (Exception exception) {
            System.out.println("Instance already running, aborting!");
            System.exit(-1);
        }
        assert (aey != null);
        abg abg2 = new abg();
        try {
            abg2.initialize();
            try {
                abg2.run();
            }
            finally {
                abg2.abg();
            }
        }
        catch (Throwable throwable) {
            nhv.aad("SFMainStandalone", throwable);
        }
        System.exit(0);
    }
}

