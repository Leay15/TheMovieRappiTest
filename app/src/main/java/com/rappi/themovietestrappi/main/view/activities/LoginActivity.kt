package com.rappi.themovietestrappi.main.view.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.inputmethod.EditorInfo
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.rappi.themovietestrappi.R
import kotlinx.android.synthetic.main.activity_login.*

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        login_continue_button.isEnabled = false

        login_username_edit_text.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                login_continue_button.isEnabled = !s.isNullOrBlank()
                if (!s.isNullOrBlank()) {
                    login_username_edit_text.error = null
                }
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        login_username_edit_text.setOnEditorActionListener(
            TextView.OnEditorActionListener { _, actionId, event ->
                if (actionId == EditorInfo.IME_ACTION_DONE || event?.keyCode == KeyEvent.KEYCODE_ENTER) {
                    attemptContinue()
                    return@OnEditorActionListener true
                }
                false
            }
        )

        login_continue_button.setOnClickListener {
            attemptContinue()
        }
    }

    private fun attemptContinue() {
        val username = login_username_edit_text.text?.toString()?.trim().orEmpty()
        if (username.isBlank()) {
            login_username_edit_text.error = getString(R.string.login_username_required)
            login_username_edit_text.requestFocus()
            return
        }

        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
