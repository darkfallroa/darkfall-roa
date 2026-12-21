// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import javax.swing.UIManager;
import spenefett.audio.SFAudioModuleManager;
import spenefett.input.SFInputModuleManager;
import spenefett.io.SFIOManager;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.jni.SFJNIUtils;
import spenefett.worldbuilder.SFWorldbuilderModuleManager;
import spenefett.worldbuilder.gui.SFWorldbuilderPersistence;

public class khl
extends ag {
    private final isd jOM = new hzg(this);
    private final hcz krD = new hzf(this);
    private final hcz krE = new hzd(this);
    private boolean jOL = true;
    private boolean krF = true;
    private static final String krG = "worldata.xml";
    protected SFIOManager fzY;
    private gdn krH;
    SFGameTime krI;
    double krJ;
    private uo krK;

    public khl() {
        hip.ieO = 3;
        hip.idW = false;
        hip.ies = false;
        aN = true;
        UIManager.put("FileChooser.readOnly", Boolean.TRUE);
    }

    @Override
    public void a(int n2, int n3, int n4, String string, SFGameTime sFGameTime) {
        awr awr2;
        int n5 = SFJNIUtils.lsb.globalMutexOpen("WBInit");
        SFJNIUtils.lsb.globalMutexLock(n5, -1);
        act.afX = this.krK = new uo();
        String string2 = SFJNIUtils.getBasePath();
        if (!string2.endsWith("\\")) {
            string2 = string2 + "\\";
        }
        hip.igS = string2 + "dfdata" + File.separator;
        hip.igT = string2 + "dfdata" + File.separator;
        hip.ier = false;
        this.nG(true);
        int n6 = n2;
        if (act.agU) {
            this.krK.nZ();
            czg czg2 = new czg();
            czg2.amE();
        }
        jtq.jQs = "spenefett.gamelogic.SFObjectLogicModuleManagerWorldbuilder";
        SFWorldbuilderPersistence.load(null);
        int n7 = 3;
        bvd.cSg = n6 = (n3 = 3);
        lp.hR().setNodeID(n6);
        bvd.V(n7, n3);
        bvd.cyr = new SFGUID(n3, 1, 10);
        this.a("xml-files/config/configuration_wb.xml");
        ex ex2 = new ex();
        boolean bl2 = ex2.dq();
        if (!bl2) {
            dkh.c(4, this.getClass().getName(), "PROBLEM PARSING Worldbuilder CONFIG FILE. Saved new version.");
        }
        if (act.PositionRenderWindow != null) {
            this.krK.setLocation(act.PositionRenderWindow);
        }
        if (hip.iej) {
            hip.lh(true);
        }
        this.c(sFGameTime);
        this.t();
        this.u();
        this.r();
        dkh.c(0, "spenefett.SFCentralControlUnitWorldbuilder", "initialize()");
        this.krH = new gdn(SFCursor$TYPE.CROSS);
        this.krK.a(this.krH);
        cjo.dGQ = new mas();
        cjo.dGQ.a(this.krK, this.aR);
        cux.eaA = awr2 = new awr("xml-files/client/gui/language_mapping.xml");
        awr2.go(1);
        SFJNIUtils.lsb.globalMutexUnlock(n5);
        SFJNIUtils.lsb.globalMutexClose(n5);
        System.gc();
    }

    @Override
    public boolean a(SFGameTime sFGameTime) {
        assert (sFGameTime != null);
        if (this.krI == null) {
            this.krI = sFGameTime;
            this.krJ = sFGameTime.TotalTime;
        }
        if (this.krJ <= sFGameTime.TotalTime - 1.0) {
            int n2 = sFGameTime.TickCount - this.krI.TickCount;
            this.krI = sFGameTime;
            this.krJ = sFGameTime.TotalTime;
            this.krK.bb("Render Window |FPS[ " + n2 + "] " + act.sR());
        }
        this.d(sFGameTime);
        if (!act.agZ) {
            return false;
        }
        long l2 = act.agE;
        if (l2 != 0L) {
            try {
                Thread.sleep(l2);
            }
            catch (InterruptedException interruptedException) {
                // empty catch block
            }
        }
        return this.isRunning();
    }

    @Override
    protected void r() {
        hip.ieP = "xml-files/worlddata/worldata.xml";
    }

    @Override
    public void s() {
        try {
            this.a((SFGameTime)null);
        }
        catch (Exception exception) {
            this.c(exception);
        }
        catch (Error error) {
            this.c(error);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void c(Throwable throwable) {
        System.out.println("\n################################################\n");
        long l2 = System.currentTimeMillis();
        throwable.printStackTrace();
        String string = hip.igT + "CrashLog" + l2 + ".log";
        jtz jtz2 = new jtz(string);
        PrintWriter printWriter = null;
        try {
            printWriter = new PrintWriter(new FileWriter(jtz2));
            throwable.printStackTrace(printWriter);
        }
        catch (IOException iOException) {
            System.out.println("Error saving to SFFile: " + jtz2.getName() + " , Exception: " + iOException);
        }
        finally {
            if (printWriter != null) {
                printWriter.close();
            }
        }
        System.out.println("\n Crashlog [" + string + "] saved. Contact your local representive. \n");
        System.out.println("################################################");
        System.exit(2);
    }

    @Override
    public boolean b(SFGameTime sFGameTime) {
        if (!super.b(sFGameTime)) {
            return false;
        }
        this.nG(false);
        cjo.dGQ.cleanup();
        cjo.dGQ = null;
        return true;
    }

    protected final boolean isRunning() {
        return this.jOL;
    }

    public final isd bTW() {
        return this.jOM;
    }

    private void bTX() {
        this.jOL = false;
    }

    protected final void nF(boolean bl2) {
        this.krF = bl2;
    }

    @Override
    public void c(SFGameTime sFGameTime) {
        this.aQ = new cxf();
        this.aQ.setStartTime(sFGameTime);
        new SFWorldbuilderModuleManager();
        this.fzY = new SFIOManager();
        if (hip.iee) {
            new SFAudioModuleManager();
        }
        if (hip.ikb) {
            new SFInputModuleManager();
        }
    }

    @Override
    protected void d(SFGameTime sFGameTime) {
        this.aO.a(jtq.jQt, sFGameTime);
        this.krK.a(act.agX ? this.krH : null);
        this.aO.a(jtq.jQs, sFGameTime);
        this.aO.a("spenefett.worldbuilder.SFWorldbuilderModuleManager", sFGameTime);
        if (hip.iee) {
            this.aO.a(jtq.jQw, sFGameTime);
        }
        if (hip.ikb) {
            this.aO.a(jtq.jQx, sFGameTime);
        }
    }

    private void nG(boolean bl2) {
        this.krK.oh().a(bl2, this.krD);
        this.krK.oj().a(bl2, this.krE);
    }

    static /* synthetic */ void a(khl khl2) {
        khl2.bTX();
    }

    static /* synthetic */ uo b(khl khl2) {
        return khl2.krK;
    }
}

