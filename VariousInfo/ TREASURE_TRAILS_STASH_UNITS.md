<div align="center">

# Treasure Trails STASH Unit Reference

<strong>Controller objects, clue mappings, construction requirements, and stored equipment</strong>

<sub>99 active STASH units · 8 disabled/TODO units</sub>

</div>

---

## Critical object-ID rules

> [!IMPORTANT]
> Every `StashUnit` entry must use the **morph-controller object ID**, not an unbuilt or built child object ID. The controller contains the varbit/varp used to switch each player between the hotspot and completed STASH.

<table>
<thead><tr><th>STASH</th><th>Controller</th><th>Varbit</th><th>Unbuilt child</th><th>Built child</th></tr></thead>
<tbody>
<tr><td>Falador Party Room — Easy</td><td><code>28972</code></td><td><code>5210</code></td><td><code>6657</code> — Inconspicuous bush (easy)</td><td><code>15943</code> — STASH (easy)</td></tr>
<tr><td>Edgeville general store — Medium</td><td><code>29005</code></td><td><code>5244</code></td><td><code>16018</code> — Inconspicuous bush (medium)</td><td><code>16019</code> — STASH (medium)</td></tr>
</tbody>
</table>

The corrected enum therefore keeps:

```java
FALADOR_PARTY_ROOM(EASY, 28972, EmoteClue.EMOTE_46),
```

and corrects Edgeville to:

```java
EDGEVILLE_GENERAL_STORE(MEDIUM, 29005, EmoteClue.EMOTE_30),
```

---

## Construction requirements

The current implementation also requires a **hammer**, a **saw or crystal saw**, and **10 usable nails** for every tier.

<table>
<thead><tr><th>Tier</th><th>Level</th><th>Tier materials</th><th>Additional</th><th>XP</th></tr></thead>
<tbody>
<tr><td>🟤 <strong>Beginner</strong></td><td>12</td><td>2 planks</td><td>10 nails</td><td>150</td></tr>
<tr><td>🟢 <strong>Easy</strong></td><td>27</td><td>2 planks</td><td>10 nails</td><td>150</td></tr>
<tr><td>🔵 <strong>Medium</strong></td><td>42</td><td>2 oak planks</td><td>10 nails</td><td>250</td></tr>
<tr><td>🔴 <strong>Hard</strong></td><td>55</td><td>2 teak planks</td><td>10 nails</td><td>400</td></tr>
<tr><td>🟣 <strong>Elite</strong></td><td>77</td><td>2 mahogany planks</td><td>10 nails</td><td>600</td></tr>
<tr><td>🟡 <strong>Master</strong></td><td>88</td><td>2 mahogany planks + 1 gold leaf</td><td>10 nails</td><td>1,500</td></tr>
</tbody>
</table>

> [!NOTE]
> Your server chooses Construction or Crafting according to `ContentConstants.CONSTRUCTION`. The levels, materials, and XP above come from the supplied `StashUnitType` implementation.

---

## Active STASH units and stored items

The “Stored items” column reflects the `ItemRequirement` values attached to each mapped `EmoteClue`. Restrictions such as empty equipment slots are shown separately because they are conditions, not stored objects.

<details open>
<summary><strong>🟤 Beginner STASH units</strong> — 3</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>Gypsy Aris</strong><br><sub><code>GYPSY_ARIS</code></sub></td><td><code>34736</code></td><td><code>EMOTE_110</code></td><td>Gold ring; gold necklace</td><td>—</td></tr>
<tr><td><strong>Iffie Nitter</strong><br><sub><code>IFFIE_NITTER</code></sub></td><td><code>34737</code></td><td><code>EMOTE_112</code></td><td>Chef&#x27;s hat; red cape</td><td>—</td></tr>
<tr><td><strong>Bob&#x27;s Brilliant Axes</strong><br><sub><code>BOBS_AXES</code></sub></td><td><code>34738</code></td><td><code>EMOTE_113</code></td><td>Bronze axe; leather boots</td><td>—</td></tr>
</tbody>
</table>

</details>

