package cl.uchile.dcc
package controller

import munit.FunSuite
import player.Player
import units.{Knight, Enemy}
import actions.Attack
import items.Sword

class GameControllerObserverTest extends FunSuite:

  test("GameController should notify game over when a player's team is defeated") {
    val controller = new GameController()
    val knight = new Knight("Cloud", maxHp = 50, defense = 0, weight = 10)
    val sword = new Sword("Buster Sword", attackPoints = 100, weight = 10)
    knight.equip(sword)

    val goblin = new Enemy("Goblin", maxHp = 30, attack = 5, defense = 0, weight = 5)
    val attack = new Attack()
    knight.addAction(attack)

    val p1 = new Player("Player 1", List(knight))
    val p2 = new Player("Player 2", List(goblin))

    controller.addPlayer(p1)
    controller.addPlayer(p2)

    assert(!controller.isGameOver)
    assertEquals(controller.gameOverMessage, None)

    // Knight attacks Goblin causing lethal damage
    controller.performAction(knight, attack, goblin)

    // GameController must be notified that Player 2 has been defeated
    assert(controller.isGameOver)
    assert(controller.gameOverMessage.isDefined)
    assert(controller.gameOverMessage.get.contains("Player 2"))
  }

  test("GameController should prevent nextTurn when game is over") {
    val controller = new GameController()
    val knight = new Knight("Cecil", maxHp = 50, defense = 0, weight = 10)
    val p1 = new Player("Player 1", List(knight))

    // Empty player team is defeated immediately
    val emptyPlayer = new Player("Defeated Player", List())

    controller.addPlayer(p1)
    controller.addPlayer(emptyPlayer)

    assert(controller.isGameOver)
    // Attempting nextTurn when game is over returns None
    assertEquals(controller.nextTurn(), None)
  }