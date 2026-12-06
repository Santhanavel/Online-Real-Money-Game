.class public final synthetic Llive/hms/video/sdk/models/y$a;
.super Ljava/lang/Object;
.source "TrackForLayerUpdate.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Llive/hms/video/sdk/models/Layer;->values()[Llive/hms/video/sdk/models/Layer;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sget-object v1, Llive/hms/video/sdk/models/Layer;->none:Llive/hms/video/sdk/models/Layer;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1

    sget-object v1, Llive/hms/video/sdk/models/Layer;->low:Llive/hms/video/sdk/models/Layer;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1

    sget-object v1, Llive/hms/video/sdk/models/Layer;->medium:Llive/hms/video/sdk/models/Layer;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1

    sget-object v1, Llive/hms/video/sdk/models/Layer;->high:Llive/hms/video/sdk/models/Layer;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1

    sput-object v0, Llive/hms/video/sdk/models/y$a;->a:[I

    return-void
.end method