<details open>
<summary><strong>🟢 Easy STASH units</strong> — 29</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>Silvarea limestone mine</strong><br><sub><code>SILVAREA_MINE</code></sub></td><td><code>28961</code></td><td><code>EMOTE_70</code></td><td>Bronze platelegs; steel pickaxe; steel med helm</td><td>—</td></tr>
<tr><td><strong>Lumber Yard</strong><br><sub><code>LUMBER_YARD</code></sub></td><td><code>28981</code></td><td><code>EMOTE_98</code></td><td>Hardleather body; leather chaps; bronze axe</td><td>—</td></tr>
<tr><td><strong>Exam Centre</strong><br><sub><code>EXAM_CENTRE</code></sub></td><td><code>28980</code></td><td><code>EMOTE_34</code></td><td>White apron; green gnome boots; leather gloves</td><td>—</td></tr>
<tr><td><strong>Aubury&#x27;s rune shop</strong><br><sub><code>AUBURY_SHOP</code></sub></td><td><code>28986</code></td><td><code>EMOTE_59</code></td><td>Air tiara; staff of water</td><td>—</td></tr>
<tr><td><strong>Varrock Palace entrance</strong><br><sub><code>VARROCK_PALACE_ENTRANCE</code></sub></td><td><code>28983</code></td><td><code>EMOTE_92</code></td><td>Black axe; coif; ruby ring</td><td>—</td></tr>
<tr><td><strong>Varrock Palace library</strong><br><sub><code>VARROCK_PALACE</code></sub></td><td><code>28970</code></td><td><code>EMOTE_103</code></td><td>Green gnome robe top; HAM robe bottom; iron warhammer</td><td>—</td></tr>
<tr><td><strong>Grand Exchange entrance</strong><br><sub><code>GRAND_EXCHANGE</code></sub></td><td><code>28985</code></td><td><code>EMOTE_52</code></td><td>Pink skirt; pink robe top; body tiara</td><td>—</td></tr>
<tr><td><strong>Duel Arena ticket office</strong><br><sub><code>DUEL_ARENA_MUBARIZ</code></sub></td><td><code>28982</code></td><td><code>EMOTE_24</code></td><td>Iron chainbody; leather chaps; coif</td><td>—</td></tr>
<tr><td><strong>Al Kharid mine</strong><br><sub><code>AL_KHARID_MINE</code></sub></td><td><code>28965</code></td><td><code>EMOTE_54</code></td><td>Desert shirt; leather gloves; leather boots</td><td>—</td></tr>
<tr><td><strong>Lumbridge Swamp shack</strong><br><sub><code>LUMBRIDGE_SWAMP</code></sub></td><td><code>28958</code></td><td><code>EMOTE_47</code></td><td>Bronze dagger; iron full helm; gold ring</td><td>—</td></tr>
<tr><td><strong>Wizards&#x27; Tower causeway</strong><br><sub><code>WIZARDS_TOWER</code></sub></td><td><code>28959</code></td><td><code>EMOTE_35</code></td><td>Iron med helm; emerald ring; white apron</td><td>—</td></tr>
<tr><td><strong>Draynor Marketplace</strong><br><sub><code>DRAYNOR_VILLAGE</code></sub></td><td><code>28960</code></td><td><code>EMOTE_104</code></td><td>Studded chaps; iron kiteshield; steel longsword</td><td>—</td></tr>
<tr><td><strong>Lumbridge windmill</strong><br><sub><code>LUMBRIDGE_WINDMILL</code></sub></td><td><code>28967</code></td><td><code>EMOTE_96</code></td><td>Blue gnome robe top; turquoise gnome robe bottom; oak shortbow</td><td>—</td></tr>
<tr><td><strong>Crossroads north of Draynor</strong><br><sub><code>DRAYNOR_VILLAGE_CROSSROAD</code></sub></td><td><code>28968</code></td><td><code>EMOTE_45</code></td><td>Iron chainbody; sapphire ring; longbow</td><td>—</td></tr>
<tr><td><strong>Draynor Manor fountain</strong><br><sub><code>DRAYNOR_MANOR</code></sub></td><td><code>28966</code></td><td><code>EMOTE_90</code></td><td>Iron platebody; studded chaps; bronze full helm</td><td>—</td></tr>
<tr><td><strong>Port Sarim monks</strong><br><sub><code>PORT_SARIM</code></sub></td><td><code>28964</code></td><td><code>EMOTE_33</code></td><td>Coif; steel plateskirt; sapphire necklace</td><td>—</td></tr>
<tr><td><strong>Mudskipper Point</strong><br><sub><code>MUDSKIPPER_POINT</code></sub></td><td><code>28963</code></td><td><code>EMOTE_100</code></td><td>Black cape; leather chaps; steel mace</td><td>—</td></tr>
<tr><td><strong>Rimmington mine</strong><br><sub><code>RIMMINGTON</code></sub></td><td><code>28969</code></td><td><code>EMOTE_84</code></td><td>Gold necklace; gold ring; bronze spear</td><td>—</td></tr>
<tr><td><strong>Crossroads north of Rimmington</strong><br><sub><code>RIMMINGTON_CROSSROAD</code></sub></td><td><code>28976</code></td><td><code>EMOTE_89</code></td><td>Green gnome hat; cream gnome top; leather chaps</td><td>—</td></tr>
<tr><td><strong>Falador Party Room</strong><br><sub><code>FALADOR_PARTY_ROOM</code></sub></td><td><code>28972</code></td><td><code>EMOTE_46</code></td><td>Steel full helm; steel platebody; iron plateskirt</td><td>—</td></tr>
<tr><td><strong>Falador gem store</strong><br><sub><code>FALADOR_GEMS</code></sub></td><td><code>28984</code></td><td><code>EMOTE_99</code></td><td>Mithril pickaxe; black platebody; iron kiteshield</td><td>—</td></tr>
<tr><td><strong>Taverley Druids&#x27; Circle</strong><br><sub><code>TAVERLEY</code></sub></td><td><code>28973</code></td><td><code>EMOTE_29</code></td><td>Blue wizard hat; bronze 2h sword; HAM boots</td><td>—</td></tr>
<tr><td><strong>South of Sinclair Mansion</strong><br><sub><code>SINCLAIR_MANSION</code></sub></td><td><code>28979</code></td><td><code>EMOTE_68</code></td><td>Leather cowl; blue wizard robe top; iron scimitar</td><td>—</td></tr>
<tr><td><strong>Catherby beehives</strong><br><sub><code>CATHERBY_BEEHIVE</code></sub></td><td><code>28974</code></td><td><code>EMOTE_60</code></td><td>Desert shirt; green gnome robe bottoms; steel axe</td><td>—</td></tr>
<tr><td><strong>Keep Le Faye entrance</strong><br><sub><code>KEEP_LE_FAYE</code></sub></td><td><code>28978</code></td><td><code>EMOTE_79</code></td><td>Coif; iron platebody; leather gloves</td><td>—</td></tr>
<tr><td><strong>Legends&#x27; Guild entrance</strong><br><sub><code>LEGENDS_GUILD</code></sub></td><td><code>28962</code></td><td><code>EMOTE_22</code></td><td>Iron platelegs; emerald amulet; oak longbow</td><td>—</td></tr>
<tr><td><strong>Fishing Guild entrance</strong><br><sub><code>FISHING_GUILD</code></sub></td><td><code>28977</code></td><td><code>EMOTE_57</code></td><td>Emerald ring; sapphire amulet; bronze chainbody</td><td>—</td></tr>
<tr><td><strong>East Ardougne windmill</strong><br><sub><code>ARDOUGNE_WINDMILL</code></sub></td><td><code>28971</code></td><td><code>EMOTE_36</code></td><td>Blue gnome robe top; HAM robe bottom; unenchanted tiara</td><td>—</td></tr>
<tr><td><strong>Ardougne Zoo monkey cage</strong><br><sub><code>ARDOUGNE_ZOO</code></sub></td><td><code>28975</code></td><td><code>EMOTE_78</code></td><td>Studded body; bronze platelegs; plain staff without an orb</td><td>—</td></tr>
</tbody>
</table>

