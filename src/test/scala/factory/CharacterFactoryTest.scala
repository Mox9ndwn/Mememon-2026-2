package cl.uchile.dcc
package factory

import munit.FunSuite
import units.*
import scala.util.Random

class CharacterFactoryTest extends FunSuite:
  test("CharacterFactory should create concrete characters with equipped weapons and default actions") {
    val factory: CharacterFactory = new ConcreteCharacterFactory()

    val knight = factory.createKnight()
    assertEquals(knight.name, "Sir Lancelot")
    assert(knight.weaponSlot.isDefined)
    assert(knight.actions.nonEmpty)

    val blackMage = factory.createBlackMage()
    assertEquals(blackMage.maxMp, 80)
    assert(blackMage.findAction("Thunder").isDefined)
  }

  test("CharacterFactory should create random characters using random seed") {
    val factory: CharacterFactory = new ConcreteCharacterFactory()
    val rng = new Random(42)

    val unit = factory.createRandomCharacter(rng)
    assert(unit.isInstanceOf[GameUnit])
  }
