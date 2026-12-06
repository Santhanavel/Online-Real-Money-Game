.class public final synthetic Lcom/reactnativehmssdk/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/reactnativehmssdk/f;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativehmssdk/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactnativehmssdk/b;->a:Lcom/reactnativehmssdk/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/reactnativehmssdk/b;->a:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lcom/reactnativehmssdk/f;->z(Lcom/reactnativehmssdk/f;)V

    return-void
.end method
