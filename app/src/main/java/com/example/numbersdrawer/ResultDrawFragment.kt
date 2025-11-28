package com.example.numbersdrawer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.example.numbersdrawer.databinding.FragmentResultDrawBinding
import kotlinx.coroutines.launch
import kotlin.random.Random

class ResultDrawFragment : Fragment() {

    private var _binding: FragmentResultDrawBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DrawViewModel by activityViewModels()

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentResultDrawBinding.inflate(inflater, container, false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        with(binding){
            lifecycleScope.launch {
                viewModel.uiState.collect {
                    uiState -> tvResultContent.text = getString(R.string.first_result, uiState.currentDrawNumber.toString())
                    binding.clearPreviousDrewNumbers()
                    uiState.drawNumbersList.forEach { drawNumber -> binding.createTextFromNumberDrawed(drawNumber) }

                }
            }

        }

    }

    fun FragmentResultDrawBinding.createTextFromNumberDrawed(drawNumber: Int){
        val drewNumber = TextView(requireContext()).apply{
            id = View.generateViewId()
            text = drawNumber.toString()
            setTextAppearance(R.style.TextAppearance_RobotoMono_Overline)
            textSize = 48f
            setTextColor(ContextCompat.getColor(requireContext(), R.color.content_brand))
        }

        root.addView(drewNumber)
        flowResultNumbersHelper.referencedIds = flowResultNumbersHelper.referencedIds.plus(drewNumber.id)
    }

    fun FragmentResultDrawBinding.clearPreviousDrewNumbers(){
        flowResultNumbersHelper.referencedIds.forEach { it -> root.removeView(root.findViewById(it)) }
        flowResultNumbersHelper.referencedIds = intArrayOf()
    }

}