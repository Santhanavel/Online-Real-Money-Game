.class final Lkotlinx/coroutines/g3/c$a;
.super Lkotlinx/coroutines/g3/c$b;
.source "Mutex.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlinx/coroutines/g3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final f:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:Lkotlinx/coroutines/g3/c;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/g3/c;Ljava/lang/Object;Lkotlinx/coroutines/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlinx/coroutines/n<",
            "-",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lkotlinx/coroutines/g3/c$a;->g:Lkotlinx/coroutines/g3/c;

    .line 2
    invoke-direct {p0, p1, p2}, Lkotlinx/coroutines/g3/c$b;-><init>(Lkotlinx/coroutines/g3/c;Ljava/lang/Object;)V

    .line 3
    iput-object p3, p0, Lkotlinx/coroutines/g3/c$a;->f:Lkotlinx/coroutines/n;

    return-void
.end method


# virtual methods
.method public C()V
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlinx/coroutines/g3/c$a;->f:Lkotlinx/coroutines/n;

    sget-object v1, Lkotlinx/coroutines/p;->a:Lkotlinx/coroutines/internal/e0;

    invoke-interface {v0, v1}, Lkotlinx/coroutines/n;->y(Ljava/lang/Object;)V

    return-void
.end method

.method public E()Z
    .locals 6

    .line 1
    invoke-virtual {p0}, Lkotlinx/coroutines/g3/c$b;->D()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    .line 2
    :cond_0
    iget-object v0, p0, Lkotlinx/coroutines/g3/c$a;->f:Lkotlinx/coroutines/n;

    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    const/4 v3, 0x0

    new-instance v4, Lkotlinx/coroutines/g3/c$a$a;

    iget-object v5, p0, Lkotlinx/coroutines/g3/c$a;->g:Lkotlinx/coroutines/g3/c;

    invoke-direct {v4, v5, p0}, Lkotlinx/coroutines/g3/c$a$a;-><init>(Lkotlinx/coroutines/g3/c;Lkotlinx/coroutines/g3/c$a;)V

    invoke-interface {v0, v2, v3, v4}, Lkotlinx/coroutines/n;->k(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/u/c/l;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "LockCont["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lkotlinx/coroutines/g3/c$b;->d:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lkotlinx/coroutines/g3/c$a;->f:Lkotlinx/coroutines/n;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "] for "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lkotlinx/coroutines/g3/c$a;->g:Lkotlinx/coroutines/g3/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
