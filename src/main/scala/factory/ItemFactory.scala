package cl.uchile.dcc
package factory

import items.*
import scala.util.Random

/** Factory interface for creating weapons and potions */
trait ItemFactory:
  def createSword(name: String = "Iron Sword"): Sword
  def createDagger(name: String = "Iron Dagger"): Dagger
  def createBow(name: String = "Short Bow"): Bow
  def createWand(name: String = "Magic Wand"): Wand
  def createStaff(name: String = "Oak Staff"): Staff
  def createHealingPotion(name: String = "Healing Potion"): HealingPotion
  def createManaPotion(name: String = "Mana Potion"): ManaPotion
  def createRandomWeapon(random: Random = new Random()): Weapon
  def createRandomPotion(random: Random = new Random()): Potion

/** Concrete implementation of ItemFactory providing default item stats */
class ConcreteItemFactory extends ItemFactory:

  override def createSword(name: String = "Iron Sword"): Sword =
    new Sword(name, attackPoints = 25, weight = 10)

  override def createDagger(name: String = "Iron Dagger"): Dagger =
    new Dagger(name, attackPoints = 15, weight = 5)

  override def createBow(name: String = "Short Bow"): Bow = 
    new Bow(name, attackPoints = 20, weight = 8)

  override def createWand(name: String = "Magic Wand"): Wand =
    new Wand(name, attackPoints = 5, magicAttackPoints = 25, weight = 4)

  override def createStaff(name: String = "Oak Staff"): Staff =
    new Staff(name, attackPoints = 8, magicAttackPoints = 30, weight = 6)

  override def createHealingPotion(name: String = "Healing Potion"): HealingPotion =
    new HealingPotion(name)

  override def createManaPotion(name: String = "Mana Potion"): ManaPotion =
    new ManaPotion(name)

  override def createRandomWeapon(random: Random = new Random()): Weapon =
    random.nextInt(5) match
      case 0 => createSword()
      case 1 => createDagger()
      case 2 => createBow()
      case 3 => createWand()
      case _ =>; createStaff()

  override def createRandomPotion(random: Random = new Random()): Potion =
    random.nextInt(2) match
      case 0 => createHealingPotion()
      case _ =>  createManaPotion()