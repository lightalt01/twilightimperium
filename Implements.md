## Implements - in order (generally) of what will be added

## 1. The Galaxy Map & Planets

* **Tile Grid:** A map of connected hex tiles representing star systems, with Mecatol Rex in the center and each player's Home System on the outer edge. (DONE!!)
* **Connections & Adjacency:** Systems count as adjacent if they touch along an edge, share a matching Wormhole (Alpha to Alpha, Beta to Beta), or are linked by Hyperlane lines (used to balance 3- to 5-player maps).
* **Space Hazards (Anomalies):** (DONE!! at least for mention in Planet)
  * **Asteroid Fields:** Ships cannot enter or move through.
  * **Supernovas:** Completely impassable.
  * **Nebulas:** Ships must stop as soon as they enter, can only move 1 space when leaving, and defenders get +1 to Space Combat rolls.
  * **Gravity Rifts:** Ships leaving or passing through get +1 movement, but each ship must roll a 10-sided die—on a 1–3, the ship (and anything it carries) is destroyed.
* **Planets:** Each planet tracks:
  * Owner (or uncontrolled)
  * Status: **Ready** (usable) or **Exhausted** (spent for the round)
  * **Resource** value (buying units and technology)
  * **Influence** value (buying Command Tokens and voting)
  * Planet trait (Cultural, Hazardous, Industrial, or None)
  * **Tech Specialty** icon (Biotic, Warfare, Propulsion, Cybernetic, or None)
* **The Custodians Token:** Starts on Mecatol Rex and keeps the Agenda Phase locked. The first player to land ground troops on Mecatol Rex must spend 6 Influence to remove it and immediately gain 1 Victory Point.


## 2. Players, Pieces & Information Rules

* **Command Sheet:** Tracks each player's **Command Tokens** split across three pools:
  * **Tactic Pool:** Spent to activate systems on the map.
  * **Fleet Pool:** Caps how many non-fighter ships a player can have in any single system.
  * **Strategy Pool:** Spent to copy other players' Strategy Cards.
* **Piece Limits:** Every player has a strict cap on plastic pieces:
  * 1 Flagship
  * 2 War Suns
  * 4 Carriers
  * 5 Dreadnoughts
  * 8 Cruisers
  * 8 Destroyers
  * 6 PDS cannons
  * 3 Space Docks
  * 16 Command Tokens
  * *Unlimited tokens:* Fighters, Infantry, and Trade Goods.
* **Economy Counters:**
  * **Trade Goods:** Spendable as 1 Resource or 1 Influence (cannot be used for voting).
  * **Commodities:** Worthless to the owner until traded to another player, at which point they immediately turn into Trade Goods for the receiver.
* **Public vs. Hidden Information:**
  * **Everyone sees:** The map, Victory Points, Command Sheets, Strategy Cards, Trade Goods/Commodities, planet status, active Laws, scored Objectives, and how many cards each player holds.
  * **Only the owner sees:** Unscored Secret Objectives, Action Cards in hand, and Promissory Notes in hand.
  * **Nobody sees:** Undrawn decks and discard piles (unless a card explicitly allows inspection).

---

## 3. Card Timing & Rule-Breaking Rules

* **Card Text Wins:** If a faction ability, technology, or card contradicts a basic rule, the card wins. If one rule says a player *can* do something and another says they *cannot*, **"cannot" always wins**.
* **"When" and "After" Reactions:** Every major game action creates two reaction moments—one right before it happens ("When...") and one right after ("After..."). Players take turns clockwise starting with the active player (or Speaker during voting) to play Action Cards or trigger abilities. The moment ends only after everyone passes in a row.
* **No Double-Dipping:** A player cannot play two copies of the same Action Card (or trigger the same named ability twice) during the same reaction moment.
* **Canceling Cards (*Sabotage*):** Playing an Action Card opens an immediate chance for others to cancel it with *Sabotage*—and another player can play *Sabotage* to cancel that *Sabotage*.

---

## 4. Game Setup

1. **Seating & Speaker:** Seat players in clockwise order and choose a starting Speaker.
2. **Faction Picks:** Each player chooses 1 of the 17 factions, receiving that faction's Home System, starting units, starting technologies, Commodity limit, unique Flagship, and special abilities.
3. **Map Building:** Either load a pre-built map for the player count or run the tile-drafting phase (players place tiles clockwise, then back counterclockwise, without putting two anomalies or matching wormholes next to each other unless unavoidable).
4. **Decks & Starting Tokens:**
   * Deal 5 face-down Stage I Public Objectives (flip 2 face-up).
   * Deal 5 face-down Stage II Public Objectives.
   * Deal 2 Secret Objectives to each player (keep 1, shuffle the rest back).
   * Shuffle Action and Agenda decks.
   * Give each player 3 Tactic, 3 Fleet, and 2 Strategy tokens (subject to faction overrides).

---

## 5. The Four Round Phases

Rounds repeat these four phases until someone reaches 10 Victory Points (or 14 in a long game):

