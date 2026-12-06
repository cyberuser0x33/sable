Sable 26.3 skeleton (Fabric only, Java 25, Loom without remap)

1. Unpack over E:\CreateFly\sable (replace files). Do NOT delete src folders.
2. Files NOT needed anymore (delete or leave, they are not used):
   buildSrc/, neoforge/, .jenkins/, common/build.gradle, sable_rapier/build.gradle,
   fabric/src/main/resources/fabric.mod.json is REPLACED by the new one.
3. Move your own fabric/src/main/java + resources as they are (the new build uses them).
4. (accessWidener is disabled for now: accesstransformer.cfg will be converted next cycle)
5. Build the Companion first (its jar must exist in companion_libs, see gradle.properties).
6. Open in IntelliJ, Gradle JVM = 25, reload Gradle project, send the compile errors.
Expected at first: thousands of errors (Veil, mappings, removed classes). That is normal.
