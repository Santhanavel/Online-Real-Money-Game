.class final Lkotlinx/coroutines/g3/c$a$a;
.super Lkotlin/u/d/m;
.source "Mutex.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lkotlinx/coroutines/g3/c$a;->E()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/l<",
        "Ljava/lang/Throwable;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/g3/c;

.field final synthetic b:Lkotlinx/coroutines/g3/c$a;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/g3/c;Lkotlinx/coroutines/g3/c$a;)V
    .locals 0

    iput-object p1, p0, Lkotlinx/coroutines/g3/c$a$a;->a:Lkotlinx/coroutines/g3/c;

    iput-object p2, p0, Lkotlinx/coroutines/g3/c$a$a;->b:Lkotlinx/coroutines/g3/c$a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lkotlinx/coroutines/g3/c$a$a;->a:Lkotlinx/coroutines/g3/c;

    iget-object v0, p0, Lkotlinx/coroutines/g3/c$a$a;->b:Lkotlinx/coroutines/g3/c$a;

    iget-object v0, v0, Lkotlinx/coroutines/g3/c$b;->d:Ljava/lang/Object;

    invoke-virtual {p1, v0}, Lkotlinx/coroutines/g3/c;->b(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    invoke-virtual {p0, p1}, Lkotlinx/coroutines/g3/c$a$a;->a(Ljava/lang/Throwable;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method
