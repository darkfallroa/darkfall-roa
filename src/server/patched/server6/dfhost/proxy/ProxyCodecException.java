package dfhost.proxy;


public class ProxyCodecException extends Exception {
    private static final long serialVersionUID = 1L;

    public ProxyCodecException(String message) {
        super(message);
    }

    public ProxyCodecException(String message, Throwable cause) {
        super(message, cause);
    }
}