### Phase 1: Strategy Phase
* Starting with the Speaker, players take turns drafting 1 of the 8 Strategy Cards (2 cards each in 3- or 4-player games).
* Place 1 Trade Good on each unpicked card for future rounds.
* Lowest Strategy Card number goes first in the Action Phase.

### Phase 2: Action Phase
Players take turns in Strategy Card number order doing one of four things:
* **Tactical Action:** Activate a system to move, fight, invade, and build.
* **Strategic Action:** Flip one of your Strategy Cards to use its primary ability; every other player then gets a chance clockwise to pay 1 Strategy Token to use its secondary ability.
* **Component Action:** Use any card or ability specifically labeled `"ACTION:"`.
* **Pass:** Allowed only after all of your Strategy Cards have been used. Once everyone passes, the phase ends.

### Phase 3: Status Phase (8 Steps in Order)
1. **Score Objectives:** In turn order, each player may score up to 1 Public Objective and 1 Secret Objective (scoring Public Objectives requires controlling all of your own Home System planets).
2. **Reveal Public Objective:** Flip the next hidden Public Objective (Stage I first, then Stage II).
3. **Draw Action Cards:** In turn order, draw 1 Action Card (discard down to the 7-card hand limit immediately).
4. **Remove Command Tokens:** Take all Command Tokens off the map back into player supplies.
5. **Gain & Redistribute Tokens:** Gain 2 Command Tokens and freely rearrange all tokens across Tactic, Fleet, and Strategy pools (destroy excess ships immediately if a Fleet Pool shrinks).
6. **Ready Cards:** Ready all exhausted planets and cards.
7. **Repair Units:** Repair all damaged ships.
8. **Return Strategy Cards:** Return Strategy Cards to the common play area.

### Phase 4: Agenda Phase (Skipped Until Mecatol Rex Is Claimed)
* Reveal and resolve **2 Agenda cards** one by one:
  1. Allow "When revealed" cancellations (*Veto*, *Quash*, etc.).
  2. Allow "After revealed" predictions (**Riders**, which block that player from voting).
  3. Starting left of the Speaker, each player either abstains or exhausts planets to cast votes (1 vote per Influence) for a valid outcome (For/Against, Elect Player, Elect Planet, Elect Law, etc.).
  4. Highest total wins; the **Speaker breaks all ties** (including 0–0 ties).
  5. Apply the result: **Directives** happen once and discard; **Laws** stay in play as permanent rule changes until repealed.
* After both votes finish, ready all players' planets.

---

## 6. Tactical Actions (The Core Turn Loop)

When a player takes a Tactical Action, enforce these five steps in exact order:

