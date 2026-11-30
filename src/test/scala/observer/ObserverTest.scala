package cl.uchile.dcc
package observer

import munit.FunSuite

class TestObserver extends Observer:
  var notified: Boolean = false
  override def update(subject: Subject): Unit =
    notified = true
    
class TestSubject extends AbstractSubject:
  def triggerChange(): Unit =
    notifyObservers()
    
class ObserverTest extends FunSuite:
  
  test("Subject should register, notify and unregister observers correctly") {
    val subject = new TestSubject()
    val observer = new TestObserver()
    
    subject.addObserver(observer)
    assertEquals(subject.observers.length, 1)
    
    subject.triggerChange()
    assert(observer.notified)
    
    subject.removeObserver(observer)
    assertEquals(subject.observers.length, 0)
  }
  