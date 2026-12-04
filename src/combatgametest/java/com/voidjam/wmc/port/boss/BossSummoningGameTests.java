package com.voidjam.wmc.port.boss;
import com.voidjam.wmc.port.WMCContentPort;
import net.minecraft.gametest.framework.*;
import net.minecraftforge.gametest.*;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;
@GameTestHolder("wmc") @PrefixGameTestTemplate(false)
public final class BossSummoningGameTests {
 @GameTest(template="empty") public static void allEggsBindCorrectBoss(GameTestHelper h){
  Item[] eggs={WMCContentPort.VERGIL_SPAWN_EGG.get(),WMCContentPort.DANTE_SPAWN_EGG.get(),WMCContentPort.NERO_SPAWN_EGG.get(),WMCContentPort.LADY_SPAWN_EGG.get(),WMCContentPort.TRISH_SPAWN_EGG.get()};
  net.minecraft.world.entity.EntityType<?>[] types={com.voidjam.wmc.port.vergil.VergilEntities.VERGIL.get(),com.voidjam.wmc.port.dante.DanteEntities.DANTE.get(),com.voidjam.wmc.port.nero.NeroEntities.NERO.get(),com.voidjam.wmc.port.lady.LadyEntities.LADY.get(),com.voidjam.wmc.port.trish.TrishEntities.TRISH.get()};
  for(int i=0;i<eggs.length;i++)h.assertTrue(((SpawnEggItem)eggs[i]).getType(new ItemStack(eggs[i]))==types[i],"Correct egg type "+i);h.succeed();
 }
 @GameTest(template="empty") public static void survivalChallengeStartsAtFullHealthAndConsumesOne(GameTestHelper h){
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.getAbilities().instabuild=false;player.setHealth(20);
  Item[] invitations={WMCContentPort.VERGIL_CHALLENGE.get(),WMCContentPort.DANTE_CHALLENGE.get(),WMCContentPort.NERO_CHALLENGE.get(),WMCContentPort.LADY_CHALLENGE.get(),WMCContentPort.TRISH_CHALLENGE.get()};
  for(int i=0;i<invitations.length;i++){
   var floor=h.absolutePos(new BlockPos(2+i*3,1,2));h.getLevel().setBlockAndUpdate(floor,net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());h.getLevel().setBlockAndUpdate(floor.above(),net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());h.getLevel().setBlockAndUpdate(floor.above(2),net.minecraft.world.level.block.Blocks.AIR.defaultBlockState());player.moveTo(Vec3.atCenterOf(floor).add(0,1,3));
   var stack=new ItemStack(invitations[i],2);player.setItemInHand(InteractionHand.MAIN_HAND,stack);var context=new UseOnContext(player,InteractionHand.MAIN_HAND,new BlockHitResult(Vec3.atCenterOf(floor),Direction.UP,floor,false));
   h.assertTrue(invitations[i].useOn(context)==InteractionResult.CONSUME&&stack.getCount()==1,"Successful challenge spends exactly one "+i);
   var mobs=h.getLevel().getEntitiesOfClass(net.minecraft.world.entity.Mob.class,new net.minecraft.world.phys.AABB(floor.above()).inflate(1),m->BossProvocation.provokedBy(m,player));h.assertTrue(mobs.size()==1,"One boss spawned");var boss=mobs.get(0);h.assertTrue(boss.getTarget()==player&&boss.getHealth()==boss.getMaxHealth(),"Full HP and challenger targeted");h.assertTrue(!boss.getMainHandItem().isEmpty(),"Starting weapon equipped immediately");boss.discard();
  }h.succeed();
 }
 @GameTest(template="empty") public static void blockedSpaceDoesNotConsume(GameTestHelper h){
  var player=FakePlayerFactory.getMinecraft(h.getLevel());player.gameMode.changeGameModeForPlayer(net.minecraft.world.level.GameType.SURVIVAL);player.getAbilities().instabuild=false;player.setHealth(20);var floor=h.absolutePos(new BlockPos(2,1,2));
  for(int y=0;y<3;y++)h.getLevel().setBlockAndUpdate(floor.above(y),net.minecraft.world.level.block.Blocks.STONE.defaultBlockState());player.moveTo(Vec3.atCenterOf(floor).add(0,1,3));var stack=new ItemStack(WMCContentPort.LADY_CHALLENGE.get(),2);player.setItemInHand(InteractionHand.MAIN_HAND,stack);
  var context=new UseOnContext(player,InteractionHand.MAIN_HAND,new BlockHitResult(Vec3.atCenterOf(floor),Direction.UP,floor,false));h.assertTrue(stack.getItem().useOn(context)==InteractionResult.FAIL&&stack.getCount()==2,"Blocked placement doesn't spend invitation");h.succeed();
 }
}