| Step | What Happens |
| :--- | :--- |
| **1. Activate** | Spend 1 Tactic Token and place it in any system that does not already have one of your tokens. |
| **2. Move** | Pull ships from any system *without* your Command Token that can reach the active system. Ships cannot fly through enemy ships, and ships with **Capacity** can pick up Fighters and Ground Forces along the way. Check Gravity Rifts and Fleet limits. Afterward, any player with **Space Cannon** (PDS) in range may fire at the incoming fleet. |
| **3. Space Combat** | If two players have ships in the system, fight in rounds until one side is gone or retreats:<br>- **Anti-Fighter Barrage** fires in Round 1 only (hits must go to enemy Fighters).<br>- Defender, then attacker, may announce a **Retreat** to an adjacent system with friendly units/planets and no enemy ships.<br>- Both sides roll 10-sided dice for each ship and assign hits simultaneously (ships with **Sustain Damage** can absorb 1 hit before being destroyed, opening a window for *Direct Hit* cards).<br>- Surviving retreating ships leave and place a Command Token in the retreat system. Destroy any excess Fighters/Infantry without enough Capacity once combat ends. |
| **4. Invade** | - Ships with **Bombardment** roll against enemy Ground Forces on planets (blocked by **Planetary Shield** unless a War Sun ignores it).<br>- Active player chooses which planets to drop Ground Forces onto (paying 6 Influence here if taking Mecatol Rex's Custodians Token).<br>- Defending PDS on targeted planets fire **Space Cannon Defense** at landing troops.<br>- Fight **Ground Combat** rounds on each contested planet until one side remains.<br>- If the attacker wins, they take the planet **exhausted** and destroy enemy Space Docks and PDS on it. |
| **5. Build** | Use Space Docks (or other Production units) in the active system to build units, paying with planet Resources and Trade Goods. Fighters and Infantry come 2-for-1 (using 2 production slots). A Space Dock sharing space with enemy ships is **blockaded** and can only build Ground Forces. Check piece, Fleet, and Capacity limits immediately. |

---

## 7. Strategy Cards, Tech & Upgrades

### The Strategy Cards
1. **Leadership:** *Primary:* Gain 3 Command Tokens + buy extra tokens (3 Influence each). *Secondary:* Buy tokens for 3 Influence each (costs 0 Strategy Tokens).
2. **Diplomacy:** *Primary:* Pick a non-Mecatol system you control; all other players place a Command Token there; ready 2 planets. *Secondary:* Ready 2 planets.
3. **Politics:** *Primary:* Give Speaker to someone else; draw 2 Action Cards; peek at top 2 Agendas and place each on top or bottom. *Secondary:* Draw 2 Action Cards.
4. **Construction:** *Primary:* Place a PDS or Space Dock on a planet you control, plus 1 extra PDS. *Secondary:* Place a Command Token in a system and build 1 PDS or Space Dock there.
5. **Trade:** *Primary:* Gain 3 Trade Goods; refill Commodities; pick players who get the Secondary for free. *Secondary:* Refill Commodities.
6. **Warfare:** *Primary:* Pick up 1 of your Command Tokens from the map; gain 1 token and rearrange your pools. *Secondary:* Build at 1 Space Dock in your Home System without activating it.
7. **Technology:** *Primary:* Research 1 tech, plus pay 6 Resources for a 2nd. *Secondary:* Pay 4 Resources to research 1 tech.
8. **Imperial:** *Primary:* Score 1 Public Objective; gain 1 VP if you hold Mecatol Rex, otherwise draw a Secret Objective. *Secondary:* Draw 1 Secret Objective (max 3 total, scored + unscored).

### Technology & Upgrades
* **Technology Prerequisites:** To unlock a colored tech or Unit Upgrade, check that the player owns enough prerequisite techs of the required colors. Players can exhaust a planet with a matching **Tech Specialty** icon to skip 1 prerequisite of that color.
* **Unit Upgrades:** Each player has their own unit stats for all 11 unit types; researching an upgrade (like *Carrier II* or *PDS II*) permanently updates that player's stats for that unit.

---

## 8. Deals, Trading & Promissory Notes

* **Neighbors:** Two players are neighbors if they share a system or occupy adjacent systems (including across Wormholes).
* **Trade Limits:**
  * **Action Phase:** The active player can make **1 trade per neighbor** on their turn (other players cannot trade with each other).
  * **Agenda Phase:** Any two players can make **1 trade per Agenda**, even if they aren't neighbors.
* **What Can Be Traded:** Any number of Trade Goods and Commodities (received Commodities become Trade Goods), plus up to **1 Promissory Note** per player per deal.
* **Binding vs. Non-Binding Deals:**
  * **Binding:** Any deal that can happen right now (like swapping Trade Goods or agreeing to refresh someone with *Trade*) must be enforced.
  * **Non-Binding:** Any promise about future turns (like "don't attack me next round") is not enforced—players are allowed to break it.
* **Promissory Notes:** Include the 4 standard notes (*Support for the Throne*, *Ceasefire*, *Trade Agreement*, *Political Secret*) and all 17 faction-specific notes, including automatic triggers (e.g., *Support for the Throne* grants 1 VP while held, but immediately returns to its owner and deducts 1 VP if the holder activates a system containing the owner's units).

---

## 9. Winning, Elimination & Faction Exceptions

* **Immediate Victory:** Hitting 10 Victory Points ends the game on the spot during the Action or Agenda Phase. During the Status Phase, players score in Strategy Card number order, so the first player in order to hit 10 VP wins immediately.
* **Elimination:** A player is eliminated if they have zero Ground Forces, zero planets, and zero units that can produce troops. Remove their remaining pieces and return their cards.
* **Major Rule-Breaking Factions:** Ensure individual factions can bend core restrictions:
  * **Clan of Saar:** Flying Space Docks that move like ships; can score Public Objectives without controlling their Home System.
  * **The Nekro Virus:** Cannot vote or research tech normally; predicts votes and destroys enemy units to copy tech.
  * **Emirates of Hacan:** Can trade with non-neighbors and trade Action Cards.
  * **The Naalu Collective:** Always goes first at initiative "0".
  * **The Arborec:** Infantry build units instead of Space Docks building Infantry.
  * **Mentak Coalition:** Steals a Trade Good whenever a neighbor with 3+ Trade Goods gains Trade Goods or trades.
  * **Ghosts of Creuss:** Lives in an off-map Home System linked by a unique Delta Wormhole.

---

## 10. Optional Expansion Features (*Prophecy of Kings*)

1. **Leaders:** Every faction gets 3 leaders—an **Agent** (reusable every round from turn 1), a **Commander** (passive bonus unlocked by meeting a goal, shareable via the *Alliance* Promissory Note), and a **Hero** (one-time superpower unlocked after scoring 3 Objectives).
2. **Mechs:** Tough Ground Forces (limit 4 per player) that can Sustain Damage and give each faction a unique ground ability.
3. **Exploration & Attachments:** Taking an uncontrolled planet lets you draw from its matching Exploration deck, permanently upgrading planets with bonus stats/abilities or awarding **Relic Fragments**.
4. **Relics:** Spending 3 matching Relic Fragments draws a powerful Relic card; fragments can also be traded between neighbors.
5. **Legendary Planets:** Special planets that grant a unique reusable ability card each round.
6. **7- and 8-Player Maps & Updated Cards:** Larger map rings, 7 extra factions (plus *Council Keleres*), and updated balance wording for several base-game Strategy Cards and technologies.
