package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected j1 unknownFields = j1.c();
    protected int memoizedSerializedSize = -1;

    public enum MethodToInvoke {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a.AbstractC0286a<MessageType, BuilderType> {
        private final MessageType a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f4914b;
        protected boolean c = false;

        protected a(MessageType messagetype) {
            this.a = messagetype;
            this.f4914b = (MessageType) messagetype.x(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        }

        private void C(MessageType messagetype, MessageType messagetype2) {
            y0.a().e(messagetype).a(messagetype, messagetype2);
        }

        protected BuilderType A(MessageType messagetype) {
            B(messagetype);
            return this;
        }

        public BuilderType B(MessageType messagetype) {
            x();
            C(this.f4914b, messagetype);
            return this;
        }

        @Override // com.google.protobuf.o0
        public final boolean n() {
            return GeneratedMessageLite.G(this.f4914b, false);
        }

        @Override // com.google.protobuf.a.AbstractC0286a
        protected /* bridge */ /* synthetic */ com.google.protobuf.a.AbstractC0286a q(com.google.protobuf.a aVar) {
            A((GeneratedMessageLite) aVar);
            return this;
        }

        @Override // com.google.protobuf.n0.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final MessageType F() {
            MessageType messagetype = (MessageType) m0();
            if (messagetype.n()) {
                return messagetype;
            }
            throw com.google.protobuf.a.AbstractC0286a.s(messagetype);
        }

        @Override // com.google.protobuf.n0.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public MessageType m0() {
            if (this.c) {
                return this.f4914b;
            }
            this.f4914b.H();
            this.c = true;
            return this.f4914b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            com.google.firebase.perf.v1.i.c cVar = (BuilderType) b().l();
            cVar.B(m0());
            return cVar;
        }

        protected final void x() {
            if (this.c) {
                y();
                this.c = false;
            }
        }

        protected void y() {
            MessageType messagetype = (MessageType) this.f4914b.x(MethodToInvoke.NEW_MUTABLE_INSTANCE);
            C(messagetype, this.f4914b);
            this.f4914b = messagetype;
        }

        @Override // com.google.protobuf.o0
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public MessageType b() {
            return this.a;
        }
    }

    protected static class b<T extends GeneratedMessageLite<T, ?>> extends com.google.protobuf.b<T> {
        private final T a;

        public b(T t2) {
            this.a = t2;
        }

        @Override // com.google.protobuf.w0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, o oVar) throws InvalidProtocolBufferException {
            return (T) GeneratedMessageLite.M(this.a, iVar, oVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends Object<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements Object<MessageType, BuilderType> {
        protected t<d> extensions = t.h();

        t<d> P() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.o0
        public /* bridge */ /* synthetic */ n0 b() {
            return super.b();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.n0
        public /* bridge */ /* synthetic */ n0.a c() {
            return super.c();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.n0
        public /* bridge */ /* synthetic */ n0.a l() {
            return super.l();
        }
    }

    static final class d implements t.b<d> {
        final x.d<?> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f4915b;
        final WireFormat.FieldType c;
        final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f4916e;

        @Override // com.google.protobuf.t.b
        public boolean I() {
            return this.d;
        }

        @Override // com.google.protobuf.t.b
        public WireFormat.FieldType K() {
            return this.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.t.b
        public n0.a M(n0.a aVar, n0 n0Var) {
            a aVar2 = (a) aVar;
            aVar2.B((GeneratedMessageLite) n0Var);
            return aVar2;
        }

        @Override // com.google.protobuf.t.b
        public WireFormat.JavaType O() {
            return this.c.getJavaType();
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f4915b - dVar.f4915b;
        }

        public x.d<?> b() {
            return this.a;
        }

        @Override // com.google.protobuf.t.b
        public int getNumber() {
            return this.f4915b;
        }

        @Override // com.google.protobuf.t.b
        public boolean isPacked() {
            return this.f4916e;
        }
    }

    public static class e<ContainingType extends n0, Type> extends m<ContainingType, Type> {
        final n0 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f4917b;

        public WireFormat.FieldType a() {
            return this.f4917b.K();
        }

        public n0 b() {
            return this.a;
        }

        public int c() {
            return this.f4917b.getNumber();
        }

        public boolean d() {
            return this.f4917b.d;
        }
    }

    protected static x.g A() {
        return w.h();
    }

    protected static <E> x.i<E> B() {
        return z0.d();
    }

    static <T extends GeneratedMessageLite<?, ?>> T C(Class<T> cls) {
        GeneratedMessageLite<?, ?> generatedMessageLite = defaultInstanceMap.get(cls);
        if (generatedMessageLite == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                generatedMessageLite = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (generatedMessageLite == null) {
            generatedMessageLite = (T) ((GeneratedMessageLite) m1.k(cls)).b();
            if (generatedMessageLite == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, generatedMessageLite);
        }
        return (T) generatedMessageLite;
    }

    static Object E(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean G(T t2, boolean z) {
        byte bByteValue = ((Byte) t2.x(MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = y0.a().e(t2).d(t2);
        if (z) {
            t2.y(MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED, zD ? t2 : null);
        }
        return zD;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.x$g] */
    protected static x.g I(x.g gVar) {
        int size = gVar.size();
        return gVar.c2(size == 0 ? 10 : size * 2);
    }

    protected static <E> x.i<E> J(x.i<E> iVar) {
        int size = iVar.size();
        return iVar.c2(size == 0 ? 10 : size * 2);
    }

    protected static Object L(n0 n0Var, String str, Object[] objArr) {
        return new a1(n0Var, str, objArr);
    }

    static <T extends GeneratedMessageLite<T, ?>> T M(T t2, i iVar, o oVar) throws InvalidProtocolBufferException {
        T t3 = (T) t2.x(MethodToInvoke.NEW_MUTABLE_INSTANCE);
        try {
            c1 c1VarE = y0.a().e(t3);
            c1VarE.e(t3, j.Q(iVar), oVar);
            c1VarE.c(t3);
            return t3;
        } catch (InvalidProtocolBufferException e2) {
            e = e2;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            e.j(t3);
            throw e;
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            InvalidProtocolBufferException invalidProtocolBufferException = new InvalidProtocolBufferException(e3);
            invalidProtocolBufferException.j(t3);
            throw invalidProtocolBufferException;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e4.getCause());
            }
            throw e4;
        }
    }

    protected static <T extends GeneratedMessageLite<?, ?>> void N(Class<T> cls, T t2) {
        defaultInstanceMap.put(cls, t2);
    }

    @Override // com.google.protobuf.o0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final MessageType b() {
        return (MessageType) x(MethodToInvoke.GET_DEFAULT_INSTANCE);
    }

    protected void H() {
        y0.a().e(this).c(this);
    }

    @Override // com.google.protobuf.n0
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public final BuilderType l() {
        return (BuilderType) x(MethodToInvoke.NEW_BUILDER);
    }

    @Override // com.google.protobuf.n0
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final BuilderType c() {
        BuilderType buildertype = (BuilderType) x(MethodToInvoke.NEW_BUILDER);
        buildertype.B(this);
        return buildertype;
    }

    @Override // com.google.protobuf.n0
    public void d(CodedOutputStream codedOutputStream) throws IOException {
        y0.a().e(this).b(this, k.P(codedOutputStream));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return y0.a().e(this).f(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    public int hashCode() {
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        int i2 = y0.a().e(this).i(this);
        this.memoizedHashCode = i2;
        return i2;
    }

    @Override // com.google.protobuf.n0
    public int j() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = y0.a().e(this).g(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // com.google.protobuf.n0
    public final w0<MessageType> m() {
        return (w0) x(MethodToInvoke.GET_PARSER);
    }

    @Override // com.google.protobuf.o0
    public final boolean n() {
        return G(this, true);
    }

    @Override // com.google.protobuf.a
    int p() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.protobuf.a
    void t(int i) {
        this.memoizedSerializedSize = i;
    }

    public String toString() {
        return p0.e(this, super.toString());
    }

    Object v() throws Exception {
        return x(MethodToInvoke.BUILD_MESSAGE_INFO);
    }

    protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType w() {
        return (BuilderType) x(MethodToInvoke.NEW_BUILDER);
    }

    protected Object x(MethodToInvoke methodToInvoke) {
        return z(methodToInvoke, null, null);
    }

    protected Object y(MethodToInvoke methodToInvoke, Object obj) {
        return z(methodToInvoke, obj, null);
    }

    protected abstract Object z(MethodToInvoke methodToInvoke, Object obj, Object obj2);
}
