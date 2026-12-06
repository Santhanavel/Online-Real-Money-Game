package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class n8 {
    private static final n8 d = new n8(true);
    final wa a = new la(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3739b;
    private boolean c;

    private n8() {
    }

    public static n8 a() {
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    private static final void d(m8 m8Var, Object obj) {
        boolean z;
        zznb zznbVarD = m8Var.D();
        b9.e(obj);
        zznb zznbVar = zznb.DOUBLE;
        zznc zzncVar = zznc.INT;
        switch (zznbVarD.zza().ordinal()) {
            case 0:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 1:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 2:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 3:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 4:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 5:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 6:
                if ((obj instanceof w7) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 7:
                if (obj instanceof Integer) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            case 8:
                if (obj instanceof x9) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(m8Var.zza()), m8Var.D().zza(), obj.getClass().getName()));
        }
    }

    public final void b() {
        if (this.f3739b) {
            return;
        }
        this.a.a();
        this.f3739b = true;
    }

    public final void c(m8 m8Var, Object obj) {
        if (!m8Var.E()) {
            d(m8Var, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                d(m8Var, arrayList.get(i));
            }
            obj = arrayList;
        }
        this.a.put(m8Var, obj);
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        n8 n8Var = new n8();
        for (int i = 0; i < this.a.b(); i++) {
            Map.Entry entryG = this.a.g(i);
            n8Var.c((m8) entryG.getKey(), entryG.getValue());
        }
        for (Map.Entry entry : this.a.c()) {
            n8Var.c((m8) entry.getKey(), entry.getValue());
        }
        n8Var.c = this.c;
        return n8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n8) {
            return this.a.equals(((n8) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    private n8(boolean z) {
        b();
        b();
    }
}
