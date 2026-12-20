package net.qewib.mobtransformation.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.resources.Identifier;

/** Client-side geometric disguise models. Each form has its own silhouette. */
public final class DisguiseModel extends EntityModel<AvatarRenderState> {
    public static final net.minecraft.client.model.geom.ModelLayerLocation LAYER =
        new net.minecraft.client.model.geom.ModelLayerLocation(
            Identifier.fromNamespaceAndPath("mobtransformation", "disguise"), "main");

    private final ModelPart[] forms = new ModelPart[9];
    private static final String[] NAMES = {
        "zombie","skeleton","spider","wolf","cow","creeper","enderman","bat","warden"
    };

    public DisguiseModel(ModelPart root) {
        super(root);
        for (int i=0;i<NAMES.length;i++) forms[i]=root.getChild(NAMES[i]);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh=new MeshDefinition();
        PartDefinition root=mesh.getRoot();
        // Humanoid undead, skeleton, creeper and enderman silhouettes.
        addHumanoid(root,"zombie",8,12,4,0);
        addHumanoid(root,"skeleton",7,12,2,0);
        addSpider(root);
        addQuadruped(root,"wolf",8,6,6);
        addQuadruped(root,"cow",12,10,8);
        addHumanoid(root,"creeper",8,12,8,1);
        addHumanoid(root,"enderman",8,20,4,0);
        addBat(root);
        addHumanoid(root,"warden",14,16,12,2);
        return LayerDefinition.create(mesh,128,64);
    }

