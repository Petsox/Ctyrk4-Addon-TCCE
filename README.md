Ctyrk4 Trains Pack Addon for Traincraft
=======================================

Mod for Minecraft adding extra locomotives and other train carts using Traincraft CE mod addon API.

Screenshot
----------

![Screenshot](images/screenshot.jpg?raw=true)

Usage
-----

Requires Traincraft CE mod with support for addons / cart registering.

https://github.com/EternalBlueFlame/Traincraft-5/tree/1.7-Community-4.3

Currently, new items are available only in tab in creative mode (no crafting recipes) and for Minecraft 1.7.10.

Authors
-------

Petsox - @Petsox

tpeterka1 - @tpeterka1

HajdaM - @hajdam

And all creators of included models and skins

Discord
-------

You can contact us here, we will happily create a ticket for any questions you might have:

https://discord.gg/kfv2kpuezU

Building
--------

./gradlew build

Tuning trains in game
---------------------

Run the game with `./gradlew runClient` and press **F9** while riding or standing next to a train of this pack. The panel
changes the constants of that train right away:

* *Train* - speed, mass, bogie, coupling distance, rider position, ...
* *Render* - offset, rotation and scale of the model
* *Particles* - type and amount of smoke and cylinder steam, and the points they come from

Use the - and + buttons or the mouse wheel (shift is ten times faster, ctrl ten times finer), or click a value and type it.
Right click puts back the value from source. *Save* writes the changes into `Ctyrk4EnumTrains.java` and
`Ctyrk4RenderEnum.java`. None of this exists outside of a development environment.

Building a single train
-----------------------

To send someone a small jar with just the train they are making a skin for:

./gradlew build -Ptrain=LOCO_CD843

The jar ends up in `build/libs` with the train in its name. It has the model and textures of that train and nothing of the
others. Several trains are separated by commas, in PowerShell the whole thing needs quotes:
`"-Ptrain=LOCO_CD471,PASSENGER_CD471"`. Part of a name is enough when it fits only one train, `./gradlew listTrains`
prints all of them. `runClient` takes `-Ptrain` as well and starts faster with it.

The small jar replaces the full addon, the two cannot be installed together.

License
-------

Code is available under MIT license and is partially derived from Traincraft CE mod API code.

For license of models, see [Models.md](https://github.com/Petsox/Ctyrk4-Addon-TCCE/blob/master/Models.md)
