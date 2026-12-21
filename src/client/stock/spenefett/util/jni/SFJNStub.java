// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util.jni;

import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.hid.input.util.SFInputEvent;
import spenefett.input.SFInputDeviceInfo;
import spenefett.input.SFInputDeviceObject;
import spenefett.inputresponse.SFInputResponse;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.windowresponse.SFWindowResponse;

public class SFJNStub {
    private boolean jcl = false;
    public static final int MaxObjectsInSend = 5000;
    public static final int MaxObjectsInReceive = 5000;
    public static final int SystemInfoDoubleClickTime = 1;
    public static final int SystemInfoDoubleClickDX = 2;
    public static final int SystemInfoDoubleClickDY = 3;

    public native void log(int var1, String var2, String var3);

    public native SFNodeInfo[] getNodeInfoObjects();

    public native Object[] recvErrorObjects();

    public native SFMessageBase[] recvMessages();

    public native SFResourceResponseBase[] recvResourceResponses();

    public native SFResponseBase[] recvResponses();

    public native SFRenderResponseBase[] recvRenderResponses();

    public native SFAIResponseBase[] recvAIResponses();

    public native boolean tryConvert(int var1, Object var2);

    public native void setLoadScreenVisible(boolean var1);

    public native SFGameTime tick();

    public native int initialize(int var1, int var2, Object var3);

    public native void shutdown();

    public native void errorExit(String var1);

    public native boolean hasProxy(Object var1);

    public native int run(int var1);

    public native void send(Object[] var1);

    public native void send(Object[] var1, int var2);

    public native SFMiddlewareMessage[] recvMiddlewareMessages();

    public native SFInputResponse[] recvInputResponses();

    public native SFWindowResponse[] recvWindowResponses();

    public native boolean sendVoiceUDPFrame(byte[] var1, int var2, int var3, int var4);

    public native int pollVoiceUDPFrame(byte[] var1, int[] var2, long[] var3);

    public native int pollVoiceUDPFrameUp(byte[] var1, int[] var2, long[] var3);

    public native boolean sendVoiceUDPFrameDown(int var1, long var2, byte[] var4, int var5, int var6, int var7);

    public native void setVoiceRouting(long var1, int[] var3);

    public native void clearVoiceRouting(long var1);

    public native void setVoiceRoutingWithParty(long var1, int[] var3, int[] var4);

    public native void clearAllVoiceRouting();

    public native void setUDPVoiceDirectHook(long var1);

    public native boolean fileExists(String var1);

    public native byte[] readFile(String var1);

    public native byte[] readConfigurationFile(String var1);

    public native boolean writeConfigurationFile(String var1, boolean var2, byte[] var3);

    public native int getFileTime(String var1);

    public native int fileNameToID(String var1);

    public native String idToFileName(int var1);

    public static native void sendPosUpdates(long var0, int var2, int[] var3, int[] var4, int var5, long[] var6, boolean[] var7, int[] var8, int[] var9, int[] var10, int[] var11, int[] var12, float[] var13, float[] var14, float[] var15, float[] var16);

    public static native void sendMCPosUpdates(long var0, int var2, long[] var3, boolean[] var4, int[] var5, int[] var6, int[] var7, int[] var8, int[] var9, float[] var10, float[] var11, float[] var12, float[] var13);

    public static native void setLogRequiredLevel(int var0);

    public static native void setProxyDebugLevel(int var0);

    public static native void setProxyAsserts(boolean var0);

    public static native void setLoginRequirement(int var0);

    public static native void disconnectClients(String var0);

    public static native void showOpenFiles();

    public static native void printMemoryStats();

    public static native void setTimeSource(String var0);

    public static native void setTimeDriftRate(int var0);

    public static native boolean setThreadPriority(int var0, int var1);

    public static native long browserCreate();

    public static native String browserGetStatusText(long var0);

    public static native void browserDelete(long var0);

    public static native long browserGetDocumentSize(long var0);

    public static native void browserSetViewport(long var0, int var2, int var3, int var4, int var5);

    public static native void browserNavigate(long var0, String var2);

    public static native void browserSynthesizeMessage(long var0, int var2, int var3, int var4);

