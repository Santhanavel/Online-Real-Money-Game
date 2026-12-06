.class public final synthetic Llive/hms/video/e/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Llive/hms/video/audio/b;


# instance fields
.field public final synthetic a:Llive/hms/video/e/i;


# direct methods
.method public synthetic constructor <init>(Llive/hms/video/e/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/e/a;->a:Llive/hms/video/e/i;

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/audio/BluetoothErrorType;)V
    .locals 1

    iget-object v0, p0, Llive/hms/video/e/a;->a:Llive/hms/video/e/i;

    invoke-static {v0, p1}, Llive/hms/video/e/o$m$a;->r(Llive/hms/video/e/i;Llive/hms/video/audio/BluetoothErrorType;)V

    return-void
.end method
