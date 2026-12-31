package eu.minevalley.proxima.api.database;

import lombok.Getter;
import redis.clients.jedis.UnifiedJedis;

import javax.annotation.Nonnull;
import java.util.function.Consumer;

@SuppressWarnings("unused")
public final class Redis {

    /**
     * Gets the client to execute commands and publish messages.
     * <p>
     * <b>Note:</b> The client is shared between all modules and must not be closed.
     * To receive messages, use {@link Redis#subscribe(String, Consumer)} instead of the subscribe methods of the client.
     *
     * @return the shared client
     */
    @Getter(onMethod_ = {@Nonnull})
    private static UnifiedJedis client;

    private static RedisSubscriptions subscriptions;

    /**
     * Subscribes to the given channel. The handler is called for every message that is published to this channel.
     * If the connection is lost, the subscription is restored automatically.
     * <p>
     * <b>Note:</b> The handler is not called on the main thread. It must not block, since all modules share the same thread.
     *
     * @param channel the channel to subscribe to
     * @param handler the handler to call with the content of each message
     * @return the {@link Registration} to remove the handler, should be closed when the module is disabled
     */
    @Nonnull
    public static Registration subscribe(@Nonnull String channel, @Nonnull Consumer<String> handler) {
        return subscriptions.subscribe(channel, handler);
    }

    /**
     * Registers a listener that is called every time the connection was lost and has been restored.
     * Messages that are published in the meantime are not received. Therefore, the listener should be used to refresh local data, e.g. by clearing a cache.
     * <p>
     * <b>Note:</b> The listener is not called on the main thread, and it is not called when the connection is established for the first time.
     *
     * @param listener the listener to call after the connection has been restored
     * @return the {@link Registration} to remove the listener, should be closed when the module is disabled
     */
    @Nonnull
    public static Registration onResync(@Nonnull Runnable listener) {
        return subscriptions.onResync(listener);
    }
}