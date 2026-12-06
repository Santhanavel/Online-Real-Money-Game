.class public final Lkotlinx/coroutines/u;
.super Lkotlinx/coroutines/a2;
.source "JobSupport.kt"

# interfaces
.implements Lkotlinx/coroutines/t;


# instance fields
.field public final e:Lkotlinx/coroutines/v;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/a2;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/u;->e:Lkotlinx/coroutines/v;

    return-void
.end method


# virtual methods
.method public C(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lkotlinx/coroutines/u;->e:Lkotlinx/coroutines/v;

    invoke-virtual {p0}, Lkotlinx/coroutines/f2;->D()Lkotlinx/coroutines/g2;

    move-result-object v0

    invoke-interface {p1, v0}, Lkotlinx/coroutines/v;->w(Lkotlinx/coroutines/o2;)V

    return-void
.end method

.method public d(Ljava/lang/Throwable;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/f2;->D()Lkotlinx/coroutines/g2;

    move-result-object v0

    invoke-virtual {v0, p1}, Lkotlinx/coroutines/g2;->U(Ljava/lang/Throwable;)Z

    move-result p1

    return p1
.end method

.method public getParent()Lkotlinx/coroutines/z1;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/f2;->D()Lkotlinx/coroutines/g2;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/u;->C(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
