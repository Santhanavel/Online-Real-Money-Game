package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionRegistryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f4957b = true;
    private static volatile o c;
    static final o d = new o(true);
    private final Map<a, GeneratedMessageLite.e<?, ?>> a;

    /* JADX INFO: compiled from: ExtensionRegistryLite.java */
    private static final class a {
        private final Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f4958b;

        a(Object obj, int i) {
            this.a = obj;
            this.f4958b = i;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.f4958b == aVar.f4958b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.a) * 65535) + this.f4958b;
        }
    }

    o() {
        this.a = new HashMap();
    }

    public static o b() {
        o oVarA = c;
        if (oVarA == null) {
            synchronized (o.class) {
                oVarA = c;
                if (oVarA == null) {
                    oVarA = f4957b ? n.a() : d;
                    c = oVarA;
                }
            }
        }
        return oVarA;
    }

    public <ContainingType extends n0> GeneratedMessageLite.e<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (GeneratedMessageLite.e) this.a.get(new a(containingtype, i));
    }

    o(boolean z) {
        this.a = Collections.emptyMap();
    }
}
