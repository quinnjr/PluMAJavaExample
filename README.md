# PluMA Java Plugin Example

This repository demonstrates the same structure we use for the plugins cloned into the main PluMA repo.
The `HelloJava` subdirectory behaves like an individual plugin: it carries its own `SConstruct`, source, and `example/`
pipeline so it can be built and dropped into `PluMA/plugins/HelloJava`.

## Typical workflow

1. Build the Java plugin so `HelloJavaPlugin.class` exists next to `HelloJavaPlugin.java`:

   ```sh
   cd /home/joseph/PluMA/PluMAJavaExample/HelloJava
   scons
   ```

2. Copy or symlink the plugin directory into the main PluMA workspace (for example `cp -r HelloJava ../PluMA/plugins/`).

3. Run the bundled example pipeline from the PluMA root:

   ```sh
   cd /home/joseph/PluMA/PluMA
   ./pluma plugins/HelloJava/example/config.txt
   ```

The `example/config.txt` file matches the format in other plugins and tells PluMA to feed `example/HelloJavaInput.txt`
into the Java plugin, creating `HelloJavaOutput.txt` next to the configuration.