</details>

<details open>
<summary><strong>🔵 Medium STASH units</strong> — 22</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>Canifis centre</strong><br><sub><code>CANIFIS_CENTER</code></sub></td><td><code>28987</code></td><td><code>EMOTE_50</code></td><td>Green gnome robe top; mithril platelegs; iron 2h sword</td><td>—</td></tr>
<tr><td><strong>Morytania mausoleum</strong><br><sub><code>MAUSOLEUM</code></sub></td><td><code>28988</code></td><td><code>EMOTE_71</code></td><td>Mithril plateskirt; maple longbow</td><td>Boots slot must be empty.</td></tr>
<tr><td><strong>Barbarian Village bridge</strong><br><sub><code>BARBARIAN_VILLAGE</code></sub></td><td><code>28989</code></td><td><code>EMOTE_94</code></td><td>Purple gloves; steel kiteshield; mithril full helm</td><td>—</td></tr>
<tr><td><strong>Castle Wars lobby</strong><br><sub><code>CASTLE_WARS_BANK</code></sub></td><td><code>28991</code></td><td><code>EMOTE_105</code></td><td>Ruby amulet; mithril scimitar; any Wilderness/team cape</td><td>—</td></tr>
<tr><td><strong>Gnome Agility Course</strong><br><sub><code>GNOME_AGILITY_COURSE</code></sub></td><td><code>28993</code></td><td><code>EMOTE_42</code></td><td>Steel kiteshield; ring of forging; green d&#x27;hide chaps</td><td>—</td></tr>
<tr><td><strong>Observatory</strong><br><sub><code>OBSERVATORY</code></sub></td><td><code>28995</code></td><td><code>EMOTE_97</code></td><td>Mithril chainbody; green d&#x27;hide chaps; ruby amulet</td><td>—</td></tr>
<tr><td><strong>Catherby bank</strong><br><sub><code>CATHERBY_BANK</code></sub></td><td><code>29001</code></td><td><code>EMOTE_85</code></td><td>Maple longbow; green d&#x27;hide chaps; iron med helm</td><td>—</td></tr>
<tr><td><strong>Digsite eastern winch</strong><br><sub><code>DIGSITE_EASTERN_WINCH</code></sub></td><td><code>28997</code></td><td><code>EMOTE_18</code></td><td>Green gnome hat; snakeskin boots; iron pickaxe</td><td>—</td></tr>
<tr><td><strong>Catherby fishing shop</strong><br><sub><code>CATHERBY_FISHING_SHOP</code></sub></td><td><code>29003</code></td><td><code>EMOTE_41</code></td><td>Adamant square shield; bone dagger; mithril platebody</td><td>—</td></tr>
<tr><td><strong>Edgeville general store</strong><br><sub><code>EDGEVILLE_GENERAL_STORE</code></sub></td><td><code>29005</code></td><td><code>EMOTE_30</code></td><td>Brown apron; leather boots; leather gloves</td><td>—</td></tr>
<tr><td><strong>Arceuus library</strong><br><sub><code>ARCEUUS_LIBRARY</code></sub></td><td><code>29007</code></td><td><code>EMOTE_108</code></td><td>Blue d&#x27;hide vambraces; adamant boots; adamant dagger</td><td>—</td></tr>
<tr><td><strong>North of Mount Karuulm</strong><br><sub><code>MOUNT_KARUULM</code></sub></td><td><code>34647</code></td><td><code>EMOTE_39</code></td><td>Adamant warhammer; ring of life; mithril boots</td><td>—</td></tr>
<tr><td><strong>Tai Bwo Wannai</strong><br><sub><code>TAI_BWO_WANNAI</code></sub></td><td><code>28990</code></td><td><code>EMOTE_19</code></td><td>Green d&#x27;hide chaps; any ring of dueling; mithril med helm</td><td>—</td></tr>
<tr><td><strong>Barbarian Agility Arena</strong><br><sub><code>BARBARIAN_AGILITY</code></sub></td><td><code>28992</code></td><td><code>EMOTE_2</code></td><td>Steel platebody; maple shortbow; any Wilderness/team cape</td><td>—</td></tr>
<tr><td><strong>Yanille bank</strong><br><sub><code>YANILLE</code></sub></td><td><code>28994</code></td><td><code>EMOTE_61</code></td><td>Brown apron; adamant med helm; snakeskin chaps</td><td>—</td></tr>
<tr><td><strong>Combat Training Camp ogre pen</strong><br><sub><code>COMBAT_TRAINING_CAMP</code></sub></td><td><code>28996</code></td><td><code>EMOTE_31</code></td><td>Green d&#x27;hide body; green d&#x27;hide chaps; steel square shield</td><td>—</td></tr>
<tr><td><strong>Catherby Ranging shop</strong><br><sub><code>ARCHERY_EMPORIUM</code></sub></td><td><code>28998</code></td><td><code>EMOTE_40</code></td><td>Blue gnome boots; hardleather body; unblessed silver sickle</td><td>—</td></tr>
<tr><td><strong>Lumbridge Swamp caves</strong><br><sub><code>LUMBRIDGE_SLAYER_CAVE</code></sub></td><td><code>29000</code></td><td><code>EMOTE_48</code></td><td>Staff of air; bronze full helm; amulet of power</td><td>—</td></tr>
<tr><td><strong>Seers&#x27; Village courthouse</strong><br><sub><code>SEERS_COURTHOUSE</code></sub></td><td><code>29002</code></td><td><code>EMOTE_37</code></td><td>Adamant halberd; blue mystic robe bottom; diamond ring</td><td>—</td></tr>
<tr><td><strong>TzHaar sword shop</strong><br><sub><code>TZHAAR_EQUIPMENT_STORE</code></sub></td><td><code>29004</code></td><td><code>EMOTE_62</code></td><td>Steel longsword; blue d&#x27;hide body; blue mystic gloves</td><td>—</td></tr>
<tr><td><strong>Shayzien combat ring</strong><br><sub><code>SHAYZIEN_COMBAT_RING</code></sub></td><td><code>29006</code></td><td><code>EMOTE_20</code></td><td>Adamant platebody; adamant full helm; adamant platelegs</td><td>—</td></tr>
<tr><td><strong>Draynor Village jail</strong><br><sub><code>DRAYNOR_JAIL</code></sub></td><td><code>29008</code></td><td><code>EMOTE_44</code></td><td>Adamant sword; sapphire amulet; adamant plateskirt</td><td>—</td></tr>
</tbody>
</table>

