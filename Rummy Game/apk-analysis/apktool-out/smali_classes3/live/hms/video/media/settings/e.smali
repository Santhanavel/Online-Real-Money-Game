.class public final Llive/hms/video/media/settings/e;
.super Ljava/lang/Object;
.source "HMSTrackSettings.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/media/settings/e$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

.field private final b:Llive/hms/video/media/settings/b;


# direct methods
.method private constructor <init>(Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/settings/b;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/settings/e;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 3
    iput-object p2, p0, Llive/hms/video/media/settings/e;->b:Llive/hms/video/media/settings/b;

    return-void
.end method

.method public synthetic constructor <init>(Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/settings/b;ZLkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Llive/hms/video/media/settings/e;-><init>(Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/settings/b;Z)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/media/settings/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/e;->b:Llive/hms/video/media/settings/b;

    return-object v0
.end method

.method public final b()Llive/hms/video/media/settings/HMSVideoTrackSettings;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/e;->a:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    return-object v0
.end method
