package cl.uchile.dcc
package player

import munit.FunSuite
import units.Knight
import observer.{Observer, Subject}

class MockPlayerObserver extends Observer:
  var notifiedSubject: Option[Subject] = None
  override def update(subject: Subject): Unit =
    notifiedSubject = Some(subject)

class PlayerObserverTest extends FunSuite:

  test("Player should notify observers when its team is defeated") {
    val knight = new Knight("Ramza", maxHp = 50, defense = 0, weight = 10)
    val player = new Player("Player 1", List(knight))
    val observer = new MockPlayerObserver()

    player.addObserver(observer)
    assertEquals(observer.notifiedSubject, None)

    // Defeat the only unit in the player's team
    knight.receiveAttack(100)
    assert(player.isDefeated)

    // Checking defeat status triggers notification to observers
    player.checkDefeat()
    assertEquals(observer.notifiedSubject, Some(player))
  }
