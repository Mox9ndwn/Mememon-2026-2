package cl.uchile.dcc
package observer

import scala.collection.mutable.ListBuffer

/** Represents an observer that reacts to state changes in a Subject */
trait Observer:
  def update(subject: Subject): Unit

/** Represents an entity that can be observed by multiple Observers */
trait Subject:
  def observers: List[Observer]
  def addObserver(observer: Observer): Unit
  def removeObserver(observer: Observer): Unit
  def notifyObservers(): Unit
  
/** Base class providing observer registration and notification logic */
abstract class AbstractSubject extends Subject:
  private val _observers: ListBuffer[Observer] = ListBuffer()

  override def observers: List[Observer] = _observers.toList

  override def addObserver(observer: Observer): Unit =
    if !_observers.contains(observer) then _observers += observer

  override def removeObserver(observer: Observer): Unit =
    _observers -= observer

  override def notifyObservers(): Unit =
    for obs <- _observers do
      obs.update(this)