package com.example.counterapp

import CounterRepository
import CounterViewModel
import CounterViewModelFactory
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider


class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: CounterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.editactivity_main)

        val repository = CounterRepository()
        val factory = CounterViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[CounterViewModel::class.java]

        val tvCount = findViewById<TextView>(R.id.tvCount)
        val btnIncrease = findViewById<Button>(R.id.btnIncrease)

        viewModel.count.observe(this) {
            tvCount.text = it.toString()
        }

        btnIncrease.setOnClickListener {
            viewModel.increaseCount()
        }
    }
}
