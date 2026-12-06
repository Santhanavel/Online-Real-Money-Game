.class final Llive/hms/video/e/n$a$a;
.super Ljava/lang/Object;
.source "RtcStatsObserverUseCase.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/n$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
.field final synthetic a:Llive/hms/video/e/c;

.field final synthetic b:Llive/hms/video/a/g/i;

.field final synthetic c:Llive/hms/video/e/n;


# direct methods
.method constructor <init>(Llive/hms/video/e/c;Llive/hms/video/a/g/i;Llive/hms/video/e/n;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/n$a$a;->a:Llive/hms/video/e/c;

    iput-object p2, p0, Llive/hms/video/e/n$a$a;->b:Llive/hms/video/a/g/i;

    iput-object p3, p0, Llive/hms/video/e/n$a$a;->c:Llive/hms/video/e/n;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/i;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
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
    iget-object v0, p0, Llive/hms/video/e/n$a$a;->a:Llive/hms/video/e/c;

    .line 2
    iget-object v2, p0, Llive/hms/video/e/n$a$a;->b:Llive/hms/video/a/g/i;

    .line 3
    new-instance v3, Llive/hms/video/e/n$a$a$a;

    iget-object p2, p0, Llive/hms/video/e/n$a$a;->c:Llive/hms/video/e/n;

    invoke-direct {v3, p2}, Llive/hms/video/e/n$a$a$a;-><init>(Llive/hms/video/e/n;)V

    .line 4
    new-instance v4, Llive/hms/video/e/n$a$a$b;

    iget-object p2, p0, Llive/hms/video/e/n$a$a;->c:Llive/hms/video/e/n;

    invoke-direct {v4, p2}, Llive/hms/video/e/n$a$a$b;-><init>(Llive/hms/video/e/n;)V

    .line 5
    new-instance v5, Llive/hms/video/e/n$a$a$c;

    iget-object p2, p0, Llive/hms/video/e/n$a$a;->c:Llive/hms/video/e/n;

    invoke-direct {v5, p2}, Llive/hms/video/e/n$a$a$c;-><init>(Llive/hms/video/e/n;)V

    move-object v1, p1

    .line 6
    invoke-virtual/range {v0 .. v5}, Llive/hms/video/e/c;->a(Llive/hms/video/a/d/i;Llive/hms/video/a/g/i;Lkotlin/u/c/l;Lkotlin/u/c/l;Lkotlin/u/c/a;)V

    .line 7
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Llive/hms/video/a/d/i;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/n$a$a;->a(Llive/hms/video/a/d/i;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
