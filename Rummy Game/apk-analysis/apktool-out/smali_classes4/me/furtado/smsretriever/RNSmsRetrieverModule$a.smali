.class Lme/furtado/smsretriever/RNSmsRetrieverModule$a;
.super Ljava/lang/Object;
.source "RNSmsRetrieverModule.java"

# interfaces
.implements Lme/furtado/smsretriever/b$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lme/furtado/smsretriever/RNSmsRetrieverModule;->requestPhoneNumber(Lcom/facebook/react/bridge/Promise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/bridge/ReactApplicationContext;

.field final synthetic b:Lcom/facebook/react/bridge/ActivityEventListener;


# direct methods
.method constructor <init>(Lme/furtado/smsretriever/RNSmsRetrieverModule;Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/bridge/ActivityEventListener;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p3, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;->b:Lcom/facebook/react/bridge/ActivityEventListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v1, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;->b:Lcom/facebook/react/bridge/ActivityEventListener;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->removeActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    return-void
.end method
