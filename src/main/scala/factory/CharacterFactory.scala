package cl.uchile.dcc
package factory

import units.*
import items.*
import actions.*
import scala.util.Random


/** Factory interface for creating characters and enemies with equipped weapons and actions */
trait CharacterFactory:
  def createKnight(name: String = "Sir Lancelot"): Knight
  def createArcher(name: String = "Robin"): Archer
  def createThief(name: String = "Lupin"): Thief
  def createBlackMage(name: String = "Vivi"): BlackMage
  def createWhiteMage(name: String = "Rosa"): WhiteMage
  def createEnemy(name: String = "Goblin"): Enemy
  def createRandomCharacter(random: Random = new Random()): GameUnit

/** Concrete implementation of CharacterFactory using an ItemFactory to equip items */
class ConcreteCharacterFactory(itemFactory: ItemFactory = new ConcreteItemFactory) extends CharacterFactory:

  override def createKnight(name: String = "Sir Lancelot"): Knight =
    val knight = new Knight(name, maxHp = 100, defense = 15, weight = 20)
    knight.equip(itemFactory.createSword())
    knight.addAction(new Attack())
    knight.addAction(new Move())
    knight

  override def createArcher(name: String = "Robin"): Archer =
    val archer = new Archer(name, maxHp = 80, defense = 10, weight = 15)
    archer.equip(itemFactory.createBow())
    archer.addAction(new Attack())
    archer.addAction(new Move())
    archer

  override def createThief(name: String = "Lupin"): Thief =
    val thief = new Thief(name, maxHp = 75, defense = 8, weight = 10)
    thief.equip(itemFactory.createDagger())
    thief.addAction(new Attack())
    thief.addAction(new Move())
    thief

  override def createBlackMage(name: String = "Vivi"): BlackMage =
    val mage = new BlackMage(name, maxHp = 60, maxMp = 80, defense = 5, weight = 12)
    mage.equip(itemFactory.createWand())
    mage.addAction(new Attack())
    mage.addAction(new Thunder())
    mage.addAction(new Meteor())
    mage.addAction(new Move())
    mage

  override def createWhiteMage(name: String = "Rosa"): WhiteMage =
    val mage = new WhiteMage(name, maxHp = 70, maxMp = 90, defense = 6, weight = 12)
    mage.equip(itemFactory.createStaff())
    mage.addAction(new Attack())
    mage.addAction(new Heal())
    mage.addAction(new Purify())
    mage.addAction(new Move())
    mage

  override def createEnemy(name: String = "Goblin"): Enemy =
    val enemy = new Enemy(name, maxHp = 50, attack = 15, defense = 5, weight = 10)
    enemy.addAction(new Attack())
    enemy.addAction(new Move())
    enemy

  override def createRandomCharacter(random: Random = new Random()): GameUnit =
    random.nextInt(6) match
      case 0 => createKnight()
      case 1 => createArcher()
      case 2 => createThief()
      case 3 => createBlackMage()
      case 4 => createWhiteMage()
      case _ => createEnemy()