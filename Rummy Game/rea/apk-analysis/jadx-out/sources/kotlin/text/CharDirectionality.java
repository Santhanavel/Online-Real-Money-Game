package kotlin.text;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.f0;

/* JADX INFO: compiled from: CharDirectionality.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum CharDirectionality {
    UNDEFINED(-1),
    LEFT_TO_RIGHT(0),
    RIGHT_TO_LEFT(1),
    RIGHT_TO_LEFT_ARABIC(2),
    EUROPEAN_NUMBER(3),
    EUROPEAN_NUMBER_SEPARATOR(4),
    EUROPEAN_NUMBER_TERMINATOR(5),
    ARABIC_NUMBER(6),
    COMMON_NUMBER_SEPARATOR(7),
    NONSPACING_MARK(8),
    BOUNDARY_NEUTRAL(9),
    PARAGRAPH_SEPARATOR(10),
    SEGMENT_SEPARATOR(11),
    WHITESPACE(12),
    OTHER_NEUTRALS(13),
    LEFT_TO_RIGHT_EMBEDDING(14),
    LEFT_TO_RIGHT_OVERRIDE(15),
    RIGHT_TO_LEFT_EMBEDDING(16),
    RIGHT_TO_LEFT_OVERRIDE(17),
    POP_DIRECTIONAL_FORMAT(18);

    private final int value;
    public static final b Companion = new b(null);
    private static final kotlin.f<Map<Integer, CharDirectionality>> directionalityMap$delegate = kotlin.h.a(a.a);

    /* JADX INFO: compiled from: CharDirectionality.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<Map<Integer, ? extends CharDirectionality>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<Integer, CharDirectionality> c() {
            CharDirectionality[] charDirectionalityArrValues = CharDirectionality.values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.x.i.b(f0.a(charDirectionalityArrValues.length), 16));
            int length = charDirectionalityArrValues.length;
            int i = 0;
            while (i < length) {
                CharDirectionality charDirectionality = charDirectionalityArrValues[i];
                i++;
                linkedHashMap.put(Integer.valueOf(charDirectionality.getValue()), charDirectionality);
            }
            return linkedHashMap;
        }
    }

    /* JADX INFO: compiled from: CharDirectionality.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }
    }

    CharDirectionality(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