    private static void addHumanoid(PartDefinition root,String name,float width,float height,float depth,int extra) {
        PartDefinition p=root.addOrReplaceChild(name,CubeListBuilder.create(),PartPose.ZERO);
        float head = name.equals("enderman") ? 8 : width;
        float legHeight = name.equals("enderman") ? 16 : 12;
        p.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0,0)
            .addBox(-head/2, -8, -depth/2, head, 8, depth), PartPose.ZERO);
        p.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0,16)
            .addBox(-width/2, 0, -depth/2, width, height, depth), PartPose.ZERO);
        p.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0,32)
            .addBox(-2, 0, -2, 4, legHeight, 4), PartPose.offset(width/4, height, 0));
        p.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(16,32)
            .addBox(-2, 0, -2, 4, legHeight, 4), PartPose.offset(-width/4, height, 0));
        p.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(32,16)
            .addBox(-1, 0, -2, 3, height, 4), PartPose.offset(width/2, 2, 0));
        p.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(44,16)
            .addBox(-2, 0, -2, 3, height, 4), PartPose.offset(-width/2, 2, 0));
        if (extra == 1) p.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(32,0)
            .addBox(-2,-2,-2,4,4,4), PartPose.offset(0,-2,-depth/2-1));
        if (extra == 2) {
            p.addOrReplaceChild("horns", CubeListBuilder.create().texOffs(64,0)
                .addBox(-9,-5,-3,18,5,6), PartPose.ZERO);
            p.addOrReplaceChild("chest", CubeListBuilder.create().texOffs(64,16)
                .addBox(-8,3,-5,16,10,10), PartPose.ZERO);
        }
    }

    private static void addQuadruped(PartDefinition root,String name,float width,float height,float depth) {
        PartDefinition p=root.addOrReplaceChild(name,CubeListBuilder.create(),PartPose.ZERO);
        p.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,0).addBox(-width/2,-height-7,-depth/2,width,height+7,depth),PartPose.ZERO);
        p.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,24).addBox(-4,-height-13,-depth/2-5,8,8,8),PartPose.ZERO);
        for(int i=0;i<4;i++) p.addOrReplaceChild("leg"+i,CubeListBuilder.create().texOffs(32,24).addBox(-2,0,-2,4,height,4),PartPose.offset(i<2?width/3:-width/3,0,i%2==0?-depth/3:depth/3));
        if(name.equals("wolf")) p.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(48,24).addBox(-1,0,-1,2,8,2),PartPose.offset(0,-height,-depth/2));
    }

    private static void addSpider(PartDefinition root) {
        PartDefinition p=root.addOrReplaceChild("spider",CubeListBuilder.create(),PartPose.ZERO);
        p.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,0).addBox(-5,-5,-8,10,6,16),PartPose.ZERO);
        p.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,24).addBox(-4,-4,-14,8,8,6),PartPose.ZERO);
        for(int i=0;i<8;i++) p.addOrReplaceChild("leg"+i,CubeListBuilder.create().texOffs(32,0).addBox(-1,-1,-1,2,2,12),PartPose.offset(i<4?4:-4,-2,(i%4-1.5f)*3));
    }

    private static void addBat(PartDefinition root) {
        PartDefinition p=root.addOrReplaceChild("bat",CubeListBuilder.create(),PartPose.ZERO);
        p.addOrReplaceChild("body",CubeListBuilder.create().texOffs(0,0).addBox(-3,-3,-4,6,6,8),PartPose.ZERO);
        p.addOrReplaceChild("head",CubeListBuilder.create().texOffs(0,16).addBox(-3,-5,-6,6,5,5),PartPose.ZERO);
        p.addOrReplaceChild("wings",CubeListBuilder.create().texOffs(24,0).addBox(-12,-1,-1,24,1,8),PartPose.ZERO);
    }

    @Override
    public void setupAnim(AvatarRenderState state) {
        super.setupAnim(state);
        float walk = state.walkAnimationPos * 0.6662F;
        float speed = Math.min(state.walkAnimationSpeed, 1.0F);
        float headYaw = state.yRot * ((float)Math.PI / 180.0F);
        float headPitch = state.xRot * ((float)Math.PI / 180.0F);

        // Humanoid forms: head tracking and alternating arm/leg swing.
        for (String name : new String[]{"zombie", "skeleton", "creeper", "enderman", "warden"}) {
            ModelPart p = root.getChild(name);
            p.getChild("head").yRot = headYaw;
            p.getChild("head").xRot = headPitch;
            p.getChild("left_arm").xRot = (float)Math.cos(walk + Math.PI) * 2.0F * speed * 0.5F;
            p.getChild("right_arm").xRot = (float)Math.cos(walk) * 2.0F * speed * 0.5F;
            p.getChild("left_leg").xRot = (float)Math.cos(walk) * 1.4F * speed;
            p.getChild("right_leg").xRot = (float)Math.cos(walk + Math.PI) * 1.4F * speed;
        }

        // Four-legged gait for wolf and cow.
        for (String name : new String[]{"wolf", "cow"}) {
            ModelPart p = root.getChild(name);
            p.getChild("head").yRot = headYaw;
            p.getChild("head").xRot = headPitch;
            p.getChild("leg0").xRot = (float)Math.cos(walk) * 1.4F * speed;
            p.getChild("leg3").xRot = (float)Math.cos(walk) * 1.4F * speed;
            p.getChild("leg1").xRot = (float)Math.cos(walk + Math.PI) * 1.4F * speed;
            p.getChild("leg2").xRot = (float)Math.cos(walk + Math.PI) * 1.4F * speed;
        }

        ModelPart spider = root.getChild("spider");
        spider.getChild("head").yRot = headYaw;
        spider.getChild("head").xRot = headPitch;
        for (int i=0;i<8;i++) {
            ModelPart leg=spider.getChild("leg"+i);
            leg.zRot=(float)Math.cos(state.ageInTicks*0.25F + i*0.8F)*0.16F*(i<4?1:-1);
            leg.xRot=(float)Math.sin(state.ageInTicks*0.25F + i*0.8F)*0.12F;
        }
        ModelPart bat=root.getChild("bat");
        bat.getChild("head").yRot=headYaw;
        bat.getChild("head").xRot=headPitch;
        bat.getChild("wings").zRot=(float)Math.sin(state.ageInTicks*0.8F)*0.45F;
    }

    public void show(String form) {
        for(int i=0;i<NAMES.length;i++) forms[i].visible=NAMES[i].equals(form);
    }
}
