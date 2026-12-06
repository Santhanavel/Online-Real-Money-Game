package com.google.android.datatransport.cct.internal;

import com.google.auto.value.AutoValue;
import java.util.List;

/* JADX INFO: compiled from: LogRequest.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class l {

    /* JADX INFO: compiled from: LogRequest.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract l a();

        public abstract a b(ClientInfo clientInfo);

        public abstract a c(List<k> list);

        abstract a d(Integer num);

        abstract a e(String str);

        public abstract a f(QosTier qosTier);

        public abstract a g(long j);

        public abstract a h(long j);

        public a i(int i) {
            d(Integer.valueOf(i));
            return this;
        }

        public a j(String str) {
            e(str);
            return this;
        }
    }

    public static a a() {
        return new g.b();
    }

    public abstract ClientInfo b();

    public abstract List<k> c();

    public abstract Integer d();

    public abstract String e();

    public abstract QosTier f();

    public abstract long g();

    public abstract long h();
}
