package net.minidev.json.parser;

/* JADX INFO: compiled from: JSONParser.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f6550b;

    static {
        System.getProperty("JSON_SMART_SIMPLE");
    }

    public a(int i) {
        this.a = i;
    }

    private d a() {
        if (this.f6550b == null) {
            this.f6550b = new d(this.a);
        }
        return this.f6550b;
    }

    public Object b(String str) throws ParseException {
        return a().x(str);
    }
}
