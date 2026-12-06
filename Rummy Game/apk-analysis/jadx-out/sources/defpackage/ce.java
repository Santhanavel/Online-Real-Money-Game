package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public enum ce {
    MD5("MD5"),
    SHA_256("SHA-256");


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f14a;

    ce(String str) {
        this.f14a = str;
    }

    public String a() {
        return this.f14a;
    }
}
