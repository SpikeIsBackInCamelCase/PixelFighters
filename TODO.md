# TODO: Balance Advantage System with Items and Skills

## Overview
Retain stacking multipliers for strategic depth. Balance via stats, items, and skills. Integrate items into champions, add simple skills, and test with scenarios.

## Steps
- [x] Update Item.java: Add fields for effects (attackBoost, defenseBoost, multiplierModifier, specialEffect).
- [x] Update Inventory.java: Add equipItem and unequipItem methods.
- [x] Update Champion.java: Add inventory, equippedItems, skills fields; integrate item effects and skills into findAdvantage and attack; add skill activation methods.
- [x] Create Ability.java: New class for structured skills with check() and postCheck() shells.
- [x] Update AbilityItemGuide.txt: Reflect Ability class changes and TODOs for integration.
- [X] Refactor Champion.java: Change skills from String[] to Arraylist<Ability>, update activateSkill to use Ability methods.
- [ ] Update ChampionHandler.java: Optionally add basic scenario logic (e.g., multiplier caps). <-- NO NEED, this game is singleplayer
- [x] Update Test.java: Create balance test for all matchups.
- [x] Run tests and analyze balance results: Created BalanceAnalysis.txt with detailed suggestions and themed item ideas.
