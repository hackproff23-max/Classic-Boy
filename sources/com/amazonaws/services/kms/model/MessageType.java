package com.amazonaws.services.kms.model;

import d.a.a.a.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum MessageType {
    RAW("RAW"),
    DIGEST("DIGEST");

    public static final Map<String, MessageType> enumMap;
    public String value;

    static {
        HashMap map = new HashMap();
        enumMap = map;
        map.put("RAW", RAW);
        enumMap.put("DIGEST", DIGEST);
    }

    MessageType(String str) {
        this.value = str;
    }

    public static MessageType fromValue(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("Value cannot be null or empty!");
        }
        if (enumMap.containsKey(str)) {
            return enumMap.get(str);
        }
        throw new IllegalArgumentException(a.a("Cannot create enum from ", str, " value!"));
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
