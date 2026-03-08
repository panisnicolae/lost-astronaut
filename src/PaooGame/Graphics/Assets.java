package PaooGame.Graphics;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

/*! \class public class Assets
    \brief Clasa incarca fiecare element grafic necesar jocului.

    Game assets include tot ce este folosit intr-un joc: imagini, sunete, harti etc.
 */
public class Assets
{
    /// Referinte catre elementele grafice (dale) utilizate in joc.
    public static BufferedImage soil;
    public static BufferedImage grass;
    public static BufferedImage mountain;
    public static BufferedImage mushroom;
    public static BufferedImage mushrooms;
    public static BufferedImage water;
    public static BufferedImage treeTop;
    public static BufferedImage treeBottom;
    public static BufferedImage bushS;
    public static BufferedImage layTree;
    public static BufferedImage stone;
    public static BufferedImage soilGrass0;
    public static BufferedImage soilGrass1;
    public static BufferedImage soilGrass2;
    public static BufferedImage soilGrass3;
    public static BufferedImage soilGrass4;
    public static BufferedImage soilGrass5;
    public static BufferedImage soilGrass6;
    public static BufferedImage soilGrass7;
    public static BufferedImage soilGrass8;
    public static BufferedImage soilGrass9;
    public static BufferedImage soilGrass10;
    public static BufferedImage soilGrass11;



    /// pestera
    public static BufferedImage caveFloor;
    public static BufferedImage caveLeftWall;
    public static BufferedImage cornerRightTop1;
    public static BufferedImage cornerRightTop2;
    public static BufferedImage cornerRightTop3;
    public static BufferedImage caveTopWall1;
    public static BufferedImage caveTopWall2;
    public static BufferedImage caveTopWall3;
    public static BufferedImage cornerRightBottom;
    public static BufferedImage caveBottomWall;
    public static BufferedImage cornerLeftBottom;
    public static BufferedImage caveRightWall;
    public static BufferedImage cornerLeftTop1;
    public static BufferedImage cornerLeftTop2;
    public static BufferedImage cornerLeftTop3;
    public static BufferedImage lava;
    public static BufferedImage lavaEdge1;
    public static BufferedImage lavaEdge2;
    public static BufferedImage lavaEdge3;
    public static BufferedImage lavaEdge4;
    public static BufferedImage lavaEdge5;
    public static BufferedImage lavaEdge6;
    public static BufferedImage lavaEdge7;
    public static BufferedImage lavaEdge8;
    public static BufferedImage lavaCorner1;
    public static BufferedImage lavaCorner2;
    public static BufferedImage lavaCorner3;
    public static BufferedImage lavaCorner4;
    public static BufferedImage leftWall1;
    public static BufferedImage leftWall2;
    public static BufferedImage leftWall3;
    public static BufferedImage rightWall1;
    public static BufferedImage rightWall2;
    public static BufferedImage rightWall3;
    public static BufferedImage topWall1;
    public static BufferedImage topWall2;
    public static BufferedImage caveRock;
    public static BufferedImage caveTop;

    public static BufferedImage[] astronaut_walk;
    public static BufferedImage[][] crab;
    public static List<BufferedImage>[] golem;
    public static List<BufferedImage>[] gnome;
    public static List<BufferedImage>[] boss;


    /// plaja
    public static BufferedImage nisipWall1;
    public static BufferedImage nisipWall2;
    public static BufferedImage nisipWall3;
    public static BufferedImage piatraCapat;
    public static BufferedImage pod00;
    public static BufferedImage pod01;
    public static BufferedImage pod02;
    public static BufferedImage pod03;
    public static BufferedImage pod04;

    public static BufferedImage pod10;
    public static BufferedImage pod11;
    public static BufferedImage pod12;
    public static BufferedImage pod13;
    public static BufferedImage pod14;

    public static BufferedImage pod20;
    public static BufferedImage pod21;
    public static BufferedImage pod22;
    public static BufferedImage pod23;
    public static BufferedImage pod24;

    public static BufferedImage gaura00;
    public static BufferedImage gaura01;
    public static BufferedImage gaura02;
    public static BufferedImage gaura03;