    public static native int browserGetCursorType(long var0);

    public static native String startUtils();

    public static native String stopUtils();

    public static native int getInputDeviceCount();

    public static native long getInputDeviceGUID(int var0);

    public static native SFInputDeviceInfo getInputDeviceInfo(long var0);

    public static native int getInputDeviceObjectCount(long var0);

    public static native SFInputDeviceObject getInputDeviceObject(long var0, int var2);

    public static native SFInputEvent[] readDirectInputEvents(long var0);

    public static native SFInputEvent[] readMessageInputEvents();

    public static native int acquire(long var0, boolean var2, boolean var3);

    public static native int release(long var0);

    public static native boolean isAcquired(long var0);

    public static native int getWindowState();

    public static native SFRectangle getWindowRect();

    public static native SFRectangle getClientRect();

    public static native SFPoint getCursorPos();

    public static native void setCursorPos(int var0, int var1);

    public static native String getTitle();

    public static native void setTitle(String var0);

    public static native boolean isCursorVisible();

    public static native boolean isApplicationActive();

    public static native boolean isReconnecting();

    public static native void beginServerTransfer(String var0, String var1, int var2);

    public static native void notifyServerTransferInWorld();

    public static native void setCursorVisible(boolean var0);

    public static native int getCursorType();

    public static native void setCursorType(int var0);

    public static native boolean isMouseCaptured();

    public static native void setNewInputMethod(boolean var0);

    public static native int pollLightningStrikeId();

    public static native float getLightningAzimuth();

    public static native float getLightningDistance();

    public static native int getSystemInfo(int var0);

    public void be_addModule(String string, int n, int n2) {
    }

    public boolean be_attachPipe(String string, int n) {
        return true;
    }

    public boolean be_couplePipes(String string, int n, int n2) {
        return true;
    }

    public void be_errorExit(String string) {
        this.errorExit(string);
    }

    public int be_getEngineModuleID(String string) {
        return 1;
    }

    public Object[] be_getFromPipe(int n) {
        return null;
    }

    public SFMessageBase[] be_getMessages() {
        return this.recvMessages();
    }

    public Object[] be_getErrorObjects() {
        return this.recvErrorObjects();
    }

    public void be_getModuleNames(String[] stringArray) {
    }

    public SFNodeInfo[] be_getNodeInfoObjects() {
        return this.getNodeInfoObjects();
    }

    public int be_getNumberOfRegisteredModules() {
        return 0;
    }

    public boolean be_hasProxy(Object object) {
        return this.hasProxy(object);
    }

    public int be_initialize(int n, int n2, Object object) {
        if (!this.jcl && !SFDarkfallConfig.sal()) {
            System.loadLibrary("SFClient");
            return this.initialize(n, n2, object);
        }
        return 2;
    }

    public void be_initModules() {
    }

    public void be_logMessage(int n, String string, String string2) {
        this.log(n, string, string2);
    }

    public SFMiddlewareMessage[] be_receiveMiddlewareMessages() {
        return this.recvMiddlewareMessages();
    }

    public SFResourceResponseBase[] be_receiveResourceResponses() {
        return this.recvResourceResponses();
    }

    public SFResponseBase[] be_receiveResponses() {
        return this.recvResponses();
    }

    public SFRenderResponseBase[] be_receiveRenderResponses() {
        return this.recvRenderResponses();
    }

    public SFInputResponse[] be_receiveInputResponses() {
        return this.recvInputResponses();
    }

    public SFAIResponseBase[] be_receiveAIResponses() {
        return this.recvAIResponses();
    }

    public SFWindowResponse[] be_receiveWindowResponses() {
        return this.recvWindowResponses();
    }

    public boolean be_sendVoiceUDPFrame(byte[] byArray, int n, int n2) {
        if (byArray == null) {
            return false;
        }
        return this.sendVoiceUDPFrame(byArray, byArray.length, n, n2);
    }

    public boolean be_sendVoiceUDPFrame(byte[] byArray, int n, int n2, int n3) {
        return this.sendVoiceUDPFrame(byArray, n, n2, n3);
    }

