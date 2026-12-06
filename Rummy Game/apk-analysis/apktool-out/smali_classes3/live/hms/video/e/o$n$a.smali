.class public final Llive/hms/video/e/o$n$a;
.super Ljava/lang/Object;
.source "SDKDelegate.kt"

# interfaces
.implements Llive/hms/video/e/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$n$a;->a:Llive/hms/video/e/o;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Llive/hms/video/error/HMSException;)V
    .locals 7

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/e/o$n$a$a;

    iget-object p1, p0, Llive/hms/video/e/o$n$a;->a:Llive/hms/video/e/o;

    const/4 v0, 0x0

    invoke-direct {v4, p1, v0}, Llive/hms/video/e/o$n$a$a;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public onSuccess()V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/e/o$n$a$b;

    iget-object v1, p0, Llive/hms/video/e/o$n$a;->a:Llive/hms/video/e/o;

    const/4 v2, 0x0

    invoke-direct {v3, v1, v2}, Llive/hms/video/e/o$n$a$b;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    const/4 v1, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method
