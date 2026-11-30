package cl.uchile.dcc
package factory

import munit.FunSuite
import items.*
import scala.util.Random

class ItemFactoryTest extends FunSuite:

  test("ItemFactory should create concrete weapons and potions with default stats") {
    val factory: ItemFactory = new ConcreteItemFactory()

    val sword = factory.createSword()
    assertEquals(sword.attackPoints, 25)
    assertEquals(sword.weight, 10)

    val wand = factory.createWand()
    assertEquals(wand.magicAttackPoints, 25)

    val potion = factory.createHealingPotion()
    assertEquals(potion.name, "Healing Potion")
  }

  test("ItemFactory should generate random weapons and potions using random seed") {
    val factory: ItemFactory = new ConcreteItemFactory()
    val rng = new Random(42)

    val randomWeapon = factory.createRandomWeapon(rng)
    assert(randomWeapon.isInstanceOf[Weapon])

    val randomPotion = factory.createRandomPotion(rng)
    assert(randomPotion.isInstanceOf[Potion])
  }