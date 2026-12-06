package com.google.android.datatransport;

/* JADX INFO: compiled from: AutoValue_Event.java */
/* JADX INFO: loaded from: classes2.dex */
final class a<T> extends c<T> {
    private final Integer a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f3273b;
    private final Priority c;

    a(Integer num, T t2, Priority priority) {
        this.a = num;
        if (t2 == null) {
            throw new NullPointerException("Null payload");
        }
        this.f3273b = t2;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = priority;
    }

    @Override // com.google.android.datatransport.c
    public Integer a() {
        return this.a;
    }

    @Override // com.google.android.datatransport.c
    public T b() {
        return this.f3273b;
    }

    @Override // com.google.android.datatransport.c
    public Priority c() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f3273b.equals(cVar.b()) && this.c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f3273b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.f3273b + ", priority=" + this.c + "}";
    }
}
