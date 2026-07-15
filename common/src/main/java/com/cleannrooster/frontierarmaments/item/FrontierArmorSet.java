package com.cleannrooster.frontierarmaments.item;

/// The GeckoLib armor sets extracted from the source mods, each as a fixed (model, texture) pair.
///
/// In GeckoLib 5 the armor render state carries no reference to the worn item, so per-material texture
/// selection is done by giving each material/variant its own set here (matching how the source mods
/// registered a separate item + texture per material). All four pieces of a set (helmet/chest/legs/
/// boots) share the same set — [GeoArmorRenderer][software.bernie.geckolib.renderer.GeoArmorRenderer] renders the
/// correct bones per equipment slot.
///
/// `geoKey` is the GeckoLib 5 stripped model key (file `geckolib/models/<geoKey>.geo.json`).
/// `texturePath` is relative to the `textures/` root.
public enum FrontierArmorSet {
    // Oathsworn Paladins — Templar
    TEMPLAR("oathsworn/templar", "armor/oathsworn/templar.png"),
    TEMPLAR_NETHERITE("oathsworn/templar", "armor/oathsworn/netherite_templar.png"),
    // Battlemages — Battlemage
    BATTLEMAGE("battlemage/battlemage", "armor/battlemage/battlemage.png"),
    BATTLEMAGE_NETHERITE("battlemage/battlemage", "armor/battlemage/netherite_battlemage.png"),

    // Soulwarden — Primalist (base and netherite use different models)
    PRIMALIST("soulwarden/primalist", "armor/soulwarden/primalist.png"),
    PRIMALIST_NETHERITE("soulwarden/primalist_netherite", "armor/soulwarden/primalist_netherite.png"),

    // Artificers — Artillerist / Peasant
    ARTILLERIST("artificers/artillerist", "armor/artificers/artillerist.png"),
    ARTILLERIST_NETHERITE("artificers/artillerist", "armor/artificers/artilleristnetherite.png"),
    PEASANT("artificers/peasant", "armor/artificers/peasant.png"),

    // RPG Minibosses — set pieces
    JUGGERNAUT("minibosses/juggmodel", "armor/minibosses/juggtexture.png"),
    THIEF("minibosses/thiefmodel", "armor/minibosses/thieftexture.png"),
    // NOTE: the Abberrath model (geo/abberraths_hooves.json) was never shipped upstream, so this geo
    // is missing and the set renders as missing-model until it is supplied.
    ABBERRATH("minibosses/abberraths_hooves", "armor/minibosses/abberrath.png"),

    // RPG Minibosses — unique armors (from UniqueArmorRenderer's factory methods)
    DESPOT("minibosses/kaomsheart", "armor/minibosses/kaomsheart.png"),
    FOXSHADE("minibosses/foxshade", "armor/minibosses/foxshade.png"),
    KINTSUGI("minibosses/kintsugi", "armor/minibosses/kintsugi.png"),
    SANGUINE("minibosses/sanguine", "armor/minibosses/sanguine.png"),

    SANGUINE_FIRE("minibosses/sanguine", "armor/minibosses/sanguine_red.png"),
    SANGUINE_FROST("minibosses/sanguine", "armor/minibosses/sanguine_blue.png"),
    SANGUINE_ARCANE("minibosses/sanguine", "armor/minibosses/sanguine_purple.png");

    private final String geoKey;
    private final String texturePath;

    FrontierArmorSet(String geoKey, String texturePath) {
        this.geoKey = geoKey;
        this.texturePath = texturePath;
    }

    public String geoKey() {
        return this.geoKey;
    }

    public String texturePath() {
        return this.texturePath;
    }
}
