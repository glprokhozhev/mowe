package com.mtanrek.mowe

import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Toast.makeText(this@MainActivity, "gl.prokhozhev@yandex.ru", Toast.LENGTH_SHORT).show()

        var result : Long
        var add : Long
        var action : String
        var texted : String

        result = 0
        add = 0
        action = ""

        val t_result = findViewById(R.id.t_result) as TextView
        val t_add = findViewById(R.id.t_add) as TextView
        val t_action = findViewById(R.id.t_action) as TextView
        t_add.text = "0 р."
        t_result.text = "0 р."
        t_action.text = ""

        // todo: написать обработчик кнопки 0
        val b_0 = findViewById(R.id.b_0) as Button
        b_0.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            //t_add.text = t_add.text ^ "0"
            add = add*10
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 1
        val b_1 = findViewById(R.id.b_1) as Button
        b_1.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 1
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 2
        val b_2 = findViewById(R.id.b_2) as Button
        b_2.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 2
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 3
        val b_3 = findViewById(R.id.b_3) as Button
        b_3.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 3
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 4
        val b_4 = findViewById(R.id.b_4) as Button
        b_4.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 4
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 5
        val b_5 = findViewById(R.id.b_5) as Button
        b_5.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 5
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 6
        val b_6 = findViewById(R.id.b_6) as Button
        b_6.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 6
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 7
        val b_7 = findViewById(R.id.b_7) as Button
        b_7.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 7
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 8
        val b_8 = findViewById(R.id.b_8) as Button
        b_8.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 8
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 9
        val b_9 = findViewById(R.id.b_9) as Button
        b_9.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*10 + 9
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки 00
        val b_00 = findViewById(R.id.b_00) as Button
        b_00.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            add = add*100
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }
        // todo: написать обработчик кнопки плюс
        val b_plus = findViewById(R.id.b_plus) as Button
        b_plus.setOnClickListener {
            action = "+"
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }

        val b_minus = findViewById(R.id.b_minus) as Button
        b_minus.setOnClickListener {
            action = "-"
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString()  + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString()  + " р."
                }
                "I" -> {
                    t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString()  + " р."
                }
            }
        }

        val b_eq = findViewById(R.id.b_eq) as Button
        b_eq.setOnClickListener {
            //Toast.makeText(this@MainActivity, "Hi!", Toast.LENGTH_SHORT).show()
            //texted = t_result.text as String

            //добавить значение адд в результат
            //адд к текствью со значком плюс

            //if (texted == "0") {
            //    t_result.text = add.toString()
            //} else {
            //    if (add.toString() == "0") {
            //        t_result.text = texted
            //    } else {
            //        t_result.text = texted + " + " + add.toString()
            //    }
            //}

            when (action) {
                "+" -> {
                    result = result + add
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                "-" -> {
                    result = result - add
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                "I" -> {
                    result = result + (add / 3.24).toLong()
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                "II" -> {
                    result = result + 2*((add / 5.13).toLong())
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                "V" -> {
                    result = result + 5*((add / 6.45).toLong())
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                "X" -> {
                    result = result + 10*((add / 5.65).toLong())
                    t_result.text = result.toString() + " р."
                    add = 0
                    action = ""
                    t_add.text = "0 р."
                }
                else -> {
                }
            }


        }

        // todo: написать обработчик кнопки 1 р

        val b_I = findViewById(R.id.b_I) as Button
        b_I.setOnClickListener {
            action = "I"
            t_add.text =  "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
        }
        // todo: написать обработчик кнопки 2 р

        val b_II = findViewById(R.id.b_II) as Button
        b_II.setOnClickListener {
            action = "II"
            t_add.text =  "+" + (2*((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
        }
        // todo: написать обработчик кнопки 5 р

        val b_V = findViewById(R.id.b_V) as Button
        b_V.setOnClickListener {
            action = "V"
            t_add.text =  "+" + (5*((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
        }
        // todo: написать обработчик кнопки 10 р

        val b_X = findViewById(R.id.b_X) as Button
        b_X.setOnClickListener {
            action = "X"
            t_add.text =  "+" + (10*((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
        }

        // todo: написать обработчик кнопки BKSP
        val b_bksp = findViewById(R.id.b_bksp) as ImageButton
        b_bksp.setOnClickListener {
            //Toast.makeText(this@MainActivity, R.string.toast_cleared, Toast.LENGTH_SHORT).show()
            add = add / 10
            when (action) {
                "+" -> {
                    t_add.text = "+" + add.toString() + " р."
                }
                "-" -> {
                    t_add.text = "-" + add.toString() + " р."
                }
                "I" -> {
                    t_add.text = "+" + (add / 3.24).toLong().toString() + " р. (" + add.toString() + " г)"
                }
                "II" -> {
                    t_add.text = "+" + (2 * ((add / 5.13).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "V" -> {
                    t_add.text = "+" + (5 * ((add / 6.45).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                "X" -> {
                    t_add.text = "+" + (10 * ((add / 5.65).toLong())).toString() + " р. (" + add.toString() + " г)"
                }
                else -> {
                    t_add.text = add.toString() + " р."
                }
            }
        }
        // todo: написать обработчик кнопки AC
        val b_AC = findViewById(R.id.b_AC) as ImageButton
        b_AC.setOnClickListener {
            Toast.makeText(this@MainActivity, R.string.toast_cleared, Toast.LENGTH_SHORT).show()
            result = 0
            add = 0
            action = "+"
            t_add.text = "0 р."
            t_result.text = "0 р."
        }






    }
}