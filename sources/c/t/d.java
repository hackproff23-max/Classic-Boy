package c.t;

import com.portableandroid.classicboy.SQLite.UserRoomDatabase_Impl;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public final ReentrantReadWriteLock a = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadLocal<Integer> f1459b = new ThreadLocal<>();

    public d() {
        new ConcurrentHashMap();
        new c((UserRoomDatabase_Impl) this, new HashMap(0), new HashMap(0), "ScanPath_table");
    }
}
