import copy
import json
from pathlib import Path
import zipfile

ROOT = Path(__file__).resolve().parents[1]
JAR = ROOT / ".cache/farmersdelight/FarmersDelight.jar"
OUTPUT = ROOT / "src/main/resources/data/eternalwinter/worldgen"

FEATURES = [
    "patch_wild_beetroots",
    "patch_wild_cabbages",
    "patch_wild_carrots",
    "patch_wild_onions",
    "patch_wild_potatoes",
    "patch_wild_rice",
    "patch_wild_tomatoes",
    "patch_brown_mushroom_colony",
    "patch_red_mushroom_colony",
]
FLOORS = {
    "patch_wild_beetroots": "minecraft:sand",
    "patch_wild_cabbages": "minecraft:sand",
    "patch_sandy_shrub": "minecraft:sand",
    "patch_brown_mushroom_colony": "minecraft:mycelium",
    "patch_red_mushroom_colony": "minecraft:mycelium",
}


def simple_block(block):
    return {
        "feature": {
            "type": "minecraft:simple_block",
            "config": {
                "to_place": {
                    "type": "minecraft:simple_state_provider",
                    "state": {"Name": block},
                }
            },
        }
    }


def floor_feature(block):
    feature = simple_block(block)
    feature["placement"] = [{
        "type": "minecraft:block_predicate_filter",
        "predicate": {
            "type": "minecraft:all_of",
            "predicates": [
                {"type": "minecraft:replaceable", "offset": [0, 1, 0]},
                {"type": "minecraft:matching_block_tag", "tag": "minecraft:dirt"},
            ],
        },
    }]
    return feature


def shrub_configuration():
    shrub = simple_block("farmersdelight:sandy_shrub")
    shrub["placement"] = [{
        "type": "minecraft:block_predicate_filter",
        "predicate": {
            "type": "minecraft:all_of",
            "predicates": [
                {"type": "minecraft:matching_blocks", "blocks": "minecraft:air"},
                {
                    "type": "minecraft:matching_block_tag",
                    "offset": [0, -1, 0],
                    "tag": "minecraft:sand",
                },
            ],
        },
    }]
    return {
        "type": "farmersdelight:wild_crop",
        "config": {
            "floor_feature": floor_feature("minecraft:sand"),
            "primary_feature": shrub,
            "secondary_feature": copy.deepcopy(shrub),
            "tries": 64,
            "xz_spread": 6,
            "y_spread": 3,
        },
    }


def write_json(category, name, value):
    value["fabric:load_conditions"] = [{
        "condition": "fabric:all_mods_loaded",
        "values": ["farmersdelight"],
    }]
    target = OUTPUT / category / f"{name}.json"
    target.parent.mkdir(parents=True, exist_ok=True)
    target.write_text(json.dumps(value, indent=2) + "\n", encoding="utf-8")


with zipfile.ZipFile(JAR) as archive:
    for name in FEATURES:
        path = f"data/farmersdelight/worldgen/configured_feature/{name}.json"
        configured = json.loads(archive.read(path))
        if name in FLOORS:
            configured["config"]["floor_feature"] = floor_feature(FLOORS[name])
        write_json("configured_feature", name, configured)

        placed_path = f"data/farmersdelight/worldgen/placed_feature/{name}.json"
        placed = json.loads(archive.read(placed_path))
        placed["feature"] = f"eternalwinter:{name}"
        write_json("placed_feature", name, placed)

write_json("configured_feature", "patch_sandy_shrub", shrub_configuration())
write_json("placed_feature", "patch_sandy_shrub", {
    "feature": "eternalwinter:patch_sandy_shrub",
    "placement": [
        {"type": "minecraft:rarity_filter", "chance": 30},
        {"type": "minecraft:in_square"},
        {"type": "minecraft:heightmap", "heightmap": "MOTION_BLOCKING"},
        {"type": "minecraft:biome"},
        {"type": "farmersdelight:biome_tag", "tag": "minecraft:is_overworld"},
    ],
})
print("Generated 10 winter-compatible Farmer's Delight features")
