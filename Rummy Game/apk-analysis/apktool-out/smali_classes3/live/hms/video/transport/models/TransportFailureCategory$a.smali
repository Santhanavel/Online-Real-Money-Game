.class public final Llive/hms/video/transport/models/TransportFailureCategory$a;
.super Ljava/lang/Object;
.source "TransportFailureCategory.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/transport/models/TransportFailureCategory;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/transport/models/TransportFailureCategory$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/HashMap;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/HashMap<",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            "[",
            "Llive/hms/video/transport/models/TransportFailureCategory;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Llive/hms/video/transport/models/TransportFailureCategory;->access$getDependencies$cp()Ljava/util/HashMap;

    move-result-object v0

    return-object v0
.end method
