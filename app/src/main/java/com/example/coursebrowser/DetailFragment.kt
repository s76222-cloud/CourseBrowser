package com.example.coursebrowser

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.coursebrowser.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CourseViewModel by activityViewModels()

    companion object {
        private const val TAG = "Lc_Detail"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d(TAG, "onViewCreated")

        viewModel.selected.observe(viewLifecycleOwner) { course ->
            if (course == null) {
                binding.textDetail.text = getString(R.string.select_course)
            } else {
                val creditText = getString(R.string.credit_hours, course.credits)
                binding.textDetail.text = "${course.code}\n${course.name}\n$creditText"
            }
        }

        binding.btnClear.setOnClickListener {
            viewModel.clear()
        }
    }

    override fun onDestroyView() {
        Log.d(TAG, "onDestroyView")
        super.onDestroyView()
        _binding = null
    }
}
