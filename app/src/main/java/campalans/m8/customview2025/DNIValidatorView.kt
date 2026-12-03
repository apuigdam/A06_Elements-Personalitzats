package campalans.m8.customview2025

import android.content.Context
import android.content.res.ColorStateList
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


class DNIValidatorView (context: Context, attrs: AttributeSet) : RelativeLayout(context, attrs),
    TextWatcher {

    var successColor: Int
    var errorColor: Int
    lateinit var tvErrorDNI: TextView
    lateinit var etDNI: EditText

    init {
        inflate(context, R.layout.dni_validator, this)

        tvErrorDNI = findViewById<TextView>(R.id.tvErrorDNI)
        etDNI = findViewById<EditText>(R.id.etDNI)

        val attributes = context.obtainStyledAttributes(attrs, R.styleable.DNIValidator)
        tvErrorDNI.text = attributes.getString(R.styleable.DNIValidator_textError)
        errorColor = attributes.getColor(R.styleable.DNIValidator_underlineErrorColor, ContextCompat.getColor(context, R.color.red))
        successColor = attributes.getColor(R.styleable.DNIValidator_underlineSuccessColor, ContextCompat.getColor(context, R.color.green))
        attributes.recycle()
        etDNI.addTextChangedListener(this)
    }

    override fun afterTextChanged(s: Editable?) {
    }

    override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
    }

    override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {

        val pattern = Pattern.compile("^[0-9]{8}[a-zA-Z]$")
        val matcher = pattern.matcher(s.toString())
        val valid = matcher.matches()
        if (valid) {
            val LletresDNI = arrayOf("T", "R", "W", "A", "G", "M", "Y", "F", "P", "D", "X", "B",
                                    "N", "J", "Z", "S", "Q", "V", "H", "L", "C", "K", "E")
            val numDNI: Int = etDNI.text.substring(0,8).toInt()
            val lletraDNI: String = etDNI.text.substring(8,9).uppercase()
            val lletraCorresponent: Int = (numDNI % 23)

            if (LletresDNI[lletraCorresponent] == lletraDNI) {
                tvErrorDNI.visibility = View.INVISIBLE
                etDNI.backgroundTintList = ColorStateList.valueOf(successColor)
            } else {
                tvErrorDNI.visibility = View.VISIBLE
                etDNI.backgroundTintList = ColorStateList.valueOf(errorColor)
            }
        } else {
            tvErrorDNI.visibility = View.VISIBLE
            etDNI.backgroundTintList = ColorStateList.valueOf(errorColor)
        }
    }
}