package com.google.api;

import com.google.protobuf.x;

/* JADX INFO: loaded from: classes2.dex */
public enum BackendRule$PathTranslation implements x.c {
    PATH_TRANSLATION_UNSPECIFIED(0),
    CONSTANT_ADDRESS(1),
    APPEND_PATH_TO_ADDRESS(2),
    UNRECOGNIZED(-1);

    public static final int APPEND_PATH_TO_ADDRESS_VALUE = 2;
    public static final int CONSTANT_ADDRESS_VALUE = 1;
    public static final int PATH_TRANSLATION_UNSPECIFIED_VALUE = 0;
    private static final x.d<BackendRule$PathTranslation> internalValueMap = new x.d<BackendRule$PathTranslation>() { // from class: com.google.api.BackendRule$PathTranslation.a
        @Override // com.google.protobuf.x.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public BackendRule$PathTranslation a(int i) {
            return BackendRule$PathTranslation.forNumber(i);
        }
    };
    private final int value;

    private static final class b implements x.e {
        static final x.e a = new b();

        private b() {
        }

        @Override // com.google.protobuf.x.e
        public boolean a(int i) {
            return BackendRule$PathTranslation.forNumber(i) != null;
        }
    }

    BackendRule$PathTranslation(int i) {
        this.value = i;
    }

    public static BackendRule$PathTranslation forNumber(int i) {
        if (i == 0) {
            return PATH_TRANSLATION_UNSPECIFIED;
        }
        if (i == 1) {
            return CONSTANT_ADDRESS;
        }
        if (i != 2) {
            return null;
        }
        return APPEND_PATH_TO_ADDRESS;
    }

    public static x.d<BackendRule$PathTranslation> internalGetValueMap() {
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
    public static BackendRule$PathTranslation valueOf(int i) {
        return forNumber(i);
    }
}
