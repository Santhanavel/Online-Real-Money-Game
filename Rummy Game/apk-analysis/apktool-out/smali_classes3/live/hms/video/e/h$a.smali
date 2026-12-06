.class public final Llive/hms/video/e/h$a;
.super Ljava/lang/Object;
.source "HMSSDK.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/e/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Llive/hms/video/media/settings/e;

.field private c:Llive/hms/video/media/settings/c;

.field private d:Llive/hms/video/utils/HMSLogger$LogLevel;

.field private e:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field private f:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/e/h$a;->a:Landroid/content/Context;

    .line 3
    new-instance p1, Llive/hms/video/media/settings/e$a;

    invoke-direct {p1}, Llive/hms/video/media/settings/e$a;-><init>()V

    invoke-virtual {p1}, Llive/hms/video/media/settings/e$a;->b()Llive/hms/video/media/settings/e;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/h$a;->b:Llive/hms/video/media/settings/e;

    .line 4
    new-instance p1, Llive/hms/video/media/settings/c;

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x7

    const/4 v6, 0x0

    move-object v0, p1

    invoke-direct/range {v0 .. v6}, Llive/hms/video/media/settings/c;-><init>(JZLlive/hms/video/utils/HMSLogger$LogLevel;ILkotlin/u/d/g;)V

    iput-object p1, p0, Llive/hms/video/e/h$a;->c:Llive/hms/video/media/settings/c;

    .line 5
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    invoke-virtual {p1}, Llive/hms/video/utils/HMSLogger;->d()Llive/hms/video/utils/HMSLogger$LogLevel;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/e/h$a;->d:Llive/hms/video/utils/HMSLogger$LogLevel;

    .line 6
    sget-object p1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    iput-object p1, p0, Llive/hms/video/e/h$a;->e:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Llive/hms/video/e/h$a;->f:Z

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/e/h;
    .locals 8

    .line 1
    new-instance v7, Llive/hms/video/e/h;

    iget-object v1, p0, Llive/hms/video/e/h$a;->b:Llive/hms/video/media/settings/e;

    iget-object v2, p0, Llive/hms/video/e/h$a;->e:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    iget-object v3, p0, Llive/hms/video/e/h$a;->d:Llive/hms/video/utils/HMSLogger$LogLevel;

    .line 2
    iget-boolean v4, p0, Llive/hms/video/e/h$a;->f:Z

    iget-object v5, p0, Llive/hms/video/e/h$a;->a:Landroid/content/Context;

    iget-object v6, p0, Llive/hms/video/e/h$a;->c:Llive/hms/video/media/settings/c;

    move-object v0, v7

    .line 3
    invoke-direct/range {v0 .. v6}, Llive/hms/video/e/h;-><init>(Llive/hms/video/media/settings/e;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/utils/HMSLogger$LogLevel;ZLandroid/content/Context;Llive/hms/video/media/settings/c;)V

    return-object v7
.end method

.method public final b(Llive/hms/video/media/settings/e;)Llive/hms/video/e/h$a;
    .locals 1

    const-string v0, "trackSettings"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/e/h$a;->b:Llive/hms/video/media/settings/e;

    return-object p0
.end method
