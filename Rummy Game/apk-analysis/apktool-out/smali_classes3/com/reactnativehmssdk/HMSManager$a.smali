.class public final Lcom/reactnativehmssdk/HMSManager$a;
.super Ljava/lang/Object;
.source "HMSManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/reactnativehmssdk/HMSManager;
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

    invoke-direct {p0}, Lcom/reactnativehmssdk/HMSManager$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/reactnativehmssdk/f;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/reactnativehmssdk/HMSManager;->access$getHmsCollection$cp()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method
