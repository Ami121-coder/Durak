.class public abstract Lio/appmetrica/analytics/impl/x9;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/Set;

.field public static final b:Ljava/util/EnumSet;

.field public static final c:Ljava/util/EnumSet;

.field public static final d:Ljava/util/EnumSet;

.field public static final e:Ljava/util/EnumSet;

.field public static final f:Ljava/util/EnumSet;

.field public static final g:Ljava/util/EnumSet;

.field public static final h:Ljava/util/EnumSet;

.field public static final i:Ljava/util/List;

.field public static final j:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 20

    const/16 v0, 0x1704

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x1708

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x1703

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->r:Lio/appmetrica/analytics/impl/cb;

    const/16 v4, 0x1701

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, Lio/appmetrica/analytics/impl/cb;->s:Lio/appmetrica/analytics/impl/cb;

    const/16 v6, 0x1702

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v7, 0x1750

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    const/4 v8, 0x6

    new-array v9, v8, [Ljava/lang/Integer;

    const/4 v10, 0x0

    aput-object v0, v9, v10

    const/4 v0, 0x1

    aput-object v1, v9, v0

    const/4 v1, 0x2

    aput-object v2, v9, v1

    const/4 v2, 0x3

    aput-object v4, v9, v2

    const/4 v4, 0x4

    aput-object v6, v9, v4

    const/4 v6, 0x5

    aput-object v7, v9, v6

    invoke-static {v9}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->unmodifiableSetOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v7

    sput-object v7, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    sget-object v9, Lio/appmetrica/analytics/impl/cb;->n:Lio/appmetrica/analytics/impl/cb;

    sget-object v11, Lio/appmetrica/analytics/impl/cb;->o:Lio/appmetrica/analytics/impl/cb;

    sget-object v12, Lio/appmetrica/analytics/impl/cb;->p:Lio/appmetrica/analytics/impl/cb;

    sget-object v13, Lio/appmetrica/analytics/impl/cb;->q:Lio/appmetrica/analytics/impl/cb;

    sget-object v14, Lio/appmetrica/analytics/impl/cb;->x:Lio/appmetrica/analytics/impl/cb;

    sget-object v15, Lio/appmetrica/analytics/impl/cb;->D:Lio/appmetrica/analytics/impl/cb;

    const/16 v8, 0x8

    new-array v6, v8, [Lio/appmetrica/analytics/impl/cb;

    aput-object v9, v6, v10

    aput-object v11, v6, v0

    aput-object v12, v6, v1

    aput-object v13, v6, v2

    sget-object v18, Lio/appmetrica/analytics/impl/cb;->z:Lio/appmetrica/analytics/impl/cb;

    aput-object v18, v6, v4

    const/16 v17, 0x5

    aput-object v14, v6, v17

    const/16 v16, 0x6

    aput-object v5, v6, v16

    const/16 v18, 0x7

    aput-object v15, v6, v18

    invoke-static {v7, v6}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;[Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v6

    sput-object v6, Lio/appmetrica/analytics/impl/x9;->b:Ljava/util/EnumSet;

    sget-object v6, Lio/appmetrica/analytics/impl/cb;->f:Lio/appmetrica/analytics/impl/cb;

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->w:Lio/appmetrica/analytics/impl/cb;

    invoke-static {v6, v3, v5, v14, v7}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v6

    sput-object v6, Lio/appmetrica/analytics/impl/x9;->c:Ljava/util/EnumSet;

    sget-object v6, Lio/appmetrica/analytics/impl/cb;->e:Lio/appmetrica/analytics/impl/cb;

    const/16 v8, 0x17

    new-array v8, v8, [Lio/appmetrica/analytics/impl/cb;

    aput-object v5, v8, v10

    sget-object v19, Lio/appmetrica/analytics/impl/cb;->t:Lio/appmetrica/analytics/impl/cb;

    aput-object v19, v8, v0

    sget-object v19, Lio/appmetrica/analytics/impl/cb;->u:Lio/appmetrica/analytics/impl/cb;

    aput-object v19, v8, v1

    sget-object v19, Lio/appmetrica/analytics/impl/cb;->v:Lio/appmetrica/analytics/impl/cb;

    aput-object v19, v8, v2

    aput-object v7, v8, v4

    const/4 v7, 0x5

    aput-object v14, v8, v7

    const/4 v7, 0x6

    aput-object v6, v8, v7

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->h:Lio/appmetrica/analytics/impl/cb;

    aput-object v7, v8, v18

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->m:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0x8

    aput-object v7, v8, v16

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->k:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0x9

    aput-object v7, v8, v16

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->l:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0xa

    aput-object v7, v8, v16

    const/16 v7, 0xb

    aput-object v9, v8, v7

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->d:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0xc

    aput-object v7, v8, v16

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->i:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0xd

    aput-object v7, v8, v16

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->j:Lio/appmetrica/analytics/impl/cb;

    const/16 v16, 0xe

    aput-object v7, v8, v16

    const/16 v7, 0xf

    aput-object v11, v8, v7

    const/16 v7, 0x10

    aput-object v12, v8, v7

    const/16 v7, 0x11

    aput-object v13, v8, v7

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->A:Lio/appmetrica/analytics/impl/cb;

    const/16 v11, 0x12

    aput-object v7, v8, v11

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->B:Lio/appmetrica/analytics/impl/cb;

    const/16 v11, 0x13

    aput-object v7, v8, v11

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->E:Lio/appmetrica/analytics/impl/cb;

    const/16 v11, 0x14

    aput-object v7, v8, v11

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->F:Lio/appmetrica/analytics/impl/cb;

    const/16 v11, 0x15

    aput-object v7, v8, v11

    sget-object v7, Lio/appmetrica/analytics/impl/cb;->y:Lio/appmetrica/analytics/impl/cb;

    const/16 v11, 0x16

    aput-object v7, v8, v11

    invoke-static {v3, v8}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;[Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v3

    sput-object v3, Lio/appmetrica/analytics/impl/x9;->d:Ljava/util/EnumSet;

    invoke-static {v6}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v3

    sput-object v3, Lio/appmetrica/analytics/impl/x9;->e:Ljava/util/EnumSet;

    invoke-static {v6}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v3

    sput-object v3, Lio/appmetrica/analytics/impl/x9;->f:Ljava/util/EnumSet;

    invoke-static {v14}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v3

    sput-object v3, Lio/appmetrica/analytics/impl/x9;->g:Ljava/util/EnumSet;

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->g:Lio/appmetrica/analytics/impl/cb;

    invoke-static {v3, v9, v15, v5, v14}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v3

    sput-object v3, Lio/appmetrica/analytics/impl/x9;->h:Ljava/util/EnumSet;

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v5, 0x1801

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/16 v6, 0x1001

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    const/16 v7, 0x2020

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-array v4, v4, [Ljava/lang/Integer;

    aput-object v3, v4, v10

    aput-object v5, v4, v0

    aput-object v6, v4, v1

    aput-object v7, v4, v2

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sput-object v1, Lio/appmetrica/analytics/impl/x9;->i:Ljava/util/List;

    const/16 v1, 0x3002

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-array v0, v0, [Ljava/lang/Integer;

    aput-object v1, v0, v10

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lio/appmetrica/analytics/impl/x9;->j:Ljava/util/List;

    return-void
.end method
