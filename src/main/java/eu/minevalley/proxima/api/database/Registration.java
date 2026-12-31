package eu.minevalley.proxima.api.database;

import java.util.function.Consumer;

/**
 * A registration represents a registered handler or listener and is used to remove it.
 *
 * @see Redis#subscribe(String, Consumer)
 * @see Redis#onResync(Runnable)
 */
public interface Registration extends AutoCloseable {

    /**
     * Removes the registered handler or listener. If it was already removed, nothing happens.
     */
    @Override
    void close();
}