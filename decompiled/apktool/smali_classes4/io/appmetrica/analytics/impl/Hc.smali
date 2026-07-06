.class public final Lio/appmetrica/analytics/impl/Hc;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:Landroid/util/SparseArray;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/impl/Hc;->c:Landroid/util/SparseArray;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    new-instance v1, Lio/appmetrica/analytics/impl/Hc;

    const-string v2, "\uf7a2"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "\uf7a3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3, v2}, Lio/appmetrica/analytics/impl/Hc;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v2, 0x1703

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/Hc;

    const-string v2, "\uf7a4"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v2}, Lio/appmetrica/analytics/impl/Hc;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v4, 0x1702

    invoke-virtual {v0, v4, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/Hc;

    invoke-direct {v1, v3, v2}, Lio/appmetrica/analytics/impl/Hc;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v3, 0x1701

    invoke-virtual {v0, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/Hc;

    const-string v3, "\uf7a5"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3, v2}, Lio/appmetrica/analytics/impl/Hc;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v4, 0x1709

    invoke-virtual {v0, v4, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    new-instance v1, Lio/appmetrica/analytics/impl/Hc;

    invoke-direct {v1, v3, v2}, Lio/appmetrica/analytics/impl/Hc;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v2, 0x170a

    invoke-virtual {v0, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Hc;->a:Ljava/lang/String;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Hc;->b:Ljava/lang/String;

    return-void
.end method
