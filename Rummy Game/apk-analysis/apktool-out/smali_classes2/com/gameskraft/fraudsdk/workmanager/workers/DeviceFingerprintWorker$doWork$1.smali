.class final Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;
.super Lkotlin/t/j/a/d;
.source "DeviceFingerprintWorker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;->doWork(Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "com.gameskraft.fraudsdk.workmanager.workers.DeviceFingerprintWorker"
    f = "DeviceFingerprintWorker.kt"
    l = {
        0x1f
    }
    m = "doWork"
.end annotation


# instance fields
.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;


# direct methods
.method constructor <init>(Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;",
            "Lkotlin/t/d<",
            "-",
            "Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->this$0:Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;

    invoke-direct {p0, p2}, Lkotlin/t/j/a/d;-><init>(Lkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->label:I

    iget-object p1, p0, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker$doWork$1;->this$0:Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;

    invoke-virtual {p1, p0}, Lcom/gameskraft/fraudsdk/workmanager/workers/DeviceFingerprintWorker;->doWork(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
