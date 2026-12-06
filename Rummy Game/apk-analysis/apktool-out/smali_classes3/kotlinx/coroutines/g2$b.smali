.class final Lkotlinx/coroutines/g2$b;
.super Lkotlinx/coroutines/f2;
.source "JobSupport.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/g2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final e:Lkotlinx/coroutines/g2;

.field private final f:Lkotlinx/coroutines/g2$c;

.field private final g:Lkotlinx/coroutines/u;

.field private final h:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/g2;Lkotlinx/coroutines/g2$c;Lkotlinx/coroutines/u;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lkotlinx/coroutines/f2;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlinx/coroutines/g2$b;->e:Lkotlinx/coroutines/g2;

    .line 3
    iput-object p2, p0, Lkotlinx/coroutines/g2$b;->f:Lkotlinx/coroutines/g2$c;

    .line 4
    iput-object p3, p0, Lkotlinx/coroutines/g2$b;->g:Lkotlinx/coroutines/u;

    .line 5
    iput-object p4, p0, Lkotlinx/coroutines/g2$b;->h:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public C(Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lkotlinx/coroutines/g2$b;->e:Lkotlinx/coroutines/g2;

    iget-object v0, p0, Lkotlinx/coroutines/g2$b;->f:Lkotlinx/coroutines/g2$c;

    iget-object v1, p0, Lkotlinx/coroutines/g2$b;->g:Lkotlinx/coroutines/u;

    iget-object v2, p0, Lkotlinx/coroutines/g2$b;->h:Ljava/lang/Object;

    invoke-static {p1, v0, v1, v2}, Lkotlinx/coroutines/g2;->B(Lkotlinx/coroutines/g2;Lkotlinx/coroutines/g2$c;Lkotlinx/coroutines/u;Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/g2$b;->C(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
