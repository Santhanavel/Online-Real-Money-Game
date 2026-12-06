package f2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: Options.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends kotlin.collections.b<i> implements RandomAccess {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i[] f5620b;
    private final int[] c;

    /* JADX INFO: compiled from: Options.kt */
    public static final class a {
        private a() {
        }

        private final void a(long j, f fVar, int i, List<? extends i> list, int i2, int i3, List<Integer> list2) throws IOException {
            int i4;
            int i5;
            int i6;
            int i7 = i;
            if (!(i2 < i3)) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            for (int i8 = i2; i8 < i3; i8++) {
                if (!(list.get(i8).v() >= i7)) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
            }
            i iVar = list.get(i2);
            i iVar2 = list.get(i3 - 1);
            if (i7 == iVar.v()) {
                int iIntValue = list2.get(i2).intValue();
                int i9 = i2 + 1;
                i iVar3 = list.get(i9);
                i4 = i9;
                i5 = iIntValue;
                iVar = iVar3;
            } else {
                i4 = i2;
                i5 = -1;
            }
            if (iVar.f(i7) == iVar2.f(i7)) {
                int iMin = Math.min(iVar.v(), iVar2.v());
                int i10 = 0;
                for (int i11 = i7; i11 < iMin && iVar.f(i11) == iVar2.f(i11); i11++) {
                    i10++;
                }
                long jC = j + c(fVar) + ((long) 2) + ((long) i10) + 1;
                fVar.T0(-i10);
                fVar.T0(i5);
                int i12 = i7 + i10;
                while (i7 < i12) {
                    fVar.T0(iVar.f(i7) & 255);
                    i7++;
                }
                if (i4 + 1 == i3) {
                    if (!(i12 == list.get(i4).v())) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    fVar.T0(list2.get(i4).intValue());
                    return;
                } else {
                    f fVar2 = new f();
                    fVar.T0(((int) (c(fVar2) + jC)) * (-1));
                    a(jC, fVar2, i12, list, i4, i3, list2);
                    fVar.g0(fVar2);
                    return;
                }
            }
            int i13 = 1;
            for (int i14 = i4 + 1; i14 < i3; i14++) {
                if (list.get(i14 - 1).f(i7) != list.get(i14).f(i7)) {
                    i13++;
                }
            }
            long jC2 = j + c(fVar) + ((long) 2) + ((long) (i13 * 2));
            fVar.T0(i13);
            fVar.T0(i5);
            for (int i15 = i4; i15 < i3; i15++) {
                byte bF = list.get(i15).f(i7);
                if (i15 == i4 || bF != list.get(i15 - 1).f(i7)) {
                    fVar.T0(bF & 255);
                }
            }
            f fVar3 = new f();
            while (i4 < i3) {
                byte bF2 = list.get(i4).f(i7);
                int i16 = i4 + 1;
                int i17 = i16;
                while (true) {
                    if (i17 >= i3) {
                        i6 = i3;
                        break;
                    } else {
                        if (bF2 != list.get(i17).f(i7)) {
                            i6 = i17;
                            break;
                        }
                        i17++;
                    }
                }
                if (i16 == i6 && i7 + 1 == list.get(i4).v()) {
                    fVar.T0(list2.get(i4).intValue());
                } else {
                    fVar.T0(((int) (jC2 + c(fVar3))) * (-1));
                    a(jC2, fVar3, i7 + 1, list, i4, i6, list2);
                }
                fVar3 = fVar3;
                i4 = i6;
            }
            fVar.g0(fVar3);
        }

        static /* synthetic */ void b(a aVar, long j, f fVar, int i, List list, int i2, int i3, List list2, int i4, Object obj) throws IOException {
            aVar.a((i4 & 1) != 0 ? 0L : j, fVar, (i4 & 4) != 0 ? 0 : i, list, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? list.size() : i3, list2);
        }

        private final long c(f fVar) {
            return fVar.J0() / ((long) 4);
        }

        public final t d(i... iVarArr) throws IOException {
            kotlin.u.d.l.e(iVarArr, "byteStrings");
            int i = 0;
            kotlin.u.d.g gVar = null;
            if (iVarArr.length == 0) {
                return new t(new i[0], new int[]{0, -1}, gVar);
            }
            List listH = kotlin.collections.j.H(iVarArr);
            kotlin.collections.s.s(listH);
            ArrayList arrayList = new ArrayList(iVarArr.length);
            for (i iVar : iVarArr) {
                arrayList.add(-1);
            }
            Object[] array = arrayList.toArray(new Integer[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Integer[] numArr = (Integer[]) array;
            List listM = kotlin.collections.o.m((Integer[]) Arrays.copyOf(numArr, numArr.length));
            int length = iVarArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                listM.set(kotlin.collections.o.h(listH, iVarArr[i2], 0, 0, 6, null), Integer.valueOf(i3));
                i2++;
                i3++;
            }
            if (!(((i) listH.get(0)).v() > 0)) {
                throw new IllegalArgumentException("the empty byte string is not a supported option".toString());
            }
            int i4 = 0;
            while (i4 < listH.size()) {
                i iVar2 = (i) listH.get(i4);
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < listH.size()) {
                    i iVar3 = (i) listH.get(i6);
                    if (!iVar3.w(iVar2)) {
                        break;
                    }
                    if (!(iVar3.v() != iVar2.v())) {
                        throw new IllegalArgumentException(("duplicate option: " + iVar3).toString());
                    }
                    if (((Number) listM.get(i6)).intValue() > ((Number) listM.get(i4)).intValue()) {
                        listH.remove(i6);
                        listM.remove(i6);
                    } else {
                        i6++;
                    }
                }
                i4 = i5;
            }
            f fVar = new f();
            b(this, 0L, fVar, 0, listH, 0, 0, listM, 53, null);
            int[] iArr = new int[(int) c(fVar)];
            while (!fVar.I()) {
                iArr[i] = fVar.readInt();
                i++;
            }
            Object[] objArrCopyOf = Arrays.copyOf(iVarArr, iVarArr.length);
            kotlin.u.d.l.d(objArrCopyOf, "java.util.Arrays.copyOf(this, size)");
            return new t((i[]) objArrCopyOf, iArr, gVar);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public /* synthetic */ t(i[] iVarArr, int[] iArr, kotlin.u.d.g gVar) {
        this(iVarArr, iArr);
    }

    public static final t k(i... iVarArr) {
        return d.d(iVarArr);
    }

    @Override // kotlin.collections.a
    public int a() {
        return this.f5620b.length;
    }

    public /* bridge */ boolean b(i iVar) {
        return super.contains(iVar);
    }

    @Override // kotlin.collections.a, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof i) {
            return b((i) obj);
        }
        return false;
    }

    @Override // kotlin.collections.b, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public i get(int i) {
        return this.f5620b[i];
    }

    public final i[] e() {
        return this.f5620b;
    }

    public final int[] h() {
        return this.c;
    }

    public /* bridge */ int i(i iVar) {
        return super.indexOf(iVar);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof i) {
            return i((i) obj);
        }
        return -1;
    }

    public /* bridge */ int j(i iVar) {
        return super.lastIndexOf(iVar);
    }

    @Override // kotlin.collections.b, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof i) {
            return j((i) obj);
        }
        return -1;
    }

    private t(i[] iVarArr, int[] iArr) {
        this.f5620b = iVarArr;
        this.c = iArr;
    }
}