</details>

<details open>
<summary><strong>🔴 Hard STASH units</strong> — 15</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>Eastern Wilderness Chaos Temple</strong><br><sub><code>CHAOS_TEMPLE_WILDERNESS</code></sub></td><td><code>29009</code></td><td><code>EMOTE_86</code></td><td>Rune platelegs; iron platebody; blue d&#x27;hide vambraces</td><td>—</td></tr>
<tr><td><strong>Top of the Lighthouse</strong><br><sub><code>TOP_LIGHTHOUSE</code></sub></td><td><code>29011</code></td><td><code>EMOTE_25</code></td><td>Blue d&#x27;hide body; blue d&#x27;hide vambraces</td><td>Amulet and ring slots must be empty.</td></tr>
<tr><td><strong>Wilderness rogues&#x27; general store</strong><br><sub><code>BANDIT_SHOP_WILDERNESS</code></sub></td><td><code>29013</code></td><td><code>EMOTE_106</code></td><td>Adamant square shield; blue d&#x27;hide vambraces; rune pickaxe</td><td>—</td></tr>
<tr><td><strong>Jokul&#x27;s tent</strong><br><sub><code>JOKUL_TENT</code></sub></td><td><code>29015</code></td><td><code>EMOTE_67</code></td><td>Rune full helm; blue d&#x27;hide chaps; fire battlestaff</td><td>—</td></tr>
<tr><td><strong>Shilo Village bank</strong><br><sub><code>SHILO_VILLAGE_TENT</code></sub></td><td><code>29017</code></td><td><code>EMOTE_26</code></td><td>Blue mystic hat; bone spear; rune platebody</td><td>—</td></tr>
<tr><td><strong>Kharazi Jungle east coast</strong><br><sub><code>KHARAZI_JUNGLE</code></sub></td><td><code>29019</code></td><td><code>EMOTE_1</code></td><td>Any vestment stole; any heraldic rune shield</td><td>—</td></tr>
<tr><td><strong>Jiggig</strong><br><sub><code>JIGGIG</code></sub></td><td><code>29021</code></td><td><code>EMOTE_11</code></td><td>Rune spear; rune platelegs; any rune heraldic helm</td><td>—</td></tr>
<tr><td><strong>Hosidius mess hall</strong><br><sub><code>HOSIDIUS_MESS</code></sub></td><td><code>29023</code></td><td><code>EMOTE_83</code></td><td>Rune halberd; rune platebody; amulet of strength</td><td>—</td></tr>
<tr><td><strong>Fishing Guild bank</strong><br><sub><code>FISHING_GUILD_BANK</code></sub></td><td><code>29010</code></td><td><code>EMOTE_80</code></td><td>Elemental shield; blue d&#x27;hide chaps; rune warhammer</td><td>—</td></tr>
<tr><td><strong>Sophanem pyramid</strong><br><sub><code>SOPHANEM_PYRAMID</code></sub></td><td><code>29012</code></td><td><code>EMOTE_49</code></td><td>Ring of life; uncharged amulet of glory; adamant 2h sword</td><td>—</td></tr>
<tr><td><strong>Musa Point banana plantation</strong><br><sub><code>MUSA_POINT</code></sub></td><td><code>29014</code></td><td><code>EMOTE_81</code></td><td>Diamond ring; amulet of power</td><td>Chest and leg slots must be empty.</td></tr>
<tr><td><strong>White Wolf Mountain</strong><br><sub><code>WHITE_WOLF_MOUNTAIN</code></sub></td><td><code>29016</code></td><td><code>EMOTE_73</code></td><td>Mithril platelegs; ring of life; rune axe</td><td>—</td></tr>
<tr><td><strong>Exam Centre</strong><br><sub><code>HARD_EXAM_CENTRE</code></sub></td><td><code>29018</code></td><td><code>EMOTE_55</code></td><td>Mystic fire staff; diamond bracelet; rune boots</td><td>—</td></tr>
<tr><td><strong>Wilderness volcano bridge</strong><br><sub><code>WILDERNESS_VOLCANO</code></sub></td><td><code>29020</code></td><td><code>EMOTE_72</code></td><td>Any headband; any crozier</td><td>—</td></tr>
<tr><td><strong>Top of Agility Pyramid</strong><br><sub><code>AGILITY_PYRAMID</code></sub></td><td><code>29022</code></td><td><code>EMOTE_5</code></td><td>Blue mystic robe top; any rune heraldic shield</td><td>—</td></tr>
</tbody>
</table>

