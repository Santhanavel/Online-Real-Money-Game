package com.google.protobuf;

import com.google.protobuf.a;
import com.google.protobuf.a.AbstractC0286a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: AbstractMessageLite.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0286a<MessageType, BuilderType>> implements n0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.protobuf.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractMessageLite.java */
    public static abstract class AbstractC0286a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0286a<MessageType, BuilderType>> implements n0.a {
        protected static <T> void o(Iterable<T> iterable, List<? super T> list) {
            x.a(iterable);
            if (!(iterable instanceof c0)) {
                if (iterable instanceof x0) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    p(iterable, list);
                    return;
                }
            }
            List<?> listW = ((c0) iterable).W();
            c0 c0Var = (c0) list;
            int size = list.size();
            for (Object obj : listW) {
                if (obj == null) {
                    String str = "Element at index " + (c0Var.size() - size) + " is null.";
                    for (int size2 = c0Var.size() - 1; size2 >= size; size2--) {
                        c0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof h) {
                    c0Var.y((h) obj);
                } else {
                    c0Var.add((String) obj);
                }
            }
        }

        private static <T> void p(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t2 : iterable) {
                if (t2 == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t2);
            }
        }

        protected static UninitializedMessageException s(n0 n0Var) {
            return new UninitializedMessageException(n0Var);
        }

        @Override // com.google.protobuf.n0.a
        public /* bridge */ /* synthetic */ n0.a j0(n0 n0Var) {
            r(n0Var);
            return this;
        }

        protected abstract BuilderType q(MessageType messagetype);

        public BuilderType r(n0 n0Var) {
            if (!b().getClass().isInstance(n0Var)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            q((a) n0Var);
            return this;
        }
    }

    protected static <T> void o(Iterable<T> iterable, List<? super T> list) {
        AbstractC0286a.o(iterable, list);
    }

    private String r(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    @Override // com.google.protobuf.n0
    public h g() {
        try {
            h.g gVarO = h.o(j());
            d(gVarO.b());
            return gVarO.a();
        } catch (IOException e2) {
            throw new RuntimeException(r("ByteString"), e2);
        }
    }

    int p() {
        throw new UnsupportedOperationException();
    }

    int q(c1 c1Var) {
        int iP = p();
        if (iP != -1) {
            return iP;
        }
        int iG = c1Var.g(this);
        t(iG);
        return iG;
    }

    UninitializedMessageException s() {
        return new UninitializedMessageException(this);
    }

    void t(int i) {
        throw new UnsupportedOperationException();
    }

    public byte[] u() {
        try {
            byte[] bArr = new byte[j()];
            CodedOutputStream codedOutputStreamD0 = CodedOutputStream.d0(bArr);
            d(codedOutputStreamD0);
            codedOutputStreamD0.c();
            return bArr;
        } catch (IOException e2) {
            throw new RuntimeException(r("byte array"), e2);
        }
    }
}
