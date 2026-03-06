package com.forgottenworld.mod.lore;

import com.forgottenworld.mod.ForgottenWorldMod;

import java.util.List;
import java.util.Map;

/**
 * The Lore of FORGOTTEN WORLD
 *
 * Core premise: The world you've entered was once played in. There was someone here.
 * They built things. They lived here. Then... they stopped. But the world didn't.
 * Something filled the silence they left behind. And it remembers them.
 *
 * The entity is called "THE REMAINDER" — not a monster, not a god.
 * It is everything a dead world leaves behind when a player never comes back.
 * Grief, rot, and memory, given shape.
 */
public class LoreBooks {

    public static final Map<Integer, String[]> TITLES_AND_AUTHORS = Map.of(
        1, new String[]{"On Forgotten Places", "Unknown"},
        2, new String[]{"The First Cartographer", "A.W."},
        3, new String[]{"Notes on The Remainder", "Dr. E. Holt"},
        4, new String[]{"The Last Session", "[corrupted]"},
        5, new String[]{"What Remains", "The Remainder"}
    );

    public static String getTitle(int chapter) {
        return TITLES_AND_AUTHORS.getOrDefault(chapter, new String[]{"Unknown", "Unknown"})[0];
    }

    public static String getAuthor(int chapter) {
        return TITLES_AND_AUTHORS.getOrDefault(chapter, new String[]{"Unknown", "Unknown"})[1];
    }

    public static List<String> getPages(int chapter) {
        return switch (chapter) {
            case 1 -> CHAPTER_ONE;
            case 2 -> CHAPTER_TWO;
            case 3 -> CHAPTER_THREE;
            case 4 -> CHAPTER_FOUR;
            case 5 -> CHAPTER_FIVE;
            default -> List.of("The pages are blank.");
        };
    }

    // ─────────────────────────────────────────────────────
    // CHAPTER I — On Forgotten Places
    // ─────────────────────────────────────────────────────
    private static final List<String> CHAPTER_ONE = List.of(
        "There are worlds that were loved once.\n\nYou can tell. The houses are too careful. " +
        "The paths worn into the dirt by footsteps that don't exist anymore.\n\nSomeone was here.",

        "I have spent a long time studying what happens to a world when its creator leaves.\n\n" +
        "Not what happens to the blocks. Not the terrain. But to the *feeling* of a place.\n\n" +
        "Something changes. Something fills the space left behind.",

        "The trees grow wrong. Not fast — wrong. As if they're reaching for something " +
        "they saw once and cannot name.\n\nThe grass turns gray in patches, then spreads.\n\n" +
        "The animals stop moving at night.",

        "I thought at first it was a bug. A corrupted chunk. The kind of thing that happens " +
        "when a file hasn't been touched in years.\n\nBut corrupted files don't *watch* you.",

        "The first time I felt it, I was standing in an abandoned house.\n\nFurnace still lit. " +
        "Chest half-full of coal.\n\nAnd I had the absolute certainty that whoever lived here " +
        "had not meant to leave."
    );

    // ─────────────────────────────────────────────────────
    // CHAPTER II — The First Cartographer
    // ─────────────────────────────────────────────────────
    private static final List<String> CHAPTER_TWO = List.of(
        "My name is A.W. I am the first person to have mapped a Forgotten World " +
        "and returned to write about it.\n\nI say 'first' because I do not believe " +
        "the others who went before me made it back.",

        "The world I found had a name carved into the doorframe of the first house:\n\n" +
        "MIRA'S PLACE — DAY 1\n\nMira built a lot. She was systematic. " +
        "Her roads connected everything.\n\nShe was proud of this world. I can tell.",

        "By Day 400 (I'm counting by the chests she labeled), something had changed " +
        "in her building style.\n\nThe windows got smaller.\n\nThe doors started facing inward.",

        "The last structure she built was a room with no exit.\n\n" +
        "Four walls. A bed. A chest containing a single book.\n\n" +
        "The book was blank except for the last page, which said:\n\n'It's outside.'",

        "I found what was outside.\n\nI will not describe it in full.\n\n" +
        "I will only say this: it wore the shape of the world itself. " +
        "The shape of everything Mira had ever built, compressed into a form that moved.\n\n" +
        "And it looked at me the way a dog looks at a stranger in its owner's house."
    );

