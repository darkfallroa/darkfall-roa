// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.cef.CefApp;
import org.cef.callback.CefCommandLine;
import org.cef.handler.CefAppHandlerAdapter;

class hjo
extends CefAppHandlerAdapter {
    hjo(hjm hjm2, String[] stringArray) {
        super(stringArray);
    }

    @Override
    public void stateHasChanged(CefApp.CefAppState cefAppState) {
        if (cefAppState == CefApp.CefAppState.TERMINATED) {
            nhv.aav(5, "SFBrowser", "CefApp state TERMINATED");
        }
    }

    @Override
    public void onBeforeCommandLineProcessing(String string, CefCommandLine cefCommandLine) {
        cefCommandLine.appendArgument("disable-gpu");
        cefCommandLine.appendArgument("disable-gpu-compositing");
        cefCommandLine.appendArgument("disable-webgl");
        cefCommandLine.appendArgument("in-process-gpu");
        cefCommandLine.appendArgument("no-sandbox");
        cefCommandLine.appendArgument("disable-software-rasterizer");
        cefCommandLine.appendArgument("disable-extensions");
        cefCommandLine.appendArgument("off-screen-rendering-enabled");
        cefCommandLine.appendArgument("disable-threaded-scrolling");
        cefCommandLine.appendArgument("disable-pinch");
        cefCommandLine.appendArgument("disable-smooth-scrolling");
    }
}

