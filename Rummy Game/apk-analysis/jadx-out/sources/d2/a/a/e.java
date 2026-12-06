package d2.a.a;

import g2.a.a.p;
import g2.a.a.q;
import g2.a.a.t;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: BeansAccessBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    private static String i = t.j(d.class);
    final b[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final i f5585b;
    final String c;
    final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f5586e;
    final String f;
    final HashMap<Class<?>, Method> g = new HashMap<>();
    Class<? extends Exception> h = NoSuchFieldException.class;

    public e(Class<?> cls, b[] bVarArr, i iVar) {
        this.a = bVarArr;
        this.f5585b = iVar;
        String name = cls.getName();
        this.c = name;
        if (name.startsWith("java.")) {
            this.d = "net.minidev.asm." + this.c + "AccAccess";
        } else {
            this.d = this.c.concat("AccAccess");
        }
        this.f5586e = this.d.replace('.', '/');
        this.f = this.c.replace('.', '/');
    }

    private void d(q qVar, int i2, int i3, p pVar) {
        qVar.E(21, i2);
        if (i3 == 0) {
            qVar.m(154, pVar);
            return;
        }
        if (i3 == 1) {
            qVar.i(4);
            qVar.m(160, pVar);
            return;
        }
        if (i3 == 2) {
            qVar.i(5);
            qVar.m(160, pVar);
            return;
        }
        if (i3 == 3) {
            qVar.i(6);
            qVar.m(160, pVar);
            return;
        }
        if (i3 == 4) {
            qVar.i(7);
            qVar.m(160, pVar);
        } else if (i3 == 5) {
            qVar.i(8);
            qVar.m(160, pVar);
        } else {
            if (i3 < 6) {
                throw new RuntimeException("non supported negative values");
            }
            qVar.k(16, i3);
            qVar.m(160, pVar);
        }
    }

    private void e(q qVar, b bVar) {
        qVar.E(25, 1);
        qVar.D(192, this.f);
        qVar.E(25, 3);
        t tVarO = t.o(bVar.c());
        Class<?> clsC = bVar.c();
        String strJ = t.j(clsC);
        Method method = this.g.get(clsC);
        if (method != null) {
            qVar.u(184, t.j(method.getDeclaringClass()), method.getName(), t.k(method));
        } else if (bVar.d()) {
            p pVar = new p();
            qVar.m(198, pVar);
            qVar.E(25, 3);
            qVar.u(182, "java/lang/Object", "toString", "()Ljava/lang/String;");
            qVar.u(184, strJ, "valueOf", "(Ljava/lang/String;)L" + strJ + ";");
            qVar.E(58, 3);
            qVar.n(pVar);
            qVar.g(3, 0, null, 0, null);
            qVar.E(25, 1);
            qVar.D(192, this.f);
            qVar.E(25, 3);
            qVar.D(192, strJ);
        } else if (clsC.equals(String.class)) {
            p pVar2 = new p();
            qVar.m(198, pVar2);
            qVar.E(25, 3);
            qVar.u(182, "java/lang/Object", "toString", "()Ljava/lang/String;");
            qVar.E(58, 3);
            qVar.n(pVar2);
            qVar.g(3, 0, null, 0, null);
            qVar.E(25, 1);
            qVar.D(192, this.f);
            qVar.E(25, 3);
            qVar.D(192, strJ);
        } else {
            qVar.D(192, strJ);
        }
        if (bVar.e()) {
            qVar.f(181, this.f, bVar.b(), tVarO.g());
        } else {
            qVar.u(182, this.f, bVar.f5582b.getName(), t.k(bVar.f5582b));
        }
        qVar.i(177);
    }

    private void f(q qVar, Class<?> cls) {
        String strJ = t.j(cls);
        qVar.D(187, strJ);
        qVar.i(89);
        qVar.o("mapping " + this.c + " failed to map field:");
        qVar.E(21, 2);
        qVar.u(184, "java/lang/Integer", "toString", "(I)Ljava/lang/String;");
        qVar.u(182, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        qVar.u(183, strJ, "<init>", "(Ljava/lang/String;)V");
        qVar.i(191);
    }

    private void g(q qVar, Class<?> cls) {
        String strJ = t.j(cls);
        qVar.D(187, strJ);
        qVar.i(89);
        qVar.o("mapping " + this.c + " failed to map field:");
        qVar.E(25, 2);
        qVar.u(182, "java/lang/String", "concat", "(Ljava/lang/String;)Ljava/lang/String;");
        qVar.u(183, strJ, "<init>", "(Ljava/lang/String;)V");
        qVar.i(191);
    }

    public void a(Class<?> cls) {
        if (cls == null) {
            return;
        }
        for (Method method : cls.getMethods()) {
            if ((method.getModifiers() & 8) != 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(Object.class)) {
                    Class<?> returnType = method.getReturnType();
                    if (!returnType.equals(Void.TYPE)) {
                        this.g.put(returnType, method);
                    }
                }
            }
        }
    }

    public void b(Iterable<Class<?>> iterable) {
        if (iterable == null) {
            return;
        }
        Iterator<Class<?>> it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:52:0x020a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0231  */
    /* JADX WARN: Code duplicated, block: B:57:0x0235  */
    /* JADX WARN: Code duplicated, block: B:59:0x0242 A[LOOP:2: B:53:0x022b->B:59:0x0242, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0281  */
    /* JADX WARN: Code duplicated, block: B:65:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:68:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:71:0x02ff  */
    public Class<?> c() {
        Class<? extends Exception> cls;
        int i2;
        q qVarG;
        p[] pVarArrF;
        b[] bVarArr;
        int length;
        int i3;
        int i4;
        Class<? extends Exception> cls2;
        b bVar;
        t tVarO;
        q qVarG2;
        p[] pVarArrF2;
        b[] bVarArr2;
        int length2;
        int i5;
        int i6;
        Class<? extends Exception> cls3;
        int i7 = 1;
        g2.a.a.g gVar = new g2.a.a.g(1);
        boolean z = this.a.length > 10;
        gVar.a(50, 33, this.f5586e, "Lnet/minidev/asm/BeansAccess<L" + this.f + ";>;", i, null);
        q qVarG3 = gVar.g(1, "<init>", "()V", null, null);
        qVarG3.d();
        qVarG3.E(25, 0);
        qVarG3.u(183, i, "<init>", "()V");
        qVarG3.i(177);
        qVarG3.t(1, 1);
        qVarG3.e();
        q qVarG4 = gVar.g(1, "set", "(Ljava/lang/Object;ILjava/lang/Object;)V", null, null);
        qVarG4.d();
        b[] bVarArr3 = this.a;
        if (bVarArr3.length != 0) {
            if (bVarArr3.length > 14) {
                qVarG4.E(21, 2);
                p[] pVarArrF3 = a.f(this.a.length);
                p pVar = new p();
                qVarG4.z(0, pVarArrF3.length - 1, pVar, pVarArrF3);
                b[] bVarArr4 = this.a;
                int length3 = bVarArr4.length;
                int i8 = 0;
                int i9 = 0;
                while (i8 < length3) {
                    b bVar2 = bVarArr4[i8];
                    int i10 = i9 + 1;
                    qVarG4.n(pVarArrF3[i9]);
                    if (bVar2.h()) {
                        e(qVarG4, bVar2);
                    } else {
                        qVarG4.i(177);
                    }
                    i8++;
                    i9 = i10;
                }
                qVarG4.n(pVar);
            } else {
                p[] pVarArrF4 = a.f(bVarArr3.length);
                int i11 = 0;
                for (b bVar3 : this.a) {
                    d(qVarG4, 2, i11, pVarArrF4[i11]);
                    e(qVarG4, bVar3);
                    qVarG4.n(pVarArrF4[i11]);
                    qVarG4.g(3, 0, null, 0, null);
                    i11++;
                }
            }
        }
        Class<? extends Exception> cls4 = this.h;
        if (cls4 != null) {
            f(qVarG4, cls4);
        } else {
            qVarG4.i(177);
        }
        qVarG4.t(0, 0);
        qVarG4.e();
        q qVarG5 = gVar.g(1, "get", "(Ljava/lang/Object;I)Ljava/lang/Object;", null, null);
        qVarG5.d();
        b[] bVarArr5 = this.a;
        int i12 = 192;
        int i13 = 176;
        if (bVarArr5.length != 0) {
            if (bVarArr5.length > 14) {
                qVarG5.E(21, 2);
                p[] pVarArrF5 = a.f(this.a.length);
                p pVar2 = new p();
                qVarG5.z(0, pVarArrF5.length - 1, pVar2, pVarArrF5);
                b[] bVarArr6 = this.a;
                int length4 = bVarArr6.length;
                int i14 = 0;
                int i15 = 0;
                while (i14 < length4) {
                    b bVar4 = bVarArr6[i14];
                    int i16 = i15 + 1;
                    qVarG5.n(pVarArrF5[i15]);
                    qVarG5.g(3, 0, null, 0, null);
                    if (bVar4.f()) {
                        qVarG5.E(25, i7);
                        qVarG5.D(i12, this.f);
                        t tVarO2 = t.o(bVar4.c());
                        if (bVar4.e()) {
                            qVarG5.f(180, this.f, bVar4.b(), tVarO2.g());
                        } else {
                            qVarG5.u(182, this.f, bVar4.c.getName(), t.k(bVar4.c));
                        }
                        a.a(qVarG5, tVarO2);
                        qVarG5.i(176);
                    } else {
                        qVarG5.i(i7);
                        qVarG5.i(i13);
                    }
                    i14++;
                    i15 = i16;
                    i13 = 176;
                    i12 = 192;
                    i7 = 1;
                }
                qVarG5.n(pVar2);
                qVarG5.g(3, 0, null, 0, null);
            } else {
                p[] pVarArrF6 = a.f(bVarArr5.length);
                int i17 = 0;
                for (b bVar5 : this.a) {
                    d(qVarG5, 2, i17, pVarArrF6[i17]);
                    qVarG5.E(25, 1);
                    qVarG5.D(192, this.f);
                    t tVarO3 = t.o(bVar5.c());
                    if (bVar5.e()) {
                        qVarG5.f(180, this.f, bVar5.b(), tVarO3.g());
                    } else {
                        Method method = bVar5.c;
                        if (method == null) {
                            throw new RuntimeException("no Getter for field " + bVar5.b() + " in class " + this.c);
                        }
                        qVarG5.u(182, this.f, bVar5.c.getName(), t.k(method));
                    }
                    a.a(qVarG5, tVarO3);
                    qVarG5.i(176);
                    qVarG5.n(pVarArrF6[i17]);
                    qVarG5.g(3, 0, null, 0, null);
                    i17++;
                }
            }
            cls = this.h;
            if (cls != null) {
                f(qVarG5, cls);
                i2 = 0;
            } else {
                qVarG5.i(1);
                qVarG5.i(176);
                i2 = 0;
            }
            qVarG5.t(i2, i2);
            qVarG5.e();
            if (!z) {
                qVarG2 = gVar.g(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
                qVarG2.d();
                pVarArrF2 = a.f(this.a.length);
                bVarArr2 = this.a;
                length2 = bVarArr2.length;
                i5 = 0;
                i6 = 0;
                while (i5 < length2) {
                    b bVar6 = bVarArr2[i5];
                    qVarG2.E(25, 2);
                    qVarG2.o(bVar6.f);
                    qVarG2.u(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                    qVarG2.m(153, pVarArrF2[i6]);
                    e(qVarG2, bVar6);
                    qVarG2.n(pVarArrF2[i6]);
                    qVarG2.g(3, 0, null, 0, null);
                    i6++;
                    i5++;
                    bVarArr2 = bVarArr2;
                }
                cls3 = this.h;
                if (cls3 != null) {
                    g(qVarG2, cls3);
                } else {
                    qVarG2.i(177);
                }
                qVarG2.t(0, 0);
                qVarG2.e();
            }
            if (!z) {
                qVarG = gVar.g(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
                qVarG.d();
                pVarArrF = a.f(this.a.length);
                bVarArr = this.a;
                i3 = 0;
                i4 = 0;
                for (length = bVarArr.length; i3 < length; length = length) {
                    bVar = bVarArr[i3];
                    qVarG.E(25, 2);
                    qVarG.o(bVar.f);
                    qVarG.u(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                    b[] bVarArr7 = bVarArr;
                    qVarG.m(153, pVarArrF[i4]);
                    qVarG.E(25, 1);
                    qVarG.D(192, this.f);
                    tVarO = t.o(bVar.c());
                    if (bVar.e()) {
                        qVarG.f(180, this.f, bVar.b(), tVarO.g());
                    } else {
                        qVarG.u(182, this.f, bVar.c.getName(), t.k(bVar.c));
                    }
                    a.a(qVarG, tVarO);
                    qVarG.i(176);
                    qVarG.n(pVarArrF[i4]);
                    qVarG.g(3, 0, null, 0, null);
                    i4++;
                    i3++;
                    bVarArr = bVarArr7;
                }
                cls2 = this.h;
                if (cls2 != null) {
                    g(qVarG, cls2);
                } else {
                    qVarG.i(1);
                    qVarG.i(176);
                }
                qVarG.t(0, 0);
                qVarG.e();
            }
            q qVarG6 = gVar.g(1, "newInstance", "()Ljava/lang/Object;", null, null);
            qVarG6.d();
            qVarG6.D(187, this.f);
            qVarG6.i(89);
            qVarG6.u(183, this.f, "<init>", "()V");
            qVarG6.i(176);
            qVarG6.t(2, 1);
            qVarG6.e();
            gVar.d();
            return this.f5585b.a(this.d, gVar.O());
        }
        qVarG5.g(3, 0, null, 0, null);
        cls = this.h;
        if (cls != null) {
            f(qVarG5, cls);
            i2 = 0;
        } else {
            qVarG5.i(1);
            qVarG5.i(176);
            i2 = 0;
        }
        qVarG5.t(i2, i2);
        qVarG5.e();
        if (!z) {
            qVarG2 = gVar.g(1, "set", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V", null, null);
            qVarG2.d();
            pVarArrF2 = a.f(this.a.length);
            bVarArr2 = this.a;
            length2 = bVarArr2.length;
            i5 = 0;
            i6 = 0;
            while (i5 < length2) {
                b bVar7 = bVarArr2[i5];
                qVarG2.E(25, 2);
                qVarG2.o(bVar7.f);
                qVarG2.u(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                qVarG2.m(153, pVarArrF2[i6]);
                e(qVarG2, bVar7);
                qVarG2.n(pVarArrF2[i6]);
                qVarG2.g(3, 0, null, 0, null);
                i6++;
                i5++;
                bVarArr2 = bVarArr2;
            }
            cls3 = this.h;
            if (cls3 != null) {
                g(qVarG2, cls3);
            } else {
                qVarG2.i(177);
            }
            qVarG2.t(0, 0);
            qVarG2.e();
        }
        if (!z) {
            qVarG = gVar.g(1, "get", "(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;", null, null);
            qVarG.d();
            pVarArrF = a.f(this.a.length);
            bVarArr = this.a;
            i3 = 0;
            i4 = 0;
            while (i3 < length) {
                bVar = bVarArr[i3];
                qVarG.E(25, 2);
                qVarG.o(bVar.f);
                qVarG.u(182, "java/lang/String", "equals", "(Ljava/lang/Object;)Z");
                b[] bVarArr8 = bVarArr;
                qVarG.m(153, pVarArrF[i4]);
                qVarG.E(25, 1);
                qVarG.D(192, this.f);
                tVarO = t.o(bVar.c());
                if (bVar.e()) {
                    qVarG.f(180, this.f, bVar.b(), tVarO.g());
                } else {
                    qVarG.u(182, this.f, bVar.c.getName(), t.k(bVar.c));
                }
                a.a(qVarG, tVarO);
                qVarG.i(176);
                qVarG.n(pVarArrF[i4]);
                qVarG.g(3, 0, null, 0, null);
                i4++;
                i3++;
                bVarArr = bVarArr8;
            }
            cls2 = this.h;
            if (cls2 != null) {
                g(qVarG, cls2);
            } else {
                qVarG.i(1);
                qVarG.i(176);
            }
            qVarG.t(0, 0);
            qVarG.e();
        }
        q qVarG7 = gVar.g(1, "newInstance", "()Ljava/lang/Object;", null, null);
        qVarG7.d();
        qVarG7.D(187, this.f);
        qVarG7.i(89);
        qVarG7.u(183, this.f, "<init>", "()V");
        qVarG7.i(176);
        qVarG7.t(2, 1);
        qVarG7.e();
        gVar.d();
        return this.f5585b.a(this.d, gVar.O());
    }
}
