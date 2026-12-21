// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class snq
extends JInternalFrame {
    private static final long cyoo = 1L;
    private nvt bwdk = null;
    private JTextField cyop = new JTextField(8);
    JCheckBox cyoq = new JCheckBox("Restore zone files after baking", true);
    JButton cyor = new JButton("Bake");
    private JTextArea cyos = new JTextArea(16, 66);

    public snq() {
        super("Bake Level", true, true, false, true);
        this.ytd();
        this.pack();
    }

    public void aaa(nvt nvt2) {
        this.bwdk = nvt2;
    }

    private void ytd() {
        JPanel jPanel = new JPanel(new FlowLayout(0));
        jPanel.add(new JLabel("Tile"));
        jPanel.add(this.cyop);
        JButton jButton = new JButton("From camera");
        jPanel.add(jButton);
        jPanel.add(this.cyor);
        JPanel jPanel2 = new JPanel(new FlowLayout(0));
        jPanel2.add(this.cyoq);
        this.cyos.setEditable(false);
        this.cyos.setLineWrap(true);
        this.cyos.setWrapStyleWord(true);
        this.cyos.setText("Save your work first (File > Save All), then bake.\n\nBaking turns the saved source data into the level files the server and client\nload. Until a tile is baked, your edits exist only in the builder's own files.\n\nRestart the servers afterwards - they read levels at boot.");
        jButton.addActionListener(new snr(this));
        this.cyor.addActionListener(new sns(this));
        JPanel jPanel3 = new JPanel(new BorderLayout());
        JPanel jPanel4 = new JPanel();
        jPanel4.setLayout(new GridLayout(2, 1));
        jPanel4.add(jPanel);
        jPanel4.add(jPanel2);
        jPanel3.add((Component)jPanel4, "North");
        jPanel3.add((Component)new JScrollPane(this.cyos), "Center");
        this.getContentPane().add(jPanel3);
        this.setPreferredSize(new Dimension(640, 460));
    }

    void yte() {
        SFVector3 sFVector3 = SFWorldbuilderGlobals.bvxf;
        if (sFVector3 == null) {
            this.csf("No camera position yet - move the camera in the viewport first.");
            return;
        }
        String string = SFDarkfallConfig.ajj(sFVector3);
        if (string == null) {
            this.csf("Camera is outside the world bounds.");
            return;
        }
        this.cyop.setText(string.toLowerCase());
        this.csf("Tile set to " + string.toLowerCase() + ". Press Bake when your work is saved.");
    }

    void ytf() {
        String string = this.cyop.getText().trim().toLowerCase();
        if (string.length() == 0) {
            this.csf("No tile given. Press From camera, or type a tile name such as ff32.");
            return;
        }
        File file = this.yth();
        if (file == null) {
            this.csf("Could not locate the install root from the data path:\n  " + SFDarkfallConfig.bprh);
            return;
        }
        File file2 = new File(file, "Build" + File.separator + "All");
        File file3 = new File(file2, "dfworldbuilder.jar");
        if (!file3.exists()) {
            this.csf("Cannot find dfworldbuilder.jar at:\n  " + file3.getAbsolutePath());
            return;
        }
        this.cyor.setEnabled(false);
        this.csf("Baking " + string + " - this takes about half a minute.\nThe builder stays usable, but do not save over the tile while it runs.");
        new Thread((Runnable)new snt(this, file, file2, string), "SFBakeLevel").start();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void aaa(File file, File file2, String string, StringBuilder stringBuilder) {
        String string2 = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        String string3 = file.getAbsolutePath() + File.separator + "Build" + File.separator + "ExternalDLL" + File.separator;
        String string4 = new File(file2, "dfworldbuilder.jar").getAbsolutePath() + File.pathSeparator + string3 + "fastutil-8.5.8.jar" + File.pathSeparator + string3 + "xstream-1.4.20.jar" + File.pathSeparator + string3 + "jgraph.jar";
        ArrayList<String> arrayList = new ArrayList<String>();
        arrayList.add(string2);
        arrayList.add("--add-modules");
        arrayList.add("java.se");
        snq.aan(arrayList, "java.base/jdk.internal.ref");
        snq.aan(arrayList, "java.base/java.lang");
        snq.aan(arrayList, "java.base/java.nio");
        snq.aan(arrayList, "java.base/sun.nio.ch");
        snq.aan(arrayList, "java.base/java.util");
        snq.aan(arrayList, "java.base/java.lang.reflect");
        snq.aan(arrayList, "java.base/java.text");
        snq.aan(arrayList, "java.desktop/sun.swing");
        snq.aan(arrayList, "java.desktop/sun.awt.shell");
        snq.aan(arrayList, "java.desktop/java.awt.font");
        arrayList.add("-cp");
        arrayList.add(string4);
        arrayList.add("-Dsun.java2d.noddraw=true");
        arrayList.add("-Dsun.java2d.d3d=true");
        arrayList.add("-Xmx512m");
        arrayList.add("spenefett.SFMainWorldbuilder");
        arrayList.add("-cv");
        arrayList.add("off");
        arrayList.add("-makelevel");
        arrayList.add(string);
        ProcessBuilder processBuilder = new ProcessBuilder(arrayList);
        processBuilder.directory(file2);
        processBuilder.environment().put("SFBASE", file.getAbsolutePath());
        processBuilder.redirectErrorStream(true);
        Process process = processBuilder.start();
        File file3 = new File(file2, "makelevels_" + string + ".log");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        try (PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(new FileOutputStream(file3, false)));){
            String string5;
            while ((string5 = bufferedReader.readLine()) != null) {
                printWriter.println(string5);
            }
        }
        process.waitFor();
    }

    private static void aan(List list, String string) {
        list.add("--add-opens");
        list.add(string + "=ALL-UNNAMED");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void aaa(File file, String string, StringBuilder stringBuilder) {
        File file2 = new File(file, "makelevels_" + string + ".log");
        if (!file2.exists()) {
            stringBuilder.append("No log was written (").append(file2.getName()).append(") - the bake did not start.\n");
            return;
        }
        boolean bl = false;
        int n = 0;
        BufferedReader bufferedReader = null;
        try {
            String string2;
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file2)));
            while ((string2 = bufferedReader.readLine()) != null) {
                if (string2.indexOf("Done Level Preprocessing") >= 0) {
                    bl = true;
                }
                if (string2.indexOf("NoClassDefFoundError") < 0 && string2.indexOf("Java initialize failed") < 0) continue;
                ++n;
            }
        }
        catch (Exception exception) {
            stringBuilder.append("Could not read the bake log: ").append(exception).append('\n');
            return;
        }
        finally {
            try {
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
            }
            catch (Exception exception) {}
        }
        if (n > 0) {
            stringBuilder.append("BAKE FAILED - ").append(n).append(" fatal startup error(s) in the log. Nothing was regenerated.\n").append("See ").append(file2.getAbsolutePath()).append('\n');
        } else if (!bl) {
            stringBuilder.append("BAKE DID NOT FINISH - the log has no completion line.\n").append("See ").append(file2.getAbsolutePath()).append('\n');
        } else {
            stringBuilder.append("Bake completed for ").append(string).append(".\n").append("Restart the servers to load it.\n");
        }
    }

    private File ytg() {
        return new File(SFDarkfallConfig.bprh + "xml-files" + File.separator + "zones");
    }

    File aab(StringBuilder stringBuilder) {
        File file = this.ytg();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            stringBuilder.append("Zone folder not found, skipping the safety copy: ").append(file.getAbsolutePath()).append('\n');
            return null;
        }
        File file2 = new File(System.getProperty("java.io.tmpdir"), "sfzonebackup_" + System.currentTimeMillis());
        if (!file2.mkdirs()) {
            stringBuilder.append("Could not create a zone backup folder, skipping the safety copy.\n");
            return null;
        }
        int n = 0;
        for (File file3 : fileArray) {
            if (!file3.isFile() || !file3.getName().toLowerCase().endsWith(".xml") || !snq.aaa(file3, new File(file2, file3.getName()))) continue;
            ++n;
        }
        stringBuilder.append("Copied ").append(n).append(" zone file(s) aside.\n");
        return file2;
    }

    void aaa(File file, StringBuilder stringBuilder) {
        File file2 = this.ytg();
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return;
        }
        int n = 0;
        for (File file3 : fileArray) {
            if (snq.aaa(file3, new File(file2, file3.getName()))) {
                ++n;
            }
            file3.delete();
        }
        file.delete();
        stringBuilder.append("Restored ").append(n).append(" zone file(s), so the bake's edits to them are undone.\n");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static boolean aaa(File file, File file2) {
        FileInputStream fileInputStream = null;
        FileOutputStream fileOutputStream = null;
        try {
            int n;
            fileInputStream = new FileInputStream(file);
            fileOutputStream = new FileOutputStream(file2);
            byte[] byArray = new byte[65536];
            while ((n = fileInputStream.read(byArray)) > 0) {
                fileOutputStream.write(byArray, 0, n);
            }
            boolean bl = true;
            return bl;
        }
        catch (Exception exception) {
            boolean bl = false;
            return bl;
        }
        finally {
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            }
            catch (Exception exception) {}
            try {
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            }
            catch (Exception exception) {}
        }
    }

    private File yth() {
        File file = new File(SFDarkfallConfig.bprh);
        for (int n = 0; n < 3 && file != null; file = file.getParentFile(), ++n) {
        }
        return file;
    }

    void csf(String string) {
        this.cyos.setText(string);
        this.cyos.setCaretPosition(0);
        nhv.aav(2, this.getClass().getSimpleName(), string);
    }
}

