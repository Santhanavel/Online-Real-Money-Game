.class public final Llive/hms/video/utils/f$a;
.super Lkotlin/t/a;
.source "CoroutineExceptionHandler.kt"

# interfaces
.implements Lkotlinx/coroutines/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/utils/f;->a(Ljava/lang/String;)Lkotlinx/coroutines/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/j0$a;Ljava/lang/String;)V
    .locals 0

    iput-object p2, p0, Llive/hms/video/utils/f$a;->a:Ljava/lang/String;

    .line 1
    invoke-direct {p0, p1}, Lkotlin/t/a;-><init>(Lkotlin/t/g$c;)V

    return-void
.end method


# virtual methods
.method public handleException(Lkotlin/t/g;Ljava/lang/Throwable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/utils/f$a;->a:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Got coroutine exception "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " in context: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    throw p2
.end method
