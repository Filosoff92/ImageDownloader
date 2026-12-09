package com.example.imagedownloader

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.imagedownloader.databinding.ActivityMainBinding
import com.example.imagedownloader.fragments.CoilFragment
import com.example.imagedownloader.fragments.GlideFragment
import com.example.imagedownloader.fragments.PicassoFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            openFragment(GlideFragment())
        }

        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_glide -> openFragment(GlideFragment())
                R.id.nav_picasso -> openFragment(PicassoFragment())
                R.id.nav_coil -> openFragment(CoilFragment())
            }
            true
        }
    }

    private fun openFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
