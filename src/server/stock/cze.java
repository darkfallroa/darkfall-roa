// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.inputresponse.SFInputResponse;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.jni.SFJNStub;
import spenefett.windowresponse.SFWindowResponse;

public class cze {
    private boolean nP = false;
    public static final int eie = 1;
    public static final int eif = 2;
    public static final int eig = 8;
    public static final int eih = 16;
    public static final int eii = 0;
    public static final int eij = 1;
    public static final int eik = 0;
    public static final int eil = 1;
    public static final int eim = 2;
    protected static cze ein = null;
    protected static SFJNStub eio = null;

    public static cze ams() {
        if (ein == null) {
            ein = new cze();
            eio = new SFJNStub();
        }
        return ein;
    }

    public void h(String string, int n2, int n3) {
        eio.be_addModule(string, n2, n3);
    }

    public boolean m(String string, int n2) {
        return eio.be_attachPipe(string, n2);
    }

    public boolean i(String string, int n2, int n3) {
        return eio.be_couplePipes(string, n2, n3);
    }

    public void errorExit(String string) {
        eio.be_errorExit(string);
    }

    public int gi(String string) {
        return eio.be_getEngineModuleID(string);
    }

    public Object[] mY(int n2) {
        return eio.be_getFromPipe(n2);
    }

    public Object[] amt() {
        return eio.be_getErrorObjects();
    }

    public SFMessageBase[] amu() {
        return eio.be_getMessages();
    }

    public void m(String[] stringArray) {
        eio.be_getModuleNames(stringArray);
    }

    public SFNodeInfo[] getNodeInfoObjects() {
        return eio.be_getNodeInfoObjects();
    }

    public int amv() {
        return eio.be_getNumberOfRegisteredModules();
    }

    public boolean hasProxy(Object object) {
        return eio.be_hasProxy(object);
    }

    public int initialize(int n2, int n3, Object object) {
        return eio.be_initialize(n2, n3, object);
    }

    public void amw() {
        eio.be_initModules();
    }

    public void d(int n2, String string, String string2) {
        eio.be_logMessage(n2, string, string2);
    }

    public SFMiddlewareMessage[] amx() {
        return eio.be_receiveMiddlewareMessages();
    }

    public SFResourceResponseBase[] amy() {
        return eio.be_receiveResourceResponses();
    }

    public SFResponseBase[] amz() {
        return eio.be_receiveResponses();
    }

    public SFInputResponse[] amA() {
        return eio.be_receiveInputResponses();
    }

    public SFAIResponseBase[] amB() {
        return eio.be_receiveAIResponses();
    }

    public SFWindowResponse[] amC() {
        return eio.be_receiveWindowResponses();
    }

    public SFRenderResponseBase[] amD() {
        return eio.be_receiveRenderResponses();
    }

    public int b(String string, String string2, int n2) {
        return eio.be_requestPipe(string, string2, n2);
    }

    public int run(int n2) {
        return eio.be_run(n2);
    }

    public void a(int n2, float f2, float f3, int n3) {
        eio.be_runModule(n2, f2, f3, n3);
    }

    public void send(Object[] objectArray) {
        eio.be_send(objectArray);
    }

    public void send(Object[] objectArray, int n2) {
        eio.be_send(objectArray, n2);
    }

    public void shutdown() {
        eio.be_shutdown();
    }

    public void mZ(int n2) {
        eio.be_startInitModule(n2);
    }

    public boolean tryConvert(int n2, Object object) {
        return eio.be_tryConvert(n2, object);
    }

    public void setLoadScreenVisible(boolean bl2) {
        eio.be_setLoadScreenVisible(bl2);
    }

    public boolean fileExists(String string) {
        return eio.be_fileExists(string);
    }

    public byte[] readFile(String string) {
        return eio.be_readFile(string);
    }

    public byte[] readConfigurationFile(String string) {
        return eio.be_readConfigurationFile(string);
    }

    public int getFileTime(String string) {
        return eio.be_getFileTime(string);
    }

    public boolean writeConfigurationFile(String string, boolean bl2, byte[] byArray) {
        return eio.be_writeConfigurationFile(string, bl2, byArray);
    }
}

