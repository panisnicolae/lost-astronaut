package PaooGame.Tiles;

import PaooGame.RefLinks;

import java.awt.*;
import java.awt.image.BufferedImage;

/*! \class public class Tile
    \brief Retine toate dalele intr-un vector si ofera posibilitatea regasirii dupa un id.
 */
public class Tile
{
    private static final int NO_TILES   = 144;
    public static Tile[] tiles          = new Tile[NO_TILES]; /*!< Vector de referinte de tipuri de dale.*/

    /// De remarcat ca urmatoarele dale sunt statice si publice. Acest lucru imi permite sa le am incarcate
    /// o singura data in memorie
    public static Tile grassTile;    /*!< Dala de tip iarba*/
    public static Tile soilTile;      /*!< Dala de tip munte/piatra*/
    public static Tile waterTile;         /*!< Dala de tip apa*/
    public static Tile treeTopTile;
    public static Tile treeBottomTile;   /*!< Dala de tip copac*/
    public static Tile mountainTile;    /*!< Dala de tip sol/pamant*/
    public static Tile bushTile;
    public static Tile layTreeTile;
    public static Tile mushroomsTile;
    public static Tile mushroomTile;
    public static Tile stoneTile;
    public static Tile soilGrass0Tile;
    public static Tile soilGrass1Tile;
    public static Tile soilGrass2Tile;
    public static Tile soilGrass3Tile;
    public static Tile soilGrass4Tile;
    public static Tile soilGrass5Tile;
    public static Tile soilGrass6Tile;
    public static Tile soilGrass7Tile;
    public static Tile soilGrass8Tile;
    public static Tile soilGrass9Tile;
    public static Tile soilGrass10Tile;
    public static Tile soilGrass11Tile;

    // Plaja
    public static Tile nisipTile1;
    public static Tile nisipTile2;
    public static Tile nisipTile3;
    public static Tile piatraCapatTile;
    public static Tile apaTile;

    public static Tile podTile00;
    public static Tile podTile01;
    public static Tile podTile02;
    public static Tile podTile03;
    public static Tile podTile10;
    public static Tile podTile11;
    public static Tile podTile12;
    public static Tile podTile13;
    public static Tile podTile20;
    public static Tile podTile21;
    public static Tile podTile22;
    public static Tile podTile23;
    public static Tile podTile04;
    public static Tile podTile14;
    public static Tile podTile24;

    public static Tile palimaTile00;
    public static Tile palimaTile01;
    public static Tile palimaTile02;
    public static Tile palimaTile03;
    public static Tile palimaTile04;

    public static Tile palimaTile10;
    public static Tile palimaTile11;
    public static Tile palimaTile12;
    public static Tile palimaTile13;
    public static Tile palimaTile14;

    public static Tile palimaTile20;
    public static Tile palimaTile21;
    public static Tile palimaTile22;
    public static Tile palimaTile23;
    public static Tile palimaTile24;
    public static Tile palimaTile30;
    public static Tile palimaTile31;
    public static Tile palimaTile32;
    public static Tile palimaTile33;
    public static Tile palimaTile34;

    public static Tile gauraTile00;
    public static Tile gauraTile01;
    public static Tile gauraTile02;
    public static Tile gauraTile03;
    public static Tile gauraTile10;
    public static Tile gauraTile11;
    public static Tile gauraTile13;
    public static Tile gauraTile20;
    public static Tile gauraTile21;
    public static Tile gauraTile22;
    public static Tile gauraTile23;
    public static Tile cocosTile;
    public static Tile doubleTile;
    public static Tile albastruTile;
    public static Tile galbenTile;
    public static Tile rozovTile;

