package com.amazonaws.mobileconnectors.s3.transfermanager;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class PauseResult<T> {
    public final T infoToResume;
    public final PauseStatus pauseStatus;

    public PauseResult(PauseStatus pauseStatus) {
        this(pauseStatus, null);
    }

    public PauseResult(PauseStatus pauseStatus, T t) {
        if (pauseStatus == null) {
            throw new IllegalArgumentException();
        }
        this.pauseStatus = pauseStatus;
        this.infoToResume = t;
    }

    public T getInfoToResume() {
        return this.infoToResume;
    }

    public PauseStatus getPauseStatus() {
        return this.pauseStatus;
    }
}
