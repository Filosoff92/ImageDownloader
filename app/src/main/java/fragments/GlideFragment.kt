package com.example.imagedownloader.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.imagedownloader.databinding.FragmentGlideBinding

class GlideFragment : Fragment() {

    private var _binding: FragmentGlideBinding? = null
    private val binding get() = _binding!!

    private val catUrl =
        "https://images.unsplash.com/photo-1573865526739-10659fec78a5?w=900"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGlideBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Glide.with(this)
            .load(catUrl)
            .transition(DrawableTransitionOptions.withCrossFade())
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .into(binding.glideImageView)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