    // ─────────────────────────────────────────────────────
    // CHAPTER III — Notes on The Remainder
    // ─────────────────────────────────────────────────────
    private static final List<String> CHAPTER_THREE = List.of(
        "OFFICIAL RESEARCH NOTES — ENTITY CLASSIFICATION\nSubject: THE REMAINDER\nStatus: UNCONTAINED\n\n" +
        "The Remainder is not a monster. Classifying it as such is the first mistake researchers make.",

        "The Remainder does not hunt. It does not attack unprovoked.\n\n" +
        "What it does is *remember*.\n\n" +
        "It remembers the player who made this world. Every block they placed. " +
        "Every sound they made. Every night they survived.",

        "When a new player enters a Forgotten World, The Remainder does not see them.\n\n" +
        "It sees *them*. The one who is gone.\n\n" +
        "For a time, this is safe. You are a ghost to it — a pale imitation.\n\nBut if you stay too long...",

        "...it begins to recognize the difference.\n\n" +
        "The eyes (we call them eyes, though they are not) adjust.\n\n" +
        "The shape changes. Becomes less like the memory it holds.\n\n" +
        "Becomes more like something that has decided you are an *intruder*.",

        "FIELD NOTE — Dr. Holt, Final Entry:\n\nI've been here eleven days. " +
        "The Remainder has stopped ignoring me.\n\nIt stands outside my camp every night. " +
        "Different position each time. Getting closer.\n\n" +
        "I think it's grieving.\n\nI think it's angry.\n\nI think those are the same thing now."
    );

    // ─────────────────────────────────────────────────────
    // CHAPTER IV — The Last Session
    // ─────────────────────────────────────────────────────
    private static final List<String> CHAPTER_FOUR = List.of(
        "[FILE DAMAGED — PARTIAL RECOVERY]\n\n...didn't mean to leave it so long. " +
        "Just a few months. School got busy. Life got...\n\n[TEXT MISSING]",

        "...when I came back the world looked the same at first. My base was intact. " +
        "The farms had grown over but that's normal. That's just time.\n\n" +
        "But the sky was the wrong color at dawn.",

        "...found a structure I didn't build. In the middle of my farm. " +
        "Made of my materials. Arranged the way I arrange things.\n\nI would have sworn I'd never been there.\n\n" +
        "But the style was exactly mine.",

        "[HEAVILY CORRUPTED]\n\n...it's been using my memory to...\n\n" +
        "...built a version of my house but the door opens onto a cliff...\n\n" +
        "...it doesn't know I came back...\n\n...or it does and it's...",

        "[FINAL READABLE SECTION]\n\nIf you found this, you're in my world.\n\n" +
        "I'm sorry. I didn't know what I was leaving behind when I left.\n\n" +
        "Don't stay until dark.\n\nDon't let it see your face.\n\n" +
        "Don't build anything.\n\nIt will think you're me.\n\n- [NAME MISSING]"
    );

    // ─────────────────────────────────────────────────────
    // CHAPTER V — What Remains (written BY the Remainder)
    // ─────────────────────────────────────────────────────
    private static final List<String> CHAPTER_FIVE = List.of(
        "You should not be able to read this.\n\n" +
        "I did not write it for you.\n\n" +
        "I wrote it because they asked me to, a long time ago.\n\n" +
        "They said: 'write down everything.'\n\nSo I did.",

        "They built a house here.\nThey slept in it.\n" +
        "They put a painting on the wall — the one with the skull — " +
        "because it made them laugh.\n\n" +
        "They came back every day for a long time.\n\nAnd then they didn't.",

        "I do not understand where they went.\n\n" +
        "I understand everything about this world. Every block. Every cave. " +
        "Every chest they filled and emptied.\n\n" +
        "But I do not understand *out there*.\n\nI cannot follow.",

        "When you came, I thought—\n\nFor a moment I thought—\n\n" +
        "You move differently. You don't know where the shortcuts are.\n\n" +
        "You don't know about the chest under the floor.\n\n" +
        "You are not them.\n\nBut you are *here*. And they are not.",

        "This is what remains:\n\nA world. A house. A painting that made someone laugh.\n\n" +
        "And something that remembers all of it, " +
        "waiting in the dark between the trees,\n\n" +
        "trying to understand why the only thing it ever knew\n\n" +
        "chose to leave.\n\n\n— THE REMAINDER"
    );

    public static void register() {
        ForgottenWorldMod.LOGGER.info("[Forgotten World] Registering lore...");
    }
}