</details>

<details open>
<summary><strong>🟣 Elite STASH units</strong> — 13</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>West Ardougne church</strong><br><sub><code>WEST_ARDOUGNE_CHURCH</code></sub></td><td><code>29024</code></td><td><code>EMOTE_93</code></td><td>Dragon spear; red d&#x27;hide chaps</td><td>—</td></tr>
<tr><td><strong>Lava Maze</strong><br><sub><code>LAVA_MAZE_DUNGEON</code></sub></td><td><code>29026</code></td><td><code>EMOTE_27</code></td><td>Black d&#x27;hide chaps; spotted cape; rolling pin</td><td>—</td></tr>
<tr><td><strong>Warriors&#x27; Guild bank</strong><br><sub><code>WARRIOR_GUILD</code></sub></td><td><code>29028</code></td><td><code>EMOTE_82</code></td><td>Black salamander</td><td>All other equipment slots must be empty.</td></tr>
<tr><td><strong>Top of Trollheim</strong><br><sub><code>TOP_TROLLHEIM</code></sub></td><td><code>29032</code></td><td><code>EMOTE_107</code></td><td>Lava battlestaff; black d&#x27;hide vambraces; mind shield</td><td>—</td></tr>
<tr><td><strong>Ancient Cavern</strong><br><sub><code>ANCIENT_CAVERN</code></sub></td><td><code>29034</code></td><td><code>EMOTE_63</code></td><td>Granite shield; splitbark body; any rune heraldic helm</td><td>—</td></tr>
<tr><td><strong>Shayzien command tent</strong><br><sub><code>SHAYZIEN_COMMAND_TENT</code></sub></td><td><code>29036</code></td><td><code>EMOTE_87</code></td><td>Blue mystic robe bottom; rune kiteshield; any Bob shirt</td><td>—</td></tr>
<tr><td><strong>Ardougne gem store</strong><br><sub><code>ARDOUGNE_GEM_STALL</code></sub></td><td><code>29038</code></td><td><code>EMOTE_69</code></td><td>Any Castle Wars bracelet; dragonstone amulet; ring of forging</td><td>—</td></tr>
<tr><td><strong>Neitiznot rune rock</strong><br><sub><code>NEITZIOT_MINE</code></sub></td><td><code>29025</code></td><td><code>EMOTE_64</code></td><td>Rune boots; proselyte hauberk; dragonstone ring</td><td>—</td></tr>
<tr><td><strong>Edgeville Monastery</strong><br><sub><code>EDGEVILLE_MONESTARY</code></sub></td><td><code>29029</code></td><td><code>EMOTE_3</code></td><td>Any completed god book</td><td>—</td></tr>
<tr><td><strong>Top of Slayer Tower</strong><br><sub><code>SLAYER_TOWER</code></sub></td><td><code>29031</code></td><td><code>EMOTE_56</code></td><td>Seercull; any accepted combat bracelet; helm of Neitiznot</td><td>—</td></tr>
<tr><td><strong>Heroes&#x27; Guild fountain</strong><br><sub><code>HEROES_GUILD</code></sub></td><td><code>29033</code></td><td><code>EMOTE_66</code></td><td>Splitbark legs; dragon boots; rune longsword</td><td>—</td></tr>
<tr><td><strong>Legends&#x27; Guild ground floor</strong><br><sub><code>ELITE_LEGENDS_GUILD</code></sub></td><td><code>29037</code></td><td><code>EMOTE_23</code></td><td>Cape of legends; dragon battleaxe; any amulet of glory</td><td>—</td></tr>
<tr><td><strong>Fight Arena pub</strong><br><sub><code>FIGHT_ARENA_BAR</code></sub></td><td><code>29039</code></td><td><code>EMOTE_9</code></td><td>Any pirate bandana; dragonstone necklace; magic longbow</td><td>—</td></tr>
</tbody>
</table>

