.class public final Lio/appmetrica/analytics/impl/Md;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/Rg;

.field public final c:Lio/appmetrica/analytics/impl/Rd;

.field public final d:Lio/appmetrica/analytics/impl/cb;

.field public final e:Lio/appmetrica/analytics/impl/ba;

.field public final f:Lio/appmetrica/analytics/impl/Ed;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Rg;Lio/appmetrica/analytics/impl/Rd;Lio/appmetrica/analytics/impl/cb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Md;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Md;->b:Lio/appmetrica/analytics/impl/Rg;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Md;->c:Lio/appmetrica/analytics/impl/Rd;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Md;->d:Lio/appmetrica/analytics/impl/cb;

    new-instance p1, Lio/appmetrica/analytics/impl/ba;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/ba;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Md;->e:Lio/appmetrica/analytics/impl/ba;

    new-instance p1, Lio/appmetrica/analytics/impl/Ed;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Ed;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Md;->f:Lio/appmetrica/analytics/impl/Ed;

    return-void
.end method
