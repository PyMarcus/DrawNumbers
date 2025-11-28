package com.example.numbersdrawer

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.fragment.NavHostFragment
import com.example.numbersdrawer.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val binding by lazy{
        ActivityMainBinding.inflate(layoutInflater)
    }
    private val navController by lazy {
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fcvContent) as? NavHostFragment
        navHostFragment?.navController
    }

    private val viewModel: DrawViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContentView(binding.root)

        eventListener()

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun eventListener(){
        with(binding){
            btnDraw.setOnClickListener {
                when(btnDraw.text){
                    getString(R.string.drawer)->{
                        navController?.navigate(R.id.action_drawerSettingsFragment_to_resultDrawFragment)
                        viewModel.setDrawNumbersList()
                        btnDraw.apply{
                            text = getString(R.string.drawer_again)
                            setCompoundDrawablesRelativeWithIntrinsicBounds(null, null,
                                AppCompatResources.getDrawable(this@MainActivity, R.drawable.reload), null)

                        }
                    }
                    getString(R.string.drawer_again)->{
                        navController?.popBackStack()
                        btnDraw.apply{
                            text = getString(R.string.drawer)

                            setCompoundDrawablesRelativeWithIntrinsicBounds(null, null,
                                AppCompatResources.getDrawable(this@MainActivity, R.drawable.next), null)

                        }
                    }

                }
            }
        }
    }


}