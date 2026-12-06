.class public final Llive/hms/video/e/o;
.super Ljava/lang/Object;
.source "SDKDelegate.kt"


# instance fields
.field private final A:Llive/hms/video/sdk/managers/i;

.field private final B:Llive/hms/video/sdk/managers/g;

.field private final C:Llive/hms/video/sdk/managers/l;

.field private final D:Llive/hms/video/sdk/managers/m;

.field private final E:Llive/hms/video/sdk/managers/n;

.field private final F:Llive/hms/video/sdk/managers/h;

.field private final G:Llive/hms/video/sdk/managers/s;

.field private final H:Llive/hms/video/sdk/managers/p;

.field private final I:Llive/hms/video/sdk/managers/q;

.field private final J:Llive/hms/video/sdk/managers/c;

.field private final K:Llive/hms/video/e/t;

.field private final L:Llive/hms/video/sdk/managers/d;

.field private final M:Llive/hms/video/sdk/managers/o;

.field private final N:Llive/hms/video/a/d/q;

.field private final O:Llive/hms/video/sdk/managers/r;

.field private final P:Lkotlinx/coroutines/flow/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/x<",
            "Llive/hms/video/a/d/i;",
            ">;"
        }
    .end annotation
.end field

.field private final Q:Llive/hms/video/e/l;

.field private final R:Llive/hms/video/e/n;

.field private final S:Lkotlin/f;

.field private T:Z

.field private U:Z

.field private V:Z

.field private final a:Landroid/content/Context;

.field private final b:Llive/hms/video/media/settings/e;

.field private final c:Llive/hms/video/e/p;

.field private final d:Llive/hms/video/e/r;

.field private e:Lkotlinx/coroutines/v0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/v0<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/concurrent/atomic/AtomicBoolean;

.field private g:Llive/hms/video/signal/c/b;

.field private final h:Lkotlin/f;

.field private final i:Llive/hms/video/a/d/j;

.field private final j:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

.field private final k:Llive/hms/video/a/h/c;

.field private final l:Llive/hms/video/e/o$p0;

.field private final m:Lkotlin/f;

.field private final n:Lkotlin/f;

.field private o:Llive/hms/video/transport/models/TransportState;

.field private final p:Lkotlin/f;

.field private q:Llive/hms/video/e/i;

.field private r:Llive/hms/video/e/g;

.field private s:Llive/hms/video/e/j;

.field private t:Z

.field private final u:Llive/hms/video/sdk/managers/a;

.field private final v:Llive/hms/video/sdk/managers/b;

.field private final w:Llive/hms/video/sdk/managers/e;

.field private final x:Llive/hms/video/sdk/managers/f;

.field private final y:Llive/hms/video/sdk/managers/j;

