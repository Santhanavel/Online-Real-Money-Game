.class final Lme/furtado/smsretriever/RNSmsRetrieverModule;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "RNSmsRetrieverModule.java"


# instance fields
.field private final mPhoneNumberHelper:Lme/furtado/smsretriever/b;

.field private final mSmsHelper:Lme/furtado/smsretriever/d;


# direct methods
.method constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    new-instance v0, Lme/furtado/smsretriever/b;

    invoke-direct {v0}, Lme/furtado/smsretriever/b;-><init>()V

    iput-object v0, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mPhoneNumberHelper:Lme/furtado/smsretriever/b;

    .line 3
    new-instance v0, Lme/furtado/smsretriever/d;

    invoke-direct {v0, p1}, Lme/furtado/smsretriever/d;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    iput-object v0, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mSmsHelper:Lme/furtado/smsretriever/d;

    return-void
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNSmsRetrieverModule"

    return-object v0
.end method

.method public requestPhoneNumber(Lcom/facebook/react/bridge/Promise;)V
    .locals 5
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getReactApplicationContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v1

    .line 3
    iget-object v2, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mPhoneNumberHelper:Lme/furtado/smsretriever/b;

    invoke-virtual {v2}, Lme/furtado/smsretriever/b;->e()Lcom/facebook/react/bridge/ActivityEventListener;

    move-result-object v2

    .line 4
    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->addActivityEventListener(Lcom/facebook/react/bridge/ActivityEventListener;)V

    .line 5
    iget-object v3, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mPhoneNumberHelper:Lme/furtado/smsretriever/b;

    new-instance v4, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;

    invoke-direct {v4, p0, v0, v2}, Lme/furtado/smsretriever/RNSmsRetrieverModule$a;-><init>(Lme/furtado/smsretriever/RNSmsRetrieverModule;Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/bridge/ActivityEventListener;)V

    invoke-virtual {v3, v4}, Lme/furtado/smsretriever/b;->j(Lme/furtado/smsretriever/b$c;)V

    .line 6
    iget-object v2, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mPhoneNumberHelper:Lme/furtado/smsretriever/b;

    invoke-virtual {v2, v0, v1, p1}, Lme/furtado/smsretriever/b;->i(Landroid/content/Context;Landroid/app/Activity;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public startSmsRetriever(Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    .line 1
    iget-object v0, p0, Lme/furtado/smsretriever/RNSmsRetrieverModule;->mSmsHelper:Lme/furtado/smsretriever/d;

    invoke-virtual {v0, p1}, Lme/furtado/smsretriever/d;->g(Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method
