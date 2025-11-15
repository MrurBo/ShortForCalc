package me.mrurbo.shortforcalc

import io.papermc.paper.command.brigadier.BasicCommand
import io.papermc.paper.command.brigadier.CommandSourceStack
import org.jspecify.annotations.NullMarked
import com.github.keelar.exprk.Expressions
import java.math.BigDecimal

@NullMarked
class CalcCommand : BasicCommand {
    override fun execute(source: CommandSourceStack, args: Array<out String>) {
        var eval = ""
        for (item in args) {
            eval = eval + item
        }
        val expr = Expressions()
        expr.addFunction("sqrt") { args ->
            val x = args[0].toDouble()
            BigDecimal.valueOf(Math.sqrt(x))
        }
        expr.addFunction("cos") { args ->
            val x = args[0].toDouble()
            BigDecimal.valueOf(Math.cos(x))
        }
        expr.addFunction("sin") { args ->
            val x = args[0].toDouble()
            BigDecimal.valueOf(Math.sin(x))
        }
        expr.addFunction("atan") { args ->
            val x = args[0].toDouble()
            BigDecimal.valueOf(Math.atan(x))
        }
        expr.addFunction("atan2") { args ->
            val x = args[0].toDouble()
            val y = args[1].toDouble()
            BigDecimal.valueOf(Math.atan2(x,y))
        }
        source.sender.sendMessage(expr.evalToString(eval))
    }
}