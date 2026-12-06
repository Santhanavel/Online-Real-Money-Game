.class final Lcom/google/android/datatransport/runtime/a0/c$a;
.super Ljava/lang/Object;
.source "TimeModule_EventClockFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/datatransport/runtime/a0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# static fields
.field private static final a:Lcom/google/android/datatransport/runtime/a0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/a0/c;

    invoke-direct {v0}, Lcom/google/android/datatransport/runtime/a0/c;-><init>()V

    sput-object v0, Lcom/google/android/datatransport/runtime/a0/c$a;->a:Lcom/google/android/datatransport/runtime/a0/c;

    return-void
.end method

.method static synthetic a()Lcom/google/android/datatransport/runtime/a0/c;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/datatransport/runtime/a0/c$a;->a:Lcom/google/android/datatransport/runtime/a0/c;

    return-object v0
.end method
