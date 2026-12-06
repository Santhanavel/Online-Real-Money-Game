.class public final Llive/hms/video/media/settings/e$a;
.super Ljava/lang/Object;
.source "HMSTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/media/settings/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

.field private b:Llive/hms/video/media/settings/b;

.field private c:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Llive/hms/video/media/settings/a;->a:Llive/hms/video/media/settings/a;

    invoke-virtual {v0}, Llive/hms/video/media/settings/a;->a()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/media/settings/e$a;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 3
    new-instance v0, Llive/hms/video/media/settings/b$a;

    invoke-direct {v0}, Llive/hms/video/media/settings/b$a;-><init>()V

    invoke-virtual {v0}, Llive/hms/video/media/settings/b$a;->a()Llive/hms/video/media/settings/b;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/media/settings/e$a;->b:Llive/hms/video/media/settings/b;

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/media/settings/b;)Llive/hms/video/media/settings/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/e$a;->b:Llive/hms/video/media/settings/b;

    return-object p0
.end method

.method public final b()Llive/hms/video/media/settings/e;
    .locals 8

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/e$a;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    if-nez v0, :cond_1

    iget-object v0, p0, Llive/hms/video/media/settings/e$a;->b:Llive/hms/video/media/settings/b;

    if-eqz v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    sget-object v1, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 3
    sget-object v2, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Llive/hms/video/error/ErrorFactory$c;->j(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    throw v0

    .line 4
    :cond_1
    :goto_0
    iget-object v0, p0, Llive/hms/video/media/settings/e$a;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    if-nez v0, :cond_3

    iget-boolean v0, p0, Llive/hms/video/media/settings/e$a;->c:Z

    if-nez v0, :cond_2

    goto :goto_1

    .line 5
    :cond_2
    sget-object v1, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 6
    sget-object v2, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0xe

    const/4 v7, 0x0

    invoke-static/range {v1 .. v7}, Llive/hms/video/error/ErrorFactory$c;->h(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    throw v0

    .line 7
    :cond_3
    :goto_1
    new-instance v0, Llive/hms/video/media/settings/e;

    iget-object v1, p0, Llive/hms/video/media/settings/e$a;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    iget-object v2, p0, Llive/hms/video/media/settings/e$a;->b:Llive/hms/video/media/settings/b;

    iget-boolean v3, p0, Llive/hms/video/media/settings/e$a;->c:Z

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, Llive/hms/video/media/settings/e;-><init>(Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/settings/b;ZLkotlin/u/d/g;)V

    return-object v0
.end method

.method public final c(Llive/hms/video/media/settings/HMSVideoTrackSettings;)Llive/hms/video/media/settings/e$a;
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/settings/e$a;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    return-object p0
.end method