.field private final z:Llive/hms/video/sdk/managers/k;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    const-string v5, "applicationContext"

    invoke-static {v1, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "hmsTrackSettings"

    invoke-static {v2, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "hmsLogSettings"

    move-object/from16 v6, p3

    invoke-static {v6, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "store"

    invoke-static {v3, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v5, "analyticsEventLevel"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object v1, v0, Llive/hms/video/e/o;->a:Landroid/content/Context;

    .line 3
    iput-object v2, v0, Llive/hms/video/e/o;->b:Llive/hms/video/media/settings/e;

    .line 4
    iput-object v3, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    .line 5
    new-instance v1, Llive/hms/video/e/r;

    invoke-direct {v1}, Llive/hms/video/e/r;-><init>()V

    iput-object v1, v0, Llive/hms/video/e/o;->d:Llive/hms/video/e/r;

    .line 6
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, v0, Llive/hms/video/e/o;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 7
    new-instance v1, Llive/hms/video/e/o$t;

    invoke-direct {v1, v0}, Llive/hms/video/e/o$t;-><init>(Llive/hms/video/e/o;)V

    invoke-static {v1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->h:Lkotlin/f;

    .line 8
    new-instance v1, Llive/hms/video/a/d/j;

    new-instance v2, Llive/hms/video/e/o$k0;

    invoke-direct {v2, v0}, Llive/hms/video/e/o$k0;-><init>(Llive/hms/video/e/o;)V

    invoke-direct {v1, v2}, Llive/hms/video/a/d/j;-><init>(Llive/hms/video/b/f;)V

    iput-object v1, v0, Llive/hms/video/e/o;->i:Llive/hms/video/a/d/j;

    .line 9
    new-instance v2, Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    .line 10
    new-instance v3, Llive/hms/video/e/o$b;

    invoke-direct {v3, v0}, Llive/hms/video/e/o$b;-><init>(Llive/hms/video/e/o;)V

    .line 11
    invoke-direct {v2, v1, v3}, Llive/hms/video/sdk/managers/local/muteonphonecall/a;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/c;Lkotlin/u/c/a;)V

    iput-object v2, v0, Llive/hms/video/e/o;->j:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    .line 12
    new-instance v1, Llive/hms/video/a/h/c;

    invoke-direct {v1, v2}, Llive/hms/video/a/h/c;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/a;)V

    iput-object v1, v0, Llive/hms/video/e/o;->k:Llive/hms/video/a/h/c;

    .line 13
    new-instance v1, Llive/hms/video/e/o$p0;

    invoke-direct {v1, v0}, Llive/hms/video/e/o$p0;-><init>(Llive/hms/video/e/o;)V

    iput-object v1, v0, Llive/hms/video/e/o;->l:Llive/hms/video/e/o$p0;

    .line 14
    new-instance v1, Llive/hms/video/e/o$o0;

    invoke-direct {v1, v0, v4}, Llive/hms/video/e/o$o0;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V

    invoke-static {v1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->m:Lkotlin/f;

    .line 15
    new-instance v1, Llive/hms/video/e/o$k;

    invoke-direct {v1, v0}, Llive/hms/video/e/o$k;-><init>(Llive/hms/video/e/o;)V

    invoke-static {v1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->n:Lkotlin/f;

    .line 16
    sget-object v1, Llive/hms/video/transport/models/TransportState;->Disconnected:Llive/hms/video/transport/models/TransportState;

    iput-object v1, v0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    .line 17
    new-instance v1, Llive/hms/video/e/o$j;

    invoke-direct {v1, v0}, Llive/hms/video/e/o$j;-><init>(Llive/hms/video/e/o;)V

    invoke-static {v1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->p:Lkotlin/f;

    .line 18
    new-instance v1, Llive/hms/video/sdk/managers/a;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/a;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->u:Llive/hms/video/sdk/managers/a;

    .line 19
    new-instance v1, Llive/hms/video/sdk/managers/b;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/b;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->v:Llive/hms/video/sdk/managers/b;

    .line 20
    new-instance v1, Llive/hms/video/sdk/managers/e;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/e;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->w:Llive/hms/video/sdk/managers/e;

    .line 21
    new-instance v1, Llive/hms/video/sdk/managers/f;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/f;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->x:Llive/hms/video/sdk/managers/f;

    .line 22
    new-instance v1, Llive/hms/video/sdk/managers/j;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/j;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->y:Llive/hms/video/sdk/managers/j;

    .line 23
    new-instance v1, Llive/hms/video/sdk/managers/k;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/k;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->z:Llive/hms/video/sdk/managers/k;

    .line 24
    new-instance v1, Llive/hms/video/sdk/managers/i;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/i;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->A:Llive/hms/video/sdk/managers/i;

    .line 25
    new-instance v1, Llive/hms/video/sdk/managers/g;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/g;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->B:Llive/hms/video/sdk/managers/g;

    .line 26
    new-instance v1, Llive/hms/video/sdk/managers/l;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/l;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->C:Llive/hms/video/sdk/managers/l;

    .line 27
    new-instance v1, Llive/hms/video/sdk/managers/m;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/m;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->D:Llive/hms/video/sdk/managers/m;

    .line 28
    new-instance v1, Llive/hms/video/sdk/managers/n;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/n;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->E:Llive/hms/video/sdk/managers/n;

    .line 29
    new-instance v1, Llive/hms/video/sdk/managers/h;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/h;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->F:Llive/hms/video/sdk/managers/h;

    .line 30
    new-instance v1, Llive/hms/video/sdk/managers/s;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/s;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->G:Llive/hms/video/sdk/managers/s;

    .line 31
    new-instance v1, Llive/hms/video/sdk/managers/p;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/p;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->H:Llive/hms/video/sdk/managers/p;

    .line 32
    new-instance v1, Llive/hms/video/sdk/managers/q;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/q;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->I:Llive/hms/video/sdk/managers/q;

    .line 33
    new-instance v1, Llive/hms/video/sdk/managers/c;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/sdk/managers/c;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->J:Llive/hms/video/sdk/managers/c;

    .line 34
    new-instance v1, Llive/hms/video/e/t;

    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-direct {v1, v2}, Llive/hms/video/e/t;-><init>(Llive/hms/video/e/p;)V

    iput-object v1, v0, Llive/hms/video/e/o;->K:Llive/hms/video/e/t;

    .line 35
    new-instance v1, Llive/hms/video/sdk/managers/d;

    .line 36
    iget-object v2, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    .line 37
    iget-object v3, v0, Llive/hms/video/e/o;->C:Llive/hms/video/sdk/managers/l;

    .line 38
    iget-object v4, v0, Llive/hms/video/e/o;->w:Llive/hms/video/sdk/managers/e;

    .line 39
    invoke-direct {v1, v2, v3, v4}, Llive/hms/video/sdk/managers/d;-><init>(Llive/hms/video/e/p;Llive/hms/video/sdk/managers/l;Llive/hms/video/sdk/managers/e;)V

    iput-object v1, v0, Llive/hms/video/e/o;->L:Llive/hms/video/sdk/managers/d;

    .line 40
    new-instance v1, Llive/hms/video/sdk/managers/o;

    .line 41
    iget-object v6, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    .line 42
    iget-object v7, v0, Llive/hms/video/e/o;->C:Llive/hms/video/sdk/managers/l;

    .line 43
    iget-object v8, v0, Llive/hms/video/e/o;->D:Llive/hms/video/sdk/managers/m;

    .line 44
    iget-object v9, v0, Llive/hms/video/e/o;->w:Llive/hms/video/sdk/managers/e;

    .line 45
    iget-object v10, v0, Llive/hms/video/e/o;->x:Llive/hms/video/sdk/managers/f;

    .line 46
    iget-object v11, v0, Llive/hms/video/e/o;->E:Llive/hms/video/sdk/managers/n;

    .line 47
    iget-object v12, v0, Llive/hms/video/e/o;->A:Llive/hms/video/sdk/managers/i;

    move-object v5, v1

    .line 48
    invoke-direct/range {v5 .. v12}, Llive/hms/video/sdk/managers/o;-><init>(Llive/hms/video/e/p;Llive/hms/video/sdk/managers/l;Llive/hms/video/sdk/managers/m;Llive/hms/video/sdk/managers/e;Llive/hms/video/sdk/managers/f;Llive/hms/video/sdk/managers/n;Llive/hms/video/sdk/managers/i;)V

    iput-object v1, v0, Llive/hms/video/e/o;->M:Llive/hms/video/sdk/managers/o;

    .line 49
    new-instance v1, Llive/hms/video/a/d/q;

    invoke-direct/range {p0 .. p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v14

    .line 50
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v2

    .line 51
    invoke-static {v2}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v17

    const-wide/16 v15, 0x0

    const/16 v18, 0x2

    const/16 v19, 0x0

    move-object v13, v1

    invoke-direct/range {v13 .. v19}, Llive/hms/video/a/d/q;-><init>(Llive/hms/video/f/b;JLkotlinx/coroutines/o0;ILkotlin/u/d/g;)V

    iput-object v1, v0, Llive/hms/video/e/o;->N:Llive/hms/video/a/d/q;

    .line 52
    new-instance v9, Llive/hms/video/sdk/managers/r;

    .line 53
    iget-object v3, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    .line 54
    invoke-virtual {v1}, Llive/hms/video/a/d/q;->l()Lkotlinx/coroutines/flow/x;

    move-result-object v4

    .line 55
    iget-object v5, v0, Llive/hms/video/e/o;->j:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    .line 56
    new-instance v6, Llive/hms/video/e/o$m0;

    invoke-direct {v6, v0}, Llive/hms/video/e/o$m0;-><init>(Llive/hms/video/e/o;)V

    .line 57
    iget-object v7, v0, Llive/hms/video/e/o;->i:Llive/hms/video/a/d/j;

    .line 58
    new-instance v8, Llive/hms/video/e/o$n0;

    invoke-direct {v8, v0}, Llive/hms/video/e/o$n0;-><init>(Llive/hms/video/e/o;)V

    move-object v2, v9

    .line 59
    invoke-direct/range {v2 .. v8}, Llive/hms/video/sdk/managers/r;-><init>(Llive/hms/video/e/p;Lkotlinx/coroutines/flow/x;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Lkotlin/u/c/l;Llive/hms/video/a/d/j;Lkotlin/u/c/l;)V

    iput-object v9, v0, Llive/hms/video/e/o;->O:Llive/hms/video/sdk/managers/r;

    .line 60
    iget-object v1, v0, Llive/hms/video/e/o;->N:Llive/hms/video/a/d/q;

    invoke-virtual {v1}, Llive/hms/video/a/d/q;->l()Lkotlinx/coroutines/flow/x;

    move-result-object v1

    .line 61
    new-instance v2, Llive/hms/video/e/o$f0;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, Llive/hms/video/e/o$f0;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    invoke-static {v1, v2}, Lkotlinx/coroutines/flow/g;->w(Lkotlinx/coroutines/flow/x;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/x;

    move-result-object v1

    .line 62
    new-instance v2, Llive/hms/video/e/o$g0;

    invoke-direct {v2, v0, v3}, Llive/hms/video/e/o$g0;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    invoke-static {v1, v2}, Lkotlinx/coroutines/flow/g;->t(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;

    move-result-object v4

    .line 63
    invoke-static {}, Lkotlinx/coroutines/d1;->a()Lkotlinx/coroutines/i0;

    move-result-object v1

    invoke-static {v1}, Lkotlinx/coroutines/p0;->a(Lkotlin/t/g;)Lkotlinx/coroutines/o0;

    move-result-object v5

    .line 64
    sget-object v6, Lkotlinx/coroutines/flow/c0;->a:Lkotlinx/coroutines/flow/c0$a;

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x3

    const/4 v12, 0x0

    invoke-static/range {v6 .. v12}, Lkotlinx/coroutines/flow/c0$a;->b(Lkotlinx/coroutines/flow/c0$a;JJILjava/lang/Object;)Lkotlinx/coroutines/flow/c0;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x4

    const/4 v9, 0x0

    .line 65
    invoke-static/range {v4 .. v9}, Lkotlinx/coroutines/flow/g;->z(Lkotlinx/coroutines/flow/e;Lkotlinx/coroutines/o0;Lkotlinx/coroutines/flow/c0;IILjava/lang/Object;)Lkotlinx/coroutines/flow/x;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->P:Lkotlinx/coroutines/flow/x;

    .line 66
    new-instance v1, Llive/hms/video/e/l;

    iget-object v2, v0, Llive/hms/video/e/o;->P:Lkotlinx/coroutines/flow/x;

    iget-object v3, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    new-instance v4, Llive/hms/video/e/o$q;

    invoke-direct {v4, v0}, Llive/hms/video/e/o$q;-><init>(Llive/hms/video/e/o;)V

    invoke-direct {v1, v2, v3, v4}, Llive/hms/video/e/l;-><init>(Lkotlinx/coroutines/flow/x;Llive/hms/video/e/p;Lkotlin/u/c/a;)V

    iput-object v1, v0, Llive/hms/video/e/o;->Q:Llive/hms/video/e/l;

    .line 67
    new-instance v1, Llive/hms/video/e/n;

    iget-object v2, v0, Llive/hms/video/e/o;->P:Lkotlinx/coroutines/flow/x;

    iget-object v3, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    new-instance v4, Llive/hms/video/e/o$a0;

    invoke-direct {v4, v0}, Llive/hms/video/e/o$a0;-><init>(Llive/hms/video/e/o;)V

    invoke-direct {v1, v2, v3, v4}, Llive/hms/video/e/n;-><init>(Lkotlinx/coroutines/flow/x;Llive/hms/video/e/p;Lkotlin/u/c/a;)V

    iput-object v1, v0, Llive/hms/video/e/o;->R:Llive/hms/video/e/n;

    .line 68
    new-instance v1, Llive/hms/video/e/o$p;

    invoke-direct {v1, v0}, Llive/hms/video/e/o$p;-><init>(Llive/hms/video/e/o;)V

    invoke-static {v1}, Lkotlin/g;->a(Lkotlin/u/c/a;)Lkotlin/f;

    move-result-object v1

    iput-object v1, v0, Llive/hms/video/e/o;->S:Lkotlin/f;

    return-void
.end method

.method public static final synthetic A(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->H:Llive/hms/video/sdk/managers/p;

    return-object p0
.end method

.method public static final synthetic B(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/k;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->z:Llive/hms/video/sdk/managers/k;

    return-object p0
.end method

.method public static final synthetic C(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/q;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->I:Llive/hms/video/sdk/managers/q;

    return-object p0
.end method

.method public static final synthetic D(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->C:Llive/hms/video/sdk/managers/l;

    return-object p0
.end method

.method private final D0()Lkotlinx/coroutines/z1;
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/e/o$r;

    const/4 v1, 0x0

    invoke-direct {v3, p0, v1}, Llive/hms/video/e/o$r;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object v0

    return-object v0
.end method

.method public static final synthetic E(Llive/hms/video/e/o;)Llive/hms/video/e/t;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->K:Llive/hms/video/e/t;

    return-object p0
.end method

.method private final E0()V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/e/o$s;

    const/4 v1, 0x0

    invoke-direct {v3, p0, v1}, Llive/hms/video/e/o$s;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public static final synthetic F(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/n;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->E:Llive/hms/video/sdk/managers/n;

    return-object p0
.end method

.method public static final synthetic G(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/s;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->G:Llive/hms/video/sdk/managers/s;

    return-object p0
.end method

.method private final G0(Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/h;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/e/o$v;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/e/o$v;

    iget v1, v0, Llive/hms/video/e/o$v;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$v;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$v;

    invoke-direct {v0, p0, p2}, Llive/hms/video/e/o$v;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/e/o$v;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/o$v;->e:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llive/hms/video/e/o$v;->b:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/sdk/models/h;

    iget-object v0, v0, Llive/hms/video/e/o$v;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    :try_start_0
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto/16 :goto_7

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p2, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {p2}, Llive/hms/video/e/p;->p()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_3

    move-object p2, v4

    goto :goto_1

    .line 5
    :cond_3
    iget-object v2, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v2, p2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p2

    :goto_1
    const/4 v2, 0x0

    if-nez p2, :cond_4

    goto :goto_2

    .line 6
    :cond_4
    invoke-virtual {p2}, Llive/hms/video/sdk/models/l;->l()Z

    move-result v5

    if-nez v5, :cond_5

    const/4 v2, 0x1

    :cond_5
    :goto_2
    if-eqz v2, :cond_8

    .line 7
    invoke-direct {p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v2

    invoke-interface {v2}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v2

    .line 8
    sget-object v5, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {p2}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object p2

    if-nez p1, :cond_6

    move-object v6, v4

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v6

    :goto_3
    if-nez p1, :cond_7

    move-object v7, v4

    goto :goto_4

    :cond_7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v7

    :goto_4
    invoke-virtual {v5, p2, v6, v7}, Llive/hms/video/b/b;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Llive/hms/video/b/a;

    move-result-object p2

    .line 9
    invoke-virtual {v2, p2}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 10
    invoke-virtual {v2}, Llive/hms/video/b/c;->d()V

    :cond_8
    if-nez p1, :cond_9

    goto :goto_8

    .line 11
    :cond_9
    :try_start_1
    invoke-direct {p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object p2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->a()[Llive/hms/video/media/tracks/i;

    move-result-object v2

    iput-object p0, v0, Llive/hms/video/e/o$v;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/e/o$v;->b:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/e/o$v;->e:I

    invoke-interface {p2, v2, v0}, Llive/hms/video/f/b;->A([Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p2, v1, :cond_a

    return-object v1

    :cond_a
    move-object v0, p0

    .line 12
    :goto_5
    :try_start_2
    check-cast p2, Ljava/util/List;

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_6
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/media/tracks/i;

    .line 15
    new-instance v3, Llive/hms/video/sdk/models/x$h;

    .line 16
    sget-object v5, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_ADDED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 17
    invoke-direct {v3, v5, v2, p1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 18
    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_6

    .line 19
    :cond_b
    invoke-direct {v0, v1}, Llive/hms/video/e/o;->r0(Ljava/util/List;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_0

    move-object v4, p1

    goto :goto_8

    :catch_1
    move-exception p1

    move-object v0, p0

    .line 20
    :goto_7
    iget-object p2, v0, Llive/hms/video/e/o;->s:Llive/hms/video/e/j;

    if-nez p2, :cond_c

    goto :goto_8

    :cond_c
    invoke-interface {p2, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    sget-object v4, Lkotlin/q;->a:Lkotlin/q;

    :goto_8
    if-nez v4, :cond_d

    const-string p1, "SDKDelegate"

    const-string p2, "onPeerListNotificationHandled() :: Local Peer is null"

    .line 21
    invoke-static {p1, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    :cond_d
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static final synthetic H(Llive/hms/video/e/o;)Llive/hms/video/sdk/models/w;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object p0

    return-object p0
.end method

.method private final H0(Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/i;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Llive/hms/video/e/o$w;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Llive/hms/video/e/o$w;

    iget v1, v0, Llive/hms/video/e/o$w;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$w;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$w;

    invoke-direct {v0, p0, p3}, Llive/hms/video/e/o$w;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p3, v0, Llive/hms/video/e/o$w;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/o$w;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llive/hms/video/e/o$w;->c:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Llive/hms/video/e/d;

    iget-object p1, v0, Llive/hms/video/e/o$w;->b:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/media/tracks/i;

    iget-object v0, v0, Llive/hms/video/e/o$w;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    :try_start_0
    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_1
    invoke-direct {p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object p3

    iput-object p0, v0, Llive/hms/video/e/o$w;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/e/o$w;->b:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/e/o$w;->c:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/e/o$w;->f:I

    invoke-interface {p3, p1, v0}, Llive/hms/video/f/b;->r(Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    .line 5
    :goto_1
    invoke-interface {p2}, Llive/hms/video/e/d;->onSuccess()V

    .line 6
    invoke-virtual {v0, v3}, Llive/hms/video/e/o;->S0(Z)V

    .line 7
    iget-object p3, v0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {p3}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p3

    if-nez p3, :cond_4

    goto :goto_2

    .line 8
    :cond_4
    invoke-virtual {p3}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    new-array v1, v3, [Llive/hms/video/sdk/models/x$h;

    const/4 v2, 0x0

    .line 9
    new-instance v3, Llive/hms/video/sdk/models/x$h;

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_ADDED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v3, v4, p1, p3}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    aput-object v3, v1, v2

    invoke-static {v1}, Lkotlin/collections/m;->e([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    .line 10
    invoke-direct {v0, p1}, Llive/hms/video/e/o;->r0(Ljava/util/List;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    .line 11
    invoke-interface {p2, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 12
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static final synthetic I(Llive/hms/video/e/o;)Llive/hms/video/e/r;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->d:Llive/hms/video/e/r;

    return-object p0
.end method

.method public static final synthetic J(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/o;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->M:Llive/hms/video/sdk/managers/o;

    return-object p0
.end method

.method public static final synthetic K(Llive/hms/video/e/o;)Llive/hms/video/e/n;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->R:Llive/hms/video/e/n;

    return-object p0
.end method

.method public static final synthetic L(Llive/hms/video/e/o;)Llive/hms/video/e/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    return-object p0
.end method

.method public static final synthetic M(Llive/hms/video/e/o;)Llive/hms/video/a/d/j;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->i:Llive/hms/video/a/d/j;

    return-object p0
.end method

.method public static final synthetic N(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/r;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->O:Llive/hms/video/sdk/managers/r;

    return-object p0
.end method

.method public static final synthetic O(Llive/hms/video/e/o;)Llive/hms/video/a/h/c;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->k:Llive/hms/video/a/h/c;

    return-object p0
.end method

.method public static final synthetic P(Llive/hms/video/e/o;)Llive/hms/video/f/b;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic Q(Llive/hms/video/e/o;)Llive/hms/video/e/o$p0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->l:Llive/hms/video/e/o$p0;

    return-object p0
.end method

.method private final Q0(Llive/hms/video/sdk/models/h;)V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    .line 2
    iget-object v1, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v1

    if-eqz v0, :cond_0

    if-eqz v1, :cond_0

    if-eqz p1, :cond_0

    .line 3
    iget-boolean v2, p0, Llive/hms/video/e/o;->t:Z

    if-nez v2, :cond_1

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->a()[Llive/hms/video/media/tracks/i;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Llive/hms/video/e/g;->c(Llive/hms/video/sdk/models/q;[Llive/hms/video/media/tracks/i;)V

    const/4 p1, 0x1

    .line 5
    iput-boolean p1, p0, Llive/hms/video/e/o;->t:Z

    .line 6
    invoke-direct {p0}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    invoke-virtual {v0, p1}, Llive/hms/video/sdk/models/w;->g(Z)V

    goto :goto_0

    :cond_0
    const-string p1, "SDKDelegate"

    const-string v0, "onRoleChangeHandled() :: hmsPreviewListener is null"

    .line 7
    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final synthetic R(Llive/hms/video/e/o;)Llive/hms/video/transport/models/TransportState;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    return-object p0
.end method

.method public static final synthetic S(Llive/hms/video/e/o;)Llive/hms/video/a/d/q;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->N:Llive/hms/video/a/d/q;

    return-object p0
.end method

.method public static final synthetic T(Llive/hms/video/e/o;Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/e/o;->y0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic U(Llive/hms/video/e/o;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Llive/hms/video/e/o;->U:Z

    return p0
.end method

.method public static final synthetic V(Llive/hms/video/e/o;)Lkotlinx/coroutines/z1;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->D0()Lkotlinx/coroutines/z1;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic W(Llive/hms/video/e/o;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->E0()V

    return-void
.end method

.method public static final synthetic X(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/e/o;->G0(Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic Y(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Llive/hms/video/e/o;->H0(Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic Z(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/e/o;->Q0(Llive/hms/video/sdk/models/h;)V

    return-void
.end method

.method private final Z0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-virtual {v0}, Llive/hms/video/utils/j;->j()Lkotlin/t/g;

    move-result-object v0

    new-instance v1, Llive/hms/video/e/o$l0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Llive/hms/video/e/o$l0;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static final synthetic a(Llive/hms/video/e/o;Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/e/o;->l0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic a0(Llive/hms/video/e/o;Llive/hms/video/e/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->s:Llive/hms/video/e/j;

    return-void
.end method

.method private final a1(Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/h;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/e/o$q0;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/e/o$q0;

    iget v1, v0, Llive/hms/video/e/o$q0;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$q0;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$q0;

    invoke-direct {v0, p0, p2}, Llive/hms/video/e/o$q0;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/e/o$q0;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/o$q0;->f:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llive/hms/video/e/o$q0;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    iget-object v1, v0, Llive/hms/video/e/o$q0;->b:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/sdk/models/h;

    iget-object v0, v0, Llive/hms/video/e/o$q0;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_7

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v2

    const/4 v4, 0x0

    if-nez v2, :cond_4

    :cond_3
    :goto_1
    const/4 v2, 0x0

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/d;->a()Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_5

    goto :goto_1

    :cond_5
    const-string v5, "video"

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-ne v2, v3, :cond_3

    const/4 v2, 0x1

    :goto_2
    const/4 v5, 0x0

    if-nez v2, :cond_7

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v2

    if-nez v2, :cond_6

    goto :goto_3

    :cond_6
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v2

    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 7
    :goto_3
    invoke-virtual {p1, v5}, Llive/hms/video/sdk/models/h;->t(Llive/hms/video/media/tracks/e;)V

    .line 8
    :cond_7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v2

    if-nez v2, :cond_9

    :cond_8
    :goto_4
    const/4 v2, 0x0

    goto :goto_5

    :cond_9
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/d;->a()Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_a

    goto :goto_4

    :cond_a
    const-string v6, "audio"

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-ne v2, v3, :cond_8

    const/4 v2, 0x1

    :goto_5
    if-nez v2, :cond_c

    .line 9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v2

    if-nez v2, :cond_b

    goto :goto_6

    :cond_b
    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v2

    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 10
    :goto_6
    invoke-virtual {p1, v5}, Llive/hms/video/sdk/models/h;->s(Llive/hms/video/media/tracks/c;)V

    .line 11
    :cond_c
    invoke-direct {p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v2

    new-array v4, v4, [Llive/hms/video/media/tracks/i;

    .line 12
    invoke-interface {p2, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_f

    check-cast v4, [Llive/hms/video/media/tracks/i;

    .line 13
    iput-object p0, v0, Llive/hms/video/e/o$q0;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/e/o$q0;->b:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/e/o$q0;->c:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/e/o$q0;->f:I

    invoke-interface {v2, v4, v0}, Llive/hms/video/f/b;->y([Llive/hms/video/media/tracks/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_d

    return-object v1

    :cond_d
    move-object v0, p0

    move-object v1, p1

    move-object p1, p2

    .line 14
    :goto_7
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 15
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/media/tracks/i;

    .line 16
    new-instance v3, Llive/hms/video/sdk/models/x$h;

    .line 17
    sget-object v4, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_REMOVED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    const-string v5, "hmsTrack"

    .line 18
    invoke-static {v2, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    invoke-direct {v3, v4, v2, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 20
    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 21
    :cond_e
    invoke-direct {v0, p2}, Llive/hms/video/e/o;->r0(Ljava/util/List;)V

    .line 22
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 23
    :cond_f
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final synthetic b(Llive/hms/video/e/o;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/e/o;->r0(Ljava/util/List;)V

    return-void
.end method

.method public static final synthetic b0(Llive/hms/video/e/o;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/e/o;->T:Z

    return-void
.end method

.method public static final synthetic c(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/a;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->u:Llive/hms/video/sdk/managers/a;

    return-object p0
.end method

.method public static final synthetic c0(Llive/hms/video/e/o;Llive/hms/video/e/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    return-void
.end method

.method public static final synthetic d(Llive/hms/video/e/o;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->a:Landroid/content/Context;

    return-object p0
.end method

.method public static final synthetic d0(Llive/hms/video/e/o;Llive/hms/video/e/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    return-void
.end method

.method public static final synthetic e(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/b;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->v:Llive/hms/video/sdk/managers/b;

    return-object p0
.end method

.method public static final synthetic e0(Llive/hms/video/e/o;Llive/hms/video/signal/c/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->g:Llive/hms/video/signal/c/b;

    return-void
.end method

.method public static final synthetic f(Llive/hms/video/e/o;)Ljava/util/concurrent/atomic/AtomicBoolean;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-object p0
.end method

.method public static final synthetic f0(Llive/hms/video/e/o;Lkotlinx/coroutines/v0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->e:Lkotlinx/coroutines/v0;

    return-void
.end method

.method public static final synthetic g(Llive/hms/video/e/o;)Llive/hms/video/e/j;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->s:Llive/hms/video/e/j;

    return-object p0
.end method

.method public static final synthetic g0(Llive/hms/video/e/o;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/e/o;->t:Z

    return-void
.end method

.method public static final synthetic h(Llive/hms/video/e/o;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Llive/hms/video/e/o;->T:Z

    return p0
.end method

.method public static final synthetic h0(Llive/hms/video/e/o;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/e/o;->U:Z

    return-void
.end method

.method public static final synthetic i(Llive/hms/video/e/o;)Llive/hms/video/audio/HMSAudioManager;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->s0()Llive/hms/video/audio/HMSAudioManager;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic i0(Llive/hms/video/e/o;Llive/hms/video/transport/models/TransportState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    return-void
.end method

.method public static final synthetic j(Llive/hms/video/e/o;)Llive/hms/video/e/g;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    return-object p0
.end method

.method public static final synthetic j0(Llive/hms/video/e/o;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/e/o;->Z0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic k(Llive/hms/video/e/o;)Llive/hms/video/media/settings/e;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->b:Llive/hms/video/media/settings/e;

    return-object p0
.end method

.method public static final synthetic k0(Llive/hms/video/e/o;Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Llive/hms/video/e/o;->a1(Llive/hms/video/sdk/models/h;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic l(Llive/hms/video/e/o;)Llive/hms/video/e/i;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    return-object p0
.end method

.method private final l0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/z/b;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/e/o$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/e/o$a;

    iget v1, v0, Llive/hms/video/e/o$a;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$a;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$a;

    invoke-direct {v0, p0, p2}, Llive/hms/video/e/o$a;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/e/o$a;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/o$a;->e:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const-string v5, "OnPolicyChangeManager"

    const/4 v6, 0x0

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_6

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object p1, v0, Llive/hms/video/e/o$a;->b:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/sdk/models/h;

    iget-object v2, v0, Llive/hms/video/e/o$a;->a:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object p2, p1

    move-object p1, v2

    goto/16 :goto_3

    :cond_3
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    const-string p2, "applyRoleSettings with role = "

    .line 4
    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v5, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {p2}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p2

    if-nez p2, :cond_4

    goto :goto_1

    .line 6
    :cond_4
    invoke-virtual {p2, p1}, Llive/hms/video/sdk/models/l;->m(Llive/hms/video/sdk/models/z/b;)V

    :goto_1
    if-nez p2, :cond_5

    goto/16 :goto_9

    .line 7
    :cond_5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v2

    if-nez v2, :cond_6

    :goto_2
    move-object v2, v6

    goto :goto_5

    :cond_6
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/d;->d()Llive/hms/video/sdk/models/z/g;

    move-result-object v2

    if-nez v2, :cond_7

    goto :goto_2

    .line 8
    :cond_7
    invoke-virtual {p2}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v7

    if-nez v7, :cond_8

    move-object v2, v6

    goto :goto_4

    .line 9
    :cond_8
    invoke-virtual {v7}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v8

    invoke-virtual {v8}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->a()Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    move-result-object v8

    .line 10
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/g;->a()I

    move-result v9

    invoke-virtual {v8, v9}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->d(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 11
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/g;->c()I

    move-result v9

    invoke-virtual {v8, v9}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 12
    new-instance v9, Llive/hms/video/media/settings/f;

    .line 13
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/g;->e()I

    move-result v10

    .line 14
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/g;->d()I

    move-result v2

    .line 15
    invoke-direct {v9, v10, v2}, Llive/hms/video/media/settings/f;-><init>(II)V

    .line 16
    invoke-virtual {v8, v9}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->f(Llive/hms/video/media/settings/f;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 17
    invoke-virtual {v8}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v2

    .line 18
    iput-object p1, v0, Llive/hms/video/e/o$a;->a:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/e/o$a;->b:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/e/o$a;->e:I

    invoke-virtual {v7, v2, v0}, Llive/hms/video/media/tracks/e;->A(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    return-object v1

    .line 19
    :cond_9
    :goto_3
    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    :goto_4
    if-nez v2, :cond_a

    const-string v2, "Video Track of Local Peer is null"

    .line 20
    invoke-static {v5, v2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    :cond_a
    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    :goto_5
    if-nez v2, :cond_b

    const-string v2, "Publish Params or Video params is null"

    .line 22
    invoke-static {v5, v2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    :cond_b
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object p1

    if-nez p1, :cond_c

    goto :goto_8

    :cond_c
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->b()Llive/hms/video/sdk/models/z/a;

    move-result-object p1

    if-nez p1, :cond_d

    goto :goto_8

    .line 24
    :cond_d
    invoke-virtual {p2}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object p2

    if-nez p2, :cond_e

    goto :goto_7

    .line 25
    :cond_e
    invoke-virtual {p2}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/b;->a()Llive/hms/video/media/settings/b$a;

    move-result-object v2

    .line 26
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/a;->a()I

    move-result p1

    invoke-virtual {v2, p1}, Llive/hms/video/media/settings/b$a;->c(I)Llive/hms/video/media/settings/b$a;

    .line 27
    invoke-virtual {v2}, Llive/hms/video/media/settings/b$a;->a()Llive/hms/video/media/settings/b;

    move-result-object p1

    .line 28
    iput-object v6, v0, Llive/hms/video/e/o$a;->a:Ljava/lang/Object;

    iput-object v6, v0, Llive/hms/video/e/o$a;->b:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/e/o$a;->e:I

    invoke-virtual {p2, p1, v0}, Llive/hms/video/media/tracks/c;->w(Llive/hms/video/media/settings/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_f

    return-object v1

    .line 29
    :cond_f
    :goto_6
    sget-object v6, Lkotlin/q;->a:Lkotlin/q;

    :goto_7
    if-nez v6, :cond_10

    const-string p1, "Audio Track of Local Peer is null"

    .line 30
    invoke-static {v5, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    :cond_10
    sget-object v6, Lkotlin/q;->a:Lkotlin/q;

    :goto_8
    if-nez v6, :cond_11

    const-string p1, "Publish Params or Audio params is null"

    .line 32
    invoke-static {v5, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    :cond_11
    sget-object v6, Lkotlin/q;->a:Lkotlin/q;

    :goto_9
    if-nez v6, :cond_12

    const-string p1, "Local Peer is null"

    .line 34
    invoke-static {v5, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 35
    :cond_12
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static final synthetic m(Llive/hms/video/e/o;)Llive/hms/video/e/k;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->t0()Llive/hms/video/e/k;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic n(Llive/hms/video/e/o;)Llive/hms/video/signal/c/b;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->g:Llive/hms/video/signal/c/b;

    return-object p0
.end method

.method public static final synthetic o(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/d;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->L:Llive/hms/video/sdk/managers/d;

    return-object p0
.end method

.method public static final synthetic p(Llive/hms/video/e/o;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/e/o;->u0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic q(Llive/hms/video/e/o;)Lkotlinx/coroutines/v0;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->e:Lkotlinx/coroutines/v0;

    return-object p0
.end method

.method public static final synthetic r(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/local/muteonphonecall/b;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/e/o;->v0()Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    move-result-object p0

    return-object p0
.end method

.method private final r0(Ljava/util/List;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/sdk/models/x;

    .line 2
    instance-of v1, v0, Llive/hms/video/sdk/models/x$h;

    if-eqz v1, :cond_3

    .line 3
    check-cast v0, Llive/hms/video/sdk/models/x$h;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$h;->c()Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    move-result-object v1

    sget-object v2, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_REMOVED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    if-ne v1, v2, :cond_1

    .line 4
    iget-object v3, p0, Llive/hms/video/e/o;->i:Llive/hms/video/a/d/j;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$h;->b()Llive/hms/video/media/tracks/i;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v4

    const-wide/16 v5, 0x0

    const/4 v7, 0x2

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Llive/hms/video/a/d/j;->j(Llive/hms/video/a/d/j;Ljava/lang/String;JILjava/lang/Object;)V

    .line 5
    :cond_1
    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_2

    goto :goto_0

    .line 6
    :cond_2
    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$h;->c()Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    move-result-object v2

    .line 7
    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$h;->b()Llive/hms/video/media/tracks/i;

    move-result-object v3

    .line 8
    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$h;->a()Llive/hms/video/sdk/models/l;

    move-result-object v0

    .line 9
    invoke-interface {v1, v2, v3, v0}, Llive/hms/video/e/i;->d(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    goto :goto_0

    .line 10
    :cond_3
    instance-of v1, v0, Llive/hms/video/sdk/models/x$f;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_4

    goto :goto_1

    :cond_4
    move-object v2, v0

    check-cast v2, Llive/hms/video/sdk/models/x$f;

    invoke-virtual {v2}, Llive/hms/video/sdk/models/x$f;->b()Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    move-result-object v3

    invoke-virtual {v2}, Llive/hms/video/sdk/models/x$f;->a()Llive/hms/video/sdk/models/l;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Llive/hms/video/e/i;->b(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    :goto_1
    if-nez v2, :cond_0

    iget-object v1, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    if-nez v1, :cond_5

    goto :goto_0

    :cond_5
    check-cast v0, Llive/hms/video/sdk/models/x$f;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$f;->b()Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    move-result-object v2

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$f;->a()Llive/hms/video/sdk/models/l;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Llive/hms/video/e/g;->b(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    goto :goto_0

    .line 11
    :cond_6
    instance-of v1, v0, Llive/hms/video/sdk/models/x$a;

    if-eqz v1, :cond_8

    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_7

    goto :goto_0

    :cond_7
    check-cast v0, Llive/hms/video/sdk/models/x$a;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$a;->a()Llive/hms/video/sdk/models/i;

    move-result-object v0

    invoke-interface {v1, v0}, Llive/hms/video/e/i;->g(Llive/hms/video/sdk/models/i;)V

    goto/16 :goto_0

    .line 12
    :cond_8
    instance-of v1, v0, Llive/hms/video/sdk/models/x$g;

    if-eqz v1, :cond_c

    iget-object v1, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v1

    if-nez v1, :cond_9

    goto/16 :goto_0

    .line 13
    :cond_9
    iget-object v3, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v3, :cond_a

    goto :goto_2

    :cond_a
    move-object v2, v0

    check-cast v2, Llive/hms/video/sdk/models/x$g;

    invoke-virtual {v2}, Llive/hms/video/sdk/models/x$g;->a()Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    move-result-object v2

    invoke-interface {v3, v2, v1}, Llive/hms/video/e/i;->a(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;Llive/hms/video/sdk/models/q;)V

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    :goto_2
    if-nez v2, :cond_0

    .line 14
    iget-object v2, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    if-nez v2, :cond_b

    goto/16 :goto_0

    :cond_b
    check-cast v0, Llive/hms/video/sdk/models/x$g;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$g;->a()Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    move-result-object v0

    invoke-interface {v2, v0, v1}, Llive/hms/video/e/g;->a(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;Llive/hms/video/sdk/models/q;)V

    goto/16 :goto_0

    .line 15
    :cond_c
    instance-of v1, v0, Llive/hms/video/sdk/models/x$d;

    if-eqz v1, :cond_e

    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_d

    goto/16 :goto_0

    .line 16
    :cond_d
    new-instance v2, Llive/hms/video/sdk/models/p;

    .line 17
    check-cast v0, Llive/hms/video/sdk/models/x$d;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$d;->a()Llive/hms/video/sdk/models/l;

    move-result-object v3

    .line 18
    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$d;->b()Llive/hms/video/sdk/models/z/b;

    move-result-object v4

    .line 19
    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$d;->c()Ljava/lang/String;

    move-result-object v0

    .line 20
    invoke-direct {v2, v3, v4, v0}, Llive/hms/video/sdk/models/p;-><init>(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;Ljava/lang/String;)V

    .line 21
    invoke-interface {v1, v2}, Llive/hms/video/e/i;->j(Llive/hms/video/sdk/models/p;)V

    goto/16 :goto_0

    .line 22
    :cond_e
    instance-of v1, v0, Llive/hms/video/sdk/models/x$c;

    if-eqz v1, :cond_10

    .line 23
    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_f

    goto :goto_3

    :cond_f
    new-instance v3, Llive/hms/video/sdk/models/o;

    check-cast v0, Llive/hms/video/sdk/models/x$c;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$c;->a()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$c;->b()Llive/hms/video/sdk/models/l;

    move-result-object v5

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$c;->c()Z

    move-result v0

    invoke-direct {v3, v4, v5, v0}, Llive/hms/video/sdk/models/o;-><init>(Ljava/lang/String;Llive/hms/video/sdk/models/l;Z)V

    invoke-interface {v1, v3}, Llive/hms/video/e/i;->i(Llive/hms/video/sdk/models/o;)V

    .line 24
    :goto_3
    sget-object v6, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v7, 0x0

    const/4 v8, 0x0

    new-instance v9, Llive/hms/video/e/o$h;

    invoke-direct {v9, p0, v2}, Llive/hms/video/e/o$h;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v10, 0x3

    const/4 v11, 0x0

    invoke-static/range {v6 .. v11}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto/16 :goto_0

    .line 25
    :cond_10
    instance-of v1, v0, Llive/hms/video/sdk/models/x$e;

    if-eqz v1, :cond_0

    iget-object v1, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v1, :cond_11

    goto/16 :goto_0

    .line 26
    :cond_11
    new-instance v2, Llive/hms/video/sdk/models/a0/a;

    check-cast v0, Llive/hms/video/sdk/models/x$e;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$e;->c()Llive/hms/video/media/tracks/i;

    move-result-object v3

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$e;->b()Llive/hms/video/sdk/models/l;

    move-result-object v4

    invoke-virtual {v0}, Llive/hms/video/sdk/models/x$e;->a()Z

    move-result v0

    invoke-direct {v2, v3, v4, v0}, Llive/hms/video/sdk/models/a0/a;-><init>(Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;Z)V

    .line 27
    invoke-interface {v1, v2}, Llive/hms/video/e/i;->k(Llive/hms/video/sdk/models/a0/a;)V

    goto/16 :goto_0

    :cond_12
    return-void
.end method

.method public static final synthetic s(Llive/hms/video/e/o;)Llive/hms/video/e/l;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->Q:Llive/hms/video/e/l;

    return-object p0
.end method

.method private final s0()Llive/hms/video/audio/HMSAudioManager;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->p:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/audio/HMSAudioManager;

    return-object v0
.end method

.method public static final synthetic t(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/c;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->J:Llive/hms/video/sdk/managers/c;

    return-object p0
.end method

.method private final t0()Llive/hms/video/e/k;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->n:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/e/k;

    return-object v0
.end method

.method public static final synthetic u(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/e;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->w:Llive/hms/video/sdk/managers/e;

    return-object p0
.end method

.method private final u0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/e/o$i;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/e/o$i;

    iget v1, v0, Llive/hms/video/e/o$i;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$i;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$i;

    invoke-direct {v0, p0, p1}, Llive/hms/video/e/o$i;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/e/o$i;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/e/o$i;->e:I

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v5, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Llive/hms/video/e/o$i;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/e/o;

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_4

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object v2, v0, Llive/hms/video/e/o$i;->b:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    iget-object v5, v0, Llive/hms/video/e/o$i;->a:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/e/o;

    :try_start_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p1

    move-object v0, v5

    goto :goto_4

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    :try_start_2
    iget-object p1, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {p1}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object v2

    .line 5
    iput-object p0, v0, Llive/hms/video/e/o$i;->a:Ljava/lang/Object;

    iput-object v2, v0, Llive/hms/video/e/o$i;->b:Ljava/lang/Object;

    iput v5, v0, Llive/hms/video/e/o$i;->e:I

    invoke-direct {p0, v2, v0}, Llive/hms/video/e/o;->y0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_2

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v5, p0

    :goto_1
    if-nez v2, :cond_5

    move-object v0, v5

    goto :goto_3

    .line 6
    :cond_5
    :try_start_3
    iput-object v5, v0, Llive/hms/video/e/o$i;->a:Ljava/lang/Object;

    iput-object v3, v0, Llive/hms/video/e/o$i;->b:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/e/o$i;->e:I

    invoke-direct {v5, v2, v0}, Llive/hms/video/e/o;->l0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_3
    .catch Llive/hms/video/error/HMSException; {:try_start_3 .. :try_end_3} :catch_1

    if-ne p1, v1, :cond_6

    return-object v1

    :cond_6
    move-object v0, v5

    :goto_2
    :try_start_4
    sget-object v3, Lkotlin/q;->a:Lkotlin/q;

    :goto_3
    if-nez v3, :cond_7

    const-string p1, "SDKDelegate"

    const-string v1, " No role found to apply publish-params"

    .line 7
    invoke-static {p1, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Llive/hms/video/error/HMSException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_5

    :catch_2
    move-exception p1

    move-object v0, p0

    .line 8
    :goto_4
    invoke-virtual {p1}, Llive/hms/video/error/HMSException;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "getLocalTracksByRoleAndApplySettings :: "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "OnPolicyChangeManager"

    invoke-static {v2, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-virtual {v0, p1}, Llive/hms/video/e/o;->M0(Llive/hms/video/error/HMSException;)V

    .line 10
    :cond_7
    :goto_5
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public static final synthetic v(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/f;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->x:Llive/hms/video/sdk/managers/f;

    return-object p0
.end method

.method private final v0()Llive/hms/video/sdk/managers/local/muteonphonecall/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->S:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    return-object v0
.end method

.method public static final synthetic w(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/g;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->B:Llive/hms/video/sdk/managers/g;

    return-object p0
.end method

.method private final w0()Llive/hms/video/sdk/models/w;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->h:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/sdk/models/w;

    return-object v0
.end method

.method public static final synthetic x(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/h;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->F:Llive/hms/video/sdk/managers/h;

    return-object p0
.end method

.method private final x0()Llive/hms/video/f/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->m:Lkotlin/f;

    invoke-interface {v0}, Lkotlin/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/f/b;

    return-object v0
.end method

.method public static final synthetic y(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/i;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->A:Llive/hms/video/sdk/managers/i;

    return-object p0
.end method

.method private final y0(Llive/hms/video/sdk/models/z/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/z/b;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v0, p2

    instance-of v3, v0, Llive/hms/video/e/o$l;

    if-eqz v3, :cond_0

    move-object v3, v0

    check-cast v3, Llive/hms/video/e/o$l;

    iget v4, v3, Llive/hms/video/e/o$l;->h:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Llive/hms/video/e/o$l;->h:I

    goto :goto_0

    :cond_0
    new-instance v3, Llive/hms/video/e/o$l;

    invoke-direct {v3, v1, v0}, Llive/hms/video/e/o$l;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object v0, v3, Llive/hms/video/e/o$l;->f:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v4

    .line 1
    iget v5, v3, Llive/hms/video/e/o$l;->h:I

    const/4 v6, 0x2

    const-string v7, "SDKDelegate"

    const/4 v8, 0x0

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v5, :cond_3

    if-eq v5, v9, :cond_2

    if-ne v5, v6, :cond_1

    iget-object v2, v3, Llive/hms/video/e/o$l;->d:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/sdk/models/h;

    iget-object v4, v3, Llive/hms/video/e/o$l;->c:Ljava/lang/Object;

    check-cast v4, Llive/hms/video/sdk/models/h;

    iget-object v5, v3, Llive/hms/video/e/o$l;->b:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/sdk/models/h;

    iget-object v3, v3, Llive/hms/video/e/o$l;->a:Ljava/lang/Object;

    check-cast v3, Llive/hms/video/e/o;

    :try_start_0
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_b

    :catch_0
    move-exception v0

    goto/16 :goto_c

    .line 2
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 3
    :cond_2
    iget-object v2, v3, Llive/hms/video/e/o$l;->e:Ljava/lang/Object;

    check-cast v2, Llive/hms/video/sdk/models/h;

    iget-object v5, v3, Llive/hms/video/e/o$l;->d:Ljava/lang/Object;

    check-cast v5, Llive/hms/video/sdk/models/h;

    iget-object v11, v3, Llive/hms/video/e/o$l;->c:Ljava/lang/Object;

    check-cast v11, Llive/hms/video/sdk/models/h;

    iget-object v12, v3, Llive/hms/video/e/o$l;->b:Ljava/lang/Object;

    check-cast v12, Llive/hms/video/sdk/models/z/b;

    iget-object v13, v3, Llive/hms/video/e/o$l;->a:Ljava/lang/Object;

    check-cast v13, Llive/hms/video/e/o;

    :try_start_1
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v21, v5

    move-object v5, v2

    move-object v2, v12

    move-object v12, v11

    move-object/from16 v11, v21

    goto/16 :goto_4

    :catch_1
    move-exception v0

    move-object v2, v12

    goto/16 :goto_5

    :cond_3
    invoke-static {v0}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object v0, v1, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v5

    if-nez v5, :cond_4

    goto/16 :goto_f

    :cond_4
    if-nez v2, :cond_6

    :cond_5
    :goto_1
    const/4 v0, 0x0

    goto :goto_2

    .line 5
    :cond_6
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v0

    if-nez v0, :cond_7

    goto :goto_1

    :cond_7
    invoke-virtual {v0}, Llive/hms/video/sdk/models/z/d;->a()Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_8

    goto :goto_1

    :cond_8
    const-string v11, "audio"

    invoke-virtual {v0, v11}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v9, :cond_5

    const/4 v0, 0x1

    :goto_2
    if-eqz v0, :cond_e

    invoke-virtual {v5}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v0

    if-nez v0, :cond_e

    .line 6
    :try_start_2
    invoke-direct/range {p0 .. p0}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v11, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v11}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V

    .line 7
    sget-object v0, Llive/hms/video/utils/q;->a:Llive/hms/video/utils/q$a;

    iget-object v11, v1, Llive/hms/video/e/o;->a:Landroid/content/Context;

    invoke-virtual {v0, v11}, Llive/hms/video/utils/q$a;->a(Landroid/content/Context;)Z

    move-result v0

    const-string v11, "Mic access available?: "

    if-eqz v0, :cond_9

    const/4 v12, 0x1

    goto :goto_3

    :cond_9
    const/4 v12, 0x0

    .line 8
    :goto_3
    invoke-static {v12}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object v12

    invoke-static {v11, v12}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    invoke-static {v7, v11}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    if-nez v0, :cond_a

    .line 9
    invoke-direct/range {p0 .. p0}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v11, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v11}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    .line 10
    sget-object v12, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 11
    sget-object v13, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const-string v14, "microphone"

    const-string v15, "Microphone was not available"

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x30

    const/16 v20, 0x0

    .line 12
    invoke-static/range {v12 .. v20}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    .line 13
    invoke-virtual {v5, v8}, Llive/hms/video/sdk/models/h;->s(Llive/hms/video/media/tracks/c;)V

    .line 14
    invoke-direct/range {p0 .. p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v11

    invoke-interface {v11}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v11

    .line 15
    sget-object v12, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v12, v0}, Llive/hms/video/b/b;->l(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v12

    invoke-virtual {v11, v12}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 16
    invoke-virtual {v11}, Llive/hms/video/b/c;->d()V

    .line 17
    invoke-virtual {v1, v0}, Llive/hms/video/e/o;->M0(Llive/hms/video/error/HMSException;)V

    move-object v13, v1

    move-object v11, v5

    goto :goto_6

    .line 18
    :cond_a
    invoke-direct/range {p0 .. p0}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v0

    .line 19
    iget-object v11, v1, Llive/hms/video/e/o;->a:Landroid/content/Context;

    .line 20
    iget-object v12, v1, Llive/hms/video/e/o;->b:Llive/hms/video/media/settings/e;

    sget-object v13, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    .line 21
    iput-object v1, v3, Llive/hms/video/e/o$l;->a:Ljava/lang/Object;

    iput-object v2, v3, Llive/hms/video/e/o$l;->b:Ljava/lang/Object;

    iput-object v5, v3, Llive/hms/video/e/o$l;->c:Ljava/lang/Object;

    iput-object v5, v3, Llive/hms/video/e/o$l;->d:Ljava/lang/Object;

    iput-object v5, v3, Llive/hms/video/e/o$l;->e:Ljava/lang/Object;

    iput v9, v3, Llive/hms/video/e/o$l;->h:I

    invoke-interface {v0, v11, v12, v13, v3}, Llive/hms/video/f/b;->q(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/tracks/HMSTrackType;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_3

    if-ne v0, v4, :cond_b

    return-object v4

    :cond_b
    move-object v13, v1

    move-object v11, v5

    move-object v12, v11

    :goto_4
    if-eqz v0, :cond_c

    :try_start_3
    check-cast v0, Llive/hms/video/media/tracks/c;

    invoke-virtual {v5, v0}, Llive/hms/video/sdk/models/h;->s(Llive/hms/video/media/tracks/c;)V

    .line 22
    invoke-direct {v13}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v5, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v5}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    move-object v5, v11

    move-object v11, v12

    goto :goto_6

    :catch_2
    move-exception v0

    move-object v5, v11

    move-object v11, v12

    goto :goto_5

    .line 23
    :cond_c
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v5, "null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalAudioTrack"

    invoke-direct {v0, v5}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catch Llive/hms/video/error/HMSException; {:try_start_3 .. :try_end_3} :catch_2

    :catch_3
    move-exception v0

    move-object v13, v1

    move-object v11, v5

    .line 24
    :goto_5
    invoke-direct {v13}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v12

    sget-object v14, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v12, v14}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    const-string v12, "Error in creating local audio track :: "

    .line 25
    invoke-static {v12, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v12

    invoke-static {v7, v12}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 26
    invoke-virtual {v11, v8}, Llive/hms/video/sdk/models/h;->s(Llive/hms/video/media/tracks/c;)V

    .line 27
    invoke-virtual {v13, v0}, Llive/hms/video/e/o;->M0(Llive/hms/video/error/HMSException;)V

    .line 28
    :goto_6
    invoke-virtual {v5}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v0

    if-nez v0, :cond_d

    goto :goto_7

    .line 29
    :cond_d
    iget-object v12, v13, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v12, v0}, Llive/hms/video/e/p;->b(Llive/hms/video/media/tracks/i;)V

    :goto_7
    move-object/from16 v21, v11

    move-object v11, v5

    move-object/from16 v5, v21

    goto :goto_8

    :cond_e
    move-object v13, v1

    move-object v11, v5

    :goto_8
    if-nez v2, :cond_10

    :cond_f
    :goto_9
    const/4 v9, 0x0

    goto :goto_a

    .line 30
    :cond_10
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v0

    if-nez v0, :cond_11

    goto :goto_9

    :cond_11
    invoke-virtual {v0}, Llive/hms/video/sdk/models/z/d;->a()Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_12

    goto :goto_9

    :cond_12
    const-string v2, "video"

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-ne v0, v9, :cond_f

    :goto_a
    if-eqz v9, :cond_16

    invoke-virtual {v5}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    if-nez v0, :cond_16

    .line 31
    :try_start_4
    invoke-direct {v13}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v2, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v2}, Llive/hms/video/sdk/models/w;->m(Llive/hms/video/sdk/models/EVENT_TYPE;)V

    .line 32
    invoke-direct {v13}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object v0

    .line 33
    iget-object v2, v13, Llive/hms/video/e/o;->a:Landroid/content/Context;

    .line 34
    iget-object v9, v13, Llive/hms/video/e/o;->b:Llive/hms/video/media/settings/e;

    sget-object v10, Llive/hms/video/media/tracks/HMSTrackType;->VIDEO:Llive/hms/video/media/tracks/HMSTrackType;

    .line 35
    iput-object v13, v3, Llive/hms/video/e/o$l;->a:Ljava/lang/Object;

    iput-object v5, v3, Llive/hms/video/e/o$l;->b:Ljava/lang/Object;

    iput-object v11, v3, Llive/hms/video/e/o$l;->c:Ljava/lang/Object;

    iput-object v5, v3, Llive/hms/video/e/o$l;->d:Ljava/lang/Object;

    iput-object v8, v3, Llive/hms/video/e/o$l;->e:Ljava/lang/Object;

    iput v6, v3, Llive/hms/video/e/o$l;->h:I

    invoke-interface {v0, v2, v9, v10, v3}, Llive/hms/video/f/b;->q(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/tracks/HMSTrackType;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catch Llive/hms/video/error/HMSException; {:try_start_4 .. :try_end_4} :catch_4

    if-ne v0, v4, :cond_13

    return-object v4

    :cond_13
    move-object v2, v5

    move-object v4, v11

    move-object v3, v13

    :goto_b
    if-eqz v0, :cond_14

    :try_start_5
    check-cast v0, Llive/hms/video/media/tracks/e;

    invoke-virtual {v2, v0}, Llive/hms/video/sdk/models/h;->t(Llive/hms/video/media/tracks/e;)V

    .line 36
    invoke-direct {v3}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v0

    sget-object v2, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0, v2}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    goto :goto_d

    .line 37
    :cond_14
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v2, "null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack"

    invoke-direct {v0, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_5
    .catch Llive/hms/video/error/HMSException; {:try_start_5 .. :try_end_5} :catch_0

    :catch_4
    move-exception v0

    move-object v4, v11

    move-object v3, v13

    .line 38
    :goto_c
    invoke-direct {v3}, Llive/hms/video/e/o;->w0()Llive/hms/video/sdk/models/w;

    move-result-object v2

    sget-object v6, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v2, v6}, Llive/hms/video/sdk/models/w;->f(Llive/hms/video/sdk/models/EVENT_TYPE;)Llive/hms/video/sdk/models/w;

    const-string v2, "Error in creating local video track :: "

    .line 39
    invoke-static {v2, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v7, v2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 40
    invoke-virtual {v5, v8}, Llive/hms/video/sdk/models/h;->t(Llive/hms/video/media/tracks/e;)V

    .line 41
    invoke-virtual {v3, v0}, Llive/hms/video/e/o;->M0(Llive/hms/video/error/HMSException;)V

    .line 42
    :goto_d
    invoke-virtual {v4}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    if-nez v0, :cond_15

    goto :goto_e

    .line 43
    :cond_15
    iget-object v2, v3, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v2, v0}, Llive/hms/video/e/p;->b(Llive/hms/video/media/tracks/i;)V

    .line 44
    :cond_16
    :goto_e
    sget-object v8, Lkotlin/q;->a:Lkotlin/q;

    :goto_f
    if-nez v8, :cond_17

    const-string v0, "initLocalTracks() :: Local Peer is null"

    .line 45
    invoke-static {v7, v0}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    :cond_17
    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.method public static final synthetic z(Llive/hms/video/e/o;)Llive/hms/video/sdk/managers/j;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/e/o;->y:Llive/hms/video/sdk/managers/j;

    return-object p0
.end method


# virtual methods
.method public final A0(Llive/hms/video/sdk/models/b;Llive/hms/video/e/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/e/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lkotlinx/coroutines/d1;->c()Lkotlinx/coroutines/k2;

    move-result-object v0

    new-instance v1, Llive/hms/video/e/o$m;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, p1, v2}, Llive/hms/video/e/o$m;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/i;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    invoke-static {v0, v1, p3}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final B0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    invoke-virtual {v0}, Llive/hms/video/utils/j;->j()Lkotlin/t/g;

    move-result-object v0

    new-instance v1, Llive/hms/video/e/o$n;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Llive/hms/video/e/o$n;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    invoke-static {v0, v1, p1}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final C0(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/e/o$o;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/e/o$o;

    iget v1, v0, Llive/hms/video/e/o$o;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/e/o$o;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/e/o$o;

    invoke-direct {v0, p0, p1}, Llive/hms/video/e/o$o;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/e/o$o;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v7

    .line 1
    iget v1, v0, Llive/hms/video/e/o$o;->d:I

    const/4 v8, 0x3

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v2, 0x1

    if-eqz v1, :cond_4

    if-eq v1, v2, :cond_3

    if-eq v1, v9, :cond_2

    if-ne v1, v8, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_4

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    iget-object v1, v0, Llive/hms/video/e/o$o;->a:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/e/o;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    iget-object v1, v0, Llive/hms/video/e/o$o;->a:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/e/o;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/o;->e:Lkotlinx/coroutines/v0;

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    invoke-static {p1, v10, v2, v10}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 5
    :goto_1
    iget-object p1, p0, Llive/hms/video/e/o;->d:Llive/hms/video/e/r;

    invoke-virtual {p1}, Llive/hms/video/e/r;->close()V

    .line 6
    iget-object p1, p0, Llive/hms/video/e/o;->O:Llive/hms/video/sdk/managers/r;

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r;->close()V

    .line 7
    iget-object v1, p0, Llive/hms/video/e/o;->i:Llive/hms/video/a/d/j;

    const-wide/16 v3, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    iput-object p0, v0, Llive/hms/video/e/o$o;->a:Ljava/lang/Object;

    iput v2, v0, Llive/hms/video/e/o$o;->d:I

    move-wide v2, v3

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Llive/hms/video/a/d/j;->g(Llive/hms/video/a/d/j;JLkotlin/t/d;ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v7, :cond_6

    return-object v7

    :cond_6
    move-object v1, p0

    .line 8
    :goto_2
    invoke-direct {v1}, Llive/hms/video/e/o;->x0()Llive/hms/video/f/b;

    move-result-object p1

    iput-object v1, v0, Llive/hms/video/e/o$o;->a:Ljava/lang/Object;

    iput v9, v0, Llive/hms/video/e/o$o;->d:I

    invoke-interface {p1, v0}, Llive/hms/video/f/b;->g(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v7, :cond_7

    return-object v7

    .line 9
    :cond_7
    :goto_3
    iput-object v10, v0, Llive/hms/video/e/o$o;->a:Ljava/lang/Object;

    iput v8, v0, Llive/hms/video/e/o$o;->d:I

    invoke-direct {v1, v0}, Llive/hms/video/e/o;->Z0(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v7, :cond_8

    return-object v7

    .line 10
    :cond_8
    :goto_4
    sget-object p1, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    invoke-virtual {p1}, Llive/hms/video/d/a/d;->a()V

    .line 11
    sget-object p1, Llive/hms/video/utils/p;->a:Llive/hms/video/utils/p;

    invoke-virtual {p1}, Llive/hms/video/utils/p;->e()V

    .line 12
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final F0(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/b;",
            "Llive/hms/video/e/g;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lkotlinx/coroutines/d1;->c()Lkotlinx/coroutines/k2;

    move-result-object v0

    new-instance v1, Llive/hms/video/e/o$u;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, p1, v2}, Llive/hms/video/e/o$u;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/g;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    invoke-static {v0, v1, p3}, Lkotlinx/coroutines/h;->g(Lkotlin/t/g;Lkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final I0(Llive/hms/video/sdk/models/n;Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 8

    const-string v0, "peer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v0, Llive/hms/video/e/o$x;

    const/4 v7, 0x0

    move-object v2, v0

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p3

    invoke-direct/range {v2 .. v7}, Llive/hms/video/e/o$x;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/n;Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final J0(Llive/hms/video/sdk/models/p;Llive/hms/video/e/d;)V
    .locals 9

    const-string v0, "hmsRoleChangeRequest"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/p;->b()Llive/hms/video/sdk/models/z/b;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v1}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 2
    sget-object v3, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v4, 0x0

    const/4 v5, 0x0

    new-instance v6, Llive/hms/video/e/o$y;

    invoke-direct {v6, p0, p1, p2, v2}, Llive/hms/video/e/o$y;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/p;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v7, 0x3

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_1

    :cond_1
    const-string p1, "SDKDelegate"

    const-string p2, "Cannot change Role to exisiting role"

    .line 3
    invoke-static {p1, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final K0(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;)V
    .locals 9

    const-string v0, "forPeer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "toRole"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v0, Llive/hms/video/e/o$z;

    const/4 v8, 0x0

    move-object v2, v0

    move-object v3, p1

    move-object v4, p0

    move-object v5, p2

    move v6, p3

    move-object v7, p4

    invoke-direct/range {v2 .. v8}, Llive/hms/video/e/o$z;-><init>(Llive/hms/video/sdk/models/l;Llive/hms/video/e/o;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final L0(Llive/hms/video/sdk/models/i;Llive/hms/video/e/f;)V
    .locals 7

    const-string v0, "hmsMessage"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$b0;

    const/4 v0, 0x0

    invoke-direct {v4, p1, p0, p2, v0}, Llive/hms/video/e/o$b0;-><init>(Llive/hms/video/sdk/models/i;Llive/hms/video/e/o;Llive/hms/video/e/f;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final M0(Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "ex"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->r:Llive/hms/video/e/g;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    .line 2
    :goto_0
    iget-object v0, p0, Llive/hms/video/e/o;->q:Llive/hms/video/e/i;

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {v0, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    :goto_1
    return-void
.end method

.method public final N0(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/f;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/z/b;",
            ">;",
            "Llive/hms/video/e/f;",
            ")V"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "rolesTo"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v7

    if-nez v7, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xf

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$a;->b(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-interface {p4, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    return-void

    .line 3
    :cond_0
    new-instance v0, Llive/hms/video/sdk/models/i;

    .line 4
    new-instance v8, Llive/hms/video/sdk/models/j;

    const/4 v2, 0x0

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;->ROLES:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v1, v8

    move-object v3, p3

    invoke-direct/range {v1 .. v6}, Llive/hms/video/sdk/models/j;-><init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;ILkotlin/u/d/g;)V

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    move-object v1, v0

    move-object v2, p2

    move-object v3, p1

    move-object v4, v8

    .line 6
    invoke-direct/range {v1 .. v7}, Llive/hms/video/sdk/models/i;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/j;JLlive/hms/video/sdk/models/l;)V

    invoke-virtual {p0, v0, p4}, Llive/hms/video/e/o;->L0(Llive/hms/video/sdk/models/i;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final O0(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/f;)V
    .locals 10

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v7

    if-nez v7, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xf

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$a;->b(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-interface {p3, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    return-void

    .line 3
    :cond_0
    new-instance v0, Llive/hms/video/sdk/models/i;

    const/4 v4, 0x0

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const/4 v8, 0x4

    const/4 v9, 0x0

    move-object v1, v0

    move-object v2, p2

    move-object v3, p1

    .line 5
    invoke-direct/range {v1 .. v9}, Llive/hms/video/sdk/models/i;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/j;JLlive/hms/video/sdk/models/l;ILkotlin/u/d/g;)V

    .line 6
    invoke-virtual {p0, v0, p3}, Llive/hms/video/e/o;->L0(Llive/hms/video/sdk/models/i;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final P0(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/l;Llive/hms/video/e/f;)V
    .locals 9

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peerTo"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsMessageResultListener"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->c:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v7

    if-nez v7, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xf

    const/4 v6, 0x0

    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$a;->b(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    invoke-interface {p4, p1}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    return-void

    .line 3
    :cond_0
    new-instance v0, Llive/hms/video/sdk/models/i;

    .line 4
    new-instance v8, Llive/hms/video/sdk/models/j;

    const/4 v3, 0x0

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;->PEER:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    const/4 v5, 0x2

    const/4 v6, 0x0

    move-object v1, v8

    move-object v2, p3

    invoke-direct/range {v1 .. v6}, Llive/hms/video/sdk/models/j;-><init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;ILkotlin/u/d/g;)V

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    move-object v1, v0

    move-object v2, p2

    move-object v3, p1

    move-object v4, v8

    .line 6
    invoke-direct/range {v1 .. v7}, Llive/hms/video/sdk/models/i;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/j;JLlive/hms/video/sdk/models/l;)V

    invoke-virtual {p0, v0, p4}, Llive/hms/video/e/o;->L0(Llive/hms/video/sdk/models/i;Llive/hms/video/e/f;)V

    return-void
.end method

.method public final R0(Llive/hms/video/e/e;)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->u:Llive/hms/video/sdk/managers/a;

    invoke-virtual {v0, p1}, Llive/hms/video/sdk/managers/a;->c(Llive/hms/video/e/e;)V

    return-void
.end method

.method public final S0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/e/o;->V:Z

    return-void
.end method

.method public final T0(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$c0;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/o$c0;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final U0(Llive/hms/video/sdk/models/m;Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "config"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$d0;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/o$d0;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/m;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final V0(Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;)V
    .locals 10

    const-string v0, "resultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Llive/hms/video/e/o;->V:Z

    if-nez v0, :cond_0

    .line 2
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v2, 0x0

    const/4 v3, 0x0

    new-instance v0, Llive/hms/video/e/o$e0;

    const/4 v9, 0x0

    move-object v4, v0

    move-object v5, p0

    move-object v6, p2

    move-object v7, p3

    move-object v8, p1

    invoke-direct/range {v4 .. v9}, Llive/hms/video/e/o$e0;-><init>(Llive/hms/video/e/o;Landroid/content/Intent;Landroid/app/Notification;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    :cond_0
    const-string p1, "SDKDelegate"

    const-string p2, "Cannot start screenshare again as it is already shared"

    .line 3
    invoke-static {p1, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final W0(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$h0;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/o$h0;-><init>(Llive/hms/video/e/o;Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final X0(Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "hmsActionResultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$i0;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/e/o$i0;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final Y0(Llive/hms/video/e/d;)V
    .locals 10

    const-string v0, "resultListener"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    const-string v1, "transport state : "

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "SDKDelegate"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    sget-object v2, Llive/hms/video/transport/models/TransportState;->Joined:Llive/hms/video/transport/models/TransportState;

    if-ne v0, v2, :cond_0

    .line 3
    sget-object v3, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v4, 0x0

    const/4 v5, 0x0

    new-instance v6, Llive/hms/video/e/o$j0;

    const/4 v0, 0x0

    invoke-direct {v6, p0, p1, v0}, Llive/hms/video/e/o$j0;-><init>(Llive/hms/video/e/o;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v7, 0x3

    const/4 v8, 0x0

    invoke-static/range {v3 .. v8}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "stopScreenshare :: Cannot unpublish screenshare because transportis in "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v2, p0, Llive/hms/video/e/o;->o:Llive/hms/video/transport/models/TransportState;

    .line 6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " state"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 7
    invoke-static {v1, v5}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    sget-object v3, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 9
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0xc

    const/4 v9, 0x0

    .line 10
    invoke-static/range {v3 .. v9}, Llive/hms/video/error/ErrorFactory$c;->f(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    invoke-interface {p1, v0}, Llive/hms/video/e/j;->f(Llive/hms/video/error/HMSException;)V

    :goto_0
    return-void
.end method

.method public final m0(Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "metadata"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$c;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/o$c;-><init>(Llive/hms/video/e/o;Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final n0(Ljava/lang/String;Llive/hms/video/e/d;)V
    .locals 7

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$d;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, p2, v0}, Llive/hms/video/e/o$d;-><init>(Llive/hms/video/e/o;Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final o0(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V
    .locals 8

    const-string v0, "hmsTrack"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v0, Llive/hms/video/e/o$e;

    const/4 v7, 0x0

    move-object v2, v0

    move-object v3, p0

    move-object v4, p1

    move-object v5, p3

    move v6, p2

    invoke-direct/range {v2 .. v7}, Llive/hms/video/e/o$e;-><init>(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;ZLkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final p0(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Llive/hms/video/media/tracks/HMSTrackType;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Llive/hms/video/e/d;",
            ")V"
        }
    .end annotation

    const-string v0, "hmsActionResultListener"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v0, Llive/hms/video/e/o$f;

    const/4 v9, 0x0

    move-object v2, v0

    move-object v3, p0

    move v4, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    move-object v8, p5

    invoke-direct/range {v2 .. v9}, Llive/hms/video/e/o$f;-><init>(Llive/hms/video/e/o;ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final q0(Ljava/lang/String;ZLlive/hms/video/e/d;)V
    .locals 8

    const-string v0, "reason"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsActionResultListener"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v0, Llive/hms/video/e/o$g;

    const/4 v7, 0x0

    move-object v2, v0

    move-object v3, p0

    move-object v4, p1

    move v5, p2

    move-object v6, p3

    invoke-direct/range {v2 .. v7}, Llive/hms/video/e/o$g;-><init>(Llive/hms/video/e/o;Ljava/lang/String;ZLlive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    move-object v4, v0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final z0()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/e/o;->V:Z

    return v0
.end method
