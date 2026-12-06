import os
import requests
import re
from xml.etree import ElementTree

target_version = os.environ["TARGET_VERSION"]

print(target_version)

def fabric_api_versions() -> list[str]:
    resp = requests.get("https://maven.fabricmc.net/net/fabricmc/fabric-api/fabric-api/maven-metadata.xml")
    resp.raise_for_status()
    xmltree = ElementTree.fromstring(resp.content)
    return [node.text for node in xmltree.findall("./versioning[1]/versions/version")]

def fabric_suitable_for(fapi_version: str, target_mc_version: str) -> bool:
    return fapi_version.endswith(target_mc_version)

valid_fabric_versions = [x for x in fabric_api_versions() if fabric_suitable_for(x, target_version)]
assert len(valid_fabric_versions) > 0
fabric_version = valid_fabric_versions[-1]

print(f"Using Fabric {fabric_version}")

with open("gradle.properties", "r") as f:
    gradle_props = f.read()

gradle_props = re.sub("minecraft_version=[^\n]*", "minecraft_version="+target_version, gradle_props)
gradle_props = re.sub("fabric_version=[^\n]*", "fabric_version="+fabric_version, gradle_props)

with open("gradle.properties", "w") as f:
    f.write(gradle_props)