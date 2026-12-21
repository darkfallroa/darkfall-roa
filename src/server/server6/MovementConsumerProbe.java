
public final class MovementConsumerProbe extends gcu {
    public Object received;
    public MovementConsumerProbe() { super(false); }
    @Override public void a(mq value) { received = value; }
}
