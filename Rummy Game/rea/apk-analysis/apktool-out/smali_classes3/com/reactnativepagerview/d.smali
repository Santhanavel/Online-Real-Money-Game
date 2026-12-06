.class public final synthetic Lcom/reactnativepagerview/d;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/reactnativepagerview/e;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativepagerview/e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactnativepagerview/d;->a:Lcom/reactnativepagerview/e;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lcom/reactnativepagerview/d;->a:Lcom/reactnativepagerview/e;

    invoke-static {v0}, Lcom/reactnativepagerview/PagerViewViewManager;->d(Lcom/reactnativepagerview/e;)V

    return-void
.end method
