# HelloJava

**Language:** Java
**Input:** text file
**Output:** uppercased text prefixed by `[HelloJavaPlugin] Output`

This directory is structured like the other PluMA plugins: it contains a build script (`SConstruct`), source (`HelloJavaPlugin.java`),
and an `example/` folder showing how to configure a pipeline that uses the plugin. The plugin simply reads the pipeline input file,
uppercases the contents, and writes a small banner plus the result to the output file.

### Building the plugin

You only need a JDK (`javac`) to build the class file:

```sh
cd /home/joseph/PluMA/PluMAJavaExample/HelloJava
scons
```

If `scons` is not installed, you can still run `javac -d . HelloJavaPlugin.java` manually to regenerate `HelloJavaPlugin.class`.

### Running the example

1. Copy this plugin directory into the PluMA workspace so it sits under `plugins/HelloJava`.
   ```sh
   cp -r HelloJava /home/joseph/PluMA/PluMA/plugins/
   ```
2. Build or rebuild the plugin inside the PluMA workspace (so `HelloJavaPlugin.class` is next to the source).
3. Run the pipeline example from the PluMA root:
   ```sh
   cd /home/joseph/PluMA/PluMA
   ./pluma plugins/HelloJava/example/config.txt
   ```
4. Check `plugins/HelloJava/example/HelloJavaOutput.txt` to see the uppercase result.

