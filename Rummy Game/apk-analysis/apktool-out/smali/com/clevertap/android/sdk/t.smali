.class public Lcom/clevertap/android/sdk/t;
.super Lcom/clevertap/android/sdk/p;
.source "CoreState.java"


# instance fields
.field private b:Lcom/clevertap/android/sdk/e;

.field private c:Lcom/clevertap/android/sdk/n;

.field private d:Lcom/clevertap/android/sdk/s;

.field private e:Lcom/clevertap/android/sdk/u;

.field private f:Lcom/clevertap/android/sdk/b0;

.field private g:Lcom/clevertap/android/sdk/a;

.field private h:Lcom/clevertap/android/sdk/AnalyticsManager;

.field private i:Lcom/clevertap/android/sdk/events/a;

.field private j:Lcom/clevertap/android/sdk/j;

.field private k:Lcom/clevertap/android/sdk/d;

.field private l:Lcom/clevertap/android/sdk/r;

.field private m:Lcom/clevertap/android/sdk/inapp/InAppController;

.field private n:Lcom/clevertap/android/sdk/m0/f;

.field private o:Lcom/clevertap/android/sdk/f0;

.field private p:Lcom/clevertap/android/sdk/pushnotification/k;


# direct methods
.method constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/p;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method private q()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Product Config is not enabled for this instance"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Lcom/clevertap/android/sdk/t;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Initializing Product Config with device Id = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v3

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 7
    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    iget-object v3, p0, Lcom/clevertap/android/sdk/p;->a:Landroid/content/Context;

    .line 9
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->j()Lcom/clevertap/android/sdk/u;

    move-result-object v4

    .line 10
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->f()Lcom/clevertap/android/sdk/n;

    move-result-object v5

    iget-object v6, p0, Lcom/clevertap/android/sdk/t;->h:Lcom/clevertap/android/sdk/AnalyticsManager;

    iget-object v7, p0, Lcom/clevertap/android/sdk/t;->d:Lcom/clevertap/android/sdk/s;

    iget-object v8, p0, Lcom/clevertap/android/sdk/t;->k:Lcom/clevertap/android/sdk/d;

    .line 11
    invoke-static/range {v3 .. v8}, Lcom/clevertap/android/sdk/product_config/b;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/d;)Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    .line 12
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/r;->n(Lcom/clevertap/android/sdk/product_config/CTProductConfigController;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public A(Lcom/clevertap/android/sdk/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->e:Lcom/clevertap/android/sdk/u;

    return-void
.end method

.method public B(Lcom/clevertap/android/sdk/events/c;)V
    .locals 0

    return-void
.end method

.method public C(Lcom/clevertap/android/sdk/inapp/InAppController;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->m:Lcom/clevertap/android/sdk/inapp/InAppController;

    return-void
.end method

.method public D(Lcom/clevertap/android/sdk/b0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->f:Lcom/clevertap/android/sdk/b0;

    return-void
.end method

.method E(Lcom/clevertap/android/sdk/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->b:Lcom/clevertap/android/sdk/e;

    return-void
.end method

.method public F(Lcom/clevertap/android/sdk/m0/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->n:Lcom/clevertap/android/sdk/m0/f;

    return-void
.end method

.method public G(Lcom/clevertap/android/sdk/task/e;)V
    .locals 0

    return-void
.end method

.method H(Lcom/clevertap/android/sdk/n0/a;)V
    .locals 0

    return-void
.end method

.method public I(Lcom/clevertap/android/sdk/pushnotification/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->p:Lcom/clevertap/android/sdk/pushnotification/k;

    return-void
.end method

.method public J(Lcom/clevertap/android/sdk/f0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->o:Lcom/clevertap/android/sdk/f0;

    return-void
.end method

.method public K(Lcom/clevertap/android/sdk/validation/d;)V
    .locals 0

    return-void
.end method

.method public a()Lcom/clevertap/android/sdk/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->g:Lcom/clevertap/android/sdk/a;

    return-object v0
.end method

.method public b()Lcom/clevertap/android/sdk/AnalyticsManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->h:Lcom/clevertap/android/sdk/AnalyticsManager;

    return-object v0
.end method

.method public c()Lcom/clevertap/android/sdk/events/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->i:Lcom/clevertap/android/sdk/events/a;

    return-object v0
.end method

.method public d()Lcom/clevertap/android/sdk/j;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->j:Lcom/clevertap/android/sdk/j;

    return-object v0
.end method

.method public e()Lcom/clevertap/android/sdk/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->k:Lcom/clevertap/android/sdk/d;

    return-object v0
.end method

.method public f()Lcom/clevertap/android/sdk/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->c:Lcom/clevertap/android/sdk/n;

    return-object v0
.end method

.method public g()Lcom/clevertap/android/sdk/r;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->l:Lcom/clevertap/android/sdk/r;

    return-object v0
.end method

.method public h()Lcom/clevertap/android/sdk/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->d:Lcom/clevertap/android/sdk/s;

    return-object v0
.end method

.method public i()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/t;->q()V

    .line 2
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/r;->f()Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-result-object v0

    return-object v0
.end method

.method public j()Lcom/clevertap/android/sdk/u;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->e:Lcom/clevertap/android/sdk/u;

    return-object v0
.end method

.method public k()Lcom/clevertap/android/sdk/inapp/InAppController;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->m:Lcom/clevertap/android/sdk/inapp/InAppController;

    return-object v0
.end method

.method public l()Lcom/clevertap/android/sdk/b0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->f:Lcom/clevertap/android/sdk/b0;

    return-object v0
.end method

.method m()Lcom/clevertap/android/sdk/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->b:Lcom/clevertap/android/sdk/e;

    return-object v0
.end method

.method public n()Lcom/clevertap/android/sdk/m0/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->n:Lcom/clevertap/android/sdk/m0/f;

    return-object v0
.end method

.method public o()Lcom/clevertap/android/sdk/pushnotification/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->p:Lcom/clevertap/android/sdk/pushnotification/k;

    return-object v0
.end method

.method public p()Lcom/clevertap/android/sdk/f0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/t;->o:Lcom/clevertap/android/sdk/f0;

    return-object v0
.end method

.method public r(Lcom/clevertap/android/sdk/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->g:Lcom/clevertap/android/sdk/a;

    return-void
.end method

.method public s(Lcom/clevertap/android/sdk/AnalyticsManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->h:Lcom/clevertap/android/sdk/AnalyticsManager;

    return-void
.end method

.method t(Lcom/clevertap/android/sdk/events/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->i:Lcom/clevertap/android/sdk/events/a;

    return-void
.end method

.method public u(Lcom/clevertap/android/sdk/j;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->j:Lcom/clevertap/android/sdk/j;

    return-void
.end method

.method v(Lcom/clevertap/android/sdk/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->k:Lcom/clevertap/android/sdk/d;

    return-void
.end method

.method public w(Lcom/clevertap/android/sdk/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->c:Lcom/clevertap/android/sdk/n;

    return-void
.end method

.method public x(Lcom/clevertap/android/sdk/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->l:Lcom/clevertap/android/sdk/r;

    return-void
.end method

.method y(Lcom/clevertap/android/sdk/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/t;->d:Lcom/clevertap/android/sdk/s;

    return-void
.end method

.method z(Lcom/clevertap/android/sdk/db/a;)V
    .locals 0

    return-void
.end method
