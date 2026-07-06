.class public final Lio/appmetrica/analytics/impl/Tj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Z4;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/p4;Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/Qa;
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, Lio/appmetrica/analytics/impl/Tj;->b(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/p4;Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/Uj;

    move-result-object p1

    return-object p1
.end method

.method public final b(Landroid/content/Context;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/p4;Lio/appmetrica/analytics/impl/zm;)Lio/appmetrica/analytics/impl/Uj;
    .locals 9

    new-instance v8, Lio/appmetrica/analytics/impl/Uj;

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/zm;->e()Lio/appmetrica/analytics/impl/em;

    move-result-object v2

    new-instance v5, Lio/appmetrica/analytics/impl/Qj;

    sget-object p4, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {p4}, Lio/appmetrica/analytics/impl/oa;->h()Lio/appmetrica/analytics/impl/F6;

    move-result-object p4

    invoke-direct {v5, p4}, Lio/appmetrica/analytics/impl/Qj;-><init>(Lio/appmetrica/analytics/impl/F6;)V

    new-instance v6, Lio/appmetrica/analytics/impl/Zm;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/Zm;-><init>()V

    new-instance v7, Lio/appmetrica/analytics/impl/Q4;

    invoke-direct {v7}, Lio/appmetrica/analytics/impl/Q4;-><init>()V

    move-object v0, v8

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v7}, Lio/appmetrica/analytics/impl/Uj;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/em;Lio/appmetrica/analytics/impl/R4;Lio/appmetrica/analytics/impl/p4;Lio/appmetrica/analytics/impl/gh;Lio/appmetrica/analytics/impl/W4;Lio/appmetrica/analytics/impl/Q4;)V

    return-object v8
.end method
