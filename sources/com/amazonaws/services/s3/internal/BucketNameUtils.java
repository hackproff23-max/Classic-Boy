package com.amazonaws.services.s3.internal;

import com.amazonaws.services.s3.model.InstructionFileId;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public enum BucketNameUtils {
    ;

    public static final Pattern IP_ADDRESS_PATTERN = Pattern.compile("(\\d+\\.){3}\\d+");
    public static final int MAX_BUCKET_NAME_LENGTH = 63;
    public static final int MIN_BUCKET_NAME_LENGTH = 3;

    public static boolean exception(boolean z, String str) {
        if (z) {
            throw new IllegalArgumentException(str);
        }
        return false;
    }

    public static boolean isDNSBucketName(String str) {
        return isValidV2BucketName(str);
    }

    public static boolean isValidV2BucketName(String str) {
        return isValidV2BucketName(str, false);
    }

    public static boolean isValidV2BucketName(String str, boolean z) {
        String str2;
        if (str == null) {
            str2 = "Bucket name cannot be null";
        } else if (str.length() < 3 || str.length() > 63) {
            str2 = "Bucket name should be between 3 and 63 characters long";
        } else if (IP_ADDRESS_PATTERN.matcher(str).matches()) {
            str2 = "Bucket name must not be formatted as an IP Address";
        } else {
            int i = 0;
            char c2 = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    str2 = "Bucket name should not contain uppercase characters";
                } else if (cCharAt == ' ' || cCharAt == '\t' || cCharAt == '\r' || cCharAt == '\n') {
                    str2 = "Bucket name should not contain white space";
                } else if (cCharAt == '.') {
                    if (c2 == 0) {
                        str2 = "Bucket name should not begin with a period";
                    } else if (c2 == '.') {
                        str2 = "Bucket name should not contain two adjacent periods";
                    } else {
                        if (c2 == '-') {
                            return exception(z, "Bucket name should not contain dashes next to periods");
                        }
                        i++;
                        c2 = cCharAt;
                    }
                } else if (cCharAt == '-') {
                    if (c2 == '.') {
                        return exception(z, "Bucket name should not contain dashes next to periods");
                    }
                    if (c2 == 0) {
                        str2 = "Bucket name should not begin with a '-'";
                    } else {
                        i++;
                        c2 = cCharAt;
                    }
                } else if (cCharAt < '0' || ((cCharAt > '9' && cCharAt < 'a') || cCharAt > 'z')) {
                    str2 = "Bucket name should not contain '" + cCharAt + "'";
                } else {
                    i++;
                    c2 = cCharAt;
                }
            }
            if (c2 != '.' && c2 != '-') {
                return !str.contains(InstructionFileId.DOT);
            }
            str2 = "Bucket name should not end with '-' or '.'";
        }
        return exception(z, str2);
    }

    public static void validateBucketName(String str) {
        isValidV2BucketName(str, true);
    }
}
