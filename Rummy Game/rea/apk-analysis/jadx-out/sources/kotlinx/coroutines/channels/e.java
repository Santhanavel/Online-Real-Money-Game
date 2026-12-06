package kotlinx.coroutines.channels;

import kotlinx.coroutines.internal.f0;

/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface e<E> extends w<E>, s<E> {
    public static final a R = a.a;

    /* JADX INFO: compiled from: Channel.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f5886b = f0.b("kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);

        private a() {
        }

        public final int a() {
            return f5886b;
        }
    }
}
