package com.amazonaws.services.cognitoidentity.model;

import d.a.a.a.a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum RoleMappingType {
    Token("Token"),
    Rules("Rules");

    public static final Map<String, RoleMappingType> enumMap;
    public String value;

    static {
        HashMap map = new HashMap();
        enumMap = map;
        map.put("Token", Token);
        enumMap.put("Rules", Rules);
    }

    RoleMappingType(String str) {
        this.value = str;
    }

    public static RoleMappingType fromValue(String str) {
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