    public static BufferedImage gaura10;
    public static BufferedImage gaura11;
    public static BufferedImage gaura13;

    public static BufferedImage gaura20;
    public static BufferedImage gaura21;
    public static BufferedImage gaura22;
    public static BufferedImage gaura23;

    public static BufferedImage palima00;
    public static BufferedImage palima01;
    public static BufferedImage palima02;
    public static BufferedImage palima03;
    public static BufferedImage palima04;

    public static BufferedImage palima10;
    public static BufferedImage palima11;
    public static BufferedImage palima12;
    public static BufferedImage palima13;
    public static BufferedImage palima14;

    public static BufferedImage palima20;
    public static BufferedImage palima21;
    public static BufferedImage palima22;
    public static BufferedImage palima23;
    public static BufferedImage palima24;

    public static BufferedImage palima30;
    public static BufferedImage palima31;
    public static BufferedImage palima32;
    public static BufferedImage palima33;
    public static BufferedImage palima34;

    public static BufferedImage albastru;
    public static BufferedImage galben;
    public static BufferedImage rozov;
    public static BufferedImage cocos;
    public static BufferedImage doubleCocos;


    public static BufferedImage apa;

    public static BufferedImage bullet;
    public static BufferedImage rockProjectile;
    public static BufferedImage[] explosion;

    public static BufferedImage piesa1;
    public static BufferedImage piesa2;
    public static BufferedImage piesa3;

