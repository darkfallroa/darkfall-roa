// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;
import spenefett.worldbuilder.managers.SFObjectPreprocessor$ProcessingStates;

public class ha
extends esw
implements ent,
lct {
    public boolean lD = false;
    public boolean lE = false;
    public boolean lF = true;
    public boolean lG = true;
    public float lH = 1.0f;
    public List lI = kvs.cgy();
    public List lJ;
    public boolean lK;
    public boolean lL = false;
    public boolean lM = false;
    public int lN = 0;
    public boolean lO = false;
    private jtz lP;
    private int lQ;
    private int lR;
    private String lS = ".\\dump\\dfdata\\";
    private SFObjectPreprocessor$ProcessingStates lT = SFObjectPreprocessor$ProcessingStates.START;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fc();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.lG) {
            this.lJ = kvs.cgy();
            this.lJ.addAll(this.lI);
        }
        assert (this.lI != null && !this.lI.isEmpty());
        this.a("Starting preprocessing..", "no title", true, 3);
        this.lQ = this.lI.size();
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            case 9: {
                this.a((ael)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
                dkh.c(0, this.getClass().getSimpleName(), "receiveResourceResponse() : Got unhandled Response = " + sFResourceResponseBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            default: 
        }
        dkh.c(0, this.getClass().getSimpleName(), "receiveResourceResponse() : Got unhandled Response = " + sFResponseBase);
        super.receiveResponse(sFResponseBase);
    }

    private void a(ael ael2) {
        dkh.c(0, this.getClass().getName(), "Got SFResourceCollisionPreProcessMeshResponse Result is [" + ael2.getResult() + "] , ErrorString [" + ael2.getErrorString() + "]");
        if (ael2.getResult() != 0) {
            this.a(ael2.getErrorString(), "Collision Processing Error!", true, 2);
        } else {
            this.lT = SFObjectPreprocessor$ProcessingStates.STEP5_COLLISION_PREPROCESS;
        }
    }

    private void fc() {
        switch (this.lT) {
            case START: {
                assert (!this.lI.isEmpty());
                this.lP = (jtz)this.lI.remove(0);
                this.fe();
                break;
            }
            case STEP1_CREATE_XML: {
                this.ff();
                break;
            }
            case STEP3_CONVERT_TO_SFM: {
                this.fg();
                break;
            }
            case STEP4_UPDATE_XML_FILES: {
                this.fj();
                break;
            }
            case STEP4_ENGINE_FIX_XML: {
                this.fi();
                break;
            }
            case STEP5_DOING_COLLISION_PREPROCESS: {
                break;
            }
            case STEP5_COLLISION_PREPROCESS: {
                this.fh();
                break;
            }
            case STEP_FILE_DONE: {
                if (this.lI.isEmpty()) {
                    this.lT = SFObjectPreprocessor$ProcessingStates.STEP_DONE_ALL;
                } else {
                    dkh.c(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : Finished with file = " + this.lP + "");
                    this.lT = SFObjectPreprocessor$ProcessingStates.START;
                }
                ++this.lR;
                if (this.lR == this.lQ && this.lG) {
                    ++this.lQ;
                }
                this.a("Processed: " + this.lP.getAbsolutePath(), "no title", true, 3);
                break;
            }
            case STEP_DONE_ALL: {
                if (this.lG) {
                    this.lT = SFObjectPreprocessor$ProcessingStates.STEP_DUMP_FILES;
                    break;
                }
                this.lT = SFObjectPreprocessor$ProcessingStates.STEP_REMOVE_ME;
                break;
            }
            case STEP_DUMP_FILES: {
                this.lT = SFObjectPreprocessor$ProcessingStates.STEP_DUMPING_FILES;
                kte kte2 = new kte(this);
                kte2.start();
                break;
            }
            case STEP_DUMPING_FILES: {
                break;
            }
            case STEP_REMOVE_ME: {
                String string = "Done Full Processing of [" + this.lQ + "] files!";
                dkh.c(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : " + string);
                this.a(string, "Full Preprocessing", true, 0);
                this.MessageDelegator.bv(this.GUID);
            }
        }
        dkh.c(0, this.getClass().getSimpleName(), "handleAutomaticFullPreProcessing() : StepCompleted = " + this.lT.name() + ", CurrentFile = " + this.lP);
    }

    private void fd() {
        this.lR = 0;
        this.lQ = 0;
        this.a("Dumping the files to: " + this.lS, "File dumping", true, 3);
        dkh.c(0, "SFObjectPreprocessor", "dumpFiles() Doing FileDump!");
        assert (this.lJ != null);
        this.a(this.lJ, this.lS);
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP_REMOVE_ME;
    }

    private Object a(List list, String string) {
        ekp ekp2 = new ekp();
        atb atb2 = new atb();
        atb2.a(list, string, ekp2, this);
        return "done";
    }

    @Override
    public void a(int n2, int n3, String string) {
        this.lR = n2;
        this.lQ = n3;
        this.a("Copying: " + string, "File dumping", true, 3);
    }

    protected void fe() {
        boolean bl2;
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP1_CREATE_XML;
        rq rq2 = new rq();
        String string = rq2.m(this.lP);
        if (string == null) {
            dkh.c(5, this.getClass().getSimpleName(), "moveMeshToMeshDir() : File does not have an active Mesh! -> " + this.lP);
            assert (false);
            return;
        }
        jtz jtz2 = new jtz(hip.igT + "mesh/_newmeshfiles/" + string);
        jtz jtz3 = new jtz(hip.igT + "mesh/" + string);
        if (!jtz2.exists()) {
            dkh.c(3, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Did not find Mesh [" + jtz3.getName() + "]. Checking for .x files.");
            string = string.substring(0, string.lastIndexOf(".")) + ".x";
            jtz2 = new jtz(hip.igT + "mesh/_newmeshfiles/" + string);
            if (!jtz2.exists()) {
                dkh.c(3, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Did not find Mesh [" + jtz2.getName() + "]. Already copied?");
                return;
            }
            if (jtz3.exists()) {
                jtz3.delete();
            }
            jtz3 = new jtz(hip.igT + "mesh/" + string);
            dkh.c(0, this.getClass().getSimpleName(), "moveMeshToMeshDir() : Found File to copy: " + jtz2);
        }
        if (jtz3.exists()) {
            jtz3.delete();
        }
        if (!(bl2 = jtz2.renameTo(jtz3))) assert (false) : "Could not rename [" + jtz2 + "] to [" + jtz3 + "]";
    }

    protected void ff() {
        jtz jtz2;
        rq rq2 = new rq();
        String string = hip.igT + "mesh/";
        jtz jtz3 = this.lP;
        String string2 = rq2.m(jtz3).replace('\\', '/');
        if (!string2.toLowerCase().endsWith(".x")) {
            dkh.c(0, this.getClass().getSimpleName(), "convertToSFM() : Existing file does not refer to a mesh");
            string2 = kqo.qR(string2) + ".x";
        }
        if (!(jtz2 = new jtz(string + string2)).exists()) {
            dkh.c(0, this.getClass().getSimpleName(), "convertToSFM() : Mesh *.X- does not exist. Nothing to convert to SFM. File = " + jtz2);
            this.lT = SFObjectPreprocessor$ProcessingStates.STEP3_CONVERT_TO_SFM;
            return;
        }
        String string3 = jtz2.getAbsolutePath().replace('\\', '/');
        String string4 = string + kqo.qR(string3) + ".sfm";
        string4 = string4.replace('\\', '/');
        cu cu2 = (cu)this.MessageDelegator.eh(17);
        cu2.z(1);
        cu2.o(string3);
        cu2.p(string4);
        cu2.y(0);
        cu2.i(this.GUID);
        this.MessageDelegator.a(cu2);
        dkh.c(0, this.getClass().getSimpleName(), "convertToSFM() : Sent Convert2SFM Request. OldFile = " + string3 + ", NewFile = " + string4);
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP3_CONVERT_TO_SFM;
    }

    private void fg() {
        rq rq2 = new rq();
        String string = hip.igT + "mesh/";
        jtz jtz2 = this.lP;
        String string2 = string + rq2.m(jtz2);
        jtz jtz3 = new jtz(string2);
        if (string2.toLowerCase().endsWith(".x")) {
            String string3 = kqo.qR(string2) + ".sfm";
            rq2.a(jtz2, string3);
        } else {
            dkh.c(1, this.getClass().getSimpleName(), "setNewActiveMeshInXMLFiles() : Not changing active MeshFilename for file = [" + jtz3 + "]");
        }
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP4_UPDATE_XML_FILES;
    }

    private void fh() {
        rq rq2 = new rq();
        String string = hip.igT + "mesh/";
        jtz jtz2 = this.lP;
        String string2 = string + rq2.m(jtz2);
        string2 = string2.toLowerCase();
        string2 = kqo.qR(string2) + ".x";
        jtz jtz3 = new jtz(string + string2);
        if (!jtz3.exists()) {
            this.lT = SFObjectPreprocessor$ProcessingStates.STEP_FILE_DONE;
            return;
        }
        dkh.c(0, this.getClass().getSimpleName(), "removeOldXFiles() : Deleting file = " + jtz3);
        boolean bl2 = jtz3.delete();
        assert (bl2);
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP_FILE_DONE;
    }

    private void fi() {
        dkh.c(0, this.getClass().getSimpleName(), "BEGIN Collision PreProcessing [" + this.lI.size() + "] Meshes");
        String string = null;
        jtz jtz2 = null;
        jtz2 = this.lP;
        string = jtz2.getAbsolutePath();
        string = string.toLowerCase();
        if (ewo.fFX == null) {
            ewo.aJR();
        }
        if (ewo.fFX == null) {
            dkh.c(3, this.getClass().getSimpleName(), "preprocessCollisionFiles() : Ignore Textures is null!");
        } else {
            dkh.c(3, this.getClass().getSimpleName(), "preprocessCollisionFiles() : Ignore Textures size = " + ewo.fFX.length);
        }
        boolean bl2 = true;
        if (this.lO || string.contains("_newxmlfiles")) {
            dkh.c(0, "SFObjectPreprocessor", "preprocessCollisionFiles() CreateNewCollisionFiles = " + this.lO + ", Filename = " + string + ",  UseValuesFromXMLFile set to FALSE.");
            bl2 = false;
        }
        jbn jbn2 = (jbn)this.MessageDelegator.eh(22);
        jbn2.i(this.GUID);
        jbn2.juj = string;
        jbn2.juk = string;
        jbn2.jui = this.lN;
        jbn2.jun = bl2;
        jbn2.jul = true;
        jbn2.jum = ewo.fFX;
        jbn2.Scale = this.lH;
        if (this.lK) {
            jbn2.juo = 1;
            jbn2.jup = 1;
            jbn2.juq = 1;
        } else if (this.lL || this.lM) {
            jbn2.juq = 4;
        }
        this.MessageDelegator.a(jbn2);
        dkh.c(0, this.getClass().getSimpleName(), "Collision PreProcessing. Scale [" + this.lH + "] ");
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP5_DOING_COLLISION_PREPROCESS;
    }

    private void fj() {
        String string = this.lP.getAbsolutePath();
        in in2 = (in)this.MessageDelegator.eh(4);
        in2.ao(32);
        in2.i(this.GUID);
        in2.C(false);
        in2.setXMLFileName(string);
        in2.o(string);
        in2.c(this.MessageDelegator.bk(bvd.cUO));
        in2.B(true);
        in2.setVersion("1");
        in2.G(string);
        in2.H(string);
        in2.F(string + ".bkp");
        in2.setScale(this.lH);
        in2.A(false);
        this.MessageDelegator.a(in2);
        this.lT = SFObjectPreprocessor$ProcessingStates.STEP4_ENGINE_FIX_XML;
    }

    private void a(String string, String string2, boolean bl2, int n2) {
        bim bim2 = (bim)this.MessageDelegator.a(4098, this.GUID, bvd.cUO);
        bim2.dQ(string);
        bim2.setMessageType(n2);
        bim2.dR(string2);
        bim2.cL(bl2);
        bim2.cuI = this.lR;
        bim2.cuH = this.lQ;
        this.MessageDelegator.w(bim2);
    }

    static /* synthetic */ void a(ha ha2) {
        ha2.fd();
    }
}

