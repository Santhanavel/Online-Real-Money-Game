package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLParsingException extends Exception {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1130b;
    private final String c;

    public String a() {
        return this.a + " (" + this.c + " at line " + this.f1130b + ")";
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + a();
    }
}
