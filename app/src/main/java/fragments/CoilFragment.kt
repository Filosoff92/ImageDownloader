package com.example.imagedownloader.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import coil.load
import coil.transform.RoundedCornersTransformation
import com.example.imagedownloader.databinding.FragmentCoilBinding

class CoilFragment : Fragment() {

    private var _binding: FragmentCoilBinding? = null
    private val binding get() = _binding!!

    private val foxUrl =
        "https://images.unsplash.com/photo-1474511320723-9a56873867b5?w=900"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCoilBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.coilImageView.load(foxUrl) {
            placeholder(android.R.drawable.progress_indeterminate_horizontal)
            error(android.R.drawable.stat_notify_error)
            crossfade(true)
            transformations(RoundedCornersTransformation(16f))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
