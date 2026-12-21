package net.qewib.mobtransformation.network;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.neoforge.event.tick.LevelTickEvent;

import java.util.List;

/**
 * Persistent world chaos. Each event edits saved blocks or permanently adds entities.
 * Events are server-side and occur every 6,000 game ticks (about three minutes).
 */
public final class ChaosEvents {
    private static final long EVENT_INTERVAL = 3_600L;
    private static final int EVENT_COUNT = 100;

    private ChaosEvents() {}

    public static void onLevelTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        if (level.dimension() != Level.OVERWORLD || level.players().isEmpty()) return;
        long time = level.getGameTime();
        if (time == 0L || time % EVENT_INTERVAL != 0L) return;
        runEvent(level, level.getRandom().nextInt(EVENT_COUNT));
    }

    private static void runEvent(ServerLevel level, int id) {
        List<ServerPlayer> players = List.copyOf(level.players());
        for (ServerPlayer player : players) {
            switch (id) {
                case 0 -> nuclearCrater(level, player);
                case 1 -> voidPit(level, player);
                case 2 -> desertification(level, player);
                case 3 -> iceAge(level, player);
                case 4 -> lavaCaldera(level, player);
                case 5 -> flood(level, player);
                case 6 -> obsidianTower(level, player);
                case 7 -> meteorImpact(level, player);
                case 8 -> permanentForest(level, player);
                case 9 -> mushroomGrove(level, player);
                case 10 -> crystalField(level, player);
                case 11 -> netherSpread(level, player);
                case 12 -> endIsland(level, player);
                case 13 -> ruins(level, player);
                case 14 -> diamondMeteor(level, player);
                case 15 -> iceSpikes(level, player);
                case 16 -> slimePlains(level, player);
                case 17 -> cactusDesert(level, player);
                case 18 -> basaltPillars(level, player);
                case 19 -> lavaRiver(level, player);
                case 20 -> zombieColony(level, player);
                case 21 -> animalColony(level, player);
                case 22 -> giantMushroom(level, player);
                case 23 -> worldWall(level, player);
                case 24 -> forestDeleted(level, player);
                case 25 -> stoneWorld(level, player);
                case 26 -> grassland(level, player);
                case 27 -> permanentLake(level, player);
                case 28 -> tntField(level, player);
                case 29 -> bedrockMonument(level, player);
                case 30 -> glowingCity(level, player);
                case 31 -> swampLand(level, player);
                case 32 -> gravelLandslide(level, player);
                case 33 -> goldMine(level, player);
                case 34 -> corruptedForest(level, player);
                case 35 -> randomTerraform(level, player);
                case 36 -> additionalEvent(level, player, 36);
                case 37 -> additionalEvent(level, player, 37);
                case 38 -> additionalEvent(level, player, 38);
                case 39 -> additionalEvent(level, player, 39);
                case 40 -> additionalEvent(level, player, 40);
                case 41 -> additionalEvent(level, player, 41);
                case 42 -> additionalEvent(level, player, 42);
                case 43 -> additionalEvent(level, player, 43);
                case 44 -> additionalEvent(level, player, 44);
                case 45 -> additionalEvent(level, player, 45);
                case 46 -> additionalEvent(level, player, 46);
                case 47 -> additionalEvent(level, player, 47);
                case 48 -> additionalEvent(level, player, 48);
                case 49 -> additionalEvent(level, player, 49);
                case 50 -> additionalEvent(level, player, 50);
                case 51 -> additionalEvent(level, player, 51);
                case 52 -> additionalEvent(level, player, 52);
                case 53 -> additionalEvent(level, player, 53);
                case 54 -> additionalEvent(level, player, 54);
                case 55 -> additionalEvent(level, player, 55);
                case 56 -> additionalEvent(level, player, 56);
                case 57 -> additionalEvent(level, player, 57);
                case 58 -> additionalEvent(level, player, 58);
                case 59 -> additionalEvent(level, player, 59);
                case 60 -> additionalEvent(level, player, 60);
                case 61 -> additionalEvent(level, player, 61);
                case 62 -> additionalEvent(level, player, 62);
                case 63 -> additionalEvent(level, player, 63);
                case 64 -> additionalEvent(level, player, 64);
                case 65 -> additionalEvent(level, player, 65);
                case 66 -> additionalEvent(level, player, 66);
                case 67 -> additionalEvent(level, player, 67);
                case 68 -> additionalEvent(level, player, 68);
                case 69 -> additionalEvent(level, player, 69);
                case 70 -> additionalEvent(level, player, 70);
                case 71 -> additionalEvent(level, player, 71);
                case 72 -> additionalEvent(level, player, 72);
                case 73 -> additionalEvent(level, player, 73);
                case 74 -> additionalEvent(level, player, 74);
                case 75 -> additionalEvent(level, player, 75);
                case 76 -> additionalEvent(level, player, 76);
                case 77 -> additionalEvent(level, player, 77);
                case 78 -> additionalEvent(level, player, 78);
                case 79 -> additionalEvent(level, player, 79);
                case 80 -> additionalEvent(level, player, 80);
                case 81 -> additionalEvent(level, player, 81);
                case 82 -> additionalEvent(level, player, 82);
                case 83 -> additionalEvent(level, player, 83);
                case 84 -> additionalEvent(level, player, 84);
                case 85 -> additionalEvent(level, player, 85);
                case 86 -> additionalEvent(level, player, 86);
                case 87 -> additionalEvent(level, player, 87);
                case 88 -> additionalEvent(level, player, 88);
                case 89 -> additionalEvent(level, player, 89);
                case 90 -> additionalEvent(level, player, 90);
                case 91 -> additionalEvent(level, player, 91);
                case 92 -> additionalEvent(level, player, 92);
                case 93 -> additionalEvent(level, player, 93);
                case 94 -> additionalEvent(level, player, 94);
                case 95 -> additionalEvent(level, player, 95);
                case 96 -> additionalEvent(level, player, 96);
                case 97 -> additionalEvent(level, player, 97);
                case 98 -> additionalEvent(level, player, 98);
                case 99 -> additionalEvent(level, player, 99);
                default -> throw new IllegalStateException("Unknown event " + id);
            }
        }
    }

    private static void nuclearCrater(ServerLevel level, ServerPlayer p) {
        int cx=p.blockPosition().getX(), cz=p.blockPosition().getZ(), base=surface(level,cx,cz);
        for(int x=-16;x<=16;x++) for(int z=-16;z<=16;z++) {
            double d=Math.sqrt(x*x+z*z);
            if(d>16) continue;
            int depth=(int)Math.max(0, 13-d*0.72);
            for(int y=0;y<=depth;y++) put(level,new BlockPos(cx+x,base-y,cz+z), Blocks.AIR);
            if(d>12.5 && d<15.5) put(level,new BlockPos(cx+x,base+1,cz+z),Blocks.GLASS);
            if(d<4) put(level,new BlockPos(cx+x,base-depth,cz+z),Blocks.OBSIDIAN);
        }
        message(p,"§4ЯДЕРНЫЙ УДАР! §cНа карте навсегда остался огромный кратер.");
        boom(level,p);
    }

    private static void voidPit(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz);
        for(int x=-10;x<=10;x++)for(int z=-10;z<=10;z++)if(x*x+z*z<=100)
            for(int dy=0;dy<24;dy++)put(l,new BlockPos(cx+x,y-dy,cz+z),Blocks.AIR);
        message(p,"§8ПРОВАЛ В БЕЗДНУ! §fЗемля под ногами исчезла навсегда.");
    }

    private static void desertification(ServerLevel l,ServerPlayer p) {
        paintSurface(l,p,Blocks.SAND,Blocks.SANDSTONE,16);
        message(p,"§6ПУСТЫНЯ РАСПОЛЗАЕТСЯ! §fЛандшафт навсегда стал песчаным.");
    }

    private static void iceAge(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-17;x<=17;x++)for(int z=-17;z<=17;z++){
            int y=surface(l,cx+x,cz+z);
            put(l,new BlockPos(cx+x,y,cz+z),Blocks.SNOW_BLOCK);
            for(int dy=1;dy<=3;dy++){
                BlockPos q=new BlockPos(cx+x,y-dy,cz+z);
                if(l.getBlockState(q).is(Blocks.WATER))put(l,q,Blocks.PACKED_ICE);
            }
        }
        message(p,"§bЛЕДНИКОВЫЙ ПЕРИОД! §fЗона навсегда покрыта снегом и льдом.");
    }

    private static void lavaCaldera(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz);
        for(int x=-12;x<=12;x++)for(int z=-12;z<=12;z++){
            double d=Math.sqrt(x*x+z*z); if(d>12)continue;
            if(d<7) { for(int dy=0;dy<5;dy++)put(l,new BlockPos(cx+x,y-dy,cz+z),Blocks.AIR); put(l,new BlockPos(cx+x,y-4,cz+z),Blocks.LAVA); }
            else put(l,new BlockPos(cx+x,y,cz+z),Blocks.MAGMA_BLOCK);
        }
        message(p,"§cЛАВА! §fЗдесь навсегда образовалась вулканическая кальдера.");
    }

    private static void flood(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        int waterline=p.blockPosition().getY()+3;
        for(int x=-13;x<=13;x++)for(int z=-13;z<=13;z++)if(x*x+z*z<=169){
            int ground=surface(l,cx+x,cz+z);
            for(int y=ground+1;y<=waterline;y++)put(l,new BlockPos(cx+x,y,cz+z),Blocks.WATER);
        }
        message(p,"§9ПОТОП! §fТерритория навсегда затоплена.");
    }

    private static void obsidianTower(ServerLevel l,ServerPlayer p) {
        int x=p.blockPosition().getX()+8,z=p.blockPosition().getZ()+8,y=surface(l,x,z)+1;
        for(int h=0;h<28;h++)for(int dx=-3;dx<=3;dx++)for(int dz=-3;dz<=3;dz++)
            if(Math.abs(dx)==3||Math.abs(dz)==3||h==0||h==27)put(l,new BlockPos(x+dx,y+h,z+dz),Blocks.OBSIDIAN);
        for(int h=1;h<27;h++)put(l,new BlockPos(x,y+h,z),Blocks.AIR);
        message(p,"§5ОБСИДИАНОВАЯ БАШНЯ! §fОна останется в мире навсегда.");
    }

    private static void meteorImpact(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX()+5,cz=p.blockPosition().getZ()-4,y=surface(l,cx,cz);
        for(int x=-8;x<=8;x++)for(int z=-8;z<=8;z++)if(x*x+z*z<64){
            int depth=(int)(7*(1-Math.sqrt(x*x+z*z)/8));
            for(int d=0;d<=depth;d++)put(l,new BlockPos(cx+x,y-d,cz+z),Blocks.AIR);
        }
        for(int x=-2;x<=2;x++)for(int z=-2;z<=2;z++)for(int h=0;h<5-Math.abs(x)-Math.abs(z);h++)
            put(l,new BlockPos(cx+x,y+h,cz+z),Blocks.MAGMA_BLOCK);
        message(p,"§6МЕТЕОРИТ! §fУдар навсегда перекроил местность.");
    }

    private static void permanentForest(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-12;x<=12;x+=4)for(int z=-12;z<=12;z+=4){
            int y=surface(l,cx+x,cz+z)+1;
            for(int h=0;h<6;h++)put(l,new BlockPos(cx+x,y+h,cz+z),Blocks.OAK_LOG);
            for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)for(int dy=3;dy<=7;dy++)
                if(Math.abs(dx)+Math.abs(dz)+(dy==7?2:0)<=5)put(l,new BlockPos(cx+x+dx,y+dy,cz+z+dz),Blocks.OAK_LEAVES);
        }
        message(p,"§2ЛЕСНОЕ НАШЕСТВИЕ! §fВокруг вырос постоянный лес.");
    }

    private static void mushroomGrove(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-13;x<=13;x++)for(int z=-13;z<=13;z++)if(x*x+z*z<=169)
            put(l,new BlockPos(cx+x,surface(l,cx+x,cz+z),cz+z),Blocks.MYCELIUM);
        giantMushroomAt(l,cx,cz,Blocks.RED_MUSHROOM_BLOCK);
        message(p,"§dГРИБНОЙ КРАЙ! §fЗемля и гигантский гриб останутся навсегда.");
    }

    private static void crystalField(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<15;i++){
            int x=cx+l.getRandom().nextInt(25)-12,z=cz+l.getRandom().nextInt(25)-12,y=surface(l,x,z)+1;
            int height=4+l.getRandom().nextInt(9);
            for(int h=0;h<height;h++)put(l,new BlockPos(x,y+h,z),h==0?Blocks.AMETHYST_BLOCK:Blocks.BUDDING_AMETHYST);
        }
        message(p,"§dКРИСТАЛЛИЧЕСКОЕ ПОЛЕ! §fКристаллы навсегда выросли из земли.");
    }

    private static void netherSpread(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-14;x<=14;x++)for(int z=-14;z<=14;z++)if(x*x+z*z<=196){
            int y=surface(l,cx+x,cz+z);
            put(l,new BlockPos(cx+x,y,cz+z),Blocks.NETHERRACK);
            if((x+z)%7==0)put(l,new BlockPos(cx+x,y+1,cz+z),Blocks.SOUL_FIRE);
        }
        message(p,"§4РАЗЛОМ НЕЗЕРА! §fПоверхность навсегда заражена Незером.");
    }

    private static void endIsland(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX()+10,cz=p.blockPosition().getZ()+10,base=surface(l,cx,cz)+2;
        for(int y=0;y<13;y++)for(int x=-9;x<=9;x++)for(int z=-9;z<=9;z++)
            if(x*x+z*z<=(9-y/2)*(9-y/2))put(l,new BlockPos(cx+x,base+y,cz+z),Blocks.END_STONE);
        for(int h=0;h<18;h++)put(l,new BlockPos(cx,base+13+h,cz),Blocks.OBSIDIAN);
        message(p,"§5ОСТРОВ КРАЯ! §fВ мире появился новый каменный остров.");
    }

    private static void ruins(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz)+1;
        for(int x=-10;x<=10;x++)for(int z=-10;z<=10;z++)if(Math.abs(x)==10||Math.abs(z)==10||((x+z)%6==0))
            for(int h=0;h<3+(Math.abs(x*z)%5);h++)put(l,new BlockPos(cx+x,y+h,cz+z),Blocks.MOSSY_COBBLESTONE);
        message(p,"§7ДРЕВНИЕ РУИНЫ! §fНа этом месте навсегда возникли развалины.");
    }

    private static void diamondMeteor(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<22;i++){
            int x=cx+l.getRandom().nextInt(17)-8,z=cz+l.getRandom().nextInt(17)-8,y=surface(l,x,z);
            put(l,new BlockPos(x,y,z),Blocks.DIAMOND_ORE);
            if(i%4==0)put(l,new BlockPos(x,y+1,z),Blocks.DIAMOND_BLOCK);
        }
        message(p,"§bАЛМАЗНЫЙ ДОЖДЬ! §fАлмазы навсегда вросли в ландшафт.");
    }

    private static void iceSpikes(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<18;i++){
            int x=cx+l.getRandom().nextInt(23)-11,z=cz+l.getRandom().nextInt(23)-11,y=surface(l,x,z)+1,h=5+l.getRandom().nextInt(15);
            for(int n=0;n<h;n++)for(int dx=-Math.max(0,2-n/5);dx<=Math.max(0,2-n/5);dx++)
                for(int dz=-Math.max(0,2-n/5);dz<=Math.max(0,2-n/5);dz++)
                    put(l,new BlockPos(x+dx,y+n,z+dz),Blocks.PACKED_ICE);
        }
        message(p,"§bЛЕДЯНЫЕ ШПИЛИ! §fЛедяной лес останется навсегда.");
    }

    private static void slimePlains(ServerLevel l,ServerPlayer p) {
        paintSurface(l,p,Blocks.SLIME_BLOCK,Blocks.SLIME_BLOCK,12);
        message(p,"§aСЛИЗНЕВЫЕ РАВНИНЫ! §fЗемля вокруг навсегда стала слизью.");
    }

    private static void cactusDesert(ServerLevel l,ServerPlayer p) {
        paintSurface(l,p,Blocks.SAND,Blocks.SANDSTONE,13);
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<28;i++){
            int x=cx+l.getRandom().nextInt(25)-12,z=cz+l.getRandom().nextInt(25)-12,y=surface(l,x,z)+1;
            for(int h=0;h<2+l.getRandom().nextInt(4);h++)put(l,new BlockPos(x,y+h,z),Blocks.CACTUS);
        }
        message(p,"§aКАКТУСОВАЯ ПУСТЫНЯ! §fПустыня и кактусы останутся.");
    }

    private static void basaltPillars(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<24;i++){
            int x=cx+l.getRandom().nextInt(25)-12,z=cz+l.getRandom().nextInt(25)-12,y=surface(l,x,z)+1,h=4+l.getRandom().nextInt(14);
            for(int n=0;n<h;n++)put(l,new BlockPos(x,y+n,z),Blocks.BASALT);
        }
        message(p,"§8БАЗАЛЬТОВЫЕ СТОЛБЫ! §fКаменные колонны останутся навсегда.");
    }

    private static void lavaRiver(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-16;x<=16;x++)for(int z=-2;z<=2;z++){
            int xx=cx+x,zz=cz+z,y=surface(l,xx,zz);
            for(int d=0;d<3;d++)put(l,new BlockPos(xx,y-d,zz),Blocks.AIR);
            put(l,new BlockPos(xx,y-2,zz),Blocks.LAVA);
            if(Math.abs(z)==2)put(l,new BlockPos(xx,y-1,zz),Blocks.MAGMA_BLOCK);
        }
        message(p,"§cЛАВОВАЯ РЕКА! §fРека лавы прорезала землю навсегда.");
    }

    private static void zombieColony(ServerLevel l,ServerPlayer p) {
        spawn(l,p,"zombie",22,18);
        message(p,"§2КОЛОНИЯ ЗОМБИ! §fМобы останутся в мире, пока их не победить.");
    }

    private static void animalColony(ServerLevel l,ServerPlayer p) {
        spawn(l,p,"sheep",24,16); spawn(l,p,"cow",12,16); spawn(l,p,"chicken",18,16);
        message(p,"§eЖИВОТНЫЙ ЗАПОВЕДНИК! §fНовые животные останутся в мире.");
    }

    private static void giantMushroom(ServerLevel l,ServerPlayer p) {
        giantMushroomAt(l,p.blockPosition().getX()+5,p.blockPosition().getZ()+5,Blocks.BROWN_MUSHROOM_BLOCK);
        message(p,"§dГИГАНТСКИЙ ГРИБ! §fОн вырос здесь навсегда.");
    }

    private static void worldWall(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz);
        for(int h=0;h<18;h++)for(int n=-15;n<=15;n++){
            put(l,new BlockPos(cx+n,y+h,cz+10),Blocks.STONE_BRICKS);
            put(l,new BlockPos(cx+10,y+h,cz+n),Blocks.STONE_BRICKS);
        }
        message(p,"§7СТЕНА МИРА! §fДве огромные стены навсегда изменили местность.");
    }

    private static void forestDeleted(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),removed=0;
        for(int x=-18;x<=18;x++)for(int z=-18;z<=18;z++)for(int y=-2;y<=24;y++){
            BlockPos q=new BlockPos(cx+x,surface(l,cx+x,cz+z)+y,cz+z);
            var b=l.getBlockState(q).getBlock();
            if(b==Blocks.OAK_LOG||b==Blocks.BIRCH_LOG||b==Blocks.SPRUCE_LOG||b==Blocks.JUNGLE_LOG||
               b==Blocks.OAK_LEAVES||b==Blocks.BIRCH_LEAVES||b==Blocks.SPRUCE_LEAVES||b==Blocks.JUNGLE_LEAVES){
                put(l,q,Blocks.AIR);removed++;
            }
        }
        message(p,"§cВЫРУБКА ЛЕСА! §fДеревья удалены навсегда. Блоков: "+removed);
    }

    private static void stoneWorld(ServerLevel l,ServerPlayer p) {
        paintSurface(l,p,Blocks.STONE,Blocks.COBBLESTONE,16);
        message(p,"§7КАМЕННЫЙ МИР! §fПоверхность навсегда стала каменной.");
    }

    private static void grassland(ServerLevel l,ServerPlayer p) {
        paintSurface(l,p,Blocks.GRASS_BLOCK,Blocks.DIRT,16);
        message(p,"§aЗЕЛЁНЫЙ ПЕРЕВОРОТ! §fТерритория навсегда покрылась травой.");
    }

    private static void permanentLake(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz);
        for(int x=-12;x<=12;x++)for(int z=-12;z<=12;z++)if(x*x+z*z<=144){
            int depth=(int)(5*(1-Math.sqrt(x*x+z*z)/12));
            for(int d=0;d<=depth;d++)put(l,new BlockPos(cx+x,y-d,cz+z),Blocks.AIR);
            put(l,new BlockPos(cx+x,y-depth,cz+z),Blocks.WATER);
        }
        message(p,"§9НОВОЕ ОЗЕРО! §fОзеро навсегда появилось на этом месте.");
    }

    private static void tntField(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-9;x<=9;x++)for(int z=-9;z<=9;z++)if((x+z)%2==0)
            put(l,new BlockPos(cx+x,surface(l,cx+x,cz+z)+1,cz+z),Blocks.TNT);
        message(p,"§cМИННОЕ ПОЛЕ! §fЗемля навсегда усеяна TNT. Осторожно!");
    }

    private static void bedrockMonument(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ(),y=surface(l,cx,cz)+1;
        for(int h=0;h<20;h++)for(int x=-2;x<=2;x++)for(int z=-2;z<=2;z++)
            if(Math.abs(x)==2||Math.abs(z)==2||h==0||h==19)put(l,new BlockPos(cx+x,y+h,cz+z),Blocks.BEDROCK);
        message(p,"§8МОНОЛИТ БЕДРОКА! §fНеразрушимый монумент возник навсегда.");
    }

    private static void glowingCity(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<9;i++){
            int x=cx+(i%3-1)*8,z=cz+(i/3-1)*8,y=surface(l,x,z)+1,h=5+l.getRandom().nextInt(9);
            for(int dy=0;dy<h;dy++)for(int dx=-2;dx<=2;dx++)for(int dz=-2;dz<=2;dz++)
                if(Math.abs(dx)==2||Math.abs(dz)==2||dy==0||dy==h-1)
                    put(l,new BlockPos(x+dx,y+dy,z+dz),Blocks.GLASS);
            put(l,new BlockPos(x,y+h,z),Blocks.GLOWSTONE);
        }
        message(p,"§eГОРОД ОГНЕЙ! §fСтеклянные башни навсегда выросли вокруг.");
    }

    private static void swampLand(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-14;x<=14;x++)for(int z=-14;z<=14;z++){
            int y=surface(l,cx+x,cz+z);
            put(l,new BlockPos(cx+x,y,cz+z),Blocks.MUD);
            if((x*x+z*z)%5==0)put(l,new BlockPos(cx+x,y+1,cz+z),Blocks.WATER);
        }
        message(p,"§2БОЛОТО! §fМестность навсегда превратилась в топь.");
    }

    private static void gravelLandslide(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-14;x<=14;x++)for(int z=-14;z<=14;z++){
            int y=surface(l,cx+x,cz+z);
            for(int h=0;h<4;h++)put(l,new BlockPos(cx+x,y+h,cz+z),Blocks.GRAVEL);
        }
        message(p,"§7КАМЕННЫЙ ОПОЛЗЕНЬ! §fВсё вокруг навсегда засыпано гравием.");
    }

    private static void goldMine(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int i=0;i<30;i++){
            int x=cx+l.getRandom().nextInt(17)-8,z=cz+l.getRandom().nextInt(17)-8,y=surface(l,x,z)-2-l.getRandom().nextInt(8);
            put(l,new BlockPos(x,y,z),Blocks.GOLD_ORE);
            if(i%5==0)put(l,new BlockPos(x,y-1,z),Blocks.RAW_GOLD_BLOCK);
        }
        message(p,"§6ЗОЛОТАЯ ЖИЛА! §fПод землёй навсегда появилась руда.");
    }

    private static void corruptedForest(ServerLevel l,ServerPlayer p) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-13;x<=13;x++)for(int z=-13;z<=13;z++){
            int y=surface(l,cx+x,cz+z);
            put(l,new BlockPos(cx+x,y,cz+z),Blocks.SOUL_SAND);
            if((x+z)%6==0)put(l,new BlockPos(cx+x,y+1,cz+z),Blocks.SOUL_FIRE);
        }
        message(p,"§5ПРОКЛЯТЫЙ ЛЕС! §fЗемля навсегда стала мёртвой.");
    }

    private static void randomTerraform(ServerLevel l,ServerPlayer p) {
        var choices=new net.minecraft.world.level.block.Block[]{Blocks.SAND,Blocks.STONE,Blocks.MOSS_BLOCK,
            Blocks.NETHERRACK,Blocks.PACKED_ICE,Blocks.MAGMA_BLOCK,Blocks.COBBLESTONE,Blocks.MUD};
        var chosen=choices[l.getRandom().nextInt(choices.length)];
        paintSurface(l,p,chosen,chosen,15);
        message(p,"§dХАОС ЛАНДШАФТА! §fЦелая область навсегда преобразована.");
    }

    /**
     * 64 additional permanent world transformations. Each ID has its own material,
     * shape, or generated structure; all edits are written directly to the saved world.
     */
    private static void additionalEvent(ServerLevel l, ServerPlayer p, int id) {
        int cx=p.blockPosition().getX(), cz=p.blockPosition().getZ();
        int y=surface(l,cx,cz);
        switch(id) {
            case 36 -> paintSurface(l,p,Blocks.CLAY,Blocks.MUD,14);
            case 37 -> paintSurface(l,p,Blocks.SNOW_BLOCK,Blocks.PACKED_ICE,15);
            case 38 -> paintSurface(l,p,Blocks.COBBLED_DEEPSLATE,Blocks.DEEPSLATE,15);
            case 39 -> paintSurface(l,p,Blocks.TERRACOTTA,Blocks.RED_SANDSTONE,14);
            case 40 -> paintSurface(l,p,Blocks.PODZOL,Blocks.DIRT,15);
            case 41 -> paintSurface(l,p,Blocks.MOSS_BLOCK,Blocks.MOSSY_COBBLESTONE,14);
            case 42 -> paintSurface(l,p,Blocks.DRIPSTONE_BLOCK,Blocks.TUFF,13);
            case 43 -> paintSurface(l,p,Blocks.BLACKSTONE,Blocks.BASALT,14);
            case 44 -> paintSurface(l,p,Blocks.PRISMARINE,Blocks.PRISMARINE_BRICKS,12);
            case 45 -> paintSurface(l,p,Blocks.BONE_BLOCK,Blocks.SOUL_SAND,13);
            case 46 -> paintSurface(l,p,Blocks.RED_SAND,Blocks.RED_SANDSTONE,15);
            case 47 -> paintSurface(l,p,Blocks.MYCELIUM,Blocks.PODZOL,15);
            case 48 -> paintSurface(l,p,Blocks.QUARTZ_BLOCK,Blocks.NETHERRACK,12);
            case 49 -> paintSurface(l,p,Blocks.COPPER_BLOCK,Blocks.RAW_COPPER_BLOCK,12);
            case 50 -> paintSurface(l,p,Blocks.IRON_BLOCK,Blocks.RAW_IRON_BLOCK,10);
            case 51 -> paintSurface(l,p,Blocks.EMERALD_BLOCK,Blocks.EMERALD_ORE,9);
            case 52 -> paintSurface(l,p,Blocks.LAPIS_BLOCK,Blocks.LAPIS_ORE,10);
            case 53 -> paintSurface(l,p,Blocks.REDSTONE_BLOCK,Blocks.REDSTONE_ORE,10);
            case 54 -> paintSurface(l,p,Blocks.COAL_BLOCK,Blocks.COAL_ORE,12);
            case 55 -> paintSurface(l,p,Blocks.DIAMOND_BLOCK,Blocks.DIAMOND_ORE,7);
            case 56 -> paintSurface(l,p,Blocks.AMETHYST_BLOCK,Blocks.CALCITE,12);
            case 57 -> paintSurface(l,p,Blocks.SPONGE,Blocks.WET_SPONGE,12);
            case 58 -> paintSurface(l,p,Blocks.HONEY_BLOCK,Blocks.HONEYCOMB_BLOCK,12);
            case 59 -> paintSurface(l,p,Blocks.SLIME_BLOCK,Blocks.MOSS_BLOCK,15);
            case 60 -> paintSurface(l,p,Blocks.PUMPKIN,Blocks.COARSE_DIRT,13);
            case 61 -> paintSurface(l,p,Blocks.MELON,Blocks.ROOTED_DIRT,13);
            case 62 -> paintSurface(l,p,Blocks.BRICKS,Blocks.MUD_BRICKS,13);
            case 63 -> paintSurface(l,p,Blocks.POLISHED_ANDESITE,Blocks.ANDESITE,14);
            case 64 -> paintSurface(l,p,Blocks.POLISHED_DIORITE,Blocks.DIORITE,14);
            case 65 -> paintSurface(l,p,Blocks.POLISHED_GRANITE,Blocks.GRANITE,14);
            case 66 -> paintSurface(l,p,Blocks.PRISMARINE_BRICKS,Blocks.DARK_PRISMARINE,12);
            case 67 -> paintSurface(l,p,Blocks.END_STONE_BRICKS,Blocks.END_STONE,14);
            case 68 -> paintSurface(l,p,Blocks.PURPUR_BLOCK,Blocks.END_STONE,12);
            case 69 -> paintSurface(l,p,Blocks.NETHER_BRICKS,Blocks.NETHERRACK,13);
            case 70 -> paintSurface(l,p,Blocks.RED_NETHER_BRICKS,Blocks.MAGMA_BLOCK,12);
            case 71 -> paintSurface(l,p,Blocks.WARPED_NYLIUM,Blocks.WARPED_WART_BLOCK,13);
            case 72 -> paintSurface(l,p,Blocks.CRIMSON_NYLIUM,Blocks.NETHER_WART_BLOCK,13);
            case 73 -> paintSurface(l,p,Blocks.DARK_OAK_LEAVES,Blocks.DARK_OAK_LOG,12);
            case 74 -> paintSurface(l,p,Blocks.CHERRY_LEAVES,Blocks.CHERRY_LOG,12);
            case 75 -> paintSurface(l,p,Blocks.MANGROVE_ROOTS,Blocks.MUD,12);
            case 76 -> paintSurface(l,p,Blocks.BAMBOO_BLOCK,Blocks.BAMBOO_MOSAIC,12);
            case 77 -> paintSurface(l,p,Blocks.OAK_PLANKS,Blocks.SPRUCE_PLANKS,13);
            case 78 -> paintSurface(l,p,Blocks.WHITE_CONCRETE,Blocks.LIGHT_GRAY_CONCRETE,13);
            case 79 -> paintSurface(l,p,Blocks.BLACK_CONCRETE,Blocks.GRAY_CONCRETE,13);
            case 80 -> paintSurface(l,p,Blocks.BLUE_ICE,Blocks.PACKED_ICE,14);
            case 81 -> paintSurface(l,p,Blocks.MAGMA_BLOCK,Blocks.BASALT,12);
            case 82 -> paintSurface(l,p,Blocks.OBSIDIAN,Blocks.CRYING_OBSIDIAN,10);
            case 83 -> paintSurface(l,p,Blocks.GLOWSTONE,Blocks.SHROOMLIGHT,10);
            case 84 -> paintSurface(l,p,Blocks.SEA_LANTERN,Blocks.PRISMARINE,10);
            case 85 -> paintSurface(l,p,Blocks.TNT,Blocks.RED_SAND,10);
            case 86 -> paintSurface(l,p,Blocks.BEDROCK,Blocks.STONE,6);
            case 87 -> paintSurface(l,p,Blocks.COBWEB,Blocks.OAK_LEAVES,12);
            case 88 -> paintSurface(l,p,Blocks.HAY_BLOCK,Blocks.WHEAT,12);
            case 89 -> paintSurface(l,p,Blocks.HAY_BLOCK,Blocks.FARMLAND,12);
            case 90 -> paintSurface(l,p,Blocks.CARVED_PUMPKIN,Blocks.PUMPKIN,12);
            case 91 -> paintSurface(l,p,Blocks.SEA_LANTERN,Blocks.WATER,10);
            case 92 -> paintSurface(l,p,Blocks.CORAL_BLOCK,Blocks.TUBE_CORAL_BLOCK,12);
            case 93 -> paintSurface(l,p,Blocks.DEAD_BRAIN_CORAL_BLOCK,Blocks.DEAD_FIRE_CORAL_BLOCK,12);
            case 94 -> paintSurface(l,p,Blocks.PACKED_MUD,Blocks.MUD_BRICKS,13);
            case 95 -> paintSurface(l,p,Blocks.ROOTED_DIRT,Blocks.HANGING_ROOTS,13);
            case 96 -> paintSurface(l,p,Blocks.SCULK,Blocks.DEEPSLATE,12);
            case 97 -> paintSurface(l,p,Blocks.SCULK_CATALYST,Blocks.SCULK,9);
            case 98 -> paintSurface(l,p,Blocks.SCULK_SHRIEKER,Blocks.SCULK,9);
            case 99 -> paintSurface(l,p,Blocks.SCULK_SENSOR,Blocks.SCULK,11);
            default -> throw new IllegalStateException("Unknown additional event " + id);
        }
        message(p,"§dМИРОВОЕ ПРЕОБРАЖЕНИЕ №"+(id+1)+"! §fЭта область изменена навсегда.");
    }

    private static void paintSurface(ServerLevel l,ServerPlayer p,net.minecraft.world.level.block.Block top,
                                     net.minecraft.world.level.block.Block under,int radius) {
        int cx=p.blockPosition().getX(),cz=p.blockPosition().getZ();
        for(int x=-radius;x<=radius;x++)for(int z=-radius;z<=radius;z++){
            int y=surface(l,cx+x,cz+z);
            put(l,new BlockPos(cx+x,y,cz+z),top);
            if(y>l.getMinY())put(l,new BlockPos(cx+x,y-1,cz+z),under);
        }
    }

    private static void giantMushroomAt(ServerLevel l,int x,int z,net.minecraft.world.level.block.Block cap) {
        int y=surface(l,x,z)+1;
        for(int h=0;h<11;h++)put(l,new BlockPos(x,y+h,z),Blocks.MUSHROOM_STEM);
        for(int dx=-4;dx<=4;dx++)for(int dz=-4;dz<=4;dz++)
            if(dx*dx+dz*dz<=18)put(l,new BlockPos(x+dx,y+10,z+dz),cap);
    }

    private static void spawn(ServerLevel l,ServerPlayer p,String id,int count,int radius) {
        EntityType<?> type=BuiltInRegistries.ENTITY_TYPE.getValue(Identifier.fromNamespaceAndPath("minecraft",id));
        if(type==null)return;
        for(int i=0;i<count;i++){
            double x=p.getX()+(l.getRandom().nextDouble()-.5)*radius*2;
            double z=p.getZ()+(l.getRandom().nextDouble()-.5)*radius*2;
            int y=l.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,BlockPos.containing(x, p.getY(), z).getX(),
                BlockPos.containing(x, p.getY(), z).getZ());
            Entity entity=type.create(l,EntitySpawnReason.EVENT);
            if(entity instanceof Mob mob){mob.snapTo(x,y,z,l.getRandom().nextFloat()*360F,0F);l.addFreshEntity(mob);}
        }
    }

    private static int surface(ServerLevel l,int x,int z) {
        return l.getHeight(Heightmap.Types.WORLD_SURFACE,x,z)-1;
    }

    private static void put(ServerLevel l,BlockPos pos,net.minecraft.world.level.block.Block block) {
        if(l.isInWorldBounds(pos))l.setBlockAndUpdate(pos,block.defaultBlockState());
    }

    private static void boom(ServerLevel l,ServerPlayer p) {
        l.sendParticles(ParticleTypes.EXPLOSION_EMITTER,p.getX(),p.getY(),p.getZ(),1,0,0,0,0);
        l.playSound(null,p.blockPosition(),BuiltInRegistries.SOUND_EVENT.getValue(
            Identifier.fromNamespaceAndPath("minecraft","entity.generic.explode")),SoundSource.BLOCKS,4F,.6F);
    }

    private static void message(ServerPlayer p,String text) {
        p.connection.send(new net.minecraft.network.protocol.game.ClientboundSystemChatPacket(Component.literal(text),true));
    }
}
