.class public final Lio/appmetrica/analytics/impl/A2;
.super Lio/appmetrica/analytics/impl/g;
.source "SourceFile"


# static fields
.field public static final g:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "\uf6bd"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/A2;->g:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Pk;Lio/appmetrica/analytics/impl/Tk;Lio/appmetrica/analytics/impl/Pj;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V
    .locals 8

    sget-object v0, Lio/appmetrica/analytics/impl/Uk;->c:Lio/appmetrica/analytics/impl/Uk;

    invoke-static {v0}, Lio/appmetrica/analytics/impl/Ok;->a(Lio/appmetrica/analytics/impl/Uk;)Lio/appmetrica/analytics/impl/Nk;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nk;->b()Lio/appmetrica/analytics/impl/Nk;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nk;->a()Lio/appmetrica/analytics/impl/Ok;

    move-result-object v5

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v6, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lio/appmetrica/analytics/impl/g;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/Pk;Lio/appmetrica/analytics/impl/Tk;Lio/appmetrica/analytics/impl/Ok;Lio/appmetrica/analytics/impl/Sa;Lio/appmetrica/analytics/coreutils/internal/time/SystemTimeProvider;)V

    return-void
.end method
