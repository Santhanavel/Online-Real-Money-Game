.class public final synthetic Lcom/gameskraft/fraudsdk/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

.field public final synthetic b:Lcom/gameskraft/fraudsdk/FraudDetectionBootup;


# direct methods
.method public synthetic constructor <init>(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/a;->a:Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    iput-object p2, p0, Lcom/gameskraft/fraudsdk/a;->b:Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/a;->a:Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/a;->b:Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    invoke-static {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->a(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FraudDetectionBootup;)V

    return-void
.end method
