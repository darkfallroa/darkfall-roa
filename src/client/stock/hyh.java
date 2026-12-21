// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Base64;
import java.util.HashMap;
import org.cef.CefClient;
import org.cef.browser.CefBrowser;
import org.cef.browser.CefFrame;
import org.cef.browser.CefRequestContext;
import org.cef.handler.CefLoadHandler;
import org.cef.network.CefRequest;

public class hyh
extends CefClient {
    protected String apck = "";

    public hyd aaa(String string, boolean bl, boolean bl2, CefRequestContext cefRequestContext, long l) {
        return new hyd(this, string, bl2, cefRequestContext, null, null, l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onAfterCreated(CefBrowser cefBrowser) {
        if (cefBrowser == null) {
            return;
        }
        Integer n = cefBrowser.getIdentifier();
        HashMap hashMap = this.browser_;
        synchronized (hashMap) {
            this.browser_.put(n, cefBrowser);
        }
        if (this.lifeSpanHandler_ != null) {
            this.lifeSpanHandler_.onAfterCreated(cefBrowser);
        }
        ((hyd)cefBrowser).mrl();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean doClose(CefBrowser cefBrowser) {
        if (cefBrowser == null) {
            return false;
        }
        cefBrowser.doClose();
        HashMap hashMap = this.browser_;
        synchronized (hashMap) {
            this.browser_.remove(cefBrowser.getIdentifier());
        }
        return true;
    }

    @Override
    public void onStatusMessage(CefBrowser cefBrowser, String string) {
        if (cefBrowser == null) {
            return;
        }
        if (this.displayHandler_ != null && cefBrowser != null) {
            this.displayHandler_.onStatusMessage(cefBrowser, string);
        }
        ((hyd)cefBrowser).azo(string);
    }

    public boolean mrn() {
        return !this.browser_.isEmpty();
    }

    public static String abg(String string, String string2) {
        return "data:" + string + ";base64," + Base64.getEncoder().encodeToString(string2.getBytes());
    }

    @Override
    public void onLoadingStateChange(CefBrowser cefBrowser, boolean bl, boolean bl2, boolean bl3) {
        if (this.loadHandler_ != null && cefBrowser != null) {
            this.loadHandler_.onLoadingStateChange(cefBrowser, bl, bl2, bl3);
        }
        if (!bl && !this.apck.isEmpty()) {
            cefBrowser.loadURL(hyh.abg("text/html", this.apck));
            this.apck = "";
        }
    }

    @Override
    public void onLoadStart(CefBrowser cefBrowser, CefFrame cefFrame, CefRequest.TransitionType transitionType) {
        if (this.loadHandler_ != null && cefBrowser != null) {
            this.loadHandler_.onLoadStart(cefBrowser, cefFrame, transitionType);
        }
    }

    @Override
    public void onLoadEnd(CefBrowser cefBrowser, CefFrame cefFrame, int n) {
        if (this.loadHandler_ != null && cefBrowser != null) {
            this.loadHandler_.onLoadEnd(cefBrowser, cefFrame, n);
        }
        cefFrame.executeJavaScript("var DarkfallBrowser = true;", cefFrame.getURL(), 0);
    }

    @Override
    public void onLoadError(CefBrowser cefBrowser, CefFrame cefFrame, CefLoadHandler.ErrorCode errorCode, String string, String string2) {
        if (this.loadHandler_ != null && cefBrowser != null) {
            this.loadHandler_.onLoadError(cefBrowser, cefFrame, errorCode, string, string2);
        }
        if (errorCode != CefLoadHandler.ErrorCode.ERR_NONE && errorCode != CefLoadHandler.ErrorCode.ERR_ABORTED) {
            this.apck = "<html><head>";
            this.apck = this.apck + "<title>Error while loading</title>";
            this.apck = this.apck + "</head><body>";
            this.apck = this.apck + "<h1>" + String.valueOf((Object)errorCode) + "</h1>";
            this.apck = this.apck + "<h3>Failed to load page</h3>";
            this.apck = this.apck + "<p>" + (string == null ? "" : string) + "</p>";
            this.apck = this.apck + "</body></html>";
            cefBrowser.stopLoad();
        }
    }
}