    //pestera
    public static Tile caveFloorTile;
    public static Tile caveLeftWallTile;
    public static Tile cornerRightTop1Tile;
    public static Tile cornerRightTop2Tile;
    public static Tile cornerRightTop3Tile;
    public static Tile caveTopWall1Tile;
    public static Tile caveTopWall2Tile;
    public static Tile caveTopWall3Tile;
    public static Tile cornerRightBottomTile;
    public static Tile caveBottomWallTile;
    public static Tile cornerLeftBottomTile;
    public static Tile caveRightWall;
    public static Tile cornerLeftTop1Tile;
    public static Tile cornerLeftTop2Tile;
    public static Tile cornerLeftTop3Tile;
    public static Tile lavaTile;
    public static Tile lavaEdge1Tile;
    public static Tile lavaEdge2Tile;
    public static Tile lavaEdge3Tile;
    public static Tile lavaEdge4Tile;
    public static Tile lavaEdge5Tile;
    public static Tile lavaEdge6Tile;
    public static Tile lavaEdge7Tile;
    public static Tile lavaEdge8Tile;
    public static Tile lavaCorner1Tile;
    public static Tile lavaCorner2Tile;
    public static Tile lavaCorner3Tile;
    public static Tile lavaCorner4Tile;
    public static Tile leftWall1Tile;
    public static Tile leftWall2Tile;
    public static Tile leftWall3Tile;
    public static Tile rightWall1Tile;
    public static Tile rightWall2Tile;
    public static Tile rightWall3Tile;
    public static Tile topWall1Tile;
    public static Tile topWall2Tile;
    public static Tile caveRockTile;
    public static Tile caveTopTile;

    public static Tile piesa1Tile;
    public static Tile piesa2Tile;
    public static Tile piesa3Tile;


    public static final int TILE_WIDTH  = 48;                       /*!< Latimea unei dale.*/
    public static final int TILE_HEIGHT = 48;                       /*!< Inaltimea unei dale.*/

    protected BufferedImage img;
    protected final TileType type;
    protected final int id;                                         /*!< Id-ul unic aferent tipului de dala.*/

    /*! \fn public Tile(BufferedImage texture, int id)
        \brief Constructorul aferent clasei.

        \param image Imaginea corespunzatoare dalei.
        \param id Id-ul dalei.
     */
    public Tile(TileType type, int id) {
        this.type = type;
        this.id = id;
        this.img = type.getImage();
        tiles[id] = this;
    }

