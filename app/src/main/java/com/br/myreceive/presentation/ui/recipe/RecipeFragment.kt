package com.br.myreceive.presentation.ui.recipe

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.br.myreceive.R
import com.br.myreceive.databinding.FragmentRecipeBinding
import com.br.myreceive.presentation.ui.recipe.adapter.RecipeAdapter

class RecipeFragment : Fragment() {
    private lateinit var binding: FragmentRecipeBinding
    private val adapter by lazy { RecipeAdapter() }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupListeners()
        setupAdapter()
    }

    fun setupListeners() {
        binding.fabRecipe.setOnClickListener {
            //@TODO show dialog
        }
    }

    fun setupAdapter(){
        binding.rvRecives.adapter = adapter
    }
}