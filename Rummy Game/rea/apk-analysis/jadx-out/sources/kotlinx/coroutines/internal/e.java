package kotlinx.coroutines.internal;

import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: ExceptionsConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
@IgnoreJRERequirement
final class e extends h {
    public static final e a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f6007b = new a();

    /* JADX INFO: compiled from: ExceptionsConstructor.kt */
    public static final class a extends ClassValue<kotlin.u.c.l<? super Throwable, ? extends Throwable>> {
        a() {
        }
    }

    private e() {
    }

    @Override // kotlinx.coroutines.internal.h
    public kotlin.u.c.l<Throwable, Throwable> a(Class<? extends Throwable> cls) {
        return (kotlin.u.c.l) f6007b.get(cls);
    }
}
