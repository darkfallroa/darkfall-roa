// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;
import javax.swing.SwingUtilities;

class sny
implements Runnable {
    final /* synthetic */ List cypn;
    final /* synthetic */ String cypo;
    final /* synthetic */ snv cypp;

    sny(snv snv2, List list, String string) {
        this.cypp = snv2;
        this.cypn = list;
        this.cypo = string;
    }

    @Override
    public void run() {
        StringBuilder stringBuilder = new StringBuilder();
        int n = -1;
        try {
            String string;
            ProcessBuilder processBuilder = new ProcessBuilder(this.cypn);
            processBuilder.redirectErrorStream(true);
            Process process = processBuilder.start();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            while ((string = bufferedReader.readLine()) != null) {
                stringBuilder.append(string).append('\n');
            }
            n = process.waitFor();
        }
        catch (Exception exception) {
            stringBuilder.append("Could not run the cave tool: ").append(exception).append('\n');
            stringBuilder.append("Check that python is on PATH.\n");
        }
        int n2 = n;
        SwingUtilities.invokeLater(new snz(this, n2, stringBuilder));
    }
}

