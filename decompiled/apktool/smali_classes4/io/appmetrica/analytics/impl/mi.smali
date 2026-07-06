.class public abstract Lio/appmetrica/analytics/impl/mi;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lio/appmetrica/analytics/impl/ni;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/ni;

    new-instance v1, Lio/appmetrica/analytics/impl/z0;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/z0;-><init>()V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/ni;-><init>(Lio/appmetrica/analytics/impl/z0;)V

    sput-object v0, Lio/appmetrica/analytics/impl/mi;->a:Lio/appmetrica/analytics/impl/ni;

    return-void
.end method