</details>

<details open>
<summary><strong>🟡 Master STASH units</strong> — 17</summary>

<br>

<table>
<thead><tr><th>Location</th><th>Controller ID</th><th>Clue</th><th>Stored items</th><th>Conditions / accepted variants</th></tr></thead>
<tbody>
<tr><td><strong>Lava Dragon Isle</strong><br><sub><code>LAVA_DRAGON_ISLE</code></sub></td><td><code>29040</code></td><td><code>EMOTE_74</code></td><td>Dragon med helm; TokTz-Ket-Xil; brine sabre; rune platebody; uncharged amulet of glory</td><td>—</td></tr>
<tr><td><strong>Barrows chest</strong><br><sub><code>BARROWS_CHEST</code></sub></td><td><code>29042</code></td><td><code>EMOTE_10</code></td><td>Any complete Barrows armour set</td><td>Ahrim, Dharok, Guthan, Karil, Torag, or Verac.</td></tr>
<tr><td><strong>Soul altar</strong><br><sub><code>SOUL_ALTAR</code></sub></td><td><code>29046</code></td><td><code>EMOTE_91</code></td><td>Dragon or infernal pickaxe variant; helm of Neitiznot; rune boots</td><td>—</td></tr>
<tr><td><strong>Entrana church</strong><br><sub><code>ENTRANA_CHURCH</code></sub></td><td><code>29048</code></td><td><code>EMOTE_32</code></td><td>Black d&#x27;hide body; black d&#x27;hide chaps; black d&#x27;hide vambraces</td><td>—</td></tr>
<tr><td><strong>Kourend Catacombs centre</strong><br><sub><code>KOUREND_CATACOMBS</code></sub></td><td><code>29052</code></td><td><code>EMOTE_88</code></td><td>Arclight; amulet of the damned</td><td>—</td></tr>
<tr><td><strong>K&#x27;ril Tsutsaroth chamber</strong><br><sub><code>ZAMORAK_GWD</code></sub></td><td><code>29054</code></td><td><code>EMOTE_28</code></td><td>Zamorak full helm; shadow sword</td><td>—</td></tr>
<tr><td><strong>Magic axe hut</strong><br><sub><code>MAGIC_AXE_HUT</code></sub></td><td><code>29056</code></td><td><code>EMOTE_38</code></td><td>Flared trousers</td><td>All other equipment slots must be empty.</td></tr>
<tr><td><strong>Death altar</strong><br><sub><code>DEATH_ALTAR</code></sub></td><td><code>29058</code></td><td><code>EMOTE_8</code></td><td>Death tiara; Cape of legends; any ring of wealth</td><td>—</td></tr>
<tr><td><strong>Iorwerth Camp</strong><br><sub><code>ELF_CAMP</code></sub></td><td><code>29050</code></td><td><code>EMOTE_21</code></td><td>Charged crystal bow</td><td>The implementation also accepts charged crystal-bow variants and Bow of faerdhinen variants.</td></tr>
<tr><td><strong>Enchanted Valley</strong><br><sub><code>ENCHANTED_VALLEY</code></sub></td><td><code>29060</code></td><td><code>EMOTE_95</code></td><td>Dragon axe</td><td>—</td></tr>
<tr><td><strong>Zul-Andra</strong><br><sub><code>ZULANDRA</code></sub></td><td><code>29041</code></td><td><code>EMOTE_65</code></td><td>Dragon 2h sword; Bandos boots; obsidian cape</td><td>—</td></tr>
<tr><td><strong>Warriors&#x27; Guild bank</strong><br><sub><code>WARRIOR_GUILD_BANK</code></sub></td><td><code>29047</code></td><td><code>EMOTE_77</code></td><td>Dragon battleaxe; dragon defender; any accepted slayer helmet</td><td>—</td></tr>
<tr><td><strong>TzHaar gem store</strong><br><sub><code>TZHAAR_GEM_STORE</code></sub></td><td><code>29049</code></td><td><code>EMOTE_43</code></td><td>Fire cape or fire max cape; TokTz-Xil-Ul</td><td>—</td></tr>
<tr><td><strong>Goblin Village</strong><br><sub><code>MUDKNUCKLE_HOUSE</code></sub></td><td><code>29051</code></td><td><code>EMOTE_53</code></td><td>Bandos platebody; Bandos cloak; Bandos godsword</td><td>—</td></tr>
<tr><td><strong>King Black Dragon lair</strong><br><sub><code>KBD_LAIR</code></sub></td><td><code>29053</code></td><td><code>EMOTE_51</code></td><td>Black d&#x27;hide body; black d&#x27;hide vambraces; black dragon mask</td><td>—</td></tr>
<tr><td><strong>Varrock palace garden</strong><br><sub><code>VARROCK_GARDEN</code></sub></td><td><code>29055</code></td><td><code>EMOTE_15</code></td><td>Zamorak godsword</td><td>—</td></tr>
<tr><td><strong>Wise Old Man</strong><br><sub><code>MISS_SCHISM</code></sub></td><td><code>29059</code></td><td><code>EMOTE_17</code></td><td>Any accepted abyssal whip; Cape of legends; spined chaps</td><td>—</td></tr>
</tbody>
</table>

