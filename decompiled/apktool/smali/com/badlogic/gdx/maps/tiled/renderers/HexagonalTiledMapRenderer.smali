.class public Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;
.super Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;
.source "SourceFile"


# instance fields
.field private hexSideLength:F

.field private staggerAxisX:Z

.field private staggerIndexEven:Z


# direct methods
.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V
    .locals 1

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    const/4 v0, 0x0

    iput v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->init(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V

    const/4 p2, 0x1

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/4 p2, 0x0

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    const/4 p2, 0x0

    iput p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->init(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V

    const/4 p2, 0x1

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/4 p2, 0x0

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    const/4 p2, 0x0

    iput p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->init(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V

    const/4 p2, 0x1

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/4 p2, 0x0

    iput-boolean p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    const/4 p2, 0x0

    iput p2, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->init(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method private init(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V
    .locals 5

    .prologue
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v1, "\u0ae1"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-class v2, Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const/4 v1, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    const-string v4, "\u0ae2"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    goto :goto_0

    :cond_0
    iput-boolean v3, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    :cond_1
    :goto_0
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v4, "\u0ae3"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_3

    const-string v2, "\u0ae4"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iput-boolean v1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    goto :goto_1

    :cond_2
    iput-boolean v3, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    :cond_3
    :goto_1
    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const-class v2, Ljava/lang/Integer;

    if-nez v0, :cond_4

    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v4, "\u0ae5"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_4

    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    xor-int/2addr v0, v1

    iput-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    :cond_4
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v1, "\u0ae6"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    goto :goto_2

    :cond_5
    iget-boolean v0, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/high16 v1, 0x3f000000    # 0.5f

    if-eqz v0, :cond_7

    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v4, "\u0ae7"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr p1, v1

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    goto :goto_2

    :cond_6
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getLayers()Lcom/badlogic/gdx/maps/MapLayers;

    move-result-object p1

    invoke-virtual {p1, v3}, Lcom/badlogic/gdx/maps/MapLayers;->get(I)Lcom/badlogic/gdx/maps/MapLayer;

    move-result-object p1

    check-cast p1, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;

    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileWidth()I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr p1, v1

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    goto :goto_2

    :cond_7
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v0

    const-string v4, "\u0ae8"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4, v2}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr p1, v1

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    goto :goto_2

    :cond_8
    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/Map;->getLayers()Lcom/badlogic/gdx/maps/MapLayers;

    move-result-object p1

    invoke-virtual {p1, v3}, Lcom/badlogic/gdx/maps/MapLayers;->get(I)Lcom/badlogic/gdx/maps/MapLayer;

    move-result-object p1

    check-cast p1, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;

    invoke-virtual {p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileHeight()I

    move-result p1

    int-to-float p1, p1

    mul-float/2addr p1, v1

    iput p1, p0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    :goto_2
    return-void
.end method

.method private renderCell(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;FFF)V
    .locals 21

    .prologue
    move-object/from16 v0, p0

    if-eqz p1, :cond_4

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getTile()Lcom/badlogic/gdx/maps/tiled/TiledMapTile;

    move-result-object v1

    if-eqz v1, :cond_4

    instance-of v2, v1, Lcom/badlogic/gdx/maps/tiled/tiles/AnimatedTiledMapTile;

    if-eqz v2, :cond_0

    return-void

    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipHorizontally()Z

    move-result v2

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipVertically()Z

    move-result v3

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getRotation()I

    move-result v4

    invoke-interface {v1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getTextureRegion()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    move-result-object v5

    invoke-interface {v1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetX()F

    move-result v6

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v6, v7

    add-float v6, p2, v6

    invoke-interface {v1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetY()F

    move-result v1

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v1, v7

    add-float v1, p3, v1

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionWidth()I

    move-result v7

    int-to-float v7, v7

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v8

    add-float/2addr v7, v6

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionHeight()I

    move-result v8

    int-to-float v8, v8

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v8, v9

    add-float/2addr v8, v1

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v9

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v10

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v11

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v12

    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    const/4 v14, 0x0

    aput v6, v13, v14

    const/4 v15, 0x1

    aput v1, v13, v15

    const/4 v15, 0x2

    aput p4, v13, v15

    const/16 v16, 0x3

    aput v9, v13, v16

    const/16 v17, 0x4

    aput v10, v13, v17

    const/16 v18, 0x5

    aput v6, v13, v18

    const/4 v6, 0x6

    aput v8, v13, v6

    const/4 v6, 0x7

    aput p4, v13, v6

    const/16 v6, 0x8

    aput v9, v13, v6

    const/16 v18, 0x9

    aput v12, v13, v18

    const/16 v19, 0xa

    aput v7, v13, v19

    const/16 v19, 0xb

    aput v8, v13, v19

    const/16 v8, 0xc

    aput p4, v13, v8

    const/16 v8, 0xd

    aput v11, v13, v8

    const/16 v19, 0xe

    aput v12, v13, v19

    const/16 v20, 0xf

    aput v7, v13, v20

    const/16 v7, 0x10

    aput v1, v13, v7

    const/16 v1, 0x11

    aput p4, v13, v1

    const/16 v1, 0x12

    aput v11, v13, v1

    const/16 v7, 0x13

    aput v10, v13, v7

    if-eqz v2, :cond_1

    aput v11, v13, v16

    aput v9, v13, v8

    aput v11, v13, v6

    aput v9, v13, v1

    :cond_1
    if-eqz v3, :cond_2

    aput v12, v13, v17

    aput v10, v13, v19

    aput v10, v13, v18

    aput v12, v13, v7

    :cond_2
    if-ne v4, v15, :cond_3

    aget v2, v13, v16

    aget v3, v13, v8

    aput v3, v13, v16

    aput v2, v13, v8

    aget v2, v13, v6

    aget v3, v13, v1

    aput v3, v13, v6

    aput v2, v13, v1

    aget v1, v13, v17

    aget v2, v13, v19

    aput v2, v13, v17

    aput v1, v13, v19

    aget v1, v13, v18

    aget v2, v13, v7

    aput v2, v13, v18

    aput v1, v13, v7

    :cond_3
    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual {v5}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v2

    iget-object v3, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    const/16 v4, 0x14

    invoke-interface {v1, v2, v3, v14, v4}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    :cond_4
    return-void
.end method


# virtual methods
.method public renderImageLayer(Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;)V
    .locals 38

    .prologue
    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-interface {v1}, Lcom/badlogic/gdx/graphics/g2d/Batch;->getColor()Lcom/badlogic/gdx/graphics/Color;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-virtual {v0, v2, v1}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->getImageLayerColor(Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;Lcom/badlogic/gdx/graphics/Color;)F

    move-result v1

    iget-object v3, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->getTextureRegion()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    move-result-object v4

    if-nez v4, :cond_0

    return-void

    :cond_0
    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->getMap()Lcom/badlogic/gdx/maps/tiled/TiledMap;

    move-result-object v5

    invoke-virtual {v5}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v5

    const-string v6, "\u0ae8"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-class v7, Ljava/lang/Integer;

    invoke-virtual {v5, v6, v7}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual/range {p0 .. p0}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->getMap()Lcom/badlogic/gdx/maps/tiled/TiledMap;

    move-result-object v6

    invoke-virtual {v6}, Lcom/badlogic/gdx/maps/Map;->getProperties()Lcom/badlogic/gdx/maps/MapProperties;

    move-result-object v6

    const-string v8, "\u0ae5"

    invoke-static {v8}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v8, v7}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    mul-int/2addr v6, v5

    int-to-float v6, v6

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float v9, v6, v8

    const/high16 v10, 0x3f400000    # 0.75f

    mul-float/2addr v6, v10

    const/high16 v10, 0x3f000000    # 0.5f

    mul-float/2addr v7, v10

    add-float/2addr v6, v7

    mul-float/2addr v6, v8

    int-to-float v5, v5

    mul-float/2addr v5, v8

    mul-float/2addr v5, v10

    iget-boolean v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    if-eqz v7, :cond_1

    goto :goto_0

    :cond_1
    sub-float/2addr v9, v6

    neg-float v5, v9

    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->getX()F

    move-result v6

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->getY()F

    move-result v7

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v6, v8

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v8, v8, Lcom/badlogic/gdx/math/Rectangle;->x:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxX()F

    move-result v9

    const/high16 v10, 0x3f800000    # 1.0f

    sub-float/2addr v9, v10

    mul-float/2addr v8, v9

    sub-float/2addr v6, v8

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v8

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v8, v8, Lcom/badlogic/gdx/math/Rectangle;->y:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxY()F

    move-result v9

    sub-float/2addr v9, v10

    mul-float/2addr v8, v9

    sub-float/2addr v7, v8

    add-float/2addr v7, v5

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionWidth()I

    move-result v5

    int-to-float v5, v5

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v8

    add-float/2addr v5, v6

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionHeight()I

    move-result v8

    int-to-float v8, v8

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v8, v9

    add-float/2addr v8, v7

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    sub-float v10, v5, v6

    sub-float v11, v8, v7

    invoke-virtual {v9, v6, v7, v10, v11}, Lcom/badlogic/gdx/math/Rectangle;->set(FFFF)Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatX()Z

    move-result v9

    const/16 v11, 0x11

    const/16 v12, 0x10

    const/16 v13, 0xf

    const/16 v14, 0xe

    const/16 v15, 0xd

    const/16 v16, 0xc

    const/16 v17, 0xb

    const/16 v18, 0xa

    const/16 v19, 0x9

    const/16 v20, 0x8

    const/16 v21, 0x7

    const/16 v22, 0x6

    const/16 v23, 0x5

    const/16 v24, 0x4

    const/16 v25, 0x3

    const/16 v26, 0x2

    const/16 v27, 0x1

    const/4 v10, 0x0

    if-nez v9, :cond_3

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v9

    if-nez v9, :cond_3

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v2, v9}, Lcom/badlogic/gdx/math/Rectangle;->contains(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v2

    if-nez v2, :cond_2

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v2, v9}, Lcom/badlogic/gdx/math/Rectangle;->overlaps(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v2

    if-eqz v2, :cond_b

    :cond_2
    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v2

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v9

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v29

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v30

    aput v6, v3, v10

    aput v7, v3, v27

    aput v1, v3, v26

    aput v2, v3, v25

    aput v9, v3, v24

    aput v6, v3, v23

    aput v8, v3, v22

    aput v1, v3, v21

    aput v2, v3, v20

    aput v30, v3, v19

    aput v5, v3, v18

    aput v8, v3, v17

    aput v1, v3, v16

    aput v29, v3, v15

    aput v30, v3, v14

    aput v5, v3, v13

    aput v7, v3, v12

    aput v1, v3, v11

    const/16 v1, 0x12

    aput v29, v3, v1

    const/16 v1, 0x13

    aput v9, v3, v1

    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v2

    const/16 v4, 0x14

    invoke-interface {v1, v2, v3, v10, v4}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    goto/16 :goto_9

    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatX()Z

    move-result v9

    if-eqz v9, :cond_4

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->width:F

    iget-object v11, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v11, v11, Lcom/badlogic/gdx/math/Rectangle;->width:F

    div-float/2addr v9, v11

    const/high16 v11, 0x40800000    # 4.0f

    add-float/2addr v9, v11

    float-to-double v12, v9

    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v12

    double-to-int v9, v12

    goto :goto_1

    :cond_4
    move v9, v10

    :goto_1
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v12

    if-eqz v12, :cond_5

    iget-object v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v12, v12, Lcom/badlogic/gdx/math/Rectangle;->height:F

    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v13, v13, Lcom/badlogic/gdx/math/Rectangle;->height:F

    div-float/2addr v12, v13

    const/high16 v13, 0x40800000    # 4.0f

    add-float/2addr v12, v13

    float-to-double v12, v12

    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v12

    double-to-int v12, v12

    goto :goto_2

    :cond_5
    move v12, v10

    :goto_2
    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v11, v13, Lcom/badlogic/gdx/math/Rectangle;->x:F

    iget v13, v13, Lcom/badlogic/gdx/math/Rectangle;->y:F

    iget-object v14, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v15, v14, Lcom/badlogic/gdx/math/Rectangle;->width:F

    rem-float v15, v11, v15

    sub-float/2addr v11, v15

    iget v14, v14, Lcom/badlogic/gdx/math/Rectangle;->height:F

    rem-float v14, v13, v14

    sub-float/2addr v13, v14

    move v14, v10

    :goto_3
    if-gt v14, v9, :cond_b

    move v15, v10

    :goto_4
    if-gt v15, v12, :cond_a

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatX()Z

    move-result v31

    if-eqz v31, :cond_6

    add-int/lit8 v10, v14, -0x2

    int-to-float v10, v10

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v2, v2, Lcom/badlogic/gdx/math/Rectangle;->width:F

    mul-float/2addr v10, v2

    add-float/2addr v10, v11

    rem-float v32, v6, v2

    add-float v10, v10, v32

    add-float/2addr v2, v10

    goto :goto_5

    :cond_6
    move v2, v5

    move v10, v6

    :goto_5
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v32

    if-eqz v32, :cond_7

    move/from16 v32, v5

    add-int/lit8 v5, v15, -0x2

    int-to-float v5, v5

    move/from16 v33, v6

    iget-object v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v6, v6, Lcom/badlogic/gdx/math/Rectangle;->height:F

    mul-float/2addr v5, v6

    add-float/2addr v5, v13

    rem-float v34, v7, v6

    add-float v5, v5, v34

    add-float/2addr v6, v5

    move/from16 v34, v7

    goto :goto_6

    :cond_7
    move/from16 v32, v5

    move/from16 v33, v6

    move v5, v7

    move/from16 v34, v5

    move v6, v8

    :goto_6
    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    move/from16 v35, v8

    sub-float v8, v2, v10

    move/from16 v36, v9

    sub-float v9, v6, v5

    invoke-virtual {v7, v10, v5, v8, v9}, Lcom/badlogic/gdx/math/Rectangle;->set(FFFF)Lcom/badlogic/gdx/math/Rectangle;

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v7, v8}, Lcom/badlogic/gdx/math/Rectangle;->contains(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v7

    if-nez v7, :cond_9

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v7, v8}, Lcom/badlogic/gdx/math/Rectangle;->overlaps(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v7

    if-eqz v7, :cond_8

    goto :goto_7

    :cond_8
    const/4 v5, 0x0

    const/16 v6, 0xd

    const/16 v7, 0xe

    const/16 v10, 0xf

    const/16 v28, 0x12

    goto :goto_8

    :cond_9
    :goto_7
    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v7

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v8

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v9

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v37

    const/16 v31, 0x0

    aput v10, v3, v31

    aput v5, v3, v27

    aput v1, v3, v26

    aput v7, v3, v25

    aput v8, v3, v24

    aput v10, v3, v23

    aput v6, v3, v22

    aput v1, v3, v21

    aput v7, v3, v20

    aput v37, v3, v19

    aput v2, v3, v18

    aput v6, v3, v17

    aput v1, v3, v16

    const/16 v6, 0xd

    aput v9, v3, v6

    const/16 v7, 0xe

    aput v37, v3, v7

    const/16 v10, 0xf

    aput v2, v3, v10

    const/16 v2, 0x10

    aput v5, v3, v2

    const/16 v5, 0x11

    aput v1, v3, v5

    const/16 v28, 0x12

    aput v9, v3, v28

    const/16 v9, 0x13

    aput v8, v3, v9

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v9

    const/16 v2, 0x14

    const/4 v5, 0x0

    invoke-interface {v8, v9, v3, v5, v2}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    :goto_8
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v2, p1

    move v10, v5

    move/from16 v5, v32

    move/from16 v6, v33

    move/from16 v7, v34

    move/from16 v8, v35

    move/from16 v9, v36

    goto/16 :goto_4

    :cond_a
    move/from16 v32, v5

    move/from16 v33, v6

    move/from16 v34, v7

    move/from16 v35, v8

    move/from16 v36, v9

    move v5, v10

    const/16 v6, 0xd

    const/16 v7, 0xe

    const/16 v10, 0xf

    const/16 v28, 0x12

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v2, p1

    move v10, v5

    move/from16 v5, v32

    move/from16 v6, v33

    move/from16 v7, v34

    goto/16 :goto_3

    :cond_b
    :goto_9
    return-void
.end method

.method public renderTileLayer(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;)V
    .locals 17

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-interface {v2}, Lcom/badlogic/gdx/graphics/g2d/Batch;->getColor()Lcom/badlogic/gdx/graphics/Color;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->getTileLayerColor(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;Lcom/badlogic/gdx/graphics/Color;)F

    move-result v2

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getWidth()I

    move-result v3

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getHeight()I

    move-result v4

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileWidth()I

    move-result v5

    int-to-float v5, v5

    iget v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v6

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileHeight()I

    move-result v6

    int-to-float v6, v6

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v6, v7

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetX()F

    move-result v7

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v8

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v8, v8, Lcom/badlogic/gdx/math/Rectangle;->x:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxX()F

    move-result v9

    const/high16 v10, 0x3f800000    # 1.0f

    sub-float/2addr v9, v10

    mul-float/2addr v8, v9

    sub-float/2addr v7, v8

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetY()F

    move-result v8

    neg-float v8, v8

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v8, v9

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->y:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxY()F

    move-result v11

    sub-float/2addr v11, v10

    mul-float/2addr v9, v11

    sub-float/2addr v8, v9

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->hexSideLength:F

    iget v10, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v9, v10

    iget-boolean v10, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerAxisX:Z

    const/high16 v11, 0x3f000000    # 0.5f

    const/high16 v12, 0x40000000    # 2.0f

    const/4 v13, 0x0

    const/4 v14, 0x1

    if-eqz v10, :cond_6

    sub-float v10, v5, v9

    div-float/2addr v10, v12

    add-float/2addr v5, v9

    div-float/2addr v5, v12

    mul-float/2addr v11, v6

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->y:F

    sub-float/2addr v9, v11

    sub-float/2addr v9, v7

    div-float/2addr v9, v6

    float-to-int v9, v9

    invoke-static {v13, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    iget-object v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v15, v12, Lcom/badlogic/gdx/math/Rectangle;->y:F

    iget v12, v12, Lcom/badlogic/gdx/math/Rectangle;->height:F

    add-float/2addr v15, v12

    add-float/2addr v15, v6

    sub-float/2addr v15, v7

    div-float/2addr v15, v6

    float-to-int v12, v15

    invoke-static {v4, v12}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget-object v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v12, v12, Lcom/badlogic/gdx/math/Rectangle;->x:F

    sub-float/2addr v12, v10

    sub-float/2addr v12, v8

    div-float/2addr v12, v5

    float-to-int v10, v12

    invoke-static {v13, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    iget-object v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v15, v12, Lcom/badlogic/gdx/math/Rectangle;->x:F

    iget v12, v12, Lcom/badlogic/gdx/math/Rectangle;->width:F

    add-float/2addr v15, v12

    add-float/2addr v15, v5

    sub-float/2addr v15, v8

    div-float/2addr v15, v5

    float-to-int v12, v15

    invoke-static {v3, v12}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-boolean v12, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    rem-int/lit8 v15, v10, 0x2

    if-nez v15, :cond_0

    move v13, v14

    :cond_0
    if-ne v12, v13, :cond_1

    add-int/lit8 v13, v10, 0x1

    goto :goto_0

    :cond_1
    move v13, v10

    :goto_0
    if-nez v15, :cond_2

    move v15, v14

    goto :goto_1

    :cond_2
    const/4 v15, 0x0

    :goto_1
    if-ne v12, v15, :cond_3

    goto :goto_2

    :cond_3
    add-int/lit8 v10, v10, 0x1

    :goto_2
    sub-int/2addr v4, v14

    :goto_3
    if-lt v4, v9, :cond_a

    move v12, v13

    :goto_4
    if-ge v12, v3, :cond_4

    invoke-virtual {v1, v12, v4}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getCell(II)Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;

    move-result-object v14

    int-to-float v15, v12

    mul-float/2addr v15, v5

    add-float/2addr v15, v7

    move/from16 v16, v9

    int-to-float v9, v4

    mul-float/2addr v9, v6

    add-float/2addr v9, v11

    add-float/2addr v9, v8

    invoke-direct {v0, v14, v15, v9, v2}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->renderCell(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;FFF)V

    add-int/lit8 v12, v12, 0x2

    move/from16 v9, v16

    goto :goto_4

    :cond_4
    move/from16 v16, v9

    move v9, v10

    :goto_5
    if-ge v9, v3, :cond_5

    invoke-virtual {v1, v9, v4}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getCell(II)Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;

    move-result-object v12

    int-to-float v14, v9

    mul-float/2addr v14, v5

    add-float/2addr v14, v7

    int-to-float v15, v4

    mul-float/2addr v15, v6

    add-float/2addr v15, v8

    invoke-direct {v0, v12, v14, v15, v2}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->renderCell(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;FFF)V

    add-int/lit8 v9, v9, 0x2

    goto :goto_5

    :cond_5
    add-int/lit8 v4, v4, -0x1

    move/from16 v9, v16

    goto :goto_3

    :cond_6
    sub-float v10, v6, v9

    div-float/2addr v10, v12

    add-float/2addr v6, v9

    div-float/2addr v6, v12

    mul-float/2addr v11, v5

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v9, v9, Lcom/badlogic/gdx/math/Rectangle;->y:F

    sub-float/2addr v9, v10

    sub-float/2addr v9, v7

    div-float/2addr v9, v6

    float-to-int v9, v9

    const/4 v10, 0x0

    invoke-static {v10, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    iget-object v10, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v12, v10, Lcom/badlogic/gdx/math/Rectangle;->y:F

    iget v10, v10, Lcom/badlogic/gdx/math/Rectangle;->height:F

    add-float/2addr v12, v10

    add-float/2addr v12, v6

    sub-float/2addr v12, v7

    div-float/2addr v12, v6

    float-to-int v10, v12

    invoke-static {v4, v10}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget-object v10, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v10, v10, Lcom/badlogic/gdx/math/Rectangle;->x:F

    sub-float/2addr v10, v11

    sub-float/2addr v10, v8

    div-float/2addr v10, v5

    float-to-int v10, v10

    const/4 v12, 0x0

    invoke-static {v12, v10}, Ljava/lang/Math;->max(II)I

    move-result v10

    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v15, v13, Lcom/badlogic/gdx/math/Rectangle;->x:F

    iget v13, v13, Lcom/badlogic/gdx/math/Rectangle;->width:F

    add-float/2addr v15, v13

    add-float/2addr v15, v5

    sub-float/2addr v15, v8

    div-float/2addr v15, v5

    float-to-int v13, v15

    invoke-static {v3, v13}, Ljava/lang/Math;->min(II)I

    move-result v3

    sub-int/2addr v4, v14

    :goto_6
    if-lt v4, v9, :cond_a

    rem-int/lit8 v13, v4, 0x2

    if-nez v13, :cond_7

    move v13, v14

    goto :goto_7

    :cond_7
    move v13, v12

    :goto_7
    iget-boolean v15, v0, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->staggerIndexEven:Z

    if-ne v13, v15, :cond_8

    move v13, v11

    goto :goto_8

    :cond_8
    const/4 v13, 0x0

    :goto_8
    move v15, v10

    :goto_9
    if-ge v15, v3, :cond_9

    invoke-virtual {v1, v15, v4}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getCell(II)Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;

    move-result-object v12

    int-to-float v14, v15

    mul-float/2addr v14, v5

    add-float/2addr v14, v13

    add-float/2addr v14, v7

    int-to-float v1, v4

    mul-float/2addr v1, v6

    add-float/2addr v1, v8

    invoke-direct {v0, v12, v14, v1, v2}, Lcom/badlogic/gdx/maps/tiled/renderers/HexagonalTiledMapRenderer;->renderCell(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;FFF)V

    add-int/lit8 v15, v15, 0x1

    move-object/from16 v1, p1

    const/4 v12, 0x0

    const/4 v14, 0x1

    goto :goto_9

    :cond_9
    add-int/lit8 v4, v4, -0x1

    move-object/from16 v1, p1

    const/4 v12, 0x0

    const/4 v14, 0x1

    goto :goto_6

    :cond_a
    return-void
.end method
