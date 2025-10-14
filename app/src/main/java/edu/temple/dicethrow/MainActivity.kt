package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fragment = supportFragmentManager.findFragmentById(R.id.fragmentContainerView)
        if ( fragment == null)
            supportFragmentManager
                .beginTransaction()
                .add(R.id.fragmentContainerView, DieFragment.newInstance(20))
                .commit()

        findViewById<Button>(R.id.rollDiceButton).setOnClickListener {
            (fragment as DieFragment).rollDie()
        }



//        val button: Button = findViewById<Button>(R.id.rollDiceButton)

//        val fragment: DieFragment  = getSupportFragmentManager().findFragmentById(R.id.fragmentContainerView) as DieFragment
//
//        button.setOnClickListener {
//            fragment.throwDie()
//        }
    }
}