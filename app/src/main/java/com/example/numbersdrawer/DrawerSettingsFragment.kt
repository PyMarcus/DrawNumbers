package com.example.numbersdrawer

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.addTextChangedListener
import androidx.fragment.app.activityViewModels
import com.example.numbersdrawer.databinding.FragmentDrawerSettingsBinding
import kotlin.getValue


class DrawerSettingsFragment : Fragment() {

    private val viewModel: DrawViewModel by activityViewModels()

    private var _binding: FragmentDrawerSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentDrawerSettingsBinding.inflate(inflater, container, false)
        return _binding?.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding){
            swtNotRepeatNumbers.setOnCheckedChangeListener { _, isChecked ->
                if (isChecked) {
                    swtNotRepeatNumbers.trackTintList =
                        ContextCompat.getColorStateList(requireContext(), R.color.background_brand)
                } else {
                    swtNotRepeatNumbers.trackTintList =
                        ContextCompat.getColorStateList(requireContext(), R.color.content_tertiary)
                }
                viewModel.setShouldRepeatNumber(!isChecked)
            }

            etNum.addTextChangedListener{text-> viewModel.setDrawAmountNumber(text.toString().toIntOrNull()?:0) }

            etOf.addTextChangedListener{ text-> viewModel.setInitialLimit(text.toString().toIntOrNull()?:0)}

            etUntil.addTextChangedListener{ text-> viewModel.setFinalLimit(text.toString().toIntOrNull()?:0)}
        }
    }
}