    public int be_pollVoiceUDPFrame(byte[] byArray, int[] nArray, long[] lArray) {
        return this.pollVoiceUDPFrame(byArray, nArray, lArray);
    }

    public int be_pollVoiceUDPFrameUp(byte[] byArray, int[] nArray, long[] lArray) {
        return this.pollVoiceUDPFrameUp(byArray, nArray, lArray);
    }

    public boolean be_sendVoiceUDPFrameDown(int n, long l, byte[] byArray, int n2, int n3, int n4) {
        return this.sendVoiceUDPFrameDown(n, l, byArray, n2, n3, n4);
    }

    public void be_setVoiceRouting(long l, int[] nArray) {
        this.setVoiceRouting(l, nArray);
    }

    public void be_clearVoiceRouting(long l) {
        this.clearVoiceRouting(l);
    }

    public void be_setVoiceRoutingWithParty(long l, int[] nArray, int[] nArray2) {
        this.setVoiceRoutingWithParty(l, nArray, nArray2);
    }

    public void be_clearAllVoiceRouting() {
        this.clearAllVoiceRouting();
    }

    public void be_setUDPVoiceDirectHook(long l) {
        this.setUDPVoiceDirectHook(l);
    }

    public int be_requestPipe(String string, String string2, int n) {
        return 1;
    }

    public int be_run(int n) {
        return this.run(n);
    }

    public void be_runModule(int n, float f, float f2, int n2) {
    }

    public void be_send(Object[] objectArray) {
        this.send(objectArray);
    }

    public void be_send(Object[] objectArray, int n) {
        this.send(objectArray, n);
    }

    public void be_shutdown() {
        this.shutdown();
    }

    public void be_startInitModule(int n) {
    }

    public SFGameTime be_tick() {
        return this.tick();
    }

    public void be_setLoadScreenVisible(boolean bl) {
        this.setLoadScreenVisible(bl);
    }

    public boolean be_tryConvert(int n, Object object) {
        return this.tryConvert(n, object);
    }

    public boolean be_fileExists(String string) {
        return this.fileExists(string);
    }

    public byte[] be_readFile(String string) {
        return this.readFile(string);
    }

    public byte[] be_readConfigurationFile(String string) {
        return this.readConfigurationFile(string);
    }

    public int be_getFileTime(String string) {
        return this.getFileTime(string);
    }

    public boolean be_writeConfigurationFile(String string, boolean bl, byte[] byArray) {
        return this.writeConfigurationFile(string, bl, byArray);
    }

    public native String getCharacterConfigPath();

    public String be_getCharacterConfigPath() {
        return this.getCharacterConfigPath();
    }

    public static float[] getSinglelineTextSize(kbp kbp2, String string) {
        return SFJNStub.getMultilineTextSize(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd, string, 999999, 0);
    }

    public static float[] getSinglelineTextSize(String string, int n, int n2, boolean bl, String string2) {
        return SFJNStub.getMultilineTextSize(string, n, n2, bl, string2, 999999, 0);
    }

    public static float[] getMultilineTextSize(String string, int n, int n2, boolean bl, String string2, int n3, int n4) {
        return SFJNStub.imgui_getMultilineTextSize(string, n, n2, bl, string2, n3, n4);
    }

    public static native float[] imgui_getMultilineTextSize(String var0, int var1, int var2, boolean var3, String var4, int var5, int var6);

    public static native int getAvailVirtual();

    public static native void setGUIScaling(float var0, boolean var1);

    public static native float getGUIScaling();

    public static native void quadParticleSystemDelete(long var0);

    public static native void quadParticleSystemMove(long var0, float var2, float var3, float var4);

    public static native void mapNativeAddresses(int var0, long var1, long[] var3);

    public static native int getMaxFPS();

    public static native void setMaxFPS(int var0);

    public static native void setBackgroundFrameCapEnabled(boolean var0);

    public static native long allocateLastingGUID();

    public static native void onPaintBrowser(long var0, int var2, int var3, int var4, int var5, long var6, int var8, int var9);

    public static native String getRegistryValue(String var0);

    public static native void ImeUi_SetCaretPosition(int var0, int var1, int var2);
}

