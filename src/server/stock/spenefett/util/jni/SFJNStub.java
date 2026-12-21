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
import spenefett.util.SFGameTime;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.windowresponse.SFWindowResponse;

public class SFJNStub {
    private boolean nP = false;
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

    public static native void setCursorVisible(boolean var0);

    public static native int getCursorType();

    public static native void setCursorType(int var0);

    public static native boolean isMouseCaptured();

    public static native void setNewInputMethod(boolean var0);

    public static native int getSystemInfo(int var0);

    public void be_addModule(String string, int n2, int n3) {
    }

    public boolean be_attachPipe(String string, int n2) {
        return true;
    }

    public boolean be_couplePipes(String string, int n2, int n3) {
        return true;
    }

    public void be_errorExit(String string) {
        this.errorExit(string);
    }

    public int be_getEngineModuleID(String string) {
        return 1;
    }

    public Object[] be_getFromPipe(int n2) {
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

    public int be_initialize(int n2, int n3, Object object) {
        if (!this.nP && !hip.bqD()) {
            System.loadLibrary("SFClient");
            return this.initialize(n2, n3, object);
        }
        return 2;
    }

    public void be_initModules() {
    }

    public void be_logMessage(int n2, String string, String string2) {
        this.log(n2, string, string2);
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

    public int be_requestPipe(String string, String string2, int n2) {
        return 1;
    }

    public int be_run(int n2) {
        return this.run(n2);
    }

    public void be_runModule(int n2, float f2, float f3, int n3) {
    }

    public void be_send(Object[] objectArray) {
        this.send(objectArray);
    }

    public void be_send(Object[] objectArray, int n2) {
        this.send(objectArray, n2);
    }

    public void be_shutdown() {
        this.shutdown();
    }

    public void be_startInitModule(int n2) {
    }

    public SFGameTime be_tick() {
        return this.tick();
    }

    public void be_setLoadScreenVisible(boolean bl2) {
        this.setLoadScreenVisible(bl2);
    }

    public boolean be_tryConvert(int n2, Object object) {
        return this.tryConvert(n2, object);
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

    public boolean be_writeConfigurationFile(String string, boolean bl2, byte[] byArray) {
        return this.writeConfigurationFile(string, bl2, byArray);
    }
}

