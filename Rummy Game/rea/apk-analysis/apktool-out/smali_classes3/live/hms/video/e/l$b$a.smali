.class final Llive/hms/video/e/l$b$a;
.super Ljava/lang/Object;
.source "NetworkObserverUseCase.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/l$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/f;",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/l;

.field final synthetic b:Llive/hms/video/a/g/j/a;


# direct methods
.method constructor <init>(Llive/hms/video/e/l;Llive/hms/video/a/g/j/a;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/l$b$a;->a:Llive/hms/video/e/l;

    iput-object p2, p0, Llive/hms/video/e/l$b$a;->b:Llive/hms/video/a/g/j/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/i;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/d/i;->c()J

    move-result-wide v0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/a/d/i;->b()J

    move-result-wide p1

    .line 3
    iget-object v2, p0, Llive/hms/video/e/l$b$a;->a:Llive/hms/video/e/l;

    invoke-virtual {v2}, Llive/hms/video/e/l;->a()Llive/hms/video/a/g/j/c;

    move-result-object v2

    invoke-virtual {v2, v0, v1, p1, p2}, Llive/hms/video/a/g/j/c;->a(JJ)I

    move-result p1

    .line 4
    iget-object p2, p0, Llive/hms/video/e/l$b$a;->b:Llive/hms/video/a/g/j/a;

    .line 5
    new-instance v0, Llive/hms/video/a/g/j/b;

    invoke-direct {v0, p1}, Llive/hms/video/a/g/j/b;-><init>(I)V

    .line 6
    iget-object p1, p0, Llive/hms/video/e/l$b$a;->a:Llive/hms/video/e/l;

    invoke-virtual {p1}, Llive/hms/video/e/l;->c()Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object p1

    .line 7
    invoke-interface {p2, v0, p1}, Llive/hms/video/a/g/j/a;->a(Llive/hms/video/a/g/j/b;Llive/hms/video/sdk/models/l;)V

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/a/d/i;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/l$b$a;->a(Llive/hms/video/a/d/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
