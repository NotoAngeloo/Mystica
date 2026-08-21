package me.angeloo.mystica.Utility.ShapeRenderer.Icon;

import me.angeloo.mystica.Components.MysticaGui.DrawCommand.DrawIconCommand.ConstructedIcon;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ConstructedIcons {

    private static final Map<String, ConstructedIcon> CACHE = new HashMap<>();

    public static ConstructedIcon DUELIST_FRENZY = load("MysticaPack/assets/mystica/textures/icons/assassin/duelist_frenzy.png");
    public static ConstructedIcon WICKED_CONCOCTION = load("MysticaPack/assets/mystica/textures/icons/assassin/wicked_concoction.png");
    public static ConstructedIcon FIERY_WING = load("MysticaPack/assets/mystica/textures/icons/elementalist/fiery_wing.png");
    public static ConstructedIcon CONJURING_FORCE = load("MysticaPack/assets/mystica/textures/icons/elementalist/conjuring_force.png");
    public static ConstructedIcon ENLIGHTENMENT = load("MysticaPack/assets/mystica/textures/icons/mystic/enlightenment.png");
    public static ConstructedIcon ARCANE_MISSILES = load("MysticaPack/assets/mystica/textures/icons/mystic/arcane_missiles.png");
    public static ConstructedIcon EVIL_SPIRIT = load("MysticaPack/assets/mystica/textures/icons/mystic/evil_spirit.png");
    public static ConstructedIcon SANCTITY_SHIELD = load("MysticaPack/assets/mystica/textures/icons/paladin/sanctity_shield.png");
    public static ConstructedIcon LIGHT_WELL = load("MysticaPack/assets/mystica/textures/icons/paladin/light_well.png");
    public static ConstructedIcon REPRESENTATIVE = load("MysticaPack/assets/mystica/textures/icons/paladin/representative.png");
    public static ConstructedIcon STAR_VOLLEY = load("MysticaPack/assets/mystica/textures/icons/ranger/star_volley.png");
    public static ConstructedIcon WILD_ROAR = load("MysticaPack/assets/mystica/textures/icons/ranger/wild_roar.png");
    public static ConstructedIcon ANNIHILATION = load("MysticaPack/assets/mystica/textures/icons/shadow_knight/annihilation.png");
    public static ConstructedIcon BLOOD_SHIELD = load("MysticaPack/assets/mystica/textures/icons/shadow_knight/blood_shield.png");
    public static ConstructedIcon GLADIATOR_HEART = load("MysticaPack/assets/mystica/textures/icons/warrior/gladiator_heart.png");
    public static ConstructedIcon DEATH_GAZE = load("MysticaPack/assets/mystica/textures/icons/warrior/death_gaze.png");

    public static ConstructedIcon ASSASSIN_WEAPON_COMMON = load("MysticaPack/assets/mystica/textures/item/classes/assassin/assassin_weapon_common.png");


    public static ConstructedIcon load(String path){

        return CACHE.computeIfAbsent(path, p->{


            try(InputStream in = ConstructedIcons.class.getClassLoader().getResourceAsStream(path)){

                if(in == null){
                    throw new IllegalArgumentException("Missing Icon: " + path);
                }

                BufferedImage image = ImageIO.read(in);

                return new ConstructedIcon(
                        image.getWidth(),
                        image.getHeight(),
                        image
                );

            }
            catch (IOException e){
                throw new RuntimeException("Failed to load icon: " + path, e);
            }
        });



    }
}
