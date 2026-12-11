package com.amazonaws.services.s3.model;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ExtraMaterialsDescription implements Serializable {
    public static final ExtraMaterialsDescription NONE = new ExtraMaterialsDescription(Collections.EMPTY_MAP);
    public final Map<String, String> extra;
    public final ConflictResolution resolve;

    /* JADX INFO: renamed from: com.amazonaws.services.s3.model.ExtraMaterialsDescription$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution;

        static {
            int[] iArr = new int[ConflictResolution.values().length];
            $SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution = iArr;
            try {
                ConflictResolution conflictResolution = ConflictResolution.FAIL_FAST;
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = $SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution;
                ConflictResolution conflictResolution2 = ConflictResolution.OVERRIDDEN;
                iArr2[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = $SwitchMap$com$amazonaws$services$s3$model$ExtraMaterialsDescription$ConflictResolution;
                ConflictResolution conflictResolution3 = ConflictResolution.OVERRIDE;
                iArr3[1] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum ConflictResolution {
        FAIL_FAST,
        OVERRIDE,
        OVERRIDDEN
    }

    public ExtraMaterialsDescription(Map<String, String> map) {
        this(map, ConflictResolution.FAIL_FAST);
    }

    public ExtraMaterialsDescription(Map<String, String> map, ConflictResolution conflictResolution) {
        if (map == null || conflictResolution == null) {
            throw new IllegalArgumentException();
        }
        this.extra = Collections.unmodifiableMap(new HashMap(map));
        this.resolve = conflictResolution;
    }

    public ConflictResolution getConflictResolution() {
        return this.resolve;
    }

    public Map<String, String> getMaterialDescription() {
        return this.extra;
    }

    public Map<String, String> mergeInto(Map<String, String> map) {
        HashMap map2;
        if (this.extra.size() == 0) {
            return map;
        }
        if (map == null || map.size() == 0) {
            return this.extra;
        }
        int iOrdinal = this.resolve.ordinal();
        if (iOrdinal == 0) {
            int size = this.extra.size() + map.size();
            HashMap map3 = new HashMap(map);
            map3.putAll(this.extra);
            if (size == map3.size()) {
                return Collections.unmodifiableMap(map3);
            }
            throw new IllegalArgumentException("The supplemental material descriptions contains conflicting entries");
        }
        if (iOrdinal == 1) {
            map2 = new HashMap(map);
            map = this.extra;
        } else {
            if (iOrdinal != 2) {
                throw new UnsupportedOperationException();
            }
            map2 = new HashMap(this.extra);
        }
        map2.putAll(map);
        return Collections.unmodifiableMap(map2);
    }
}
