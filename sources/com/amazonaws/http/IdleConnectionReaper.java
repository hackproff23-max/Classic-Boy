package com.amazonaws.http;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ClientConnectionManager;

/* JADX INFO: loaded from: classes.dex */
public final class IdleConnectionReaper extends Thread {
    public static final int MINUTE_IN_SECONDS = 60;
    public static final int PERIOD_MILLISECONDS = 60000;
    public static IdleConnectionReaper instance;
    public volatile boolean shuttingDown;
    public static final ArrayList<ClientConnectionManager> CONNECTION_MANAGERS = new ArrayList<>();
    public static final Log log = LogFactory.getLog(IdleConnectionReaper.class);

    public IdleConnectionReaper() {
        super("java-sdk-http-connection-reaper");
        setDaemon(true);
    }

    private void markShuttingDown() {
        this.shuttingDown = true;
    }

    public static synchronized boolean registerConnectionManager(ClientConnectionManager clientConnectionManager) {
        if (instance == null) {
            IdleConnectionReaper idleConnectionReaper = new IdleConnectionReaper();
            instance = idleConnectionReaper;
            idleConnectionReaper.start();
        }
        return CONNECTION_MANAGERS.add(clientConnectionManager);
    }

    public static synchronized boolean removeConnectionManager(ClientConnectionManager clientConnectionManager) {
        boolean zRemove;
        zRemove = CONNECTION_MANAGERS.remove(clientConnectionManager);
        if (CONNECTION_MANAGERS.isEmpty()) {
            shutdown();
        }
        return zRemove;
    }

    public static synchronized boolean shutdown() {
        boolean z;
        if (instance != null) {
            instance.markShuttingDown();
            instance.interrupt();
            CONNECTION_MANAGERS.clear();
            instance = null;
            z = true;
        } else {
            z = false;
        }
        return z;
    }

    public static synchronized int size() {
        return CONNECTION_MANAGERS.size();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        List list;
        while (!this.shuttingDown) {
            try {
                Thread.sleep(60000L);
                synchronized (IdleConnectionReaper.class) {
                    try {
                        list = (List) CONNECTION_MANAGERS.clone();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    try {
                        ((ClientConnectionManager) it.next()).closeIdleConnections(60L, TimeUnit.SECONDS);
                    } catch (Exception e2) {
                        log.warn("Unable to close idle connections", e2);
                    }
                }
            } catch (Throwable th2) {
                log.debug("Reaper thread: ", th2);
            }
        }
        log.debug("Shutting down reaper thread.");
    }
}
