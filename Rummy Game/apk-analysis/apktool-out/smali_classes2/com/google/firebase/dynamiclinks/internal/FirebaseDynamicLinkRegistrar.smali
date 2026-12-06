.class public final Lcom/google/firebase/dynamiclinks/internal/FirebaseDynamicLinkRegistrar;
.super Ljava/lang/Object;
.source "FirebaseDynamicLinkRegistrar.java"

# interfaces
.implements Lcom/google/firebase/components/r;


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/components/o;)Lcom/google/firebase/dynamiclinks/b;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/dynamiclinks/internal/g;

    const-class v1, Lcom/google/firebase/h;

    .line 2
    invoke-interface {p0, v1}, Lcom/google/firebase/components/o;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/google/firebase/h;

    const-class v2, Lcom/google/firebase/analytics/a/a;

    .line 3
    invoke-interface {p0, v2}, Lcom/google/firebase/components/o;->b(Ljava/lang/Class;)Lcom/google/firebase/m/b;

    move-result-object p0

    invoke-direct {v0, v1, p0}, Lcom/google/firebase/dynamiclinks/internal/g;-><init>(Lcom/google/firebase/h;Lcom/google/firebase/m/b;)V

    return-object v0
.end method


# virtual methods
.method public getComponents()Ljava/util/List;
    .locals 3
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/google/firebase/components/n<",
            "*>;>;"
        }
    .end annotation

    .line 1
    const-class v0, Lcom/google/firebase/dynamiclinks/b;

    .line 2
    invoke-static {v0}, Lcom/google/firebase/components/n;->a(Ljava/lang/Class;)Lcom/google/firebase/components/n$b;

    move-result-object v0

    const-class v1, Lcom/google/firebase/h;

    .line 3
    invoke-static {v1}, Lcom/google/firebase/components/u;->j(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    const-class v1, Lcom/google/firebase/analytics/a/a;

    .line 4
    invoke-static {v1}, Lcom/google/firebase/components/u;->i(Ljava/lang/Class;)Lcom/google/firebase/components/u;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/components/n$b;->b(Lcom/google/firebase/components/u;)Lcom/google/firebase/components/n$b;

    sget-object v1, Lcom/google/firebase/dynamiclinks/internal/a;->a:Lcom/google/firebase/dynamiclinks/internal/a;

    .line 5
    invoke-virtual {v0, v1}, Lcom/google/firebase/components/n$b;->f(Lcom/google/firebase/components/q;)Lcom/google/firebase/components/n$b;

    .line 6
    invoke-virtual {v0}, Lcom/google/firebase/components/n$b;->d()Lcom/google/firebase/components/n;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Lcom/google/firebase/components/n;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    .line 7
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
