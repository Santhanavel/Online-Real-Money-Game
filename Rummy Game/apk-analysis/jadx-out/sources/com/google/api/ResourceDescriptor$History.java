package com.google.api;

import com.google.protobuf.x;

/* JADX INFO: loaded from: classes2.dex */
public enum ResourceDescriptor$History implements x.c {
    HISTORY_UNSPECIFIED(0),
    ORIGINALLY_SINGLE_PATTERN(1),
    FUTURE_MULTI_PATTERN(2),
    UNRECOGNIZED(-1);

    public static final int FUTURE_MULTI_PATTERN_VALUE = 2;
    public static final int HISTORY_UNSPECIFIED_VALUE = 0;
    public static final int ORIGINALLY_SINGLE_PATTERN_VALUE = 1;
    private static final x.d<ResourceDescriptor$History> internalValueMap = new x.d<ResourceDescriptor$History>() { // from class: com.google.api.ResourceDescriptor$History.a
        @Override // com.google.protobuf.x.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResourceDescriptor$History a(int i) {
            return ResourceDescriptor$History.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements x.e {
        static final x.e a = new b();

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean a(int i) {
            return ResourceDescriptor$History.forNumber(i) != null;
        }
    }

    ResourceDescriptor$History(int i) {
        this.value = i;
    }

    public static ResourceDescriptor$History forNumber(int i) {
        if (i == 0) {
            return HISTORY_UNSPECIFIED;
        }
        if (i == 1) {
            return ORIGINALLY_SINGLE_PATTERN;
        }
        if (i != 2) {
            return null;
        }
        return FUTURE_MULTI_PATTERN;
    }

    public static x.d<ResourceDescriptor$History> internalGetValueMap() {
        return internalValueMap;
    }

    public static x.e internalGetVerifier() {
        return b.a;
    }

    @Override // com.google.protobuf.x.c
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static ResourceDescriptor$History valueOf(int i) {
        return forNumber(i);
    }
}
