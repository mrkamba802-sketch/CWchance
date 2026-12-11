# CWchance

A Paper plugin that controls the chance for an Evoker to drop an emerald and a Totem of Undying.

## Requirements

- Paper 1.21.4 or newer
- Java 21 or newer for the plugin bytecode

Paper 26.x servers themselves require Java 25 or newer. The plugin is compiled to Java 21 bytecode, but the server must still use the Java version required by its Minecraft/Paper release.

## Installation

1. Download `CWchance.jar` from the **CWchance** artifact on the repository's GitHub Actions build.
2. Put the JAR in the server's `plugins` directory.
3. Start the server once to generate `plugins/CWchance/config.yml`.
4. Edit the chances and restart the server.

## Configuration

```yaml
drops:
  emerald:
    chance: 10.0
  totem:
    chance: 100.0
```

Both values are percentages from `0.0` to `100.0`:

- `0.0` disables the drop.
- `100.0` guarantees the drop.
- Values between them are the independent probability for each item.

The plugin replaces the vanilla Evoker totem drop with the configured totem chance. It does not change drops from other entity types.

## Build locally

Requires JDK 21 and Maven:

```shell
mvn clean package
```

The output is `target/CWchance.jar`.

## GitHub Actions

Every push to `main`, pull request, or manual workflow run builds the plugin and publishes the JAR as an artifact named **CWchance** for 30 days.
