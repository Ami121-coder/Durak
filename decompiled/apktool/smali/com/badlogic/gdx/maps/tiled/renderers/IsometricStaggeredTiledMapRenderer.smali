.class public Lcom/badlogic/gdx/maps/tiled/renderers/IsometricStaggeredTiledMapRenderer;
.super Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;F)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;FLcom/badlogic/gdx/graphics/g2d/Batch;)V

    return-void
.end method

.method public constructor <init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;-><init>(Lcom/badlogic/gdx/maps/tiled/TiledMap;Lcom/badlogic/gdx/graphics/g2d/Batch;)V

    return-void
.end method


# virtual methods
.method public renderImageLayer(Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;)V
    .locals 39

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

    const-string v6, "\u0ae9"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-class v7, Ljava/lang/Integer;

    invoke-virtual {v5, v6, v7}, Lcom/badlogic/gdx/maps/MapProperties;->get(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    int-to-float v5, v5

    const/high16 v6, 0x3f000000    # 0.5f

    mul-float/2addr v5, v6

    iget v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v6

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

    sub-float/2addr v6, v5

    iget v5, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v5

    iget-object v5, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v5, v5, Lcom/badlogic/gdx/math/Rectangle;->y:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxY()F

    move-result v8

    sub-float/2addr v8, v10

    mul-float/2addr v5, v8

    sub-float/2addr v7, v5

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

    const/16 v11, 0x13

    const/16 v12, 0x12

    const/16 v13, 0x11

    const/16 v14, 0x10

    const/16 v15, 0xf

    const/16 v16, 0xe

    const/16 v17, 0xd

    const/16 v18, 0xc

    const/16 v19, 0xb

    const/16 v20, 0xa

    const/16 v21, 0x9

    const/16 v22, 0x8

    const/16 v23, 0x7

    const/16 v24, 0x6

    const/16 v25, 0x5

    const/16 v26, 0x4

    const/16 v27, 0x3

    const/16 v28, 0x2

    const/16 v29, 0x1

    const/4 v10, 0x0

    if-nez v9, :cond_2

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v9

    if-nez v9, :cond_2

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v2, v9}, Lcom/badlogic/gdx/math/Rectangle;->contains(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v2, v9}, Lcom/badlogic/gdx/math/Rectangle;->overlaps(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v2

    if-eqz v2, :cond_a

    :cond_1
    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v2

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v9

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v30

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v31

    aput v6, v3, v10

    aput v7, v3, v29

    aput v1, v3, v28

    aput v2, v3, v27

    aput v9, v3, v26

    aput v6, v3, v25

    aput v8, v3, v24

    aput v1, v3, v23

    aput v2, v3, v22

    aput v31, v3, v21

    aput v5, v3, v20

    aput v8, v3, v19

    aput v1, v3, v18

    aput v30, v3, v17

    aput v31, v3, v16

    aput v5, v3, v15

    aput v7, v3, v14

    aput v1, v3, v13

    aput v30, v3, v12

    aput v9, v3, v11

    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v2

    const/16 v4, 0x14

    invoke-interface {v1, v2, v3, v10, v4}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    goto/16 :goto_8

    :cond_2
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatX()Z

    move-result v9

    if-eqz v9, :cond_3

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

    goto :goto_0

    :cond_3
    move v9, v10

    :goto_0
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v12

    if-eqz v12, :cond_4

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

    goto :goto_1

    :cond_4
    move v12, v10

    :goto_1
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

    :goto_2
    if-gt v14, v9, :cond_a

    move v15, v10

    :goto_3
    if-gt v15, v12, :cond_9

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatX()Z

    move-result v32

    if-eqz v32, :cond_5

    add-int/lit8 v10, v14, -0x2

    int-to-float v10, v10

    iget-object v2, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v2, v2, Lcom/badlogic/gdx/math/Rectangle;->width:F

    mul-float/2addr v10, v2

    add-float/2addr v10, v11

    rem-float v33, v6, v2

    add-float v10, v10, v33

    add-float/2addr v2, v10

    goto :goto_4

    :cond_5
    move v2, v5

    move v10, v6

    :goto_4
    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapImageLayer;->isRepeatY()Z

    move-result v33

    if-eqz v33, :cond_6

    move/from16 v33, v5

    add-int/lit8 v5, v15, -0x2

    int-to-float v5, v5

    move/from16 v34, v6

    iget-object v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->imageBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v6, v6, Lcom/badlogic/gdx/math/Rectangle;->height:F

    mul-float/2addr v5, v6

    add-float/2addr v5, v13

    rem-float v35, v7, v6

    add-float v5, v5, v35

    add-float/2addr v6, v5

    move/from16 v35, v7

    goto :goto_5

    :cond_6
    move/from16 v33, v5

    move/from16 v34, v6

    move v5, v7

    move/from16 v35, v5

    move v6, v8

    :goto_5
    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    move/from16 v36, v8

    sub-float v8, v2, v10

    move/from16 v37, v9

    sub-float v9, v6, v5

    invoke-virtual {v7, v10, v5, v8, v9}, Lcom/badlogic/gdx/math/Rectangle;->set(FFFF)Lcom/badlogic/gdx/math/Rectangle;

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v7, v8}, Lcom/badlogic/gdx/math/Rectangle;->contains(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v7

    if-nez v7, :cond_8

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->repeatedImageBounds:Lcom/badlogic/gdx/math/Rectangle;

    invoke-virtual {v7, v8}, Lcom/badlogic/gdx/math/Rectangle;->overlaps(Lcom/badlogic/gdx/math/Rectangle;)Z

    move-result v7

    if-eqz v7, :cond_7

    goto :goto_6

    :cond_7
    const/16 v2, 0x14

    const/4 v5, 0x0

    const/16 v6, 0xf

    const/16 v7, 0x12

    const/16 v9, 0x13

    goto :goto_7

    :cond_8
    :goto_6
    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v7

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v8

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v9

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v38

    const/16 v32, 0x0

    aput v10, v3, v32

    aput v5, v3, v29

    aput v1, v3, v28

    aput v7, v3, v27

    aput v8, v3, v26

    aput v10, v3, v25

    aput v6, v3, v24

    aput v1, v3, v23

    aput v7, v3, v22

    aput v38, v3, v21

    aput v2, v3, v20

    aput v6, v3, v19

    aput v1, v3, v18

    aput v9, v3, v17

    aput v38, v3, v16

    const/16 v6, 0xf

    aput v2, v3, v6

    const/16 v2, 0x10

    aput v5, v3, v2

    const/16 v5, 0x11

    aput v1, v3, v5

    const/16 v7, 0x12

    aput v9, v3, v7

    const/16 v9, 0x13

    aput v8, v3, v9

    iget-object v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual {v4}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v10

    const/16 v2, 0x14

    const/4 v5, 0x0

    invoke-interface {v8, v10, v3, v5, v2}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    :goto_7
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v2, p1

    move v10, v5

    move/from16 v5, v33

    move/from16 v6, v34

    move/from16 v7, v35

    move/from16 v8, v36

    move/from16 v9, v37

    goto/16 :goto_3

    :cond_9
    move/from16 v33, v5

    move/from16 v34, v6

    move/from16 v35, v7

    move/from16 v36, v8

    move/from16 v37, v9

    move v5, v10

    const/16 v2, 0x14

    const/16 v6, 0xf

    const/16 v7, 0x12

    const/16 v9, 0x13

    add-int/lit8 v14, v14, 0x1

    move-object/from16 v2, p1

    move/from16 v5, v33

    move/from16 v6, v34

    move/from16 v7, v35

    move/from16 v9, v37

    goto/16 :goto_2

    :cond_a
    :goto_8
    return-void
.end method

.method public renderTileLayer(Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;)V
    .locals 33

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

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetX()F

    move-result v5

    iget v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v6

    iget-object v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v6, v6, Lcom/badlogic/gdx/math/Rectangle;->x:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxX()F

    move-result v7

    const/high16 v8, 0x3f800000    # 1.0f

    sub-float/2addr v7, v8

    mul-float/2addr v6, v7

    sub-float/2addr v5, v6

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getRenderOffsetY()F

    move-result v6

    neg-float v6, v6

    iget v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v6, v7

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v7, v7, Lcom/badlogic/gdx/math/Rectangle;->y:F

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/MapLayer;->getParallaxY()F

    move-result v9

    sub-float/2addr v9, v8

    mul-float/2addr v7, v9

    sub-float/2addr v6, v7

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileWidth()I

    move-result v7

    int-to-float v7, v7

    iget v8, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v7, v8

    invoke-virtual/range {p1 .. p1}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getTileHeight()I

    move-result v8

    int-to-float v8, v8

    iget v9, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v8, v9

    const/high16 v9, 0x3f000000    # 0.5f

    mul-float v10, v7, v9

    mul-float/2addr v9, v8

    iget-object v11, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v11, v11, Lcom/badlogic/gdx/math/Rectangle;->x:F

    sub-float/2addr v11, v10

    sub-float/2addr v11, v5

    div-float/2addr v11, v7

    float-to-int v11, v11

    const/4 v12, 0x0

    invoke-static {v12, v11}, Ljava/lang/Math;->max(II)I

    move-result v11

    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v14, v13, Lcom/badlogic/gdx/math/Rectangle;->x:F

    iget v13, v13, Lcom/badlogic/gdx/math/Rectangle;->width:F

    add-float/2addr v14, v13

    add-float/2addr v14, v7

    add-float/2addr v14, v10

    sub-float/2addr v14, v5

    div-float/2addr v14, v7

    float-to-int v13, v14

    invoke-static {v3, v13}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v13, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v13, v13, Lcom/badlogic/gdx/math/Rectangle;->y:F

    sub-float/2addr v13, v8

    sub-float/2addr v13, v6

    div-float/2addr v13, v8

    float-to-int v13, v13

    invoke-static {v12, v13}, Ljava/lang/Math;->max(II)I

    move-result v13

    iget-object v14, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->viewBounds:Lcom/badlogic/gdx/math/Rectangle;

    iget v15, v14, Lcom/badlogic/gdx/math/Rectangle;->y:F

    iget v14, v14, Lcom/badlogic/gdx/math/Rectangle;->height:F

    add-float/2addr v15, v14

    add-float/2addr v15, v8

    sub-float/2addr v15, v6

    div-float/2addr v15, v9

    float-to-int v8, v15

    invoke-static {v4, v8}, Ljava/lang/Math;->min(II)I

    move-result v4

    const/4 v8, 0x1

    sub-int/2addr v4, v8

    :goto_0
    if-lt v4, v13, :cond_a

    rem-int/lit8 v14, v4, 0x2

    if-ne v14, v8, :cond_0

    move v14, v10

    goto :goto_1

    :cond_0
    const/4 v14, 0x0

    :goto_1
    add-int/lit8 v15, v3, -0x1

    :goto_2
    if-lt v15, v11, :cond_9

    invoke-virtual {v1, v15, v4}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer;->getCell(II)Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;

    move-result-object v16

    if-nez v16, :cond_2

    :cond_1
    move/from16 v22, v3

    move/from16 v17, v5

    move/from16 v23, v6

    move/from16 v27, v7

    move/from16 v28, v9

    move v7, v12

    goto/16 :goto_4

    :cond_2
    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getTile()Lcom/badlogic/gdx/maps/tiled/TiledMapTile;

    move-result-object v17

    if-eqz v17, :cond_1

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipHorizontally()Z

    move-result v18

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getFlipVertically()Z

    move-result v19

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/maps/tiled/TiledMapTileLayer$Cell;->getRotation()I

    move-result v8

    invoke-interface/range {v17 .. v17}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getTextureRegion()Lcom/badlogic/gdx/graphics/g2d/TextureRegion;

    move-result-object v16

    int-to-float v12, v15

    mul-float/2addr v12, v7

    sub-float/2addr v12, v14

    invoke-interface/range {v17 .. v17}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetX()F

    move-result v22

    iget v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float v22, v22, v1

    add-float v12, v12, v22

    add-float/2addr v12, v5

    int-to-float v1, v4

    mul-float/2addr v1, v9

    invoke-interface/range {v17 .. v17}, Lcom/badlogic/gdx/maps/tiled/TiledMapTile;->getOffsetY()F

    move-result v17

    move/from16 v22, v3

    iget v3, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float v17, v17, v3

    add-float v1, v1, v17

    add-float/2addr v1, v6

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionWidth()I

    move-result v3

    int-to-float v3, v3

    move/from16 v17, v5

    iget v5, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v3, v5

    add-float/2addr v3, v12

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getRegionHeight()I

    move-result v5

    int-to-float v5, v5

    move/from16 v23, v6

    iget v6, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->unitScale:F

    mul-float/2addr v5, v6

    add-float/2addr v5, v1

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU()F

    move-result v6

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV2()F

    move-result v24

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getU2()F

    move-result v25

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getV()F

    move-result v26

    move/from16 v27, v7

    iget-object v7, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    const/16 v21, 0x0

    aput v12, v7, v21

    const/16 v20, 0x1

    aput v1, v7, v20

    move/from16 v28, v9

    const/4 v9, 0x2

    aput v2, v7, v9

    const/4 v9, 0x3

    aput v6, v7, v9

    const/16 v29, 0x4

    aput v24, v7, v29

    const/16 v30, 0x5

    aput v12, v7, v30

    const/4 v12, 0x6

    aput v5, v7, v12

    const/4 v12, 0x7

    aput v2, v7, v12

    const/16 v12, 0x8

    aput v6, v7, v12

    const/16 v30, 0x9

    aput v26, v7, v30

    const/16 v31, 0xa

    aput v3, v7, v31

    const/16 v31, 0xb

    aput v5, v7, v31

    const/16 v5, 0xc

    aput v2, v7, v5

    const/16 v5, 0xd

    aput v25, v7, v5

    const/16 v31, 0xe

    aput v26, v7, v31

    const/16 v32, 0xf

    aput v3, v7, v32

    const/16 v3, 0x10

    aput v1, v7, v3

    const/16 v1, 0x11

    aput v2, v7, v1

    const/16 v1, 0x12

    aput v25, v7, v1

    const/16 v3, 0x13

    aput v24, v7, v3

    if-eqz v18, :cond_3

    aput v25, v7, v9

    aput v6, v7, v5

    aput v25, v7, v12

    aput v6, v7, v1

    :cond_3
    if-eqz v19, :cond_4

    aput v26, v7, v29

    aput v24, v7, v31

    aput v24, v7, v30

    aput v26, v7, v3

    :cond_4
    if-eqz v8, :cond_8

    const/4 v6, 0x1

    if-eq v8, v6, :cond_7

    const/4 v6, 0x2

    if-eq v8, v6, :cond_6

    if-eq v8, v9, :cond_5

    goto :goto_3

    :cond_5
    aget v6, v7, v29

    aget v8, v7, v3

    aput v8, v7, v29

    aget v8, v7, v31

    aput v8, v7, v3

    aget v3, v7, v30

    aput v3, v7, v31

    aput v6, v7, v30

    aget v3, v7, v9

    aget v6, v7, v1

    aput v6, v7, v9

    aget v6, v7, v5

    aput v6, v7, v1

    aget v1, v7, v12

    aput v1, v7, v5

    aput v3, v7, v12

    goto :goto_3

    :cond_6
    aget v6, v7, v9

    aget v8, v7, v5

    aput v8, v7, v9

    aput v6, v7, v5

    aget v5, v7, v12

    aget v6, v7, v1

    aput v6, v7, v12

    aput v5, v7, v1

    aget v1, v7, v29

    aget v5, v7, v31

    aput v5, v7, v29

    aput v1, v7, v31

    aget v1, v7, v30

    aget v5, v7, v3

    aput v5, v7, v30

    aput v1, v7, v3

    goto :goto_3

    :cond_7
    aget v6, v7, v29

    aget v8, v7, v30

    aput v8, v7, v29

    aget v8, v7, v31

    aput v8, v7, v30

    aget v8, v7, v3

    aput v8, v7, v31

    aput v6, v7, v3

    aget v3, v7, v9

    aget v6, v7, v12

    aput v6, v7, v9

    aget v6, v7, v5

    aput v6, v7, v12

    aget v6, v7, v1

    aput v6, v7, v5

    aput v3, v7, v1

    :cond_8
    :goto_3
    iget-object v1, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->batch:Lcom/badlogic/gdx/graphics/g2d/Batch;

    invoke-virtual/range {v16 .. v16}, Lcom/badlogic/gdx/graphics/g2d/TextureRegion;->getTexture()Lcom/badlogic/gdx/graphics/Texture;

    move-result-object v3

    iget-object v5, v0, Lcom/badlogic/gdx/maps/tiled/renderers/BatchTiledMapRenderer;->vertices:[F

    const/16 v6, 0x14

    const/4 v7, 0x0

    invoke-interface {v1, v3, v5, v7, v6}, Lcom/badlogic/gdx/graphics/g2d/Batch;->draw(Lcom/badlogic/gdx/graphics/Texture;[FII)V

    :goto_4
    add-int/lit8 v15, v15, -0x1

    move-object/from16 v1, p1

    move v12, v7

    move/from16 v5, v17

    move/from16 v3, v22

    move/from16 v6, v23

    move/from16 v7, v27

    move/from16 v9, v28

    const/4 v8, 0x1

    goto/16 :goto_2

    :cond_9
    move/from16 v22, v3

    move/from16 v17, v5

    move/from16 v23, v6

    move/from16 v27, v7

    move/from16 v28, v9

    move v7, v12

    add-int/lit8 v4, v4, -0x1

    move-object/from16 v1, p1

    move/from16 v7, v27

    const/4 v8, 0x1

    goto/16 :goto_0

    :cond_a
    return-void
.end method
