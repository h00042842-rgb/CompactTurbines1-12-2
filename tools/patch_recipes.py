#!/usr/bin/env python3
"""Patch the two IC2 iridium recipes in a supplied CompactTurbines 1.12.2 JAR."""
import argparse
import json
import os
import tempfile
import zipfile

BLADE = {
    "type": "minecraft:crafting_shaped",
    "pattern": ["ODO", "ODO", "ODO"],
    "key": {
        "D": {"item": "ic2:misc_resource", "data": 1},
        "O": {"item": "ic2:crafting", "data": 4},
    },
    "result": {"item": "ckg:blade_iridium"},
}
ROTOR = {
    "type": "minecraft:crafting_shaped",
    "pattern": [" B ", "BDB", " B "],
    "key": {
        "B": {"item": "ckg:blade_iridium"},
        "D": {"item": "ctiridium:iridium_rod"},
    },
    "result": {"item": "ckg:rotor_iridium"},
}

def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("input_jar")
    parser.add_argument("output_jar")
    args = parser.parse_args()
    replacements = {
        "assets/ckg/recipes/blade_iridium.json": BLADE,
        "assets/ckg/recipes/rotor_iridium.json": ROTOR,
    }
    output_dir = os.path.dirname(os.path.abspath(args.output_jar))
    os.makedirs(output_dir, exist_ok=True)
    fd, temp_path = tempfile.mkstemp(suffix=".jar", dir=output_dir)
    os.close(fd)
    try:
        with zipfile.ZipFile(args.input_jar, "r") as source:
            names = set(source.namelist())
            missing = set(replacements) - names
            if missing:
                raise SystemExit("Input JAR is missing: " + ", ".join(sorted(missing)))
            with zipfile.ZipFile(temp_path, "w", zipfile.ZIP_DEFLATED) as target:
                for name in source.namelist():
                    if name in replacements:
                        data = (json.dumps(replacements[name], indent=2) + "\n").encode("utf-8")
                    else:
                        data = source.read(name)
                    target.writestr(name, data)
        with zipfile.ZipFile(temp_path, "r") as check:
            bad = check.testzip()
            if bad:
                raise SystemExit("ZIP integrity check failed at " + bad)
            for name in replacements:
                json.loads(check.read(name).decode("utf-8"))
        os.replace(temp_path, args.output_jar)
    finally:
        if os.path.exists(temp_path):
            os.remove(temp_path)

if __name__ == "__main__":
    main()
