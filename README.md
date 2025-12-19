# DisableVillagers

A Paper Minecraft plugin that disables villagers by preventing their spawning and removing existing ones.

## Features

- Prevents new villagers from spawning in configured worlds
- Removes all existing villagers on plugin enable in configured worlds
- Per-world configuration
- Compatible with Paper 1.21.10 (latest)

## Configuration

Edit `config.yml` in the plugin's data folder:

```yaml
worlds:
  world: true        # Disable villagers in the overworld
  world_nether: false # Allow villagers in the nether
  world_the_end: false # Allow villagers in the end
```

Set to `true` to disable villagers in that world.

## Building

To build the plugin, ensure you have Maven installed and run:

```bash
mvn clean package
```

The resulting JAR file will be in the `target/` directory.

## Installation

1. Place the JAR file in your server's `plugins/` directory.
2. Restart the server.
3. Edit `plugins/DisableVillagers/config.yml` as needed.

## License

See LICENSE file.
