package cl.uchile.dcc
package controller

import munit.FunSuite
import scala.util.Random

class GameControllerFactoryTest extends FunSuite:

  test("GameController should initialize a random game with two players and generated teams") {
    val controller = new GameController()
    val rng = new Random(42)

    val (p1, p2) = controller.initRandomGame("Hero Team", "Monster Team", teamSize = 3, random = rng)

    assertEquals(p1.name, "Hero Team")
    assertEquals(p2.name, "Monster Team")
    assertEquals(p1.units.length, 3)
    assertEquals(p2.units.length, 3)
    assertEquals(controller.players.length, 2)
    assertEquals(controller.units.length, 6)
  }
