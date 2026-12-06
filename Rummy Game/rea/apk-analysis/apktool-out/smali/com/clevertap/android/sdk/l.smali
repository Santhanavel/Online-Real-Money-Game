.class public Lcom/clevertap/android/sdk/l;
.super Lcom/clevertap/android/sdk/d;
.source "CallbackManager.java"


# instance fields
.field private a:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/displayunits/b;",
            ">;"
        }
    .end annotation
.end field

.field private b:Lcom/clevertap/android/sdk/w;

.field private c:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/y;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lcom/clevertap/android/sdk/z;

.field private e:Lcom/clevertap/android/sdk/h;

.field private final f:Lcom/clevertap/android/sdk/n;

.field private final g:Lcom/clevertap/android/sdk/u;

.field private h:Lcom/clevertap/android/sdk/v;

.field private i:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/g;",
            ">;"
        }
    .end annotation
.end field

.field private j:Lcom/clevertap/android/sdk/l0/d;

.field private k:Ljava/lang/ref/WeakReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/WeakReference<",
            "Lcom/clevertap/android/sdk/product_config/c;",
            ">;"
        }
    .end annotation
.end field

.field private l:Lcom/clevertap/android/sdk/pushnotification/amp/a;

.field private m:Lcom/clevertap/android/sdk/pushnotification/a;

.field private n:Lcom/clevertap/android/sdk/h0;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/d;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->l:Lcom/clevertap/android/sdk/pushnotification/amp/a;

    .line 3
    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->m:Lcom/clevertap/android/sdk/pushnotification/a;

    .line 4
    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->n:Lcom/clevertap/android/sdk/h0;

    .line 5
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    .line 6
    iput-object p2, p0, Lcom/clevertap/android/sdk/l;->g:Lcom/clevertap/android/sdk/u;

    return-void
.end method

.method static synthetic y(Lcom/clevertap/android/sdk/l;)Lcom/clevertap/android/sdk/h;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/l;->e:Lcom/clevertap/android/sdk/h;

    return-object p0
.end method

.method static synthetic z(Lcom/clevertap/android/sdk/l;)Ljava/lang/ref/WeakReference;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/l;->a:Ljava/lang/ref/WeakReference;

    return-object p0
.end method


# virtual methods
.method a()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->e:Lcom/clevertap/android/sdk/h;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lcom/clevertap/android/sdk/h;->inboxDidInitialize()V

    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->e:Lcom/clevertap/android/sdk/h;

    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lcom/clevertap/android/sdk/l$a;

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/l$a;-><init>(Lcom/clevertap/android/sdk/l;)V

    invoke-static {v0}, Lcom/clevertap/android/sdk/j0;->u(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method

.method public c()Lcom/clevertap/android/sdk/v;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->h:Lcom/clevertap/android/sdk/v;

    return-object v0
.end method

.method public d()Lcom/clevertap/android/sdk/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->i:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->i:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/g;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public e()Lcom/clevertap/android/sdk/w;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->b:Lcom/clevertap/android/sdk/w;

    return-object v0
.end method

.method public f()Lcom/clevertap/android/sdk/y;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->c:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->c:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/y;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public g()Lcom/clevertap/android/sdk/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->d:Lcom/clevertap/android/sdk/z;

    return-object v0
.end method

.method public h()Lcom/clevertap/android/sdk/l0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->j:Lcom/clevertap/android/sdk/l0/d;

    return-object v0
.end method

.method public i()Lcom/clevertap/android/sdk/product_config/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->k:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->k:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/product_config/c;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public j()Lcom/clevertap/android/sdk/pushnotification/amp/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->l:Lcom/clevertap/android/sdk/pushnotification/amp/a;

    return-object v0
.end method

.method public k()Lcom/clevertap/android/sdk/pushnotification/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->m:Lcom/clevertap/android/sdk/pushnotification/a;

    return-object v0
.end method

.method public l()Lcom/clevertap/android/sdk/h0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->n:Lcom/clevertap/android/sdk/h0;

    return-object v0
.end method

.method public m(Ljava/util/ArrayList;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/clevertap/android/sdk/displayunits/c/a;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_1

    .line 1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->a:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    new-instance v0, Lcom/clevertap/android/sdk/l$b;

    invoke-direct {v0, p0, p1}, Lcom/clevertap/android/sdk/l$b;-><init>(Lcom/clevertap/android/sdk/l;Ljava/util/ArrayList;)V

    invoke-static {v0}, Lcom/clevertap/android/sdk/j0;->u(Ljava/lang/Runnable;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DisplayUnit : No registered listener, failed to notify"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_1
    iget-object p1, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    .line 6
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DisplayUnit : No Display Units found"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public n(Ljava/lang/String;)V
    .locals 1

    if-eqz p1, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/l;->g:Lcom/clevertap/android/sdk/u;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object p1

    :goto_0
    if-nez p1, :cond_1

    return-void

    .line 2
    :cond_1
    :try_start_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/l;->l()Lcom/clevertap/android/sdk/h0;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 3
    invoke-interface {v0, p1}, Lcom/clevertap/android/sdk/h0;->profileDidInitialize(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_2
    return-void
.end method

.method public o(Lcom/clevertap/android/sdk/displayunits/b;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->a:Ljava/lang/ref/WeakReference;

    goto :goto_0

    .line 2
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/l;->f:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DisplayUnit : Failed to set - DisplayUnitListener can\'t be null"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public p(Lcom/clevertap/android/sdk/v;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->h:Lcom/clevertap/android/sdk/v;

    return-void
.end method

.method public q(Lcom/clevertap/android/sdk/g;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->i:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public r(Lcom/clevertap/android/sdk/y;)V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->c:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method public s(Lcom/clevertap/android/sdk/z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->d:Lcom/clevertap/android/sdk/z;

    return-void
.end method

.method public t(Lcom/clevertap/android/sdk/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->e:Lcom/clevertap/android/sdk/h;

    return-void
.end method

.method public u(Lcom/clevertap/android/sdk/l0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->j:Lcom/clevertap/android/sdk/l0/d;

    return-void
.end method

.method public v(Lcom/clevertap/android/sdk/product_config/c;)V
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/l;->k:Ljava/lang/ref/WeakReference;

    :cond_0
    return-void
.end method

.method public w(Lcom/clevertap/android/sdk/pushnotification/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->m:Lcom/clevertap/android/sdk/pushnotification/a;

    return-void
.end method

.method public x(Lcom/clevertap/android/sdk/h0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/l;->n:Lcom/clevertap/android/sdk/h0;

    return-void
.end method
