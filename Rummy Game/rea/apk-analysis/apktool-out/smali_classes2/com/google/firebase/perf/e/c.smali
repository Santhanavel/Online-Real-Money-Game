.class public Lcom/google/firebase/perf/e/c;
.super Landroidx/fragment/app/m$l;
.source "FragmentStateMonitor.java"


# static fields
.field private static final f:Lcom/google/firebase/perf/g/a;


# instance fields
.field private final a:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Landroidx/fragment/app/Fragment;",
            "Lcom/google/firebase/perf/metrics/Trace;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/google/firebase/perf/util/a;

.field private final c:Lcom/google/firebase/perf/h/k;

.field private final d:Lcom/google/firebase/perf/e/a;

.field private final e:Lcom/google/firebase/perf/e/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/google/firebase/perf/g/a;->e()Lcom/google/firebase/perf/g/a;

    move-result-object v0

    sput-object v0, Lcom/google/firebase/perf/e/c;->f:Lcom/google/firebase/perf/g/a;

    return-void
.end method

.method public constructor <init>(Lcom/google/firebase/perf/util/a;Lcom/google/firebase/perf/h/k;Lcom/google/firebase/perf/e/a;Lcom/google/firebase/perf/e/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroidx/fragment/app/m$l;-><init>()V

    .line 2
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lcom/google/firebase/perf/e/c;->a:Ljava/util/WeakHashMap;

    .line 3
    iput-object p1, p0, Lcom/google/firebase/perf/e/c;->b:Lcom/google/firebase/perf/util/a;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/perf/e/c;->c:Lcom/google/firebase/perf/h/k;

    .line 5
    iput-object p3, p0, Lcom/google/firebase/perf/e/c;->d:Lcom/google/firebase/perf/e/a;

    .line 6
    iput-object p4, p0, Lcom/google/firebase/perf/e/c;->e:Lcom/google/firebase/perf/e/d;

    return-void
.end method


# virtual methods
.method public f(Landroidx/fragment/app/m;Landroidx/fragment/app/Fragment;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/m$l;->f(Landroidx/fragment/app/m;Landroidx/fragment/app/Fragment;)V

    .line 2
    sget-object p1, Lcom/google/firebase/perf/e/c;->f:Lcom/google/firebase/perf/g/a;

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const-string v2, "FragmentMonitor %s.onFragmentPaused "

    invoke-virtual {p1, v2, v1}, Lcom/google/firebase/perf/g/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    iget-object p1, p0, Lcom/google/firebase/perf/e/c;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1, p2}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 4
    sget-object p1, Lcom/google/firebase/perf/e/c;->f:Lcom/google/firebase/perf/g/a;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    aput-object p2, v0, v3

    const-string p2, "FragmentMonitor: missed a fragment trace from %s"

    invoke-virtual {p1, p2, v0}, Lcom/google/firebase/perf/g/a;->k(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/google/firebase/perf/e/c;->a:Ljava/util/WeakHashMap;

    invoke-virtual {p1, p2}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/perf/metrics/Trace;

    .line 6
    iget-object v1, p0, Lcom/google/firebase/perf/e/c;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v1, p2}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object v1, p0, Lcom/google/firebase/perf/e/c;->e:Lcom/google/firebase/perf/e/d;

    invoke-virtual {v1, p2}, Lcom/google/firebase/perf/e/d;->f(Landroidx/fragment/app/Fragment;)Lcom/google/firebase/perf/util/c;

    move-result-object v1

    .line 8
    invoke-virtual {v1}, Lcom/google/firebase/perf/util/c;->d()Z

    move-result v2

    if-nez v2, :cond_1

    .line 9
    sget-object p1, Lcom/google/firebase/perf/e/c;->f:Lcom/google/firebase/perf/g/a;

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p2

    aput-object p2, v0, v3

    const-string p2, "onFragmentPaused: recorder failed to trace %s"

    invoke-virtual {p1, p2, v0}, Lcom/google/firebase/perf/g/a;->k(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    .line 10
    :cond_1
    invoke-virtual {v1}, Lcom/google/firebase/perf/util/c;->c()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/google/firebase/perf/metrics/c$a;

    invoke-static {p1, p2}, Lcom/google/firebase/perf/util/e;->a(Lcom/google/firebase/perf/metrics/Trace;Lcom/google/firebase/perf/metrics/c$a;)Lcom/google/firebase/perf/metrics/Trace;

    .line 11
    invoke-virtual {p1}, Lcom/google/firebase/perf/metrics/Trace;->stop()V

    return-void
.end method

.method public i(Landroidx/fragment/app/m;Landroidx/fragment/app/Fragment;)V
    .locals 4

    .line 1
    invoke-super {p0, p1, p2}, Landroidx/fragment/app/m$l;->i(Landroidx/fragment/app/m;Landroidx/fragment/app/Fragment;)V

    .line 2
    sget-object p1, Lcom/google/firebase/perf/e/c;->f:Lcom/google/firebase/perf/g/a;

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-string v1, "FragmentMonitor %s.onFragmentResumed"

    invoke-virtual {p1, v1, v0}, Lcom/google/firebase/perf/g/a;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    new-instance p1, Lcom/google/firebase/perf/metrics/Trace;

    .line 4
    invoke-virtual {p0, p2}, Lcom/google/firebase/perf/e/c;->o(Landroidx/fragment/app/Fragment;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/google/firebase/perf/e/c;->c:Lcom/google/firebase/perf/h/k;

    iget-object v2, p0, Lcom/google/firebase/perf/e/c;->b:Lcom/google/firebase/perf/util/a;

    iget-object v3, p0, Lcom/google/firebase/perf/e/c;->d:Lcom/google/firebase/perf/e/a;

    invoke-direct {p1, v0, v1, v2, v3}, Lcom/google/firebase/perf/metrics/Trace;-><init>(Ljava/lang/String;Lcom/google/firebase/perf/h/k;Lcom/google/firebase/perf/util/a;Lcom/google/firebase/perf/e/a;)V

    .line 5
    invoke-virtual {p1}, Lcom/google/firebase/perf/metrics/Trace;->start()V

    .line 6
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "No parent"

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getParentFragment()Landroidx/fragment/app/Fragment;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    const-string v1, "Parent_fragment"

    .line 8
    invoke-virtual {p1, v1, v0}, Lcom/google/firebase/perf/metrics/Trace;->putAttribute(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 10
    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Hosting_activity"

    .line 11
    invoke-virtual {p1, v1, v0}, Lcom/google/firebase/perf/metrics/Trace;->putAttribute(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    :cond_1
    iget-object v0, p0, Lcom/google/firebase/perf/e/c;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p2, p1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    iget-object p1, p0, Lcom/google/firebase/perf/e/c;->e:Lcom/google/firebase/perf/e/d;

    invoke-virtual {p1, p2}, Lcom/google/firebase/perf/e/d;->d(Landroidx/fragment/app/Fragment;)V

    return-void
.end method

.method public o(Landroidx/fragment/app/Fragment;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "_st_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method