</details>

---

## Disabled and TODO STASH units

> [!WARNING]
> These entries deliberately use `null` for the clue mapping. `StashUnitObject` can register their controller IDs, but `Stash.build()` and `Stash.search()` reject them through `isDisabled()`.

<table>
<thead><tr><th>Location</th><th>Tier</th><th>Controller ID</th><th>Planned clue</th><th>Known/planned items</th><th>Status</th></tr></thead>
<tbody>
<tr><td><strong>Trollweiss Mountain</strong><br><sub><code>TROLLWEISS_MOUNTAIN</code></sub></td><td>Elite</td><td><code>29035</code></td><td><code>EMOTE_75</code></td><td>Blue d&#x27;hide vambraces; dragon spear; rune plateskirt</td><td>Disabled; current implementation also lists a sled as an access requirement.</td></tr>
<tr><td><strong>Iban&#x27;s Temple</strong><br><sub><code>IBANS_TEMPLE</code></sub></td><td>Master</td><td><code>29043</code></td><td><code>EMOTE_6</code></td><td>Iban&#x27;s staff; black mystic robe top; black mystic robe bottom</td><td>Disabled in source.</td></tr>
<tr><td><strong>Fishing Platform</strong><br><sub><code>FISHING_PLATFORM</code></sub></td><td>Elite</td><td><code>29030</code></td><td><code>EMOTE_7</code></td><td>Barrows gloves; any amulet of glory; dragon med helm</td><td>Disabled in source.</td></tr>
<tr><td><strong>Shantay Pass</strong><br><sub><code>SHANTAY_PASS</code></sub></td><td>Medium</td><td><code>28999</code></td><td><code>EMOTE_58</code></td><td>Pointed bruise-blue snelm; staff of air; bronze square shield</td><td>Disabled in source.</td></tr>
<tr><td><strong>Shadow Dungeon</strong><br><sub><code>SHADOW_DUNGEON</code></sub></td><td>Elite</td><td><code>29027</code></td><td><code>EMOTE_4</code></td><td>Any mitre; rune crossbow; climbing boots</td><td>Implementation also requires a ring of visibility.</td></tr>
<tr><td><strong>Castle Drakan northern wall</strong><br><sub><code>SECOND_FLOOR_CASTLE_DRAKAN</code></sub></td><td>Master</td><td><code>29044</code></td><td><code>EMOTE_101</code></td><td>Dragon square shield; splitbark body; any boater</td><td>Disabled/TODO; item checks are not implemented in the supplied source.</td></tr>
<tr><td><strong>Pyramid Plunder seventh room</strong><br><sub><code>SEVENTH_ROOM_PYRAMIND_PLUNDER</code></sub></td><td>Master</td><td><code>29045</code></td><td><code>EMOTE_102</code></td><td>Pharaoh&#x27;s sceptre; full Menaphite robes</td><td>Disabled/TODO; item checks are not implemented in the supplied source.</td></tr>
<tr><td><strong>Top of Watchtower</strong><br><sub><code>TOP_WATCHTOWER</code></sub></td><td>Master</td><td><code>29057</code></td><td><code>EMOTE_109</code></td><td>Not defined</td><td>Disabled/TODO: EMOTE_109 has no implemented item requirements in the supplied source.</td></tr>
</tbody>
</table>

