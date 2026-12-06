package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.h7;
import com.google.android.gms.internal.measurement.i7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i7<MessageType extends i7<MessageType, BuilderType>, BuilderType extends h7<MessageType, BuilderType>> implements x9 {
    protected int zzb = 0;

    protected static void h(Iterable iterable, List list) {
        b9.e(iterable);
        if (iterable instanceof e9) {
            List listG = ((e9) iterable).g();
            e9 e9Var = (e9) list;
            int size = list.size();
            for (Object obj : listG) {
                if (obj == null) {
                    String str = "Element at index " + (e9Var.size() - size) + " is null.";
                    int size2 = e9Var.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            throw new NullPointerException(str);
                        }
                        e9Var.remove(size2);
                    }
                } else if (obj instanceof w7) {
                    e9Var.Y((w7) obj);
                } else {
                    e9Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof ea) {
            list.addAll((Collection) iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
        }
        int size3 = list.size();
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                String str2 = "Element at index " + (list.size() - size3) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size3) {
                        throw new NullPointerException(str2);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj2);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.x9
    public final w7 f() {
        try {
            int iC = c();
            w7 w7Var = w7.f3795b;
            byte[] bArr = new byte[iC];
            d8 d8VarC = d8.c(bArr);
            d(d8VarC);
            d8VarC.d();
            return new u7(bArr);
        } catch (IOException e2) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e2);
        }
    }

    int g() {
        throw null;
    }

    void i(int i) {
        throw null;
    }

    public final byte[] j() {
        try {
            byte[] bArr = new byte[c()];
            d8 d8VarC = d8.c(bArr);
            d(d8VarC);
            d8VarC.d();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e2);
        }
    }
}
