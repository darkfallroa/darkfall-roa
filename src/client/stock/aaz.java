// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import javax.swing.UIManager;
import spenefett.audio.SFAudioModuleManager;
import spenefett.input.SFInputModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFCursor;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.jni.SFJNIUtils;
import spenefett.worldbuilder.SFWorldbuilderGlobals;
import spenefett.worldbuilder.SFWorldbuilderModuleManager;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class aaz
extends aar {
    private final abh aef = new aba(this);
    private final ndk aeg = new abb(this);
    private final ndk aeh = new abc(this);
    private boolean ado = true;
    private boolean aei = true;
    private static final String aej = "worldata.xml";
    protected SFIOManager adr;
    private SFCursor aek;
    SFGameTime ael;
    double aem;
    aad aen;

    public aaz() {
        SFDarkfallConfig.bpmh = 3;
        SFDarkfallConfig.bpkp = false;
        SFDarkfallConfig.bpll = false;
        adh = true;
        UIManager.put("FileChooser.readOnly", Boolean.TRUE);
    }

    @Override
    public void aaa(int n, int n2, int n3, String string, SFGameTime sFGameTime) {
        hho hho2;
        long l = SFJNIUtils.bvkt.buf("WBInit");
        SFJNIUtils.bvkt.aad(l, -1);
        SFWorldbuilderGlobals.bvvr = this.aen = new aad();
        Object object = SFJNIUtils.getBasePath();
        if (!((String)object).endsWith("\\")) {
            object = (String)object + "\\";
        }
        SFDarkfallConfig.bprg = (String)object + "dfdata" + File.separator;
        SFDarkfallConfig.bprh = (String)object + "dfdata" + File.separator;
        SFDarkfallConfig.bplk = false;
        this.aae(true);
        int n4 = n;
        if (SFWorldbuilderGlobals.bvxo) {
            this.aen.aaf();
            pyg pyg2 = new pyg();
            pyg2.uha();
        }
        max.bize = "spenefett.gamelogic.SFObjectLogicModuleManagerWorldbuilder";
        SFWorldbuilderPersistence.load(null);
        int n5 = 3;
        net.boqm = n4 = (n2 = 3);
        ngb.sbn().dwz(n4);
        net.ajr(n5, n2);
        net.bbr = new SFGUID(n2, 1, 10);
        this.aah("xml-files/config/configuration_wb.xml");
        pye pye2 = new pye();
        boolean bl = pye2.aad();
        if (!bl) {
            nhv.aav(4, this.getClass().getName(), "PROBLEM PARSING Worldbuilder CONFIG FILE. Saved new version.");
        }
        if (SFWorldbuilderGlobals.PositionRenderWindow != null) {
            this.aen.aaa(SFWorldbuilderGlobals.PositionRenderWindow);
        }
        if (SFDarkfallConfig.bplc) {
            SFDarkfallConfig.bpb(true);
        }
        this.aac(sFGameTime);
        this.aau();
        this.aav();
        this.aas();
        nhv.aav(0, "spenefett.SFCentralControlUnitWorldbuilder", "initialize()");
        this.aek = new SFCursor(SFCursor$TYPE.CROSS);
        this.aen.aaa(this.aek);
        pwx.cbru = new pwu();
        pwx.cbru.aaa(this.aen, this.adl);
        hhp.akxx = hho2 = new hho("xml-files/client/gui/language_mapping.xml");
        hho2.cwk(1);
        SFJNIUtils.bvkt.ack(l);
        SFJNIUtils.bvkt.acj(l);
        System.gc();
    }

    @Override
    public boolean aaa(SFGameTime sFGameTime) {
        aaz.aax();
        assert (sFGameTime != null);
        if (this.ael == null) {
            this.ael = sFGameTime;
            this.aem = sFGameTime.TotalTime;
        }
        if (this.aem <= sFGameTime.TotalTime - 1.0) {
            int n = sFGameTime.TickCount - this.ael.TickCount;
            this.ael = sFGameTime;
            this.aem = sFGameTime.TotalTime;
            this.aen.aag("Render Window |FPS[ " + n + "] " + SFWorldbuilderGlobals.syf());
        }
        this.aad(sFGameTime);
        if (!SFWorldbuilderGlobals.bvxs) {
            return false;
        }
        long l = SFWorldbuilderGlobals.bvwy;
        if (l != 0L) {
            try {
                Thread.sleep(l);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
        }
        return this.abe();
    }

    @Override
    protected void aas() {
        SFDarkfallConfig.bpmi = "xml-files/worlddata/worldata.xml";
    }

    @Override
    public void aat() {
        try {
            this.aaa((SFGameTime)null);
        }
        catch (Exception exception) {
            this.aaa(exception);
        }
        catch (Error error) {
            this.aaa(error);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void aaa(Throwable throwable) {
        System.out.println("\n################################################\n");
        long l = System.currentTimeMillis();
        throwable.printStackTrace();
        String string = SFDarkfallConfig.bprh + "CrashLog" + l + ".log";
        lqo lqo2 = new lqo(string);
        try (PrintWriter printWriter = null;){
            printWriter = new PrintWriter(new FileWriter(lqo2));
            throwable.printStackTrace(printWriter);
        }
        System.out.println("\n Crashlog [" + string + "] saved. Contact your local representive. \n");
        System.out.println("################################################");
        System.exit(2);
    }

    @Override
    public boolean aab(SFGameTime sFGameTime) {
        if (!super.aab(sFGameTime)) {
            return false;
        }
        this.aae(false);
        pwx.cbru.ufs();
        pwx.cbru = null;
        return true;
    }

    protected final boolean abe() {
        return this.ado;
    }

    public final abh abf() {
        return this.aef;
    }

    void aba() {
        this.ado = false;
    }

    protected final void aad(boolean bl) {
        this.aei = bl;
    }

    @Override
    public void aac(SFGameTime sFGameTime) {
        this.adk = new acw();
        this.adk.aaf(sFGameTime);
        new SFWorldbuilderModuleManager();
        this.adr = new SFIOManager();
        if (SFDarkfallConfig.bpkx) {
            new SFAudioModuleManager();
        }
        if (SFDarkfallConfig.bpye) {
            new SFInputModuleManager();
        }
    }

    @Override
    protected void aad(SFGameTime sFGameTime) {
        this.adi.aaa(max.bizf, sFGameTime);
        this.aen.aaa(SFWorldbuilderGlobals.bbs ? this.aek : null);
        this.adi.aaa(max.bize, sFGameTime);
        this.adi.aaa("spenefett.worldbuilder.SFWorldbuilderModuleManager", sFGameTime);
        if (SFDarkfallConfig.bpkx) {
            this.adi.aaa(max.bizi, sFGameTime);
        }
        if (SFDarkfallConfig.bpye) {
            this.adi.aaa(max.bizj, sFGameTime);
        }
    }

    private void aae(boolean bl) {
        this.aen.aan().aaa(bl, this.aeg);
        this.aen.aap().aaa(bl, this.aeh);
    }
}

