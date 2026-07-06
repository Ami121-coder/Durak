.class public final enum Landroidx/datastore/preferences/protobuf/FieldType;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/datastore/preferences/protobuf/FieldType$Collection;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/datastore/preferences/protobuf/FieldType;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum A:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum B:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum C:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum D:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum E:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum F:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum G:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum H:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum I:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum J:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum K:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum L:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum M:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum N:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum O:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum P:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum Q:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum R:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum S:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum T:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum U:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum V:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum W:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum X:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum Y:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum Z:Landroidx/datastore/preferences/protobuf/FieldType;

.field private static final a0:[Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum b:Landroidx/datastore/preferences/protobuf/FieldType;

.field private static final b0:[Ljava/lang/reflect/Type;

.field public static final enum c:Landroidx/datastore/preferences/protobuf/FieldType;

.field private static final synthetic c0:[Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum d:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum e:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum f:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum g:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum h:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum i:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum j:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum k:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum l:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum m:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum n:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum o:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum p:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum q:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum r:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum s:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum t:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum u:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum v:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum w:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum x:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum y:Landroidx/datastore/preferences/protobuf/FieldType;

.field public static final enum z:Landroidx/datastore/preferences/protobuf/FieldType;


# instance fields
.field private final collection:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

.field private final elementType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private final id:I

.field private final javaType:Landroidx/datastore/preferences/protobuf/JavaType;

.field private final primitiveScalar:Z


# direct methods
.method static constructor <clinit>()V
    .locals 65

    .prologue
    new-instance v6, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v7, Landroidx/datastore/preferences/protobuf/FieldType$Collection;->b:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    sget-object v8, Landroidx/datastore/preferences/protobuf/JavaType;->f:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "DOUBLE"

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, v6

    move-object v4, v7

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v6, Landroidx/datastore/preferences/protobuf/FieldType;->b:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v9, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v10, Landroidx/datastore/preferences/protobuf/JavaType;->e:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "FLOAT"

    const/4 v2, 0x1

    const/4 v3, 0x1

    move-object v0, v9

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v9, Landroidx/datastore/preferences/protobuf/FieldType;->c:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v11, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v12, Landroidx/datastore/preferences/protobuf/JavaType;->d:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "INT64"

    const/4 v2, 0x2

    const/4 v3, 0x2

    move-object v0, v11

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v11, Landroidx/datastore/preferences/protobuf/FieldType;->d:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v13, Landroidx/datastore/preferences/protobuf/FieldType;

    const/4 v2, 0x3

    const/4 v3, 0x3

    const-string v1, "UINT64"

    move-object v0, v13

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v13, Landroidx/datastore/preferences/protobuf/FieldType;->e:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v14, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v15, Landroidx/datastore/preferences/protobuf/JavaType;->c:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "INT32"

    const/4 v2, 0x4

    const/4 v3, 0x4

    move-object v0, v14

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v14, Landroidx/datastore/preferences/protobuf/FieldType;->f:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v16, Landroidx/datastore/preferences/protobuf/FieldType;

    const/4 v2, 0x5

    const/4 v3, 0x5

    const-string v1, "FIXED64"

    move-object/from16 v0, v16

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v16, Landroidx/datastore/preferences/protobuf/FieldType;->g:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v17, Landroidx/datastore/preferences/protobuf/FieldType;

    const/4 v2, 0x6

    const/4 v3, 0x6

    const-string v1, "FIXED32"

    move-object/from16 v0, v17

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v17, Landroidx/datastore/preferences/protobuf/FieldType;->h:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v18, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v19, Landroidx/datastore/preferences/protobuf/JavaType;->g:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "BOOL"

    const/4 v2, 0x7

    const/4 v3, 0x7

    move-object/from16 v0, v18

    move-object/from16 v5, v19

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v18, Landroidx/datastore/preferences/protobuf/FieldType;->i:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v20, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v21, Landroidx/datastore/preferences/protobuf/JavaType;->h:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "STRING"

    const/16 v2, 0x8

    const/16 v3, 0x8

    move-object/from16 v0, v20

    move-object/from16 v5, v21

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v20, Landroidx/datastore/preferences/protobuf/FieldType;->j:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v22, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v23, Landroidx/datastore/preferences/protobuf/JavaType;->k:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "MESSAGE"

    const/16 v2, 0x9

    const/16 v3, 0x9

    move-object/from16 v0, v22

    move-object/from16 v5, v23

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v22, Landroidx/datastore/preferences/protobuf/FieldType;->k:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v24, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v25, Landroidx/datastore/preferences/protobuf/JavaType;->i:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "BYTES"

    const/16 v2, 0xa

    const/16 v3, 0xa

    move-object/from16 v0, v24

    move-object/from16 v5, v25

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v24, Landroidx/datastore/preferences/protobuf/FieldType;->l:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v26, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0xb

    const/16 v3, 0xb

    const-string v1, "UINT32"

    move-object/from16 v0, v26

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v26, Landroidx/datastore/preferences/protobuf/FieldType;->m:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v27, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v28, Landroidx/datastore/preferences/protobuf/JavaType;->j:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v1, "ENUM"

    const/16 v2, 0xc

    const/16 v3, 0xc

    move-object/from16 v0, v27

    move-object/from16 v5, v28

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v27, Landroidx/datastore/preferences/protobuf/FieldType;->n:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v29, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0xd

    const/16 v3, 0xd

    const-string v1, "SFIXED32"

    move-object/from16 v0, v29

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v29, Landroidx/datastore/preferences/protobuf/FieldType;->o:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v30, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0xe

    const/16 v3, 0xe

    const-string v1, "SFIXED64"

    move-object/from16 v0, v30

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v30, Landroidx/datastore/preferences/protobuf/FieldType;->p:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v31, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0xf

    const/16 v3, 0xf

    const-string v1, "SINT32"

    move-object/from16 v0, v31

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v31, Landroidx/datastore/preferences/protobuf/FieldType;->q:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v32, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x10

    const/16 v3, 0x10

    const-string v1, "SINT64"

    move-object/from16 v0, v32

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v32, Landroidx/datastore/preferences/protobuf/FieldType;->r:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v33, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x11

    const/16 v3, 0x11

    const-string v1, "GROUP"

    move-object/from16 v0, v33

    move-object/from16 v5, v23

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v33, Landroidx/datastore/preferences/protobuf/FieldType;->s:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v7, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v34, Landroidx/datastore/preferences/protobuf/FieldType$Collection;->c:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    const-string v1, "DOUBLE_LIST"

    const/16 v2, 0x12

    const/16 v3, 0x12

    move-object v0, v7

    move-object/from16 v4, v34

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v7, Landroidx/datastore/preferences/protobuf/FieldType;->t:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v35, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x13

    const/16 v3, 0x13

    const-string v1, "FLOAT_LIST"

    move-object/from16 v0, v35

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v35, Landroidx/datastore/preferences/protobuf/FieldType;->u:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v36, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x14

    const/16 v3, 0x14

    const-string v1, "INT64_LIST"

    move-object/from16 v0, v36

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v36, Landroidx/datastore/preferences/protobuf/FieldType;->v:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v37, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x15

    const/16 v3, 0x15

    const-string v1, "UINT64_LIST"

    move-object/from16 v0, v37

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v37, Landroidx/datastore/preferences/protobuf/FieldType;->w:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v38, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x16

    const/16 v3, 0x16

    const-string v1, "INT32_LIST"

    move-object/from16 v0, v38

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v38, Landroidx/datastore/preferences/protobuf/FieldType;->x:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v39, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x17

    const/16 v3, 0x17

    const-string v1, "FIXED64_LIST"

    move-object/from16 v0, v39

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v39, Landroidx/datastore/preferences/protobuf/FieldType;->y:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v40, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x18

    const/16 v3, 0x18

    const-string v1, "FIXED32_LIST"

    move-object/from16 v0, v40

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v40, Landroidx/datastore/preferences/protobuf/FieldType;->z:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v41, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x19

    const/16 v3, 0x19

    const-string v1, "BOOL_LIST"

    move-object/from16 v0, v41

    move-object/from16 v5, v19

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v41, Landroidx/datastore/preferences/protobuf/FieldType;->A:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v42, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1a

    const/16 v3, 0x1a

    const-string v1, "STRING_LIST"

    move-object/from16 v0, v42

    move-object/from16 v5, v21

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v42, Landroidx/datastore/preferences/protobuf/FieldType;->B:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v21, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1b

    const/16 v3, 0x1b

    const-string v1, "MESSAGE_LIST"

    move-object/from16 v0, v21

    move-object/from16 v5, v23

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v21, Landroidx/datastore/preferences/protobuf/FieldType;->C:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v43, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1c

    const/16 v3, 0x1c

    const-string v1, "BYTES_LIST"

    move-object/from16 v0, v43

    move-object/from16 v5, v25

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v43, Landroidx/datastore/preferences/protobuf/FieldType;->D:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v25, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1d

    const/16 v3, 0x1d

    const-string v1, "UINT32_LIST"

    move-object/from16 v0, v25

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v25, Landroidx/datastore/preferences/protobuf/FieldType;->E:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v44, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1e

    const/16 v3, 0x1e

    const-string v1, "ENUM_LIST"

    move-object/from16 v0, v44

    move-object/from16 v5, v28

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v44, Landroidx/datastore/preferences/protobuf/FieldType;->F:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v45, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x1f

    const/16 v3, 0x1f

    const-string v1, "SFIXED32_LIST"

    move-object/from16 v0, v45

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v45, Landroidx/datastore/preferences/protobuf/FieldType;->G:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v46, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x20

    const/16 v3, 0x20

    const-string v1, "SFIXED64_LIST"

    move-object/from16 v0, v46

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v46, Landroidx/datastore/preferences/protobuf/FieldType;->H:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v47, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x21

    const/16 v3, 0x21

    const-string v1, "SINT32_LIST"

    move-object/from16 v0, v47

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v47, Landroidx/datastore/preferences/protobuf/FieldType;->I:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v48, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x22

    const/16 v3, 0x22

    const-string v1, "SINT64_LIST"

    move-object/from16 v0, v48

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v48, Landroidx/datastore/preferences/protobuf/FieldType;->J:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v49, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v50, Landroidx/datastore/preferences/protobuf/FieldType$Collection;->d:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    const-string v1, "DOUBLE_LIST_PACKED"

    const/16 v2, 0x23

    const/16 v3, 0x23

    move-object/from16 v0, v49

    move-object/from16 v4, v50

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v49, Landroidx/datastore/preferences/protobuf/FieldType;->K:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v8, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x24

    const/16 v3, 0x24

    const-string v1, "FLOAT_LIST_PACKED"

    move-object v0, v8

    move-object v5, v10

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v8, Landroidx/datastore/preferences/protobuf/FieldType;->L:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v10, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x25

    const/16 v3, 0x25

    const-string v1, "INT64_LIST_PACKED"

    move-object v0, v10

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v10, Landroidx/datastore/preferences/protobuf/FieldType;->M:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v51, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x26

    const/16 v3, 0x26

    const-string v1, "UINT64_LIST_PACKED"

    move-object/from16 v0, v51

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v51, Landroidx/datastore/preferences/protobuf/FieldType;->N:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v52, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x27

    const/16 v3, 0x27

    const-string v1, "INT32_LIST_PACKED"

    move-object/from16 v0, v52

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v52, Landroidx/datastore/preferences/protobuf/FieldType;->O:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v53, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x28

    const/16 v3, 0x28

    const-string v1, "FIXED64_LIST_PACKED"

    move-object/from16 v0, v53

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v53, Landroidx/datastore/preferences/protobuf/FieldType;->P:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v54, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x29

    const/16 v3, 0x29

    const-string v1, "FIXED32_LIST_PACKED"

    move-object/from16 v0, v54

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v54, Landroidx/datastore/preferences/protobuf/FieldType;->Q:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v55, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2a

    const/16 v3, 0x2a

    const-string v1, "BOOL_LIST_PACKED"

    move-object/from16 v0, v55

    move-object/from16 v5, v19

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v55, Landroidx/datastore/preferences/protobuf/FieldType;->R:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v19, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2b

    const/16 v3, 0x2b

    const-string v1, "UINT32_LIST_PACKED"

    move-object/from16 v0, v19

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v19, Landroidx/datastore/preferences/protobuf/FieldType;->S:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v56, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2c

    const/16 v3, 0x2c

    const-string v1, "ENUM_LIST_PACKED"

    move-object/from16 v0, v56

    move-object/from16 v5, v28

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v56, Landroidx/datastore/preferences/protobuf/FieldType;->T:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v28, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2d

    const/16 v3, 0x2d

    const-string v1, "SFIXED32_LIST_PACKED"

    move-object/from16 v0, v28

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v28, Landroidx/datastore/preferences/protobuf/FieldType;->U:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v57, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2e

    const/16 v3, 0x2e

    const-string v1, "SFIXED64_LIST_PACKED"

    move-object/from16 v0, v57

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v57, Landroidx/datastore/preferences/protobuf/FieldType;->V:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v58, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x2f

    const/16 v3, 0x2f

    const-string v1, "SINT32_LIST_PACKED"

    move-object/from16 v0, v58

    move-object v5, v15

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v58, Landroidx/datastore/preferences/protobuf/FieldType;->W:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v15, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x30

    const/16 v3, 0x30

    const-string v1, "SINT64_LIST_PACKED"

    move-object v0, v15

    move-object v5, v12

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v15, Landroidx/datastore/preferences/protobuf/FieldType;->X:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v12, Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v2, 0x31

    const/16 v3, 0x31

    const-string v1, "GROUP_LIST"

    move-object v0, v12

    move-object/from16 v4, v34

    move-object/from16 v5, v23

    invoke-direct/range {v0 .. v5}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v12, Landroidx/datastore/preferences/protobuf/FieldType;->Y:Landroidx/datastore/preferences/protobuf/FieldType;

    new-instance v0, Landroidx/datastore/preferences/protobuf/FieldType;

    sget-object v63, Landroidx/datastore/preferences/protobuf/FieldType$Collection;->e:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    sget-object v64, Landroidx/datastore/preferences/protobuf/JavaType;->b:Landroidx/datastore/preferences/protobuf/JavaType;

    const-string v60, "MAP"

    const/16 v61, 0x32

    const/16 v62, 0x32

    move-object/from16 v59, v0

    invoke-direct/range {v59 .. v64}, Landroidx/datastore/preferences/protobuf/FieldType;-><init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V

    sput-object v0, Landroidx/datastore/preferences/protobuf/FieldType;->Z:Landroidx/datastore/preferences/protobuf/FieldType;

    const/16 v1, 0x33

    new-array v1, v1, [Landroidx/datastore/preferences/protobuf/FieldType;

    const/4 v2, 0x0

    aput-object v6, v1, v2

    const/4 v3, 0x1

    aput-object v9, v1, v3

    const/4 v4, 0x2

    aput-object v11, v1, v4

    const/4 v4, 0x3

    aput-object v13, v1, v4

    const/4 v4, 0x4

    aput-object v14, v1, v4

    const/4 v4, 0x5

    aput-object v16, v1, v4

    const/4 v4, 0x6

    aput-object v17, v1, v4

    const/4 v4, 0x7

    aput-object v18, v1, v4

    const/16 v4, 0x8

    aput-object v20, v1, v4

    const/16 v4, 0x9

    aput-object v22, v1, v4

    const/16 v4, 0xa

    aput-object v24, v1, v4

    const/16 v4, 0xb

    aput-object v26, v1, v4

    const/16 v4, 0xc

    aput-object v27, v1, v4

    const/16 v4, 0xd

    aput-object v29, v1, v4

    const/16 v4, 0xe

    aput-object v30, v1, v4

    const/16 v4, 0xf

    aput-object v31, v1, v4

    const/16 v4, 0x10

    aput-object v32, v1, v4

    const/16 v4, 0x11

    aput-object v33, v1, v4

    const/16 v4, 0x12

    aput-object v7, v1, v4

    const/16 v4, 0x13

    aput-object v35, v1, v4

    const/16 v4, 0x14

    aput-object v36, v1, v4

    const/16 v4, 0x15

    aput-object v37, v1, v4

    const/16 v4, 0x16

    aput-object v38, v1, v4

    const/16 v4, 0x17

    aput-object v39, v1, v4

    const/16 v4, 0x18

    aput-object v40, v1, v4

    const/16 v4, 0x19

    aput-object v41, v1, v4

    const/16 v4, 0x1a

    aput-object v42, v1, v4

    const/16 v4, 0x1b

    aput-object v21, v1, v4

    const/16 v4, 0x1c

    aput-object v43, v1, v4

    const/16 v4, 0x1d

    aput-object v25, v1, v4

    const/16 v4, 0x1e

    aput-object v44, v1, v4

    const/16 v4, 0x1f

    aput-object v45, v1, v4

    const/16 v4, 0x20

    aput-object v46, v1, v4

    const/16 v4, 0x21

    aput-object v47, v1, v4

    const/16 v4, 0x22

    aput-object v48, v1, v4

    const/16 v4, 0x23

    aput-object v49, v1, v4

    const/16 v4, 0x24

    aput-object v8, v1, v4

    const/16 v4, 0x25

    aput-object v10, v1, v4

    const/16 v4, 0x26

    aput-object v51, v1, v4

    const/16 v4, 0x27

    aput-object v52, v1, v4

    const/16 v4, 0x28

    aput-object v53, v1, v4

    const/16 v4, 0x29

    aput-object v54, v1, v4

    const/16 v4, 0x2a

    aput-object v55, v1, v4

    const/16 v4, 0x2b

    aput-object v19, v1, v4

    const/16 v4, 0x2c

    aput-object v56, v1, v4

    const/16 v4, 0x2d

    aput-object v28, v1, v4

    const/16 v4, 0x2e

    aput-object v57, v1, v4

    const/16 v4, 0x2f

    aput-object v58, v1, v4

    const/16 v4, 0x30

    aput-object v15, v1, v4

    const/16 v4, 0x31

    aput-object v12, v1, v4

    const/16 v4, 0x32

    aput-object v0, v1, v4

    sput-object v1, Landroidx/datastore/preferences/protobuf/FieldType;->c0:[Landroidx/datastore/preferences/protobuf/FieldType;

    new-array v0, v2, [Ljava/lang/reflect/Type;

    sput-object v0, Landroidx/datastore/preferences/protobuf/FieldType;->b0:[Ljava/lang/reflect/Type;

    invoke-static {}, Landroidx/datastore/preferences/protobuf/FieldType;->values()[Landroidx/datastore/preferences/protobuf/FieldType;

    move-result-object v0

    array-length v1, v0

    new-array v1, v1, [Landroidx/datastore/preferences/protobuf/FieldType;

    sput-object v1, Landroidx/datastore/preferences/protobuf/FieldType;->a0:[Landroidx/datastore/preferences/protobuf/FieldType;

    array-length v1, v0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    sget-object v5, Landroidx/datastore/preferences/protobuf/FieldType;->a0:[Landroidx/datastore/preferences/protobuf/FieldType;

    iget v6, v4, Landroidx/datastore/preferences/protobuf/FieldType;->id:I

    aput-object v4, v5, v6

    add-int/2addr v2, v3

    goto :goto_0

    :cond_0
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;IILandroidx/datastore/preferences/protobuf/FieldType$Collection;Landroidx/datastore/preferences/protobuf/JavaType;)V
    .locals 0

    .prologue
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, Landroidx/datastore/preferences/protobuf/FieldType;->id:I

    iput-object p4, p0, Landroidx/datastore/preferences/protobuf/FieldType;->collection:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    iput-object p5, p0, Landroidx/datastore/preferences/protobuf/FieldType;->javaType:Landroidx/datastore/preferences/protobuf/JavaType;

    sget-object p1, Landroidx/datastore/preferences/protobuf/FieldType$a;->a:[I

    invoke-virtual {p4}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p1, p1, p2

    const/4 p2, 0x2

    const/4 p3, 0x1

    if-eq p1, p3, :cond_1

    if-eq p1, p2, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/FieldType;->elementType:Ljava/lang/Class;

    goto :goto_0

    :cond_0
    invoke-virtual {p5}, Landroidx/datastore/preferences/protobuf/JavaType;->a()Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/FieldType;->elementType:Ljava/lang/Class;

    goto :goto_0

    :cond_1
    invoke-virtual {p5}, Landroidx/datastore/preferences/protobuf/JavaType;->a()Ljava/lang/Class;

    move-result-object p1

    iput-object p1, p0, Landroidx/datastore/preferences/protobuf/FieldType;->elementType:Ljava/lang/Class;

    :goto_0
    sget-object p1, Landroidx/datastore/preferences/protobuf/FieldType$Collection;->b:Landroidx/datastore/preferences/protobuf/FieldType$Collection;

    if-ne p4, p1, :cond_2

    sget-object p1, Landroidx/datastore/preferences/protobuf/FieldType$a;->b:[I

    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I

    move-result p4

    aget p1, p1, p4

    if-eq p1, p3, :cond_2

    if-eq p1, p2, :cond_2

    const/4 p2, 0x3

    if-eq p1, p2, :cond_2

    goto :goto_1

    :cond_2
    const/4 p3, 0x0

    :goto_1
    iput-boolean p3, p0, Landroidx/datastore/preferences/protobuf/FieldType;->primitiveScalar:Z

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/datastore/preferences/protobuf/FieldType;
    .locals 1

    const-class v0, Landroidx/datastore/preferences/protobuf/FieldType;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Landroidx/datastore/preferences/protobuf/FieldType;

    return-object p0
.end method

.method public static values()[Landroidx/datastore/preferences/protobuf/FieldType;
    .locals 1

    sget-object v0, Landroidx/datastore/preferences/protobuf/FieldType;->c0:[Landroidx/datastore/preferences/protobuf/FieldType;

    invoke-virtual {v0}, [Landroidx/datastore/preferences/protobuf/FieldType;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroidx/datastore/preferences/protobuf/FieldType;

    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    iget v0, p0, Landroidx/datastore/preferences/protobuf/FieldType;->id:I

    return v0
.end method
