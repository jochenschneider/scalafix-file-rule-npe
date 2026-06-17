package fix

import scalafix.v1._

class MyRule extends SyntacticRule("MyRule") {
  override def fix(implicit doc: SyntacticDocument): Patch = Patch.empty
}

// A plain companion object with no `extends` clause is enough to trigger the crash.
object MyRule
