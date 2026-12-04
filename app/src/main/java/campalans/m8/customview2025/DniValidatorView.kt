package campalans.m8.customview2025

import android.content.Context
import android.graphics.PorterDuff
import android.text.Editable
import android.text.TextWatcher
import android.util.AttributeSet
import android.view.View
import android.widget.EditText
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import java.util.regex.Pattern


class DniValidatorView(context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {


    var successColor: Int
    var errorColor: Int

    lateinit var tvErrorCode: TextView
    lateinit var etDni: EditText

    lateinit var CustomView: View

    init {
        inflate(context, R.layout.password_validator, this)

        tvErrorCode = findViewById<TextView>(R.id.tvErrorCode)
        etDni = findViewById<EditText>(R.id.etMail)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DniValidator)
        tvErrorCode.text = attributes.getString(R.styleable.DniValidator_errorText)
        errorColor = attributes.getColor(
            R.styleable.DniValidator_lineaErrorColor,
            ContextCompat.getColor(context, R.color.green)
        )
        successColor = attributes.getColor(
            R.styleable.DniValidator_lineaValidColor,
            ContextCompat.getColor(context, R.color.red)
        )
        attributes.recycle()
        etDni.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    private val dniPattern = Pattern.compile("^[0-9]{8}[TRWAGMYFPDXBNJZSQVHLCKE]$")



    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        val entrada = s?.toString()?.trim()?.uppercase() ?: ""
        val formatValid = dniPattern.matcher(entrada).matches()

        val dniValid = if (formatValid) {
            val numeroDni = entrada.substring(0, 8).toInt()
            val lletraEntrada = entrada[8]
            lletraEntrada == calcularLetraDni(numeroDni)
        } else {
            false
        }

        if (dniValid) {
            tvErrorCode.visibility = View.INVISIBLE
            etDni.background.setColorFilter(successColor, PorterDuff.Mode.SRC_IN)
        } else {
            tvErrorCode.visibility = View.VISIBLE
            etDni.background.setColorFilter(errorColor, PorterDuff.Mode.SRC_IN)
        }
    }
    private fun calcularLetraDni(numeroDni: Int): Char {
        val lletras = "TRWAGMYFPDXBNJZSQVHLCKE"
        return lletras[numeroDni % 23]
    }
}