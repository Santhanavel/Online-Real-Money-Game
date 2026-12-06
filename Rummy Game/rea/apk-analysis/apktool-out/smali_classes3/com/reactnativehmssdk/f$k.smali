.class public final Lcom/reactnativehmssdk/f$k;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"

# interfaces
.implements Llive/hms/video/e/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/reactnativehmssdk/f;->D()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Lkotlin/u/d/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/d/x<",
            "Llive/hms/video/error/HMSException;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/u/d/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/d/x<",
            "Llive/hms/video/error/HMSException;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/reactnativehmssdk/f$k;->a:Lkotlin/u/d/x;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Llive/hms/video/error/HMSException;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f$k;->a:Lkotlin/u/d/x;

    iput-object p1, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    return-void
.end method

.method public onSuccess()V
    .locals 0

    return-void
.end method
