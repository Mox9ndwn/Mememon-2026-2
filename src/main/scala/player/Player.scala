package cl.uchile.dcc
package player

import units.GameUnit
import scala.collection.mutable.ListBuffer
import observer.AbstractSubject

/** Represents a player in the game who manages a team of units and notifies observers upon defeat */
class Player(val name: String, initialUnits: List[GameUnit] = List()) extends AbstractSubject:

  private val _units: ListBuffer[GameUnit] = ListBuffer.from(initialUnits)

  /** Returns an immutable list copy of the player's units */
  def units: List[GameUnit] = _units.toList

  /** Adds a unit to the player's team */
  def addUnit(unit: GameUnit): Unit = _units += unit

  /** A player is defeated if they have no units or all units are defeated */
  def isDefeated: Boolean = _units.isEmpty || _units.forall(_.isDefeated)

  /** Checks if the player is defeated and notifies observers if so */
  def checkDefeat(): Boolean =
    if isDefeated then
      notifyObservers()
      true
    else
      false