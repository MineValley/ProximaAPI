package eu.minevalley.proxima.api.database;

import javax.annotation.Nonnull;
import java.util.function.Consumer;

/**
 * This interface manages the subscriptions to Redis channels.
 * It is implemented internally and not meant to be used by modules. Use {@link Redis} instead.
 */
public interface RedisSubscriptions {

    @Nonnull
    Registration subscribe(String channel, Consumer<String> handler);

    @Nonnull
    Registration onResync(Runnable listener);
}