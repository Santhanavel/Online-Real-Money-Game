package com.airbnb.lottie.r.b;

import android.annotation.TargetApi;
import android.graphics.Path;
import android.os.Build;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class l implements m, j {
    private final String d;
    private final MergePaths f;
    private final Path a = new Path();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path f2100b = new Path();
    private final Path c = new Path();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<m> f2101e = new ArrayList();

    /* JADX INFO: compiled from: MergePathsContent.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public l(MergePaths mergePaths) {
        if (Build.VERSION.SDK_INT < 19) {
            throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
        }
        this.d = mergePaths.c();
        this.f = mergePaths;
    }

    private void a() {
        for (int i = 0; i < this.f2101e.size(); i++) {
            this.c.addPath(this.f2101e.get(i).getPath());
        }
    }

    @TargetApi(19)
    private void c(Path.Op op) {
        this.f2100b.reset();
        this.a.reset();
        for (int size = this.f2101e.size() - 1; size >= 1; size--) {
            m mVar = this.f2101e.get(size);
            if (mVar instanceof d) {
                d dVar = (d) mVar;
                List<m> listI = dVar.i();
                for (int size2 = listI.size() - 1; size2 >= 0; size2--) {
                    Path path = listI.get(size2).getPath();
                    path.transform(dVar.j());
                    this.f2100b.addPath(path);
                }
            } else {
                this.f2100b.addPath(mVar.getPath());
            }
        }
        m mVar2 = this.f2101e.get(0);
        if (mVar2 instanceof d) {
            d dVar2 = (d) mVar2;
            List<m> listI2 = dVar2.i();
            for (int i = 0; i < listI2.size(); i++) {
                Path path2 = listI2.get(i).getPath();
                path2.transform(dVar2.j());
                this.a.addPath(path2);
            }
        } else {
            this.a.set(mVar2.getPath());
        }
        this.c.op(this.a, this.f2100b, op);
    }

    @Override // com.airbnb.lottie.r.b.c
    public void b(List<c> list, List<c> list2) {
        for (int i = 0; i < this.f2101e.size(); i++) {
            this.f2101e.get(i).b(list, list2);
        }
    }

    @Override // com.airbnb.lottie.r.b.j
    public void e(ListIterator<c> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            c cVarPrevious = listIterator.previous();
            if (cVarPrevious instanceof m) {
                this.f2101e.add((m) cVarPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.r.b.c
    public String getName() {
        return this.d;
    }

    @Override // com.airbnb.lottie.r.b.m
    public Path getPath() {
        this.c.reset();
        if (this.f.d()) {
            return this.c;
        }
        int i = a.a[this.f.b().ordinal()];
        if (i == 1) {
            a();
        } else if (i == 2) {
            c(Path.Op.UNION);
        } else if (i == 3) {
            c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            c(Path.Op.INTERSECT);
        } else if (i == 5) {
            c(Path.Op.XOR);
        }
        return this.c;
    }
}