    /*! \fn public static void Init()
        \brief Functia initializaza referintele catre elementele grafice utilizate.

        Aceasta functie poate fi rescrisa astfel incat elementele grafice incarcate/utilizate
        sa fie parametrizate. Din acest motiv referintele nu sunt finale.
     */
    public static void Init()
    {
        /// Se creaza temporar un obiect SpriteSheet initializat prin intermediul clasei ImageLoader
        SpriteSheet sheet = new SpriteSheet(ImageLoader.LoadImage("/textures/RPGNatureTileset.png"));
        SpriteSheet sheet1 = new SpriteSheet(ImageLoader.LoadImage("/textures/cosmi.png"));
        SpriteSheet sheet2 = new SpriteSheet(ImageLoader.LoadImage("/textures/caves.png"));
        SpriteSheet sheet3 = new SpriteSheet(ImageLoader.LoadImage("/textures/plaja1.png"));
        SpriteSheet sheet4 = new SpriteSheet(ImageLoader.LoadImage("/textures/plaja.PNG"));
        SpriteSheet sheet5 = new SpriteSheet(ImageLoader.LoadImage("/textures/crab.png"));
        SpriteSheet sheet6 = new SpriteSheet(ImageLoader.LoadImage("/textures/golem.png"));
        SpriteSheet bulletSheet = new SpriteSheet(ImageLoader.LoadImage("/textures/bullet.png"));
        SpriteSheet sheet7 = new SpriteSheet(ImageLoader.LoadImage("/textures/explosion.png"));
        SpriteSheet sheet8 = new SpriteSheet(ImageLoader.LoadImage("/textures/gnome.png"));
        SpriteSheet sheet9 = new SpriteSheet(ImageLoader.LoadImage("/textures/rock.png"));
        SpriteSheet sheet10 = new SpriteSheet(ImageLoader.LoadImage("/textures/nava.png"));

        /// piese
        piesa1 = sheet10.crop(4,3);
        piesa2 = sheet10.crop(3,3);
        piesa3 = sheet10.crop(4,2);

        /// Hero
        astronaut_walk = new BufferedImage[4];
        for(int i=0;i<4;i++){
            astronaut_walk[i]=sheet1.crop(i,0);
        }

        /// Crab
        crab = new BufferedImage[4][4];
        for(int i = 0; i<4; i++){
            for(int j = 0; j<4; j++){
                ///cand i = 0-asteapta,1-merge,2-moare,3-atack
                crab[i][j]=sheet5.crop(j,i);
            }
        }

        /// Golem
        golem = new List[3];
        for (int i = 0; i < 3; i++)
        {
            golem[i] = new ArrayList<>();
        }
        for(int i = 0; i<4; i++){
            golem[0].add(sheet6.cropGolem(i,0));
        }
        for(int i = 0; i<7; i++){
            golem[1].add(sheet6.cropGolem(i,4));
        }
        for(int i = 0; i<10; i++){
            golem[2].add(sheet6.cropGolem(i,7));
        }
        for (int i = 0; i < 4; i++)
        {
            golem[2].add(sheet6.cropGolem(i,8));
        }

        bullet = bulletSheet.cropBullet(10,1);

        explosion = new BufferedImage[32];
        for(int i=0;i<32;i++){
            explosion[i] = sheet7.crop(i,0);
        }

        /// Boss
        boss = new List[4];
        for (int i = 0; i < 4; i++)
        {
            boss[i] = new ArrayList<>();
        }
        for(int i = 0; i<4; i++){
            boss[0].add(sheet6.cropGolem(i,0));
        }
        for(int i = 0; i<5; i++){
            boss[1].add(sheet6.cropGolem(i,1));
        }
        for(int i = 0; i<8; i++){
            boss[2].add(sheet6.cropGolem(i,4));
        }
        for(int i = 0; i<10; i++){
            boss[3].add(sheet6.cropGolem(i,7));
        }
        for (int i = 0; i < 4; i++)
        {
            boss[3].add(sheet6.cropGolem(i,8));
        }
        /// Gnome
        gnome = new List[4];
        for (int i = 0; i < 4; i++)
            gnome[i] = new ArrayList<>();
        for(int i = 0; i < 5; i++)
            gnome[0].add(sheet8.cropGnome(i,0));
        for(int i = 0; i < 8; i++)
            gnome[1].add(sheet8.cropGnome(i,1));
        for(int i = 0; i < 7; i++)
            gnome[2].add(sheet8.cropGnome(i,2));
        for (int i = 0; i < 7; i++)
            gnome[3].add(sheet8.cropGnome(i,7));

        rockProjectile = sheet9.cropBullet(0,0);

        /// Se obtin subimaginile corespunzatoare elementelor necesare.
        grass = sheet.crop(0, 2);
        soil = sheet.crop(2, 2);
        water = sheet.crop(1, 2);
        mountain = sheet.crop(3, 2);
        stone = sheet.crop(2,1);
        mushroom = sheet.crop(3, 0);
        mushrooms = sheet.crop(3, 1);
        treeTop = sheet.crop(0, 0);
        treeBottom = sheet.crop(0, 1);
        bushS = sheet.crop(1, 1);
        layTree = sheet.crop(1,0);

        soilGrass0 = sheet.crop(0,3);
        soilGrass1 = sheet.crop(1,3);
        soilGrass2 = sheet.crop(2,3);
        soilGrass3 = sheet.crop(2,4);
        soilGrass4 = sheet.crop(2,5);
        soilGrass5 = sheet.crop(1,5);
        soilGrass6 = sheet.crop(0,5);
        soilGrass7 = sheet.crop(0,4);
        soilGrass8 = sheet.crop(3,3);
        soilGrass9 = sheet.crop(4,3);
        soilGrass10 = sheet.crop(4,4);
        soilGrass11 = sheet.crop(3,4);

        //plaja
        nisipWall1 = sheet3.crop(1,0);
        nisipWall2 = sheet3.crop(2,0);
        nisipWall3= sheet3.crop(3,0);
        piatraCapat= sheet3.crop(2,2);

        albastru = sheet4.crop(4,6);
        galben = sheet4.crop(3,6);
        rozov = sheet4.crop(7,6);
        cocos = sheet4.crop(3,7);
        doubleCocos = sheet4.crop(4,7);

        palima00 = sheet4.crop(11,3);
        palima01= sheet4.crop(12,3);
        palima02 = sheet4.crop(13,3);
        palima03 = sheet4.crop(14,3);
        palima04 = sheet4.crop(15,3);

        palima10 = sheet4.crop(11,4);
        palima11= sheet4.crop(12,4);
        palima12 = sheet4.crop(13,4);
        palima13 = sheet4.crop(14,4);
        palima14 = sheet4.crop(15,4);

        palima20 = sheet4.crop(11,5);
        palima21= sheet4.crop(12,5);
        palima22 = sheet4.crop(13,5);
        palima23 = sheet4.crop(14,5);
        palima24 = sheet4.crop(15,5);

        palima30 = sheet4.crop(11,6);
        palima31= sheet4.crop(12,6);
        palima32 = sheet4.crop(13,6);
        palima33 = sheet4.crop(14,6);
        palima34 = sheet4.crop(15,6);

        pod00 = sheet4.crop(11,0);
        pod01 = sheet4.crop(12,0);
        pod02 = sheet4.crop(13,0);
        pod03 = sheet4.crop(14,0);
        pod04 = sheet4.crop(15,0);

        pod10 = sheet4.crop(11,1);
        pod11 = sheet4.crop(12,1);
        pod12 = sheet4.crop(13,1);
        pod13 = sheet4.crop(14,1);
        pod14 = sheet4.crop(15,1);

        pod20 = sheet4.crop(11,2);
        pod21 = sheet4.crop(12,2);
        pod22 = sheet4.crop(13,2);
        pod23 = sheet4.crop(14,2);
        pod24 = sheet4.crop(15,2);

        gaura00 = sheet3.crop(8,9);
        gaura01 = sheet3.crop(9,9);
        gaura02 = sheet3.crop(10,9);
        gaura03 = sheet3.crop(11,9);

        gaura10 = sheet3.crop(8,10);
        gaura11 = sheet3.crop(9,10);
        gaura13 = sheet3.crop(11,10);

        gaura20 = sheet3.crop(8,11);
        gaura21 = sheet3.crop(9,11);
        gaura22 = sheet3.crop(10,11);
        gaura23 = sheet3.crop(11,11);

        apa =sheet.crop(1,2);




        //cave
        caveFloor = sheet2.crop(10,5);
        caveLeftWall = sheet2.crop(2,1);
        cornerRightTop1 = sheet2.crop(4,1);
        cornerRightTop2 = sheet2.crop(4,2);
        cornerRightTop3 = sheet2.crop(4,3);
        caveTopWall1 = sheet2.crop(1,2);
        caveTopWall2 = sheet2.crop(1,3);
        caveTopWall3 = sheet2.crop(1,4);
        cornerRightBottom = sheet2.crop(4,0);
        caveBottomWall = sheet2.crop(1,0);
        cornerLeftBottom = sheet2.crop(3,0);
        caveRightWall = sheet2.crop(0,1);
        cornerLeftTop1 = sheet2.crop(3,1);
        cornerLeftTop2 = sheet2.crop(3,2);
        cornerLeftTop3 = sheet2.crop(3,3);
        lava = sheet2.crop(7,5);
        lavaEdge1 = sheet2.crop(8,2);
        lavaEdge2 = sheet2.crop(9,2);
        lavaEdge3 = sheet2.crop(10,2);
        lavaEdge4 = sheet2.crop(10,3);
        lavaEdge5 = sheet2.crop(10,4);
        lavaEdge6 = sheet2.crop(9,4);
        lavaEdge7 = sheet2.crop(8,4);
        lavaEdge8 = sheet2.crop(8,3);
        lavaCorner1 = sheet2.crop(9,0);
        lavaCorner2 = sheet2.crop(10,0);
        lavaCorner3 = sheet2.crop(10,1);
        lavaCorner4 = sheet2.crop(9,1);

        leftWall1 = sheet2.crop(0,2);
        leftWall2 = sheet2.crop(0,3);
        leftWall3 = sheet2.crop(0,4);
        rightWall1 = sheet2.crop(2,2);
        rightWall2 = sheet2.crop(2,3);
        rightWall3 = sheet2.crop(2,4);
        topWall1 = sheet2.crop(0,0);
        topWall2 = sheet2.crop(2,0);
        caveRock = sheet2.crop(8,0);
        caveTop = sheet2.crop(1,1);
    }
}

