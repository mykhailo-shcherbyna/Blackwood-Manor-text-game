import java.util.ArrayList;
import java.util.EnumSet;

/**
 * Represents the game world, including all locations, items, ghosts, and the player.
 * This class is responsible for initializing the game world, setting up the locations,
 * items, furniture, doors, and assigning scripts for special events in each location.
 */
public class World {

    private final ArrayList<Location> locations = new ArrayList<>();
    private final Player player = new Player();

    public ArrayList<Location> getLocations() {
        return locations;
    }

    public Player getPlayer() {
        return player;
    }

    public World() {

        // ===== Items =====
        Item pendant;
        Item crowbar;
        Item bread;
        Item cross;
        Item pill;
        Item ring;
        Item watch;
        Item holyWater;
        Item studyKey;
        Item guestRoomKey;
        Item atticBoxKey;

        // ===== Ghosts (main + illusions) =====
        Ghost basementGhost;
        Ghost stairsGhost;
        Ghost lockedRoomGhost;
        Ghost balconyGhost;

        Ghost fridgeIllusion;
        Ghost paintingIllusion;
        Ghost mirrorIllusion;
        Ghost mainDoorIllusion;
        Ghost studyIllusion;
        Ghost atticPhotoIllusion;

        // ===== Locations =====
        Location basement;
        Location basementLanding; // "Basement Door" / ground floor landing
        Location bathroom;
        Location mainHall;
        Location kitchen;
        Location guestRoom;
        Location bottomStairsFirstFloor; // bottom of stairs to first floor, near main door
        Location mainDoorArea;

        Location firstFloorLanding;
        Location hallway;
        Location study;
        Location chapel;
        Location attic;
        Location lockedBedroom; // locked room, reachable from the chapel and the study
        Location balcony;

        // =========================
        // 1. Create core locations
        // =========================
        basement = new Location(
                "Basement",
                """
                        The basement is cold and damp.
                        The air stinks of rot and rusted metal.
                        Water drips from somewhere unseen, each sound echoing through the hollow dark.
                        An old washing machine rattles to life, though the house has no power."""
        );

        basement.setScript(
                new Location.Script() {
                    @Override
                    public void execute(Game game) {
                        System.out.println("You wake up inside the basement.");
                        EncounterSystem encounterSystem = new EncounterSystem();
                        encounterSystem.checkLocationForGhost(game);
                    }
                }
        );

        basementLanding = new Location(
                "Basement landing",
                """
                        The chill air bites at your skin.
                        The floorboards creak underfoot like whispered warnings.
                        Shadows stretch long across the walls; thin, reaching, almost curious.
                        Somewhere behind you, a whisper trails from the basement: It sounds like your name."""
        );

        bathroom = new Location(
                "Bathroom",
                """
                        A sour, damp smell hangs heavily in the bathroom.
                        Cracked tiles line the floor, cold and slick beneath your feet.
                        The mirror is fogged, and your reflection seems unnervingly still, as if watching you back."""
        );

        mainHall = new Location(
                "Main hall",
                """
                        The main hall opens before you, dim and trembling under the flicker of the TV.
                        Rain lashes the window, hammering a rhythm that feels almost deliberate.
                        A large table stands near the center, flanked by two chairs and an old leather couch.
                        Every creak of the floorboards echoes like a whisper.
                        The air is thick, heavy. It feels like something is watching you."""
        );

        kitchen = new Location(
                "Kitchen",
                """
                        The Kitchen is pale and cold, a ghost of what it once was.
                        You remember sunlight, laughter, the smell of fresh bread.
                        Now, it’s gray, lifeless. Walls bleeding mildew, shadows stretching too far."""
        );

        guestRoom = new Location(
                "Guest room",
                """
                        The guest room is small and dimly lit, the curtains drawn tight.
                        Dust clings to every surface, and the air smells stale and heavy.
                        The bed is neatly made, yet something feels off, as if it hasn’t been slept in for decades.
                        The wallpaper peels in curling strips, revealing faded stains beneath."""
        );

        bottomStairsFirstFloor = new Location(
                "Bottom of stairs to first floor",
                """
                        The stairwell yawns upward, black and endless.
                        Whispers curl along the walls, as if the house itself is breathing.
                        Shadows twist unnaturally atop the stairs, and you feel eyes where no one stands."""
        );

        mainDoorArea = new Location(
                "Main door",
                "The massive wooden front door swells with the rain. The key you have doesn’t fit."
        );

        firstFloorLanding = new Location(
                "First floor landing",
                """
                        The landing is dimly lit by flickering candlelight, shadows dancing across the walls.
                        Old photographs of your grandparents stare down from their frames, their eyes seeming too knowing.
                        Among them, a photo of you as a child, taken in one of those overly formal holiday portraits,
                        the kind where the smiles never reach the eyes, hangs oddly untouched, as if it had been waiting for you to return."""
        );

        hallway = new Location(
                "Upstairs hallway",
                "A narrow corridor lined with doors: chapel, study, attic, and the locked bedroom beyond."
        );

        study = new Location(
                "Grandfather's study",
                """
                        Books sag on the old shelves, their pages yellowed and brittle; the very collection your grandfather kept with strict care.
                        The air carries a faint trace of pipe smoke, warm and comforting, though strangely out of place.
                        His massive oak desk dominates the room, its surface marked by years of careful work and quiet discipline.
                        Papers lie arranged in neat, deliberate stacks… yet one or two sit slightly out of place, as if touched by an unseen hand.
                        A soft glow flickers from the candle on the desk, struggling against the heavy shadows pooling in the corners.
                        In the corner, a leather chair faces the wall, turned away as if refusing to look at you — the same chair he never let you sit in as a child.
                        For a moment, you feel a presence behind you: steady, patient, and familiar.
                        You’re not sure if the room misses him… or if he never left."""
        );

        chapel = new Location(
                "Chapel",
                """
                        Candles flicker weakly, yet their glow remains warm and steady, as if protected by an unseen hand.
                        On the wall hangs a portrait of your grandmother.
                        Her painted eyes gentle, her soft smile radiating a quiet strength that steadies you.
                        The room feels strangely sheltered, wrapped in a reverent hush that the rest of the house refuses to offer.
                        Here, the shadows keep their distance.
                        Here, the ghosts dare not follow."""
        );

        attic = new Location(
                "Attic",
                """
                        The attic air is suffocating, thick with dust and the faint stink of old wood rotting in the heat.
                        Old trunks and broken furniture sit draped in yellowed sheets, shaped like bodies waiting to rise.
                        A single bulb dangles overhead, swaying gently though the air is still.
                        Every step you take seems too loud and answered by a faint scuttle somewhere in the dark."""
        );

        lockedBedroom = new Location(
                "Bedroom",
                """
                        The room is unnervingly quiet. The silence is so loud it presses against your ears. Not even your footsteps make a sound here.
                        Suddenly, you hear a faint creak. A rocking chair in the corner sways slightly, though no one is near. It feels… aware.
                        The faint scent of lavender and old linen lingers, a ghost of comfort from your childhood.
                        On the bedside table rests a small photo of you with your grandparents, smiling on a long-ago morning. It feels like they are here still, watching over you.
                        Something unseen seems to be observing, holding its breath, never fully revealed, yet always present.
                        Here, the past is alive, and the present watches back."""
        );

        lockedBedroom.setScript(
                new Location.Script() {
                    @Override
                    public void execute(Game game) {
                        // First visit only: the ghost attacks three times in a row.
                        Player player = game.getPlayer();
                        EncounterSystem encounterSystem = new EncounterSystem();
                        for (int i = 0; i < 3; i++) {
                            encounterSystem.checkLocationForGhost(game);
                            if (player.isDead()) return; // no further attacks once the player has died
                        }
                        System.out.println("Ghost leaves you alone.");
                    }
                }
        );

        balcony = new Location(
                "Balcony",
                """
                        The balcony opens to the outside, and for the first time since entering the house, the air feels clean.
                        Cool morning wind brushes against your face, carrying the scent of wet earth and distant trees.
                        Beyond the railing, the horizon burns with the first light of sunrise, soft gold breaking through the night.
                        Freedom is right there.
                        Below, the ground waits in shadow. Far. Unforgiving.
                        You know that if you jump, the house will not follow you.
                        But neither will you walk away untouched.
                        The light promises escape.
                        The fall promises pain.
                        All that stands between you and freedom is a leap of faith."""
        );

        balcony.setScript(
                new Location.Script() {
                    @Override
                    public void execute(Game game) {
                        // Ending: the jump costs 3 HP; the player wins if they survive it.
                        System.out.println("You jump.");
                        Player player = game.getPlayer();
                        int damage = 3;
                        player.takeDamage(damage);
                        System.out.println("You landed and took " + damage + " damage.");
                        if (player.isDead()) {
                            game.handlePlayerDeath();
                        } else {
                            game.handlePlayerWin();
                        }
                    }
                }
        );

        // =========================
        // 2. Create items
        // =========================
        // Starting item: blocks 2 damage or heals 2 HP, but has one use shared by both.
        pendant = new Item(
                "Pendant",
                """
                        A delicate necklace bearing a small green jewel, smooth and cool against the skin.
                        The stone glows faintly, not with light, but with reassurance, steady and calm.
                        Wearing it fills you with a quiet sense of safety, as though someone gentle is standing just behind you, watching over your steps.
                        In this house of shadows, the necklace feels like a reminder:
                        you were loved here.""",
                EnumSet.of(Item.Property.WEAPON, Item.Property.ACCESSORY),
                2,
                2,
                0,
                1,
                false
        );

        crowbar = new Item(
                "Crowbar",
                """
                        A rusty crowbar, its metal pitted and cold to the touch.
                        It won’t harm a ghost, but it feels solid, dependable.
                        It can be helpful to open stuck doors or breaking things.""",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                0,
                false
        );

        bread = new Item(
                "Loaf of bread",
                """
                        A stale loaf of bread, left untouched for over a week.
                        The crust is hard, the inside dry — but it’s still edible.
                        Your grandfather bought it not long ago.
                        He never got the chance to eat it.""",
                EnumSet.of(Item.Property.CONSUMABLE),
                2,
                0,
                0,
                1,
                false
        );

        cross = new Item(
                "Inverted cross",
                """
                        A wooden cross hangs on the wall, etched with gentle floral carvings that your grandfather made long ago.
                        Even in this haunted house, the cross gives off a soft, steady warmth. A small memory of kindness that refuses to fade.
                        But when you touch it, the wood gives a slight shiver and it begins to turn, slowly,
                        as if something unseen is trying to twist it upside down, weakening the light it carries.""",
                EnumSet.of(Item.Property.WEAPON),
                0,
                3,
                0,
                1,
                false
        );

        pill = new Item(
                "Anti-illusion pill",
                """
                        A small white pill sealed in a worn blister pack.
                        The label reads: Anti-Hallucination Medication.
                        Your grandfather took one every day. You never understood why. He never seemed ill, never confused.
                        Now, in this house, the meaning feels heavier.
                        Perhaps the pill wasn’t treating a sickness, but holding something back.""",
                EnumSet.of(Item.Property.CONSUMABLE),
                0,
                0,
                3,
                1,
                false
        );

        ring = new Item(
                "Shabby ring",
                """
                        A heavy ring of darkened silver, its surface worn smooth by generations of hands.
                        A small cross is carved into the face, set with a dull red stone that catches the light like a watching eye.
                        As a child, you wanted this ring more than anything.
                        Now it is yours and it feels like an apology that came too late.
                        This was all your grandfather left you. Not the house. Not the land. Not the life he controlled so carefully.
                        Just this ring. Cold, unyielding, impossible to ignore.
                        The red stone seems to weigh on your finger, a reminder of rules, expectations, and love that was never spoken out loud.
                        It doesn’t comfort you.
                        It judges.""",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                0,
                false
        );

        watch = new Item(
                "Grandfather's watch",
                """
                        An antique pocket watch of polished gold, surprisingly heavy in your palm.
                        The surface is worn smooth, as if it has been opened and closed too many times to count.
                        It once belonged to your grandfather’s closest friend, a man who never came back from the war.
                        He gave it to your grandfather before he died, pressed into his hand like a final promise.
                        Your grandfather never spoke about it.
                        But whenever he looked at the watch, his eyes would cloud with something that felt like guilt, or grief. He refused to name it.
                        You always sensed he kept it not for its value, but as punishment.
                        A reminder to remember, and never forgive himself for surviving.""",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                1,
                false
        );

        holyWater = new Item(
                "Holy water",
                """
                        A small glass vial filled with clear holy water, its surface catching the light with an almost reverent stillness.
                        When you touch it, a gentle warmth spreads through your palm, not heat, but presence, as if something ancient and watchful stirs within.
                        The house seems to recoil from it slightly, the air growing calmer around the vial, as though its quiet power pushes back against the darkness.""",
                EnumSet.of(Item.Property.WEAPON, Item.Property.CONSUMABLE),
                0,
                0,
                0,
                1,
                true
        );

        studyKey = new Item(
                "Study key",
                "The key you arrived with. It opens your grandfather's study.",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                0,
                false
        );

        guestRoomKey = new Item(
                "Guest room key",
                "A small brass key found in the guest room. It unlocks the attic box.",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                0,
                false
        );

        // Keys must stay permanent (0 uses) and non-weapon/non-healing,
        // otherwise blocking or healing with them would use them up.
        atticBoxKey = new Item(
                "Attic box key",
                "A slightly rusted key from the attic box. It opens the locked bedroom.",
                EnumSet.of(Item.Property.ACCESSORY),
                0,
                0,
                0,
                0,
                false
        );

        // =========================
        // 3. Create ghosts
        // =========================
        basementGhost = new Ghost(
                "Basement ghost",
                "A freezing shadow lunges from the darkness as you wake on the cold floor.",
                Ghost.Type.GHOST,
                4
        );

        stairsGhost = new Ghost(
                "Stairs ghost",
                "A heavy presence presses on your chest as you climb the stairs.",
                Ghost.Type.GHOST,
                4
        );

        lockedRoomGhost = new Ghost(
                "Locked bedroom ghost",
                "Something ragged and furious tears itself out of the shadows of the locked bedroom.",
                Ghost.Type.GHOST,
                4
        );

        balconyGhost = new Ghost(
                "Balcony ghost",
                "On the balcony, the main ghost stands silently, watching the night beyond the railing.",
                Ghost.Type.GHOST,
                4
        );

        // Illusions (triggered by inspecting furniture)
        fridgeIllusion = new Ghost(
                "Fridge illusion",
                """
                        You open the fridge and your eyes fall on a severed head, your grandmother’s.
                        Blood drips slowly from it. Panic grips you and you slam the door shut.
                        When you dare to open it again, the fridge is empty, but the stench of rotten meat fills your nostrils, lingering and suffocating.""",
                Ghost.Type.ILLUSION,
                2
        );

        paintingIllusion = new Ghost(
                "Painting illusion",
                """
                        You blink.
                        A figure now stands behind the bedroom window in the painting.
                        Still. Watching you. It turns and walks out of view.
                        A soft thump echoes from above. Footsteps. The second floor.
                        Your eyes return to the painting.
                        The figure is back. This time behind the living room window. It moves again, disappearing.
                        The footsteps sound closer now. Behind you. You turn. Nothing.
                        When you look back at the painting, the figure is there, no face, pressed close behind the glass.
                        It lunges forward, screeching.
                        You cry out, eyes shut, arms raised.
                        Silence...
                        When you open your eyes, the painting is unchanged.
                        The manor. The sunset. Empty windows.
                        Cold sweat clings to your skin.""",
                Ghost.Type.ILLUSION,
                2
        );

        mirrorIllusion = new Ghost(
                "Mirror illusion",
                """
                        Your reflection moves independently, tilting its head as if studying you.
                        Its eyes darken, and a faint, mocking grin stretches across its face.
                        For a fleeting moment, you swear it’s alive, daring you to blink.""",
                Ghost.Type.ILLUSION,
                2
        );

        mainDoorIllusion = new Ghost(
                "Main door illusion",
                "You see the front door wide open, daylight pouring in, then the vision shatters.",
                Ghost.Type.ILLUSION,
                2
        );

        studyIllusion = new Ghost(
                "Study desk illusion",
                """
                        You suddenly feel a presence behind you. When you turn, it’s your grandfather. Sadness washes over his face, then anger.
                        He murmurs: “Why did you come back? You shouldn’t have come back.”
                        As you focus, he suddenly shouts it:
                        “You shouldn’t have come back!”
                        You flinch, closing your eyes. When you open them again, he is gone.""",
                Ghost.Type.ILLUSION,
                2
        );

        atticPhotoIllusion = new Ghost(
                "Attic photo illusion",
                """
                        You see family photos from holidays spent at your grandparents’ house.
                        In every picture, a shadowy, unrecognizable figure stands at the bedroom window, watching.
                        A chilling realization hits: the house has always been haunted. Perhaps this ghost played a role in your grandparents’ deaths.""",
                Ghost.Type.ILLUSION,
                2
        );

        // Attach main ghosts to locations.
        // A ghost only attacks when a location script calls EncounterSystem. Only the basement
        // and the locked bedroom have such a script, so the stairs and balcony ghosts never attack.
        basement.setGhost(basementGhost);
        bottomStairsFirstFloor.setGhost(stairsGhost);
        lockedBedroom.setGhost(lockedRoomGhost);
        balcony.setGhost(balconyGhost);

        // =========================
        // 4. Create furniture and attach items/illusions
        // =========================
        // Crowbar lies on the basement floor; the pendant starts in the player's inventory.
        basement.addItem(crowbar);

        // Main hall TV, table, window
        Furniture mainHallTv = new Furniture(
                "TV",
                """
                An old TV set, static flickering across its cracked screen.
                Sometimes, the static resolves into a fleeting image, almost like a memory."""
        );

        Furniture mainHallTable = new Furniture(
                "Table and couch",
                "A scarred table and sagging couch. They creak as if they remember too much."
        );

        // Main hall window (the story's "Examine window" action)
        Furniture mainHallWindow = new Furniture(
                "Window",
                "A large window beaten by rain. Shadows dance in the storm outside."
        );

        mainHall.addFurniture(mainHallTv);
        mainHall.addFurniture(mainHallTable);
        mainHall.addFurniture(mainHallWindow);

        // Main door furniture with illusion
        Furniture mainDoorFurniture = new Furniture(
                "Main door",
                "A massive wooden door swollen by the rain. The key you have doesn't fit."
        );
        mainDoorFurniture.setIllusion(mainDoorIllusion);
        mainDoorArea.addFurniture(mainDoorFurniture);

        // Kitchen furniture
        Furniture kitchenCounter = new Furniture(
                "Kitchen counter",
                "A worn kitchen counter. A lonely loaf of bread rests on it."
        );
        kitchenCounter.addItem(bread);

        Furniture kitchenWallCross = new Furniture(
                "Inverted cross",
                "An inverted cross hangs crooked on the kitchen wall."
        );
        kitchenWallCross.addItem(cross);

        Furniture kitchenFridge = new Furniture(
                "Fridge",
                "An old fridge hums faintly, as if something stirs inside."
        );
        kitchenFridge.setIllusion(fridgeIllusion);

        kitchen.addFurniture(kitchenCounter);
        kitchen.addFurniture(kitchenWallCross);
        kitchen.addFurniture(kitchenFridge);

        // Guest room furniture
        Furniture guestPainting = new Furniture(
                "Painting",
                "A dusty painting on the wall. The eyes seem to follow you."
        );
        guestPainting.setIllusion(paintingIllusion);

        Furniture guestTable = new Furniture(
                "Guest room table",
                "An old bedside table. A small key lies on top."
        );
        guestTable.addItem(guestRoomKey);

        guestRoom.addFurniture(guestPainting);
        guestRoom.addFurniture(guestTable);

        // Bathroom furniture
        Furniture bathroomMirror = new Furniture(
                "Bathroom mirror",
                "A mildewed mirror that fogs in strange patterns when you look into it."
        );
        bathroomMirror.setIllusion(mirrorIllusion);

        Furniture bathroomShelf = new Furniture(
                "Bathroom shelf",
                "A small shelf beneath the mirror. A white pill sits on it."
        );
        bathroomShelf.addItem(pill);

        bathroom.addFurniture(bathroomMirror);
        bathroom.addFurniture(bathroomShelf);

        // Study furniture
        Furniture studyDesk = new Furniture(
                "Study desk",
                "A worn desk lit by candlelight. Your grandfather's watch and shabby ring rest here."
        );
        studyDesk.addItem(ring);
        studyDesk.addItem(watch);
        studyDesk.setIllusion(studyIllusion);
        study.addFurniture(studyDesk);

        // Chapel furniture
        Furniture chapelAltar = new Furniture(
                "Chapel altar",
                "A small altar with candles and a portrait of your grandmother. It feels safe here."
        );
        chapelAltar.addItem(holyWater);
        chapel.addFurniture(chapelAltar);

        // Attic furniture
        Furniture atticBox = new Furniture(
                "Attic box",
                "A heavy, old box in the attic. The lock looks fragile with age."
        );
        atticBox.setLocked(true);
        atticBox.setKeys(guestRoomKey, crowbar); // guest room key (guest room table) or crowbar
        atticBox.addItem(atticBoxKey);          // key for locked bedroom

        Furniture atticPhotos = new Furniture(
                "Attic photos",
                "Family photos scattered around: your parents, grandparents, and you as a child."
        );
        atticPhotos.setIllusion(atticPhotoIllusion);

        attic.addFurniture(atticBox);
        attic.addFurniture(atticPhotos);

        // =========================
        // 5. Create doors and connect locations
        // =========================

        // Basement <-> Basement landing
        new Door(
                "Basement stairs",
                "A narrow stairway leading from the basement to the ground floor landing.",
                basement,
                basementLanding,
                null,     // no key
                false
        );

        // Basement landing <-> Bathroom
        new Door(
                "Bathroom door",
                "A swollen bathroom door. Water drips faintly inside.",
                basementLanding,
                bathroom,
                null,
                false
        );

        // Bathroom <-> Main hall
        new Door(
                "Door to main hall",
                "A door leading from the bathroom corridor into the main hall.",
                bathroom,
                mainHall,
                null,
                false
        );

        // Main hall <-> Kitchen
        new Door(
                "Kitchen door",
                "The door into the cold, gray kitchen.",
                mainHall,
                kitchen,
                null,
                false
        );

        // Main hall <-> Guest room
        new Door(
                "Guest room door",
                "The door to the guest room, warped with age.",
                mainHall,
                guestRoom,
                null,
                false
        );

        // Main hall <-> Bottom of stairs to first floor
        new Door(
                "Stair hall door",
                "The hall opens toward the stairs leading up.",
                mainHall,
                bottomStairsFirstFloor,
                null,
                false
        );

        // Bottom of stairs <-> Basement landing
        // (represents “Forward: down to Basement” from the bottom of stairs area)
        new Door(
                "Lower hall passage",
                "A short passage leading back toward the basement door.",
                bottomStairsFirstFloor,
                basementLanding,
                null,
                false
        );

        // Bottom of stairs <-> Main door area
        new Door(
                "Main door archway",
                "An archway leading to the front door.",
                bottomStairsFirstFloor,
                mainDoorArea,
                null,
                false
        );

        // Bottom of stairs <-> First floor landing (the stairs ghost never attacks, see above)
        new Door(
                "Stairs to first floor",
                "Steep stairs leading up into heavier, colder air.",
                bottomStairsFirstFloor,
                firstFloorLanding,
                null,
                false
        );

        // First floor landing <-> Hallway
        new Door(
                "Upstairs hall door",
                "A door into the upstairs hallway lined with rooms.",
                firstFloorLanding,
                hallway,
                null,
                false
        );

        // Hallway <-> Study (locked by study key you arrived with)
        new Door(
                "Study door",
                "Your grandfather's study door. The key you brought should fit here.",
                hallway,
                study,
                studyKey,
                true
        );

        // Study <-> Locked bedroom (requires attic box key)
        new Door(
                "Bedroom door",
                "Your grandparents bedroom door.",
                study,
                lockedBedroom,
                atticBoxKey,
                true
        );

        // Hallway <-> Chapel
        new Door(
                "Chapel door",
                "A door leading into the small chapel-like room.",
                hallway,
                chapel,
                null,
                false
        );

        // Hallway <-> Attic (not locked; no crowbar needed)
        new Door(
                "Attic door",
                "A stuck attic door. The wood looks weak around the lock.",
                hallway,
                attic,
                null,
                false
        );

        // Chapel <-> Locked bedroom (requires attic box key)
        new Door(
                "Locked bedroom door",
                "A firmly shut door behind the chapel. The lock is old but stubborn.",
                chapel,
                lockedBedroom,
                atticBoxKey,
                true
        );

        // Locked bedroom <-> Balcony
        new Door(
                "Balcony door",
                "Old glass doors leading out to the balcony.",
                lockedBedroom,
                balcony,
                null,
                false
        );

        locations.add(basement);
        locations.add(basementLanding);
        locations.add(bathroom);
        locations.add(mainHall);
        locations.add(kitchen);
        locations.add(guestRoom);
        locations.add(bottomStairsFirstFloor);
        locations.add(mainDoorArea);
        locations.add(firstFloorLanding);
        locations.add(hallway);
        locations.add(study);
        locations.add(chapel);
        locations.add(attic);
        locations.add(lockedBedroom);
        locations.add(balcony);

        player.setLocation(basement);

        player.addItem(pendant);
        player.addItem(studyKey);
    }

    public Location findLocationByName(String name) {
        for (Location loc : locations) {
            if (loc.getTitle().equalsIgnoreCase(name)) {
                return loc;
            }
        }
        return null;
    }
}
