.class public final synthetic Lio/appmetrica/analytics/impl/zq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic b:Lio/appmetrica/analytics/impl/vg;


# direct methods
.method public synthetic constructor <init>(Lio/appmetrica/analytics/impl/vg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/zq;->b:Lio/appmetrica/analytics/impl/vg;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/zq;->b:Lio/appmetrica/analytics/impl/vg;

    check-cast p1, Lio/appmetrica/analytics/impl/mg;

    check-cast p2, Lio/appmetrica/analytics/impl/mg;

    invoke-static {v0, p1, p2}, Lio/appmetrica/analytics/impl/vg;->a(Lio/appmetrica/analytics/impl/vg;Lio/appmetrica/analytics/impl/mg;Lio/appmetrica/analytics/impl/mg;)I

    move-result p1

    return p1
.end method
