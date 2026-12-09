package com.example.imagedownloader.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.imagedownloader.databinding.FragmentPicassoBinding
import com.squareup.picasso.Callback
import com.squareup.picasso.Picasso

class PicassoFragment : Fragment() {

    private var _binding: FragmentPicassoBinding? = null
    private val binding get() = _binding!!

    private val dogUrl =
        "https://images.unsplash.com/photo-1552053831-71594a27632d?w=900"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPicassoBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        Picasso.get()
            .load(dogUrl)
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.stat_notify_error)
            .into(binding.picassoImageView, object : Callback {
                override fun onSuccess() {}

                override fun onError(e: Exception?) {}
            })
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
