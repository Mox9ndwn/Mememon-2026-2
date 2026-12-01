package cl.uchile.dcc
package controller

import actions.{Action, Target}
import combat.TurnScheduler
import exceptions.GameRuleException
import units.GameUnit
import observer.{Observer, Subject}
import player.Player
import scala.collection.mutable.ListBuffer
import factory.{CharacterFactory, ConcreteCharacterFactory, ItemFactory, ConcreteItemFactory}
import scala.util.Random


/** Manages the overarching game flow, turn scheduling, action delegation, and game over status.
 * Acts as a client to CharacterFactory and ItemFactory. */
class GameController(
                      val characterFactory: CharacterFactory = new ConcreteCharacterFactory(),
                      val itemFactory: ItemFactory = new ConcreteItemFactory()
                    ) extends Observer:

  private val scheduler = new TurnScheduler()
  private val _players: ListBuffer[Player] = ListBuffer()

  private var _lastErrorMessage: Option[String] = None
  private var _isGameOver: Boolean = false
  private var _gameOverMessage: Option[String] = None

  def lastErrorMessage: Option[String] = _lastErrorMessage
  def isGameOver: Boolean = _isGameOver
  def gameOverMessage: Option[String] = _gameOverMessage
  def players: List[Player] = _players.toList

  /** Returns an immutable list of units currently in the game */
  def units: List[GameUnit] = scheduler.units

  /** Initialises a game setup with two players and randomly generated teams and resources */
  def initRandomGame(player1Name: String = "Player 1", player2Name: String = "Player 2", teamSize: Int = 3, random: Random = new Random()): (Player, Player) =
    resetGame()
    val p1 = new Player(player1Name)
    val p2 = new Player(player2Name)
    
    for _ <- 1 to teamSize do
      p1.addUnit(characterFactory.createRandomCharacter(random))
      p2.addUnit(characterFactory.createRandomCharacter(random))
      
    addPlayer(p1)
    addPlayer(p2)

    (p1, p2)

  /** Adds a player to the game, registers all their units to the scheduler, and observes the player */
  def addPlayer(player: Player): Unit =
    if !_players.contains(player) then
      _players += player
      player.addObserver(this)
      for u <- player.units do
        addUnit(u)
      player.checkDefeat()

  /** Adds a unit to the game and scheduler */
  def addUnit(unit: GameUnit): Unit =
    scheduler.addUnit(unit)

  /** Removes a unit from the game and scheduler */
  def removeUnit(unit: GameUnit): Unit =
    scheduler.removeUnit(unit)

  /** Returns the unit currently taking its turn, if any */
  def currentTurnUnit: Option[GameUnit] =
    scheduler.currentTurnUnit

  /** Advances the game to the next turn by resetting the current unit and progressing action bars */
  def nextTurn(): Option[GameUnit] =
    if _isGameOver then
      None
    else
      currentTurnUnit.foreach(scheduler.resetActionBar)
      while scheduler.currentTurnUnit.isEmpty && units.nonEmpty do
        scheduler.increaseAllActionBars(1)
      scheduler.currentTurnUnit


  /** Returns all available actions for a specific unit */
  def availableActions(unit: GameUnit): List[Action] =
    unit.actions

  /** Executes an action performed by a source until targeting an entity, safely handling rule violations */
  def performAction(source: GameUnit, action: Action, target: Target): Boolean =
    if _isGameOver then
      _lastErrorMessage = Some("Action cannot be performed because the game is over")
      false
    else
      try
        source.doAction(action, target)
        _lastErrorMessage = None
        // Check if any player's team has been defeated after the action
        for p <- _players do
          p.checkDefeat()
        true
      catch
        case ex: GameRuleException =>
          _lastErrorMessage = Some(ex.getMessage)
          false

  /** Observer update method triggered when a Player is defeated */
  override def update(subject: Subject): Unit =
    subject match
      case player: Player if player.isDefeated =>
        _isGameOver = true
        _gameOverMessage = Some(s"Game Over: Player '${player.name}' has been defeated!")
      case _ => ()

  /** Resets the game to its initial empty state */
  def resetGame(): Unit =
    _lastErrorMessage = None
    _isGameOver = false
    _gameOverMessage = None
    _players.clear()
    for u <- scheduler.units do
      scheduler.removeUnit(u)