---

## Runtime behavior

1. The map or server-side replacement must place the controller ID listed in `StashUnit`.
2. `StashUnitObject` registers Build/Search handling from `StashUnit.getMap().keySet()`.
3. Building records the unit in the player’s `stashes` map and sets the controller object’s varbit to `1`.
4. Login restoration sets the same varbit for every unit already present in the player’s saved STASH map.
5. The unbuilt and built child objects should not be used as enum keys because they do not expose the controller varbit.

### Falador Party Room test

```text
::objvar 28972 0
::objvar 28972 1
```

Expected forms:

```text
0 → 6657  Inconspicuous bush (easy)
1 → 15943 STASH (easy)
```

### Edgeville general store test

```text
::objvar 29005 0
::objvar 29005 1
```

Expected forms:

```text
0 → 16018 Inconspicuous bush (medium)
1 → 16019 STASH (medium)
```

---

## Maintenance checklist

- Store only morph-controller IDs in `StashUnit`.
- Verify `ObjectDefinitions.get(controllerId).getVarbitId()` is not `-1`.
- Confirm the controller’s morph array contains the intended unbuilt and built child objects.
- Keep each STASH tier aligned with the mapped `EmoteClue` level.
- Keep disabled entries mapped to `null` until their `EmoteClue` implementation is complete.
- Update this document whenever object IDs, accepted item variants, or clue mappings change.