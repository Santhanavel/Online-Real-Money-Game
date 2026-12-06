.class Lcom/clevertap/android/sdk/a$b;
.super Ljava/lang/Object;
.source "ActivityLifeCycleManager.java"

# interfaces
.implements Lcom/android/installreferrer/api/InstallReferrerStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/a;->g()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/android/installreferrer/api/InstallReferrerClient;

.field final synthetic b:Lcom/clevertap/android/sdk/a;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/a;Lcom/android/installreferrer/api/InstallReferrerClient;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    iput-object p2, p0, Lcom/clevertap/android/sdk/a$b;->a:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onInstallReferrerServiceDisconnected()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/s;->B()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->b(Lcom/clevertap/android/sdk/a;)V

    :cond_0
    return-void
.end method

.method public onInstallReferrerSetupFinished(I)V
    .locals 6

    const/4 v0, 0x1

    if-eqz p1, :cond_2

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    goto/16 :goto_0

    .line 1
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {p1}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Install Referrer data not set, API not supported by Play Store on device"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    .line 2
    :cond_1
    iget-object p1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {p1}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Install Referrer data not set, connection to Play Store unavailable"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_2
    const/4 p1, 0x0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->a:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-virtual {v1}, Lcom/android/installreferrer/api/InstallReferrerClient;->getInstallReferrer()Lcom/android/installreferrer/api/ReferrerDetails;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallReferrer()Ljava/lang/String;

    move-result-object v2

    .line 5
    iget-object v3, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v3}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v3

    .line 6
    invoke-virtual {v1}, Lcom/android/installreferrer/api/ReferrerDetails;->getReferrerClickTimestampSeconds()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/s;->a0(J)V

    .line 7
    iget-object v3, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v3}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v3

    .line 8
    invoke-virtual {v1}, Lcom/android/installreferrer/api/ReferrerDetails;->getInstallBeginTimestampSeconds()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Lcom/clevertap/android/sdk/s;->H(J)V

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/a;->c(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/AnalyticsManager;

    move-result-object v1

    invoke-virtual {v1, v2}, Lcom/clevertap/android/sdk/AnalyticsManager;->M(Ljava/lang/String;)V

    .line 10
    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/s;->T(Z)V

    .line 11
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Install Referrer data set [Referrer URL-"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "]"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 12
    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v2}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Install referrer client null pointer exception caused by Google Play Install Referrer library - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0}, Ljava/lang/NullPointerException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 14
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->a:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-virtual {v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    .line 16
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/s;->T(Z)V

    goto :goto_0

    :catch_1
    move-exception v0

    .line 17
    iget-object v1, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v1}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iget-object v2, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v2}, Lcom/clevertap/android/sdk/a;->d(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/n;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Remote exception caused by Google Play Install Referrer library - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Landroid/os/RemoteException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 19
    invoke-virtual {v1, v2, v0}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 20
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->a:Lcom/android/installreferrer/api/InstallReferrerClient;

    invoke-virtual {v0}, Lcom/android/installreferrer/api/InstallReferrerClient;->endConnection()V

    .line 21
    iget-object v0, p0, Lcom/clevertap/android/sdk/a$b;->b:Lcom/clevertap/android/sdk/a;

    invoke-static {v0}, Lcom/clevertap/android/sdk/a;->a(Lcom/clevertap/android/sdk/a;)Lcom/clevertap/android/sdk/s;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/s;->T(Z)V

    :goto_0
    return-void
.end method