    public static void Init(){

        /// piese
        piesa1Tile = new Tile(TileType.piesa1,141);
        piesa2Tile = new Tile(TileType.piesa2,142);
        piesa3Tile = new Tile(TileType.piesa3,143);

        /// Padurea cu Alune
        grassTile        = new Tile(TileType.grass,0);
        soilTile         = new Tile(TileType.soil,1);
        waterTile        = new Tile(TileType.water,2);
        treeTopTile      = new Tile(TileType.treeTop,3);
        treeBottomTile   = new Tile(TileType.treeBottom,6);
        mountainTile     = new Tile(TileType.mountain,4);
        bushTile         = new Tile(TileType.bush,5);
        layTreeTile      = new Tile(TileType.layTree,7);
        mushroomsTile    = new Tile(TileType.mushrooms,8);
        mushroomTile     = new Tile(TileType.mushroom,9);
        stoneTile        = new Tile(TileType.stone,10);
        soilGrass0Tile   = new Tile(TileType.soilGrass0,125);
        soilGrass1Tile   = new Tile(TileType.soilGrass1,126);
        soilGrass2Tile   = new Tile(TileType.soilGrass2,127);
        soilGrass3Tile   = new Tile(TileType.soilGrass3,128);
        soilGrass4Tile   = new Tile(TileType.soilGrass4,129);
        soilGrass5Tile   = new Tile(TileType.soilGrass5,130);
        soilGrass6Tile   = new Tile(TileType.soilGrass6,131);
        soilGrass7Tile   = new Tile(TileType.soilGrass7,132);
        soilGrass8Tile   = new Tile(TileType.soilGrass8,133);
        soilGrass9Tile   = new Tile(TileType.soilGrass9,134);
        soilGrass10Tile   = new Tile(TileType.soilGrass10,135);
        soilGrass11Tile   = new Tile(TileType.soilGrass11,136);


        ///Pestera
        caveFloorTile    = new Tile(TileType.caveFloor,31);
        caveLeftWallTile = new Tile(TileType.caveLeftWall,32);
        cornerRightTop1Tile = new Tile(TileType.cornerRightTop1,33);
        cornerRightTop2Tile = new Tile(TileType.cornerRightTop2,34);
        cornerRightTop3Tile = new Tile(TileType.cornerRightTop3,35);
        caveTopWall1Tile = new Tile(TileType.caveTopWall1,36);
        caveTopWall2Tile = new Tile(TileType.caveTopWall2,37);
        caveTopWall3Tile = new Tile(TileType.caveTopWall3,38);
        cornerRightBottomTile = new Tile(TileType.cornerRightBottom,39);
        caveBottomWallTile = new Tile(TileType.caveBottomWall,40);
        cornerLeftBottomTile = new Tile(TileType.cornerLeftBottom,41);
        caveRightWall = new Tile(TileType.caveRightWall,42);
        cornerLeftTop1Tile = new Tile(TileType.cornerLeftTop1,27);
        cornerLeftTop2Tile = new Tile(TileType.cornerLeftTop2,28);
        cornerLeftTop3Tile = new Tile(TileType.cornerLeftTop3,29);
        lavaTile = new Tile(TileType.lava, 43);
        lavaEdge1Tile = new Tile(TileType.lavaEdge1, 19);
        lavaEdge2Tile = new Tile(TileType.lavaEdge2, 20);
        lavaEdge3Tile = new Tile(TileType.lavaEdge3, 21);
        lavaEdge4Tile = new Tile(TileType.lavaEdge4, 22);
        lavaEdge5Tile = new Tile(TileType.lavaEdge5, 23);
        lavaEdge6Tile = new Tile(TileType.lavaEdge6, 24);
        lavaEdge7Tile = new Tile(TileType.lavaEdge7, 25);
        lavaEdge8Tile = new Tile(TileType.lavaEdge8, 26);
        lavaCorner1Tile = new Tile(TileType.lavaCorner1, 15);
        lavaCorner2Tile = new Tile(TileType.lavaCorner2, 16);
        lavaCorner3Tile = new Tile(TileType.lavaCorner3, 17);
        lavaCorner4Tile = new Tile(TileType.lavaCorner4, 18);
        leftWall1Tile = new Tile(TileType.leftWall1, 115);
        leftWall2Tile = new Tile(TileType.leftWall2, 116);
        leftWall3Tile = new Tile(TileType.leftWall3, 117);
        rightWall1Tile = new Tile(TileType.rightWall1, 118);
        rightWall2Tile = new Tile(TileType.rightWall2, 119);
        rightWall3Tile = new Tile(TileType.rightWall3, 120);
        topWall1Tile = new Tile(TileType.topWall1, 121);
        topWall2Tile = new Tile(TileType.topWall2, 122);
        caveRockTile = new Tile(TileType.caveRock, 14);
        caveTopTile  = new Tile(TileType.caveTop,140);



/// Plaja
        nisipTile1 = new Tile(TileType.nisipWall1, 45);
        nisipTile2 = new Tile(TileType.nisipWall2, 46);
        nisipTile3 = new Tile(TileType.nisipWall3, 47);
        piatraCapatTile = new Tile(TileType.piatraCapat, 48);
        apaTile = new Tile(TileType.apa, 49);
        cocosTile  = new Tile(TileType.cocos, 80);
        doubleTile = new Tile(TileType.doubleCocos, 81);
        albastruTile = new Tile(TileType.albastru, 82);
        galbenTile = new Tile(TileType.galben, 83);
        rozovTile = new Tile(TileType.rozov, 84);

/// Pod
        podTile00 = new Tile(TileType.pod00, 50);
        podTile01 = new Tile(TileType.pod01, 51);
        podTile02 = new Tile(TileType.pod02, 52);
        podTile03 = new Tile(TileType.pod03, 53);
        podTile10 = new Tile(TileType.pod10, 54);
        podTile11 = new Tile(TileType.pod11, 55);
        podTile12 = new Tile(TileType.pod12, 56);
        podTile13 = new Tile(TileType.pod13, 57);
        podTile20 = new Tile(TileType.pod20, 58);
        podTile21 = new Tile(TileType.pod21, 59);
        podTile22 = new Tile(TileType.pod22, 60);
        podTile23 = new Tile(TileType.pod23, 61);
        podTile04 = new Tile(TileType.pod04, 74);
        podTile14 = new Tile(TileType.pod14, 75);
        podTile24 = new Tile(TileType.pod24, 76);


/// Găuri
        gauraTile00 = new Tile(TileType.gaura00, 62);
        gauraTile01 = new Tile(TileType.gaura01, 63);
        gauraTile02 = new Tile(TileType.gaura02, 64);
        gauraTile03 = new Tile(TileType.gaura03, 65);
        gauraTile10 = new Tile(TileType.gaura10, 66);
        gauraTile11 = new Tile(TileType.gaura11, 67);
// ID 68 este sărit deoarece gaura12 nu există
        gauraTile13 = new Tile(TileType.gaura13, 69);
        gauraTile20 = new Tile(TileType.gaura20, 70);
        gauraTile21 = new Tile(TileType.gaura21, 71);
        gauraTile22 = new Tile(TileType.gaura22, 72);
        gauraTile23 = new Tile(TileType.gaura23, 73);

        palimaTile00 = new Tile(TileType.palima00, 90);
        palimaTile01 = new Tile(TileType.palima01, 91);
        palimaTile02 = new Tile(TileType.palima02, 92);
        palimaTile03 = new Tile(TileType.palima03, 93);
        palimaTile04 = new Tile(TileType.palima04, 94);
        palimaTile10 = new Tile(TileType.palima10, 95);
        palimaTile11 = new Tile(TileType.palima11, 96);
        palimaTile12 = new Tile(TileType.palima12, 97);
        palimaTile13 = new Tile(TileType.palima13, 98);
        palimaTile14 = new Tile(TileType.palima14, 99);
        palimaTile20 = new Tile(TileType.palima20, 100);
        palimaTile21 = new Tile(TileType.palima21, 101);
        palimaTile22 = new Tile(TileType.palima22, 102);
        palimaTile23 = new Tile(TileType.palima23, 103);
        palimaTile24 = new Tile(TileType.palima24, 104);
        palimaTile30 = new Tile(TileType.palima30, 105);
        palimaTile31 = new Tile(TileType.palima31, 106);
        palimaTile32 = new Tile(TileType.palima32, 107);
        palimaTile33 = new Tile(TileType.palima33, 108);
        palimaTile34 = new Tile(TileType.palima34, 109);

    }
    /*! \fn public void Update()
        \brief Actualizeaza proprietatile dalei.
     */
    public void Update()
    {

    }

    public Rectangle getBounds(int x, int y) {
        return new Rectangle(
                x * TILE_WIDTH,
                y * TILE_HEIGHT,
                TILE_WIDTH,
                TILE_HEIGHT
        );
    }

    /*! \fn public void Draw(Graphics g, int x, int y)
        \brief Deseneaza in fereastra dala.

        \param g Contextul grafic in care sa se realizeze desenarea
        \param x Coordonata x in cadrul ferestrei unde sa fie desenata dala
        \param y Coordonata y in cadrul ferestrei unde sa fie desenata dala
     */
    public void Draw(Graphics g, int x, int y)
    {
        /// Desenare dala
        g.drawImage(img, (int)(x), (int)y, TILE_WIDTH, TILE_HEIGHT, null);
    }

    /*! \fn public boolean IsSolid()
        \brief Returneaza proprietatea de dala solida (supusa coliziunilor) sau nu.
     */
    public boolean IsSolid()
    {
        return type.solid;
    }

    public boolean IsDangerous()
    {
        return type.dangerous;
    }

    /*! \fn public int GetId()
        \brief Returneaza id-ul dalei.
     */
    public int GetId()
    {
        return id;
    }

}
