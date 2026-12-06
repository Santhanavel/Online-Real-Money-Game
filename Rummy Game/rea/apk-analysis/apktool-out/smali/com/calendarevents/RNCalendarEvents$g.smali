.class Lcom/calendarevents/RNCalendarEvents$g;
.super Ljava/lang/Object;
.source "RNCalendarEvents.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/calendarevents/RNCalendarEvents;->removeEvent(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Lcom/facebook/react/bridge/ReadableMap;

.field final synthetic c:Lcom/facebook/react/bridge/Promise;

.field final synthetic d:Lcom/calendarevents/RNCalendarEvents;


# direct methods
.method constructor <init>(Lcom/calendarevents/RNCalendarEvents;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/calendarevents/RNCalendarEvents$g;->d:Lcom/calendarevents/RNCalendarEvents;

    iput-object p2, p0, Lcom/calendarevents/RNCalendarEvents$g;->a:Ljava/lang/String;

    iput-object p3, p0, Lcom/calendarevents/RNCalendarEvents$g;->b:Lcom/facebook/react/bridge/ReadableMap;

    iput-object p4, p0, Lcom/calendarevents/RNCalendarEvents$g;->c:Lcom/facebook/react/bridge/Promise;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/calendarevents/RNCalendarEvents$g;->d:Lcom/calendarevents/RNCalendarEvents;

    iget-object v1, p0, Lcom/calendarevents/RNCalendarEvents$g;->a:Ljava/lang/String;

    iget-object v2, p0, Lcom/calendarevents/RNCalendarEvents$g;->b:Lcom/facebook/react/bridge/ReadableMap;

    invoke-static {v0, v1, v2}, Lcom/calendarevents/RNCalendarEvents;->access$600(Lcom/calendarevents/RNCalendarEvents;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)Z

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/calendarevents/RNCalendarEvents$g;->c:Lcom/facebook/react/bridge/Promise;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method
