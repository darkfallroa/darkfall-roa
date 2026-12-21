// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.FlowLayout;
import java.net.ServerSocket;
import javax.swing.JFrame;
import spenefett.util.SFGameTime;

public class jzz
extends JFrame {
    private ag hIC = null;
    public static String jXr = null;
    private static ServerSocket jXs;

    void initialize() {
        grr grr2 = new grr();
        this.getContentPane().setLayout(new FlowLayout(0, 5, 5));
        grr2.setBounds(0, 0, 0, 0);
        this.getContentPane().add(grr2);
        this.setBackground(Color.black);
        this.setBounds(0, 0, 800, 600);
        this.setVisible(true);
        esn esn2 = new esn();
        this.hIC = esn2;
        esn2.initialize();
    }

    void run() {
        this.hIC.s();
    }

    void cleanup() {
        this.hIC.b((SFGameTime)null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void main(String[] stringArray) {
        if (stringArray != null && stringArray.length == 1 && stringArray[0].startsWith("DFDataDir=")) {
            jXr = stringArray[0].trim().substring(10, stringArray[0].length());
        }
        int n2 = 9999;
        try {
            jXs = new ServerSocket(n2);
        }
        catch (Exception exception) {
            System.out.println("Instance already running, aborting!");
            System.exit(-1);
        }
        assert (jXs != null);
        jzz jzz2 = new jzz();
        try {
            jzz2.initialize();
            try {
                jzz2.run();
            }
            finally {
                jzz2.cleanup();
            }
        }
        catch (Throwable throwable) {
            dkh.log("SFMainStandalone", throwable);
        }
        System.exit(0);
    }
}

