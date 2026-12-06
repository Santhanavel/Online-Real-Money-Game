.class public final Lkotlinx/coroutines/h1;
.super Lkotlinx/coroutines/f2;
.source "JobSupport.kt"


# instance fields
.field private final e:Lkotlinx/coroutines/f1;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/f1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/f2;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/h1;->e:Lkotlinx/coroutines/f1;

    return-void
.end method


# virtual methods
.method public C(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lkotlinx/coroutines/h1;->e:Lkotlinx/coroutines/f1;

    invoke-interface {p1}, Lkotlinx/coroutines/f1;->dispose()V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/h1;->C(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
