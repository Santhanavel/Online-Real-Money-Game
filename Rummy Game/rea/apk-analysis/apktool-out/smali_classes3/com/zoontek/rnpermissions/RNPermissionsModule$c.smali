.class Lcom/zoontek/rnpermissions/RNPermissionsModule$c;
.super Ljava/lang/Object;
.source "RNPermissionsModule.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/zoontek/rnpermissions/RNPermissionsModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field public a:[Z

.field public b:Lcom/facebook/react/bridge/Callback;


# direct methods
.method public constructor <init>(Lcom/zoontek/rnpermissions/RNPermissionsModule;[ZLcom/facebook/react/bridge/Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/zoontek/rnpermissions/RNPermissionsModule$c;->a:[Z

    .line 3
    iput-object p3, p0, Lcom/zoontek/rnpermissions/RNPermissionsModule$c;->b:Lcom/facebook/react/bridge/Callback;

    return-void
.end method
