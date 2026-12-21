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

public class nsf {
    private boolean jcl = false;
    public static final int bvls = 1;
    public static final int bvlt = 2;
    public static final int bvlu = 8;
    public static final int bvlv = 16;
    public static final int bvlw = 0;
    public static final int bvlx = 1;
    public static final int bvly = 0;
    public static final int bvlz = 1;
    public static final int bvma = 2;
    protected static nsf bvmb = null;
    protected static SFJNStub bvmc = null;

    public static nsf sum() {
        if (bvmb == null) {
            bvmb = new nsf();
            bvmc = new SFJNStub();
        }
        return bvmb;
    }

    public void aan(String string, int n, int n2) {
        bvmc.be_addModule(string, n, n2);
    }

    public boolean abn(String string, int n) {
        return bvmc.be_attachPipe(string, n);
    }

    public boolean aao(String string, int n, int n2) {
        return bvmc.be_couplePipes(string, n, n2);
    }

    public void errorExit(String string) {
        bvmc.be_errorExit(string);
    }

    public int bug(String string) {
        return bvmc.be_getEngineModuleID(string);
    }

    public Object[] eap(int n) {
        return bvmc.be_getFromPipe(n);
    }

    public Object[] sun() {
        return bvmc.be_getErrorObjects();
    }

    public SFMessageBase[] suo() {
        return bvmc.be_getMessages();
    }

    public void acc(String[] stringArray) {
        bvmc.be_getModuleNames(stringArray);
    }

    public SFNodeInfo[] getNodeInfoObjects() {
        return bvmc.be_getNodeInfoObjects();
    }

    public int sup() {
        return bvmc.be_getNumberOfRegisteredModules();
    }

    public boolean hasProxy(Object object) {
        return bvmc.be_hasProxy(object);
    }

    public int initialize(int n, int n2, Object object) {
        return bvmc.be_initialize(n, n2, object);
    }

    public void suq() {
        bvmc.be_initModules();
    }

    public void aax(int n, String string, String string2) {
        bvmc.be_logMessage(n, string, string2);
    }

    public SFMiddlewareMessage[] sur() {
        return bvmc.be_receiveMiddlewareMessages();
    }

    public SFResourceResponseBase[] sus() {
        return bvmc.be_receiveResourceResponses();
    }

    public SFResponseBase[] sut() {
        return bvmc.be_receiveResponses();
    }

    public SFInputResponse[] suu() {
        return bvmc.be_receiveInputResponses();
    }

    public SFAIResponseBase[] suv() {
        return bvmc.be_receiveAIResponses();
    }

    public SFWindowResponse[] suw() {
        return bvmc.be_receiveWindowResponses();
    }

    public SFRenderResponseBase[] sux() {
        return bvmc.be_receiveRenderResponses();
    }

    public boolean aaa(byte[] byArray, int n, int n2) {
        return bvmc.be_sendVoiceUDPFrame(byArray, n, n2);
    }

    public boolean sendVoiceUDPFrame(byte[] byArray, int n, int n2, int n3) {
        return bvmc.be_sendVoiceUDPFrame(byArray, n, n2, n3);
    }

    public int pollVoiceUDPFrame(byte[] byArray, int[] nArray, long[] lArray) {
        return bvmc.be_pollVoiceUDPFrame(byArray, nArray, lArray);
    }

    public int pollVoiceUDPFrameUp(byte[] byArray, int[] nArray, long[] lArray) {
        return bvmc.be_pollVoiceUDPFrameUp(byArray, nArray, lArray);
    }

    public boolean sendVoiceUDPFrameDown(int n, long l, byte[] byArray, int n2, int n3, int n4) {
        return bvmc.be_sendVoiceUDPFrameDown(n, l, byArray, n2, n3, n4);
    }

    public void setVoiceRouting(long l, int[] nArray) {
        bvmc.be_setVoiceRouting(l, nArray);
    }

    public void clearVoiceRouting(long l) {
        bvmc.be_clearVoiceRouting(l);
    }

    public void setVoiceRoutingWithParty(long l, int[] nArray, int[] nArray2) {
        bvmc.be_setVoiceRoutingWithParty(l, nArray, nArray2);
    }

    public void clearAllVoiceRouting() {
        bvmc.be_clearAllVoiceRouting();
    }

    public void setUDPVoiceDirectHook(long l) {
        bvmc.be_setUDPVoiceDirectHook(l);
    }

    public int aaf(String string, String string2, int n) {
        return bvmc.be_requestPipe(string, string2, n);
    }

    public int run(int n) {
        return bvmc.be_run(n);
    }

    public void aaa(int n, float f, float f2, int n2) {
        bvmc.be_runModule(n, f, f2, n2);
    }

    public void send(Object[] objectArray) {
        bvmc.be_send(objectArray);
    }

    public void send(Object[] objectArray, int n) {
        bvmc.be_send(objectArray, n);
    }

    public void shutdown() {
        bvmc.be_shutdown();
    }

    public void eaq(int n) {
        bvmc.be_startInitModule(n);
    }

    public boolean tryConvert(int n, Object object) {
        return bvmc.be_tryConvert(n, object);
    }

    public void setLoadScreenVisible(boolean bl) {
        bvmc.be_setLoadScreenVisible(bl);
    }

    public boolean fileExists(String string) {
        return bvmc.be_fileExists(string);
    }

    public byte[] readFile(String string) {
        return bvmc.be_readFile(string);
    }

    public byte[] readConfigurationFile(String string) {
        return bvmc.be_readConfigurationFile(string);
    }

    public int getFileTime(String string) {
        return bvmc.be_getFileTime(string);
    }

    public boolean writeConfigurationFile(String string, boolean bl, byte[] byArray) {
        return bvmc.be_writeConfigurationFile(string, bl, byArray);
    }

    public String getCharacterConfigPath() {
        return bvmc.be_getCharacterConfigPath();
    }
}

